package com.unified.music.api.resources;

import com.unified.music.api.beanparam.CommentBeanParam;
import com.unified.music.api.beanparam.PaginationBeanParam;
import com.unified.music.api.beanparam.advertisement.AdvertisementBeanParam;
import com.unified.music.api.beanparam.advertisement.AdvertisementFileBeanParam;
import com.unified.music.api.constants.MusicSuiteConstants;
import com.unified.music.api.exception.ApiException;
import com.unified.music.api.exception.error.DataRelatedNotModifiedException;
import com.unified.music.api.exception.error.FileMissingException;
import com.unified.music.api.exception.fail.*;
import com.unified.music.api.model.ApiPagination;
import com.unified.music.api.model.ApiRawFileHolder;
import com.unified.music.api.model.ApiResponse;
import com.unified.music.api.responsebuilder.advertisement.AdvertisementResponseBuilder;
import com.unified.music.api.utils.*;
import com.unified.music.api.utils.extractor.FileTypeExtractor;
import com.unified.music.api.utils.extractor.ServiceBatchExtractor;
import com.unified.music.api.utils.resolver.FileNameResolver;
import com.unified.music.api.validator.DateRangeValidator;
import com.unified.music.api.validator.FileTypeValidator;
import com.unified.music.api.validator.ServiceBatchValidator;
import com.unified.music.core.dao.mapper.*;
import com.unified.music.entities.Approvable.ApprovalStatus;
import com.unified.music.entities.advertisement.Advertisement;
import com.unified.music.entities.bundle.Bundle;
import com.unified.music.entities.content.Content;
import com.unified.music.entities.contentprovider.ContentProvider;
import com.unified.music.entities.language.Language;
import com.unified.music.entities.service.Service;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiParam;
import org.apache.commons.io.IOUtils;
import org.apache.commons.lang3.StringUtils;
import org.glassfish.jersey.media.multipart.FormDataContentDisposition;
import org.glassfish.jersey.media.multipart.FormDataParam;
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
import java.util.Date;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

@Component
@Path("advertisement")
@Api(value = "Advertisement Services", produces = MediaType.APPLICATION_JSON_VALUE)
public class AdvertisementResource {

    @Autowired
    private AdvertisementResponseBuilder advertisementResponseBuilder;

    @Autowired
    CoreDAO coreDAO;

    private Logger logger = LoggerFactory.getLogger(this.getClass());

    private String getFullFilePath(Advertisement advertisement, FormDataContentDisposition contentDisposition){

        String path = MusicSuiteConstants.ADVERTISEMENT_FILE_PATH + advertisement.getId();

        return path + "." + FileTypeExtractor.extractFileTypeFromContentDisposition(contentDisposition);

    }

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
    public ApiResponse<ApiPagination<Advertisement>> getAll(
            @ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
            @BeanParam PaginationBeanParam paginationBeanParam
            ) throws Exception {

        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(paginationBeanParam.toString()), ','));

        ApiResponse<ApiPagination<Advertisement>> response = new ApiResponse<>();

        ApiPagination<Advertisement> pagination = new ApiPagination<>();
        pagination.setPageNumber(paginationBeanParam.getPageNumber() == null ? 1 : paginationBeanParam.getPageNumber());
        pagination.setTotalRecords(this.coreDAO.getAdvertisementMapper().countAll());
        pagination.setPageSize(paginationBeanParam.getPageSize() == null ? pagination.getTotalRecords() : paginationBeanParam.getPageSize());
        pagination.setTotalPages(pagination.getPageSize() == null ? 1 : (int)Math.ceil(pagination.getTotalRecords() / (double) pagination.getPageSize()));

        List<Advertisement> advertisementList = this.coreDAO.getAdvertisementMapper().getAll(paginationBeanParam.getLimit(), paginationBeanParam.getOffset());

        pagination.setList(advertisementList.stream().map(a -> {

            try {
                return advertisementResponseBuilder.build(a);
            }
            catch (Exception e){
                throw new RuntimeException(e);
            }

        }).collect(Collectors.toList()));

        response.setData(pagination);

        return response;

    }

    @GET
    @Path("/content-provider/{contentProviderId}")
    public ApiResponse<ApiPagination<Advertisement>> getByContentProviderId(
            @ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
            @ApiParam(required = true)
            @PathParam("contentProviderId") long contentProviderId,
            @BeanParam PaginationBeanParam paginationBeanParam
    ) throws Exception {

        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        "contentProviderId="+contentProviderId,
                        paginationBeanParam.toString()
                ), ',')
        );

        ApiResponse<ApiPagination<Advertisement>> response = new ApiResponse<>();

        ApiPagination<Advertisement> pagination = new ApiPagination<>();
        pagination.setPageNumber(paginationBeanParam.getPageNumber() == null ? 1 : paginationBeanParam.getPageNumber());
        pagination.setTotalRecords(this.coreDAO.getAdvertisementMapper().countByContentProviderId(contentProviderId));
        pagination.setPageSize(paginationBeanParam.getPageSize() == null ? pagination.getTotalRecords() : paginationBeanParam.getPageSize());
        pagination.setTotalPages(pagination.getPageSize() == null ? 1 : (int)Math.ceil(pagination.getTotalRecords() / (double) pagination.getPageSize()));

        List<Advertisement> advertisementList = this.coreDAO.getAdvertisementMapper().getByContentProviderId(contentProviderId, paginationBeanParam.getLimit(), paginationBeanParam.getOffset());

        pagination.setList(advertisementList.stream().map(a -> {

            try {
                return advertisementResponseBuilder.build(a);
            }
            catch (Exception e){
                throw new RuntimeException(e);
            }

        }).collect(Collectors.toList()));

        response.setData(pagination);

        return response;

    }

    @GET
    @Path("/linked-bundle/{linkedBundleId}")
    public ApiResponse<ApiPagination<Advertisement>> getByLinkedBundleId(
            @ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
            @ApiParam(required = true)
            @PathParam("linkedBundleId") long linkedBundleId,
            @BeanParam PaginationBeanParam paginationBeanParam
    ) throws Exception {

        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        "linkedBundleId="+linkedBundleId,
                        paginationBeanParam.toString()
                ), ',')
        );

        ApiResponse<ApiPagination<Advertisement>> response = new ApiResponse<>();

        ApiPagination<Advertisement> pagination = new ApiPagination<>();
        pagination.setPageNumber(paginationBeanParam.getPageNumber() == null ? 1 : paginationBeanParam.getPageNumber());
        pagination.setTotalRecords(this.coreDAO.getAdvertisementMapper().countByLinkedBundleId(linkedBundleId));
        pagination.setPageSize(paginationBeanParam.getPageSize() == null ? pagination.getTotalRecords() : paginationBeanParam.getPageSize());
        pagination.setTotalPages(pagination.getPageSize() == null ? 1 : (int)Math.ceil(pagination.getTotalRecords() / (double) pagination.getPageSize()));

        List<Advertisement> advertisementList = this.coreDAO.getAdvertisementMapper().getByLinkedBundleId(linkedBundleId, paginationBeanParam.getLimit(), paginationBeanParam.getOffset());

        pagination.setList(advertisementList.stream().map(a -> {

            try {
                return advertisementResponseBuilder.build(a);
            }
            catch (Exception e){
                throw new RuntimeException(e);
            }

        }).collect(Collectors.toList()));

        response.setData(pagination);

        return response;

    }

    @GET
    @Path("/linked-content/{linkedContentId}")
    public ApiResponse<ApiPagination<Advertisement>> getByLinkedContentId(
            @ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
            @ApiParam(required = true)
            @PathParam("linkedContentId") long linkedContentId,
            @BeanParam PaginationBeanParam paginationBeanParam
    ) throws Exception {

        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        "linkedContentId="+linkedContentId,
                        paginationBeanParam.toString()
                ), ',')
        );

        ApiResponse<ApiPagination<Advertisement>> response = new ApiResponse<>();

        ApiPagination<Advertisement> pagination = new ApiPagination<>();
        pagination.setPageNumber(paginationBeanParam.getPageNumber() == null ? 1 : paginationBeanParam.getPageNumber());
        pagination.setTotalRecords(this.coreDAO.getAdvertisementMapper().countByLinkedContentId(linkedContentId));
        pagination.setPageSize(paginationBeanParam.getPageSize() == null ? pagination.getTotalRecords() : paginationBeanParam.getPageSize());
        pagination.setTotalPages(pagination.getPageSize() == null ? 1 : (int)Math.ceil(pagination.getTotalRecords() / (double) pagination.getPageSize()));

        List<Advertisement> advertisementList = this.coreDAO.getAdvertisementMapper().getByLinkedContentId(linkedContentId, paginationBeanParam.getLimit(), paginationBeanParam.getOffset());

        pagination.setList(advertisementList.stream().map(a -> {

            try {
                return advertisementResponseBuilder.build(a);
            }
            catch (Exception e){
                throw new RuntimeException(e);
            }

        }).collect(Collectors.toList()));

        response.setData(pagination);

        return response;

    }

    @GET
    @Path("/target-language/{targetLanguageId}")
    public ApiResponse<ApiPagination<Advertisement>> getByTargetLanguageId(
            @ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
            @ApiParam(required = true)
            @PathParam("targetLanguageId") int targetLanguageId,
            @BeanParam PaginationBeanParam paginationBeanParam
    ) throws Exception {

        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        "targetLanguageId="+targetLanguageId,
                        paginationBeanParam.toString()
                ), ',')
        );

        ApiResponse<ApiPagination<Advertisement>> response = new ApiResponse<>();

        ApiPagination<Advertisement> pagination = new ApiPagination<>();
        pagination.setPageNumber(paginationBeanParam.getPageNumber() == null ? 1 : paginationBeanParam.getPageNumber());
        pagination.setTotalRecords(this.coreDAO.getAdvertisementMapper().countByTargetLanguageId(targetLanguageId));
        pagination.setPageSize(paginationBeanParam.getPageSize() == null ? pagination.getTotalRecords() : paginationBeanParam.getPageSize());
        pagination.setTotalPages(pagination.getPageSize() == null ? 1 : (int)Math.ceil(pagination.getTotalRecords() / (double) pagination.getPageSize()));

        List<Advertisement> advertisementList = this.coreDAO.getAdvertisementMapper().getByTargetLanguageId(targetLanguageId, paginationBeanParam.getLimit(), paginationBeanParam.getOffset());

        pagination.setList(advertisementList.stream().map(a -> {

            try {
                return advertisementResponseBuilder.build(a);
            }
            catch (Exception e){
                throw new RuntimeException(e);
            }

        }).collect(Collectors.toList()));

        response.setData(pagination);

        return response;

    }

    @GET
    @Path("/{"+MusicSuiteConstants.ID+"}")
    public ApiResponse<Advertisement> getById(
            @ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.ID) long id
    ) throws Exception {

        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList("id="+id), ',')
        );

        ApiResponse<Advertisement> response = new ApiResponse<>();

        Advertisement selected = this.coreDAO.getAdvertisementMapper().getById(id);

        response.setData(advertisementResponseBuilder.build(selected));

        logger.info("Return from method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(), response);

        return response;

    }


    @GET
    @Path("/{"+MusicSuiteConstants.ID+"}/file")
    public ApiResponse<ApiRawFileHolder> getFileById(
            @ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.ID) long id
    ) throws Exception {

        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        "id="+id
                ), ',')
        );

        ApiResponse<ApiRawFileHolder> response = new ApiResponse<>();

        this.validateId(id);

        Advertisement advertisement = this.coreDAO.getAdvertisementMapper().getById(id);

        String actualFileName = FileNameResolver.resolveFileName(advertisement.getFile());

        File actualFile = new File(actualFileName);

        if(!actualFile.exists()){
            throw new FileMissingException().set(ApiException.Metadata.FILE_NAME, advertisement.getFile());
        }

        InputStream fileInputStream = new FileInputStream(actualFile);

        ApiRawFileHolder apiRawFileHolder = new ApiRawFileHolder();

        apiRawFileHolder.setContentType(URLConnection.guessContentTypeFromName(advertisement.getFile()));
        apiRawFileHolder.setByteStream(IOUtils.toByteArray(fileInputStream));

        response.setData(apiRawFileHolder);

        /*
        logger.info("Return from method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(), response);
                */

        return response;

    }


    @POST
    @Consumes(MediaType.APPLICATION_FORM_URLENCODED_VALUE)
    @Path("/validate/name")
    public ApiResponse<Boolean> validateName(
            @ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
            @ApiParam(required = false)
            @FormParam("name") String name
    ) throws Exception {

        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        "name="+name
                ), ',')
        );

        ApiResponse<Boolean> response = new ApiResponse<>();
        response.setData(true);

        if(name == null || name.isEmpty()){
            throw new NameInvalidException()
                    .set(ApiException.Metadata.VALUE, name);
        }

        logger.info("Return from method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(), response);


        return response;

    }

    @POST
    @Consumes(MediaType.APPLICATION_FORM_URLENCODED_VALUE)
    @Path("/validate/contentProviderId")
    public ApiResponse<Boolean> validateContentProviderId(
            @ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
            @ApiParam(required = false)
            @FormParam("contentProviderId") Long contentProviderId
    ) throws Exception {

        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        "contentProviderId="+contentProviderId
                ), ',')
        );

        ApiResponse<Boolean> response = new ApiResponse<>();
        response.setData(true);

        if(contentProviderId == null){
            throw new IdNotExistedException()
                    .set(ApiException.Metadata.ENTITY_NAME, ContentProvider.class.getSimpleName())
                    .set(ApiException.Metadata.ID, contentProviderId);
        }
        else {

            ContentProvider contentProvider = this.coreDAO.getContentProviderMapper().getById(contentProviderId);

            if(contentProvider == null){
                throw new IdNotExistedException()
                        .set(ApiException.Metadata.ENTITY_NAME, ContentProvider.class.getSimpleName())
                        .set(ApiException.Metadata.ID, contentProviderId);
            }

        }

        logger.info("Return from method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(), response);

        return response;

    }


    @POST
    @Consumes(MediaType.APPLICATION_FORM_URLENCODED_VALUE)
    @Path("/validate/linkedBundleId")
    public ApiResponse<Boolean> validateLinkedBundleId(
            @ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
            @ApiParam(required = false)
            @FormParam("linkedBundleId") Long linkedBundleId
    ) throws Exception {

        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        "linkedBundleId="+linkedBundleId
                ), ',')
        );

        ApiResponse<Boolean> response = new ApiResponse<>();
        response.setData(true);

        if(linkedBundleId != null){

            Bundle linkedBundle = this.coreDAO.getBundleMapper().getById(linkedBundleId);

            if(linkedBundle == null){
                throw new IdNotExistedException()
                        .set(ApiException.Metadata.ENTITY_NAME, Bundle.class.getSimpleName())
                        .set(ApiException.Metadata.ID, linkedBundleId);
            }

            if(linkedBundle.getApprovalStatus() != ApprovalStatus.APPROVED){
                throw new NotApprovedException()
                        .set(ApiException.Metadata.ENTITY_NAME, Bundle.class.getSimpleName())
                        .set(ApiException.Metadata.ID, linkedBundleId);
            }

        }

        logger.info("Return from method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(), response);


        return response;

    }



    @POST
    @Consumes(MediaType.APPLICATION_FORM_URLENCODED_VALUE)
    @Path("/validate/linkedContentId")
    public ApiResponse<Boolean> validateLinkedContentId(
            @ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
            @ApiParam(required = false)
            @FormParam("linkedContentId") Long linkedContentId
    ) throws Exception {

        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        "linkedContentId="+linkedContentId
                ), ',')
        );

        ApiResponse<Boolean> response = new ApiResponse<>();
        response.setData(true);

        if(linkedContentId != null){

            Content linkedContent = this.coreDAO.getContentMapper().getById(linkedContentId);

            if(linkedContent == null){
                throw new IdNotExistedException()
                        .set(ApiException.Metadata.ENTITY_NAME, Content.class.getSimpleName())
                        .set(ApiException.Metadata.ID, linkedContentId);
            }

            if(linkedContent.getApprovalStatus() != ApprovalStatus.APPROVED){
                throw new NotApprovedException()
                        .set(ApiException.Metadata.ENTITY_NAME, Content.class.getSimpleName())
                        .set(ApiException.Metadata.ID, linkedContentId);
            }

        }

        logger.info("Return from method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(), response);


        return response;

    }



    @POST
    @Consumes(MediaType.APPLICATION_FORM_URLENCODED_VALUE)
    @Path("/validate/targetLanguageId")
    public ApiResponse<Boolean> validateTargetLanguageId(
            @ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
            @ApiParam(required = false)
            @FormParam("targetLanguageId") Long targetLanguageId
    ) throws Exception {

        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        "targetLanguageId="+targetLanguageId
                ), ',')
        );

        ApiResponse<Boolean> response = new ApiResponse<>();
        response.setData(true);

        if(targetLanguageId != null){

            Language targetLanguage = this.coreDAO.getLanguageMapper().getById(targetLanguageId);

            if(targetLanguage == null){
                throw new IdNotExistedException()
                        .set(ApiException.Metadata.ENTITY_NAME, Language.class.getSimpleName())
                        .set(ApiException.Metadata.ID, targetLanguageId);
            }

        }

        logger.info("Return from method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(), response);


        return response;

    }



    @POST
    @Consumes(MediaType.APPLICATION_FORM_URLENCODED_VALUE)
    @Path("/validate/serviceCodes")
    public ApiResponse<Boolean> validateServiceCodes(
            @ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
            @ApiParam(required = false)
            @FormParam("serviceCodes") String serviceCodes
    ) throws Exception {

        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        "serviceCodes="+serviceCodes
                ), ',')
        );

        ApiResponse<Boolean> response = new ApiResponse<>();
        response.setData(true);

        if(serviceCodes != null){
            ServiceBatchValidator.validateCodes(serviceCodes);
        }

        logger.info("Return from method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(), response);


        return response;

    }


    @POST
    @Consumes(MediaType.MULTIPART_FORM_DATA_VALUE)
    @Path("/validate/file")
    public ApiResponse<Boolean> validateFile(
            @ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
            @BeanParam AdvertisementFileBeanParam advertisementFileBeanParam
    ) throws Exception {

        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        advertisementFileBeanParam.toString()
                ), ',')
        );

        ApiResponse<Boolean> response = new ApiResponse<>();
        response.setData(true);

        String fileType = FileTypeExtractor.extractFileTypeFromContentDisposition(advertisementFileBeanParam.getFileContentDisposition());

        FileTypeValidator.validateAdvertisementFileType(fileType);

        logger.info("Return from method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(), response);


        return response;

    }


    @POST
    @Consumes(MediaType.APPLICATION_FORM_URLENCODED_VALUE)
    @Path("/validate/startSchedule")
    public ApiResponse<Boolean> validateStartSchedule(
            @ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
            @ApiParam(required = false, value = "format: yyyy-MM-dd")
            @FormParam("startSchedule") String startSchedule
    ) throws Exception {

        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        "startSchedule="+startSchedule
                ), ',')
        );

        ApiResponse<Boolean> response = new ApiResponse<>();
        response.setData(true);

        Date startScheduleDate = DateConverter.convertStringToDateWithDateFormat(startSchedule);

        if(!DateRangeValidator.isValidDateRange(new Date(), startScheduleDate)){
            throw new DateAlreadyPassedException()
                    .set(ApiException.Metadata.DATE, startScheduleDate);
        }

        logger.info("Return from method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(), response);


        return response;

    }



    @POST
    @Consumes(MediaType.APPLICATION_FORM_URLENCODED_VALUE)
    @Path("/validate/endSchedule")
    public ApiResponse<Boolean> validateEndSchedule(
            @ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
            @ApiParam(required = false, value = "format: yyyy-MM-dd")
            @FormParam("endSchedule") String endSchedule
    ) throws Exception {

        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        "endSchedule="+endSchedule
                ), ',')
        );

        ApiResponse<Boolean> response = new ApiResponse<>();
        response.setData(true);

        Date endScheduleDate = DateConverter.convertStringToDateWithDateFormat(endSchedule);

        if(!DateRangeValidator.isValidDateRange(new Date(), endScheduleDate)){
            throw new DateAlreadyPassedException()
                    .set(ApiException.Metadata.DATE, endScheduleDate);
        }

        logger.info("Return from method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(), response);


        return response;

    }


    public ApiResponse<Boolean> validateInsert(String referenceId,
                                               AdvertisementBeanParam advertisementBeanParam,
                                               AdvertisementFileBeanParam advertisementFileBeanParam,
                                               String startSchedule,
                                               String endSchedule
    ) throws Exception {

        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        advertisementBeanParam.toString(),
                        advertisementFileBeanParam.toString(),
                        "startSchedule="+startSchedule,
                        "endSchedule="+endSchedule
                ), ',')
        );

        ApiResponse<Boolean> response = new ApiResponse<>();
        response.setData(true);

        this.validateName(referenceId, advertisementBeanParam.getName());
        this.validateContentProviderId(referenceId, advertisementBeanParam.getContentProviderId());
        this.validateFile(referenceId, advertisementFileBeanParam);
        this.validateLinkedBundleId(referenceId, advertisementBeanParam.getLinkedBundleId());
        this.validateLinkedContentId(referenceId, advertisementBeanParam.getLinkedContentId());
        this.validateTargetLanguageId(referenceId, advertisementBeanParam.getTargetLanguageId());
        this.validateServiceCodes(referenceId, advertisementBeanParam.getServiceCodes());
        this.validateEndSchedule(referenceId, endSchedule);
        this.validateStartSchedule(referenceId, startSchedule);

        Date endScheduleDate = DateConverter.convertStringToDateWithDateFormat(endSchedule);
        Date startScheduleDate = DateConverter.convertStringToDateWithDateFormat(startSchedule);

        if(!DateRangeValidator.isValidDateRange(startScheduleDate, endScheduleDate)){
            throw new DateRangeInvalidException()
                    .set(ApiException.Metadata.START_DATE, startScheduleDate)
                    .set(ApiException.Metadata.END_DATE, endScheduleDate);
        }

        //check overlapping schedule based on linked bundle, content and target language
        List<Advertisement> existingAdvertisementList = this.coreDAO.getAdvertisementMapper().getAll(null, null);

        existingAdvertisementList.stream().forEach((Advertisement a) -> {

            try {

                if((advertisementBeanParam.getTargetLanguageId() != null && a.getTargetLanguage() != null && Objects.equals(advertisementBeanParam.getTargetLanguageId(), a.getTargetLanguage().getId()))
                        || (advertisementBeanParam.getLinkedBundleId() != null && a.getLinkedBundle() != null && Objects.equals(advertisementBeanParam.getLinkedBundleId(), a.getLinkedBundle().getId()))
                        || (advertisementBeanParam.getLinkedContentId() != null && a.getLinkedContent() != null && Objects.equals(advertisementBeanParam.getLinkedContentId(), a.getLinkedContent().getId()))){

                    if(DateRangeValidator.isNewDateRangeWithinExistingDateRange(a.getStartSchedule(), a.getEndSchedule(), startScheduleDate, endScheduleDate)){
                        throw new ScheduleRangeOverlappedException()
                                .set(ApiException.Metadata.START_DATE, a.getStartSchedule())
                                .set(ApiException.Metadata.END_DATE, a.getEndSchedule());
                    }

                }

            }
            catch (Exception e){
                throw new RuntimeException(e);
            }

        });

        logger.info("Return from method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(), response);


        return response;

    }



    @POST
    @Consumes(MediaType.MULTIPART_FORM_DATA_VALUE)
    public ApiResponse<Boolean> insert(
            @ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
            @BeanParam AdvertisementBeanParam advertisementBeanParam,
            @BeanParam AdvertisementFileBeanParam advertisementFileBeanParam,
            @ApiParam(required = false, value = "format: yyyy-MM-dd")
            @FormDataParam("startSchedule") String startSchedule,
            @ApiParam(required = false, value = "format: yyyy-MM-dd")
            @FormDataParam("endSchedule") String endSchedule,
            @ApiParam(required = false)
            @FormDataParam("submittedBy") String submittedBy
    ) throws Exception {

        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        advertisementBeanParam.toString(),
                        advertisementFileBeanParam.toString(),
                        "startSchedule="+startSchedule,
                        "endSchedule="+endSchedule
                ), ',')
        );

        ApiResponse<Boolean> response = new ApiResponse<>();
        response.setData(this.validateInsert(referenceId, advertisementBeanParam, advertisementFileBeanParam, startSchedule, endSchedule).getData());

        if(response.getData() == true){

            Advertisement advertisement = new Advertisement();
            advertisement.setId(this.coreDAO.getAdvertisementMapper().getNextId());
            advertisement.setName(advertisementBeanParam.getName());

            ContentProvider contentProvider = new ContentProvider();
            contentProvider.setId(advertisementBeanParam.getContentProviderId());
            advertisement.setContentProvider(contentProvider);

            String fileName = this.getFullFilePath(advertisement, advertisementFileBeanParam.getFileContentDisposition());
            advertisement.setFile(fileName);

            if(advertisementBeanParam.getLinkedBundleId() != null){
                Bundle linkedBundle = new Bundle();
                linkedBundle.setId(advertisementBeanParam.getLinkedBundleId());
                advertisement.setLinkedBundle(linkedBundle);
            }

            if(advertisementBeanParam.getLinkedContentId() != null){
                Content linkedContent = new Content();
                linkedContent.setId(advertisementBeanParam.getLinkedContentId());
                advertisement.setLinkedContent(linkedContent);
            }

            if(advertisementBeanParam.getTargetLanguageId() != null){
                Language targetLanguage = new Language();
                targetLanguage.setId(advertisementBeanParam.getTargetLanguageId());
                advertisement.setTargetLanguage(targetLanguage);
            }

            advertisement.setStartSchedule(DateConverter.convertStringToDateWithDateFormat(startSchedule));
            advertisement.setEndSchedule(DateConverter.convertStringToDateWithDateFormat(endSchedule));

            if(advertisementBeanParam.getServiceCodes() != null && !advertisementBeanParam.getServiceCodes().isEmpty()){
                advertisement.setServiceList(ServiceBatchExtractor.extractCodes(advertisementBeanParam.getServiceCodes()));
            }

            FileUploader.uploadFile(advertisement.getFile(), advertisementFileBeanParam.getFileInputStream());

            if(submittedBy != null){
                advertisement.setSubmittedBy(submittedBy);
            }

            logger.info("Inserting advertisement: {}",advertisement);

            int inserted = this.coreDAO.getAdvertisementMapper().insert(advertisement);

            if(inserted > 0){

                if(advertisement.getAdvertisementServiceList() != null && !advertisement.getAdvertisementServiceList().isEmpty()){

                    inserted = this.coreDAO.getAdvertisementServiceMapper().insertByAdvertisement(advertisement);

                    if(inserted <= 0){
                        throw new DataRelatedNotModifiedException()
                                .set(ApiException.Metadata.ENTITY_NAME, Service.class.getSimpleName());
                    }

                }

            }

            response.setData(inserted > 0);

        }

        logger.info("Return from method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(), response);

        return response;

    }


    private Advertisement validateId(long id) throws Exception {

        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        "id="+id
                ), ',')
        );

        Advertisement selected = this.coreDAO.getAdvertisementMapper().getById(id);

        if(selected == null){
            throw new IdNotExistedException()
                    .set(ApiException.Metadata.ENTITY_NAME, Advertisement.class.getSimpleName())
                    .set(ApiException.Metadata.ID, id);
        }

        logger.info("Return from method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                selected);

        return selected;

    }


    @PUT
    @Consumes(MediaType.APPLICATION_FORM_URLENCODED_VALUE)
    @Path("/{"+MusicSuiteConstants.ID+"}/approve")
    public ApiResponse<Boolean> approve(
            @ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.ID) long id,
            @BeanParam CommentBeanParam commentBeanParam
    ) throws Exception {

        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        "id="+id
                ), ',')
        );

        ApiResponse<Boolean> response = new ApiResponse<>();
        response.setData(false);

        Advertisement selected = this.validateId(id);
        selected.setReviewedBy(commentBeanParam.getReviewedBy());
        selected.setComment(commentBeanParam.getComment());

        logger.info("Approving advertisement: {}",selected);

        int updated = this.coreDAO.getAdvertisementMapper().approve(selected);

        response.setData(updated > 0);

        logger.info("Return from method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(), response);

        return response;

    }

    @PUT
    @Consumes(MediaType.APPLICATION_FORM_URLENCODED_VALUE)
    @Path("/{"+MusicSuiteConstants.ID+"}/reject")
    public ApiResponse<Boolean> reject(
            @ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.ID) long id,
            @BeanParam CommentBeanParam commentBeanParam
    ) throws Exception {

        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        "id="+id,
                        commentBeanParam.toString()
                ), ',')
        );

        ApiResponse<Boolean> response = new ApiResponse<>();
        response.setData(false);

        Advertisement selected = this.validateId(id);
        selected.setReviewedBy(commentBeanParam.getReviewedBy());
        selected.setComment(commentBeanParam.getComment());

        logger.info("Rejecting advertisement: {}",selected);

        int updated = this.coreDAO.getAdvertisementMapper().reject(selected);

        response.setData(updated > 0);

        logger.info("Return from method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(), response);

        return response;

    }

    @PUT
    @Path("/{"+MusicSuiteConstants.ID+"}/enable")
    public ApiResponse<Boolean> enable(
            @ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.ID) long id
    ) throws Exception {

        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        "id="+id
                ), ',')
        );

        ApiResponse<Boolean> response = new ApiResponse<>();
        response.setData(false);

        Advertisement selected = this.validateId(id);

        selected.setEnabled(true);

        logger.info("Enabling advertisement: {}",selected);

        int updated = this.coreDAO.getAdvertisementMapper().enableOrDisable(selected);

        response.setData(updated > 0);

        logger.info("Return from method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(), response);

        return response;

    }

    @PUT
    @Path("/{"+MusicSuiteConstants.ID+"}/disable")
    public ApiResponse<Boolean> disable(
            @ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.ID) long id
    ) throws Exception {

        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        "id="+id
                ), ',')
        );

        ApiResponse<Boolean> response = new ApiResponse<>();
        response.setData(false);

        Advertisement selected = this.validateId(id);

        selected.setEnabled(false);

        logger.info("Disabling advertisement: {}",selected);

        int approved = this.coreDAO.getAdvertisementMapper().enableOrDisable(selected);

        response.setData(approved > 0);

        logger.info("Return from method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(), response);

        return response;

    }

    @DELETE
    @Path("/{"+MusicSuiteConstants.ID+"}")
    public ApiResponse<Boolean> deleteById(
            @ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.ID) long id
    ) throws Exception {

        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        "id="+id
                ), ',')
        );

        ApiResponse<Boolean> response = new ApiResponse<>();
        response.setData(false);

        Advertisement selected = this.coreDAO.getAdvertisementMapper().getById(id);

        if(selected != null){

        	this.coreDAO.getAdvertisementServiceMapper().deleteByAdvertisementId(selected.getId());

            logger.info("Deleting advertisement with id: "+selected.getId());

            int deleted = this.coreDAO.getAdvertisementMapper().deleteById(selected.getId());

            response.setData(deleted > 0);

        }
        else {
    		throw new IdDeleteException()
            .set(ApiException.Metadata.ENTITY_NAME, Advertisement.class.getSimpleName())
            .set(ApiException.Metadata.ID, id);
        }

        logger.info("Return from method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(), response);

        return response;

    }


}
