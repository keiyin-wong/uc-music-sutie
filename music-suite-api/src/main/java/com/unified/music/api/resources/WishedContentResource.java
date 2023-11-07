package com.unified.music.api.resources;

import com.unified.music.api.beanparam.wishedcontent.WishedContentBeanParam;
import com.unified.music.api.constants.MusicSuiteConstants;
import com.unified.music.api.exception.ApiException;
import com.unified.music.api.exception.fail.CallerMsisdnInvalidException;
import com.unified.music.api.exception.fail.IdNotExistedException;
import com.unified.music.api.exception.fail.UnrelatedServiceException;
import com.unified.music.api.model.ApiResponse;
import com.unified.music.api.responsebuilder.wishedcontent.WishedContentResponseBuilder;
import com.unified.music.api.validator.ProfileExtensionValidator;
import com.unified.music.core.dao.mapper.ContentMapper;
import com.unified.music.entities.content.Content;
import com.unified.music.entities.service.Service;
import com.unified.music.entities.wishedcontent.WishedContent;
import com.unified.music.profile.dao.mapper.WishedContentMapper;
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
import java.util.List;
import java.util.stream.Collectors;

@Component
@Path("service/{"+MusicSuiteConstants.SERVICE_CODE+"}/profile/{"+MusicSuiteConstants.MSISDN+"}/wished-content")
@Api(value = "Wished Content Services", produces = MediaType.APPLICATION_JSON_VALUE)
public class WishedContentResource {

    @Autowired
    ProfileExtensionValidator profileExtensionValidator;

    @Autowired
    WishedContentMapper wishedContentMapper;

    @Autowired
    ContentMapper contentMapper;

    @Autowired
    WishedContentResponseBuilder wishedContentResponseBuilder;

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
    @GET
    @Path("/all/caller")
    public ApiResponse<List<WishedContent>> getByServiceAllAsCaller(
            @ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.SERVICE_CODE) String serviceCode,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.MSISDN) long msisdn
            ) throws Exception {

        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        "serviceCode="+serviceCode,
                        "msisdn="+msisdn
                ), ',')
        );

        ApiResponse<List<WishedContent>> response = new ApiResponse<>();

        Service service = MusicSuiteConstants.SERVICE_MAP.get(serviceCode);

        List<WishedContent> wishedContentList = wishedContentMapper.getByCallerMsisdnAndServiceId(msisdn, service.getId());

        response.setData(wishedContentList.stream().map((WishedContent wc) -> {

            try {
                return wishedContentResponseBuilder.build(wc);
            }
            catch (Exception e){
                throw new RuntimeException(e);
            }

        }).collect(Collectors.toList()));

        return response;

    }

    @GET
    @Path("/all/owner")
    public ApiResponse<List<WishedContent>> getByServiceAllAsOwner(
            @ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.SERVICE_CODE) String serviceCode,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.MSISDN) long msisdn
    ) throws Exception {

        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        "serviceCode="+serviceCode,
                        "msisdn="+msisdn
                ), ',')
        );

        ApiResponse<List<WishedContent>> response = new ApiResponse<>();

        Service service = MusicSuiteConstants.SERVICE_MAP.get(serviceCode);

        List<WishedContent> wishedContentList = wishedContentMapper.getByOwnerProfileMsisdnAndServiceId(msisdn, service.getId());

        response.setData(wishedContentList.stream().map((WishedContent wc) -> {

            try {
                return wishedContentResponseBuilder.build(wc);
            }
            catch (Exception e){
                throw new RuntimeException(e);
            }

        }).collect(Collectors.toList()));

        return response;

    }

    @POST
    @Consumes(MediaType.APPLICATION_FORM_URLENCODED_VALUE)
    @Path("/validate")
    public ApiResponse<Boolean> validateInsertByService(
            @ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.SERVICE_CODE) String serviceCode,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.MSISDN) long msisdn,
            @BeanParam WishedContentBeanParam wishedContentBeanParam
    ) throws Exception {

        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        "serviceCode="+serviceCode,
                        "msisdn="+msisdn,
                        wishedContentBeanParam.toString()
                ), ',')
        );

        ApiResponse<Boolean> response = new ApiResponse<>();
        response.setData(true);

        Service service = MusicSuiteConstants.SERVICE_MAP.get(serviceCode);

        if(wishedContentBeanParam.getCallerMsisdn() == null){
            throw new CallerMsisdnInvalidException()
                    .set(ApiException.Metadata.MSISDN, wishedContentBeanParam.getCallerMsisdn());
        }

        Content content = contentMapper.getById(wishedContentBeanParam.getContentId());

        if(content == null){
            throw new IdNotExistedException()
                    .set(ApiException.Metadata.ENTITY_NAME, Content.class.getSimpleName())
                    .set(ApiException.Metadata.ID, wishedContentBeanParam.getContentId());
        }

        if(!content.getContentServiceList().stream().map(cs -> cs.getService().getId())
                .collect(Collectors.toList()).contains(service.getId())){

            throw new UnrelatedServiceException()
                    .set(ApiException.Metadata.ENTITY_NAME, Content.class.getSimpleName())
                    .set(ApiException.Metadata.ID, wishedContentBeanParam.getContentId())
                    .set(ApiException.Metadata.CODE, service.getCode());

        }

        logger.info("Return from method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                response.toString());

        return response;

    }


    @POST
    @Consumes(MediaType.APPLICATION_FORM_URLENCODED_VALUE)
    public ApiResponse<Boolean> insertByService(
            @ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.SERVICE_CODE) String serviceCode,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.MSISDN) long msisdn,
            @BeanParam WishedContentBeanParam wishedContentBeanParam
    ) throws Exception {

        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        "serviceCode="+serviceCode,
                        "msisdn="+msisdn,
                        wishedContentBeanParam.toString()
                ), ',')
        );

        ApiResponse<Boolean> response = new ApiResponse<>();
        response.setData(this.validateInsertByService(referenceId, serviceCode, msisdn, wishedContentBeanParam).getData());

        if(response.getData() == true){

            WishedContent wishedContent = new WishedContent();
            wishedContent.setCallerMsisdn(wishedContentBeanParam.getCallerMsisdn());
            wishedContent.setContentId(wishedContentBeanParam.getContentId());
            wishedContent.setServiceId(MusicSuiteConstants.SERVICE_MAP.get(serviceCode).getId());
            wishedContent.setOwnerProfileMsisdn(msisdn);

            logger.info("Inserting wished content: "+wishedContent.toString());

            int inserted = wishedContentMapper.insert(wishedContent);

            response.setData(inserted > 0);

        }

        logger.info("Return from method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                response.toString());

        return response;

    }

}
