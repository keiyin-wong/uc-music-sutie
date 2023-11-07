package com.unified.music.api.resources;

import com.unified.music.api.beanparam.callerblacklist.CallerBlacklistBeanParam;
import com.unified.music.api.constants.MusicSuiteConstants;
import com.unified.music.api.exception.ApiException;
import com.unified.music.api.exception.fail.CallerMsisdnInvalidException;
import com.unified.music.api.exception.fail.CallerNameInvalidException;
import com.unified.music.api.exception.fail.IdDeleteException;
import com.unified.music.api.exception.fail.IdNotExistedException;
import com.unified.music.api.exception.fail.MsisdnDeleteException;
import com.unified.music.api.exception.fail.UnrelatedServiceException;
import com.unified.music.api.model.ApiResponse;
import com.unified.music.api.validator.ProfileExtensionValidator;
import com.unified.music.entities.album.Album;
import com.unified.music.entities.callerblacklist.CallerBlacklist;
import com.unified.music.entities.callerlist.CallerList;
import com.unified.music.entities.service.Service;
import com.unified.music.profile.dao.mapper.CallerBlacklistMapper;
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

@Component
@Path("service/{"+MusicSuiteConstants.SERVICE_CODE+"}/profile/{"+MusicSuiteConstants.MSISDN+"}/caller-blacklist")
@Api(value = "Caller Blacklist Services", produces = MediaType.APPLICATION_JSON_VALUE)
public class CallerBlacklistResource {

    @Autowired
    ProfileExtensionValidator profileExtensionValidator;

    @Autowired
    CallerBlacklistMapper callerBlacklistMapper;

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
    @Path("/all")
    public ApiResponse<List<CallerBlacklist>> getByServiceAll(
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

        ApiResponse<List<CallerBlacklist>> response = new ApiResponse<>();

        Service service = MusicSuiteConstants.SERVICE_MAP.get(serviceCode);

        List<CallerBlacklist> callerBlacklistList = callerBlacklistMapper.getByProfileMsisdnAndServiceId(msisdn, service.getId());

        response.setData(callerBlacklistList);

        return response;

    }

    @GET
    @Path("/{callerBlacklistId}")
    public ApiResponse<CallerBlacklist> getByServiceAndId(
            @ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.SERVICE_CODE) String serviceCode,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.MSISDN) long msisdn,
            @ApiParam(required = true)
            @PathParam("callerBlacklistId") long callerBlacklistId
    ) throws Exception {

        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        "serviceCode="+serviceCode,
                        "msisdn="+msisdn,
                        "callerBlacklistId="+callerBlacklistId
                ), ',')
        );

        ApiResponse<CallerBlacklist> response = new ApiResponse<>();

        Service service = MusicSuiteConstants.SERVICE_MAP.get(serviceCode);

        CallerBlacklist selected = callerBlacklistMapper.getByProfileMsisdnAndId(msisdn, callerBlacklistId);

        if(selected != null && selected.getServiceId() == service.getId()){
            response.setData(selected);
        }

        logger.info("Return from method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                response.toString());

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
            @BeanParam CallerBlacklistBeanParam callerBlacklistBeanParam
    ) throws Exception {

        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        "serviceCode="+serviceCode,
                        "msisdn="+msisdn,
                        callerBlacklistBeanParam.toString()
                ), ',')
        );

        ApiResponse<Boolean> response = new ApiResponse<>();
        response.setData(true);

        Service service = MusicSuiteConstants.SERVICE_MAP.get(serviceCode);

        if(callerBlacklistBeanParam.getCallerName() == null || callerBlacklistBeanParam.getCallerName().isEmpty()){
            throw new CallerNameInvalidException()
                    .set(ApiException.Metadata.VALUE, callerBlacklistBeanParam.getCallerName());
        }

        if(callerBlacklistBeanParam.getCallerMsisdn() == null){
            throw new CallerMsisdnInvalidException()
                    .set(ApiException.Metadata.MSISDN, callerBlacklistBeanParam.getCallerMsisdn());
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
            @BeanParam CallerBlacklistBeanParam callerBlacklistBeanParam
    ) throws Exception {

        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        "serviceCode="+serviceCode,
                        "msisdn="+msisdn,
                        callerBlacklistBeanParam.toString()
                ), ',')
        );

        ApiResponse<Boolean> response = new ApiResponse<>();
        response.setData(this.validateInsertByService(referenceId, serviceCode, msisdn, callerBlacklistBeanParam).getData());

        if(response.getData() == true){

            CallerBlacklist callerBlacklist = new CallerBlacklist();
            callerBlacklist.setProfileMsisdn(msisdn);
            callerBlacklist.setCallerName(callerBlacklistBeanParam.getCallerName());
            callerBlacklist.setCallerMsisdn(callerBlacklistBeanParam.getCallerMsisdn());
            callerBlacklist.setEnabled(true);
            callerBlacklist.setServiceId(MusicSuiteConstants.SERVICE_MAP.get(serviceCode).getId());

            logger.info("Inserting caller blacklist: "+callerBlacklist.toString());

            int inserted = callerBlacklistMapper.insert(callerBlacklist);

            response.setData(inserted > 0);

        }

        logger.info("Return from method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                response.toString());

        return response;

    }

    @PUT
    @Consumes(MediaType.APPLICATION_FORM_URLENCODED_VALUE)
    @Path("/{callerBlacklistId}/validate")
    public ApiResponse<Boolean> validateUpdateByService(
            @ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.SERVICE_CODE) String serviceCode,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.MSISDN) long msisdn,
            @ApiParam(required = true)
            @PathParam("callerBlacklistId") long callerBlacklistId,
            @BeanParam CallerBlacklistBeanParam callerBlacklistBeanParam
    ) throws Exception {

        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        "serviceCode="+serviceCode,
                        "msisdn="+msisdn,
                        "callerBlacklistId="+callerBlacklistId,
                        callerBlacklistBeanParam.toString()
                ), ',')
        );

        ApiResponse<Boolean> response = new ApiResponse<>();
        response.setData(true);

        Service service = MusicSuiteConstants.SERVICE_MAP.get(serviceCode);

        CallerBlacklist callerBlacklist = callerBlacklistMapper.getByProfileMsisdnAndId(msisdn, callerBlacklistId);

        if(callerBlacklist == null){
            throw new IdNotExistedException()
                    .set(ApiException.Metadata.ENTITY_NAME, CallerBlacklist.class.getSimpleName())
                    .set(ApiException.Metadata.ID, callerBlacklistId);
        }

        if(callerBlacklist.getServiceId() != service.getId()){
            throw new UnrelatedServiceException()
                    .set(ApiException.Metadata.ENTITY_NAME, CallerBlacklist.class.getSimpleName())
                    .set(ApiException.Metadata.ID, callerBlacklistId)
                    .set(ApiException.Metadata.CODE, service.getCode());
        }

        logger.info("Return from method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                response.toString());

        return response;

    }

    @PUT
    @Consumes(MediaType.APPLICATION_FORM_URLENCODED_VALUE)
    @Path("/{callerBlacklistId}")
    public ApiResponse<Boolean> updateByService(
            @ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.SERVICE_CODE) String serviceCode,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.MSISDN) long msisdn,
            @ApiParam(required = true)
            @PathParam("callerBlacklistId") long callerBlacklistId,
            @BeanParam CallerBlacklistBeanParam callerBlacklistBeanParam
    ) throws Exception {

        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        "serviceCode="+serviceCode,
                        "msisdn="+msisdn,
                        "callerBlacklistId="+callerBlacklistId,
                        callerBlacklistBeanParam.toString()
                ), ',')
        );

        ApiResponse<Boolean> response = new ApiResponse<>();
        response.setData(this.validateUpdateByService(referenceId, serviceCode, msisdn, callerBlacklistId, callerBlacklistBeanParam).getData());

        if(response.getData() == true){

            CallerBlacklist callerBlacklist = callerBlacklistMapper.getByProfileMsisdnAndId(msisdn, callerBlacklistId);

            if(callerBlacklistBeanParam.getCallerName() != null){
                callerBlacklist.setCallerName(callerBlacklistBeanParam.getCallerName());
            }

            if(callerBlacklistBeanParam.getCallerMsisdn() != null){
                callerBlacklist.setCallerMsisdn(callerBlacklistBeanParam.getCallerMsisdn());
            }

            logger.info("Updating caller blacklist: "+callerBlacklist.toString());

            int updated = callerBlacklistMapper.update(callerBlacklist);
            response.setData((updated > 0));

        }

        logger.info("Return from method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                response.toString());

        return response;

    }

    @PUT
    @Path("/{callerBlacklistId}/enable")
    public ApiResponse<Boolean> enableByService(
            @ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.SERVICE_CODE) String serviceCode,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.MSISDN) long msisdn,
            @ApiParam(required = true)
            @PathParam("callerBlacklistId") long callerBlacklistId
    ) throws Exception {

        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        "serviceCode="+serviceCode,
                        "msisdn="+msisdn,
                        "callerBlacklistId="+callerBlacklistId
                ), ',')
        );

        ApiResponse<Boolean> response = new ApiResponse<>();
        response.setData(false);

        Service service = MusicSuiteConstants.SERVICE_MAP.get(serviceCode);

        CallerBlacklist selected = callerBlacklistMapper.getByProfileMsisdnAndId(msisdn, callerBlacklistId);

        if(selected != null && selected.getServiceId() == service.getId()){

            selected.setEnabled(true);

            logger.info("Enabling caller blacklist: "+selected.toString());

            int updated = callerBlacklistMapper.enableOrDisable(selected);

            response.setData(updated > 0);

        }

        logger.info("Return from method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                response.toString());

        return response;

    }


    @PUT
    @Path("/{callerBlacklistId}/disable")
    public ApiResponse<Boolean> disableByService(
            @ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.SERVICE_CODE) String serviceCode,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.MSISDN) long msisdn,
            @ApiParam(required = true)
            @PathParam("callerBlacklistId") long callerBlacklistId
    ) throws Exception {

        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        "serviceCode="+serviceCode,
                        "msisdn="+msisdn,
                        "callerBlacklistId="+callerBlacklistId
                ), ',')
        );

        ApiResponse<Boolean> response = new ApiResponse<>();
        response.setData(false);

        Service service = MusicSuiteConstants.SERVICE_MAP.get(serviceCode);

        CallerBlacklist selected = callerBlacklistMapper.getByProfileMsisdnAndId(msisdn, callerBlacklistId);

        if(selected != null && selected.getServiceId() == service.getId()){

            selected.setEnabled(false);

            logger.info("Disabling caller blacklist: "+selected.toString());

            int updated = callerBlacklistMapper.enableOrDisable(selected);

            response.setData(updated > 0);

        }

        logger.info("Return from method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                response.toString());

        return response;

    }


    @DELETE
    @Path("/{callerBlacklistId}")
    public ApiResponse<Boolean> deleteByService(
            @ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.SERVICE_CODE) String serviceCode,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.MSISDN) long msisdn,
            @ApiParam(required = true)
            @PathParam("callerBlacklistId") long callerBlacklistId
    ) throws Exception {

        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        "serviceCode="+serviceCode,
                        "msisdn="+msisdn,
                        "callerBlacklistId="+callerBlacklistId
                ), ',')
        );

        ApiResponse<Boolean> response = new ApiResponse<>();
        response.setData(false);

        Service service = MusicSuiteConstants.SERVICE_MAP.get(serviceCode);

        CallerBlacklist selected = callerBlacklistMapper.getByProfileMsisdnAndId(msisdn, callerBlacklistId);

        if(selected != null && selected.getServiceId() == service.getId()){

            logger.info("Deleting caller blacklist with id: "+callerBlacklistId);

            int deleted = callerBlacklistMapper.deleteByProfileMsisdnAndId(msisdn, callerBlacklistId);

            response.setData(deleted > 0);

        }
        else {
    		throw new MsisdnDeleteException()
            .set(ApiException.Metadata.ENTITY_NAME, CallerBlacklist.class.getSimpleName())
            .set(ApiException.Metadata.MSISDN, msisdn)
            .set(ApiException.Metadata.RELATED_ID, callerBlacklistId);
        }

        logger.info("Return from method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                response.toString());

        return response;

    }


}
