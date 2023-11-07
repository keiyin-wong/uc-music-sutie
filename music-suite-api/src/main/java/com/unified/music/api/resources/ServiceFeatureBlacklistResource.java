package com.unified.music.api.resources;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.ws.rs.BeanParam;
import javax.ws.rs.Consumes;
import javax.ws.rs.DELETE;
import javax.ws.rs.FormParam;
import javax.ws.rs.GET;
import javax.ws.rs.HeaderParam;
import javax.ws.rs.POST;
import javax.ws.rs.Path;
import javax.ws.rs.PathParam;
import javax.ws.rs.QueryParam;

import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;

import com.unified.music.api.beanparam.serviceFeatureBlacklist.ServicePackageBlacklistBeanParam;
import com.unified.music.api.constants.MusicSuiteConstants;
import com.unified.music.api.exception.ApiException;
import com.unified.music.api.exception.error.DataRelatedNotModifiedException;
import com.unified.music.api.model.ApiResponse;
import com.unified.music.api.utils.helper.JsonRequestHelper;
import com.unified.music.api.utils.helper.UpsMappingHelper;
import com.unified.music.api.utils.helper.UserTransactionAuditHelper;
import com.unified.music.entities.ActionCode;
import com.unified.music.entities.service.Service;
import com.unified.music.entities.servicefeatureblacklist.ServiceFeatureBlacklist;
import com.unified.music.entities.usertransactionaudit.UserTransactionAudit;
import com.unified.music.profile.dao.mapper.ServiceFeatureBlacklistMapper;
import com.unified.ups.common.jms.model.JsonRequest;

import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;

@Component
@Path("service/{"+MusicSuiteConstants.SERVICE_CODE+"}/profile/{"+MusicSuiteConstants.MSISDN+"}/service-feature-blacklist")
@Api(value = "Service Feature Blacklist", produces = MediaType.APPLICATION_JSON_VALUE)
public class ServiceFeatureBlacklistResource {
	
	@Autowired HttpServletRequest httpServletRequest;
	
	@Autowired ServiceFeatureBlacklistMapper serviceFeatureBlacklistMapper;
  
    private Logger logger = LoggerFactory.getLogger(this.getClass());
    
 
    @GET
    @ApiOperation("List all service feature blacklist of the given service, msisdn, and featureId (optional)")
    @Path("/all")
    public ApiResponse<List<ServiceFeatureBlacklist>> getByServiceAll(
            @ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.SERVICE_CODE) String serviceCode,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.MSISDN) long msisdn,
            @ApiParam(required = false, value = "-1 : all features, 1 : listen playback, 2 : download & gift, 3 : deposit greeting")
            @QueryParam("featureId") Integer featureId
            ) throws Exception {

        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        "serviceCode="+serviceCode,
                        "msisdn="+msisdn,
                        "featureId=" + featureId
                ), ','));

        ApiResponse<List<ServiceFeatureBlacklist>> response = new ApiResponse<>();

        Service service = MusicSuiteConstants.SERVICE_MAP.get(serviceCode);
        
        List<ServiceFeatureBlacklist> featureBlacklist = this.serviceFeatureBlacklistMapper.getByMsisdnServiceIdAndFeatureId(
        		msisdn, 
        		service.getId(), 
        		featureId
        		);

        logger.info("Feature Blacklist retrieved: {}", featureBlacklist);
        
        response.setData(featureBlacklist);

        return response;
    }



    @POST
    @Consumes(MediaType.APPLICATION_FORM_URLENCODED_VALUE)
    @ApiOperation("Create new service feature blacklist entry, do nothing if entry already exist")
    @Path("/insert-by-service")
    public ApiResponse<Boolean> insertByService(
            @ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.SERVICE_CODE) String serviceCode,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.MSISDN) long msisdn,
            @BeanParam ServicePackageBlacklistBeanParam servicePackageBlacklistBeanParam
    ) throws Exception {

        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        "serviceCode="+serviceCode,
                        "msisdn="+msisdn,
                        servicePackageBlacklistBeanParam.toString()
                ), ',')
        );
        
        UserTransactionAudit audit = UserTransactionAuditHelper.init(msisdn, ActionCode.SET_FEATURE_BLACKLIST, "" + servicePackageBlacklistBeanParam.getFeatureId() );
        audit.setChannel(MusicSuiteConstants.CHANNEL_ID_TO_CODE_MAP.get(servicePackageBlacklistBeanParam.getChannelId().longValue()));
        audit.setActionItemName(ActionCode.SET_FEATURE_BLACKLIST.getDescription());
        audit.setServiceId(MusicSuiteConstants.SERVICE_MAP.get(serviceCode).getId());
        httpServletRequest.setAttribute(MusicSuiteConstants.ATTR_AUDIT, audit);
        
        JsonRequest request = JsonRequestHelper.init(referenceId, msisdn, ActionCode.SET_FEATURE_BLACKLIST);
        int mappedUpsChannelId = UpsMappingHelper.getByChannelId(servicePackageBlacklistBeanParam.getChannelId());
        request.params().setChannel(mappedUpsChannelId);
        request.params().getServiceParams().put("featureId", servicePackageBlacklistBeanParam.getFeatureId());
        httpServletRequest.setAttribute(MusicSuiteConstants.ATTR_EVENT, request);
        
        ApiResponse<Boolean> response = new ApiResponse<>();
        
        Service service = MusicSuiteConstants.SERVICE_MAP.get(serviceCode);
        
        List<ServiceFeatureBlacklist> featureBlacklist = this.serviceFeatureBlacklistMapper.getByMsisdnServiceIdAndFeatureId(
        		msisdn, 
        		service.getId(), 
        		servicePackageBlacklistBeanParam.getFeatureId()
        		);
        
        if(featureBlacklist != null && !featureBlacklist.isEmpty()){
        	logger.info("Feature already blacklisted, will not perform any update: {}", featureBlacklist);
        	response.setData(true);
        }else{
        	ServiceFeatureBlacklist serviceFeatureBlacklist = new ServiceFeatureBlacklist();
        	serviceFeatureBlacklist.setMsisdn(msisdn);
        	serviceFeatureBlacklist.setServiceId(service.getId());
        	serviceFeatureBlacklist.setFeatureId(servicePackageBlacklistBeanParam.getFeatureId());
        	
        	logger.info("Inserting feature blacklist: {}", serviceFeatureBlacklist);
        	
        	int inserted = this.serviceFeatureBlacklistMapper.insert(serviceFeatureBlacklist);
        	
        	logger.info("Feature blacklist entry inserted: {}, id: {}", inserted, serviceFeatureBlacklist.getId());
        	
        	response.setData((inserted > 0));
        }
        
        logger.info("Return from method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                response.toString());

        UserTransactionAuditHelper.setResult(audit, response);
        JsonRequestHelper.setResult(request, response);
        
        return response;
    }
    
    
    @POST
    @Consumes(MediaType.APPLICATION_FORM_URLENCODED_VALUE)
    @ApiOperation("Reset(Delete) and reinsert blacklisted service features")
    @Path("/reset-reinsert-service-blacklist")
    public ApiResponse<Boolean> resetAndReinsertServiceFeatureBlacklist(
            @ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.SERVICE_CODE) String serviceCode,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.MSISDN) long msisdn,
            @ApiParam(required = false)
            @FormParam("serviceFeatureIds") String serviceFeatureIds
    		) throws Exception {
    	
    	logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        "serviceCode="+serviceCode,
                        "msisdn="+msisdn,
                        "serviceFeatureIds="+serviceFeatureIds
                ), ','));
    	
    	ApiResponse<Boolean> response = new ApiResponse<>();
    	
    	Service service = MusicSuiteConstants.SERVICE_MAP.get(serviceCode);
    	Integer serviceId = service.getId();
    	
    	if (serviceFeatureIds == null || serviceFeatureIds.isEmpty()) {
    		// Remove everything from service_feature_blacklist table with the given msisdn and servicecode
    		// And even if user previously has 2 disabled feature, and he/she unchecks all and click save,
    		// the audit will still be as one entry with new action code RESET_AND_REINSERT_FEATURE_BLACKLIST
    		
    		int updated = 0;
    	
    		List<ServiceFeatureBlacklist> serviceFeatureBlacklistList = serviceFeatureBlacklistMapper.getByMsisdnServiceIdAndFeatureId(
    				msisdn, 
    				serviceId,
    				null);
    		
    		// If originally user already disabled some service feature, but decides to uncheck all
    		if (serviceFeatureBlacklistList != null && !serviceFeatureBlacklistList.isEmpty()) {
    			
    	    	UserTransactionAudit audit = UserTransactionAuditHelper.init(msisdn, ActionCode.RESET_AND_REINSERT_FEATURE_BLACKLIST, "");
                audit.setActionItemName(ActionCode.RESET_AND_REINSERT_FEATURE_BLACKLIST.getDescription());
                audit.setServiceId(serviceId);
                
                httpServletRequest.setAttribute(MusicSuiteConstants.ATTR_AUDIT, audit);
                
                JsonRequest request = JsonRequestHelper.init(referenceId, msisdn, ActionCode.RESET_AND_REINSERT_FEATURE_BLACKLIST);
                request.params().getServiceParams().put("featureId", "");
         
                httpServletRequest.setAttribute(MusicSuiteConstants.ATTR_EVENT, request);
    			
    			for (ServiceFeatureBlacklist serviceFeatureBlacklist: serviceFeatureBlacklistList) {
    				updated = serviceFeatureBlacklistMapper.delete(serviceFeatureBlacklist);	
    			}
    			
    	        UserTransactionAuditHelper.setResult(audit, response);
                JsonRequestHelper.setResult(request, response);
    		}
    		
    		response.setData(updated > 0);

    	} else {
    		List<String> selectedServiceFeatureIds = Arrays.asList(serviceFeatureIds.split(","));
    		// Remove everything from service_feauture_blacklist table, then reinsert with the selected ones
    		serviceFeatureBlacklistMapper.deleteByServiceIdAndMsisdn(serviceId, msisdn);
    		
    		int inserted = 0;
    		
    		for (String featureId: selectedServiceFeatureIds) {
    	        ServiceFeatureBlacklist serviceFeatureBlacklist = new ServiceFeatureBlacklist();
    	        serviceFeatureBlacklist.setServiceId(serviceId);
    	        serviceFeatureBlacklist.setFeatureId(Integer.parseInt(featureId));
    	        serviceFeatureBlacklist.setMsisdn(msisdn);
    	        
    	        inserted = serviceFeatureBlacklistMapper.insert(serviceFeatureBlacklist);
    	        
    	        if (inserted <= 0) {
    	        	throw new DataRelatedNotModifiedException()
    	        	.set(ApiException.Metadata.ENTITY_NAME, ServiceFeatureBlacklist.class.getSimpleName());
    	        }
    		}
    		
    		UserTransactionAudit audit = UserTransactionAuditHelper.init(msisdn, ActionCode.RESET_AND_REINSERT_FEATURE_BLACKLIST, "" + selectedServiceFeatureIds.toString());
	        audit.setActionItemName(ActionCode.RESET_AND_REINSERT_FEATURE_BLACKLIST.getDescription());
	        audit.setServiceId(serviceId);
	        
	        httpServletRequest.setAttribute(MusicSuiteConstants.ATTR_AUDIT, audit);
	        
	        JsonRequest request = JsonRequestHelper.init(referenceId, msisdn, ActionCode.RESET_AND_REINSERT_FEATURE_BLACKLIST);
	        request.params().getServiceParams().put("featureId", selectedServiceFeatureIds.toString());
	 
	        httpServletRequest.setAttribute(MusicSuiteConstants.ATTR_EVENT, request);
	        
	        UserTransactionAuditHelper.setResult(audit, response);
            JsonRequestHelper.setResult(request, response);

    		response.setData(inserted > 0);
    	}
    	
        logger.info("Return from method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                response.toString());

    	return response;
    }



    @DELETE
    @ApiOperation("Delete service schedule blacklist setting")
    @Path("/delete-by-service")
    public ApiResponse<Boolean> deleteByService(
            @ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.SERVICE_CODE) String serviceCode,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.MSISDN) long msisdn,
            @ApiParam(required = false, value = "-1 : all features, 1 : listen playback, 2 : download & gift, 3 : deposit greeting")
            @QueryParam("featureId") Integer featureId
    ) throws Exception {

        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        "serviceCode="+serviceCode,
                        "msisdn="+msisdn,
                        "featureId="+featureId
                ), ','));
        
        UserTransactionAudit audit = UserTransactionAuditHelper.init(msisdn, ActionCode.DELETE_FEATURE_BLACKLIST, "" + featureId );
        audit.setActionItemName(ActionCode.DELETE_FEATURE_BLACKLIST.getDescription());
        audit.setServiceId(MusicSuiteConstants.SERVICE_MAP.get(serviceCode).getId());
        
        httpServletRequest.setAttribute(MusicSuiteConstants.ATTR_AUDIT, audit);
        
        JsonRequest request = JsonRequestHelper.init(referenceId, msisdn, ActionCode.DELETE_FEATURE_BLACKLIST);
        request.params().getServiceParams().put("featureId", featureId);
 
        httpServletRequest.setAttribute(MusicSuiteConstants.ATTR_EVENT, request);
                

        ApiResponse<Boolean> response = new ApiResponse<>();
        response.setData(false);

        Service service = MusicSuiteConstants.SERVICE_MAP.get(serviceCode);

        ServiceFeatureBlacklist serviceFeatureBlacklist = new ServiceFeatureBlacklist();
    	serviceFeatureBlacklist.setMsisdn(msisdn);
    	serviceFeatureBlacklist.setServiceId(service.getId());
    	serviceFeatureBlacklist.setFeatureId(featureId);
    	
    	logger.info("Deleting feature blacklist: {}", serviceFeatureBlacklist);
    	
    	int deleted = this.serviceFeatureBlacklistMapper.delete(serviceFeatureBlacklist);
    	
    	logger.info("Feature blacklist entry deleted : {}", deleted);
    	
    	response.setData(deleted > 0);
        
        
        UserTransactionAuditHelper.setResult(audit, response);
        JsonRequestHelper.setResult(request, response);

        logger.info("Return from method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                response.toString());

        return response;

    }

}
