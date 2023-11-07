package com.unified.music.api.resources;

import com.unified.music.api.beanparam.ErrorCodeBeanParam;
import com.unified.music.api.beanparam.RenewalBeanParam;
import com.unified.music.api.beanparam.StepdownInfoBeanParam;
import com.unified.music.api.beanparam.profile.downloadedBundle.DownloadedBundleBeanParam;
import com.unified.music.api.constants.MusicSuiteConstants;
import com.unified.music.api.model.ApiResponse;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiParam;
import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import javax.ws.rs.Consumes;
import javax.ws.rs.FormParam;
import javax.ws.rs.HeaderParam;
import javax.ws.rs.POST;
import javax.ws.rs.Path;
import javax.ws.rs.PathParam;
import javax.ws.rs.core.MediaType;

import java.util.Arrays;

@Component
@Path("profile/{"+MusicSuiteConstants.MSISDN+"}/gift")
@Api(value = "Gift Bundle Services", produces = MediaType.APPLICATION_JSON)
public class GiftBundleResource {

    @Autowired
    DownloadedBundleResource downloadedBundleResource;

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
    @Path("/giftee/{gifteeMsisdn}/bundle/{bundleId}/validate")
    public ApiResponse<Boolean> validateGiftBundle(
            @ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.MSISDN) long msisdn,
            @ApiParam(required = true)
            @PathParam("gifteeMsisdn") long gifteeMsisdn,
            @ApiParam(required = true)
            @PathParam("bundleId") long bundleId
            ) throws Exception {

        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        "msisdn="+msisdn,
                        "gifteeMsisdn="+gifteeMsisdn,
                        "bundleId="+bundleId
                ), ',')
        );

        DownloadedBundleBeanParam downloadedBundleBeanParam = new DownloadedBundleBeanParam();
        downloadedBundleBeanParam.setGifterMsisdn(msisdn);
        downloadedBundleBeanParam.setBundleId(bundleId);
        return downloadedBundleResource.validateInsert(referenceId, gifteeMsisdn, downloadedBundleBeanParam, new RenewalBeanParam(), new ErrorCodeBeanParam());

    }

    @POST
    @Path("/giftee/{gifteeMsisdn}/bundle/{bundleId}")
    @Consumes(MediaType.APPLICATION_FORM_URLENCODED)
    public ApiResponse<Boolean> giftBundle(
            @ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.MSISDN) Long msisdn,
            @ApiParam(required = true)
            @PathParam("gifteeMsisdn") long gifteeMsisdn,
            @ApiParam(required = true)
            @PathParam("bundleId") Long bundleId,
            @ApiParam(required = false, value="Provide only when the download is under a service package, so when the service package is terminated. all linked content will get removed.")
            @FormParam("servicePackageId") Integer servicePackageId
    ) throws Exception {

        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        "msisdn="+msisdn,
                        "gifteeMsisdn="+gifteeMsisdn,
                        "bundleId="+bundleId
                ), ',')
        );

        DownloadedBundleBeanParam downloadedBundleBeanParam = new DownloadedBundleBeanParam();
        downloadedBundleBeanParam.setGifterMsisdn(msisdn);
        downloadedBundleBeanParam.setBundleId(bundleId);
        downloadedBundleBeanParam.setServicePackageId(servicePackageId);
        downloadedBundleBeanParam.setAutoSubscribe(true);
        downloadedBundleBeanParam.setCampaignId(-1L);
        return downloadedBundleResource.insert(
        		referenceId, gifteeMsisdn, downloadedBundleBeanParam, new RenewalBeanParam(), new ErrorCodeBeanParam(),
        		new StepdownInfoBeanParam());

    }


}
