package com.unified.music.api.resources;

import java.util.Arrays;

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

import org.apache.commons.lang3.StringUtils;
import org.glassfish.jersey.client.proxy.WebResourceFactory;
import org.glassfish.jersey.media.multipart.FormDataParam;
import org.glassfish.jersey.media.multipart.MultiPartFeature;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;

import com.unified.music.api.beanparam.profile.downloadedContent.DownloadedContentBeanParam;
import com.unified.music.api.constants.MusicSuiteConstants;
import com.unified.music.api.exception.ApiException;
import com.unified.music.api.exception.fail.callhistory.CallHistoryAsCallerNotExistedException;
import com.unified.music.api.interfaces.DownloadedContentResource;
import com.unified.music.api.model.ApiResponse;
import com.unified.music.entities.callhistory.CallHistory;
import com.unified.music.entities.collection.Collection;
import com.unified.music.entities.content.Content;
import com.unified.music.profile.dao.mapper.CallHistoryMapper;

import io.swagger.annotations.Api;
import io.swagger.annotations.ApiParam;

@Component
@Path("service/{"+MusicSuiteConstants.SERVICE_CODE+"}/profile/{"+MusicSuiteConstants.MSISDN+"}/copy")
@Api(value = "Copy Content Services", produces = MediaType.APPLICATION_JSON_VALUE)
public class CopyContentResource {
	
	private Logger logger = LoggerFactory.getLogger(this.getClass());
 
    @Autowired
    private CallHistoryMapper callHistoryMapper;
    
    
    
    @Value("${music-suite.url:http://localhost:18081/music-suite/}") 
    private String musicSuiteApiUrl;
    
    @Value("${music-suite.copy.auto.subscribe:true}")
    private boolean autoSubscribe;
    
    private DownloadedContentResource musicSuiteDownloadedContentEndpoint;
    
    
    @PostConstruct
    public void init(){
    	
    	Client client = ClientBuilder.newBuilder().register(MultiPartFeature.class).build();    	
    	WebTarget target = client.target(this.musicSuiteApiUrl);
    	
    	this.musicSuiteDownloadedContentEndpoint = WebResourceFactory.newResource(DownloadedContentResource.class, target);
    	
    }
    
    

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
        downloadedContentBeanParam.setAutoSubscribe(this.autoSubscribe);
        downloadedContentBeanParam.setCharged(null);
        downloadedContentBeanParam.setChannelId(MusicSuiteConstants.DEFAULT_CHANNEL.getId().intValue());
        downloadedContentBeanParam.setServicePackageId(MusicSuiteConstants.DEFAULT_SERVICE_PACKAGE_ID_FOR_COPY_RBT);
        downloadedContentBeanParam.setCopySourceMsisdn(copySourceMsisdn);
        

        try{
        	logger.info("Forwarding copy request to music-suite-api @ {}", this.musicSuiteApiUrl);
        	
        	Response response =
        		this.musicSuiteDownloadedContentEndpoint.insertByService(
	        		referenceId, serviceCode, msisdn, 
	        		downloadedContentBeanParam.getGifterMsisdn(),downloadedContentBeanParam.getContentId(),
	        		downloadedContentBeanParam.getChannelId(), downloadedContentBeanParam.getCharged(),
	        		downloadedContentBeanParam.getServicePackageId(), downloadedContentBeanParam.getAutoSubscribe(),
	        		downloadedContentBeanParam.getCampaignId(), downloadedContentBeanParam.getIsRetriggerAfterAutoSub(),
	        		downloadedContentBeanParam.getCopySourceMsisdn(),
	        		true, null, null, 
	        		null, null);
        	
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
