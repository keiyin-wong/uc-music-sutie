package com.unified.music.api.resources;

import com.unified.music.api.constants.MusicSuiteConstants;
import com.unified.music.api.exception.ApiException;
import com.unified.music.api.exception.fail.chargingcallback.ChargingCallbackTransactionIdInvalidException;
import com.unified.music.api.model.ApiResponse;
import com.unified.music.api.utils.helper.ChargingHelper;
import com.unified.music.api.utils.helper.UpsMappingHelper;
import com.unified.music.entities.chargingqueue.ChargingQueue;
import com.unified.music.entities.downloadedbundle.DownloadedBundle;
import com.unified.music.entities.downloadedcontent.DownloadedContent;
import com.unified.music.profile.dao.mapper.ChargingQueueMapper;
import com.unified.music.profile.dao.mapper.DownloadedBundleMapper;
import com.unified.music.profile.dao.mapper.DownloadedContentMapper;

import io.swagger.annotations.Api;
import io.swagger.annotations.ApiParam;
import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;

import javax.ws.rs.*;
import java.util.Arrays;

@Component
@Path("profile/{"+MusicSuiteConstants.MSISDN+"}/charging/retry")
@Api(value = "Charging Retry Services", produces = MediaType.APPLICATION_JSON_VALUE)
public class ChargingRetryResource {

    @Autowired
    ChargingQueueMapper chargingQueueMapper;
    
    @Autowired
    DownloadedContentMapper downloadedContentMapper;
    
    @Autowired
    DownloadedBundleMapper downloadedBundleMapper;

    private Logger logger = LoggerFactory.getLogger(this.getClass());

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
    @Consumes(MediaType.APPLICATION_FORM_URLENCODED_VALUE)
    @Path("/validate")
    public ApiResponse<Boolean> validate(
            @ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.MSISDN) long msisdn,
            @ApiParam(required = false)
            @FormParam("transactionId") String transactionId
            ) throws Exception {

        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        "msisdn="+msisdn,
                        "transactionId="+transactionId
                ), ',')
        );

        ApiResponse<Boolean> response = new ApiResponse<>();
        response.setData(true);

        if(transactionId == null){
            throw new ChargingCallbackTransactionIdInvalidException()
                    .set(ApiException.Metadata.VALUE, transactionId);
        }
        else {

            ChargingQueue chargingQueue = chargingQueueMapper.getByProfileMsisdnAndTransactionId(msisdn, transactionId);

            if(chargingQueue == null){
                throw new ChargingCallbackTransactionIdInvalidException()
                        .set(ApiException.Metadata.VALUE, transactionId);
            }

        }



        logger.info("Return from method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                response.toString());

        return response;

    }

    @POST
    @Consumes(MediaType.APPLICATION_FORM_URLENCODED_VALUE)
    public ApiResponse<Boolean> insert(
            @ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.MSISDN) long msisdn,
            @ApiParam(required = false)
            @FormParam("transactionId") String transactionId
    ) throws Exception {

        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        "msisdn="+msisdn,
                        "transactionId="+transactionId
                ), ',')
        );

        ApiResponse<Boolean> response = new ApiResponse<>();
        response.setData(this.validate(referenceId, msisdn, transactionId).getData());

        if(response.getData() == true){
        	String recordLabel = "NA";
        	String cpCode = "NA";

            ChargingQueue chargingQueue = chargingQueueMapper.getByProfileMsisdnAndTransactionId(msisdn, transactionId);

            if(chargingQueue.getDownloadedContentId() != null) {
//            	DownloadedContent dc = downloadedContentMapper.getByProfileMsisdnAndId(msisdn, chargingQueue.getDownloadedContentId());
            	DownloadedContent dc = downloadedContentMapper.getByTransactionId(transactionId);
            	recordLabel = dc.getContent().getRecordLabel() == null || dc.getContent().getRecordLabel().getName() == null
            			? "NA" : dc.getContent().getRecordLabel().getName();
            	cpCode = dc.getContent().getContentProvider().getCpCode() == null ? "NA" : dc.getContent().getContentProvider().getCpCode();
            }
            
            if(chargingQueue.getDownloadedBundleId() != null) {
            	DownloadedBundle db = downloadedBundleMapper.getByProfileMsisdnAndId(msisdn, chargingQueue.getDownloadedBundleId());
            	recordLabel = db.getBundle().getDefaultBundleItemList() == null || 
            			db.getBundle().getDefaultBundleItemList().get(0) == null || 
    					db.getBundle().getDefaultBundleItemList().get(0).getContent() == null ||
    					db.getBundle().getDefaultBundleItemList().get(0).getContent().getRecordLabel() == null || 
						db.getBundle().getDefaultBundleItemList().get(0).getContent().getRecordLabel().getName() == null
            			? "NA" : db.getBundle().getDefaultBundleItemList().get(0).getContent().getRecordLabel().getName();
            	cpCode = db.getBundle().getContentProvider().getCpCode() == null ? "NA" : db.getBundle().getContentProvider().getCpCode();
            }
            
            ChargingHelper chargingHelperObj = new ChargingHelper.Builder(referenceId)
            		.withRequestId(chargingQueue.getTransactionId())
            		.withMsisdn(chargingQueue.getProfileMsisdn())
            		.withActionCode(UpsMappingHelper.mapActionCode(chargingQueue.getActionCode()))
            		.withPriceValue(chargingQueue.getPriceValue())
            		.withPriceDescription(chargingQueue.getPriceDescription())
            		.withBillId(chargingQueue.getExternalBillId())
            		.withItemId(null)
            		.withItemDesc(null)
            		.withAdditionalData1(recordLabel)
            		.withAdditionalData2(cpCode)
            		.build();
            
            Boolean chargingResponse = ChargingHelper.forwardForCharging(chargingHelperObj);
            logger.info("Response from charging helper: "+chargingResponse);

            int updated = 0;

            if(chargingResponse == true){
                updated = chargingQueueMapper.markAsSuccess(chargingQueue);
            }
            else {
                updated = chargingQueueMapper.markAsFailed(chargingQueue);
            }

            response.setData(updated > 0);

        }

        logger.info("Return from method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                response.toString());

        return response;

    }


}
