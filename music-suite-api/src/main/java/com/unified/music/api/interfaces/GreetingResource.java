package com.unified.music.api.interfaces;

import javax.ws.rs.Consumes;
import javax.ws.rs.DefaultValue;
import javax.ws.rs.FormParam;
import javax.ws.rs.HeaderParam;
import javax.ws.rs.POST;
import javax.ws.rs.PUT;
import javax.ws.rs.Path;
import javax.ws.rs.PathParam;
import javax.ws.rs.Produces;
import javax.ws.rs.core.Response;

import org.springframework.http.MediaType;

import com.unified.music.api.constants.MusicSuiteConstants;

import io.swagger.annotations.Api;
import io.swagger.annotations.ApiParam;

@Path("service/{"+MusicSuiteConstants.SERVICE_CODE+"}/profile")
@Api(value = "Greeting Services", produces = MediaType.APPLICATION_JSON_VALUE)
public interface GreetingResource {

    @POST
    @Consumes(MediaType.APPLICATION_FORM_URLENCODED_VALUE)
    @Produces(MediaType.APPLICATION_JSON_VALUE)
    @Path("/{msisdn}/greeting/{greetingId}/renewal")
    public Response insertRenewalByService(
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
            
            @ApiParam(required = false)
            @FormParam("errorCode") Integer errorCode,
            @ApiParam(required = false)
            @FormParam("errorDescription")String errorDescription,
            
            @ApiParam(required = false)
            @FormParam("_priceId") Integer priceId,
            @ApiParam(required = false)
            @FormParam("_extendDuration") Integer extendDuration
    ) throws Exception;
    
    @POST
    @Consumes(MediaType.APPLICATION_FORM_URLENCODED_VALUE)
    @Produces(MediaType.APPLICATION_JSON_VALUE)
    @Path("/{msisdn}/greeting")
    public Response insertByService(
    		@ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.HEADER_LANG) String languageId,
            @ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.SERVICE_CODE) String serviceCode,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.MSISDN) long msisdn,
            
            @ApiParam(required = true, value="Relative path of greeting files")
            @FormParam("file")
            String file,
            @ApiParam(required = true)
            @FormParam("channelId") 
            Integer channelId,
            @ApiParam(required = true)
            @FormParam("charged") @DefaultValue(value="true")
            Boolean charged,
            @ApiParam(required = false, value="if given, set the downloadedContent as default content of the user")
            @FormParam("setAsDefault") @DefaultValue(value="false")
            Boolean setAsDefault,
            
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
            @FormParam("_priceId") Integer priceId,
            @ApiParam(required = false)
            @FormParam("_extendDuration") Integer extendDuration
    ) throws Exception;
    
    @PUT
    @Consumes(MediaType.APPLICATION_FORM_URLENCODED_VALUE)
    @Produces(MediaType.APPLICATION_JSON_VALUE)
    @Path("/{msisdn}/greeting/{greetingId}/approve")
    public Response approveByService(
    		@ApiParam(required = true)
            @HeaderParam("_channel") String channelCode,
    		@ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.HEADER_LANG) String languageId,
            @ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.SERVICE_CODE) String serviceCode,
            @ApiParam(required = true)
            @PathParam("greetingId") long greetingId,
            @ApiParam(required = true)            
            @PathParam(MusicSuiteConstants.MSISDN) long msisdn,
            
            // Put empty string "" here to allow jersey pass empty entity validation
            @ApiParam(required = false)
            @FormParam("empty") String emptyText
    ) throws Exception;
}
