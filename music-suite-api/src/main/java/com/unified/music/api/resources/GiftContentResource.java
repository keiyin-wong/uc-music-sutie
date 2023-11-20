package com.unified.music.api.resources;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import javax.servlet.http.HttpServletRequest;
import javax.ws.rs.BeanParam;
import javax.ws.rs.GET;
import javax.ws.rs.HeaderParam;
import javax.ws.rs.POST;
import javax.ws.rs.Path;
import javax.ws.rs.PathParam;

import com.unified.music.entities.gift.PendingGift;
import io.swagger.annotations.ApiOperation;
import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;

import com.unified.music.api.beanparam.ErrorCodeBeanParam;
import com.unified.music.api.beanparam.RenewalBeanParam;
import com.unified.music.api.beanparam.StepdownInfoBeanParam;
import com.unified.music.api.beanparam.profile.downloadedContent.DownloadedContentBeanParam;
import com.unified.music.api.constants.MusicSuiteConstants;
import com.unified.music.api.exception.ApiException;
import com.unified.music.api.exception.fail.IdNotExistedException;
import com.unified.music.api.exception.fail.MsisdnBlacklistedException;
import com.unified.music.api.exception.fail.profile.ProfileNotFoundException;
import com.unified.music.api.model.ApiResponse;
import com.unified.music.api.services.CommonServices;
import com.unified.music.api.utils.helper.JsonRequestHelper;
import com.unified.music.api.utils.helper.UpsMappingHelper;
import com.unified.music.api.utils.helper.UserTransactionAuditHelper;
import com.unified.music.core.dao.mapper.CoreDAO;
import com.unified.music.entities.ActionCode;
import com.unified.music.entities.content.Content;
import com.unified.music.entities.service.Service;
import com.unified.music.entities.servicefeatureblacklist.ServiceFeatureBlacklist;
import com.unified.music.entities.usertransactionaudit.UserTransactionAudit;
import com.unified.music.profile.dao.mapper.ProfileDAO;
import com.unified.ups.common.jms.model.JsonRequest;

import io.swagger.annotations.Api;
import io.swagger.annotations.ApiParam;

@Component
@Path("service/{"+MusicSuiteConstants.SERVICE_CODE+"}/profile/{"+MusicSuiteConstants.MSISDN+"}/gift")
@Api(value = "Gift Content Services", produces = MediaType.APPLICATION_JSON_VALUE)
public class GiftContentResource {
	
	@Autowired
	HttpServletRequest httpServletRequest;

    @Autowired
    DownloadedContentResource downloadedContentResource;
    
    @Autowired
    CommonServices commonServices;
    
    @Autowired
    CoreDAO coreDAO;
    
    @Autowired
    ProfileDAO profileDAO; 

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

    // TODO hide validate method from swagger
    @POST
    @Path("/giftee/{gifteeMsisdn}/validate")
    public ApiResponse<Boolean> validateGiftContentByService(
            @ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.SERVICE_CODE) String serviceCode,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.MSISDN) long msisdn,
            @ApiParam(required = true)
            @PathParam("gifteeMsisdn") long gifteeMsisdn
            ) throws Exception {

        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        "serviceCode="+serviceCode,
                        "msisdn="+msisdn,
                        "gifteeMsisdn="+gifteeMsisdn
                ), ',')
        );
        ApiResponse<Boolean> response = new ApiResponse<>();
        response.setData(true);
        
        Service service = MusicSuiteConstants.SERVICE_MAP.get(serviceCode);
        
        if(!commonServices.verifySubscriberByMsisdnAndServiceId(msisdn, service.getId())){
        	throw new ProfileNotFoundException().set(ApiException.Metadata.MSISDN, msisdn);
        }
        
        if(profileDAO.getServiceFeatureBlacklistMapper().getBlacklistCountByMsisdnServiceIdAndFeatureId(msisdn, service.getId(), ServiceFeatureBlacklist.FEATURE_DOWNLOAD_AND_GIFT) > 0){
        	throw new MsisdnBlacklistedException().set(ApiException.Metadata.MSISDN, msisdn);
        };
        return response;
    }

    @POST
    @Path("/giftee/{gifteeMsisdn}")
    @ApiOperation(value = "Sending gift content to a giftee")
    public ApiResponse<Boolean> giftContent(
            @ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.SERVICE_CODE) String serviceCode,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.MSISDN) long msisdn,
            @ApiParam(required = true)
            @PathParam("gifteeMsisdn") long gifteeMsisdn,
            @BeanParam DownloadedContentBeanParam dcBeanParam,
            @BeanParam RenewalBeanParam renewalBeanParam
    ) throws Exception {

        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        "serviceCode="+serviceCode,
                        "msisdn="+msisdn,
                        "gifteeMsisdn="+gifteeMsisdn,
                        dcBeanParam.toString(),
                        renewalBeanParam.toString()
                ), ',')
        );
        
        UserTransactionAudit audit = UserTransactionAuditHelper.init(msisdn, ActionCode.GIFT_INSERTION_ATTEMPT, "" + dcBeanParam.getContentId());
        httpServletRequest.setAttribute(MusicSuiteConstants.ATTR_AUDIT, audit);
        JsonRequest request = JsonRequestHelper.init(referenceId, msisdn, ActionCode.GIFT_INSERTION_ATTEMPT);
        httpServletRequest.setAttribute(MusicSuiteConstants.ATTR_EVENT, request);
        
        audit.setGifteeMsisdn(gifteeMsisdn);
        audit.setServiceId(MusicSuiteConstants.SERVICE_MAP.get(serviceCode).getId());
        audit.setChannel(MusicSuiteConstants.CHANNEL_ID_TO_CODE_MAP.get(dcBeanParam.getChannelId().longValue()));
        Content selected = coreDAO.getContentMapper().getById(dcBeanParam.getContentId());
        Optional.ofNullable(selected).orElseThrow(() -> new IdNotExistedException()
        		.set(ApiException.Metadata.ENTITY_NAME, Content.class.getSimpleName()).set(ApiException.Metadata.ID, dcBeanParam.getContentId()));
        audit.setActionItemName(selected.getName());
        audit.setCpId(selected.getContentProvider().getId().intValue());
        audit.setMusicLabelId(selected.getRecordLabel() == null ? -1 : selected.getRecordLabel().getId().intValue());
        audit.setArtistName(selected.getArtistList().stream().map(s -> s.getName()).collect(Collectors.joining(",")));
        
        int mappedUpsChannelId = UpsMappingHelper.getByChannelId(dcBeanParam.getChannelId());
        request.params().setChannel(mappedUpsChannelId);
        request.params().setServiceParam("" + selected.getId());
        request.params().setServiceParam2(selected.getName());
        request.params().getServiceParams().put("gifteeMsisdn", gifteeMsisdn);
        
        this.validateGiftContentByService(referenceId, serviceCode, msisdn, gifteeMsisdn);
        
        ApiResponse<Boolean> response = new ApiResponse<>();
        response.setData(true);
        
        UserTransactionAuditHelper.setResult(audit, response);
        JsonRequestHelper.setResult(request, response);
        this.commonServices.manualInsertAuditAndSendJson(httpServletRequest);
        
        dcBeanParam.setGifterMsisdn(msisdn);

        // TODO add flow for asking giftee msisdn consent of accepting gift

        return downloadedContentResource.insertByService(
        		referenceId, serviceCode, gifteeMsisdn, dcBeanParam,
        		renewalBeanParam, new ErrorCodeBeanParam(), new StepdownInfoBeanParam());
    }

    @GET
    @Path("/pending-send")
    @ApiOperation(value = "List pending gift as gifter")
    public ApiResponse<List<PendingGift>> listPendingGiftAsGifter(
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.MSISDN) long msisdn) {
        // TODO implement listPendingGiftAsGifter
        return null;
    }

    @GET
    @Path("/pending-receive")
    @ApiOperation(value = "List pending gift as giftee")
    public ApiResponse<List<PendingGift>> listPendingGiftAsGiftee(
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.MSISDN) long msisdn) {
        // TODO implement listPendingGiftAsGiftee
        return null;
    }

    @POST
    @Path("/accept-gift-by-gift-code/{giftCode}")
    @ApiOperation(value = "Accept gift content by give gift code")
    public ApiResponse<Boolean> acceptGiftContentByGiftCode(
            @ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.SERVICE_CODE) String serviceCode,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.MSISDN) long msisdn,
            @ApiParam(required = true)
            @PathParam("giftCode") String giftCode
    ) throws Exception {

        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        "serviceCode="+serviceCode,
                        "msisdn="+msisdn,
                        "giftCode="+giftCode
                ), ',')
        );

        // TODO implements acceptGiftContent

        return null;
    }
}
