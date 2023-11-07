package com.unified.music.api.services;

import java.sql.SQLException;
import java.util.Comparator;
import java.util.Date;
import java.util.Optional;
import java.util.concurrent.TimeUnit;

import javax.ws.rs.core.Response;

import org.apache.commons.lang.time.DateUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.Assert;

import com.unified.music.api.beanparam.StepdownInfoBeanParam;
import com.unified.music.api.constants.MusicSuiteConstants;
import com.unified.music.api.exception.ApiException;
import com.unified.music.api.model.ApiResponse;
import com.unified.music.api.utils.DateConverter;
import com.unified.music.api.utils.helper.PricingApiHelper;
import com.unified.music.core.dao.mapper.CoreDAO;
import com.unified.music.entities.ActionCode;
import com.unified.music.entities.Renewal;
import com.unified.music.entities.bundle.Bundle;
import com.unified.music.entities.Errorable.ErrorCode;
import com.unified.music.entities.chargingqueue.ChargingQueue;
import com.unified.music.entities.content.ContentService;
import com.unified.music.entities.downloadedbundle.DownloadedBundle;
import com.unified.music.entities.downloadedcontent.DownloadedContent;
import com.unified.music.entities.price.Price;
import com.unified.music.entities.profileextension.ProfileExtension;
import com.unified.music.entities.stepdownchargingsetting.StepdownChargingSetting;
import com.unified.music.entities.usertransactionaudit.UserTransactionAudit;
import com.unified.music.profile.dao.mapper.ProfileDAO;
import com.unified.ups.common.jms.model.JsonRequest;

@Service
public class DownloadedBundleServices {
	
	private Logger logger = LoggerFactory.getLogger(this.getClass());
	
	@Autowired
	CoreDAO coreDAO;
	
	@Autowired
	ProfileDAO profileDAO;
	
	@Autowired
	CommonServices commonServices;
	
	@Autowired
	PricingApiHelper pricingApiHelper;
	
	public boolean processStepdownDownloadAttempt(String referenceId, DownloadedBundle downloadedBundle, Bundle bundle, 
			ActionCode actionCode,
			StepdownInfoBeanParam stepdownInfoBeanParam, UserTransactionAudit audit, JsonRequest request) throws SQLException, ApiException {
		boolean isOriginalPrice = true;
		if(stepdownInfoBeanParam != null && 
    			stepdownInfoBeanParam.getExtendDuration() != null &&
    			stepdownInfoBeanParam.getPriceId() != null && stepdownInfoBeanParam.getPriceId() != 0) {
    		logger.info("stepdownInfoBeanParam not NULL, retrieving charging info. stepdownInfoBeanParam = {}", stepdownInfoBeanParam); 
    		Price downloadPrice = coreDAO.getPriceMapper().getById(stepdownInfoBeanParam.getPriceId());
    		if(downloadPrice != null) {
    			downloadedBundle.setDownloadPrice(downloadPrice);
				downloadedBundle.setDownloadPriceValue(downloadPrice.getValue());
				downloadedBundle.setDownloadPriceDescription(downloadPrice.getDescription());
				
				audit.setPriceId(downloadPrice.getId().intValue());
				audit.setPriceAmount(downloadPrice.getValue());
				audit.setDurationInDay(stepdownInfoBeanParam.getExtendDuration());
				
				Date newExpiry = DateUtils.addDays(new Date(), stepdownInfoBeanParam.getExtendDuration());
				request.params().setServiceParam3(DateConverter.convertDateToStringWithUpsDateTimeFormat(newExpiry));
				request.params().setServiceParam4("" + downloadPrice.getValue());
				request.params().getServiceParams().put("downloadDayLifecycle", stepdownInfoBeanParam.getExtendDuration());
				return false;
    		}
		} else {
			Optional<PricingApiHelper.PricingStepdownDTO> pricingApiResponse = pricingApiHelper.checkAndCallPricingApiStepdown(
					referenceId,
					downloadedBundle.getGifterMsisdn() != null && downloadedBundle.getGifterMsisdn() > 0 ? 
							downloadedBundle.getGifterMsisdn() : downloadedBundle.getProfileMsisdn(),
					actionCode, downloadedBundle.getDownloadPrice().getId(),
					downloadedBundle.getExpiryDate(),
					bundle.getDayLifecycle(),
					bundle.getId());
			if(pricingApiResponse.isPresent()) {
				if(pricingApiResponse.get().getResultCode() == ErrorCode.SUCCESS.getValue()) {
					Price downloadPrice = coreDAO.getPriceMapper().getById(pricingApiResponse.get().getStepdownChargingSetting().getNextStepPriceId());
					
					if(downloadPrice != null) {
						downloadedBundle.setDownloadPrice(downloadPrice);
						downloadedBundle.setDownloadPriceValue(downloadPrice.getValue());
						downloadedBundle.setDownloadPriceDescription(downloadPrice.getDescription());
						
						audit.setPriceId(downloadPrice.getId().intValue());
						audit.setPriceAmount(downloadPrice.getValue());
						audit.setDurationInDay(pricingApiResponse.get().getStepdownChargingSetting().getNextStepDuration());
						
						Date newExpiry = DateUtils.addDays(new Date(), pricingApiResponse.get().getStepdownChargingSetting().getNextStepDuration());
						request.params().setServiceParam3(DateConverter.convertDateToStringWithUpsDateTimeFormat(newExpiry));
						request.params().setServiceParam4("" + downloadPrice.getValue());
						request.params().getServiceParams().put("downloadDayLifecycle", pricingApiResponse.get().getStepdownChargingSetting().getNextStepDuration());
						
						return false;
					}
				} else {
					logger.info("Pricing API returned error message: {}. Skipping step down.", pricingApiResponse.get().getMessage());
				}
			}
		}
		return isOriginalPrice;
	}
	
	public void processStepdownDownloadCallback(String referenceId, DownloadedBundle downloadedBundle, ActionCode actionCode,
			Integer channelId, ChargingQueue chargingQueue, UserTransactionAudit audit, JsonRequest request) throws SQLException, ApiException {
		Optional<PricingApiHelper.PricingStepdownDTO> pricingApiResponse = pricingApiHelper.checkAndCallPricingApiStepdown(
				referenceId,
				downloadedBundle.getGifterMsisdn() != null && downloadedBundle.getGifterMsisdn() > 0 ? 
						downloadedBundle.getGifterMsisdn() : downloadedBundle.getProfileMsisdn(),
				actionCode, downloadedBundle.getDownloadPrice().getId(),
				downloadedBundle.getExpiryDate(),
				Integer.parseInt(chargingQueue.getReserved2()),
				downloadedBundle.getBundle().getId());
		if(pricingApiResponse.isPresent()) {
			if(pricingApiResponse.get().getResultCode() == ErrorCode.SUCCESS.getValue()) {
				Optional.ofNullable(coreDAO.getPriceMapper().getById(pricingApiResponse.get().getStepdownChargingSetting().getNextStepPriceId())).ifPresent(p -> {
					downloadedBundle.setDownloadPrice(p);
					downloadedBundle.setDownloadPriceValue(p.getValue());
					downloadedBundle.setDownloadPriceDescription(p.getDescription());
				});
        		request.params().getServiceParams().put("immediate_after_low_balance", true);
				spawnThreadToReinsert(referenceId, downloadedBundle, actionCode, 
						pricingApiResponse.get().getStepdownChargingSetting(), channelId, chargingQueue);
			} else {
				request.params().getServiceParams().put("finalStepdown", true);
				logger.info("Pricing API returned error code: {}. message: {}", 
						pricingApiResponse.get().getResultCode(), pricingApiResponse.get().getMessage());
			}
		}
		
		
	}
	
	public boolean processStepdownRenewAttempt(String referenceId, DownloadedBundle downloadedBundle, Bundle bundle, 
			StepdownInfoBeanParam stepdownInfoBeanParam, UserTransactionAudit audit, JsonRequest request) throws SQLException, ApiException {
		Assert.notNull(downloadedBundle, "DownloadedBundle should not be null when using this method");
		boolean isOriginalPrice = true;
		if(stepdownInfoBeanParam != null && 
    			stepdownInfoBeanParam.getExtendDuration() != null &&
    			stepdownInfoBeanParam.getPriceId() != null && stepdownInfoBeanParam.getPriceId() != 0) {
    		logger.info("stepdownInfoBeanParam not NULL, retrieving charging info. stepdownInfoBeanParam = {}", stepdownInfoBeanParam);
    		Price renewalPrice = coreDAO.getPriceMapper().getById(stepdownInfoBeanParam.getPriceId());
    		if(renewalPrice != null) {
    			logger.info("Stepdown price found, use this info for charging: {}", stepdownInfoBeanParam);
        		downloadedBundle.setDayLifecycle(stepdownInfoBeanParam.getExtendDuration());
    			downloadedBundle.setRenewalPrice(renewalPrice);
    			audit.setPriceId(renewalPrice.getId().intValue());
				audit.setPriceAmount(renewalPrice.getValue());
				audit.setOriginalPrice(false);
				audit.setDurationInDay(stepdownInfoBeanParam.getExtendDuration());
				Date newExpiry = DateUtils.addDays(new Date(), stepdownInfoBeanParam.getExtendDuration());
				request.params().setServiceParam3(DateConverter.convertDateToStringWithUpsDateTimeFormat(newExpiry));
				request.params().setServiceParam5("" + renewalPrice.getValue());
				request.params().getServiceParams().put("isOriginalPrice", false);
				request.params().getServiceParams().put("renewalDayLifecycle", stepdownInfoBeanParam.getExtendDuration());
				return false;
    		}
		} else {
			Optional<PricingApiHelper.PricingStepdownDTO> pricingApiResponse = pricingApiHelper.checkAndCallPricingApiStepdown(
					referenceId, downloadedBundle.getProfileMsisdn(), ActionCode.RENEW_CONTENT_BUNDLE_ATTEMPT, 
					downloadedBundle.getRenewalPrice().getId(),
					downloadedBundle.getExpiryDate(), downloadedBundle.getDayLifecycle(), downloadedBundle.getBundle().getId());
			if(pricingApiResponse.isPresent()) {				
				if(pricingApiResponse.get().getResultCode() == ErrorCode.SUCCESS.getValue()) {
					Price p = coreDAO.getPriceMapper().getById(pricingApiResponse.get().getStepdownChargingSetting().getNextStepPriceId());
					if(p != null) {
						downloadedBundle.setDayLifecycle(pricingApiResponse.get().getStepdownChargingSetting().getNextStepDuration());
						downloadedBundle.setRenewalPrice(p);
						audit.setPriceId(p.getId().intValue());
						audit.setPriceAmount(p.getValue());
						audit.setDurationInDay(pricingApiResponse.get().getStepdownChargingSetting().getNextStepDuration());
						Date newExpiry = DateUtils.addDays(new Date(), pricingApiResponse.get().getStepdownChargingSetting().getNextStepDuration());
						request.params().setServiceParam3(DateConverter.convertDateToStringWithUpsDateTimeFormat(newExpiry));
						request.params().setServiceParam5("" + p.getValue());
						request.params().getServiceParams().put("renewalDayLifecycle", pricingApiResponse.get().getStepdownChargingSetting().getNextStepDuration());
						return false;
					}
				} else {
					logger.info("Pricing API returned error code: {}. message: {}", 
							pricingApiResponse.get().getResultCode(), pricingApiResponse.get().getMessage());
				}
			}
		}
		return isOriginalPrice;
	}
	
	public void processStepdownRenewCallback(String referenceId, DownloadedBundle downloadedBundle, ActionCode actionCode,
			Integer channelId, ChargingQueue chargingQueue, UserTransactionAudit audit, JsonRequest request) throws SQLException, ApiException {
		Assert.notNull(downloadedBundle, "DownloadedBundle should not be null when using this method");
		
		Optional<PricingApiHelper.PricingStepdownDTO> pricingApiResponse = Optional.empty();
		if(actionCode == ActionCode.GIFT_INSERTION) {
			pricingApiResponse = pricingApiHelper.checkAndCallPricingApiStepdown(
    				referenceId, downloadedBundle.getGifterMsisdn(), actionCode,
    				downloadedBundle.getRenewalPrice().getId(),
    				downloadedBundle.getExpiryDate(),
    				Integer.parseInt(chargingQueue.getReserved2()),
    				downloadedBundle.getBundle().getId());	
		} else {
			pricingApiResponse = pricingApiHelper.checkAndCallPricingApiStepdown(
    				referenceId, downloadedBundle.getProfileMsisdn(), actionCode,
    				downloadedBundle.getRenewalPrice().getId(),
    				downloadedBundle.getExpiryDate(),
    				Integer.parseInt(chargingQueue.getReserved2()),
    				downloadedBundle.getBundle().getId());
		}
		
		if(pricingApiResponse.isPresent()) {
			if(pricingApiResponse.get().getResultCode() == ErrorCode.SUCCESS.getValue()) {
				Optional.ofNullable(coreDAO.getPriceMapper().getById(pricingApiResponse.get().getStepdownChargingSetting().getNextStepPriceId())).ifPresent(p -> {
					downloadedBundle.setDownloadPrice(p);
					downloadedBundle.setDownloadPriceValue(p.getValue());
					downloadedBundle.setDownloadPriceDescription(p.getDescription());
				});
        		request.params().getServiceParams().put("immediate_after_low_balance", true);
				spawnThreadToReinsert(referenceId, downloadedBundle, actionCode, 
						pricingApiResponse.get().getStepdownChargingSetting(), channelId, chargingQueue);
			} else {
				request.params().getServiceParams().put("finalStepdown", true);
				logger.info("Pricing API returned error code: {}. message: {}", 
						pricingApiResponse.get().getResultCode(), pricingApiResponse.get().getMessage());
			}
		}
	}
	
	private void spawnThreadToReinsert(String referenceId, DownloadedBundle downloadedBundle, ActionCode actionCode,
			StepdownChargingSetting stepdownChargingSetting, Integer channelId, ChargingQueue chargingQueue) throws SQLException, ApiException {
		Runnable stepdownDownload = new Runnable() {
			@Override
			public void run() {
				
				try{
        			if(stepdownChargingSetting != null){
        				logger.info("Stepdown settings found, trigger immediate stepdown");
        				
        				Response response = null;
        				if(actionCode == ActionCode.RENEW_CONTENT_BUNDLE) {
        					response = commonServices.musicSuiteDownloadedBundleEndpoint.insertRenewal(
	            					referenceId + "-" + stepdownChargingSetting.getNextStepPriceId() + "-" + stepdownChargingSetting.getNextStepDuration(),
	            					downloadedBundle.getProfileMsisdn(), downloadedBundle.getId(), channelId, 
	            					null, null, stepdownChargingSetting.getNextStepPriceId(), stepdownChargingSetting.getNextStepDuration());
	            			
        				} else if (actionCode == ActionCode.DOWNLOAD_BUNDLE){
        					
        					logger.info("Deleting existing downloaded_bundle and downloaded_content to insert again with stepdown");
        					profileDAO.getDownloadedBundleMapper().deleteByProfileMsisdnAndId(downloadedBundle.getProfileMsisdn(), downloadedBundle.getId());
        					profileDAO.getDownloadedContentMapper().deleteByProfileMsisdnAndBundleId(downloadedBundle.getProfileMsisdn(), downloadedBundle.getId());
        					
        					Optional<ProfileExtension> profileExt = profileDAO.getProfileExtensionMapper().getByProfileMsisdn(downloadedBundle.getProfileMsisdn()).stream().findFirst();
        					if(profileExt.isPresent()) {
        						response = commonServices.musicSuiteDownloadedBundleEndpoint.insert(
            							chargingQueue.getReserved3(),
            							referenceId + "-" + stepdownChargingSetting.getNextStepPriceId() + "-" + stepdownChargingSetting.getNextStepDuration(),
            							downloadedBundle.getProfileMsisdn(), downloadedBundle.getGifterMsisdn(),
            							downloadedBundle.getBundle().getId(), channelId, null, true, profileExt.get().getServicePackageId(),
            							true, -1L, null, true, stepdownChargingSetting.getNextStepDuration(),
            							null, null, null, stepdownChargingSetting.getNextStepPriceId(), stepdownChargingSetting.getNextStepDuration());	
        					}
        				}
        				
        				if(response != null) {
        					response.bufferEntity();
	            			ApiResponse stepdownTriggerResult = response.readEntity(ApiResponse.class);
	            						                                			
	            			logger.info("Response from immediate trigger stepdown: {}", stepdownTriggerResult);	
        				} else {
        					logger.error("Action code is not RENEW_CONTENT_BUNDLE or DOWNLOAD_BUNDLE: {}.", actionCode);
        				}
        			}
    			}catch(Exception e){
    				logger.error("Exception during immediate stepdown trigger.", e);
    			}
				
			}
		};
		commonServices.contentStepdownExecutor.schedule(stepdownDownload, 30, TimeUnit.SECONDS);
	}
}
