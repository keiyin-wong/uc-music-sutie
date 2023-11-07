package com.unified.music.api.resources;

import com.unified.music.api.beanparam.recordedcontent.RecordedContentBeanParam;
import com.unified.music.api.constants.MusicSuiteConstants;
import com.unified.music.api.exception.ApiException;
import com.unified.music.api.exception.error.DataRelatedNotModifiedException;
import com.unified.music.api.exception.error.FileMissingException;
import com.unified.music.api.exception.fail.IdNotExistedException;
import com.unified.music.api.exception.fail.MsisdnDeleteException;
import com.unified.music.api.exception.fail.NameInvalidException;
import com.unified.music.api.exception.fail.ValueInvalidException;
import com.unified.music.api.model.ApiRawFileHolder;
import com.unified.music.api.model.ApiResponse;
import com.unified.music.api.responsebuilder.recordedcontent.RecordedContentResponseBuilder;
import com.unified.music.api.utils.extractor.ServiceBatchExtractor;
import com.unified.music.api.utils.resolver.FileNameResolver;
import com.unified.music.api.validator.ProfileValidator;
import com.unified.music.api.validator.ServiceBatchValidator;
import com.unified.music.entities.collection.Collection;
import com.unified.music.entities.downloadedcontent.DownloadedContent;
import com.unified.music.entities.recordedcontent.RecordedContent;
import com.unified.music.entities.recordedcontent.RecordedContentService;
import com.unified.music.entities.service.Service;
import com.unified.music.profile.dao.mapper.*;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiParam;
import org.apache.commons.io.IOUtils;
import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;

import javax.ws.rs.*;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;
import java.net.URLConnection;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Component
@Path("profile/{"+MusicSuiteConstants.MSISDN+"}/recorded-content")
@Api(value = "Recorded Content Services", produces = MediaType.APPLICATION_JSON_VALUE)
public class RecordedContentResource {

    @Autowired
    private ProfileValidator profileValidator;

    @Autowired
    private RecordedContentMapper recordedContentMapper;

    @Autowired
    private RecordedContentServiceMapper recordedContentServiceMapper;

    @Autowired
    private CollectionMapper collectionMapper;

    @Autowired
    private PlaylistItemMapper playlistItemMapper;

    @Autowired
    private KeymapPartMapper keymapPartMapper;

    @Autowired
    private RecursiveScheduleMapper recursiveScheduleMapper;

    @Autowired
    private ScheduleMapper scheduleMapper;

    @Autowired
    private CallerGroupMapper callerGroupMapper;

    @Autowired
    private CallerListMapper callerListMapper;

    @Autowired
    private PrefixMapper prefixMapper;

    @Autowired
    private ProfileExtensionMapper profileExtensionMapper;

    @Autowired
    private RecordedContentResponseBuilder recordedContentResponseBuilder;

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
    public ApiResponse<List<RecordedContent>> getAll(
            @ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.MSISDN) long msisdn
    ) throws Exception {

        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList("msisdn="+msisdn), ',')
        );

        ApiResponse<List<RecordedContent>> response = new ApiResponse<>();

        List<RecordedContent> recordedContentList = recordedContentMapper.getByProfileMsisdn(msisdn);

        response.setData(recordedContentList.stream().map((RecordedContent rc) -> {

            try {
                return recordedContentResponseBuilder.build(rc);
            }
            catch (Exception e){
                throw new RuntimeException(e);
            }

        }).collect(Collectors.toList()));

        return response;

    }

    @GET
    @Path("/{recordedContentId}")
    public ApiResponse<RecordedContent> getById(
            @ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.MSISDN) long msisdn,
            @ApiParam(required = true)
            @PathParam("recordedContentId") long recordedContentId
    ) throws Exception {

        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        "msisdn="+msisdn,
                        "recordedContentId="+recordedContentId
                ), ',')
        );

        ApiResponse<RecordedContent> response = new ApiResponse<>();

        RecordedContent selected = recordedContentMapper.getByProfileMsisdnAndId(msisdn, recordedContentId);

        if(selected != null){
            response.setData(recordedContentResponseBuilder.build(selected));
        }

        logger.info("Return from method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                response.toString());

        return response;

    }


    @GET
    @Path("/{recordedContentId}/file")
    public ApiResponse<ApiRawFileHolder> getFileById(
            @ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.MSISDN) long msisdn,
            @ApiParam(required = true)
            @PathParam("recordedContentId") long recordedContentId
    ) throws Exception {

        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        "msisdn="+msisdn,
                        "recordedContentId="+recordedContentId
                ), ',')
        );

        ApiResponse<ApiRawFileHolder> response = new ApiResponse<>();

        RecordedContent selected = recordedContentMapper.getByProfileMsisdnAndId(msisdn, recordedContentId);

        if(selected == null){
            throw new IdNotExistedException()
                    .set(ApiException.Metadata.ENTITY_NAME, RecordedContent.class.getSimpleName())
                    .set(ApiException.Metadata.ID, recordedContentId);
        }

        String actualFileName = FileNameResolver.resolveFileName(selected.getFile());

        File actualFile = new File(actualFileName);

        if(!actualFile.exists()){
            throw new FileMissingException().set(ApiException.Metadata.FILE_NAME, selected.getFile());
        }

        InputStream fileInputStream = new FileInputStream(actualFile);

        ApiRawFileHolder apiRawFileHolder = new ApiRawFileHolder();

        apiRawFileHolder.setContentType(URLConnection.guessContentTypeFromName(selected.getFile()));
        apiRawFileHolder.setByteStream(IOUtils.toByteArray(fileInputStream));

        IOUtils.closeQuietly(fileInputStream);

        response.setData(apiRawFileHolder);

        logger.info("Return from method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                response.toString());

        return response;

    }

    @POST
    @Consumes(MediaType.APPLICATION_FORM_URLENCODED_VALUE)
    @Path("/validate")
    public ApiResponse<Boolean> validateInsert(
            @ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.MSISDN) long msisdn,
            @BeanParam RecordedContentBeanParam recordedContentBeanParam
            ) throws Exception {

        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        "msisdn="+msisdn,
                        recordedContentBeanParam.toString()
                ), ',')
        );

        ApiResponse<Boolean> response = new ApiResponse<>();
        response.setData(true);

        if(recordedContentBeanParam.getName() == null || recordedContentBeanParam.getName().isEmpty()){
            throw new NameInvalidException()
                    .set(ApiException.Metadata.VALUE, recordedContentBeanParam.getName());
        }

        if(recordedContentBeanParam.getFile() == null || recordedContentBeanParam.getFile().isEmpty()){
            throw new ValueInvalidException()
                    .set(ApiException.Metadata.VALUE, recordedContentBeanParam.getFile());
        }

        if(recordedContentBeanParam.getServiceCodes() != null){
            ServiceBatchValidator.validateCodes(recordedContentBeanParam.getServiceCodes());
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
            @BeanParam RecordedContentBeanParam recordedContentBeanParam
    ) throws Exception {

        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        "msisdn="+msisdn,
                        recordedContentBeanParam.toString()
                ), ',')
        );

        ApiResponse<Boolean> response = new ApiResponse<>();
        response.setData(this.validateInsert(referenceId, msisdn, recordedContentBeanParam).getData());

        if(response.getData() == true){

            RecordedContent recordedContent = new RecordedContent();
            recordedContent.setProfileMsisdn(msisdn);
            recordedContent.setName(recordedContentBeanParam.getName());
            recordedContent.setFile(recordedContentBeanParam.getFile());

            if(recordedContentBeanParam.getServiceCodes() != null && !recordedContentBeanParam.getServiceCodes().isEmpty()){
                recordedContent.setServiceIdList(ServiceBatchExtractor.extractCodes(recordedContentBeanParam.getServiceCodes()).stream()
                        .map(s -> s.getId()).collect(Collectors.toList()));
            }

            logger.info("Inserting recorded content: "+recordedContent.toString());

            int inserted = recordedContentMapper.insert(recordedContent);

            if(inserted > 0){

                if(recordedContent.getRecordedContentServiceList() != null && !recordedContent.getRecordedContentServiceList().isEmpty()){

                    inserted = recordedContentServiceMapper.insertByRecordedContent(recordedContent);

                    if(inserted <= 0){
                        throw new DataRelatedNotModifiedException()
                                .set(ApiException.Metadata.ENTITY_NAME, Service.class.getSimpleName());
                    }

                    if(MusicSuiteConstants.RECORDED_CONTENT_AUTO_APPROVAL == true){

                        logger.info("Approving recorded content: "+recordedContent.toString());

                        inserted = recordedContentMapper.approve(recordedContent);

                        if(inserted > 0){

                            Map<Integer, Service> serviceIdMap = MusicSuiteConstants.SERVICE_MAP.values().stream()
                                    .collect(Collectors.toMap(s -> s.getId(), s -> s));

                            for(RecordedContentService rcs : recordedContent.getRecordedContentServiceList()){

                                Collection collection = new Collection();
                                collection.setProfileMsisdn(msisdn);
                                collection.setRecordedContent(recordedContent);
                                collection.setServiceId(rcs.getServiceId());
                                collection.setEnabled(true);
                                collection.setCopyAllowed(serviceIdMap.get(rcs.getServiceId()).isCopyAllowed());

                                logger.info("Inserting collection: "+collection.toString());

                                inserted = collectionMapper.insert(collection);

                                if(inserted <= 0){
                                    break;
                                }

                            }

                        }

                    }

                }

            }

            response.setData(inserted > 0);

        }

        logger.info("Return from method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                response.toString());

        return response;

    }


    @PUT
    @Consumes(MediaType.APPLICATION_FORM_URLENCODED_VALUE)
    @Path("/{recordedContentId}/validate")
    public ApiResponse<Boolean> validateUpdate(
            @ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.MSISDN) long msisdn,
            @ApiParam(required = true)
            @PathParam("recordedContentId") int recordedContentId,
            @BeanParam RecordedContentBeanParam recordedContentBeanParam
    ) throws Exception {

        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        "msisdn="+msisdn,
                        "recordedContentId="+recordedContentId,
                        recordedContentBeanParam.toString()
                ), ',')
        );

        ApiResponse<Boolean> response = new ApiResponse<>();
        response.setData(true);

        RecordedContent recordedContent = recordedContentMapper.getByProfileMsisdnAndId(msisdn, recordedContentId);

        if(recordedContent == null){
            throw new IdNotExistedException()
                    .set(ApiException.Metadata.ENTITY_NAME, RecordedContent.class.getSimpleName())
                    .set(ApiException.Metadata.ID, recordedContentId);
        }

        if(recordedContentBeanParam.getServiceCodes() != null){
            ServiceBatchValidator.validateCodes(recordedContentBeanParam.getServiceCodes());
        }

        logger.info("Return from method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                response.toString());

        return response;

    }

    @PUT
    @Consumes(MediaType.APPLICATION_FORM_URLENCODED_VALUE)
    @Path("/{recordedContentId}")
    public ApiResponse<Boolean> update(
            @ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.MSISDN) long msisdn,
            @ApiParam(required = true)
            @PathParam("recordedContentId") int recordedContentId,
            @BeanParam RecordedContentBeanParam recordedContentBeanParam
    ) throws Exception {

        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        "msisdn="+msisdn,
                        "recordedContentId="+recordedContentId,
                        recordedContentBeanParam.toString()
                ), ',')
        );

        ApiResponse<Boolean> response = new ApiResponse<>();
        response.setData(this.validateUpdate(referenceId, msisdn, recordedContentId, recordedContentBeanParam).getData());

        if(response.getData() == true){

            RecordedContent recordedContent = recordedContentMapper.getByProfileMsisdnAndId(msisdn, recordedContentId);

            if(recordedContentBeanParam.getName() != null){
                recordedContent.setName(recordedContentBeanParam.getName());
            }

            if(recordedContentBeanParam.getServiceCodes() != null && !recordedContentBeanParam.getServiceCodes().isEmpty()){
                recordedContent.setServiceIdList(ServiceBatchExtractor.extractCodes(recordedContentBeanParam.getServiceCodes()).stream()
                            .map(s -> s.getId()).collect(Collectors.toList()));
            }
            else {
                recordedContent.setServiceIdList(null);
            }

            logger.info("Updating recorded content: "+recordedContent.toString());

            int updated = recordedContentMapper.update(recordedContent);

            if(updated > 0){

                recordedContentServiceMapper.deleteByRecordedContentId(recordedContent.getId());

                if(recordedContent.getRecordedContentServiceList() != null && !recordedContent.getRecordedContentServiceList().isEmpty()){

                    updated = recordedContentServiceMapper.insertByRecordedContent(recordedContent);

                    if(updated <= 0){
                        throw new DataRelatedNotModifiedException()
                                .set(ApiException.Metadata.ENTITY_NAME, Service.class.getSimpleName());
                    }

                    if(MusicSuiteConstants.RECORDED_CONTENT_AUTO_APPROVAL == true){

                        logger.info("Approving recorded content: "+recordedContent.toString());

                        updated = recordedContentMapper.approve(recordedContent);

                        if(updated > 0){

                            collectionMapper.deleteByRecordedContentId(recordedContent.getId());

                            Map<Integer, Service> serviceIdMap = MusicSuiteConstants.SERVICE_MAP.values().stream()
                                    .collect(Collectors.toMap(s -> s.getId(), s -> s));

                            for(RecordedContentService rcs : recordedContent.getRecordedContentServiceList()){

                                Collection collection = new Collection();
                                collection.setProfileMsisdn(msisdn);
                                collection.setRecordedContent(recordedContent);
                                collection.setServiceId(rcs.getServiceId());
                                collection.setEnabled(true);
                                collection.setCopyAllowed(serviceIdMap.get(rcs.getServiceId()).isCopyAllowed());

                                logger.info("Inserting collection: "+collection.toString());

                                updated = collectionMapper.insert(collection);

                                if(updated <= 0){
                                    break;
                                }

                            }

                        }

                    }


                }

            }

            response.setData((updated > 0));

        }

        logger.info("Return from method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                response.toString());

        return response;

    }

    @PUT
    @Path("/{recordedContentId}/approve")
    public ApiResponse<Boolean> approve(
            @ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.MSISDN) long msisdn,
            @ApiParam(required = true)
            @PathParam("recordedContentId") int recordedContentId
    ) throws Exception {

        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        "msisdn="+msisdn,
                        "recordedContentId="+recordedContentId
                ), ',')
        );

        ApiResponse<Boolean> response = new ApiResponse<>();
        response.setData(false);

        RecordedContent recordedContent = recordedContentMapper.getByProfileMsisdnAndId(msisdn, recordedContentId);

        if(recordedContent != null){

            logger.info("Approving recorded content: "+recordedContent.toString());

            int updated = recordedContentMapper.approve(recordedContent);

            if(updated > 0){

                collectionMapper.deleteByRecordedContentId(recordedContent.getId());

                Map<Integer, Service> serviceIdMap = MusicSuiteConstants.SERVICE_MAP.values().stream()
                        .collect(Collectors.toMap(s -> s.getId(), s -> s));

                for(RecordedContentService rcs : recordedContent.getRecordedContentServiceList()){

                    Collection collection = new Collection();
                    collection.setProfileMsisdn(msisdn);
                    collection.setRecordedContent(recordedContent);
                    collection.setServiceId(rcs.getServiceId());
                    collection.setEnabled(true);
                    collection.setCopyAllowed(serviceIdMap.get(rcs.getServiceId()).isCopyAllowed());

                    logger.info("Inserting collection: "+collection.toString());

                    updated = collectionMapper.insert(collection);

                    if(updated <= 0){
                        break;
                    }

                }

            }

            response.setData(updated > 0);

        }

        logger.info("Return from method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                response.toString());

        return response;

    }

    @PUT
    @Path("/{recordedContentId}/reject")
    public ApiResponse<Boolean> reject(
            @ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.MSISDN) long msisdn,
            @ApiParam(required = true)
            @PathParam("recordedContentId") int recordedContentId
    ) throws Exception {

        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        "msisdn="+msisdn,
                        "recordedContentId="+recordedContentId
                ), ',')
        );

        ApiResponse<Boolean> response = new ApiResponse<>();
        response.setData(false);

        RecordedContent recordedContent = recordedContentMapper.getByProfileMsisdnAndId(msisdn, recordedContentId);

        if(recordedContent != null){

            logger.info("Rejecting recorded content: "+recordedContent.toString());

            int updated = recordedContentMapper.reject(recordedContent);

            if(updated > 0){

                collectionMapper.deleteByRecordedContentId(recordedContent.getId());

            }

            response.setData(updated > 0);

        }

        logger.info("Return from method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                response.toString());

        return response;

    }

    @DELETE
    @Path("/{recordedContentId}")
    public ApiResponse<Boolean> delete(
            @ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.MSISDN) long msisdn,
            @ApiParam(required = true)
            @PathParam("recordedContentId") int recordedContentId
    ) throws Exception {

        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        "msisdn="+msisdn,
                        "recordedContentId="+recordedContentId
                ), ',')
        );

        ApiResponse<Boolean> response = new ApiResponse<>();
        response.setData(false);

        RecordedContent recordedContent = recordedContentMapper.getByProfileMsisdnAndId(msisdn, recordedContentId);

        if(recordedContent != null){

            List<Collection> collectionList = collectionMapper.getByRecordedContentId(recordedContentId);

            if(collectionList != null && !collectionList.isEmpty()){

                int deleted = 0;

                for(Collection collection : collectionList){

                    logger.info("Deleting playlist item with collection id: "+collection.getId());

                    playlistItemMapper.deleteByCollectionId(collection.getId());

                    logger.info("Deleting keymap part with collection id: "+collection.getId());

                    keymapPartMapper.deleteByCollectionId(collection.getId());

                    recursiveScheduleMapper.unassignCollection(collection);
                    scheduleMapper.unassignCollection(collection);

                    callerGroupMapper.unassignCollection(collection);
                    callerListMapper.unassignCollection(collection);
                    prefixMapper.unassignCollection(collection);

                    profileExtensionMapper.unassignDefaultCollection(collection);

                    logger.info("Deleting collection with id: "+collection.getId());

                    collectionMapper.deleteByProfileMsisdnAndId(msisdn, collection.getId());

                    recordedContentServiceMapper.deleteByRecordedContentId(recordedContent.getId());

                    logger.info("Deleting recorded content with id: "+recordedContent.getId());

                    deleted = recordedContentMapper.deleteByProfileMsisdnAndId(msisdn, recordedContent.getId());

                    if(deleted <= 0){
                        break;
                    }

                }

                response.setData(deleted > 0);

            }

        }
        else {
    		throw new MsisdnDeleteException()
            .set(ApiException.Metadata.ENTITY_NAME, RecordedContent.class.getSimpleName())
            .set(ApiException.Metadata.MSISDN, msisdn)
            .set(ApiException.Metadata.RELATED_ID, recordedContentId);
        }

        logger.info("Return from method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                response.toString());

        return response;

    }


}
