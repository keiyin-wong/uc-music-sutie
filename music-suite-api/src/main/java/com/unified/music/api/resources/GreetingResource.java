package com.unified.music.api.resources;

import java.io.File;
import java.io.IOException;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

import javax.servlet.http.HttpServletRequest;
import javax.sound.sampled.UnsupportedAudioFileException;
import javax.ws.rs.BeanParam;
import javax.ws.rs.Consumes;
import javax.ws.rs.DELETE;
import javax.ws.rs.DefaultValue;
import javax.ws.rs.FormParam;
import javax.ws.rs.GET;
import javax.ws.rs.HeaderParam;
import javax.ws.rs.POST;
import javax.ws.rs.PUT;
import javax.ws.rs.Path;
import javax.ws.rs.PathParam;
import javax.ws.rs.QueryParam;

import org.apache.commons.lang3.StringUtils;
import org.glassfish.jersey.media.multipart.FormDataContentDisposition;
import org.jboss.logging.MDC;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import com.unified.music.api.beanparam.ErrorCodeBeanParam;
import com.unified.music.api.beanparam.PaginationBeanParam;
import com.unified.music.api.beanparam.RenewalBeanParam;
import com.unified.music.api.beanparam.StepdownInfoBeanParam;
import com.unified.music.api.beanparam.greeting.GreetingBeanParam;
import com.unified.music.api.beanparam.greeting.GreetingFileBeanParam;
import com.unified.music.api.constants.MusicSuiteConstants;
import com.unified.music.api.constants.ResponseCodeMapper;
import com.unified.music.api.constants.ResponseCodeMapper.ResponseProperties;
import com.unified.music.api.exception.ApiException;
import com.unified.music.api.exception.error.ChargingCallbackDownloadNotYetReceivedException;
import com.unified.music.api.exception.error.ChargingCallbackRenewalNotYetReceivedException;
import com.unified.music.api.exception.fail.DateRangeInvalidException;
import com.unified.music.api.exception.fail.FileTypeInvalidException;
import com.unified.music.api.exception.fail.IdDisabledException;
import com.unified.music.api.exception.fail.IdNotExistedException;
import com.unified.music.api.exception.fail.MsisdnBlacklistedException;
import com.unified.music.api.exception.fail.NotApprovedException;
import com.unified.music.api.exception.fail.NotRenewableException;
import com.unified.music.api.exception.fail.UnrelatedServiceException;
import com.unified.music.api.exception.fail.chargingcallback.ChargingCallbackTransactionIdInvalidException;
import com.unified.music.api.exception.fail.greeting.GreetingNotExistedException;
import com.unified.music.api.exception.fail.profile.ProfileNotFoundException;
import com.unified.music.api.model.ApiCountWithCriteria;
import com.unified.music.api.model.ApiPagination;
import com.unified.music.api.model.ApiResponse;
import com.unified.music.api.responsebuilder.greeting.GreetingResponseBuilder;
import com.unified.music.api.services.CommonServices;
import com.unified.music.api.services.GreetingServices;
import com.unified.music.api.utils.FileUploader;
import com.unified.music.api.utils.extractor.FileTypeExtractor;
import com.unified.music.api.utils.helper.JsonRequestHelper;
import com.unified.music.api.utils.helper.UpsMappingHelper;
import com.unified.music.api.utils.helper.UserTransactionAuditHelper;
import com.unified.music.api.utils.resolver.FileNameResolver;
import com.unified.music.api.validator.AudioFileValidator;
import com.unified.music.api.validator.FileTypeValidator;
import com.unified.music.core.dao.mapper.CoreDAO;
import com.unified.music.entities.ActionCode;
import com.unified.music.entities.Approvable.ApprovalStatus;
import com.unified.music.entities.Errorable.ErrorCode;
import com.unified.music.entities.Renewal;
import com.unified.music.entities.channel.Channel;
import com.unified.music.entities.chargingqueue.ChargingQueue;
import com.unified.music.entities.greeting.Greeting;
import com.unified.music.entities.service.Service;
import com.unified.music.entities.servicefeatureblacklist.ServiceFeatureBlacklist;
import com.unified.music.entities.usertransactionaudit.UserTransactionAudit;
import com.unified.music.profile.dao.mapper.ProfileDAO;
import com.unified.ups.common.jms.model.JsonRequest;

import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import net.minidev.json.parser.JSONParser;

@Component
@Transactional(value = "musicProfileTransactionManager")
@Path("service/{"+MusicSuiteConstants.SERVICE_CODE+"}/profile")
@Api(value = "Greeting Services", produces = MediaType.APPLICATION_JSON_VALUE)
public class GreetingResource {
	
	@Autowired
	HttpServletRequest httpServletRequest;

    @Autowired
    GreetingResponseBuilder greetingResponseBuilder;
    
    @Autowired
    CommonServices commonServices;

    @Autowired
    GreetingServices greetingServices;
    
    @Autowired
    ProfileDAO profileDAO;
    
    @Autowired
    CoreDAO coreDAO;

    private Logger logger = LoggerFactory.getLogger(this.getClass());

    private String getFullFilePath(String serviceCode, long msisdn, FormDataContentDisposition contentDisposition) throws SQLException{
    	
        String path = MusicSuiteConstants.GREETING_FILE_PATH + String.format("%04d",(msisdn % 10000)) + "/" + 
        		serviceCode + "_" + msisdn + "_" + MusicSuiteConstants.FILE_DATETIME_FORMAT.format(new Date());
        return path + "." + FileTypeExtractor.extractFileTypeFromContentDisposition(contentDisposition);
    }

    /*
    * try to use AOP for:
    * - logging purposes, for before and after method, adding and clearing MDC
    * - msisdn regex or country code validation
    * - set reference id to response
    * - exception handling
    * - mapper method, before and after
    *
    * */
//	@GET
//	@Path("/greeting/all")
//    public ApiResponse<List<Greeting>> getAll(
//            @ApiParam(required = true)
//            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
//            @ApiParam(required = true)
//            @PathParam(MusicSuiteConstants.SERVICE_CODE) String serviceCode,
//            @ApiParam(required = false, value = "Filter by approval status: 0 - Pending, 1 - Approved, 2 - Rejected")
//            @QueryParam("approvalStatus") String approvalStatus
//            ) throws Exception {
//
//        logger.info("Start method: {}. {}",
//                new Object(){}.getClass().getEnclosingMethod().getName(),
//                StringUtils.join(Arrays.asList(
//                        "serviceCode="+serviceCode,
//                        "approvalStatus="+approvalStatus
//                ), ',')
//        );
//
//        ApiResponse<List<Greeting>> response = new ApiResponse<>();
//
//        Service service = MusicSuiteConstants.SERVICE_MAP.get(serviceCode);
//        ApprovalStatus actionCode = ApprovalStatus.getEnumFromString(approvalStatus);
//        
//        List<Greeting> greeting = profileDAO.getGreetingMapper().getFiltered(null, service.getId(), 
//        		actionCode == null ? null : actionCode.getValue());
//        
//        List<Greeting> data = new ArrayList<Greeting>();
//        greeting.forEach(g -> {
//        	data.add(greetingResponseBuilder.build(serviceCode, g));
//        });
//        response.setData(data);
//
//        logger.info("Return from method: {}. {}",
//                new Object(){}.getClass().getEnclosingMethod().getName(),
//                response.toString());
//
//        return response;
//    }
    
    
    @GET
	@Path("/greeting/filter")
	public ApiResponse<ApiPagination<Greeting>> getFiltered(
			@ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.SERVICE_CODE) String serviceCode,
            @ApiParam(required = false)
            @QueryParam("approvalStatus") String approvalStatus,
            @ApiParam(required = false)
            @QueryParam("keyword") String keyword,
            @ApiParam(required = false)
			@QueryParam("msisdn") Long msisdn,
			@ApiParam(required = false, value = "Starting date to query from (format: yyyy-MM-dd)")
			@QueryParam("startDate") String startDate,
			@ApiParam(required = false, value = "Ending date to query to (format: yyyy-MM-dd)")
			@QueryParam("endDate") String endDate,
			@ApiParam(required = false, defaultValue = "false", value = "Sort list by record_create_date")
			@QueryParam("sortByAscOrder") @DefaultValue(value = "false") Boolean sortByAscOrder,
			@BeanParam PaginationBeanParam paginationBeanParam
			) throws Exception {
		
        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        "approvalStatus="+approvalStatus,
                        "serviceCode="+serviceCode,
                        "keyword="+keyword,
                        "msisdn="+msisdn,
                        "startDate="+startDate,
                        "endDate="+endDate,
                        paginationBeanParam.toString()
                ), ','));
        
        ApiResponse<ApiPagination<Greeting>> response = new ApiResponse<>();
        
        ApprovalStatus actualApprovalStatus = ApprovalStatus.getEnumFromString(approvalStatus);
        
        Service service = MusicSuiteConstants.SERVICE_MAP.get(serviceCode);
        Integer serviceId = service.getId();

        if(keyword == null || keyword.isEmpty()) {
        	keyword = null;
        }

        ApiPagination<Greeting> pagination = new ApiPagination<>();
        pagination.setPageNumber(paginationBeanParam.getPageNumber() == null ? 1 : paginationBeanParam.getPageNumber());
        pagination.setTotalRecords(profileDAO.getGreetingMapper().countFiltered(actualApprovalStatus, serviceId, keyword, msisdn, startDate, endDate));
        pagination.setPageSize(paginationBeanParam.getPageSize() == null ? pagination.getTotalRecords() : paginationBeanParam.getPageSize());
        pagination.setTotalPages(pagination.getPageSize() == null ? 1 : (int)Math.ceil(pagination.getTotalRecords() / (double) pagination.getPageSize()));
        
        List<Greeting> greetingsList = profileDAO.getGreetingMapper().getFiltered(
        		actualApprovalStatus, 
        		serviceId,
        		keyword,
        		msisdn,
        		startDate,
        		endDate,
        		sortByAscOrder,
        		paginationBeanParam.getLimit(), 
        		paginationBeanParam.getOffset()
        		);

        pagination.setList(greetingsList.stream().map(g -> {
            try {
                return greetingResponseBuilder.build(service.getCode(), g);
            }
            catch (Exception e){
                throw new RuntimeException(e);
            }
        }).collect(Collectors.toList()));
        response.setData(pagination);
        return response;
	}
    
    
//    	Sample response
//    
//    	{
//    	  "languagesForGreetingRejection": [
//    	    {
//    	      "languageCode": "en",
//    	      "languageName": "English"
//    	    },
//    	    {
//    	      "languageCode": "ar",
//    	      "languageName": "Arabic"
//    	    },
//    	    {
//    	      "languageCode": "hi",
//    	      "languageName": "Hindu"
//    	    }
//    	  ]
//    	}
	@GET
	@Path("/greeting/form-field")
	@ApiOperation("Get list of system variables to populate form.")
	public Map<String, Object> populateInputFormDataAndValues(
			@ApiParam(required = true)
            @PathParam(MusicSuiteConstants.SERVICE_CODE) String serviceCode
			) throws Exception{
		Map<String, Object> returnMap = new HashMap<String, Object>();
		
		JSONParser jsonParser = new JSONParser();
		Object obj = jsonParser.parse(MusicSuiteConstants.GREETING_SMS_LANGUAGE_CODES);
		returnMap.put("languagesForGreetingRejection", obj);
		
		return returnMap;
	}
    
    
	@GET
    @Path("/greeting/count/distinct/approvalStatus")
    public ApiResponse<List<ApiCountWithCriteria>> countDistinctApprovalStatus(
            @ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.SERVICE_CODE) String serviceCode
    ) throws Exception {
		
        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        "serviceCode="+serviceCode
                ), ','));
        
        ApiResponse<List<ApiCountWithCriteria>> response = new ApiResponse<>();

        List<ApiCountWithCriteria> listCountWithCriteria = new ArrayList<>();
        
        Service service = MusicSuiteConstants.SERVICE_MAP.get(serviceCode);
        Integer serviceId = service.getId();

        //count all
        ApiCountWithCriteria countAll = new ApiCountWithCriteria();
        countAll.setCriteriaName("approvalStatus");
        countAll.setCriteriaValue("ALL");
        countAll.setCriteriaDescription("All");
        // Set the 'publishedContentOnly' flag to false since we want to query the number of contents by their approval status
        countAll.setTotalRecords(profileDAO.getGreetingMapper().countAll());
        listCountWithCriteria.add(countAll);

        ApiCountWithCriteria countPending = new ApiCountWithCriteria();
        countPending.setCriteriaName("approvalStatus");
        countPending.setCriteriaValue(String.valueOf(ApprovalStatus.PENDING));
        countPending.setCriteriaDescription(ApprovalStatus.PENDING.getDescription());
        countPending.setTotalRecords(profileDAO.getGreetingMapper().countFiltered(ApprovalStatus.PENDING, serviceId, null, null, null, null));
        listCountWithCriteria.add(countPending);

        ApiCountWithCriteria countApproved = new ApiCountWithCriteria();
        countApproved.setCriteriaName("approvalStatus");
        countApproved.setCriteriaValue(String.valueOf(ApprovalStatus.APPROVED));
        countApproved.setCriteriaDescription(ApprovalStatus.APPROVED.getDescription());
        countApproved.setTotalRecords(profileDAO.getGreetingMapper().countFiltered(ApprovalStatus.APPROVED, serviceId, null, null, null, null));
        listCountWithCriteria.add(countApproved);

        ApiCountWithCriteria countRejected = new ApiCountWithCriteria();
        countRejected.setCriteriaName("approvalStatus");
        countRejected.setCriteriaValue(String.valueOf(ApprovalStatus.REJECTED));
        countRejected.setCriteriaDescription(ApprovalStatus.REJECTED.getDescription());
        countRejected.setTotalRecords(profileDAO.getGreetingMapper().countFiltered(ApprovalStatus.REJECTED, serviceId, null, null, null, null));
        listCountWithCriteria.add(countRejected);

        response.setData(listCountWithCriteria);

        return response;
	}
	
//  @GET
//  @Path("/{"+MusicSuiteConstants.MSISDN+"}/greeting")
//  public ApiResponse<List<Greeting>> getByService(
//          @ApiParam(required = true)
//          @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
//          @ApiParam(required = true)
//          @PathParam(MusicSuiteConstants.SERVICE_CODE) String serviceCode
//          ) throws Exception {
//
//      logger.info("Start method: {}. {}",
//              new Object(){}.getClass().getEnclosingMethod().getName(),
//              StringUtils.join(Arrays.asList(
//                      "serviceCode="+serviceCode
//              ), ',')
//      );
//
//      ApiResponse<List<Greeting>> response = new ApiResponse<>();
//
//      Service service = MusicSuiteConstants.SERVICE_MAP.get(serviceCode);
//
//      List<Greeting> greeting = profileDAO.getGreetingMapper().getFiltered(service.getId(), null);
//      
//      List<Greeting> data = new ArrayList<Greeting>();
//      greeting.forEach(g -> {
//      	data.add(greetingResponseBuilder.build(serviceCode, g));
//      });
//      response.setData(data);
//
//      logger.info("Return from method: {}. {}",
//              new Object(){}.getClass().getEnclosingMethod().getName(),
//              response.toString());
//
//      return response;
//
//  }
    
    @PUT
    @Consumes(MediaType.APPLICATION_FORM_URLENCODED_VALUE)
    @Path("/{msisdn}/greeting/{greetingId}/callback")
    public ApiResponse<Boolean> callbackByService(
    		@ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.SERVICE_CODE) String serviceCode,
			@ApiParam(required = true)
            @PathParam("greetingId") long greetingId,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.MSISDN) long msisdn,
            @ApiParam(required = true)
            @FormParam("transactionId") String transactionId,
            @BeanParam ErrorCodeBeanParam errorCodeBeanParam
    ) throws Exception {
        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        "serviceCode="+serviceCode,
                        "greetingId="+greetingId,
                        "msisdn="+msisdn,
                        "transactionId="+transactionId,
                        errorCodeBeanParam.toString()
                ), ',')
        );
        UserTransactionAudit audit = UserTransactionAuditHelper.init(msisdn, ActionCode.PROVISION_GREETING,"" + msisdn);
        audit.setTransactionId(transactionId);
        httpServletRequest.setAttribute(MusicSuiteConstants.ATTR_AUDIT, audit);
        
        JsonRequest request = JsonRequestHelper.init(referenceId, msisdn, ActionCode.PROVISION_GREETING);
        httpServletRequest.setAttribute(MusicSuiteConstants.ATTR_EVENT, request);
        
        ApiResponse<Boolean> response = new ApiResponse<>();
        response.setData(true);
        
        Service service = MusicSuiteConstants.SERVICE_MAP.get(serviceCode);
        
        greetingServices.initDownloadAuditAndSMSByExistingGreetingAction(msisdn, service.getId(), greetingId, audit, request, null);
        greetingServices.initProvisionJSONRequest(msisdn, greetingId, request);
        
        ChargingQueue chargingQueue = Optional.ofNullable(profileDAO.getChargingQueueMapper().getByProfileMsisdnAndTransactionId(msisdn, transactionId))
        		.orElseThrow(() -> new ChargingCallbackTransactionIdInvalidException().set(ApiException.Metadata.VALUE, transactionId));
        
        int channelId = MusicSuiteConstants.CHANNEL_CODE_TO_ID_MAP.get(chargingQueue.getChannel()).intValue();
        audit.setChannel(chargingQueue.getChannel());
    	audit.setSetAsDefault( chargingQueue.getReserved1() );
    	audit.setDurationInDay(Integer.parseInt(chargingQueue.getReserved2()));
    	request.params().getServiceParams().put("downloadDayLifecycle",  chargingQueue.getReserved2());

    	int mappedUpsChannelId = UpsMappingHelper.getByChannelCode(chargingQueue.getChannel());
        request.params().setChannel(mappedUpsChannelId);
        request.params().getServiceParams().put("setAsDefault",  chargingQueue.getReserved1());
        request.params().getServiceParams().put("isOriginalPrice",  chargingQueue.getReserved5());
        request.params().setLanguage(chargingQueue.getReserved3() != null ? 
        		Integer.parseInt(chargingQueue.getReserved3()) : null);

        greetingServices.callbackUpdateAction(msisdn, service.getId(), greetingId, chargingQueue, errorCodeBeanParam, audit, request);
        
        if(errorCodeBeanParam.getErrorCode() != null && errorCodeBeanParam.getErrorCode() == ErrorCode.SUCCESS.getValue()) {
        	request.params().getServiceParams().put("finalStepdown", true);
        	greetingServices.activateApprovedOrActivateApprovedAndArchiveOldestGreeting(referenceId, msisdn, service.getId(), greetingId);
        } else {
        	ResponseProperties responseProperties = ResponseCodeMapper.retrieveByErrorCode(errorCodeBeanParam.getErrorCode());
        	response.setCode(responseProperties.getCode());
        	response.setMessage(responseProperties.getMsg());

        	greetingServices.keepChargedFailedOrMarkInactiveAction(transactionId, request);
        	
        	if(errorCodeBeanParam.getErrorCode() != null && errorCodeBeanParam.getErrorCode() == ErrorCode.CHARGING_LOW_BALANCE.getValue()) {
        		greetingServices.callbackDownloadStepdownCheckAndResendRequestIfStepdown(referenceId, msisdn, greetingId,
        				channelId, chargingQueue, audit, request);
        	}
        	
        }
        
        UserTransactionAuditHelper.setResult(audit, response);
        JsonRequestHelper.setResult(request, response);
        
        logger.info("Return from method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                response.toString());
        
        return response;
    }
    
    @PUT
    @Consumes(MediaType.APPLICATION_FORM_URLENCODED_VALUE)
    @Path("/{msisdn}/greeting/{greetingId}/renewal/{renewalId}/callback")
    public ApiResponse<Boolean> callbackRenewalByService(
            @ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.SERVICE_CODE) String serviceCode,
			@ApiParam(required = true)
            @PathParam("greetingId") long greetingId,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.MSISDN) long msisdn,
            @ApiParam(required = true)
            @PathParam("renewalId") long renewalId,
            @ApiParam(required = true)
            @FormParam("transactionId") String transactionId,
            @BeanParam ErrorCodeBeanParam errorCodeBeanParam
    ) throws Exception {
        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        "serviceCode="+serviceCode,
                        "greetingId="+greetingId,
                        "msisdn="+msisdn,
                        "renewalId="+renewalId,
                        "transactionId="+transactionId,
                        errorCodeBeanParam.toString()
                ), ',')
        );
        UserTransactionAudit audit = UserTransactionAuditHelper.init(msisdn, ActionCode.RENEW_GREETING,"" + renewalId);
        audit.setTransactionId(transactionId);
        httpServletRequest.setAttribute(MusicSuiteConstants.ATTR_AUDIT, audit);
        
        JsonRequest request = JsonRequestHelper.init(referenceId, msisdn, ActionCode.RENEW_GREETING);
        httpServletRequest.setAttribute(MusicSuiteConstants.ATTR_EVENT, request);
        
        ApiResponse<Boolean> response = new ApiResponse<>();
        response.setData(true);
        
        Service service = MusicSuiteConstants.SERVICE_MAP.get(serviceCode);
        
        greetingServices.initRenewAuditAndSMSByExistingGreetingAction(msisdn, service.getId(), greetingId, renewalId, audit, request, null);
        
        ChargingQueue chargingQueue = Optional.ofNullable(profileDAO.getChargingQueueMapper().getByProfileMsisdnAndTransactionId(msisdn, transactionId))
        		.orElseThrow(() -> new ChargingCallbackTransactionIdInvalidException().set(ApiException.Metadata.VALUE, transactionId));
        
        int channelId = MusicSuiteConstants.CHANNEL_CODE_TO_ID_MAP.get(chargingQueue.getChannel()).intValue();
        audit.setChannel(chargingQueue.getChannel());
        audit.setOriginalPrice(Boolean.parseBoolean(chargingQueue.getReserved3())); // isOriginal
        audit.setDurationInDay(Integer.parseInt(chargingQueue.getReserved2()));
        
        int mappedUpsChannelId = UpsMappingHelper.getByChannelCode(chargingQueue.getChannel());
        
        request.params().setChannel(mappedUpsChannelId);
        request.params().getServiceParams().put("isOriginalPrice", chargingQueue.getReserved3());
        request.params().getServiceParams().put("renewalDayLifecycle", chargingQueue.getReserved2());
        
        greetingServices.callbackRenewalUpdateAction(msisdn, service.getId(), greetingId, renewalId, errorCodeBeanParam, chargingQueue, request);
        
        if(errorCodeBeanParam.getErrorCode() != null && errorCodeBeanParam.getErrorCode() == ErrorCode.SUCCESS.getValue()) {
        	request.params().getServiceParams().put("finalStepdown", true);
        	
        	UserTransactionAuditHelper.setResult(audit, response);
        	JsonRequestHelper.setResult(request, response);
//        	request.params().getEventResult().setResultCode(""+errorCodeBeanParam.getErrorCode());
        	this.commonServices.manualInsertAuditAndSendJson(httpServletRequest);
        	
        	this.activateByService(referenceId, serviceCode, greetingId, msisdn);
        } else {
        	ResponseProperties responseProperties = ResponseCodeMapper.retrieveByErrorCode(errorCodeBeanParam.getErrorCode());
        	response.setCode(responseProperties.getCode());
        	response.setMessage(responseProperties.getMsg());
        	
        	if(errorCodeBeanParam.getErrorCode().intValue() == ErrorCode.CHARGING_INVALID_USER_STATUS.getValue()){
            	UserTransactionAuditHelper.setResult(audit, response);
            	JsonRequestHelper.setResult(request, response);
            	this.commonServices.manualInsertAuditAndSendJson(httpServletRequest);
            	
        		this.deactivateByService(referenceId, serviceCode, greetingId, msisdn).getData();
        	} else {
        		
        		if(errorCodeBeanParam.getErrorCode().intValue() == ErrorCode.CHARGING_LOW_BALANCE.getValue()){
        			greetingServices.callbackRenewalStepdownCheckAndResendRenewRequestIfStepdown(referenceId, msisdn, greetingId,
        					channelId, chargingQueue, request);
        		}
            	UserTransactionAuditHelper.setResult(audit, response);
            	JsonRequestHelper.setResult(request, response);
            	this.commonServices.manualInsertAuditAndSendJson(httpServletRequest);
            	
            	if(profileDAO.getGreetingMapper().getById(greetingId).getExpiryDate().before(new Date())) {
            		this.suspendByService(referenceId, serviceCode, greetingId, msisdn).getData();
            	}
        	}
        }
        
        UserTransactionAuditHelper.setResult(audit, response);
        JsonRequestHelper.setResult(request, response);
        
        logger.info("Return from method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                response.toString());
        
        return response;
    }

    @POST
    @Path("/{msisdn}/greeting")
    @Consumes(MediaType.APPLICATION_FORM_URLENCODED_VALUE)
    @ApiOperation("Deposit a new personal greeting, response is acknowledgement only")
    public ApiResponse<Boolean> insertByService(
            @ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.SERVICE_CODE) String serviceCode,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.MSISDN) long msisdn,
            @BeanParam GreetingBeanParam greetingBeanParam,
            @BeanParam RenewalBeanParam renewalBeanParam,
            @BeanParam StepdownInfoBeanParam stepdownInfoBeanParam
    ) throws Exception {

        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        "serviceCode="+serviceCode,
                        "msisdn="+msisdn,
                        greetingBeanParam,
                        renewalBeanParam,
                        stepdownInfoBeanParam
                ), ',')
        );
        
        UserTransactionAudit audit = UserTransactionAuditHelper.init(msisdn, ActionCode.SUBMIT_GREETING,"" + msisdn);
        audit.setChannel(MusicSuiteConstants.CHANNEL_ID_TO_CODE_MAP.get(greetingBeanParam.getChannelId().longValue()));
        audit.setSetAsDefault("" + greetingBeanParam.getSetAsDefault());
        httpServletRequest.setAttribute(MusicSuiteConstants.ATTR_AUDIT, audit);
        
        JsonRequest request = JsonRequestHelper.init(referenceId, msisdn, ActionCode.SUBMIT_GREETING);
        int mappedUpsChannelId = UpsMappingHelper.getByChannelId(greetingBeanParam.getChannelId());
        request.params().setChannel(mappedUpsChannelId);
        request.params().getServiceParams().put("setAsDefault", greetingBeanParam.getSetAsDefault());
        httpServletRequest.setAttribute(MusicSuiteConstants.ATTR_EVENT, request);

        ApiResponse<Boolean> response = new ApiResponse<>();
        response.setData(true);

    	Service service = MusicSuiteConstants.SERVICE_MAP.get(serviceCode);
        greetingServices.initGenericAuditOnlyByExistingGreetingAction(msisdn, service.getId(), -1L, audit);
        greetingServices.initGenericSMSOnlyByExistingGreetingAction(msisdn, service.getId(), -1L, request);
        audit.setSetAsDefault("" + greetingBeanParam.getSetAsDefault());
        if(!greetingBeanParam.getCharged()) {
        	audit.setPriceId(100);
        	audit.setPriceAmount(0);
        }
        
        validateInsertByService(referenceId, serviceCode, msisdn, greetingBeanParam, renewalBeanParam, stepdownInfoBeanParam);
        
        Long greetingId = greetingServices.insertOrOverwritePendingAction( 
        		msisdn, service.getId(), greetingBeanParam, renewalBeanParam, stepdownInfoBeanParam);
        
        // Initialize again due existing greeting may not be available
        greetingServices.initDownloadAuditAndSMSByExistingGreetingAction(msisdn, service.getId(), greetingId, audit, request, stepdownInfoBeanParam);

        if(MusicSuiteConstants.GREETING_AUTO_APPROVAL){
        	logger.debug("Using GREETING_AUTO_APPROVAL system para. Auto approving...");
        	UserTransactionAuditHelper.setResult(audit, response);
            JsonRequestHelper.setResult(request, response);
            this.commonServices.manualInsertAuditAndSendJson(httpServletRequest);
            
        	this.approveByService(referenceId, serviceCode, greetingId, msisdn);
        	if(greetingBeanParam.getSetAsDefault()) {
        		UserTransactionAuditHelper.setResult(audit, response);
                JsonRequestHelper.setResult(request, response);
                this.commonServices.manualInsertAuditAndSendJson(httpServletRequest);
                
        		this.setGreetingAsDefault(referenceId, serviceCode, greetingId, msisdn);	
        	}
        } else {
        	
        	// TODO trigger notification email [?]
        }
        
        UserTransactionAuditHelper.setResult(audit, response);
        JsonRequestHelper.setResult(request, response);

        logger.info("Return from method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                response.toString());

        return response;

    }

    @POST
    @Consumes(MediaType.MULTIPART_FORM_DATA_VALUE)
    @Path("/{msisdn}/greeting/upload")
    public ApiResponse<Boolean> insertByServiceWithUploadFile(
            @ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.SERVICE_CODE) String serviceCode,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.MSISDN) long msisdn,
            @BeanParam GreetingFileBeanParam greetingFileBeanParam
    ) throws Exception {

        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        "serviceCode="+serviceCode,
                        "msisdn="+msisdn,
                        greetingFileBeanParam
                ), ',')
        );
        UserTransactionAudit audit = UserTransactionAuditHelper.init(msisdn, ActionCode.SUBMIT_GREETING,"" + msisdn);
        httpServletRequest.setAttribute(MusicSuiteConstants.ATTR_AUDIT, audit);
        
        JsonRequest request = JsonRequestHelper.init(referenceId, msisdn, ActionCode.SUBMIT_GREETING);
        httpServletRequest.setAttribute(MusicSuiteConstants.ATTR_EVENT, request);
        
        ApiResponse<Boolean> response = new ApiResponse<>();
        response.setData(true);

        Service service = MusicSuiteConstants.SERVICE_MAP.get(serviceCode);
        
        Greeting greeting = new Greeting();
        greeting.setProfileMsisdn(msisdn);
        greeting.setServiceId(service.getId());

        // TODO use relative path
        String fileName = this.getFullFilePath(serviceCode, msisdn, greetingFileBeanParam.getFileContentDisposition());
        greeting.setFile(fileName);

        GreetingBeanParam greetingBeanParam = new GreetingBeanParam();
        greetingBeanParam.setSetAsDefault(greetingFileBeanParam.getSetAsDefault());
        greetingBeanParam.setChannelId(greetingFileBeanParam.getChannelId());
        greetingBeanParam.setCharged(greetingFileBeanParam.getCharged());
        greetingBeanParam.setSetAsDefault(greetingFileBeanParam.getSetAsDefault());
        greetingBeanParam.setFile(fileName);
        RenewalBeanParam renewalBeanParam = new RenewalBeanParam();
        renewalBeanParam.setDayLifecycle(greetingFileBeanParam.getDayLifecycle());
        renewalBeanParam.setExpiryDate(greetingFileBeanParam.getExpiryDate());
        renewalBeanParam.setRenewable(greetingFileBeanParam.getRenewable());
        
    	
        greetingServices.initGenericAuditOnlyByExistingGreetingAction(msisdn, service.getId(), -1L, audit);
        greetingServices.initGenericSMSOnlyByExistingGreetingAction(msisdn, service.getId(), -1L, request);
        validateInsertByServiceWithUploadFile(referenceId, serviceCode, msisdn, greetingFileBeanParam);
        
        httpServletRequest.removeAttribute(MusicSuiteConstants.ATTR_AUDIT);
        httpServletRequest.removeAttribute(MusicSuiteConstants.ATTR_EVENT);
        
        response = this.insertByService(referenceId, serviceCode, msisdn, greetingBeanParam, renewalBeanParam, new StepdownInfoBeanParam());

        UserTransactionAuditHelper.setResult(audit, response);
        JsonRequestHelper.setResult(request, response);
        
        logger.info("Return from method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                response.toString());

        return response;

    }
    
    @POST
    @Consumes(MediaType.APPLICATION_FORM_URLENCODED_VALUE)
    @Path("/{msisdn}/greeting/{greetingId}/renewal")
    public ApiResponse<Boolean> insertRenewalByService(
            @ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.SERVICE_CODE) String serviceCode,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.MSISDN) long msisdn,
            @ApiParam(required = true)
            @PathParam("greetingId") long greetingId,
            @ApiParam(required = false)
            @FormParam("channelId") Integer channelId,
            @BeanParam ErrorCodeBeanParam errorCodeBeanParam,
            @BeanParam StepdownInfoBeanParam stepdownInfoBeanParam
    ) throws Exception {
        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        "serviceCode="+serviceCode,
                        "msisdn="+msisdn,
                        "greetingId="+greetingId,
                        "channelId="+channelId,
                        errorCodeBeanParam.toString(),
                        stepdownInfoBeanParam.toString()
                ), ',')
        );
        UserTransactionAudit audit = UserTransactionAuditHelper.init(msisdn, ActionCode.RENEW_GREETING_ATTEMPT,"" + msisdn);
        audit.setServiceId(MusicSuiteConstants.SERVICE_MAP.get(serviceCode).getId());
        audit.setChannel(MusicSuiteConstants.CHANNEL_ID_TO_CODE_MAP.get(channelId.longValue()));
        httpServletRequest.setAttribute(MusicSuiteConstants.ATTR_AUDIT, audit);
        
        JsonRequest request = JsonRequestHelper.init(referenceId, msisdn, ActionCode.RENEW_GREETING_ATTEMPT);
        request.params().setChannel(UpsMappingHelper.getByChannelId(channelId));
        httpServletRequest.setAttribute(MusicSuiteConstants.ATTR_EVENT, request);
        
        ApiResponse<Boolean> response = new ApiResponse<>();
        response.setData(true);
        
        Service service = MusicSuiteConstants.SERVICE_MAP.get(serviceCode);
        
        greetingServices.initRenewAuditAndSMSByExistingGreetingAction(msisdn, service.getId(), greetingId, null, audit, request, stepdownInfoBeanParam);
        
    	validateRenewal(msisdn, service.getId(), greetingId);
        greetingServices.insertRenewalAction(referenceId, msisdn, service.getId(), greetingId, channelId, errorCodeBeanParam, stepdownInfoBeanParam, audit, request);
        
        if(errorCodeBeanParam.getErrorCode() != null && errorCodeBeanParam.getErrorCode() == ErrorCode.SUCCESS.getValue()) {
        	UserTransactionAuditHelper.setResult(audit, response);
            JsonRequestHelper.setResult(request, response);
            this.commonServices.manualInsertAuditAndSendJson(httpServletRequest);

            this.activateByService(referenceId, serviceCode, greetingId, msisdn).getData();
        } else if(errorCodeBeanParam.getErrorCode() != null && errorCodeBeanParam.getErrorCode() == ErrorCode.CHARGING_INVALID_USER_STATUS.getValue()){
        	ResponseProperties responseProperties = ResponseCodeMapper.retrieveByErrorCode(errorCodeBeanParam.getErrorCode());
//        	request.params().getEventResult().setResultCode(""+errorCodeBeanParam.getErrorCode());
        	
        	response.setCode(responseProperties.getCode());
        	response.setMessage(responseProperties.getMsg());
        	
        	UserTransactionAuditHelper.setResult(audit, response);
        	JsonRequestHelper.setResult(request, response);
        	this.commonServices.manualInsertAuditAndSendJson(httpServletRequest);
            
            this.deactivateByService(referenceId, serviceCode, greetingId, msisdn).getData();
        } else {
        	greetingServices.retryRenewalChargingAction(referenceId, msisdn, channelId, greetingId, stepdownInfoBeanParam);
        }
        
        UserTransactionAuditHelper.setResult(audit, response);
        JsonRequestHelper.setResult(request, response);
        
        logger.info("Return from method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                response.toString());
        
        return response;
    }

    @PUT
    @Path("/{msisdn}/greeting/{greetingId}/approve")
    @ApiOperation("Approved the pending greeting of given MSISDN (if any)")
    public ApiResponse<Boolean> approveByService(
            @ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.SERVICE_CODE) String serviceCode,
            @ApiParam(required = true)
            @PathParam("greetingId") long greetingId,
            @ApiParam(required = true)            
            @PathParam(MusicSuiteConstants.MSISDN) long msisdn
    ) throws Exception {

        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        "serviceCode="+serviceCode,
                        "greetingId="+greetingId,
                        "msisdn="+msisdn
                ), ',')
        );
        UserTransactionAudit audit = UserTransactionAuditHelper.init(msisdn, ActionCode.APPROVE_GREETING,"" + msisdn);
        httpServletRequest.setAttribute(MusicSuiteConstants.ATTR_AUDIT, audit);
        
        JsonRequest request = JsonRequestHelper.init(referenceId, msisdn, ActionCode.APPROVE_GREETING);
        httpServletRequest.setAttribute(MusicSuiteConstants.ATTR_EVENT, request);

        ApiResponse<Boolean> response = new ApiResponse<>();
        response.setData(true);

        Service service = MusicSuiteConstants.SERVICE_MAP.get(serviceCode);
        
        greetingServices.initDownloadAuditAndSMSByExistingGreetingAction(msisdn, service.getId(), greetingId, audit, request, null);
        audit.setUsername((String)MDC.get("_username"));
        
        greetingServices.approveAction(referenceId, msisdn, service.getId(), greetingId, httpServletRequest, audit, request);
        
        Optional<String> transactionId = greetingServices.getLatestDownloadTransactionIdIfSkipCharging(msisdn, greetingId);
        
        if(transactionId.isPresent()) {
    		UserTransactionAuditHelper.setResult(audit, response);
    		JsonRequestHelper.setResult(request, response);
    		this.commonServices.manualInsertAuditAndSendJson(httpServletRequest);
           
    		// Activate by simulate callback, without triggering charging
    		ErrorCodeBeanParam errorCodeBeanParam = new ErrorCodeBeanParam();
    		errorCodeBeanParam.setErrorCode(0);
    		errorCodeBeanParam.setErrorDescription("SUCCESS");
    		this.callbackByService(referenceId, serviceCode, greetingId, msisdn, transactionId.get(), errorCodeBeanParam);
        }
    
        UserTransactionAuditHelper.setResult(audit, response);
        JsonRequestHelper.setResult(request, response);

        logger.info("Return from method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                response.toString());

        return response;

    }

    @PUT
    @Path("/{msisdn}/greeting/{greetingId}/reject")
    @ApiOperation("Reject pending greeting from given MSISDN (if any)")
    public ApiResponse<Boolean> rejectByService(
            @ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.SERVICE_CODE) String serviceCode,
			@ApiParam(required = true)
            @PathParam("greetingId") long greetingId,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.MSISDN) long msisdn,
            @ApiParam(required = true, value="Expects a JSON with key \"rejectedReason\" as root node, \"language\":\"reason\" as child node", 
           		example = "{\"rejectedReason\":{\"en\":\"This is unacceptable\",\"ar\":\"هذا غير مقبول\",\"hi\":\"यह अस्वीकार्य है\"}}")
            @FormParam("rejectedReason") String rejectedReason
    ) throws Exception {

        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        "serviceCode="+serviceCode,
                        "greetingId="+greetingId,
                        "msisdn="+msisdn,
                        "rejectedReason="+rejectedReason
                ), ',')
        );
        
        UserTransactionAudit audit = UserTransactionAuditHelper.init(msisdn, ActionCode.REJECT_GREETING,"" + msisdn);
        httpServletRequest.setAttribute(MusicSuiteConstants.ATTR_AUDIT, audit);
        
        JsonRequest request = JsonRequestHelper.init(referenceId, msisdn, ActionCode.REJECT_GREETING);
        httpServletRequest.setAttribute(MusicSuiteConstants.ATTR_EVENT, request);

        ApiResponse<Boolean> response = new ApiResponse<>();
        response.setData(true);

        Service service = MusicSuiteConstants.SERVICE_MAP.get(serviceCode);

        greetingServices.initGenericAuditOnlyByExistingGreetingAction(msisdn, service.getId(), greetingId, audit);
        greetingServices.initGenericSMSOnlyByExistingGreetingAction(msisdn, service.getId(), greetingId, request);

        audit.setUsername((String)MDC.get("_username"));
        
        greetingServices.initRejectedReasonAudit(rejectedReason, request);
        
        greetingServices.rejectOrOverwriteAction(msisdn, service.getId(), greetingId, rejectedReason);
        
        UserTransactionAuditHelper.setResult(audit, response);
        JsonRequestHelper.setResult(request, response);

        logger.info("Return from method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                response.toString());

        return response;

    }
    
    @PUT
    @Path("/{msisdn}/greeting/{greetingId}/suspend")
    public ApiResponse<Boolean> suspendByService(
            @ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.SERVICE_CODE) String serviceCode,
			@ApiParam(required = true)
            @PathParam("greetingId") long greetingId,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.MSISDN) long msisdn
    ) throws Exception {
		logger.info("Start method: {}. {}",
		        new Object(){}.getClass().getEnclosingMethod().getName(),
		        StringUtils.join(Arrays.asList(
		                "serviceCode="+serviceCode,
		                "greetingId="+greetingId,
		                "msisdn="+msisdn
		        ), ',')
		);
    	
		UserTransactionAudit audit = UserTransactionAuditHelper.init(msisdn, ActionCode.DEACTIVATE_GREETING,"" + msisdn);
    	httpServletRequest.setAttribute(MusicSuiteConstants.ATTR_AUDIT, audit);
    	
    	JsonRequest request = JsonRequestHelper.init(referenceId, msisdn, ActionCode.DEACTIVATE_GREETING);
        httpServletRequest.setAttribute(MusicSuiteConstants.ATTR_EVENT, request);
 
    	ApiResponse<Boolean> response = new ApiResponse<>();
    	response.setData(false);
    	
    	Service service = MusicSuiteConstants.SERVICE_MAP.get(serviceCode);
    	
        greetingServices.initGenericAuditOnlyByExistingGreetingAction(msisdn, service.getId(), greetingId, audit);
        greetingServices.initGenericSMSOnlyByExistingGreetingAction(msisdn, service.getId(), greetingId, request);

    	
    	greetingServices.suspendAction(msisdn, greetingId);

    	UserTransactionAuditHelper.setResult(audit, response);
        JsonRequestHelper.setResult(request, response);

    	logger.info("Return from method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                response.toString());
    	
    	return response;
    }
    
    @PUT
    @Path("/{msisdn}/greeting/{greetingId}/deactivate")
    public ApiResponse<Boolean> deactivateByService(
            @ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.SERVICE_CODE) String serviceCode,
			@ApiParam(required = true)
            @PathParam("greetingId") long greetingId,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.MSISDN) long msisdn
    ) throws Exception {

        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        "serviceCode="+serviceCode,
                        "greetingId="+greetingId,
                        "msisdn="+msisdn
                ), ',')
        );
        
        UserTransactionAudit audit = UserTransactionAuditHelper.init(msisdn, ActionCode.DEACTIVATE_GREETING,"" + msisdn);
        httpServletRequest.setAttribute(MusicSuiteConstants.ATTR_AUDIT, audit);
    	
    	JsonRequest request = JsonRequestHelper.init(referenceId, msisdn, ActionCode.DEACTIVATE_GREETING);
        httpServletRequest.setAttribute(MusicSuiteConstants.ATTR_EVENT, request);
 
    	ApiResponse<Boolean> response = new ApiResponse<>();
    	response.setData(false);
    	
    	Service service = MusicSuiteConstants.SERVICE_MAP.get(serviceCode);
    	
        greetingServices.initGenericAuditOnlyByExistingGreetingAction(msisdn, service.getId(), greetingId, audit);
        greetingServices.initGenericSMSOnlyByExistingGreetingAction(msisdn, service.getId(), greetingId, request);

    	
    	greetingServices.deactivateAction(msisdn, greetingId);
    	
        UserTransactionAuditHelper.setResult(audit, response);
        JsonRequestHelper.setResult(request, response);

    	logger.info("Return from method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                response.toString());
    	
    	return response;
    }
    
    @PUT
    @Path("/{msisdn}/greeting/{greetingId}/activate")
    public ApiResponse<Boolean> activateByService(
            @ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.SERVICE_CODE) String serviceCode,
			@ApiParam(required = true)
            @PathParam("greetingId") long greetingId,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.MSISDN) long msisdn
    ) throws Exception {

        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        "serviceCode="+serviceCode,
                        "greetingId="+greetingId,
                        "msisdn="+msisdn
                ), ',')
        );
        
        UserTransactionAudit audit = UserTransactionAuditHelper.init(msisdn, ActionCode.ACTIVATE_GREETING,"" + msisdn);
    	httpServletRequest.setAttribute(MusicSuiteConstants.ATTR_AUDIT, audit);
    	
    	JsonRequest request = JsonRequestHelper.init(referenceId, msisdn, ActionCode.ACTIVATE_GREETING);
        httpServletRequest.setAttribute(MusicSuiteConstants.ATTR_EVENT, request);
 
    	ApiResponse<Boolean> response = new ApiResponse<>();
    	response.setData(false);
    	
    	Service service = MusicSuiteConstants.SERVICE_MAP.get(serviceCode);
    	
        greetingServices.initGenericAuditOnlyByExistingGreetingAction(msisdn, service.getId(), greetingId, audit);
        greetingServices.initGenericSMSOnlyByExistingGreetingAction(msisdn, service.getId(), greetingId, request);


    	greetingServices.activateAction(msisdn, greetingId);
    	
        UserTransactionAuditHelper.setResult(audit, response);
        JsonRequestHelper.setResult(request, response);
    	
    	logger.info("Return from method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                response.toString());
    	
    	return response;
    }

    @PUT
    @Path("/{msisdn}/greeting/{greetingId}/enable")
    @ApiOperation("Enabled a greeting of given MSISDN that was previous approved")
    public ApiResponse<Boolean> enableByService(
            @ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.SERVICE_CODE) String serviceCode,
			@ApiParam(required = true)
            @PathParam("greetingId") long greetingId,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.MSISDN) long msisdn
    ) throws Exception {

        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        "serviceCode="+serviceCode,
                        "greetingId="+greetingId,
                        "msisdn="+msisdn
                ), ',')
        );
        
        UserTransactionAudit audit = UserTransactionAuditHelper.init(msisdn, ActionCode.ENABLE_GREETING,"" + msisdn);
    	httpServletRequest.setAttribute(MusicSuiteConstants.ATTR_AUDIT, audit);
    	
        JsonRequest request = JsonRequestHelper.init(referenceId, msisdn, ActionCode.ENABLE_GREETING);
        httpServletRequest.setAttribute(MusicSuiteConstants.ATTR_EVENT, request);
        
        ApiResponse<Boolean> response = new ApiResponse<>();
        response.setData(true);

        Service service = MusicSuiteConstants.SERVICE_MAP.get(serviceCode);

        greetingServices.initGenericAuditOnlyByExistingGreetingAction(msisdn, service.getId(), greetingId, audit);
        greetingServices.initGenericSMSOnlyByExistingGreetingAction(msisdn, service.getId(), greetingId, request);

        
        greetingServices.enableAction(msisdn, greetingId);

        UserTransactionAuditHelper.setResult(audit, response);
        JsonRequestHelper.setResult(request, response);
        
        logger.info("Return from method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                response.toString());

        return response;

    }

    @PUT
    @Path("/{msisdn}/greeting/{greetingId}/disable")
    @ApiOperation("Disable a greeting of given MSISDN that was previous approved")
    public ApiResponse<Boolean> disableByService(
            @ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.SERVICE_CODE) String serviceCode,
            @ApiParam(required = true)
            @PathParam("greetingId") long greetingId,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.MSISDN) long msisdn
    ) throws Exception {

        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        "serviceCode="+serviceCode,
                        "greetingId="+greetingId,
                        "msisdn="+msisdn
                ), ',')
        );
        
        UserTransactionAudit audit = UserTransactionAuditHelper.init(msisdn, ActionCode.DISABLE_GREETING,"" + msisdn);
        httpServletRequest.setAttribute(MusicSuiteConstants.ATTR_AUDIT, audit);
        
        JsonRequest request = JsonRequestHelper.init(referenceId, msisdn, ActionCode.DISABLE_GREETING);
        httpServletRequest.setAttribute(MusicSuiteConstants.ATTR_EVENT, request);
        
        ApiResponse<Boolean> response = new ApiResponse<>();
        response.setData(true);

        Service service = MusicSuiteConstants.SERVICE_MAP.get(serviceCode);

        greetingServices.initGenericAuditOnlyByExistingGreetingAction(msisdn, service.getId(), greetingId, audit);
        greetingServices.initGenericSMSOnlyByExistingGreetingAction(msisdn, service.getId(), greetingId, request);

        
        greetingServices.disableAction(msisdn, greetingId);

        UserTransactionAuditHelper.setResult(audit, response);
        JsonRequestHelper.setResult(request, response);
        
        logger.info("Return from method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                response.toString());

        return response;

    }
    
    @DELETE
    @Path("/{msisdn}/greeting/{greetingId}/channel/{channelId}/force-terminate/{reason}")
    @ApiOperation("Forced delete of greeting for a specified reason."
    		+ " Used by music-suite-daemon only")
    public ApiResponse<Boolean> forceTerminate(
            @ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.SERVICE_CODE) String serviceCode,
			@ApiParam(required = true)
            @PathParam("greetingId") long greetingId,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.MSISDN) long msisdn,
            @ApiParam(required = true)
            @PathParam("channelId") long channelId,
            @ApiParam(required = true)
            @PathParam("reason") String reason
    ) throws Exception {
    	 logger.info("Start method: {}. {}",
                 new Object(){}.getClass().getEnclosingMethod().getName(),
                 StringUtils.join(Arrays.asList(
                         "serviceCode="+serviceCode,
                         "greetingId="+greetingId,
                         "msisdn="+msisdn,
                         "channelId="+channelId,
                         "reason="+reason
                 ), ',')
         );
    	 
    	 UserTransactionAudit audit = UserTransactionAuditHelper.init(msisdn, ActionCode.FORCE_TERMINATE_GREETING,"" + msisdn);
    	 audit.setChannel(MusicSuiteConstants.CHANNEL_ID_TO_CODE_MAP.get(channelId));
    	 httpServletRequest.setAttribute(MusicSuiteConstants.ATTR_AUDIT, audit);
    	 
         JsonRequest request = JsonRequestHelper.init(referenceId, msisdn, ActionCode.FORCE_TERMINATE_GREETING);
         httpServletRequest.setAttribute(MusicSuiteConstants.ATTR_EVENT, request);
         
         ApiResponse<Boolean> response = new ApiResponse<>();
         response.setData(true);

         Service service = MusicSuiteConstants.SERVICE_MAP.get(serviceCode);

         greetingServices.initGenericAuditOnlyByExistingGreetingAction(msisdn, service.getId(), greetingId, audit);
         greetingServices.initGenericSMSOnlyByExistingGreetingAction(msisdn, service.getId(), greetingId, request);
         
         logger.info("Force terminating greeting with msisdn: {}, and service code: {}", msisdn, serviceCode);
         greetingServices.deleteAction(msisdn, service.getId(), greetingId);

         UserTransactionAuditHelper.setResult(audit, response);
         JsonRequestHelper.setResult(request, response);
         
         logger.info("Return from method: {}. {}",
                 new Object(){}.getClass().getEnclosingMethod().getName(),
                 response.toString());
         
         return response;
    }

    @DELETE
    @Path("/{msisdn}/greeting/{greetingId}")
    @ApiOperation("Delete a specific greeting")
    public ApiResponse<Boolean> deleteByService(
            @ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.SERVICE_CODE) String serviceCode,
			@ApiParam(required = true)
            @PathParam("greetingId") long greetingId,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.MSISDN) long msisdn
    ) throws Exception {

        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        "serviceCode="+serviceCode,
                        "greetingId="+greetingId,
                        "msisdn="+msisdn
                ), ',')
        );
        
        UserTransactionAudit audit = UserTransactionAuditHelper.init(msisdn, ActionCode.REMOVE_GREETING,"" + msisdn);
        httpServletRequest.setAttribute(MusicSuiteConstants.ATTR_AUDIT, audit);
        
        JsonRequest request = JsonRequestHelper.init(referenceId, msisdn, ActionCode.REMOVE_GREETING);
        httpServletRequest.setAttribute(MusicSuiteConstants.ATTR_EVENT, request);
        
        ApiResponse<Boolean> response = new ApiResponse<>();
        response.setData(true);

        Service service = MusicSuiteConstants.SERVICE_MAP.get(serviceCode);
        
        greetingServices.initGenericAuditOnlyByExistingGreetingAction(msisdn, service.getId(), greetingId, audit);
        greetingServices.initGenericSMSOnlyByExistingGreetingAction(msisdn, service.getId(), greetingId, request);


   	 	logger.info("Deleting approved greeting with msisdn: {}, and service code: {}", msisdn, serviceCode);
   	 	greetingServices.deleteAction(msisdn, service.getId(), greetingId);

        UserTransactionAuditHelper.setResult(audit, response);
        JsonRequestHelper.setResult(request, response);
        
        logger.info("Return from method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                response.toString());

        return response;
    }
    
    
    @PUT
    @Path("/{msisdn}/greeting/{greetingId}/default/set")
    @ApiOperation("Set a greeting of given MSISDN that was previous approved as default playback")
    public ApiResponse<Boolean> setGreetingAsDefault(
            @ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.SERVICE_CODE) String serviceCode,
			@ApiParam(required = true)
            @PathParam("greetingId") long greetingId,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.MSISDN) long msisdn
    ) throws Exception {

        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        "serviceCode="+serviceCode,
                        "greetingId="+greetingId,
                        "msisdn="+msisdn
                ), ',')
        );
        
        UserTransactionAudit audit = UserTransactionAuditHelper.init(msisdn, ActionCode.SET_DEFAULT_GREETING,"" + msisdn);
        httpServletRequest.setAttribute(MusicSuiteConstants.ATTR_AUDIT, audit);
        
        JsonRequest request = JsonRequestHelper.init(referenceId, msisdn, ActionCode.SET_DEFAULT_GREETING);
        httpServletRequest.setAttribute(MusicSuiteConstants.ATTR_EVENT, request);
        
        ApiResponse<Boolean> response = new ApiResponse<>();
        response.setData(true);

        Service service = MusicSuiteConstants.SERVICE_MAP.get(serviceCode);
        
        greetingServices.initGenericAuditOnlyByExistingGreetingAction(msisdn, service.getId(), greetingId, audit);
        greetingServices.initGenericSMSOnlyByExistingGreetingAction(msisdn, service.getId(), greetingId, request);

        greetingServices.setGreetingAsDefaultAction(msisdn, service.getId(), greetingId);

        UserTransactionAuditHelper.setResult(audit, response);
        JsonRequestHelper.setResult(request, response);
        
        logger.info("Return from method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                response.toString());

        return response;

    }
    
    @PUT
    @Path("/{msisdn}/greeting/{greetingId}/default/unset")
    @ApiOperation("Remove greeting as default playback for given MSISDN")
    public ApiResponse<Boolean> unsetGreetingAsDefault(
            @ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.SERVICE_CODE) String serviceCode,
			@ApiParam(required = true)
            @PathParam("greetingId") long greetingId,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.MSISDN) long msisdn
    ) throws Exception {

        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        "serviceCode="+serviceCode,
                        "greetingId="+greetingId,
                        "msisdn="+msisdn
                ), ',')
        );
        
        UserTransactionAudit audit = UserTransactionAuditHelper.init(msisdn, ActionCode.UNSET_DEFAULT_GREETING,"" + msisdn);
        httpServletRequest.setAttribute(MusicSuiteConstants.ATTR_AUDIT, audit);
        
        JsonRequest request = JsonRequestHelper.init(referenceId, msisdn, ActionCode.UNSET_DEFAULT_GREETING);
        httpServletRequest.setAttribute(MusicSuiteConstants.ATTR_EVENT, request);
        
        ApiResponse<Boolean> response = new ApiResponse<>();
        response.setData(true);

        Service service = MusicSuiteConstants.SERVICE_MAP.get(serviceCode);

        greetingServices.initGenericAuditOnlyByExistingGreetingAction(msisdn, service.getId(), greetingId, audit);
        greetingServices.initGenericSMSOnlyByExistingGreetingAction(msisdn, service.getId(), greetingId, request);
        
        greetingServices.unsetGreetingAsDefaultAction(msisdn, service.getId(), greetingId);

        UserTransactionAuditHelper.setResult(audit, response);
        JsonRequestHelper.setResult(request, response);
        
        logger.info("Return from method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                response.toString());

        return response;

    }
    
    @POST
    @Consumes(MediaType.APPLICATION_FORM_URLENCODED_VALUE)
    @Path("/{msisdn}/greeting/{greetingId}/channel/{channelId}/reminder")
	public ApiResponse<Boolean> triggerUpsReminder(
			@ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.SERVICE_CODE) String serviceCode,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.MSISDN) long msisdn,
            @ApiParam(required = true)
            @PathParam("greetingId") long greetingId,
            @ApiParam(required = true)
            @PathParam("channelId") long channelId
            ) throws Exception{
    	
    	logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        "serviceCode="+serviceCode,
                        "msisdn="+msisdn,
                        "greetingId="+greetingId,
                        "channelId="+channelId
                ), ',')
        );
    	UserTransactionAudit audit = UserTransactionAuditHelper.init(msisdn, ActionCode.REMINDER_RENEW_GREETING,"" + greetingId);
        audit.setChannel(MusicSuiteConstants.CHANNEL_ID_TO_CODE_MAP.get((long)channelId));
        httpServletRequest.setAttribute(MusicSuiteConstants.ATTR_AUDIT, audit);
        
    	ApiResponse<Boolean> response = new ApiResponse<>();
        response.setData(false);
        
        Service service = MusicSuiteConstants.SERVICE_MAP.get(serviceCode);
        
        greetingServices.initGenericAuditOnlyByExistingGreetingAction(msisdn, service.getId(), greetingId, audit);
        
        if(greetingServices.determineSendReminderSMS(msisdn, service.getId(), greetingId, channelId)){
        	JsonRequest request = JsonRequestHelper.init(referenceId, msisdn, ActionCode.REMINDER_RENEW_GREETING);
            httpServletRequest.setAttribute(MusicSuiteConstants.ATTR_EVENT, request);
            
            greetingServices.initGenericSMSOnlyByExistingGreetingAction(msisdn, service.getId(), greetingId, request);
            request.params().setChannel((int)channelId);
            JsonRequestHelper.setResult(request, response);
        }
        
        UserTransactionAuditHelper.setResult(audit, response);
        
    	logger.info("Return from method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                response.toString());

        return response;
    	
    }
    
    private ApiResponse<Boolean> validateInsertByService(
    		@ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.SERVICE_CODE) String serviceCode,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.MSISDN) long msisdn,
            @BeanParam GreetingBeanParam greetingBeanParam,
            @BeanParam RenewalBeanParam renewalBeanParam,
            @BeanParam StepdownInfoBeanParam stepdownInfoBeanParam
    		) throws Exception {

    	logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        "serviceCode="+serviceCode,
                        "msisdn="+msisdn,
                        greetingBeanParam,
                        renewalBeanParam,
                        stepdownInfoBeanParam
                ), ',')
        );
    	
        ApiResponse<Boolean> response = new ApiResponse<>();
        response.setData(true);

        Service service = MusicSuiteConstants.SERVICE_MAP.get(serviceCode);
        
        // check if user already a subscriber (TBC: pending confirmation on this validation)
        if(!commonServices.verifySubscriberByMsisdnAndServiceId(msisdn, service.getId())) {
        	throw new ProfileNotFoundException().set(ApiException.Metadata.MSISDN, msisdn);
        }
        
        // Blacklist validation
        if(profileDAO.getServiceFeatureBlacklistMapper().getBlacklistCountByMsisdnServiceIdAndFeatureId(msisdn, service.getId(), ServiceFeatureBlacklist.FEATURE_DEPOSIT_GREETING) > 0){
        	throw new MsisdnBlacklistedException().set(ApiException.Metadata.MSISDN, msisdn);
        }
        
        if(greetingBeanParam.getFile() == null || greetingBeanParam.getFile().isEmpty()) {
        	throw new FileTypeInvalidException()
	            .set(ApiException.Metadata.VALUE, greetingBeanParam.getFile())
	            .set(ApiException.Metadata.VALID_VALUES, ".wav");
        }
        
        if(greetingBeanParam.getChannelId() != null) {
        	 Channel channel = coreDAO.getChannelMapper().getById(greetingBeanParam.getChannelId());

             if(channel == null){
                 throw new IdNotExistedException()
                         .set(ApiException.Metadata.ENTITY_NAME, Channel.class.getSimpleName())
                         .set(ApiException.Metadata.ID, greetingBeanParam.getChannelId());
             }
             else {

                 if(!channel.isEnabled()){
                     throw new IdDisabledException()
                             .set(ApiException.Metadata.ENTITY_NAME, Channel.class.getSimpleName())
                             .set(ApiException.Metadata.ID, greetingBeanParam.getChannelId());
                 }

             }	
        }

        
        return response;
    }

    public ApiResponse<Boolean> validateInsertByServiceWithUploadFile(
            @ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.SERVICE_CODE) String serviceCode,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.MSISDN) long msisdn,
            @BeanParam GreetingFileBeanParam greetingFileBeanParam
    ) throws Exception {

        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        "serviceCode="+serviceCode,
                        "msisdn="+msisdn,
                        greetingFileBeanParam.toString()
                ), ',')
        );

        ApiResponse<Boolean> response = new ApiResponse<>();
        response.setData(true);

        Service service = MusicSuiteConstants.SERVICE_MAP.get(serviceCode);
        
        // Basic insert validation
        String fileName = this.getFullFilePath(serviceCode, msisdn, greetingFileBeanParam.getFileContentDisposition());
        GreetingBeanParam greetingBeanParam = new GreetingBeanParam();
        greetingBeanParam.setSetAsDefault(greetingFileBeanParam.getSetAsDefault());
        greetingBeanParam.setChannelId(greetingFileBeanParam.getChannelId());
        greetingBeanParam.setCharged(greetingFileBeanParam.getCharged());
        greetingBeanParam.setSetAsDefault(greetingFileBeanParam.getSetAsDefault());
        greetingBeanParam.setFile(fileName);
        RenewalBeanParam renewalBeanParam = new RenewalBeanParam();
        renewalBeanParam.setDayLifecycle(greetingFileBeanParam.getDayLifecycle());
        renewalBeanParam.setExpiryDate(greetingFileBeanParam.getExpiryDate());
        renewalBeanParam.setRenewable(greetingFileBeanParam.getRenewable());
        validateInsertByService(referenceId, serviceCode, msisdn, greetingBeanParam, renewalBeanParam, new StepdownInfoBeanParam());

        // Validate file type
        String fileType = FileTypeExtractor.extractFileTypeFromContentDisposition(greetingFileBeanParam.getFileContentDisposition());
        FileTypeValidator.validateGreetingFileType(fileType);
        
        // Insert file and validate further
        FileUploader.uploadFile(fileName, greetingFileBeanParam.getFileInputStream());
        File file = new File(FileNameResolver.resolveFileName(fileName));
        try {
        	AudioFileValidator.validateAudioFileFrameRateAndEncodingAndChannel(fileName,
        		"Greeting", file);
        }
        catch(UnsupportedAudioFileException | IOException | ApiException e) {
        	logger.info("Failed audio file validation");
        	FileUploader.removePermFile(fileName);
        	throw e;
        }
        

        logger.info("Return from method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                response.toString());

        return response;

    }
    
    public void validateRenewal(long msisdn, int serviceId, long greetingId) throws ApiException, SQLException {
    	Greeting selected = Optional.ofNullable(profileDAO.getGreetingMapper().getById(greetingId))
    			.orElseThrow(() -> new GreetingNotExistedException()
    					.set(ApiException.Metadata.MSISDN, msisdn).set(ApiException.Metadata.ID, greetingId));
    	
    	if(selected.getProfileMsisdn() != msisdn) {
    		throw new GreetingNotExistedException()
				.set(ApiException.Metadata.MSISDN, msisdn).set(ApiException.Metadata.ID, greetingId);
    	}
    	
        ChargingQueue chargingQueue = profileDAO.getChargingQueueMapper().getByProfileMsisdnActionCodeAndDownloadedId(msisdn, 
        		ActionCode.RENEW_GREETING.getCode(), null, null, greetingId);
        
        if(chargingQueue != null) {
            throw new ChargingCallbackDownloadNotYetReceivedException()
            		.set(ApiException.Metadata.ENTITY_NAME, Greeting.class.getSimpleName())
            		.set(ApiException.Metadata.ID, greetingId);
        }
    	
    	for(Renewal renewal : selected.getRenewalList()) {
        	if(renewal.getErrorCode() == null){
                throw new ChargingCallbackRenewalNotYetReceivedException()
                        .set(ApiException.Metadata.ENTITY_NAME, Greeting.class.getSimpleName())
                        .set(ApiException.Metadata.ID, greetingId);
            }
        }
    	if(!selected.isRenewable() || selected.getDayLifecycle() == null || selected.getExpiryDate() == null){
            throw new NotRenewableException()
                    .set(ApiException.Metadata.ENTITY_NAME, Greeting.class.getSimpleName())
                    .set(ApiException.Metadata.ID, selected.getId());
        }
        if(selected.getServiceId() != serviceId){
            throw new UnrelatedServiceException()
                    .set(ApiException.Metadata.ENTITY_NAME, Greeting.class.getSimpleName())
                    .set(ApiException.Metadata.ID, greetingId)
                    .set(ApiException.Metadata.CODE, coreDAO.getServiceMapper().getById(serviceId).getCode());
        }
    	if(selected.getExpiryDate().after(new Date())) {
        	throw new DateRangeInvalidException()
	        	.set(ApiException.Metadata.START_DATE, selected.getExpiryDate())
	            .set(ApiException.Metadata.END_DATE, new Date());
        }
        if(selected.getApprovalStatus() != ApprovalStatus.APPROVED){
            throw new NotApprovedException()
                    .set(ApiException.Metadata.ENTITY_NAME, Greeting.class.getSimpleName())
                    .set(ApiException.Metadata.ID, greetingId);
        }
        // Skip channel ID validation
    }
   
}
