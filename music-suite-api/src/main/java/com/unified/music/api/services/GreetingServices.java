package com.unified.music.api.services;

import java.io.IOException;
import java.sql.SQLException;
import java.time.LocalDate;
import java.time.ZoneId;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Comparator;
import java.util.Date;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.concurrent.TimeUnit;
import java.util.stream.Collectors;

import javax.servlet.http.HttpServletRequest;
import javax.ws.rs.core.Response;

import org.apache.commons.lang.time.DateUtils;
import org.jboss.logging.MDC;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.Assert;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.unified.music.api.beanparam.ErrorCodeBeanParam;
import com.unified.music.api.beanparam.RenewalBeanParam;
import com.unified.music.api.beanparam.StepdownInfoBeanParam;
import com.unified.music.api.beanparam.greeting.GreetingBeanParam;
import com.unified.music.api.constants.MusicSuiteConstants;
import com.unified.music.api.exception.ApiException;
import com.unified.music.api.exception.fail.UnrelatedServiceException;
import com.unified.music.api.exception.fail.ValueInvalidException;
import com.unified.music.api.exception.fail.chargingcallback.ChargingCallbackTransactionIdInvalidException;
import com.unified.music.api.exception.fail.greeting.GreetingNotExistedException;
import com.unified.music.api.exception.fail.profile.ProfileNotFoundException;
import com.unified.music.api.model.ApiResponse;
import com.unified.music.api.utils.DateConverter;
import com.unified.music.api.utils.helper.ChargingHelper;
import com.unified.music.api.utils.helper.PricingApiHelper;
import com.unified.music.api.utils.helper.UpsMappingHelper;
import com.unified.music.core.dao.mapper.CoreDAO;
import com.unified.music.entities.ActionCode;
import com.unified.music.entities.Activatable.ActivationStatus;
import com.unified.music.entities.Approvable.ApprovalStatus;
import com.unified.music.entities.Errorable.ErrorCode;
import com.unified.music.entities.Renewal;
import com.unified.music.entities.callergroup.CallerGroup;
import com.unified.music.entities.callerlist.CallerList;
import com.unified.music.entities.chargingqueue.ChargingQueue;
import com.unified.music.entities.greeting.Greeting;
import com.unified.music.entities.price.Price;
import com.unified.music.entities.profile.Profile;
import com.unified.music.entities.profileextension.ProfileExtension;
import com.unified.music.entities.recursiveschedule.RecursiveSchedule;
import com.unified.music.entities.schedule.Schedule;
import com.unified.music.entities.servicepackage.ServicePackageExtension;
import com.unified.music.entities.stepdownchargingsetting.StepdownChargingSetting;
import com.unified.music.entities.usertransactionaudit.UserTransactionAudit;
import com.unified.music.profile.dao.mapper.ProfileDAO;
import com.unified.ups.common.jms.model.JsonRequest;

@Service
public class GreetingServices {
	
	private static final String PROPERTY_DOWNLOAD_PRICE_ID = "greet.download.price.id";
	private static final String PROPERTY_RENEWAL_PRICE_ID = "greet.renewal.price.id";
	private static final String PROPERTY_RENEWAL_DURATION = "greet.renewal.duration.day";
	private static final String PROPERTY_REMINDER_OFFSET = "greet.reminder.offset.day";
	
	private static final String SYSTEM_PARA_MAX_PENDING = "GREETING_MAX_PENDING";
	private static final String SYSTEM_PARA_MAX_APPROVED = "GREETING_MAX_APPROVED";
	private static final String SYSTEM_PARA_MAX_REJECTED = "GREETING_MAX_REJECTED";
	
	private static final String CONSTANT_PERSONAL_GREETING = "Personal Greeting";
	private static final long CONSTANT_SKIP_CHARGING_DOWNLOAD_PRICE_ID = 100L;
	
	@Autowired
	CommonServices commonServices;
	
	@Autowired
	CoreDAO coreDAO;
	
	@Autowired
	ProfileDAO profileDAO;
	
	@Autowired
	PricingApiHelper pricingApiHelper;
	
    private Logger logger = LoggerFactory.getLogger(this.getClass());

    // Public with return values
    
    public Optional<String> getLatestDownloadTransactionIdIfSkipCharging(long msisdn, long greetingId) throws SQLException, ApiException {
    	Greeting selected = profileDAO.getGreetingMapper().getById(greetingId);
    	
        // Skip charging if requested when insert greeting
        if(selected.getDownloadPrice().getId().equals(CONSTANT_SKIP_CHARGING_DOWNLOAD_PRICE_ID)) {
        	return Optional.of(selected.getTransactionId());
        } else {
        	return Optional.empty();
        }
    }
    
    // Public methods    
    public void initDownloadAuditAndSMSByExistingGreetingAction(long msisdn, int serviceId, long greetingId,
    		UserTransactionAudit audit, JsonRequest request, StepdownInfoBeanParam stepdownInfoBeanParam) throws SQLException, ApiException{

    	initGenericAuditOnlyByExistingGreetingAction(msisdn, serviceId, greetingId, audit);
    	initGenericSMSOnlyByExistingGreetingAction(msisdn, serviceId, greetingId, request);

    	Greeting selected = profileDAO.getGreetingMapper().getById(greetingId);
    	if(selected != null) {
            Price downloadPrice = coreDAO.getPriceMapper().getById(selected.getDownloadPrice().getId());
        	audit.setPriceId(downloadPrice.getId().intValue());
            audit.setPriceAmount(downloadPrice.getValue());
			request.params().setServiceParam4("" + downloadPrice.getValue());
			
			long durationInDay = downloadDurationInDay(selected);
	        audit.setDurationInDay((int) durationInDay);
	        
	        boolean isOriginalPrice = selected.getDayLifecycle().equals((int)durationInDay);
	        audit.setOriginalPrice(isOriginalPrice);
	    	request.params().getServiceParams().put("isOriginalPrice", isOriginalPrice);
	        request.params().getServiceParams().put("downloadDayLifecycle", durationInDay);
	        
//			if(selected.getDayLifecycle().equals((int)durationInDay)) {
//				audit.setOriginalPrice(true);
//				audit.setDurationInDay(selected.getDayLifecycle());	
//			} else {
//				audit.setOriginalPrice(false);
//				audit.setDurationInDay((int)durationInDay);
//			}
//			request.params().getServiceParams().put("isOriginalPrice", true);
//			request.params().getServiceParams().put("downloadDayLifecycle", selected.getDayLifecycle());
			
            if(stepdownInfoBeanParam != null && stepdownInfoBeanParam.getExtendDuration() != null) {
            	audit.setOriginalPrice(false);
            	audit.setDurationInDay(stepdownInfoBeanParam.getExtendDuration());
            	Date newExpiry = DateUtils.addDays(new Date(), stepdownInfoBeanParam.getExtendDuration());
				request.params().setServiceParam3(DateConverter.convertDateToStringWithUpsDateTimeFormat(newExpiry));
				request.params().getServiceParams().put("isOriginalPrice", false);
                request.params().getServiceParams().put("downloadDayLifecycle", stepdownInfoBeanParam.getExtendDuration());	
            }
    	}
    }
    
    private long downloadDurationInDay(Greeting greeting){
    	return ChronoUnit.DAYS.between(
    			greeting.getRecordCreateDate().toInstant().atZone(ZoneId.systemDefault()).toLocalDate(), 
        		greeting.getExpiryDate().toInstant().atZone(ZoneId.systemDefault()).toLocalDate());
    }
    
    public void initRenewAuditAndSMSByExistingGreetingAction(long msisdn, int serviceId, long greetingId,
    		Long renewalId, UserTransactionAudit audit, JsonRequest request, StepdownInfoBeanParam stepdownInfoBeanParam) throws SQLException, ApiException{
    	
    	initGenericAuditOnlyByExistingGreetingAction(msisdn, serviceId, greetingId, audit);
    	initGenericSMSOnlyByExistingGreetingAction(msisdn, serviceId, greetingId, request);

    	Greeting selected = profileDAO.getGreetingMapper().getById(greetingId);
    	if(selected != null && renewalId != null) {
			List<Renewal> renewalList = profileDAO.getGreetingRenewalMapper().getByGreetingId(selected.getId());
        	List<Renewal> renewalMatched = renewalList.stream().filter(r -> renewalId.equals(r.getId())).collect(Collectors.toList());
        	if(!renewalMatched.isEmpty()) {
        		audit.setTransactionId(renewalMatched.get(0).getTransactionId());
        		Price callbackRenewalPrice = coreDAO.getPriceMapper().getById(renewalMatched.get(0).getRenewalPrice().getId());
        		audit.setPriceId(callbackRenewalPrice.getId().intValue());
                audit.setPriceAmount(callbackRenewalPrice.getValue());
                request.params().setServiceParam5("" + callbackRenewalPrice.getValue());
    			// May overwrite
    			request.params().getServiceParams().put("isOriginalPrice", true);
    			request.params().getServiceParams().put("renewalDayLifecycle", selected.getDayLifecycle());
                if(stepdownInfoBeanParam != null && stepdownInfoBeanParam.getExtendDuration() != null) {
                	audit.setOriginalPrice(false);
                	audit.setDurationInDay(stepdownInfoBeanParam.getExtendDuration());
                    Date newExpiry = DateUtils.addDays(new Date(), stepdownInfoBeanParam.getExtendDuration());
    				request.params().setServiceParam3(DateConverter.convertDateToStringWithUpsDateTimeFormat(newExpiry));
                    request.params().getServiceParams().put("isOriginalPrice", false);
    				request.params().getServiceParams().put("renewalDayLifecycle", stepdownInfoBeanParam.getExtendDuration());
                }	 
        	}
    	}
    }
    
    public void initGenericAuditOnlyByExistingGreetingAction(long msisdn, int serviceId, long greetingId, UserTransactionAudit audit) throws SQLException, ApiException{
    	// Set audit & SMS for request values first, not dependent on greeting table 
    	audit.setServiceId(serviceId);
        audit.setActionItemName(CONSTANT_PERSONAL_GREETING);
    	
    	Greeting selected = profileDAO.getGreetingMapper().getById(greetingId);
    	if(selected != null) {
    		int servicePackageId = getServicePackageIdFromProfile(msisdn, serviceId);
        	audit.setServicePackageId(servicePackageId);
    		audit.setActionItemId("" + selected.getId());
    	}
    }
    
    public void initGenericSMSOnlyByExistingGreetingAction(long msisdn, int serviceId, long greetingId, JsonRequest request) throws SQLException, ApiException{
    	request.params().setServiceParam2(CONSTANT_PERSONAL_GREETING);
    	Greeting selected = profileDAO.getGreetingMapper().getById(greetingId);
    	if(selected != null) {
            Price downloadPrice = coreDAO.getPriceMapper().getById(selected.getDownloadPrice().getId());
            Price renewalPrice = coreDAO.getPriceMapper().getById(selected.getRenewalPrice().getId());
            
            request.params().setServiceParam("" + selected.getId());
            
            if(selected.getExpiryDate() != null){
            	request.params().setServiceParam3(DateConverter.convertDateToStringWithUpsDateTimeFormat(selected.getExpiryDate()));
            }
            
            request.params().setServiceParam4("" + downloadPrice.getValue());
            request.params().setServiceParam5("" + renewalPrice.getValue());
            request.params().getServiceParams().put("serviceParams7", selected.getDayLifecycle() != null ? selected.getDayLifecycle() : "");
            
            int servicePackageId = getServicePackageIdFromProfile(msisdn, serviceId);
            ProfileExtension profileExt = profileDAO.getProfileExtensionMapper().getByProfileMsisdnServiceIdAndServicePackageId(msisdn, serviceId, servicePackageId);
        	request.params().getServiceParams().put("setAsDefault", profileExt.isGreetingAsDefault());
    	}
    }
    
    public void initRejectedReasonAudit(String rejectedReason, JsonRequest request) throws ApiException{
    	ObjectMapper objectMapper = new ObjectMapper();
		try {
			JsonNode jsonNode = objectMapper.readTree(rejectedReason).get("rejectedReason");
			jsonNode.fields().forEachRemaining(jsonEntry -> {
				request.params().getServiceParams().put("rejectedReason-" + jsonEntry.getKey(), jsonNode.get(jsonEntry.getKey()).textValue());
			});
		} catch (IOException e) {
			throw new ValueInvalidException().set(ApiException.Metadata.VALUE, rejectedReason);
		}
    }
    
    public void initProvisionJSONRequest(long msisdn, long greetingId, JsonRequest request) throws Exception {
    	Greeting selected = getByIdValidated(msisdn, greetingId);
    	request.params().getServiceParams().put("approvedGreetingTimestamp", DateConverter.convertDateToStringWithUpsDateTimeFormat(selected.getApprovedDate()));
    }
    
    public boolean determineSendReminderSMS(long msisdn, int serviceId, long greetingId, long channelId) throws SQLException, ApiException {
    	Greeting selected = getByIdValidated(msisdn, greetingId);
    	if(selected.getServiceId() != serviceId) {
    		throw new UnrelatedServiceException().set(ApiException.Metadata.ENTITY_NAME, Greeting.class.getSimpleName())
    			.set(ApiException.Metadata.ID, greetingId).set(ApiException.Metadata.CODE, serviceId);
    	}
    	
    	return selected.getReminderDate()
    			.toInstant().atZone(ZoneId.systemDefault()).toLocalDate()
    			.isEqual(LocalDate.now());
    }
    
    public void setGreetingAsDefaultAction(long msisdn, int serviceId, long greetingId) throws SQLException, ApiException {
    	ProfileExtension selected = Optional.ofNullable(profileDAO.getProfileExtensionMapper().getByProfileMsisdnAndServiceId(msisdn, serviceId))
    			.orElseThrow(() -> new ProfileNotFoundException().set(ApiException.Metadata.MSISDN, msisdn));
    	selected.setGreetingAsDefault(true);
    	
    	Greeting selectedGreeting = getByIdValidated(msisdn, greetingId);
    	selected.setDefaultGreeting(selectedGreeting);
    	profileDAO.getProfileExtensionMapper().update(selected);
    }
    
    public void unsetGreetingAsDefaultAction(long msisdn, int serviceId, long greetingId) throws SQLException, ApiException{
    	ProfileExtension selected = Optional.ofNullable(profileDAO.getProfileExtensionMapper().getByProfileMsisdnAndServiceId(msisdn, serviceId))
    			.orElseThrow(() -> new ProfileNotFoundException().set(ApiException.Metadata.MSISDN, msisdn));
    	selected.setGreetingAsDefault(false);
    	
    	Greeting selectedGreeting = getByIdValidated(msisdn, greetingId);
    	selected.setDefaultGreeting(selectedGreeting);
    	profileDAO.getProfileExtensionMapper().update(selected);
    }
    
    public void suspendAction(long msisdn, long greetingId) throws SQLException, ApiException {
    	Greeting selected = getByIdValidated(msisdn, greetingId);
    	profileDAO.getGreetingMapper().suspend(selected);
    }
    
    public void deactivateAction(long msisdn, long greetingId) throws SQLException, ApiException{
    	Greeting selected = getByIdValidated(msisdn, greetingId);
    	profileDAO.getGreetingMapper().deactivate(selected);
    }
    
    public void activateAction(long msisdn, long greetingId) throws SQLException, ApiException{
    	Greeting selected = getByIdValidated(msisdn, greetingId);
    	profileDAO.getGreetingMapper().activate(selected);
    }
    
    public void enableAction(long msisdn, long greetingId) throws SQLException, ApiException{
    	Greeting selected = getByIdValidated(msisdn, greetingId);
    	selected.setEnabled(true);
    	profileDAO.getGreetingMapper().enableOrDisable(selected);
    }
    
    public void disableAction(long msisdn, long greetingId) throws SQLException, ApiException{
    	Greeting selected = getByIdValidated(msisdn, greetingId);
    	selected.setEnabled(false);
    	profileDAO.getGreetingMapper().enableOrDisable(selected);
    }
    
    public void deleteAction(long msisdn, int serviceId, long greetingId) throws SQLException, ApiException {
    	Greeting selected = getByIdValidated(msisdn, greetingId);
    	
		// Ensure all setting of greeting is reseted to null and disable greeting
    	Greeting resetGreetingObject = new Greeting();
    	for(RecursiveSchedule i : profileDAO.getRecursiveScheduleMapper().getByProfileMsisdnAndServiceId(msisdn, serviceId)) {
    		if(selected.getId().equals(i.getGreetingId())) {
    			i.setGreetingEnabled(false);
        		i.setGreeting(resetGreetingObject);
        		profileDAO.getRecursiveScheduleMapper().update(i);	
    		}
    	}
    	for(Schedule i : profileDAO.getScheduleMapper().getByProfileMsisdnAndServiceId(msisdn, serviceId)) {
    		if(selected.getId().equals(i.getGreetingId())) {
	    		i.setGreetingEnabled(false);
	    		i.setGreeting(resetGreetingObject);
	    		profileDAO.getScheduleMapper().update(i);
    		}
    	}
    	for(CallerGroup i : profileDAO.getCallerGroupMapper().getByProfileMsisdnAndServiceId(msisdn, serviceId)) {
    		if(selected.getId().equals(i.getGreetingId())) {
    			i.setGreetingEnabled(false);
    			i.setGreeting(resetGreetingObject);
    			profileDAO.getCallerGroupMapper().update(i);
    		}
    	}
    	for(CallerList i : profileDAO.getCallerListMapper().getByProfileMsisdnAndServiceId(msisdn, serviceId)) {
    		if(selected.getId().equals(i.getGreetingId())) {
	    		i.setGreetingEnabled(false);
	    		i.setGreeting(resetGreetingObject);
	    		profileDAO.getCallerListMapper().update(i);	
    		}
    	}
//    	for(Prefix i : profileDAO.getPrefixMapper().getByProfileMsisdnAndServiceId(msisdn, serviceId)) {
//	    		i.setGreetingEnabled(false);
//	    		profileDAO.getPrefixMapper().update(i);
//    	}
    	
    	ProfileExtension profileExt = profileDAO.getProfileExtensionMapper().getByProfileMsisdnAndServiceId(msisdn, serviceId);
    	if(profileExt != null && selected.getId().equals(profileExt.getDefaultGreetingId())) {
        	profileExt.setGreetingAsDefault(false);
        	profileExt.setDefaultGreeting(resetGreetingObject);
        	profileDAO.getProfileExtensionMapper().update(profileExt);
    	}

        // Delete the record at greeting renewal table
        profileDAO.getGreetingRenewalMapper().deleteByGreetingId(greetingId);

        // Delete and archive the record at greeting table
        profileDAO.getGreetingMapper().deleteById(greetingId);
    	profileDAO.getGreetingMapper().archive(selected);
    }
    
    public void rejectOrOverwriteAction(long msisdn, int serviceId, long greetingId, String rejectedReason) throws Exception {
    	
    	Greeting selected = getByIdValidated(msisdn, greetingId);
    	
    	if (selected.getApprovalStatus() == ApprovalStatus.PENDING) {
    		int rejectedCount = profileDAO.getGreetingMapper().countFilteredForAPI(msisdn, serviceId, ApprovalStatus.REJECTED);
    		if(rejectedCount >= getMaxRejectedLimit()) {
    			logger.info("Greeting reached max limit for rejected: {}", rejectedCount);
        		deleteAndArchiveOldestGreetingByApprovalStatus(msisdn, serviceId, ApprovalStatus.REJECTED);
        	}
    		rejectPendingGreeting(msisdn, greetingId, rejectedReason);
    	}
    	
    }

    public void approveAction(String referenceId, long msisdn, int serviceId, long greetingId, HttpServletRequest httpServletRequest, UserTransactionAudit audit, JsonRequest request) throws Exception {
    	
    	Greeting selected = getByIdValidated(msisdn, greetingId);
    	
//    	if(selected.getApprovalStatus() == ApprovalStatus.APPROVED) {
//    		int approvedCount = profileDAO.getGreetingMapper().countFilteredForAPI(msisdn, serviceId, ApprovalStatus.APPROVED);
//    		if(approvedCount >= getMaxApprovedLimit()) {
//    			logger.info("Greeting reached max limit for approved: {}", approvedCount);
//    			deleteAndArchiveOldestGreetingByApprovalStatus(msisdn, serviceId, ApprovalStatus.APPROVED);
//            	approvePendingGreeting(referenceId, msisdn, serviceId, greetingId);
//        	}
//    	} else if(selected.getApprovalStatus() == ApprovalStatus.PENDING) {
//    		approvePendingGreeting(referenceId, msisdn, serviceId, greetingId);
//    	}
    	
    	// delete only if charging is success and requires overwrite
    	if(selected.getApprovalStatus() == ApprovalStatus.PENDING) {
    		approvePendingGreeting(referenceId, msisdn, serviceId, greetingId, httpServletRequest, audit, request);
    	}
    	
    }
    
    public Long insertOrOverwritePendingAction(long msisdn, int serviceId, GreetingBeanParam greetingBeanParam, RenewalBeanParam renewalBeanParam, StepdownInfoBeanParam stepdownInfoBeanParam) throws Exception {
    	
    	int pendingCount = profileDAO.getGreetingMapper().countFilteredForAPI(msisdn, serviceId, ApprovalStatus.PENDING);
		if(pendingCount >= getMaxPendingLimit()) {
			logger.info("Greeting reached max limit for pending: {}", pendingCount);
			deleteAndArchiveOldestGreetingByApprovalStatus(msisdn, serviceId, ApprovalStatus.PENDING);
    	}
    	
    	return insertGreeting(msisdn, serviceId, greetingBeanParam, renewalBeanParam, stepdownInfoBeanParam);
    }
    
    public void retryRenewalChargingAction(String referenceId, long msisdn, Integer channelId, long greetingId, StepdownInfoBeanParam stepdownInfoBeanParam) throws Exception{
    	Greeting selected = profileDAO.getGreetingMapper().getById(greetingId);
        
    	Renewal lastRenewal = selected.getRenewalList().stream()
                .sorted(Comparator.comparing(Renewal::getId).reversed()).collect(Collectors.toList()).get(0);
    	
    	Optional<Boolean> stepdownInfoBeanParamHasValue = Optional.ofNullable(stepdownInfoBeanParam).map(input -> 
		input.getExtendDuration() != null && input.getExtendDuration() != 0 && 
		input.getPriceId() != null && input.getPriceId() != 0);

    	boolean isOriginalPrice = true;
		if(stepdownInfoBeanParamHasValue.isPresent() && stepdownInfoBeanParamHasValue.get()) {
			selected.setDayLifecycle(stepdownInfoBeanParam.getExtendDuration());
			selected.setRenewalPrice(coreDAO.getPriceMapper().getById(stepdownInfoBeanParam.getPriceId()));
			isOriginalPrice = false;
		}
    	
    	ChargingQueue chargingQueue = new ChargingQueue();
        chargingQueue.setProfileMsisdn(msisdn);
        chargingQueue.setTransactionId(lastRenewal.getTransactionId());
        Price price = coreDAO.getPriceMapper().getById(lastRenewal.getRenewalPrice().getId());
        chargingQueue.setExternalBillId(price.getExternalId());
        chargingQueue.setActionCode(UpsMappingHelper.mapActionCode(ActionCode.RENEW_GREETING.getCode()));
        chargingQueue.setGreetingId(selected.getId());
        chargingQueue.setRenewalId(lastRenewal.getId());
        chargingQueue.setPriceId(lastRenewal.getRenewalPrice().getId());
        chargingQueue.setPriceDescription(lastRenewal.getRenewalPriceDescription());
        chargingQueue.setPriceValue(lastRenewal.getRenewalPriceValue());
        chargingQueue.setChannel(MusicSuiteConstants.CHANNEL_ID_TO_CODE_MAP.get(Optional.ofNullable(channelId).orElse(1).longValue()));
        chargingQueue.setReserved2("" + selected.getDayLifecycle());
        chargingQueue.setReserved3("" + isOriginalPrice);
        
        profileDAO.getChargingQueueMapper().insert(chargingQueue);
        
        Profile profile = profileDAO.getProfileMapper().getByMsisdn(msisdn);
        Price renewalPrice = coreDAO.getPriceMapper().getById(selected.getRenewalPrice().getId());
    	ChargingHelper chargingHelperObj = new ChargingHelper.Builder(referenceId)
        		.withRequestId(chargingQueue.getTransactionId())
        		.withMsisdn(msisdn)
        		.withActionCode(UpsMappingHelper.mapActionCode(ActionCode.RENEW_GREETING.getCode()))
        		.withPriceValue(renewalPrice.getValue())
        		.withPriceDescription(renewalPrice.getDescription())
        		.withBillId(chargingQueue.getExternalBillId())
        		.withItemId("" + selected.getId())
        		.withItemDesc(CONSTANT_PERSONAL_GREETING)
        		.withAdditionalData3("" + UpsMappingHelper.getByChannelId(channelId))
        		.withAdditionalData4("" + profile.getSubType())
        		.withAdditionalData7("" + isOriginalPrice)
        		.build();
    	
        boolean chargingResponse = ChargingHelper.forwardForCharging(chargingHelperObj);
        logger.info("Response from charging helper: {}", chargingResponse);

        if(chargingResponse){
            profileDAO.getChargingQueueMapper().markAsSuccess(chargingQueue);
        }
        else {
            profileDAO.getChargingQueueMapper().markAsFailed(chargingQueue);
        }
    }
    
    public void insertRenewalAction(String referenceId, long msisdn, int serviceId, long greetingId, Integer channelId, ErrorCodeBeanParam errorCodeBeanParam, StepdownInfoBeanParam stepdownInfoBeanParam, UserTransactionAudit audit, JsonRequest request) throws Exception {
    	Greeting selected = getByIdValidated(msisdn, greetingId);
    	
    	boolean isOriginalPrice = processStepdownRenewAttempt(referenceId, selected, ActionCode.RENEW_GREETING_ATTEMPT, stepdownInfoBeanParam, audit, request);
    	
    	Renewal greetingRenewal = new Renewal();
    	greetingRenewal.setRenewalDate(new Date());
        greetingRenewal.setRenewalChannel(MusicSuiteConstants.CHANNEL_ID_TO_CODE_MAP.get(Optional.ofNullable(channelId).orElse(1).longValue()));
        Price downloadPrice = coreDAO.getPriceMapper().getById(selected.getDownloadPrice().getId());
        Price renewalPrice = coreDAO.getPriceMapper().getById(selected.getRenewalPrice().getId());
        greetingRenewal.getRenewalPrice().setId(renewalPrice.getId());
        greetingRenewal.setRenewalPriceDescription(renewalPrice.getDescription());
        greetingRenewal.setRenewalPriceValue(renewalPrice.getValue());
        
        audit.setPriceId(renewalPrice.getId().intValue());
        audit.setPriceAmount(renewalPrice.getValue());
        audit.setTransactionId(greetingRenewal.getTransactionId());
        audit.setOriginalPrice(isOriginalPrice); 
        audit.setDurationInDay(selected.getDayLifecycle());
        
        request.params().setServiceParam4("" + downloadPrice.getValue());
        request.params().setServiceParam5("" + renewalPrice.getValue());
        request.params().getServiceParams().put("serviceParams7", selected.getDayLifecycle() != null ? selected.getDayLifecycle() : "");
        request.params().getServiceParams().put("isOriginalPrice", isOriginalPrice);
        
        if(errorCodeBeanParam.getErrorCode() != null){
            greetingRenewal.setErrorCode(errorCodeBeanParam.getErrorCode());
            greetingRenewal.setErrorDescription(errorCodeBeanParam.getErrorDescription());
            logger.info("Charging is skipped because already have error code for greeting renewal: {}", greetingRenewal);
        }
        
        selected.setRenewalList(new ArrayList<>(Arrays.asList(greetingRenewal)));

        profileDAO.getGreetingRenewalMapper().insertByGreeting(selected);
        
        if(errorCodeBeanParam.getErrorCode() != null && errorCodeBeanParam.getErrorCode() == ErrorCode.SUCCESS.getValue()) {
        	Date expiryDate = calculateExpiryDateForRenewal(selected);
        	Date reminderDate = calculateReminderDate(expiryDate, msisdn, serviceId);
        	
        	selected.setExpiryDate(expiryDate);
        	selected.setReminderDate(reminderDate);
        	
        	profileDAO.getGreetingMapper().updateRenewalInfoInGreeting(selected);
        	
        }
    }
    
    public void keepChargedFailedOrMarkInactiveAction(String transactionId, JsonRequest request) throws SQLException, ApiException {
    	Greeting selected = Optional.ofNullable(profileDAO.getGreetingMapper().getByTransactionId(transactionId))
    			.orElseThrow(() -> new ChargingCallbackTransactionIdInvalidException().set(ApiException.Metadata.VALUE, transactionId));
    	if(MusicSuiteConstants.getValueBool("KEEP_CHARGE_FAILED_GREETING")){
    		logger.info("KEEP_CHARGE_FAILED_GREETING is true, flagging content as suspended and expired today");
    		
    		Calendar reminder = Calendar.getInstance();
    		reminder.setTime(new Date());
    		reminder.add(Calendar.DATE, -1);
    		
    		selected.setActivationStatus(ActivationStatus.SUSPENDED);
    		selected.setExpiryDate(new Date());
    		selected.setReminderDate(reminder.getTime());
    		
    		profileDAO.getGreetingMapper().updateRenewalInfoInGreeting(selected);
    		
    		profileDAO.getGreetingMapper().suspend(selected);
    		
    		request.params().getServiceParams().put("keepChargedFailedContent", true);
    	}else{
    		// Disable renewal by update activation_status to inactive
    		profileDAO.getGreetingMapper().updateChargingFailedStatusById(selected.getId());
    	}
    }
    
    public void callbackUpdateAction(long msisdn, int serviceId, long greetingId, ChargingQueue chargingQueue, 
    		ErrorCodeBeanParam errorCodeBeanParam, UserTransactionAudit audit, JsonRequest request) throws SQLException, ApiException {
    	Greeting selected = getByIdValidated(msisdn, greetingId);
    	
    	selected.setErrorCode(errorCodeBeanParam.getErrorCode());
        selected.setErrorDescription(errorCodeBeanParam.getErrorDescription());
        
        int durationInDay = Integer.parseInt(chargingQueue.getReserved2());
//        Date expiryDate = DateUtils.addDays(new Date(), durationInDay);
//        selected.setReminderDate(calculateReminderDate(expiryDate, msisdn, serviceId));
//        selected.setExpiryDate(expiryDate);
        
        boolean isOriginalPrice = selected.getDayLifecycle().equals((int)durationInDay);
        audit.setOriginalPrice(isOriginalPrice);
        audit.setDurationInDay(durationInDay);
        request.params().getServiceParams().put("isOriginalPrice", isOriginalPrice);
        request.params().getServiceParams().put("downloadDayLifecycle", durationInDay);
        
        profileDAO.getGreetingMapper().callbackUpdate(selected);
        
        if(selected.isDefaultUponApproval()) {
        	setGreetingAsDefaultAction(msisdn, serviceId, greetingId);
        }
    }
    
    public void activateApprovedOrActivateApprovedAndArchiveOldestGreeting(String referenceId, long msisdn, int serviceId, long greetingId) throws Exception {
    	Greeting selected = getByIdValidated(msisdn, greetingId);

    	if(selected.getApprovalStatus() == ApprovalStatus.APPROVED) {
        	activateAction(msisdn, greetingId);
    		int approvedCount = profileDAO.getGreetingMapper().countFilteredForAPI(msisdn, serviceId, ApprovalStatus.APPROVED);
    		if(approvedCount >= getMaxApprovedLimit()) {
    			logger.info("Greeting reached max limit for approved: {}", approvedCount);
    			deleteAndArchiveOldestGreetingByApprovalStatus(msisdn, serviceId, ApprovalStatus.APPROVED);
        	}
    	}
    }
    
    public void callbackRenewalUpdateAction(long msisdn, int serviceId, long greetingId, long renewalId, 
    		ErrorCodeBeanParam errorCodeBeanParam, ChargingQueue chargingQueue, JsonRequest request) throws Exception {
    	Greeting selected = getByIdValidated(msisdn, greetingId);
    	
    	List<Renewal> matched = selected.getRenewalList().stream()
        		.filter(r -> r.getId() == renewalId).collect(Collectors.toList());
    	
        if(matched != null && !matched.isEmpty()){
        	Renewal renewal = matched.get(0);
        	renewal.setErrorCode(errorCodeBeanParam.getErrorCode());
            renewal.setErrorDescription(errorCodeBeanParam.getErrorDescription());
            
            profileDAO.getGreetingRenewalMapper().callbackUpdate(renewal);
        }
        
        if(errorCodeBeanParam.getErrorCode() != null && errorCodeBeanParam.getErrorCode() == ErrorCode.SUCCESS.getValue()) {
        	int defaultLifeCycle = selected.getDayLifecycle();
        	if(chargingQueue.getReserved2() != null) {
        		selected.setDayLifecycle(Integer.parseInt(chargingQueue.getReserved2()));
        		request.params().getServiceParams().put("serviceParams7", selected.getDayLifecycle());
        	}
        	Date expiryDate = calculateExpiryDateForRenewal(selected);
        	Date reminderDate = calculateReminderDate(expiryDate, msisdn, serviceId);
        	
        	selected.setExpiryDate(expiryDate);
        	selected.setReminderDate(reminderDate);
        	
        	request.params().setServiceParam3(DateConverter.convertDateToStringWithUpsDateTimeFormat(expiryDate));
        	
        	selected.setDayLifecycle(defaultLifeCycle);
        	profileDAO.getGreetingMapper().updateRenewalInfoInGreeting(selected);
        }
    }
    
	public void callbackDownloadStepdownCheckAndResendRequestIfStepdown(String referenceId, long msisdn, long greetingId,
			Integer channelId, ChargingQueue chargingQueue, UserTransactionAudit audit, JsonRequest request) throws SQLException, ApiException {
		Greeting selected = getByIdValidated(msisdn, greetingId);
		
		processStepdownDownloadCallback(referenceId, selected, ActionCode.PROVISION_GREETING, channelId, chargingQueue, audit, request);
	}
	
	public void callbackRenewalStepdownCheckAndResendRenewRequestIfStepdown(String referenceId, long msisdn, long greetingId,
			Integer channelId, ChargingQueue chargingQueue, JsonRequest request) throws SQLException, ApiException {
		Greeting selected = getByIdValidated(msisdn, greetingId);
		
		processStepdownRenewCallback(referenceId, selected, ActionCode.RENEW_GREETING, channelId, chargingQueue, request);
		
	}
    
    // Private methods
    private void approvePendingGreeting(String referenceId, long msisdn, int serviceId, long greetingId,
    		HttpServletRequest httpServletRequest, UserTransactionAudit audit, JsonRequest request) throws Exception {
    	Greeting selected = getByIdValidated(msisdn, greetingId);
        selected.setReviewedBy((String)MDC.get("_username"));
        
        long durationInDay = ChronoUnit.DAYS.between(
        		selected.getRecordCreateDate().toInstant().atZone(ZoneId.systemDefault()).toLocalDate(), 
        		selected.getExpiryDate().toInstant().atZone(ZoneId.systemDefault()).toLocalDate());
        audit.setTransactionId(selected.getTransactionId());
        audit.setDurationInDay((int) durationInDay);
        audit.setOriginalPrice(true);
    	request.params().getServiceParams().put("isOriginalPrice", true);
        request.params().getServiceParams().put("downloadDayLifecycle", durationInDay);
        
        Date newExpiry = DateUtils.addDays(new Date(), (int) durationInDay);
        selected.setReminderDate(calculateReminderDate(newExpiry, msisdn, serviceId));
        selected.setExpiryDate(newExpiry);
        request.params().setServiceParam3(DateConverter.convertDateToStringWithUpsDateTimeFormat(newExpiry));
        
        logger.info("Approving greeting: {}", selected.toString());
        profileDAO.getGreetingMapper().approve(selected);
        
        
        if(selected.getDownloadPrice().getId() != CONSTANT_SKIP_CHARGING_DOWNLOAD_PRICE_ID) {
        	processStepdownDownloadAttempt(referenceId, selected, ActionCode.APPROVE_GREETING, null, audit, request);
        	
        	// take duration from stepdown calculation
        	durationInDay = audit.getDurationInDay();
        	
        	// Insert charging queue
        	triggerChargingSubmitGreeting(referenceId, 
        			httpServletRequest.getHeader(MusicSuiteConstants.HEADER_LANG),
        			selected, durationInDay, true);
        } else {
        	logger.info("Skip charging due charged flag is false when insert. greeting id: {}", selected.getId());
        	if(selected.isDefaultUponApproval()) {
        		logger.info("Found request setAsDefault=true. Setting greeting as default.");
        		setGreetingAsDefaultAction(msisdn, serviceId, greetingId);
        	}
        }
    }

	private void triggerChargingSubmitGreeting(String referenceId, String langStr,
			Greeting greeting, long durationInDay, boolean isOriginalPrice) throws SQLException {
		ChargingQueue chargingQueue = new ChargingQueue();
		chargingQueue.setProfileMsisdn(greeting.getProfileMsisdn());
		chargingQueue.setTransactionId(greeting.getTransactionId());
		Price downloadPrice = coreDAO.getPriceMapper().getById(greeting.getDownloadPrice().getId());
//            Price downloadPrice = coreDAO.getPriceMapper().getById(getDefaultDownloadPriceId(msisdn, serviceId));
		chargingQueue.setExternalBillId(downloadPrice.getExternalId());
		chargingQueue.setActionCode(UpsMappingHelper.mapActionCode(ActionCode.SUBMIT_GREETING.getCode()));
		chargingQueue.setDownloadedContentId(null);
		chargingQueue.setDownloadedBundleId(null);
		chargingQueue.setGreetingId(greeting.getId());
		chargingQueue.setPriceId(downloadPrice.getId());
		chargingQueue.setPriceDescription(downloadPrice.getDescription());
		chargingQueue.setPriceValue(downloadPrice.getValue());
		chargingQueue.setChannel(MusicSuiteConstants.CHANNEL_ID_TO_CODE_MAP.get(Optional.ofNullable(greeting.getDownloadChannelId()).orElse(1).longValue()));
		chargingQueue.setCampaignId(-1);
		chargingQueue.setReserved1("" + greeting.isDefaultUponApproval());
		chargingQueue.setReserved2("" + durationInDay);
		Optional.ofNullable(langStr).ifPresent(languageStr -> {
			chargingQueue.setReserved3(!languageStr.isEmpty() ? languageStr : null);
		});
		chargingQueue.setReserved5("" + isOriginalPrice);
		profileDAO.getChargingQueueMapper().insert(chargingQueue);
		
		Profile profile = profileDAO.getProfileMapper().getByMsisdn(greeting.getProfileMsisdn());
		ChargingHelper chargingHelperObj = new ChargingHelper.Builder(referenceId)
				.withRequestId(chargingQueue.getTransactionId())
				.withMsisdn(greeting.getProfileMsisdn())
				.withActionCode(UpsMappingHelper.mapActionCode(ActionCode.SUBMIT_GREETING.getCode()))
				.withPriceValue(downloadPrice.getValue())
				.withPriceDescription(downloadPrice.getDescription())
				.withBillId(downloadPrice.getExternalId())
				.withItemId("" + greeting.getId())
				.withItemDesc(CONSTANT_PERSONAL_GREETING)
				.withAdditionalData3("" + UpsMappingHelper.getByChannelId(greeting.getDownloadChannelId()))
				.withAdditionalData4("" + profile.getSubType())
				.withAdditionalData7("" + isOriginalPrice)
				.build();
		
		boolean chargingResponse = ChargingHelper.forwardForCharging(chargingHelperObj);
		logger.info("Response from charging helper: "+chargingResponse);
		if(chargingResponse){
		    profileDAO.getChargingQueueMapper().markAsSuccess(chargingQueue);
		}
		else {
			profileDAO.getChargingQueueMapper().markAsFailed(chargingQueue);
		}
	}
    
    private void rejectPendingGreeting(long msisdn, long greetingId, String rejectedReason) throws Exception {
    	Greeting selected = getByIdValidated(msisdn, greetingId);
    	selected.setReviewedBy((String)MDC.get("_username"));
    	selected.setRejectedReason(rejectedReason);

        logger.info("Rejecting greeting: {}", selected.toString());
        profileDAO.getGreetingMapper().reject(selected);
    }

    private Long insertGreeting(long msisdn, int serviceId, GreetingBeanParam greetingBeanParam, RenewalBeanParam renewalBeanParam, StepdownInfoBeanParam stepdownInfoBeanParam) throws Exception{
    	
    	Greeting greeting = new Greeting();
        greeting.setProfileMsisdn(msisdn);
        greeting.setServiceId(serviceId);
        greeting.setFile(greetingBeanParam.getFile());
        greeting.setDownloadChannelId(greetingBeanParam.getChannelId());
        greeting.setRenewable(renewalBeanParam.getRenewable() ? true : false);
        greeting.setDayLifecycle(getDefaultRenewalDurationInDays(renewalBeanParam.getDayLifecycle(), msisdn, serviceId));
        if(stepdownInfoBeanParam.getExtendDuration() != null) {
        	greeting.setExpiryDate(DateUtils.addDays(new Date(), stepdownInfoBeanParam.getExtendDuration()));
        } else if(renewalBeanParam.getExpiryDate() != null){
        	greeting.setExpiryDate(DateConverter.convertStringToDateWithDateFormat(renewalBeanParam.getExpiryDate()));
        } else {
        	greeting.setExpiryDate(calculateExpiryDateForDownload(null, null, msisdn, serviceId));
        }
        
        greeting.setReminderDate(calculateReminderDate(greeting.getExpiryDate(), msisdn, serviceId));
        greeting.setRenewalPrice(getDefaultRenewalPrice(msisdn, serviceId));
        greeting.setDefaultUponApproval(greetingBeanParam.getSetAsDefault() ? true : false);
        
        if(greetingBeanParam.getCharged()) {
        	greeting.setDownloadPrice(stepdownInfoBeanParam.getPriceId() != null ? 
        			coreDAO.getPriceMapper().getById(stepdownInfoBeanParam.getPriceId()) : getDefaultDownloadPrice(msisdn, serviceId));
        } else {
        	logger.info("Charged flag is false. Will not charge if approved");
        	Price skipDownloadCharge = new Price();
        	skipDownloadCharge.setId(CONSTANT_SKIP_CHARGING_DOWNLOAD_PRICE_ID);
        	greeting.setDownloadPrice(skipDownloadCharge);
        }
        
        logger.info("Inserting greeting: {}", greeting);
        profileDAO.getGreetingMapper().insert(greeting);
        logger.info("Greeting ID generated: {}", greeting.getId());
        return greeting.getId();
    }
    
    /**
     * Returns whether still using original price
     * 
     * @param referenceId
     * @param greeting
     * @param actionCode
     * @param stepdownInfoBeanParam
     * @return isOriginalPrice
     * @throws SQLException
     * @throws ApiException
     */
    private boolean processStepdownDownloadAttempt(String referenceId, Greeting greeting, ActionCode actionCode ,
    		StepdownInfoBeanParam stepdownInfoBeanParam, UserTransactionAudit audit, JsonRequest request) throws SQLException, ApiException {
    	if(stepdownInfoBeanParam != null && 
    			stepdownInfoBeanParam.getExtendDuration() != null &&
    			stepdownInfoBeanParam.getPriceId() != null && stepdownInfoBeanParam.getPriceId() != 0) {
    		logger.info("stepdownInfoBeanParam not NULL, retrieving charging info. stepdownInfoBeanParam = {}", stepdownInfoBeanParam); 
    		Price stepdownDownloadPrice = coreDAO.getPriceMapper().getById(stepdownInfoBeanParam.getPriceId());
    		if(stepdownDownloadPrice != null) {
    			Date newExpiry = DateUtils.addDays(new Date(), stepdownInfoBeanParam.getExtendDuration());
    			
    			greeting.setDownloadPrice(stepdownDownloadPrice);
				greeting.setReminderDate(calculateReminderDate(newExpiry, greeting.getProfileMsisdn(), greeting.getServiceId()));
				greeting.setExpiryDate(newExpiry);
				profileDAO.getGreetingMapper().refreshForStepdown(greeting);
    			
    			audit.setPriceId(stepdownDownloadPrice.getId().intValue());
				audit.setPriceAmount(stepdownDownloadPrice.getValue());
				audit.setDurationInDay(stepdownInfoBeanParam.getExtendDuration());
				
				request.params().setServiceParam3(DateConverter.convertDateToStringWithUpsDateTimeFormat(newExpiry));
				request.params().setServiceParam4("" + stepdownDownloadPrice.getValue());
				request.params().getServiceParams().put("downloadDayLifecycle", stepdownInfoBeanParam.getExtendDuration());
    			return false;
    		}
    	} else {
			Optional<PricingApiHelper.PricingStepdownDTO> pricingApiResponse = pricingApiHelper.checkAndCallPricingApiStepdown(
					referenceId, greeting.getProfileMsisdn(), actionCode, greeting.getDownloadPrice().getId(),
					greeting.getExpiryDate(), greeting.getDayLifecycle(), null);
			if(pricingApiResponse.isPresent()) {
				if(pricingApiResponse.get().getResultCode() == ErrorCode.SUCCESS.getValue()) {
					Price stepdownDownloadPrice = coreDAO.getPriceMapper().getById(pricingApiResponse.get().getStepdownChargingSetting().getNextStepPriceId());
					if(stepdownDownloadPrice != null) {
						Date newExpiry = DateUtils.addDays(new Date(), pricingApiResponse.get().getStepdownChargingSetting().getNextStepDuration());
		    			
		    			greeting.setDownloadPrice(stepdownDownloadPrice);
						greeting.setReminderDate(calculateReminderDate(newExpiry, greeting.getProfileMsisdn(), greeting.getServiceId()));
						greeting.setExpiryDate(newExpiry);
						profileDAO.getGreetingMapper().refreshForStepdown(greeting);
						
						audit.setPriceId(stepdownDownloadPrice.getId().intValue());
						audit.setPriceAmount(stepdownDownloadPrice.getValue());
						audit.setDurationInDay(pricingApiResponse.get().getStepdownChargingSetting().getNextStepDuration());

						request.params().setServiceParam3(DateConverter.convertDateToStringWithUpsDateTimeFormat(newExpiry));
						request.params().setServiceParam4("" + stepdownDownloadPrice.getValue());
						request.params().getServiceParams().put("downloadDayLifecycle", pricingApiResponse.get().getStepdownChargingSetting().getNextStepDuration());
						return false;
					}
				} else {
					logger.info("Pricing API returned error code: {}. message: {}", 
							pricingApiResponse.get().getResultCode(), pricingApiResponse.get().getMessage());
				}
			}
    	}
    	return true;
    }
    
    private void processStepdownDownloadCallback(String referenceId, Greeting greeting, ActionCode actionCode, 
    		Integer channelId, ChargingQueue chargingQueue, UserTransactionAudit audit,JsonRequest request) throws SQLException, ApiException {
		Optional<PricingApiHelper.PricingStepdownDTO> pricingApiResponse = pricingApiHelper.checkAndCallPricingApiStepdown(
				referenceId, greeting.getProfileMsisdn(), actionCode, greeting.getDownloadPrice().getId(),
				greeting.getExpiryDate(), Integer.parseInt(chargingQueue.getReserved2()), greeting.getId());
		if(pricingApiResponse.isPresent()) {
			if(pricingApiResponse.get().getResultCode() == ErrorCode.SUCCESS.getValue()) {
				Price stepdownDownloadPrice = coreDAO.getPriceMapper().getById(pricingApiResponse.get().getStepdownChargingSetting().getNextStepPriceId());
				if(stepdownDownloadPrice != null) {
					request.params().getServiceParams().put("immediate_after_low_balance", true);
					greeting.setDownloadPrice(stepdownDownloadPrice);
					spawnThreadToReinsert(referenceId, greeting, actionCode, pricingApiResponse.get().getStepdownChargingSetting(),
							channelId, chargingQueue);
				}
			} else {
				request.params().getServiceParams().put("finalStepdown", true);
				if(pricingApiResponse.get().getResultCode() == ErrorCode.PRICING_API_REQUEST_VALIDATION_FAIL.getValue()) {
					logger.info("Request sent to pricing API is invalid. Skipping step down.");	
				} else if (pricingApiResponse.get().getResultCode() == ErrorCode.PRICING_API_RESPONSE_EMPTY.getValue()) {
					logger.info("Empty response retrieved from pricing API. Skipping step down.");
				} else if(pricingApiResponse.get().getResultCode() == ErrorCode.PRICING_API_USER_LOW_BALANCE.getValue()) {
					logger.info("User has lower balance than all available step down. Skipping step down.");
				}
			}
		}
    }

	private boolean processStepdownRenewAttempt(String referenceId, Greeting greeting, ActionCode actionCode,
			StepdownInfoBeanParam stepdownInfoBeanParam, UserTransactionAudit audit, JsonRequest request) throws SQLException, ApiException {
		
		audit.setOriginalPrice(true);
		request.params().getServiceParams().put("isOriginalPrice", true);
		
    	if(stepdownInfoBeanParam != null && 
    			stepdownInfoBeanParam.getExtendDuration() != null &&
    			stepdownInfoBeanParam.getPriceId() != null && stepdownInfoBeanParam.getPriceId() != 0) {
    		logger.info("stepdownInfoBeanParam not NULL, retrieving charging info. stepdownInfoBeanParam = {}", stepdownInfoBeanParam);
    		Price stepdownRenewPrice = coreDAO.getPriceMapper().getById(stepdownInfoBeanParam.getPriceId());
    		if(stepdownRenewPrice != null) {
    			greeting.setDayLifecycle(stepdownInfoBeanParam.getExtendDuration());
    			greeting.setRenewalPrice(stepdownRenewPrice);
    			audit.setPriceId(stepdownRenewPrice.getId().intValue());
    			audit.setPriceAmount(stepdownRenewPrice.getValue());
    			audit.setOriginalPrice(false);
    			audit.setDurationInDay(stepdownInfoBeanParam.getExtendDuration());
    			Date newExpiry = DateUtils.addDays(new Date(), stepdownInfoBeanParam.getExtendDuration());
				request.params().setServiceParam3(DateConverter.convertDateToStringWithUpsDateTimeFormat(newExpiry));
				request.params().setServiceParam5("" + stepdownRenewPrice.getValue());
				request.params().getServiceParams().put("isOriginalPrice", false);
				request.params().getServiceParams().put("renewalDayLifecycle", stepdownInfoBeanParam.getExtendDuration());
    			return false;
    		}
    	} else {
			Optional<PricingApiHelper.PricingStepdownDTO> pricingApiResponse = pricingApiHelper.checkAndCallPricingApiStepdown(
					referenceId, greeting.getProfileMsisdn(), actionCode, greeting.getRenewalPrice().getId(),
					greeting.getExpiryDate(), greeting.getDayLifecycle(), greeting.getId());
			if(pricingApiResponse.isPresent()) {
				if(pricingApiResponse.get().getResultCode() == ErrorCode.SUCCESS.getValue()) {
					Price stepdownRenewPrice = coreDAO.getPriceMapper().getById(pricingApiResponse.get().getStepdownChargingSetting().getNextStepPriceId());
					if(stepdownRenewPrice != null) {
						greeting.setDayLifecycle(pricingApiResponse.get().getStepdownChargingSetting().getNextStepDuration());
		    			greeting.setRenewalPrice(stepdownRenewPrice);
		    			audit.setPriceId(stepdownRenewPrice.getId().intValue());
						audit.setPriceAmount(stepdownRenewPrice.getValue());
						audit.setDurationInDay(pricingApiResponse.get().getStepdownChargingSetting().getNextStepDuration());
						Date newExpiry = DateUtils.addDays(new Date(), pricingApiResponse.get().getStepdownChargingSetting().getNextStepDuration());
						request.params().setServiceParam3(DateConverter.convertDateToStringWithUpsDateTimeFormat(newExpiry));
						request.params().setServiceParam5("" + stepdownRenewPrice.getValue());
						request.params().getServiceParams().put("renewalDayLifecycle", pricingApiResponse.get().getStepdownChargingSetting().getNextStepDuration());
						return false;
					}
				} else {
					logger.info("Pricing API returned error code: {}. message: {}", 
							pricingApiResponse.get().getResultCode(), pricingApiResponse.get().getMessage());
				}
			}
    	}
    	return true;
    }
	
	private void processStepdownRenewCallback(String referenceId, Greeting greeting, ActionCode actionCode, 
			Integer channelId, ChargingQueue chargingQueue, JsonRequest request) throws SQLException, ApiException {
		
		Optional<Renewal> currentRenewal = greeting.getRenewalList().stream()
				.max(Comparator.comparing(Renewal::getRenewalDate));
		logger.info("currentRenewal: {}", currentRenewal);
		
		Optional<PricingApiHelper.PricingStepdownDTO> pricingApiResponse = pricingApiHelper.checkAndCallPricingApiStepdown(
				referenceId, greeting.getProfileMsisdn(), actionCode, 
				currentRenewal.isPresent() ? currentRenewal.get().getRenewalPrice().getId() : greeting.getRenewalPrice().getId(),
				greeting.getExpiryDate(), Integer.parseInt(chargingQueue.getReserved2()), greeting.getId());
		if(pricingApiResponse.isPresent()) {
			if(pricingApiResponse.get().getResultCode() == ErrorCode.SUCCESS.getValue()) {
				Price stepdownRenewPrice = coreDAO.getPriceMapper().getById(pricingApiResponse.get().getStepdownChargingSetting().getNextStepPriceId());
				if(stepdownRenewPrice != null) {
	    			greeting.setRenewalPrice(stepdownRenewPrice);
//	    			request.params().getServiceParams().put("serviceParams7", pricingApiResponse.get().getStepdownChargingSetting().getNextStepDuration());
//	    			request.params().getServiceParams().put("renewalDayLifeCycle", pricingApiResponse.get().getStepdownChargingSetting().getNextStepDuration());
	    			spawnThreadToReinsert(referenceId, greeting, actionCode, pricingApiResponse.get().getStepdownChargingSetting(),
	    					channelId, chargingQueue);
				}
			} else { 
				request.params().getServiceParams().put("finalStepdown", true);
				if(pricingApiResponse.get().getResultCode() == ErrorCode.PRICING_API_REQUEST_VALIDATION_FAIL.getValue()) {
					logger.info("Request sent to pricing API is invalid. Skipping step down.");	
				} else if (pricingApiResponse.get().getResultCode() == ErrorCode.PRICING_API_RESPONSE_EMPTY.getValue()) {
					logger.info("Empty response retrieved from pricing API. Skipping step down.");
				} else if(pricingApiResponse.get().getResultCode() == ErrorCode.PRICING_API_USER_LOW_BALANCE.getValue()) {
					logger.info("User has lower balance than all available step down. Skipping step down.");
				}
			} 
		}
    }
	
    private void spawnThreadToReinsert(String referenceId, Greeting greeting, ActionCode actionCode,
			StepdownChargingSetting stepdownChargingSetting, Integer channelId, ChargingQueue chargingQueue) {
    	Runnable stepdownDownload = new Runnable() {
			@Override
			public void run() {
				
				try{
    				logger.info("Stepdown settings found, trigger immediate stepdown");
    				
    				if(actionCode == ActionCode.RENEW_GREETING) {
    					Response response = commonServices.musicSuiteGreetingEndpoint.insertRenewalByService(
    							referenceId + "-" + stepdownChargingSetting.getNextStepPriceId() + "-" + stepdownChargingSetting.getNextStepDuration(),
            					coreDAO.getServiceMapper().getById(greeting.getServiceId()).getCode(),
            					greeting.getProfileMsisdn(), greeting.getId(), channelId, 
            					null, null, stepdownChargingSetting.getNextStepPriceId(), stepdownChargingSetting.getNextStepDuration());
            			
    					if(response != null) {
        					response.bufferEntity();
                			ApiResponse stepdownTriggerResult = response.readEntity(ApiResponse.class);
                						                                			
                			logger.info("Response from immediate trigger stepdown: {}", stepdownTriggerResult);	
        				}
    					
    				} else if (actionCode == ActionCode.PROVISION_GREETING){
    					
    					// Modify existing greeting object
    					greeting.setTransactionId(UUID.randomUUID().toString());
    					Optional<Price> stepdownPrice = Optional.ofNullable(coreDAO.getPriceMapper().getById(stepdownChargingSetting.getNextStepPriceId()));
    					if(stepdownPrice.isPresent()) {
    						Date expiryDate = DateUtils.addDays(new Date(), stepdownChargingSetting.getNextStepDuration());
    						greeting.setDownloadPrice(stepdownPrice.get());
        					greeting.setReminderDate(calculateReminderDate(expiryDate, greeting.getProfileMsisdn(), greeting.getServiceId()));
        					greeting.setExpiryDate(expiryDate);
        					profileDAO.getGreetingMapper().refreshForStepdown(greeting);
        					
        					triggerChargingSubmitGreeting(
        							referenceId + "-" + stepdownChargingSetting.getNextStepPriceId() + "-" + stepdownChargingSetting.getNextStepDuration(),
        							chargingQueue.getReserved3(), greeting, 
        							stepdownChargingSetting.getNextStepDuration(), false);
    					} else {
    						logger.warn("No stepdown priceId found stated by pricing-api: {}. Ending Transaction.", stepdownChargingSetting.getNextStepPriceId());
    					}
    				} else {
    					logger.error("Action code is not RENEW_GREETING or PROVISION_GREETING: {}.", actionCode);
    				}
    			}catch(Exception e){
    				logger.error("Exception during immediate stepdown trigger.", e);
    			}
				
			}
		};
		commonServices.contentStepdownExecutor.schedule(stepdownDownload, 30, TimeUnit.SECONDS);
	}
    
    private void deleteAndArchiveOldestGreetingByApprovalStatus(long msisdn, int serviceId, ApprovalStatus approvalStatus) throws SQLException, ApiException {
    	Greeting selectedForDelete = profileDAO.getGreetingMapper().getOldestByProfileMsisdnServiceIdOrApprovalStatus(msisdn, serviceId, approvalStatus);
    	logger.info("Delete and archive oldest greeting: {}", selectedForDelete.toString());
		profileDAO.getGreetingMapper().deleteById(selectedForDelete.getId());
    	profileDAO.getGreetingMapper().archive(selectedForDelete);
    }
    
    private Date calculateExpiryDateForRenewal(Greeting selected) throws Exception {
    	Calendar calendar = Calendar.getInstance();
        if(selected.getExpiryDate().after(new Date())) {
        	// future expiry day but charge again then extend regardless status
        	calendar.setTime(selected.getExpiryDate());
        	calendar.add(Calendar.DATE, selected.getDayLifecycle());
        }
        else if(selected.getActivationStatus().getValue() == 1){
        	// active then extend and add one day to match UPS
        	calendar.setTime(selected.getExpiryDate());
        	calendar.add(Calendar.DATE, selected.getDayLifecycle() + 1); 
        }
        else if(selected.getActivationStatus().getValue() == 2){
        	// suspended then extend
        	calendar.setTime(new Date());
        	calendar.add(Calendar.DATE, selected.getDayLifecycle());
        }
        return calendar.getTime();
    }
    private Date calculateExpiryDateForDownload(String expiryDateInput, Integer dayLifeCycleInput, long msisdn, int serviceId) throws Exception {
    	Date expiryInputElseNow = expiryDateInput != null ? 
    			DateConverter.convertStringToDateWithDateFormat(expiryDateInput) : new Date();
    	
    	int dayLifeCycle = getDefaultRenewalDurationInDays(dayLifeCycleInput, msisdn, serviceId);
    	
    	Calendar calendar = Calendar.getInstance();
    	calendar.setTime(expiryInputElseNow);
    	calendar.add(Calendar.DATE, dayLifeCycle);
    	
    	return calendar.getTime();
    }
    private Date calculateReminderDate(Date expiryDate, long msisdn, int serviceId) throws SQLException, ApiException {
    	Calendar calendar = Calendar.getInstance();
    	calendar.setTime(expiryDate);
    	calendar.add(Calendar.DATE, - getReminderOffsetDaysByServicePackageId(msisdn, serviceId));
    	if(calendar.getTime().before(new Date())) {
    		return new Date();
    	} else {
    		return calendar.getTime(); 
    	}
    }
    
    
    private Price getDefaultDownloadPrice(long msisdn, int serviceId) throws SQLException, ApiException {
    	Price downloadPrice = new Price();
    	downloadPrice.setId(getDefaultDownloadPriceId(msisdn, serviceId));
        return downloadPrice;
    }
    
    private Price getDefaultRenewalPrice(long msisdn, int serviceId) throws SQLException, ApiException {
    	Price renewalPrice = new Price();
        renewalPrice.setId(getDefaultRenewalPriceIdByServicePackageId(msisdn, serviceId));
        return renewalPrice;
    }
    
    private Integer getDefaultRenewalDurationInDays(Integer dayLifeCycleInput, long msisdn, int serviceId) throws SQLException, ApiException {
    	return dayLifeCycleInput != null ? dayLifeCycleInput : getDefaultRenewalDurationInDaysByServicePackageId(msisdn, serviceId);
    }
    
    private long getDefaultDownloadPriceId(long msisdn, int serviceId) throws SQLException, ApiException {
    	ServicePackageExtension spe = profileDAO.getServicePackageMapper().getServicePackageExtensionByServicePackageIdAndProperty(
    			getServicePackageIdFromProfile(msisdn, serviceId), PROPERTY_DOWNLOAD_PRICE_ID);
    	Assert.notNull(spe, () -> "Property " + PROPERTY_DOWNLOAD_PRICE_ID + " not found for msisdn: " + msisdn + " and serviceId: " + serviceId);
    	return Long.parseLong(spe.getValue1());	
    }
    private long getDefaultRenewalPriceIdByServicePackageId(long msisdn, int serviceId) throws SQLException, ApiException {
    	ServicePackageExtension spe = profileDAO.getServicePackageMapper().getServicePackageExtensionByServicePackageIdAndProperty(
    			getServicePackageIdFromProfile(msisdn, serviceId), PROPERTY_RENEWAL_PRICE_ID);
    	Assert.notNull(spe, () -> "Property " + PROPERTY_RENEWAL_PRICE_ID + " not found for msisdn: " + msisdn + " and serviceId: " + serviceId);
    	return Long.parseLong(spe.getValue1());	
    }    
    private int getDefaultRenewalDurationInDaysByServicePackageId(long msisdn, int serviceId) throws SQLException, ApiException {
    	ServicePackageExtension spe = profileDAO.getServicePackageMapper().getServicePackageExtensionByServicePackageIdAndProperty(
    			getServicePackageIdFromProfile(msisdn, serviceId), PROPERTY_RENEWAL_DURATION);
    	Assert.notNull(spe, () -> "Property " + PROPERTY_RENEWAL_DURATION + " not found for msisdn: " + msisdn + " and serviceId: " + serviceId);
    	return Integer.parseInt(spe.getValue1());
    }
    private int getReminderOffsetDaysByServicePackageId(long msisdn, int serviceId) throws SQLException, ApiException {
    	ServicePackageExtension spe = profileDAO.getServicePackageMapper().getServicePackageExtensionByServicePackageIdAndProperty(
    			getServicePackageIdFromProfile(msisdn, serviceId), PROPERTY_REMINDER_OFFSET);
    	Assert.notNull(spe, () -> "Property " + PROPERTY_REMINDER_OFFSET + " not found for msisdn: " + msisdn + " and serviceId: " + serviceId);
    	return Integer.parseInt(spe.getValue1());
    }
    private Integer getServicePackageIdFromProfile(long msisdn, int serviceId) throws SQLException, ApiException{
    	return Optional.ofNullable(profileDAO.getProfileExtensionMapper().getByProfileMsisdnAndServiceId(msisdn, serviceId))
    		.orElseThrow(() -> new ProfileNotFoundException().set(ApiException.Metadata.MSISDN, msisdn)).getServicePackageId();
    }
    
    private long getMaxPendingLimit() throws SQLException, ApiException {
    	return MusicSuiteConstants.getValueLong(SYSTEM_PARA_MAX_PENDING);
    }
    private long getMaxApprovedLimit() throws SQLException, ApiException {
    	return MusicSuiteConstants.getValueLong(SYSTEM_PARA_MAX_APPROVED);
    }
    private long getMaxRejectedLimit() throws SQLException, ApiException {
    	return MusicSuiteConstants.getValueLong(SYSTEM_PARA_MAX_REJECTED);
    }

    private Greeting getByIdValidated(Long msisdn, Long greetingId) throws SQLException, ApiException {
    	return Optional.ofNullable(profileDAO.getGreetingMapper().getById(greetingId))
    			.orElseThrow(() -> new GreetingNotExistedException()
    					.set(ApiException.Metadata.MSISDN, msisdn).set(ApiException.Metadata.ID, greetingId));
    }
}

