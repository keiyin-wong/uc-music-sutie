package com.unified.music.api.resources;

import com.unified.music.api.beanparam.ErrorCodeBeanParam;
import com.unified.music.api.beanparam.RenewalBeanParam;
import com.unified.music.api.beanparam.StepdownInfoBeanParam;
import com.unified.music.api.beanparam.profile.downloadedContent.DownloadedContentBeanParam;
import com.unified.music.api.constants.MusicSuiteConstants;
import com.unified.music.api.exception.ApiException;
import com.unified.music.api.exception.fail.callhistory.CallHistoryAsCallerNotExistedException;
import com.unified.music.api.interfaces.DownloadedContentResource;
import com.unified.music.api.model.ApiResponse;
import com.unified.music.api.services.CommonServices;
import com.unified.music.entities.callhistory.CallHistory;
import com.unified.music.entities.collection.Collection;
import com.unified.music.entities.content.Content;
import com.unified.music.profile.dao.mapper.CallHistoryMapper;

import io.swagger.annotations.Api;
import io.swagger.annotations.ApiParam;
import org.apache.commons.lang3.StringUtils;
import org.glassfish.jersey.client.proxy.WebResourceFactory;
import org.glassfish.jersey.media.multipart.MultiPartFeature;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;

import javax.annotation.PostConstruct;
import javax.ws.rs.Consumes;
import javax.ws.rs.DefaultValue;
import javax.ws.rs.FormParam;
import javax.ws.rs.HeaderParam;
import javax.ws.rs.POST;
import javax.ws.rs.Path;
import javax.ws.rs.PathParam;
import javax.ws.rs.client.Client;
import javax.ws.rs.client.ClientBuilder;
import javax.ws.rs.client.WebTarget;
import javax.ws.rs.core.Response;

import java.util.Arrays;

@Component
@Path("service/{"+MusicSuiteConstants.SERVICE_CODE+"}/profile/{"+MusicSuiteConstants.MSISDN+"}/copy")
@Api(value = "Copy Content Services", produces = MediaType.APPLICATION_JSON_VALUE)
public class CopyContentResource {
	
	private Logger logger = LoggerFactory.getLogger(this.getClass());
	
	@Autowired
	CommonServices commonServices;
 
    @Autowired
    private CallHistoryMapper callHistoryMapper;
    
    @Autowired
    private com.unified.music.api.resources.DownloadedContentResource downloadedContentResource;
    
    @Value("${forward.copy.rbt:false}")
    private boolean isForwardCopyRbt;

    private Content getLatestContentFromCallHistory(int serviceId, long msisdn) throws Exception {
    	
    	CallHistory callHistory = callHistoryMapper.getLatestByCallerMsisdnAndServiceId(msisdn, serviceId);
    	
    	Content content = null;
    	if(callHistory == null){
    		throw new CallHistoryAsCallerNotExistedException().set(ApiException.Metadata.MSISDN, msisdn);
    	}else{
    		Collection lastPlayedCollection = callHistory.getCollection();
    		
    		if(! lastPlayedCollection.isCopyAllowed()){
    			throw new CallHistoryAsCallerNotExistedException().set(ApiException.Metadata.MSISDN, msisdn);
    		}else{
    			content = lastPlayedCollection.getDownloadedContent().getContent();
    		}
    	}

        return content;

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


    @POST
    @Path("/content/{contentId}")
    @Consumes(MediaType.APPLICATION_FORM_URLENCODED_VALUE)
    public ApiResponse<Boolean> copyContent(
            @ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.SERVICE_CODE) String serviceCode,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.MSISDN) long msisdn,
            @ApiParam(required = true)
            @PathParam("contentId") long contentId,
            @ApiParam(required = false, value="if given; only check against this promotion campaign for eligibility")
            @FormParam("campaignId") @DefaultValue(value="-1") Long campaignId,
            @ApiParam(required = false, value="if given; copy content from this msisdn if valid")
            @FormParam("copySourceMsisdn") Long copySourceMsisdn
    ) throws Exception {

        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        "serviceCode="+serviceCode,
                        "msisdn="+msisdn,
                        "contentId="+contentId,
                        "campaignId="+campaignId,
                        "copySourceMsisdn="+copySourceMsisdn
                ), ',')
        );

        DownloadedContentBeanParam downloadedContentBeanParam = new DownloadedContentBeanParam();
        downloadedContentBeanParam.setContentId(contentId);
        downloadedContentBeanParam.setCampaignId(campaignId);
        downloadedContentBeanParam.setIsRetriggerAfterAutoSub(false);
        downloadedContentBeanParam.setGifterMsisdn(null);
        downloadedContentBeanParam.setAutoSubscribe(null);
        downloadedContentBeanParam.setCharged(null);
        downloadedContentBeanParam.setChannelId(MusicSuiteConstants.DEFAULT_CHANNEL.getId().intValue());
        downloadedContentBeanParam.setServicePackageId(MusicSuiteConstants.DEFAULT_SERVICE_PACKAGE_ID_FOR_COPY_RBT);
        downloadedContentBeanParam.setCopySourceMsisdn(copySourceMsisdn);
        
        if(!isForwardCopyRbt){
        	 return this.downloadedContentResource.insertByService(
             		referenceId, serviceCode, msisdn, 
             		downloadedContentBeanParam,
             		new RenewalBeanParam(), 
             		new ErrorCodeBeanParam(),
             		new StepdownInfoBeanParam());
        }else{
        	try{
            	logger.info("Forwarding copy request to music-suite-api");
            	
            	Response response =
            		this.commonServices.musicSuiteDownloadedContentEndpoint.insertByService(
            			null,
    	        		referenceId, serviceCode, msisdn, 
    	        		downloadedContentBeanParam.getGifterMsisdn(),downloadedContentBeanParam.getContentId(),
    	        		downloadedContentBeanParam.getChannelId(), downloadedContentBeanParam.getCharged(),
    	        		downloadedContentBeanParam.getServicePackageId(), downloadedContentBeanParam.getAutoSubscribe(),
    	        		downloadedContentBeanParam.getCampaignId(), downloadedContentBeanParam.getSetAsDefault(),
    	        		downloadedContentBeanParam.getIsRetriggerAfterAutoSub(), downloadedContentBeanParam.getCopySourceMsisdn(),
    	        		true, null, null, 
    	        		null, null, null, null);
            	
            	response.bufferEntity();
    			ApiResponse msResponse = response.readEntity(ApiResponse.class);
    			
    			logger.info("Response received: {}", msResponse);
    			
    			return msResponse;
    			
            }catch(Exception e){
            	logger.warn("Exception", e);
            	throw e;
            }
        }       
    }



    @POST
    @Path("/call-history")
    public ApiResponse<Boolean> copyFromCallHistory(
            @ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.SERVICE_CODE) String serviceCode,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.MSISDN) long msisdn,
            @ApiParam(required = false, value="if given; only check against this promotion campaign for eligibility")
            @FormParam("campaignId") @DefaultValue(value="-1") Long campaignId,
            @ApiParam(required = false, value="if given; copy content from this msisdn if valid")
            @FormParam("copySourceMsisdn") Long copySourceMsisdn
    ) throws Exception {

        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        "serviceCode="+serviceCode,
                        "msisdn="+msisdn,
                        "campaignId="+campaignId,
                        "copySourceMsisdn="+copySourceMsisdn
                ), ',')
        );
        

    	int serviceId = MusicSuiteConstants.SERVICE_MAP.get(serviceCode).getId();    	

        Content content = this.getLatestContentFromCallHistory(serviceId, msisdn);

        DownloadedContentBeanParam downloadedContentBeanParam = new DownloadedContentBeanParam();
        downloadedContentBeanParam.setContentId(content.getId());
        downloadedContentBeanParam.setCampaignId(campaignId);
        downloadedContentBeanParam.setIsRetriggerAfterAutoSub(false);
        downloadedContentBeanParam.setGifterMsisdn(null);
        downloadedContentBeanParam.setAutoSubscribe(null);
        downloadedContentBeanParam.setCharged(null);
        downloadedContentBeanParam.setChannelId(MusicSuiteConstants.DEFAULT_CHANNEL.getId().intValue()); 
        downloadedContentBeanParam.setServicePackageId(MusicSuiteConstants.DEFAULT_SERVICE_PACKAGE_ID_FOR_COPY_RBT);
        downloadedContentBeanParam.setCopySourceMsisdn(copySourceMsisdn);
        
        return this.downloadedContentResource.insertByService(
        		referenceId, serviceCode, msisdn, downloadedContentBeanParam,
        		new RenewalBeanParam(), new ErrorCodeBeanParam(), new StepdownInfoBeanParam());

    }


}
