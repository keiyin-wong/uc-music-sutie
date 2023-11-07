package com.unified.music.api.services;

import java.sql.SQLException;
import java.time.LocalDateTime;
import java.time.ZoneOffset;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Comparator;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.TimeUnit;
import java.util.stream.Collectors;

import javax.ws.rs.core.Response;

import org.apache.commons.lang.BooleanUtils;
import org.apache.commons.lang.time.DateUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.Assert;

import com.unified.music.api.beanparam.ErrorCodeBeanParam;
import com.unified.music.api.beanparam.StepdownInfoBeanParam;
import com.unified.music.api.constants.MusicSuiteConstants;
import com.unified.music.api.exception.ApiException;
import com.unified.music.api.exception.fail.IdNotExistedException;
import com.unified.music.api.model.ApiResponse;
import com.unified.music.api.utils.DateConverter;
import com.unified.music.api.utils.helper.PricingApiHelper;
import com.unified.music.core.dao.mapper.CoreDAO;
import com.unified.music.entities.ActionCode;
import com.unified.music.entities.Errorable;
import com.unified.music.entities.Errorable.ErrorCode;
import com.unified.music.entities.Renewal;
import com.unified.music.entities.artist.Artist;
import com.unified.music.entities.channel.Channel;
import com.unified.music.entities.chargingqueue.ChargingQueue;
import com.unified.music.entities.content.Content;
import com.unified.music.entities.content.ContentService;
import com.unified.music.entities.downloadedcontent.DownloadedContent;
import com.unified.music.entities.globalschedule.GlobalSchedule;
import com.unified.music.entities.price.Price;
import com.unified.music.entities.profile.Profile;
import com.unified.music.entities.profileextension.ProfileExtension;
import com.unified.music.entities.servicepackage.ServicePackageExtension;
import com.unified.music.entities.stepdownchargingsetting.StepdownChargingSetting;
import com.unified.music.entities.systemparameter.SystemParameter;
import com.unified.music.entities.usertransactionaudit.UserTransactionAudit;
import com.unified.music.profile.dao.mapper.ProfileDAO;
import com.unified.ups.common.jms.model.JsonRequest;
import com.unified.ups.rest.spec.model.UpsQueryResponse;

@Service
public class DownloadedContentServices {
	
	private Logger logger = LoggerFactory.getLogger(this.getClass());
	
	@Autowired
	CoreDAO coreDAO;
	
	@Autowired
	ProfileDAO profileDAO;
	
	@Autowired
	CommonServices commonServices;
	
	@Autowired
	UpsServices upsServices;
	
	@Autowired
	PricingApiHelper pricingApiHelper;
	
	public boolean checkIfGlobalSchedule(DownloadedContent downloadedContent, UserTransactionAudit audit, JsonRequest request) throws SQLException {
        if(downloadedContent != null && downloadedContent.getGlobalScheduleId() > 0){
        	GlobalSchedule globalSchedule = profileDAO.getGlobalScheduleMapper().getGlobalScheduleById(downloadedContent.getGlobalScheduleId());
        	if(globalSchedule != null){
        		logger.info("This content is linked to globalSchedule: {}", globalSchedule);
        		
        		audit.setActionItemId("" + globalSchedule.getId());
        		audit.setActionItemName("" + globalSchedule.getName());
        		audit.setContentId("" + request.params().getServiceParam()); // make sure JsonRequest is initialized first
        		audit.setGlobalScheduleId(globalSchedule.getId());
        		
        		request.params().getServiceParams().put("globalScheduleId", globalSchedule.getId());
        		request.params().getServiceParams().put("globalScheduleName", globalSchedule.getName());       		
        		
        		return true;
        	}
        }
        return false;
	}
	
	public void setAuditAndJsonByContent(DownloadedContent downloadedContent, UserTransactionAudit audit, JsonRequest request, Content auditContent) throws SQLException {
		assertNotNull(downloadedContent, audit, request);
    	
        audit.setActionItemId("" + auditContent.getId());
        audit.setActionItemName(auditContent.getName());
        audit.setCpId(auditContent.getContentProviderId());
        audit.setMusicLabelId(auditContent.getRecordLabelId());
        audit.setServicePackageId(downloadedContent.getServicePackageId());   
        audit.setArtistName(auditContent.getArtistList().stream().map(Artist::getName).collect(Collectors.joining(",")));
        audit.setInitialCampaignId("" + downloadedContent.getCampaignId());
        audit.setDurationInDay(downloadedContent.getDayLifecycle());
        audit.setContentId("" + auditContent.getId());
        
        request.params().setServiceParam("" + auditContent.getId());
        request.params().setServiceParam2(auditContent.getName());
        request.params().getServiceParams().put("initialCampaignId", downloadedContent.getCampaignId());
    	request.params().getServiceParams().put("renewalDayLifecycle", downloadedContent.getDayLifecycle() != null ? downloadedContent.getDayLifecycle() : "");
    	
    	// for backward compatible
    	request.params().getServiceParams().put("serviceParams7", downloadedContent.getDayLifecycle() != null ? downloadedContent.getDayLifecycle() : "");
    	
	}
	
	public boolean processStepdownDownloadAttempt(String referenceId, DownloadedContent downloadedContent, Content content,
			ActionCode actionCode,
			StepdownInfoBeanParam stepdownInfoBeanParam, UserTransactionAudit audit, JsonRequest request) throws SQLException, ApiException {
		boolean isOriginalPrice = true;
		if(stepdownInfoBeanParam != null && 
    			stepdownInfoBeanParam.getExtendDuration() != null &&
    			stepdownInfoBeanParam.getPriceId() != null && stepdownInfoBeanParam.getPriceId() != 0) {
    		logger.info("stepdownInfoBeanParam not NULL, retrieving charging info. stepdownInfoBeanParam = {}", stepdownInfoBeanParam); 
    		Optional.ofNullable(coreDAO.getPriceMapper().getById(stepdownInfoBeanParam.getPriceId())).ifPresent(p -> {
				downloadedContent.setDownloadPrice(p);
				downloadedContent.setDownloadPriceValue(p.getValue());
				downloadedContent.setDownloadPriceDescription(p.getDescription());
				
				audit.setPriceId(p.getId().intValue());
				audit.setPriceAmount(p.getValue());
				audit.setDurationInDay(stepdownInfoBeanParam.getExtendDuration());
				
				Date newExpiry = DateUtils.addDays(new Date(), stepdownInfoBeanParam.getExtendDuration());
				request.params().setServiceParam3(DateConverter.convertDateToStringWithUpsDateTimeFormat(newExpiry));
				request.params().setServiceParam4("" + p.getValue());
				request.params().getServiceParams().put("downloadDayLifecycle", stepdownInfoBeanParam.getExtendDuration());
			});
    		return false;
		} else {
			Optional<ContentService> contentService = content.getContentServiceList().stream()
					.filter(dc -> downloadedContent.getServiceId() == dc.getService().getId()).findFirst();
			Optional<PricingApiHelper.PricingStepdownDTO> pricingApiResponse = pricingApiHelper.checkAndCallPricingApiStepdown(
					referenceId,
					downloadedContent.getGifterMsisdn() != null && downloadedContent.getGifterMsisdn() > 0 ? 
							downloadedContent.getGifterMsisdn() : downloadedContent.getProfileMsisdn(),
					actionCode, downloadedContent.getDownloadPrice().getId(),
					downloadedContent.getExpiryDate(),
					contentService.isPresent() ? contentService.get().getDayLifecycle() : downloadedContent.getDayLifecycle(),
					downloadedContent.getContent().getId());
			if(pricingApiResponse.isPresent()) {
				if(pricingApiResponse.get().getResultCode() == ErrorCode.SUCCESS.getValue()) {
					Optional.ofNullable(coreDAO.getPriceMapper().getById(pricingApiResponse.get().getStepdownChargingSetting().getNextStepPriceId())).ifPresent(p -> {
						downloadedContent.setDownloadPrice(p);
						downloadedContent.setDownloadPriceValue(p.getValue());
						downloadedContent.setDownloadPriceDescription(p.getDescription());
						
						audit.setPriceId(p.getId().intValue());
						audit.setPriceAmount(p.getValue());
						audit.setDurationInDay(pricingApiResponse.get().getStepdownChargingSetting().getNextStepDuration());
						
						Date newExpiry = DateUtils.addDays(new Date(), pricingApiResponse.get().getStepdownChargingSetting().getNextStepDuration());
						request.params().setServiceParam3(DateConverter.convertDateToStringWithUpsDateTimeFormat(newExpiry));
						request.params().setServiceParam4("" + p.getValue());
						request.params().getServiceParams().put("downloadDayLifecycle", pricingApiResponse.get().getStepdownChargingSetting().getNextStepDuration());
					});
					return false;
				} else {
					logger.info("Pricing API returned error code: {}. message: {}", 
							pricingApiResponse.get().getResultCode(), pricingApiResponse.get().getMessage());
				}
			}
		}
		return isOriginalPrice;
	}
	
	public void processStepdownDownloadCallback(String referenceId, DownloadedContent downloadedContent, ActionCode actionCode,
			Integer channelId, ChargingQueue chargingQueue, UserTransactionAudit audit, JsonRequest request) throws SQLException, ApiException {
		Optional<PricingApiHelper.PricingStepdownDTO> pricingApiResponse = pricingApiHelper.checkAndCallPricingApiStepdown(
				referenceId,
				downloadedContent.getGifterMsisdn() != null && downloadedContent.getGifterMsisdn() > 0 ? 
						downloadedContent.getGifterMsisdn() : downloadedContent.getProfileMsisdn(),
				actionCode, downloadedContent.getDownloadPrice().getId(),
				downloadedContent.getExpiryDate(),
				Integer.parseInt(chargingQueue.getReserved2()),
				downloadedContent.getContent().getId());
		if(pricingApiResponse.isPresent()) {
			if(pricingApiResponse.get().getResultCode() == ErrorCode.SUCCESS.getValue()) {
				Optional.ofNullable(coreDAO.getPriceMapper().getById(pricingApiResponse.get().getStepdownChargingSetting().getNextStepPriceId())).ifPresent(p -> {
					downloadedContent.setDownloadPrice(p);
					downloadedContent.setDownloadPriceValue(p.getValue());
					downloadedContent.setDownloadPriceDescription(p.getDescription());
//					audit.setPriceId(p.getId().intValue());
//					audit.setPriceAmount(p.getValue());
//					Date newExpiry = DateUtils.addDays(new Date(), pricingApiResponse.get().getStepdownChargingSetting().getNextStepDuration());
//					request.params().setServiceParam3(DateConverter.convertDateToStringWithUpsDateTimeFormat(newExpiry));
//					request.params().setServiceParam4("" + p.getValue());
				});
        		request.params().getServiceParams().put("immediate_after_low_balance", true);
				spawnThreadToReinsert(referenceId, downloadedContent, actionCode, 
						pricingApiResponse.get().getStepdownChargingSetting(), channelId, chargingQueue);
			} else {
				request.params().getServiceParams().put("finalStepdown", true);
				logger.info("Pricing API returned error code: {}. message: {}", 
						pricingApiResponse.get().getResultCode(), pricingApiResponse.get().getMessage());
			}
		}
		
		
	}
	
	public boolean processStepdownRenewAttempt(String referenceId, DownloadedContent downloadedContent,
			StepdownInfoBeanParam stepdownInfoBeanParam, UserTransactionAudit audit, JsonRequest request) throws SQLException, ApiException {
		Assert.notNull(downloadedContent, "DownloadedContent should not be null when using this method");
		
		boolean isOriginalPrice = true;
		
		if(stepdownInfoBeanParam != null && 
    			stepdownInfoBeanParam.getExtendDuration() != null &&
    			stepdownInfoBeanParam.getPriceId() != null && stepdownInfoBeanParam.getPriceId() != 0) {
    		logger.info("stepdownInfoBeanParam not NULL, retrieving charging info. stepdownInfoBeanParam = {}", stepdownInfoBeanParam);
    		Price renewalPrice = coreDAO.getPriceMapper().getById(stepdownInfoBeanParam.getPriceId());
    		if(renewalPrice != null) {
    			logger.info("Stepdown price found, use this info for charging: {}", stepdownInfoBeanParam);
        		downloadedContent.setDayLifecycle(stepdownInfoBeanParam.getExtendDuration());
    			downloadedContent.setRenewalPrice(renewalPrice);
    			audit.setPriceId(renewalPrice.getId().intValue());
				audit.setPriceAmount(renewalPrice.getValue());
				
				audit.setDurationInDay(stepdownInfoBeanParam.getExtendDuration());
				Date newExpiry = DateUtils.addDays(new Date(), stepdownInfoBeanParam.getExtendDuration());
				request.params().setServiceParam3(DateConverter.convertDateToStringWithUpsDateTimeFormat(newExpiry));
				request.params().setServiceParam5("" + renewalPrice.getValue());
				
				request.params().getServiceParams().put("renewalDayLifecycle", stepdownInfoBeanParam.getExtendDuration());
				return false;  
    		}
		} else {
			Optional<PricingApiHelper.PricingStepdownDTO> pricingApiResponse = pricingApiHelper.checkAndCallPricingApiStepdown(
					referenceId, downloadedContent.getProfileMsisdn(), ActionCode.RENEW_CONTENT_ATTEMPT, downloadedContent.getRenewalPrice().getId(),
					downloadedContent.getExpiryDate(), downloadedContent.getDayLifecycle(), downloadedContent.getContent().getId());
			if(pricingApiResponse.isPresent()) {				
				if(pricingApiResponse.get().getResultCode() == ErrorCode.SUCCESS.getValue()) {
					Optional.ofNullable(coreDAO.getPriceMapper().getById(pricingApiResponse.get().getStepdownChargingSetting().getNextStepPriceId())).ifPresent(p -> {
						downloadedContent.setDayLifecycle(pricingApiResponse.get().getStepdownChargingSetting().getNextStepDuration());
						downloadedContent.setRenewalPrice(p);
						audit.setPriceId(p.getId().intValue());
						audit.setPriceAmount(p.getValue());
						audit.setDurationInDay(pricingApiResponse.get().getStepdownChargingSetting().getNextStepDuration());
						Date newExpiry = DateUtils.addDays(new Date(), pricingApiResponse.get().getStepdownChargingSetting().getNextStepDuration());
						request.params().setServiceParam3(DateConverter.convertDateToStringWithUpsDateTimeFormat(newExpiry));
						request.params().setServiceParam5("" + p.getValue());
						request.params().getServiceParams().put("renewalDayLifecycle", pricingApiResponse.get().getStepdownChargingSetting().getNextStepDuration());
					});
					return false;
				} else {
					logger.info("Pricing API returned error code: {}. message: {}", 
							pricingApiResponse.get().getResultCode(), pricingApiResponse.get().getMessage());
				}
			}
		}
		return isOriginalPrice;
	}
	
	public void processStepdownRenewCallback(String referenceId, DownloadedContent downloadedContent, ActionCode actionCode,
			Integer channelId, ChargingQueue chargingQueue, UserTransactionAudit audit, JsonRequest request) throws SQLException, ApiException {
		Assert.notNull(downloadedContent, "DownloadedContent should not be null when using this method");
		
		Optional<Renewal> currentRenewal = downloadedContent.getRenewalList().stream()
			.max(Comparator.comparing(Renewal::getRenewalDate));
		logger.info("currentRenewal: {}", currentRenewal);
		
		Optional<PricingApiHelper.PricingStepdownDTO> pricingApiResponse = pricingApiHelper.checkAndCallPricingApiStepdown(
				referenceId, downloadedContent.getProfileMsisdn(), actionCode, 
				currentRenewal.isPresent() ? currentRenewal.get().getRenewalPrice().getId() : downloadedContent.getRenewalPrice().getId(),
				downloadedContent.getExpiryDate(), Integer.parseInt(chargingQueue.getReserved2()),
				downloadedContent.getContent().getId());
		if(pricingApiResponse.isPresent()) {
			if(pricingApiResponse.get().getResultCode() == ErrorCode.SUCCESS.getValue()) {
				profileDAO.getDownloadedContentMapper().update(downloadedContent); //expiryDate
//				Optional.ofNullable(coreDAO.getPriceMapper().getById(pricingApiResponse.get().getStepdownChargingSetting().getNextStepPriceId())).ifPresent(p -> {
//					audit.setPriceId(p.getId().intValue());
//					audit.setPriceAmount(p.getValue());
//					Date newExpiry = DateUtils.addDays(new Date(), pricingApiResponse.get().getStepdownChargingSetting().getNextStepDuration());
//					request.params().setServiceParam3(DateConverter.convertDateToStringWithUpsDateTimeFormat(newExpiry));
//					request.params().setServiceParam4("" + p.getValue());
//				});
				spawnThreadToReinsert(referenceId, downloadedContent, actionCode, 
						pricingApiResponse.get().getStepdownChargingSetting(), channelId, chargingQueue);
			} else {
        		request.params().getServiceParams().put("finalStepdown", true);
        		logger.info("Pricing API returned error code: {}. message: {}", 
						pricingApiResponse.get().getResultCode(), pricingApiResponse.get().getMessage());
			}
		}
	}
	
	private void spawnThreadToReinsert(String referenceId, DownloadedContent downloadedContent, ActionCode actionCode,
			StepdownChargingSetting stepdownChargingSetting, Integer channelId, ChargingQueue chargingQueue) throws SQLException, ApiException {
		Runnable stepdownDownload = new Runnable() {
			@Override
			public void run() {
				
				try{
        			if(stepdownChargingSetting != null){
        				logger.info("Stepdown settings found, trigger immediate stepdown");
        				
        				Response response = null;
        				if(actionCode == ActionCode.RENEW_CONTENT) {
        					response = commonServices.musicSuiteDownloadedContentEndpoint.insertRenewalByService(
	            					referenceId + "-" + stepdownChargingSetting.getNextStepPriceId() + "-" + stepdownChargingSetting.getNextStepDuration(), 
	            					coreDAO.getServiceMapper().getById(downloadedContent.getServiceId()).getCode(),
	            					downloadedContent.getProfileMsisdn(), downloadedContent.getId(), channelId, 
	            					null, null, stepdownChargingSetting.getNextStepPriceId(), stepdownChargingSetting.getNextStepDuration());
	            			
        				} else if (actionCode == ActionCode.DOWNLOAD_CONTENT){
        					
        					logger.info("Deleting existing downloaded_content to insertByService again with stepdown");
        					profileDAO.getDownloadedContentMapper().deleteByProfileMsisdnAndId(downloadedContent.getProfileMsisdn(), downloadedContent.getId());
        					
        					response = commonServices.musicSuiteDownloadedContentEndpoint.insertByService(
        							chargingQueue.getReserved3(),
        							referenceId + "-" + stepdownChargingSetting.getNextStepPriceId() + "-" + stepdownChargingSetting.getNextStepDuration(),
        							coreDAO.getServiceMapper().getById(downloadedContent.getServiceId()).getCode(),
        							downloadedContent.getProfileMsisdn(), downloadedContent.getGifterMsisdn(),
        							downloadedContent.getContent().getId(), channelId, true, downloadedContent.getServicePackageId(),
        							true, -1L, null, null, 
        							downloadedContent.getRemark1() != null ? Long.parseLong(downloadedContent.getRemark1()) : null, // remark1 is copySourceMsisdn
        							true, stepdownChargingSetting.getNextStepDuration(),
        							null, null, null, stepdownChargingSetting.getNextStepPriceId(), stepdownChargingSetting.getNextStepDuration());
        				}
        				
        				if(response != null) {
        					response.bufferEntity();
	            			ApiResponse stepdownTriggerResult = response.readEntity(ApiResponse.class);
	            						                                			
	            			logger.info("Response from immediate trigger stepdown: {}", stepdownTriggerResult);	
        				} else {
        					logger.error("Action code is not RENEW_CONTENT or DOWNLOAD_CONTENT: {}.", actionCode);
        				}
        			}
    			}catch(Exception e){
    				logger.error("Exception during immediate stepdown trigger.", e);
    			}
				
			}
		};
		commonServices.contentStepdownExecutor.schedule(stepdownDownload, 30, TimeUnit.SECONDS);
	}
	
	public Renewal insertRenewalByDownloadedContent(ErrorCodeBeanParam errorCodeBeanParam, DownloadedContent downloadedContent, 
			Channel channel, UserTransactionAudit audit, JsonRequest request) throws SQLException {
		assertNotNull(downloadedContent, audit, request);
		Assert.notNull(errorCodeBeanParam, "ErrorCodeBeanParam should not be null when using this method");

		// Create object for insert table
		Renewal downloadedContentRenewal = new Renewal();
        downloadedContentRenewal.setRenewalDate(new Date());
        downloadedContentRenewal.setRenewalChannel(channel.getCode());
        Price downloadPrice = coreDAO.getPriceMapper().getById(downloadedContent.getDownloadPrice().getId());
        Price renewalPrice = coreDAO.getPriceMapper().getById(downloadedContent.getRenewalPrice().getId());
        downloadedContentRenewal.getRenewalPrice().setId(renewalPrice.getId());
        downloadedContentRenewal.setRenewalPriceDescription(renewalPrice.getDescription());
        downloadedContentRenewal.setRenewalPriceValue(renewalPrice.getValue());

        // Set audit and request
        audit.setPriceId(renewalPrice.getId().intValue());
        audit.setPriceAmount(renewalPrice.getValue());
        audit.setTransactionId(downloadedContentRenewal.getTransactionId());
        request.params().setServiceParam4("" + downloadPrice.getValue());
        request.params().setServiceParam5("" + renewalPrice.getValue());
        
        // Set Renewal error code if any and check configuration if none
        if(errorCodeBeanParam.getErrorCode() != null){
            downloadedContentRenewal.setErrorCode(errorCodeBeanParam.getErrorCode());
            downloadedContentRenewal.setErrorDescription(errorCodeBeanParam.getErrorDescription());
            logger.info("Charging is skipped because already have error code for downloaded content renewal: {}", downloadedContentRenewal);
        }
        else {
            if(MusicSuiteConstants.DOWNLOADED_CONTENT_RENEWAL_SKIP_CHARGING){
                downloadedContentRenewal.setErrorCode(Errorable.ErrorCode.SUCCESS.getValue());
                downloadedContentRenewal.setErrorDescription(null);
                logger.info("Charging is skipped because charge flag is turned off for downloaded content renewal: {}", downloadedContentRenewal);
            }
        }
        
        downloadedContent.setRenewalList(new ArrayList<>(Arrays.asList(downloadedContentRenewal)));
        logger.info("Inserting renewal: {} for downloaded content: {}", downloadedContentRenewal, downloadedContent);

        profileDAO.getDownloadedContentRenewalMapper().insertByDownloadedContent(downloadedContent);
        
        return downloadedContentRenewal;
	}
	
	public void updateDownloadedContentReminderAndExpiryDate(DownloadedContent downloadedContent, JsonRequest request)
			throws ApiException, SQLException {
		Calendar calendar = Calendar.getInstance();
        if(downloadedContent.getExpiryDate().after(new Date())) {
        	// future expiry day but charge again then extend regardless status
        	calendar.setTime(downloadedContent.getExpiryDate());
        	calendar.add(Calendar.DATE, downloadedContent.getDayLifecycle());
        }
        else if(downloadedContent.getActivationStatus().getValue() == 1){
        	// active then extend and add one day to match UPS
        	calendar.setTime(downloadedContent.getExpiryDate());
        	calendar.add(Calendar.DATE, downloadedContent.getDayLifecycle() + 1); 
        }
        else if(downloadedContent.getActivationStatus().getValue() == 2){
        	// suspended then extend
        	calendar.setTime(new Date());
        	calendar.add(Calendar.DATE, downloadedContent.getDayLifecycle());
        }
        
        downloadedContent.setExpiryDate(calendar.getTime());
        request.params().setServiceParam3(DateConverter.convertDateToStringWithUpsDateTimeFormat(calendar.getTime()));
        
        ServicePackageExtension servicePackageExtension = 
        		profileDAO.getServicePackageMapper().getServicePackageExtensionByServicePackageIdAndProperty(
						downloadedContent.getServicePackageId(), "rbt.reminder.offset.day");
		if(servicePackageExtension != null && downloadedContent.getReminderDate() != null){
			// Minus date
            calendar.add(Calendar.DATE, -Integer.parseInt(servicePackageExtension.getValue1()));
            Date reminderDate = calendar.getTime();
            downloadedContent.setReminderDate(reminderDate);
		}
        logger.info("Updating downloaded content: {}", downloadedContent);
        profileDAO.getDownloadedContentMapper().update(downloadedContent);
	}
	
	
	
	public String determineUserJoinType(String referenceId, long msisdn, int serviceId) throws Exception {
		
		ProfileExtension profileExtension = profileDAO.getProfileExtensionMapper().getByProfileMsisdnAndServiceId(msisdn, serviceId);
		if(profileExtension != null){
			logger.info("Existing subscriber of serviceId {}, skip checking at UPS.", profileExtension.getServiceId());
			return MusicSuiteConstants.JOINTYPE_REJOIN;
		}
		
		Response upsResponse = upsServices.query(referenceId, msisdn);

		if(!upsResponse.hasEntity()){
			logger.warn("UPS response has no entity. Assume new user");
			return MusicSuiteConstants.JOINTYPE_NEW;
		}
		
		upsResponse.bufferEntity();
		UpsQueryResponse upsQueryResponse = upsResponse.readEntity(UpsQueryResponse.class);
		String resultCode = upsQueryResponse.getResultCode();
		logger.info("UPS query response: statusInfo = {}, resultCode = {}", upsResponse.getStatusInfo(), resultCode);
		
		if(!resultCode.equals("0")){
			logger.warn("Failed to trigger Query to UPS. resultCode = {}, resultDesc = {}", resultCode, upsQueryResponse.getResultDesc());
			return MusicSuiteConstants.JOINTYPE_NEW;
		}
		
		if (upsQueryResponse.getData() == null) {
			logger.warn("UPS response has no data. Assume new user");
			return MusicSuiteConstants.JOINTYPE_NEW;
		}
		
		List<String> upsServiceBundleIdList = Arrays.asList("5", "6", "7"); // TODO read this from config
		List<Map<Object,Object>> subscriptionList = upsQueryResponse.getData();
		
		String lastTerminateDate = null;
		for (Map<Object, Object> subInfo : subscriptionList) {
			Object serviceBundleId = subInfo.get("serviceBundleId");
			if(serviceBundleId == null || !upsServiceBundleIdList.contains(String.valueOf(serviceBundleId))){
				logger.warn("serviceBundleId null or not in 5, 6, 7: {}. Assume new user", serviceBundleId);
				return MusicSuiteConstants.JOINTYPE_NEW;
			}
			
			String status = String.valueOf(subInfo.get("status"));
			
			if("1".equals(status) || "2".equals(status)){
				// 1 - active , 2- suspended
				logger.info("Is existing subscriber with serviceBundleId {}, status = {}", serviceBundleId, status);
				return MusicSuiteConstants.JOINTYPE_REJOIN;
			}
			// terminated
			lastTerminateDate = (String) subInfo.get("lastTerminateDate");
		}
		if(lastTerminateDate == null){
			logger.warn("subInfo has no lastTerminateDate. Assume new user");
			return MusicSuiteConstants.JOINTYPE_NEW;
		}
		int promoCooldownInDay = MusicSuiteConstants.getValueInt("PROMOTION_COOLDOWN");
		Date cooldownThreshold = Date.from( LocalDateTime.now().minusDays(promoCooldownInDay).toInstant(ZoneOffset.UTC) );
		logger.info("Cooldown threshold: {}", cooldownThreshold);
		
		Date lastTerminate = DateConverter.convertStringToDateWithUpsDateTimeFormat(lastTerminateDate);
		if(lastTerminate.after(cooldownThreshold)){
			logger.info("Last terminate date within cooldown threshold, treated as rejoin user: {} > {}", lastTerminate, cooldownThreshold);
			return MusicSuiteConstants.JOINTYPE_REJOIN;
		}
		
		return MusicSuiteConstants.JOINTYPE_NEW;
	}
	
	public void deleteCollectionFromAllTables(long msisdn, long downloadedContentId) throws SQLException {
		DownloadedContent selected = profileDAO.getDownloadedContentMapper().getByProfileMsisdnAndId(msisdn, downloadedContentId);
		
	}

	public void replaceContent(long msisdn, int serviceId, long existingContentId, long newContentId, UserTransactionAudit audit, JsonRequest request) throws SQLException, ApiException {
		DownloadedContent existingDc = Optional.ofNullable(
				profileDAO.getDownloadedContentMapper().getByProfileMsisdnContentIdServiceId(msisdn, existingContentId, serviceId))
					.orElseThrow(() -> new IdNotExistedException().set(ApiException.Metadata.ENTITY_NAME, Content.class.getSimpleName()).set(ApiException.Metadata.ID, existingContentId));
		
		if(existingDc.getBundle().getId() != null) {
			throw new IdNotExistedException()
				.set(ApiException.Metadata.ENTITY_NAME, Content.class.getSimpleName()).set(ApiException.Metadata.ID, existingContentId);
		}
		
		Content existingC = coreDAO.getContentMapper().getById(existingDc.getContentId());
		
		Content selectedC = Optional.ofNullable(coreDAO.getContentMapper().getById(newContentId))
				.orElseThrow(() -> new IdNotExistedException()
						.set(ApiException.Metadata.ENTITY_NAME, Content.class.getSimpleName()).set(ApiException.Metadata.ID, newContentId));
		
		audit.setActionItemName(selectedC.getName());
        audit.setMusicLabelId(selectedC.getRecordLabel() != null ? selectedC.getRecordLabel().getId().intValue() : -1);
        audit.setNewArtistName(selectedC.getArtistList().stream().map(s -> s.getName()).collect(Collectors.joining(",")));
        
        request.params().setServiceParam("" + existingC.getId());
        request.params().setServiceParam2(existingC.getName());
        request.params().getServiceParams().put("newContentId", selectedC.getId());
        request.params().getServiceParams().put("newContentName", selectedC.getName());
		
		existingDc.setContent(selectedC);
        profileDAO.getDownloadedContentMapper().updateIfNotNull(existingDc);
	}
	
	private void assertNotNull(DownloadedContent downloadedContent, UserTransactionAudit audit, JsonRequest request) {
		Assert.notNull(downloadedContent, "DownloadedContent should not be null when using this method");
		Assert.notNull(audit, "UserTransactionAudit should not be null when using this method");
		Assert.notNull(request, "JsonRequest should not be null when using this method");
	}
	
}
