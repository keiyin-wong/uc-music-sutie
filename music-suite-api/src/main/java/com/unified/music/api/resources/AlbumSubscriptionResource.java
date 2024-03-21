package com.unified.music.api.resources;

import com.unified.music.api.beanparam.ErrorCodeBeanParam;
import com.unified.music.api.beanparam.RenewalBeanParam;
import com.unified.music.api.beanparam.albumsubscription.AlbumSubscriptionBeanParam;
import com.unified.music.api.constants.MusicSuiteConstants;
import com.unified.music.api.model.ApiResponse;
import com.unified.music.entities.album.Album;
import com.unified.music.entities.albumsubscription.AlbumSubscription;
import com.unified.music.entities.chargingqueue.ChargingQueue;
import com.unified.music.entities.content.Content;
import com.unified.music.entities.downloadedcontent.DownloadedContent;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;

import javax.ws.rs.BeanParam;
import javax.ws.rs.DELETE;
import javax.ws.rs.FormParam;
import javax.ws.rs.HeaderParam;
import javax.ws.rs.POST;
import javax.ws.rs.Path;
import javax.ws.rs.PathParam;

/**
 * For DIY package feature for Maxis CRT
 *
 */
@Component
@Path("service/{"+ MusicSuiteConstants.SERVICE_CODE+"}/album-subscription")
@Api(value = "Album Subscription Services", produces = MediaType.APPLICATION_JSON_VALUE)
public class AlbumSubscriptionResource {


    /**
     * Subscribe to an album
     * @param referenceId
     * @param serviceCode
     * @param albumSubscriptionBeanParam
     * @param renewalBeanParam
     * @return
     */
    @POST
    @Path("subscribe")
    @ApiOperation(value = "Subscribe to an album (i.e. DIY package, etc)")
    public ApiResponse<Boolean> subscribeToAlbum(
            @ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.SERVICE_CODE) String serviceCode,
            @BeanParam AlbumSubscriptionBeanParam albumSubscriptionBeanParam,
            @BeanParam RenewalBeanParam renewalBeanParam
    ){
        // TODO implement subscribeToAlbum
        return null;
    }

    @DELETE
    @Path("unsubscribe")
    @ApiOperation(value = "Unsubscribe from an album (i.e. DIY package, etc)")
    public ApiResponse<Boolean> unsubscribeFromAlbum(
            @ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.SERVICE_CODE) String serviceCode,
            @ApiParam(required = true)
            @FormParam(MusicSuiteConstants.MSISDN) Long msisdn,
            @ApiParam(required = true)
            @FormParam("albumId") Long albumId,
            @ApiParam(required = true)
            @FormParam("channelId") Integer channelId
    ){
        // TODO implement unsubscribeFromAlbum
        return null;
    }

    @POST
    @Path("switch-album")
    @ApiOperation(value = "Switch album of subscription (i.e. DIY package, etc). No charging, no extension of subscription")
    public ApiResponse<Boolean> switchAlbum(
            @ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.SERVICE_CODE) String serviceCode,
            @ApiParam(required = true)
            @FormParam(MusicSuiteConstants.MSISDN) Long msisdn,
            @ApiParam(required = true)
            @FormParam("albumId") Long albumId,
            @ApiParam(required = true)
            @FormParam("newAlbumId") Long newAlbumId,
            @ApiParam(required = true)
            @FormParam("channelId") Integer channelId
    ){
        // TODO implement swapAlbum
        return null;
    }


    /**
     * For callback from ChargingCallbackResource, not a REST endpoint
     * @param referenceId
     * @param serviceCode
     * @param msisdn
     * @param downloadedContentId
     * @param renewalId
     * @param transactionId
     * @param errorCodeBeanParam
     * @param chargingQueue
     * @param albumSubscription
     * @param auditAlbum
     * @return
     */
    public ApiResponse<Boolean> callbackRenewalByService(
            String referenceId, String serviceCode, long msisdn,
            long downloadedContentId, long renewalId, String transactionId,
            ErrorCodeBeanParam errorCodeBeanParam, ChargingQueue chargingQueue,
            AlbumSubscription albumSubscription, Album auditAlbum
    ){
        // TODO implement callbackRenewalByService
        return null;
    }
}
