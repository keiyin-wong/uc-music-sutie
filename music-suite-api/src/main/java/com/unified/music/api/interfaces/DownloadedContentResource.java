package com.unified.music.api.interfaces;

import javax.ws.rs.BeanParam;
import javax.ws.rs.Consumes;
import javax.ws.rs.DefaultValue;
import javax.ws.rs.FormParam;
import javax.ws.rs.HeaderParam;
import javax.ws.rs.POST;
import javax.ws.rs.Path;
import javax.ws.rs.PathParam;
import javax.ws.rs.Produces;
import javax.ws.rs.core.Response;

import org.springframework.http.MediaType;

import com.unified.music.api.beanparam.profile.downloadedContent.DownloadedContentBeanParam;
import com.unified.music.api.constants.MusicSuiteConstants;

import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;

@Path("service/{"+MusicSuiteConstants.SERVICE_CODE+"}/profile/{"+MusicSuiteConstants.MSISDN+"}/downloaded-content")
@Api(value = "Downloaded Content Services", produces = MediaType.APPLICATION_JSON_VALUE)
public interface DownloadedContentResource {
	
	@POST
    @Consumes(MediaType.APPLICATION_FORM_URLENCODED_VALUE)
	@Produces(MediaType.APPLICATION_JSON_VALUE)
    @ApiOperation("Download song into collection. Response from this method is acknowledgement, not final result.")
    public Response insertByService(
    		
    		@ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.HEADER_LANG) String languageId,
            
            @ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.SERVICE_CODE) String serviceCode,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.MSISDN) long msisdn,
            
            @ApiParam(required = false)
            @FormParam("gifterMsisdn") 
        	Long gifterMsisdn,        	
            @ApiParam(required = true)
            @FormParam("contentId")
            Long contentId,            
            @ApiParam(required = true)
            @FormParam("channelId") 
            Integer channelId,            
            @ApiParam(required = true)
            @FormParam("charged") @DefaultValue(value="true")
            Boolean charged,            
            @ApiParam(required = true, value="Provide only when the download is under a service package; so when the service package is terminated. all linked content will get removed.")
            @FormParam("servicePackageId") @DefaultValue(value="0")
            Integer servicePackageId,            
            @ApiParam(required = false, value="true if this download shall trigger an auto subscription request for non-subscriber")
            @FormParam("autoSubscribe") @DefaultValue(value="false")
            Boolean autoSubscribe,            
            @ApiParam(required = false, value="if given; only check against this promotion campaign for eligibility")
            @FormParam("campaignId") @DefaultValue(value="-1")
            Long campaignId,
            @ApiParam(required = false, value="if given, set the downloadedContent as default content of the user")
            @FormParam("setAsDefault") @DefaultValue(value="false")
            Boolean setAsDefault,
            @ApiParam(hidden = true, required = false, value="if given; it indicate this request is re-trigger after autoSub just completed; so promotion checking shall assume is new user.")
            @FormParam("_isRetriggerAfterAutoSub") @DefaultValue(value="false")
            Boolean isRetriggerAfterAutoSub,
            @ApiParam(required = false, value="if given; copy content from this msisdn if valid")
            @FormParam("copySourceMsisdn") Long copySourceMsisdn,
            
            @ApiParam(required = true)
            @FormParam("renewable")
            Boolean renewable,
            @ApiParam(required = false)
            @FormParam("dayLifecycle")
            Integer dayLifecycle,
            @ApiParam(required = false, value = "format: yyyy-MM-dd")
            @FormParam("expiryDate")
            String expiryDate,
            
            @ApiParam(required = false)
            @FormParam("errorCode")
            Integer errorCode,
            @ApiParam(required = false)
            @FormParam("errorDescription")
            String errorDescription,
            
            @ApiParam(required = false)
            @FormParam("_priceId") Integer priceId,
            @ApiParam(required = false)
            @FormParam("_extendDuration") Integer extendDuration
    ) throws Exception ;
	
	
	@POST
    @Consumes(MediaType.APPLICATION_FORM_URLENCODED_VALUE)
	@Produces(MediaType.APPLICATION_JSON_VALUE)
    @Path("/{downloadedContentId}/renewal")
    public Response insertRenewalByService(
            @ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.SERVICE_CODE) String serviceCode,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.MSISDN) long msisdn,
            @ApiParam(required = true)
            @PathParam("downloadedContentId") long downloadedContentId,
            @ApiParam(required = false)
            @FormParam("channelId") Integer channelId,
            
            @ApiParam(required = false)
            @FormParam("errorCode") Integer errorCode,
            @ApiParam(required = false)
            @FormParam("errorDescription")String errorDescription,
            
            @ApiParam(required = false)
            @FormParam("_priceId") Integer priceId,
            @ApiParam(required = false)
            @FormParam("_extendDuration") Integer extendDuration
    ) throws Exception;

}
