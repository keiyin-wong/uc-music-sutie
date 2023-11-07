package com.unified.music.api.resources;

import com.unified.music.api.beanparam.keymap.KeymapBeanParam;
import com.unified.music.api.beanparam.keymap.KeymapPartBeanParam;
import com.unified.music.api.constants.MusicSuiteConstants;
import com.unified.music.api.exception.ApiException;
import com.unified.music.api.exception.fail.IdNotExistedException;
import com.unified.music.api.exception.fail.MsisdnDeleteException;
import com.unified.music.api.exception.fail.NameInvalidException;
import com.unified.music.api.exception.fail.UnrelatedServiceException;
import com.unified.music.api.exception.fail.keymap.KeypadInvalidException;
import com.unified.music.api.model.ApiResponse;
import com.unified.music.api.responsebuilder.keymap.KeymapResponseBuilder;
import com.unified.music.api.validator.KeypadValidator;
import com.unified.music.api.validator.ProfileExtensionValidator;
import com.unified.music.entities.collection.Collection;
import com.unified.music.entities.downloadedcontent.DownloadedContent;
import com.unified.music.entities.keymap.Keymap;
import com.unified.music.entities.keymap.KeymapPart;
import com.unified.music.entities.service.Service;
import com.unified.music.profile.dao.mapper.*;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiParam;
import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;

import javax.ws.rs.*;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

@Component
@Path("service/{"+MusicSuiteConstants.SERVICE_CODE+"}/profile/{"+MusicSuiteConstants.MSISDN+"}/keymap")
@Api(value = "Keymap Services", produces = MediaType.APPLICATION_JSON_VALUE)
public class KeymapResource {

    @Autowired
    ProfileExtensionValidator profileExtensionValidator;

    @Autowired
    KeymapMapper keymapMapper;

    @Autowired
    CollectionMapper collectionMapper;

    @Autowired
    KeymapPartMapper keymapPartMapper;

    @Autowired
    RecursiveScheduleMapper recursiveScheduleMapper;

    @Autowired
    ScheduleMapper scheduleMapper;

    @Autowired
    CallerGroupMapper callerGroupMapper;

    @Autowired
    CallerListMapper callerListMapper;

    @Autowired
    PrefixMapper prefixMapper;

    @Autowired
    ProfileExtensionMapper profileExtensionMapper;

    @Autowired
    KeymapResponseBuilder keymapResponseBuilder;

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
    public ApiResponse<List<Keymap>> getByServiceAll(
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

        ApiResponse<List<Keymap>> response = new ApiResponse<>();

        Service service = MusicSuiteConstants.SERVICE_MAP.get(serviceCode);

        List<Keymap> keymapList = keymapMapper.getByProfileMsisdnAndServiceId(msisdn, service.getId());

        response.setData(keymapList.stream().map((Keymap k) -> {

            try {
                return keymapResponseBuilder.build(k);
            }
            catch (Exception e){
                throw new RuntimeException(e);
            }

        }).collect(Collectors.toList()));

        return response;

    }

    @GET
    @Path("/{keymapId}")
    public ApiResponse<Keymap> getByServiceAndId(
            @ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.SERVICE_CODE) String serviceCode,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.MSISDN) long msisdn,
            @ApiParam(required = true)
            @PathParam("keymapId") long keymapId
    ) throws Exception {

        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        "serviceCode="+serviceCode,
                        "msisdn="+msisdn,
                        "keymapId="+keymapId
                ), ',')
        );

        ApiResponse<Keymap> response = new ApiResponse<>();

        Service service = MusicSuiteConstants.SERVICE_MAP.get(serviceCode);

        Keymap selected = keymapMapper.getByProfileMsisdnAndId(msisdn, keymapId);

        if(selected != null && selected.getServiceId() == service.getId()){
            response.setData(keymapResponseBuilder.build(selected));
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
            @BeanParam KeymapBeanParam keymapBeanParam
            ) throws Exception {

        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        "serviceCode="+serviceCode,
                        "msisdn="+msisdn,
                        keymapBeanParam.toString()
                ), ',')
        );

        ApiResponse<Boolean> response = new ApiResponse<>();
        response.setData(true);

        Service service = MusicSuiteConstants.SERVICE_MAP.get(serviceCode);

        if(keymapBeanParam.getName() == null || keymapBeanParam.getName().isEmpty()){
            throw new NameInvalidException()
                    .set(ApiException.Metadata.VALUE, keymapBeanParam.getName());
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
            @BeanParam KeymapBeanParam keymapBeanParam
    ) throws Exception {

        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        "serviceCode="+serviceCode,
                        "msisdn="+msisdn,
                        keymapBeanParam.toString()
                ), ',')
        );

        ApiResponse<Boolean> response = new ApiResponse<>();
        response.setData(this.validateInsertByService(referenceId, serviceCode, msisdn, keymapBeanParam).getData());

        if(response.getData() == true){

            Keymap keymap = new Keymap();
            keymap.setProfileMsisdn(msisdn);
            keymap.setName(keymapBeanParam.getName());
            keymap.setEnabled(true);
            keymap.setServiceId(MusicSuiteConstants.SERVICE_MAP.get(serviceCode).getId());

            logger.info("Inserting keymap: "+keymap.toString());

            int inserted = keymapMapper.insert(keymap);

            response.setData(inserted > 0);

        }

        logger.info("Return from method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                response.toString());

        return response;

    }

    @PUT
    @Consumes(MediaType.APPLICATION_FORM_URLENCODED_VALUE)
    @Path("/{keymapId}/validate")
    public ApiResponse<Boolean> validateUpdateByService(
            @ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.SERVICE_CODE) String serviceCode,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.MSISDN) long msisdn,
            @ApiParam(required = true)
            @PathParam("keymapId") long keymapId,
            @BeanParam KeymapBeanParam keymapBeanParam
    ) throws Exception {

        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        "serviceCode="+serviceCode,
                        "msisdn="+msisdn,
                        "keymapId="+keymapId,
                        keymapBeanParam.toString()
                ), ',')
        );

        ApiResponse<Boolean> response = new ApiResponse<>();
        response.setData(true);

        Service service = MusicSuiteConstants.SERVICE_MAP.get(serviceCode);

        Keymap keymap = keymapMapper.getByProfileMsisdnAndId(msisdn, keymapId);

        if(keymap == null){
            throw new IdNotExistedException()
                    .set(ApiException.Metadata.ENTITY_NAME, Keymap.class.getSimpleName())
                    .set(ApiException.Metadata.ID, keymapId);
        }

        if(keymap.getServiceId() != service.getId()){
            throw new UnrelatedServiceException()
                    .set(ApiException.Metadata.ENTITY_NAME, Keymap.class.getSimpleName())
                    .set(ApiException.Metadata.ID, keymapId)
                    .set(ApiException.Metadata.CODE, service.getCode());
        }

        logger.info("Return from method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                response.toString());

        return response;

    }

    @PUT
    @Consumes(MediaType.APPLICATION_FORM_URLENCODED_VALUE)
    @Path("/{keymapId}")
    public ApiResponse<Boolean> updateByService(
            @ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.SERVICE_CODE) String serviceCode,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.MSISDN) long msisdn,
            @ApiParam(required = true)
            @PathParam("keymapId") long keymapId,
            @BeanParam KeymapBeanParam keymapBeanParam
    ) throws Exception {

        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        "serviceCode="+serviceCode,
                        "msisdn="+msisdn,
                        "keymapId="+keymapId,
                        keymapBeanParam.toString()
                ), ',')
        );

        ApiResponse<Boolean> response = new ApiResponse<>();
        response.setData(this.validateUpdateByService(referenceId, serviceCode, msisdn, keymapId, keymapBeanParam).getData());

        if(response.getData() == true){

            Keymap keymap = keymapMapper.getByProfileMsisdnAndId(msisdn, keymapId);

            if(keymapBeanParam.getName() != null){
                keymap.setName(keymapBeanParam.getName());
            }

            logger.info("Updating keymap: "+keymap.toString());

            int updated = keymapMapper.update(keymap);
            response.setData((updated > 0));

        }

        logger.info("Return from method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                response.toString());

        return response;

    }

    @PUT
    @Path("/{keymapId}/enable")
    public ApiResponse<Boolean> enableByService(
            @ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.SERVICE_CODE) String serviceCode,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.MSISDN) long msisdn,
            @ApiParam(required = true)
            @PathParam("keymapId") long keymapId
    ) throws Exception {

        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        "serviceCode="+serviceCode,
                        "msisdn="+msisdn,
                        "keymapId="+keymapId
                ), ',')
        );

        ApiResponse<Boolean> response = new ApiResponse<>();
        response.setData(false);

        Service service = MusicSuiteConstants.SERVICE_MAP.get(serviceCode);

        Keymap selected = keymapMapper.getByProfileMsisdnAndId(msisdn, keymapId);

        if(selected != null && selected.getServiceId() == service.getId()){

            selected.setEnabled(true);

            logger.info("Enabling keymap: "+selected.toString());

            int updated = keymapMapper.enableOrDisable(selected);

            response.setData(updated > 0);

        }

        logger.info("Return from method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                response.toString());

        return response;

    }

    @PUT
    @Path("/{keymapId}/disable")
    public ApiResponse<Boolean> disableByService(
            @ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.SERVICE_CODE) String serviceCode,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.MSISDN) long msisdn,
            @ApiParam(required = true)
            @PathParam("keymapId") long keymapId
    ) throws Exception {

        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        "serviceCode="+serviceCode,
                        "msisdn="+msisdn,
                        "keymapId="+keymapId
                ), ',')
        );

        ApiResponse<Boolean> response = new ApiResponse<>();
        response.setData(false);

        Service service = MusicSuiteConstants.SERVICE_MAP.get(serviceCode);

        Keymap selected = keymapMapper.getByProfileMsisdnAndId(msisdn, keymapId);

        if(selected != null && selected.getServiceId() == service.getId()){

            selected.setEnabled(false);

            logger.info("Disabling keymap: "+selected.toString());

            int updated = keymapMapper.enableOrDisable(selected);

            response.setData(updated > 0);

        }

        logger.info("Return from method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                response.toString());

        return response;

    }

    @POST
    @Consumes(MediaType.APPLICATION_FORM_URLENCODED_VALUE)
    @Path("/{keymapId}/part/validate")
    public ApiResponse<Boolean> validateInsertPartByService(
            @ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.SERVICE_CODE) String serviceCode,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.MSISDN) long msisdn,
            @ApiParam(required = true)
            @PathParam("keymapId") long keymapId,
            @BeanParam KeymapPartBeanParam keymapPartBeanParam
    ) throws Exception {

        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        "serviceCode="+serviceCode,
                        "msisdn="+msisdn,
                        "keymapId="+keymapId,
                        keymapPartBeanParam.toString()
                ), ',')
        );

        ApiResponse<Boolean> response = new ApiResponse<>();
        response.setData(true);

        Service service = MusicSuiteConstants.SERVICE_MAP.get(serviceCode);

        Keymap keymap = keymapMapper.getByProfileMsisdnAndId(msisdn, keymapId);

        if(keymap == null){
            throw new IdNotExistedException()
                    .set(ApiException.Metadata.ENTITY_NAME, Keymap.class.getSimpleName())
                    .set(ApiException.Metadata.ID, keymapId);
        }

        if(keymap.getServiceId() != service.getId()){
            throw new UnrelatedServiceException()
                    .set(ApiException.Metadata.ENTITY_NAME, Keymap.class.getSimpleName())
                    .set(ApiException.Metadata.ID, keymapId)
                    .set(ApiException.Metadata.CODE, service.getCode());
        }

        if(keymapPartBeanParam.getCollectionId() == null){
            throw new IdNotExistedException()
                    .set(ApiException.Metadata.ENTITY_NAME, Collection.class.getSimpleName())
                    .set(ApiException.Metadata.ID, keymapPartBeanParam.getCollectionId());
        }
        else {

            Collection collection = collectionMapper.getByProfileMsisdnAndId(msisdn, keymapPartBeanParam.getCollectionId());

            if(collection == null){
                throw new IdNotExistedException()
                        .set(ApiException.Metadata.ENTITY_NAME, Collection.class.getSimpleName())
                        .set(ApiException.Metadata.ID, keymapPartBeanParam.getCollectionId());
            }

            //TODO:
            // should allow collection with service id emt
            // or make it configurable to allow content for a service to be used of its parent service
            if(collection.getServiceId() != service.getId()){
                throw new UnrelatedServiceException()
                        .set(ApiException.Metadata.ENTITY_NAME, Collection.class.getSimpleName())
                        .set(ApiException.Metadata.ID, keymapPartBeanParam.getCollectionId())
                        .set(ApiException.Metadata.CODE, service.getCode());
            }

        }

        if(keymapPartBeanParam.getKeypad() == null){
            throw new KeypadInvalidException()
                    .set(ApiException.Metadata.VALUE, keymapPartBeanParam.getKeypad());
        }
        else {

            if(!KeypadValidator.isValidKeypad(keymapPartBeanParam.getKeypad())){
                throw new KeypadInvalidException()
                        .set(ApiException.Metadata.VALUE, keymapPartBeanParam.getKeypad());
            }

        }

        logger.info("Return from method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                response.toString());


        return response;

    }


    @POST
    @Consumes(MediaType.APPLICATION_FORM_URLENCODED_VALUE)
    @Path("/{keymapId}/part")
    public ApiResponse<Boolean> insertPartByService(
            @ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.SERVICE_CODE) String serviceCode,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.MSISDN) long msisdn,
            @ApiParam(required = true)
            @PathParam("keymapId") long keymapId,
            @BeanParam KeymapPartBeanParam keymapPartBeanParam
    ) throws Exception {

        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        "serviceCode="+serviceCode,
                        "msisdn="+msisdn,
                        "keymapId="+keymapId,
                        keymapPartBeanParam.toString()
                ), ',')
        );

        ApiResponse<Boolean> response = new ApiResponse<>();
        response.setData(this.validateInsertPartByService(referenceId, serviceCode, msisdn, keymapId, keymapPartBeanParam).getData());

        if(response.getData() == true){

            Keymap keymap = keymapMapper.getByProfileMsisdnAndId(msisdn, keymapId);

            KeymapPart keymapPart = new KeymapPart();
            keymapPart.setKeypad(keymapPartBeanParam.getKeypad());

            Collection collection = new Collection();
            collection.setId(keymapPartBeanParam.getCollectionId());

            keymapPart.setCollection(collection);

            Service service = MusicSuiteConstants.SERVICE_MAP.get(serviceCode);

            keymapPart.setRepeatLimit(service.getRepeatLimit());

            keymap.setKeymapPartList(new ArrayList<>(Arrays.asList(keymapPart)));

            logger.info("Inserting part: "+keymapPart.toString()+", for keymap: "+keymap.toString());

            int inserted = keymapPartMapper.insertByKeymap(keymap);

            response.setData(inserted > 0);

        }

        logger.info("Return from method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                response.toString());

        return response;

    }

    @DELETE
    @Path("/{keymapId}")
    public ApiResponse<Boolean> deleteByService(
            @ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.SERVICE_CODE) String serviceCode,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.MSISDN) long msisdn,
            @ApiParam(required = true)
            @PathParam("keymapId") long keymapId
    ) throws Exception {

        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        "serviceCode="+serviceCode,
                        "msisdn="+msisdn,
                        "keymapId="+keymapId
                ), ',')
        );

        ApiResponse<Boolean> response = new ApiResponse<>();
        response.setData(false);

        Service service = MusicSuiteConstants.SERVICE_MAP.get(serviceCode);

        Keymap selected = keymapMapper.getByProfileMsisdnAndId(msisdn, keymapId);

        if(selected != null && selected.getServiceId() == service.getId()){

            logger.info("Deleting all part of keymap with id: "+selected.getId());

            keymapPartMapper.deleteByKeymapId(selected.getId());

            recursiveScheduleMapper.unassignKeymap(selected);
            scheduleMapper.unassignKeymap(selected);

            callerGroupMapper.unassignKeymap(selected);
            callerListMapper.unassignKeymap(selected);
            prefixMapper.unassignKeymap(selected);

            profileExtensionMapper.unassignDefaultKeymap(selected);

            logger.info("Deleting keymap with id: "+selected.getId());

            int deleted = keymapMapper.deleteByProfileMsisdnAndId(msisdn, keymapId);

            response.setData(deleted > 0);

        }
        else {
    		throw new MsisdnDeleteException()
            .set(ApiException.Metadata.ENTITY_NAME, Keymap.class.getSimpleName())
            .set(ApiException.Metadata.MSISDN, msisdn)
            .set(ApiException.Metadata.RELATED_ID, keymapId);
        }

        logger.info("Return from method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                response.toString());

        return response;

    }

    @DELETE
    @Path("/{keymapId}/part/{partId}")
    public ApiResponse<Boolean> deletePartByService(
            @ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.SERVICE_CODE) String serviceCode,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.MSISDN) long msisdn,
            @ApiParam(required = true)
            @PathParam("keymapId") long keymapId,
            @ApiParam(required = true)
            @PathParam("partId") long partId
    ) throws Exception {

        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        "serviceCode="+serviceCode,
                        "msisdn="+msisdn,
                        "keymapId="+keymapId,
                        "partId="+partId
                ), ',')
        );

        ApiResponse<Boolean> response = new ApiResponse<>();
        response.setData(false);

        Keymap keymap = keymapMapper.getByProfileMsisdnAndId(msisdn, keymapId);

        if(keymap != null){

            List<KeymapPart> matched = keymap.getKeymapPartList().stream()
                    .filter(kp -> kp.getId() == partId).collect(Collectors.toList());

            if(matched != null && !matched.isEmpty()){

                logger.info("Deleting part with id: "+partId+", of keymap with id: "+keymap.getId());

                int deleted = keymapPartMapper.deleteById(partId);

                response.setData(deleted > 0);

            }
            else {
        		throw new MsisdnDeleteException()
                .set(ApiException.Metadata.ENTITY_NAME, KeymapPart.class.getSimpleName())
                .set(ApiException.Metadata.MSISDN, msisdn)
                .set(ApiException.Metadata.RELATED_ID, partId);
            }

        }
        else {
    		throw new MsisdnDeleteException()
            .set(ApiException.Metadata.ENTITY_NAME, Keymap.class.getSimpleName())
            .set(ApiException.Metadata.MSISDN, msisdn)
            .set(ApiException.Metadata.RELATED_ID, keymapId);
        }

        logger.info("Return from method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                response.toString());

        return response;

    }


}
