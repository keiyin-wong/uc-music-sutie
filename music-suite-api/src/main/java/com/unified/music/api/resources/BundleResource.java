package com.unified.music.api.resources;



import com.unified.music.api.beanparam.*;
import com.unified.music.api.beanparam.bundle.BundleBeanParam;
import com.unified.music.api.beanparam.bundle.BundleItemBeanParam;
import com.unified.music.api.constants.MusicSuiteConstants;
import com.unified.music.api.exception.ApiException;
import com.unified.music.api.exception.error.DataNotAutoApprovedException;
import com.unified.music.api.exception.error.DataRelatedNotModifiedException;
import com.unified.music.api.exception.error.FileMissingException;
import com.unified.music.api.exception.error.ReorderIncompleteException;
import com.unified.music.api.exception.fail.*;
import com.unified.music.api.exception.fail.bundle.BundleItemContentServiceExistedException;
import com.unified.music.api.model.ApiCountWithCriteria;
import com.unified.music.api.model.ApiPagination;
import com.unified.music.api.model.ApiRawFileHolder;
import com.unified.music.api.model.ApiResponse;
import com.unified.music.api.model.ApiTempFileHolder;
import com.unified.music.api.responsebuilder.bundle.BundleResponseBuilder;
import com.unified.music.api.utils.*;
import com.unified.music.api.utils.extractor.CpIdHttpServletAttributeExtractor;
import com.unified.music.api.utils.extractor.FileTypeExtractor;
import com.unified.music.api.utils.extractor.TranslationNamesBatchExtractor;
import com.unified.music.api.utils.resolver.FileNameResolver;
import com.unified.music.api.validator.DateRangeValidator;
import com.unified.music.api.validator.FileSizeValidator;
import com.unified.music.api.validator.FileTypeValidator;
import com.unified.music.api.validator.TranslationNamesValidator;
import com.unified.music.core.dao.mapper.*;
import com.unified.music.entities.Approvable.ApprovalStatus;
import com.unified.music.entities.Picture;
import com.unified.music.entities.Translation;
import com.unified.music.entities.advertisement.Advertisement;
import com.unified.music.entities.bundle.Bundle;
import com.unified.music.entities.bundle.BundleItem;
import com.unified.music.entities.bundle.BundlePackage;
import com.unified.music.entities.bundle.BundlePictures;
import com.unified.music.entities.content.Content;
import com.unified.music.entities.contentprovider.ContentProvider;
import com.unified.music.entities.downloadedbundle.DownloadedBundle;
import com.unified.music.entities.downloadedcontent.DownloadedContent;
import com.unified.music.entities.language.Language;
import com.unified.music.entities.price.Price;
import com.unified.music.entities.service.Service;
import com.unified.music.profile.dao.mapper.ProfileDAO;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import org.apache.commons.io.IOUtils;
import org.apache.commons.lang3.StringUtils;
import org.glassfish.jersey.media.multipart.FormDataContentDisposition;
import org.glassfish.jersey.media.multipart.FormDataParam;
import org.jboss.logging.MDC;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;
import javax.imageio.ImageIO;
import javax.ws.rs.*;
import java.awt.image.BufferedImage;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;
import java.net.URLConnection;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

/*
* Note:
* consider to break this class into a reusable class, inside a lib maybe?
*
* */
@Component
@Transactional(value="musicCoreTransactionManager")
@Path("bundle")
@Api(value = "Bundle Services", produces = MediaType.APPLICATION_JSON_VALUE)
public class BundleResource {

    @Autowired
    private BundleResponseBuilder bundleResponseBuilder;

    @Autowired
    private PromptTempFileHandler promptTempFileHandler;

    @Autowired
    private TranslationNamesValidator translationNamesValidator;
    
    @Autowired
    private CpIdHttpServletAttributeExtractor cpIdHttpServletAttributeExtractor;
    
    @Autowired
    CoreDAO coreDAO;
    
    @Autowired
    ProfileDAO profileDAO;

    private Logger logger = LoggerFactory.getLogger(this.getClass());

    private String getFullPromptPath(Bundle bundle, FormDataContentDisposition contentDisposition){
        return getFullPromptPath(bundle, null, contentDisposition);
    }

    private String getFullPromptPath(Bundle bundle, Language language, FormDataContentDisposition contentDisposition){
        String path = MusicSuiteConstants.BUNDLE_PROMPT_PATH + bundle.getId();
        if(language != null){
            path = path + "_" + language.getLanguageCode() + "-" + language.getCountryCode();
        }
        return path + "." + FileTypeExtractor.extractFileTypeFromContentDisposition(contentDisposition);
    }
    
    private String getFullPicturePath(Bundle bundle, BufferedImage image, FormDataContentDisposition contentDisposition){
        return MusicSuiteConstants.BUNDLE_PICTURE_PATH + (bundle.getId() % 1000) + "/" + bundle.getId() + "_" + image.getWidth() + "x" + image.getHeight() + "." + FileTypeExtractor.extractFileTypeFromContentDisposition(contentDisposition);
    }
    
    private boolean validatePictureId(long id, long pictureId) throws Exception {
        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        "id="+id,
                        "pictureId="+pictureId
                ), ',')
        );

        boolean isValid = true;
        Bundle selected = this.validateId(id);

        List<Picture> matched = selected.getPictureList().stream().filter(t -> t.getId() == pictureId).collect(Collectors.toList());

        if(matched == null || matched.isEmpty()){
            throw new IdNotExistedException()
                    .set(ApiException.Metadata.ENTITY_NAME, Picture.class.getSimpleName())
                    .set(ApiException.Metadata.ID, pictureId);
        }

        logger.info("Return from method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                isValid);

        return isValid;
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
    public ApiResponse<ApiPagination<Bundle>> getAll(
            @ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
            @BeanParam PaginationBeanParam paginationBeanParam
            ) throws Exception {

        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(paginationBeanParam.toString()), ','));

        ApiResponse<ApiPagination<Bundle>> response = new ApiResponse<>();
        
        Integer cpId = cpIdHttpServletAttributeExtractor.retrieveCpIdFromHttpServlet();

        ApiPagination<Bundle> pagination = new ApiPagination<>();
        pagination.setPageNumber(paginationBeanParam.getPageNumber() == null ? 1 : paginationBeanParam.getPageNumber());
        pagination.setTotalRecords(coreDAO.getBundleMapper().countAll(cpId));
        pagination.setPageSize(paginationBeanParam.getPageSize() == null ? pagination.getTotalRecords() : paginationBeanParam.getPageSize());
        pagination.setTotalPages(pagination.getPageSize() == null ? 1 : (int)Math.ceil(pagination.getTotalRecords() / (double) pagination.getPageSize()));

        List<Bundle> bundleList = coreDAO.getBundleMapper().getAll(cpId, paginationBeanParam.getLimit(), paginationBeanParam.getOffset());

        pagination.setList(bundleList.stream().map(a -> {

            try {
                return bundleResponseBuilder.build(a);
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
    public ApiResponse<ApiPagination<Bundle>> getByContentProviderId(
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

        ApiResponse<ApiPagination<Bundle>> response = new ApiResponse<>();

        ApiPagination<Bundle> pagination = new ApiPagination<>();
        pagination.setPageNumber(paginationBeanParam.getPageNumber() == null ? 1 : paginationBeanParam.getPageNumber());
        pagination.setTotalRecords(coreDAO.getBundleMapper().countByContentProviderId(contentProviderId));
        pagination.setPageSize(paginationBeanParam.getPageSize() == null ? pagination.getTotalRecords() : paginationBeanParam.getPageSize());
        pagination.setTotalPages(pagination.getPageSize() == null ? 1 : (int)Math.ceil(pagination.getTotalRecords() / (double) pagination.getPageSize()));

        List<Bundle> bundleList = coreDAO.getBundleMapper().getByContentProviderId(contentProviderId, paginationBeanParam.getLimit(), paginationBeanParam.getOffset());

        pagination.setList(bundleList.stream().map(a -> {

            try {
                return bundleResponseBuilder.build(a);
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
    public ApiResponse<Bundle> getById(
            @ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.ID) long id
            ) throws Exception {

        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList("id="+id), ',')
        );

        ApiResponse<Bundle> response = new ApiResponse<>();

        Bundle selected = coreDAO.getBundleMapper().getById(id);

        response.setData(bundleResponseBuilder.build(selected));

        logger.info("Return from method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(), response);

        return response;

    }
    
    @GET
    @Path("/bundle/bundle-package-list")
    public List<BundlePackage> getAllBundlePackage(
    		 @ApiParam(required = true)
             @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId
    		) throws Exception{
    	logger.info("Start method: {}.",
                new Object(){}.getClass().getEnclosingMethod().getName()
        );
        List<BundlePackage> bundleList = coreDAO.getBundlePackageMapper().getAllByBundlePackage();
        logger.info("Return of BundlePackage list: {}", bundleList);

        return bundleList;
    }


    @GET
    @Path("/{"+MusicSuiteConstants.ID+"}/promptFile")
    public ApiResponse<ApiRawFileHolder> getPromptFileById(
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

        Bundle bundle = coreDAO.getBundleMapper().getById(id);

        String actualFileName = FileNameResolver.resolveFileName(bundle.getPromptFile());

        File actualFile = new File(actualFileName);

        if(!actualFile.exists()){
            throw new FileMissingException().set(ApiException.Metadata.FILE_NAME, bundle.getPromptFile());
        }

        InputStream promptFileInputStream = new FileInputStream(actualFile);

        ApiRawFileHolder apiRawFileHolder = new ApiRawFileHolder();

        apiRawFileHolder.setContentType(URLConnection.guessContentTypeFromName(bundle.getPromptFile()));
        apiRawFileHolder.setByteStream(IOUtils.toByteArray(promptFileInputStream));

        IOUtils.closeQuietly(promptFileInputStream);

        response.setData(apiRawFileHolder);

        return response;

    }


    @GET
    @Path("/temp/prompt/{languageId}/{tempFileId}")
    public ApiResponse<ApiRawFileHolder> getTempPrompt(
            @ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
            @ApiParam(required = true)
            @PathParam("languageId") Long languageId,
            @ApiParam(required = true)
            @PathParam("tempFileId") String tempFileId
    ) throws Exception {

        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        "languageId="+languageId,
                        "tempFileId="+tempFileId
                ), ',')
        );

        ApiResponse<ApiRawFileHolder> response = new ApiResponse<>();
        response.setData(promptTempFileHandler.getTempPromptFile(MusicSuiteConstants.BUNDLE_PROMPT_PATH, languageId, tempFileId));

        return response;

    }


    @POST
    @Consumes(MediaType.APPLICATION_FORM_URLENCODED_VALUE)
    @Path("/validate/name")
    public ApiResponse<Boolean> validateName(
            @ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
            @ApiParam(required = false)
            @FormParam("name") String name,
            @ApiParam(required = false)
            @FormParam("excludeId") Long excludeId
            ) throws Exception {

        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        "name="+name,
                        "excludeId="+excludeId
                ), ',')
        );

        ApiResponse<Boolean> response = new ApiResponse<>();
        response.setData(true);

        if(name == null || name.isEmpty()){
            throw new NameInvalidException()
                    .set(ApiException.Metadata.VALUE, name);
        }
        else {

            Bundle selected = coreDAO.getBundleMapper().getByName(name);

            if(selected != null){

                if(excludeId == null){
                    throw new NameInvalidException()
                            .set(ApiException.Metadata.VALUE, name);
                }
                else {
                	if(!selected.getId().equals(excludeId)) {
                		throw new NameInvalidException()
                        .set(ApiException.Metadata.VALUE, name);
                	}
                }
            }

        }

        logger.info("Return from method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(), response);

        return response;

    }

    @POST
    @Consumes(MediaType.APPLICATION_FORM_URLENCODED_VALUE)
    @Path("/validate/translationNames")
    public ApiResponse<Boolean> validateTranslationNames(
            @ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
            @ApiParam(required = false)
            @FormParam("translationNames") String translationNames
    ) throws Exception {

        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        "translationNames="+translationNames
                ), ',')
        );

        ApiResponse<Boolean> response = new ApiResponse<>();
        response.setData(true);

        if(translationNames != null){
            translationNamesValidator.validateTranslationNames(translationNames);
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

            ContentProvider contentProvider = coreDAO.getContentProviderMapper().getById(contentProviderId);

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
    @Path("/validate/releaseDate")
    public ApiResponse<Boolean> validateReleaseDate(
            @ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
            @ApiParam(required = false, value = "format: yyyy-MM-dd")
            @FormParam("releaseDate") String releaseDate
    ) throws Exception {

        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        "releaseDate="+releaseDate
                ), ',')
        );

        ApiResponse<Boolean> response = new ApiResponse<>();
        response.setData(true);

        if(releaseDate != null){

            Date actualReleaseDate = DateConverter.convertStringToDateWithDateFormat(releaseDate);

            if(!DateRangeValidator.isValidDateRange(new Date(), actualReleaseDate)){
                throw new DateAlreadyPassedException()
                        .set(ApiException.Metadata.DATE, actualReleaseDate);
            }

        }

        logger.info("Return from method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(), response);

        return response;

    }


    @POST
    @Consumes(MediaType.APPLICATION_FORM_URLENCODED_VALUE)
    @Path("/validate/deactivationDate")
    public ApiResponse<Boolean> validateDeactivationDate(
            @ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
            @ApiParam(required = false, value = "format: yyyy-MM-dd")
            @FormParam("deactivationDate") String deactivationDate
    ) throws Exception {

        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        "deactivationDate="+deactivationDate
                ), ',')
        );

        ApiResponse<Boolean> response = new ApiResponse<>();
        response.setData(true);

        if(deactivationDate != null){

            Date actualDeactivationDate = DateConverter.convertStringToDateWithDateFormat(deactivationDate);

            if(!DateRangeValidator.isValidDateRange(new Date(), actualDeactivationDate)){
                throw new DateAlreadyPassedException()
                        .set(ApiException.Metadata.DATE, actualDeactivationDate);
            }

        }

        logger.info("Return from method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(), response);

        return response;

    }


    @POST
    @Consumes(MediaType.APPLICATION_FORM_URLENCODED_VALUE)
    @Path("/validate/downloadPriceId")
    public ApiResponse<Boolean> validateDownloadPriceId(
            @ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
            @ApiParam(required = false)
            @FormParam("downloadPriceId") Long downloadPriceId
    ) throws Exception {

        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        "downloadPriceId="+downloadPriceId
                ), ',')
        );

        ApiResponse<Boolean> response = new ApiResponse<>();
        response.setData(true);

        if(downloadPriceId == null){
            throw new IdNotExistedException()
                    .set(ApiException.Metadata.ENTITY_NAME, Price.class.getSimpleName())
                    .set(ApiException.Metadata.ID, downloadPriceId);
        }
        else {

            Price downloadPrice = coreDAO.getPriceMapper().getById(downloadPriceId);

            if(downloadPrice == null){
                throw new IdNotExistedException()
                        .set(ApiException.Metadata.ENTITY_NAME, Price.class.getSimpleName())
                        .set(ApiException.Metadata.ID, downloadPriceId);
            }

            if(!downloadPrice.isEnabled()){
                throw new IdDisabledException()
                        .set(ApiException.Metadata.ENTITY_NAME, Price.class.getSimpleName())
                        .set(ApiException.Metadata.ID, downloadPriceId);
            }


        }

        logger.info("Return from method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(), response);

        return response;

    }


    @POST
    @Consumes(MediaType.APPLICATION_FORM_URLENCODED_VALUE)
    @Path("/validate/renewalPriceId")
    public ApiResponse<Boolean> validateRenewalPriceId(
            @ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
            @ApiParam(required = false)
            @FormParam("renewalPriceId") Long renewalPriceId
    ) throws Exception {

        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        "renewalPriceId="+renewalPriceId
                ), ',')
        );

        ApiResponse<Boolean> response = new ApiResponse<>();
        response.setData(true);

        if(renewalPriceId == null){
            throw new IdNotExistedException()
                    .set(ApiException.Metadata.ENTITY_NAME, Price.class.getSimpleName())
                    .set(ApiException.Metadata.ID, renewalPriceId);
        }
        else {

            Price renewalPrice = coreDAO.getPriceMapper().getById(renewalPriceId);

            if(renewalPrice == null){
                throw new IdNotExistedException()
                        .set(ApiException.Metadata.ENTITY_NAME, Price.class.getSimpleName())
                        .set(ApiException.Metadata.ID, renewalPriceId);
            }

            if(!renewalPrice.isEnabled()){
                throw new IdDisabledException()
                        .set(ApiException.Metadata.ENTITY_NAME, Price.class.getSimpleName())
                        .set(ApiException.Metadata.ID, renewalPriceId);
            }


        }

        logger.info("Return from method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(), response);

        return response;

    }


    private ApiResponse<Boolean> validateInsert(String referenceId,
                                                BundleBeanParam bundleBeanParam
    ) throws Exception {

        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        bundleBeanParam.toString()
                ), ',')
        );

        ApiResponse<Boolean> response = new ApiResponse<>();
        response.setData(true);
        
        this.validateName(referenceId, bundleBeanParam.getName(), null);
        this.validateTranslationNames(referenceId, bundleBeanParam.getTranslationNames());
        this.validateContentProviderId(referenceId, bundleBeanParam.getContentProviderId());
        this.validateReleaseDate(referenceId, bundleBeanParam.getReleaseDate());
        this.validateDeactivationDate(referenceId, bundleBeanParam.getDeactivationDate());
        this.validateDownloadPriceId(referenceId, bundleBeanParam.getDownloadPriceId());
        this.validateRenewalPriceId(referenceId, bundleBeanParam.getRenewalPriceId());

        logger.info("Return from method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(), response);

        return response;

    }



    @POST
    @Consumes(MediaType.APPLICATION_FORM_URLENCODED_VALUE)
    public ApiResponse<Long> insert(
            @ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
            @BeanParam BundleBeanParam bundleBeanParam,
            @ApiParam(required = false)
            @FormParam("submittedBy") String submittedBy
            ) throws Exception {

        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        bundleBeanParam.toString()
                ), ',')
        );

        ApiResponse<Long> response = new ApiResponse<>();
        boolean isSuccess = this.validateInsert(referenceId, bundleBeanParam).getData();
        
//		additional validation for content ID duplication
        if(bundleBeanParam.getId() != null) {
        	if(coreDAO.getBundleMapper().getById(bundleBeanParam.getId()) != null ) {
            	throw new NameInvalidException()
                .set(ApiException.Metadata.VALUE, bundleBeanParam.getId());
            }
        }
 
        if(isSuccess == true){

            Bundle bundle = new Bundle();
            
            if (bundleBeanParam.getId() != null) {
            	bundle.setId(bundleBeanParam.getId());
            }
            
            bundle.setName(bundleBeanParam.getName());

            if(bundleBeanParam.getTranslationNames() != null && !bundleBeanParam.getTranslationNames().isEmpty()){
                bundle.setTranslationList(TranslationNamesBatchExtractor.extractTranslationNames(bundleBeanParam.getTranslationNames()));
            }

            bundle.setDescription(bundleBeanParam.getDescription());

            if(bundleBeanParam.getRecommended() != null){
                bundle.setRecommended(bundleBeanParam.getRecommended());
            }

            ContentProvider contentProvider = new ContentProvider();
            contentProvider.setId(bundleBeanParam.getContentProviderId());
            bundle.setContentProvider(contentProvider);

            if(bundleBeanParam.getReleaseDate() != null){
                Date releaseDate = DateConverter.convertStringToDateWithDateFormat(bundleBeanParam.getReleaseDate());
                bundle.setReleaseDate(releaseDate);
            }

            if(bundleBeanParam.getDeactivationDate() != null){
                Date deactivationDate = DateConverter.convertStringToDateWithDateFormat(bundleBeanParam.getDeactivationDate());
                bundle.setDeactivationDate(deactivationDate);
            }

            if(bundleBeanParam.getGiftAllowed() != null){
                bundle.setGiftAllowed(bundleBeanParam.getGiftAllowed());
            }

            if(bundleBeanParam.getSwapAllowed() != null){
                bundle.setSwapAllowed(bundleBeanParam.getSwapAllowed());
            }

            if(bundleBeanParam.getCharged() != null){
                bundle.setCharged(bundleBeanParam.getCharged());
            }

            if(bundleBeanParam.getRenewable() != null){
                bundle.setRenewable(bundleBeanParam.getRenewable());
            }

            bundle.setRedemptionPoint(bundleBeanParam.getRedemptionPoint());
            bundle.setShow(false);

            Price downloadPrice = new Price();
            downloadPrice.setId(bundleBeanParam.getDownloadPriceId());
            bundle.setDownloadPrice(downloadPrice);

            Price renewalPrice = new Price();
            renewalPrice.setId(bundleBeanParam.getRenewalPriceId());
            bundle.setRenewalPrice(renewalPrice);

            bundle.setDayLifecycle(bundleBeanParam.getDayLifecycle());
            bundle.setRenewalDayLifecycle(bundleBeanParam.getRenewalDayLifecycle());
            bundle.setDayLifecycleUnit(bundleBeanParam.getDayLifecycleUnit());
            bundle.setRenewalDayLifecycleUnit(bundleBeanParam.getRenewalDayLifecycleUnit());

            if(submittedBy != null){
                bundle.setSubmittedBy(submittedBy);
            }
            
            if(bundleBeanParam.getApprovedBy() != null && !bundleBeanParam.getApprovedBy().isEmpty()){
            	bundle.setApprovedBy(bundleBeanParam.getApprovedBy());
            }
            
            bundle.setCreatedBy((String)MDC.get("_username"));
//            bundle.setLastModifiedBy((String)MDC.get("_username"));

            promptTempFileHandler.saveTempFileAsActualPromptFile(bundleBeanParam.getPromptTempFileIds(),
                    MusicSuiteConstants.BUNDLE_PROMPT_PATH, bundle, 0);

            logger.info("Inserting bundle: {}",bundle);

            int inserted = coreDAO.getBundleMapper().insert(bundle);

            if(inserted > 0){

                if(bundle.getTranslationList() != null && !bundle.getTranslationList().isEmpty()){

                    inserted = coreDAO.getBundleTranslationMapper().insertByBundle(bundle);

                    if(inserted <= 0){
                        throw new DataRelatedNotModifiedException()
                                .set(ApiException.Metadata.ENTITY_NAME, Translation.class.getSimpleName());
                    }

                }

            }

            if(MusicSuiteConstants.BUNDLE_AUTO_APPROVAL){

                logger.info("Approving bundle: {}",bundle);

                inserted = coreDAO.getBundleMapper().approve(bundle);

                if(inserted <= 0){
                    throw new DataNotAutoApprovedException()
                            .set(ApiException.Metadata.ENTITY_NAME, Bundle.class.getSimpleName());
                }

            }

            response.setData(bundle.getId());

        }

        logger.info("Return from method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(), response);

        return response;

    }


    @POST
    @Consumes(MediaType.MULTIPART_FORM_DATA_VALUE)
    @Path("/temp/prompt/{languageId}/validate")
    public ApiResponse<Boolean> validateInsertTempPrompt(
            @ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
            @ApiParam(required = true)
            @PathParam ("languageId") Long languageId,
            @BeanParam PromptBeanParam promptBeanParam
    ) throws Exception {

        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        "languageId="+languageId,
                        promptBeanParam.toString()
                ), ',')
        );

        ApiResponse<Boolean> response = new ApiResponse<>();
        response.setData(true);

        promptTempFileHandler.validateInsertTempPrompt(languageId, promptBeanParam);

        logger.info("Return from method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(), response);

        return response;

    }


    @POST
    @Consumes(MediaType.MULTIPART_FORM_DATA_VALUE)
    @Path("/temp/prompt/{languageId}")
    public ApiResponse<ApiTempFileHolder> insertTempPrompt(
            @ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
            @ApiParam(required = true)
            @PathParam("languageId") Long languageId,
            @BeanParam PromptBeanParam promptBeanParam
    ) throws Exception {

        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        "languageId="+languageId,
                        promptBeanParam.toString()
                ), ',')
        );

        ApiResponse<ApiTempFileHolder> response = new ApiResponse<>();

        ApiTempFileHolder tempFileHolder = new ApiTempFileHolder();

        boolean isValid = this.validateInsertTempPrompt(referenceId, languageId, promptBeanParam).getData();

        if(isValid){

            tempFileHolder = promptTempFileHandler.insertTempPrompt(MusicSuiteConstants.BUNDLE_PROMPT_PATH,
                    "/bundle", languageId, promptBeanParam);

        }

        response.setData(tempFileHolder);

        logger.info("Return from method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(), response);

        return response;

    }

    @DELETE
    @Path("/temp/prompt/{languageId}/{tempFileId}")
    public ApiResponse<Boolean> deleteTempPrompt(
            @ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
            @ApiParam(required = true)
            @PathParam("languageId") Long languageId,
            @ApiParam(required = true)
            @PathParam("tempFileId") String tempFileId
    ) throws Exception {

        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        "languageId="+languageId,
                        "tempFileId="+tempFileId
                ), ',')
        );

        ApiResponse<Boolean> response = new ApiResponse<>();
        response.setData(true);

        promptTempFileHandler.deleteTempPrompt(MusicSuiteConstants.BUNDLE_PROMPT_PATH, languageId, tempFileId);

        logger.info("Return from method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(), response);

        return response;

    }

    private Bundle validateId(long id) throws Exception {

        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        "id="+id
                ), ',')
        );

        Bundle selected = coreDAO.getBundleMapper().getById(id);

        if(selected == null){
            throw new IdNotExistedException()
                    .set(ApiException.Metadata.ENTITY_NAME, BundleItem.class.getSimpleName())
                    .set(ApiException.Metadata.ID, id);
        }

        logger.info("Return from method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                selected);

        return selected;

    }
    
    @POST
    @Consumes(MediaType.APPLICATION_FORM_URLENCODED_VALUE)
    @Path("/validate/id")
    public ApiResponse<Boolean> validateId( 
    		@ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
    		@ApiParam(required = false) @FormParam("id") long id) throws Exception {
    	logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        "id="+id
                ), ',')
        );
    	
    	ApiResponse<Boolean> response = new ApiResponse<>();
        response.setData(true);
        Bundle selected = coreDAO.getBundleMapper().getById(id);

        if(selected != null){
            throw new IdNotExistedException()
                    .set(ApiException.Metadata.ENTITY_NAME, BundleItem.class.getSimpleName())
                    .set(ApiException.Metadata.ID, id);
        }

        logger.info("Return from method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                response);

        return response;

    }

    private ApiResponse<Boolean> validateReorder(String referenceId,
                                                 List<Bundle> bundleList
    ) throws Exception {

        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        bundleList.toString()
                ), ',')
        );

        ApiResponse<Boolean> response = new ApiResponse<>();
        response.setData(true);

        bundleList.stream().filter(i -> i != null).forEach(i -> {

            try {
                this.validateId(i.getId());
            } catch(Exception e){
                throw new RuntimeException(e);
            }

        });

        logger.info("Return from method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(), response);

        return response;

    }

    @POST
    @Consumes(MediaType.APPLICATION_JSON_VALUE)
    @Path("/all/reorder")
    public ApiResponse<Boolean> reorderAll(
            @ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
            List<Bundle> bundleList
    ) throws Exception {

        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        bundleList.toString()
                ), ',')
        );

        ApiResponse<Boolean> response = new ApiResponse<>();

        response.setData(this.validateReorder(referenceId, bundleList).getData());

        if(response.getData() == true){

            coreDAO.getBundleMapper().resetDisplayPositionAll();

            for(int i = 0; i < bundleList.size(); i++){

                Bundle listItem = bundleList.get(i);

                Bundle selected = coreDAO.getBundleMapper().getById(listItem.getId());
                selected.setDisplayPosition(i+1);

                logger.info("Reordering bundle: {}",selected);

                int updated = coreDAO.getBundleMapper().reorder(selected);

                if(updated <= 0){
                    throw new ReorderIncompleteException()
                            .set(ApiException.Metadata.ENTITY_NAME, Bundle.class.getSimpleName());
                }

            }

        }

        logger.info("Return from method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(), response);

        return response;

    }
    

    @POST
    @Consumes(MediaType.APPLICATION_FORM_URLENCODED_VALUE)
    @Path("/validate/serviceId")
    public ApiResponse<Boolean> validateServiceId(
            @ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
            @ApiParam(required = false)
            @FormParam("serviceId") Integer serviceId
    ) throws Exception {

        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        "serviceId="+serviceId
                ), ',')
        );

        ApiResponse<Boolean> response = new ApiResponse<>();
        response.setData(true);

        if(serviceId == null){
            throw new IdNotExistedException()
                    .set(ApiException.Metadata.ENTITY_NAME, Service.class.getSimpleName())
                    .set(ApiException.Metadata.ID, serviceId);
        }
        else {

            Service service = coreDAO.getServiceMapper().getById(serviceId);

            if(service == null){
                throw new IdNotExistedException()
                        .set(ApiException.Metadata.ENTITY_NAME, Service.class.getSimpleName())
                        .set(ApiException.Metadata.ID, serviceId);
            }

            if(!service.isEnabled()){
                throw new IdDisabledException()
                        .set(ApiException.Metadata.ENTITY_NAME, Service.class.getSimpleName())
                        .set(ApiException.Metadata.ID, serviceId);
            }


        }

        logger.info("Return from method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(), response);

        return response;

    }
    
    @PUT
    @Consumes(MediaType.APPLICATION_JSON_VALUE)
    @Path("/all/reorder-contentBundle/{bundleId}")
    public ApiResponse<Boolean> reorderContentsInBundle(
    		@ApiParam(required = true)
    		@HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
//    		TODO uncomment and regenerate swagger for front end when stable
//    		@ApiParam(required = true) 
//    		@FormParam("contentsInBundleList") 
    		List<Content> contentsInBundleList,
    		@PathParam("bundleId") Long bundleId,
    		@QueryParam("serviceIds") List<Long> serviceIds,
    		@ApiParam(required = false)
    		@QueryParam("orderByDisplayPosition") Boolean orderByDisplayPosition
    		) throws Exception {
    	
        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                		"bundleId="+bundleId,
                		"serviceIds="+serviceIds,
                		"contentsInBundleList="+contentsInBundleList,
                		contentsInBundleList.toString()
                ), ',')
        );
        
        ApiResponse<Boolean> response = new ApiResponse<>();
        
        // Get the Bundle based on given bundleId
        Bundle selectedBundle = coreDAO.getBundleMapper().getById(bundleId);
        
        contentsInBundleList.stream().filter(h -> h != null).forEach(h -> {

            try {
                Content selected = coreDAO.getContentMapper().getById(h.getId());

                if(selected == null){
                    throw new IdNotExistedException()
                            .set(ApiException.Metadata.ENTITY_NAME, Content.class.getSimpleName())
                            .set(ApiException.Metadata.ID, h.getId());
                }
                
                // Check if all the content's IDs and Bundle ID is valid
                response.setData(selected != null && selectedBundle != null);
                
                // If content and bundle are valid
                if(response.getData() == true) {
                	
                	// Reset the 'display_position' of 'bundle_item' rows based on given bundleId
                	int reset = coreDAO.getBundleItemMapper().resetDisplayPositionAll(bundleId);
                	
                	// Create a new BundleItem object to modify their 'display_positions'
                	BundleItem bundleItemRow = new BundleItem();
                	bundleItemRow.setBundleId(selectedBundle.getId());
                	
            		// Loop through given List<Content>
                	for(int i = 0 ; i < contentsInBundleList.size(); i++) {
                		// Get the Content object one by one
                		Content listItem = contentsInBundleList.get(i);
                        
                    	// If there's a new content added to the list, insert it into "bundle_item" table
                		List<BundleItem> bi = coreDAO.getBundleItemMapper().getByContentIdBundleIdAndServiceId(listItem.getId(), bundleId, serviceIds.size() == 0 ? null : serviceIds, orderByDisplayPosition);
                		if (bi.isEmpty()) {
                			for(Long serviceId : serviceIds) {
                				Service serviceObject = coreDAO.getServiceMapper().getById(serviceId.intValue());
                				bundleItemRow.setContent(listItem);
                    			bundleItemRow.setService(serviceObject);
                    			bundleItemRow.setDefaultItem(true);
                    			List<BundleItem> biList = Arrays.asList(bundleItemRow);
                    			selectedBundle.setBundleItemList(biList);
                    			int inserted = coreDAO.getBundleItemMapper().insertByBundle(selectedBundle);
                			}
                		}
                		
                		bundleItemRow.setContent(listItem);
                		bundleItemRow.setDisplayPosition(i+1L);

                		
                		// Update 'content_albums' table, given the ContentAlbum object with 'content_id', 'album_id' and 'display_position'
                		int updated = coreDAO.getBundleItemMapper().reorder(bundleItemRow);
                		logger.info("Updated: {}", updated);
                		
                		if(updated <= 0) {
                			throw new ReorderIncompleteException()
                			.set(ApiException.Metadata.ENTITY_NAME, Content.class.getSimpleName());
                		}
                	}
                	
                	// Delete ContentAlbum objects that was removed from the album
                	int deletion = coreDAO.getBundleItemMapper().deleteByBundleIdAndNullDisplayPosition(bundleId);
                	logger.info("Removed some contents from bundle, deletion process: {}", deletion);
                }
                
            } catch(Exception e){
                throw new RuntimeException(e);
            }

        });
        

        logger.info("Return from method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(), response);
        
        return response;
    }



    private ApiResponse<Boolean> validateUpdate(String referenceId,
                                                long id,
                                                BundleBeanParam bundleBeanParam
            ) throws Exception {

        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        "id="+id,
                        bundleBeanParam.toString()
                ), ',')
        );

        ApiResponse<Boolean> response = new ApiResponse<>();
        response.setData(true);

        Bundle selected = this.validateId(id);
        
        if(bundleBeanParam.getName() != null){
            this.validateName(referenceId, bundleBeanParam.getName(), id);
        }

        if(bundleBeanParam.getTranslationNames() != null){
            this.validateTranslationNames(referenceId, bundleBeanParam.getTranslationNames());
        }

        if(bundleBeanParam.getContentProviderId() != null){
            this.validateContentProviderId(referenceId, bundleBeanParam.getContentProviderId());
        }

        if(bundleBeanParam.getReleaseDate() != null){
            this.validateReleaseDate(referenceId, bundleBeanParam.getReleaseDate());
        }

        if(bundleBeanParam.getDeactivationDate() != null){
            this.validateDeactivationDate(referenceId, bundleBeanParam.getDeactivationDate());
        }

        if(bundleBeanParam.getDownloadPriceId() != null){
            this.validateDownloadPriceId(referenceId, bundleBeanParam.getDownloadPriceId());
        }

        if(bundleBeanParam.getRenewalPriceId() != null){
            this.validateRenewalPriceId(referenceId, bundleBeanParam.getRenewalPriceId());
        }

        logger.info("Return from method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(), response);

        return response;

    }

    @PUT
    @Consumes(MediaType.APPLICATION_FORM_URLENCODED_VALUE)
    @Path("/{target_id}")
    public ApiResponse<Boolean> update(
            @ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
            @ApiParam(required = true)
            @PathParam("target_id") long target_id,
            @BeanParam BundleBeanParam bundleBeanParam,
            @ApiParam(required = false)
            @FormParam("show") Boolean show
            ) throws Exception {

        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        "target_id="+target_id,
                        bundleBeanParam.toString(),
                        "show="+show
                ), ',')
        );
        
        // TODO: Add "lastModifiedBy" column in the table
        String authUsername = (String)MDC.get("_username");
        logger.debug("authUsername: {}", authUsername);

        ApiResponse<Boolean> response = new ApiResponse<>();
        response.setData(this.validateUpdate(referenceId, target_id, bundleBeanParam).getData());

        if(response.getData() == true){

            Bundle selected = coreDAO.getBundleMapper().getById(target_id);

            if(bundleBeanParam.getName() != null){
                selected.setName(bundleBeanParam.getName());
            }

            if(bundleBeanParam.getDescription() != null) {
            	selected.setDescription(bundleBeanParam.getDescription());	
            }

            if(bundleBeanParam.getRecommended() != null){
                selected.setRecommended(bundleBeanParam.getRecommended());
            }

            if(bundleBeanParam.getContentProviderId() != null){
                ContentProvider contentProvider = new ContentProvider();
                contentProvider.setId(bundleBeanParam.getContentProviderId());
                selected.setContentProvider(contentProvider);
            }

            if(bundleBeanParam.getReleaseDate() != null) {
            	selected.setReleaseDate(DateConverter.convertStringToDateWithDateFormat(bundleBeanParam.getReleaseDate()));
            }
            
            if(bundleBeanParam.getDeactivationDate() != null) {
            	selected.setDeactivationDate(DateConverter.convertStringToDateWithDateFormat(bundleBeanParam.getDeactivationDate()));
            }

            if(bundleBeanParam.getGiftAllowed() != null){
                selected.setGiftAllowed(bundleBeanParam.getGiftAllowed());
            }

            if(bundleBeanParam.getSwapAllowed() != null){
                selected.setSwapAllowed(bundleBeanParam.getSwapAllowed());
            }

            if(bundleBeanParam.getCharged() != null){
                selected.setCharged(bundleBeanParam.getCharged());
            }

            if(bundleBeanParam.getRenewable() != null){
                selected.setRenewable(bundleBeanParam.getRenewable());
            }
            
            if(bundleBeanParam.getRedemptionPoint() != null) {
            	selected.setRedemptionPoint(bundleBeanParam.getRedemptionPoint());
            }

            if(bundleBeanParam.getDownloadPriceId() != null){
                Price downloadPrice = new Price();
                downloadPrice.setId(bundleBeanParam.getDownloadPriceId());
                selected.setDownloadPrice(downloadPrice);
            }

            if(bundleBeanParam.getRenewalPriceId() != null){
                Price renewalPrice = new Price();
                renewalPrice.setId(bundleBeanParam.getRenewalPriceId());
                selected.setRenewalPrice(renewalPrice);
            }

            if (bundleBeanParam.getDayLifecycle() != null) {
            	selected.setDayLifecycle(bundleBeanParam.getDayLifecycle());	
            }
            
            if (bundleBeanParam.getRenewalDayLifecycle() != null) {
            	selected.setRenewalDayLifecycle(bundleBeanParam.getRenewalDayLifecycle());	
            }
            
            if (bundleBeanParam.getDayLifecycleUnit() != null) {
            	selected.setDayLifecycleUnit(bundleBeanParam.getDayLifecycleUnit());	
            }
            
            if (bundleBeanParam.getRenewalDayLifecycleUnit() != null) {
            	selected.setRenewalDayLifecycleUnit(bundleBeanParam.getRenewalDayLifecycleUnit());	
            }

            if(show != null){
                selected.setShow(show);
            }
            
            selected.setLastModifiedBy((String)MDC.get("_username"));

            if(bundleBeanParam.getTranslationNames() != null && !bundleBeanParam.getTranslationNames().isEmpty()){

                List<Translation> translationEditList = TranslationNamesBatchExtractor.extractTranslationNames(bundleBeanParam.getTranslationNames());

                for(Translation tEdit : translationEditList){

                    List<Translation> matched = selected.getTranslationList().stream()
                            .filter(t -> Objects.equals(t.getLanguage().getId(), tEdit.getLanguage().getId()))
                            .collect(Collectors.toList());

                    if(matched != null && !matched.isEmpty()){

                        Translation translationToEdit = matched.get(0);
                        translationToEdit.setName(tEdit.getName());

                    }
                    else {

                        Translation translationToInsert = new Translation();
                        translationToInsert.setLanguage(tEdit.getLanguage());
                        translationToInsert.setName(tEdit.getName());
                        selected.getTranslationList().add(translationToInsert);

                    }

                }

            }

            promptTempFileHandler.saveTempFileAsActualPromptFile(bundleBeanParam.getPromptTempFileIds(),
                    MusicSuiteConstants.BUNDLE_PROMPT_PATH, selected, 0);


            logger.info("Updating bundle: {}",selected);

            int updated = coreDAO.getBundleMapper().update(selected);

            if(updated > 0){

                if(selected.getTranslationList() != null && !selected.getTranslationList().isEmpty()){

                    List<Translation> translationListToInsert = selected.getTranslationList().stream()
                            .filter(t -> t.getId() == null).collect(Collectors.toList());

                    List<Translation> translationListToUpdate = selected.getTranslationList().stream()
                            .filter(t -> t.getId() != null).collect(Collectors.toList());

                    for(Translation t : translationListToUpdate){

                        updated = coreDAO.getBundleTranslationMapper().update(t);

                        if(updated <= 0){
                            throw new DataRelatedNotModifiedException()
                                    .set(ApiException.Metadata.ENTITY_NAME, Translation.class.getSimpleName());
                        }

                    }

                    if(translationListToInsert != null && !translationListToInsert.isEmpty()){

                        selected.setTranslationList(translationListToInsert);

                        updated = coreDAO.getBundleTranslationMapper().insertByBundle(selected);

                        if(updated <= 0){
                            throw new DataRelatedNotModifiedException()
                                    .set(ApiException.Metadata.ENTITY_NAME, Translation.class.getSimpleName());
                        }

                    }


                }

            }

            if(MusicSuiteConstants.BUNDLE_AUTO_APPROVAL){

                logger.info("Approving bundle: {}",selected);

                updated = coreDAO.getBundleMapper().approve(selected);

                if(updated <= 0){
                    throw new DataNotAutoApprovedException()
                            .set(ApiException.Metadata.ENTITY_NAME, Bundle.class.getSimpleName());
                }


            }

            response.setData((updated > 0));

        }

        logger.info("Return from method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(), response);

        return response;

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
                        "id="+id,
                        commentBeanParam.toString()
                ), ',')
        );

        ApiResponse<Boolean> response = new ApiResponse<>();
        response.setData(false);

        Bundle selected = this.validateId(id);
        selected.setReviewedBy((String)MDC.get("_username"));
        selected.setComment(commentBeanParam.getComment());
        selected.setApprovedBy((String)MDC.get("_username"));
        selected.setShow(true);

        logger.info("Approving bundle: {}",selected);

        int updated = coreDAO.getBundleMapper().approve(selected);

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

        Bundle selected = this.validateId(id);
        selected.setReviewedBy((String)MDC.get("_username"));
        selected.setComment(commentBeanParam.getComment());

        logger.info("Rejecting bundle: {}",selected);

        int updated = coreDAO.getBundleMapper().reject(selected);

        response.setData(updated > 0);

        logger.info("Return from method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(), response);

        return response;

    }
    
    @PUT
    @Path("/{"+MusicSuiteConstants.ID+"}/off-shelf")
    @ApiOperation("Remove a bundle from public download. However subscriber who have these songs in the collection can still use the bundle.")
    public ApiResponse<Boolean> offShelf(
            @ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
            @ApiParam(required = true, value = "bundle ID to be off-shelf")
            @PathParam(MusicSuiteConstants.ID) Long id
    ) throws Exception {
        logger.info("Start method: {}. {}",
	        new Object(){}.getClass().getEnclosingMethod().getName(),
	        StringUtils.join(Arrays.asList(
	                "id="+id
	        ), ',')
        );

        ApiResponse<Boolean> response = new ApiResponse<>();
        response.setData(false);
        
        String username = (String)MDC.get("_username");
        
        if(coreDAO.getBundleMapper().getById(id) == null ) {
	       	 throw new IdNotExistedException()
	            .set(ApiException.Metadata.VALUE, id);
       }

        int updated = coreDAO.getBundleMapper().offShelf(id, username);

        response.setData(updated > 0);

        logger.info("Return from method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(), response);

        return response;

    }


    @POST
    @Consumes(MediaType.APPLICATION_FORM_URLENCODED_VALUE)
    @Path("/{"+MusicSuiteConstants.ID+"}/item/validate/contentId")
    public ApiResponse<Boolean> validateItemContentId(
            @ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.ID) long id,
            @ApiParam(required = false)
            @FormParam("contentId") Long contentId
    ) throws Exception {

        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        "id="+id,
                        "contentId="+contentId
                ), ',')
        );

        ApiResponse<Boolean> response = new ApiResponse<>();
        response.setData(true);

        Bundle selected = this.validateId(id);

        if(contentId == null){
            throw new IdNotExistedException()
                    .set(ApiException.Metadata.ENTITY_NAME, Content.class.getSimpleName())
                    .set(ApiException.Metadata.ID, contentId);
        }
        else {

            Content content = coreDAO.getContentMapper().getById(contentId);

            if(content == null){
                throw new IdNotExistedException()
                        .set(ApiException.Metadata.ENTITY_NAME, Content.class.getSimpleName())
                        .set(ApiException.Metadata.ID, contentId);
            }

            if(Objects.equals(content.getContentProvider().getId(), selected.getContentProvider().getId())){
                throw new UnrelatedContentProviderException()
                        .set(ApiException.Metadata.ENTITY_NAME, Content.class.getSimpleName())
                        .set(ApiException.Metadata.RELATED_ID, selected.getContentProvider().getId());
            }

        }

        logger.info("Return from method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(), response);

        return response;

    }


    @POST
    @Consumes(MediaType.APPLICATION_FORM_URLENCODED_VALUE)
    @Path("/{"+MusicSuiteConstants.ID+"}/item/validate/serviceCode")
    public ApiResponse<Boolean> validateItemServiceCode(
            @ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.ID) long id,
            @ApiParam(required = false)
            @FormParam("serviceCode") String serviceCode
    ) throws Exception {

        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        "id="+id,
                        "serviceCode="+serviceCode
                ), ',')
        );

        ApiResponse<Boolean> response = new ApiResponse<>();
        response.setData(true);

        this.validateId(id);

        if(serviceCode == null || serviceCode.isEmpty()){
            throw new CodeNotExistedException()
                    .set(ApiException.Metadata.ENTITY_NAME, Service.class.getSimpleName())
                    .set(ApiException.Metadata.CODE, serviceCode);
        }
        else {

            Service service = MusicSuiteConstants.SERVICE_MAP.get(serviceCode);

            if(service == null){
                throw new CodeNotExistedException()
                        .set(ApiException.Metadata.ENTITY_NAME, Service.class.getSimpleName())
                        .set(ApiException.Metadata.CODE, serviceCode);
            }

        }

        logger.info("Return from method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(), response);

        return response;

    }


    private ApiResponse<Boolean> validateInsertItem(String referenceId,
                                                    long id,
                                                    BundleItemBeanParam bundleItemBeanParam,
                                                    Boolean defaultItem
    ) throws Exception {

        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        "id="+id,
                        bundleItemBeanParam.toString(),
                        "defaultItem="+defaultItem
                ), ',')
        );

        ApiResponse<Boolean> response = new ApiResponse<>();
        response.setData(true);

        Bundle selected = this.validateId(id);
        this.validateItemContentId(referenceId, id, bundleItemBeanParam.getContentId());
        this.validateItemServiceCode(referenceId, id, bundleItemBeanParam.getServiceCode());

        Content content = coreDAO.getContentMapper().getById(bundleItemBeanParam.getContentId());
        Service service = MusicSuiteConstants.SERVICE_MAP.get(bundleItemBeanParam.getServiceCode());

        if(!content.getContentServiceList().stream().map(cs -> cs.getService().getId())
                .collect(Collectors.toList()).contains(service.getId())){
            throw new UnrelatedServiceException()
                    .set(ApiException.Metadata.ENTITY_NAME, Content.class.getSimpleName())
                    .set(ApiException.Metadata.ID, bundleItemBeanParam.getContentId())
                    .set(ApiException.Metadata.CODE, bundleItemBeanParam.getServiceCode());
        }


        List<BundleItem> bundleItemList = selected.getBundleItemList();

        if(!bundleItemList.stream().filter(bi -> Objects.equals(bi.getContent().getId(), content.getId()))
                .filter(bi -> bi.getService().getId() == service.getId()).collect(Collectors.toList())
                .isEmpty()){

            throw new BundleItemContentServiceExistedException()
                    .set(ApiException.Metadata.ID, id)
                    .set(ApiException.Metadata.RELATED_ID, content.getId())
                    .set(ApiException.Metadata.CODE, service.getCode());

        }

        logger.info("Return from method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(), response);

        return response;

    }


    @POST
    @Consumes(MediaType.APPLICATION_FORM_URLENCODED_VALUE)
    @Path("/{"+MusicSuiteConstants.ID+"}/item")
    public ApiResponse<Boolean> insertItem(
            @ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.ID) long id,
            @BeanParam BundleItemBeanParam bundleItemBeanParam,
            @ApiParam(required = false)
            @FormParam("defaultItem") Boolean defaultItem
    ) throws Exception {

        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        "id="+id,
                        bundleItemBeanParam.toString(),
                        "defaultItem="+defaultItem
                ), ',')
        );

        ApiResponse<Boolean> response = new ApiResponse<>();
        response.setData(this.validateInsertItem(referenceId, id, bundleItemBeanParam, defaultItem).getData());

        if(response.getData() == true){

            Bundle selected = coreDAO.getBundleMapper().getById(id);

            BundleItem bundleItem = new BundleItem();

            Content content = new Content();
            content.setId(bundleItemBeanParam.getContentId());
            bundleItem.setContent(content);

            Service service = MusicSuiteConstants.SERVICE_MAP.get(bundleItemBeanParam.getServiceCode());
            bundleItem.setService(service);

            if(defaultItem != null){
                bundleItem.setDefaultItem(defaultItem);
            }

            selected.setBundleItemList(new ArrayList<>(Arrays.asList(bundleItem)));

            logger.info("Inserting bundle item: {}, for bundle: {}", bundleItem, selected);

            int inserted = coreDAO.getBundleItemMapper().insertByBundle(selected);

            response.setData((inserted > 0));

        }

        logger.info("Return from method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(), response);

        return response;

    }

    private boolean validateItemId(long id, Long itemId) throws Exception {

        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        "id="+id,
                        "itemId="+itemId
                ), ',')
        );

        boolean isValid = true;

        Bundle bundle = this.validateId(id);
        boolean matched = bundle.getBundleItemList().stream().anyMatch(bi -> itemId.equals(bi.getId()));
        
        if(matched == false){
            throw new IdNotExistedException()
                    .set(ApiException.Metadata.ENTITY_NAME, BundleItem.class.getSimpleName())
                    .set(ApiException.Metadata.ID, itemId);
        }

        logger.info("Return from method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                isValid);

        return isValid;

    }


    private ApiResponse<Boolean> validateUpdateItem(String referenceId,
                                                    long id,
                                                    long itemId,
                                                    Boolean defaultItem
    ) throws Exception {

        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        "id="+id,
                        "itemId="+itemId,
                        "defaultItem="+defaultItem
                ), ',')
        );

        ApiResponse<Boolean> response = new ApiResponse<>();
        response.setData(true);

        this.validateId(id);
        this.validateItemId(id, itemId);


        logger.info("Return from method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(), response);

        return response;

    }


    @PUT
    @Consumes(MediaType.APPLICATION_FORM_URLENCODED_VALUE)
    @Path("/{"+MusicSuiteConstants.ID+"}/item/{itemId}")
    public ApiResponse<Boolean> updateItem(
            @ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.ID) long id,
            @ApiParam(required = true)
            @PathParam("itemId") long itemId,
            @ApiParam(required = false)
            @FormParam("contentId") Long contentId,
            @ApiParam(required = false)
            @FormParam("serviceCode") String serviceCode,
            @ApiParam(required = false)
            @FormParam("defaultItem") Boolean defaultItem,
            @ApiParam(required = false)
            @FormParam("displayPosition") Long displayPosition
    ) throws Exception {

        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        "id="+id,
                        "itemId="+itemId,
                        "contentId="+contentId,
                        "serviceCode="+serviceCode,
                        "defaultItem="+defaultItem,
                        "displayPosition="+displayPosition
                ), ',')
        );

        ApiResponse<Boolean> response = new ApiResponse<>();
        response.setData(this.validateUpdateItem(referenceId, id, itemId, defaultItem).getData());

        if(response.getData() == true){

            Bundle bundle = coreDAO.getBundleMapper().getById(id);

            BundleItem selected = bundle.getBundleItemList().stream()
                    .filter(bi -> bi.getId() == itemId)
                    .collect(Collectors.toList()).get(0);
            
            
            if(contentId != null) {
            	this.validateItemContentId(referenceId, id, contentId);
            	Content content = coreDAO.getContentMapper().getById(contentId);
            	selected.setContent(content);
            }
            
            if(serviceCode != null) {
            	this.validateItemServiceCode(referenceId, id, serviceCode);
            	Service service = MusicSuiteConstants.SERVICE_MAP.get(serviceCode);
            	selected.setService(service);
            }
            
            if(defaultItem != null){
                selected.setDefaultItem(defaultItem);
            }
            
            if(displayPosition != null) {
            	selected.setDisplayPosition(displayPosition);
            }

            logger.info("Updating bundle item with id: "+itemId+", of bundle with id: "+selected.getId());

            int updated = coreDAO.getBundleItemMapper().update(selected);

            response.setData((updated > 0));

        }

        logger.info("Return from method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(), response);

        return response;

    }


    @POST
    @Consumes(MediaType.APPLICATION_FORM_URLENCODED_VALUE)
    @Path("/{"+MusicSuiteConstants.ID+"}/translation/validate/name")
    public ApiResponse<Boolean> validateTranslationName(
            @ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.ID) long id,
            @ApiParam(required = false)
            @FormParam("name") String name
    ) throws Exception {

        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        "id="+id,
                        "name="+name
                ), ',')
        );

        ApiResponse<Boolean> response = new ApiResponse<>();
        response.setData(true);

        this.validateId(id);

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
    @Path("/{"+MusicSuiteConstants.ID+"}/translation/validate/languageId")
    public ApiResponse<Boolean> validateTranslationLanguageId(
            @ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.ID) long id,
            @ApiParam(required = false)
            @FormParam("languageId") Long languageId
    ) throws Exception {

        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        "id="+id,
                        "languageId="+languageId
                ), ',')
        );

        ApiResponse<Boolean> response = new ApiResponse<>();
        response.setData(true);

        Bundle selected = this.validateId(id);

        if(languageId == null){
            throw new IdNotExistedException()
                    .set(ApiException.Metadata.ENTITY_NAME, Language.class.getSimpleName())
                    .set(ApiException.Metadata.ID, languageId);
        }
        else {

            Language language = coreDAO.getLanguageMapper().getById(languageId);

            if(language == null){
                throw new IdNotExistedException()
                        .set(ApiException.Metadata.ENTITY_NAME, Language.class.getSimpleName())
                        .set(ApiException.Metadata.ID, languageId);
            }

            if(Objects.equals(language.getId(), MusicSuiteConstants.DEFAULT_LANGUAGE.getId())){
                throw new TranslationDefaultLanguageException()
                        .set(ApiException.Metadata.ID, language.getId());
            }

            List<Translation> translationList = selected.getTranslationList().stream()
                    .filter(n -> Objects.equals(n.getLanguage().getId(), language.getId()))
                    .collect(Collectors.toList());

            if(translationList != null && !translationList.isEmpty()){

                Translation matched = translationList.get(0);

                if(matched.getId() != null){
                    throw new TranslationLanguageExistedException()
                            .set(ApiException.Metadata.ID, language.getId());
                }

            }

        }

        logger.info("Return from method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(), response);

        return response;

    }



    @POST
    @Consumes(MediaType.MULTIPART_FORM_DATA_VALUE)
    @Path("/{"+MusicSuiteConstants.ID+"}/translation/validate/promptFile")
    public ApiResponse<Boolean> validateTranslationPromptFile(
            @ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.ID) long id,
            @BeanParam PromptBeanParam promptBeanParam
    ) throws Exception {

        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        "id="+id,
                        promptBeanParam.toString()
                ), ',')
        );

        ApiResponse<Boolean> response = new ApiResponse<>();
        response.setData(true);

        this.validateId(id);

        if(promptBeanParam.getPromptFileContentDisposition() != null){

            String fileType = FileTypeExtractor.extractFileTypeFromContentDisposition(promptBeanParam.getPromptFileContentDisposition());

            FileTypeValidator.validatePromptFile(fileType);

        }

        logger.info("Return from method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(), response);

        return response;

    }



    private ApiResponse<Boolean> validateInsertTranslation(String referenceId,
                                                           long id,
                                                           TranslationBeanParam translationBeanParam,
                                                           PromptBeanParam promptBeanParam
    ) throws Exception {

        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        "id="+id,
                        translationBeanParam.toString(),
                        promptBeanParam.toString()
                ), ',')
        );

        ApiResponse<Boolean> response = new ApiResponse<>();
        response.setData(true);

        //NOTE: this portion may ended up going back and forth to query bundle from db
        this.validateId(id);
        this.validateTranslationLanguageId(referenceId, id, translationBeanParam.getLanguageId());
        this.validateTranslationName(referenceId, id, translationBeanParam.getName());
        this.validateTranslationPromptFile(referenceId, id, promptBeanParam);

        logger.info("Return from method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(), response);

        return response;

    }



    @POST
    @Consumes(MediaType.MULTIPART_FORM_DATA_VALUE)
    @Path("/{"+MusicSuiteConstants.ID+"}/translation")
    public ApiResponse<Boolean> insertTranslation(
            @ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.ID) long id,
            @BeanParam TranslationBeanParam translationBeanParam,
            @BeanParam PromptBeanParam promptBeanParam
    ) throws Exception {

        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        "id="+id,
                        translationBeanParam.toString(),
                        promptBeanParam.toString()
                ), ',')
        );

        ApiResponse<Boolean> response = new ApiResponse<>();
        response.setData(this.validateInsertTranslation(referenceId, id, translationBeanParam, promptBeanParam).getData());

        if(response.getData() == true){

            Bundle selected = coreDAO.getBundleMapper().getById(id);

            Translation translation = new Translation();

            Language language = coreDAO.getLanguageMapper().getById(translationBeanParam.getLanguageId());
            translation.setLanguage(language);

            translation.setName(translationBeanParam.getName());

            if(promptBeanParam.getPromptFileContentDisposition() != null){
                String promptFileName = this.getFullPromptPath(selected, language, promptBeanParam.getPromptFileContentDisposition());
                translation.getPrompt().setPromptFile(promptFileName);
            }

            selected.setTranslationList(new ArrayList<>(Arrays.asList(translation)));

            if(promptBeanParam.getPromptFileInputStream() != null){
                FileUploader.uploadFile(translation.getPromptFile(), promptBeanParam.getPromptFileInputStream());
            }

            logger.info("Inserting translation: {}, for bundle: {}",translation, selected);

            int inserted = coreDAO.getBundleTranslationMapper().insertByBundle(selected);

            response.setData((inserted > 0));

        }

        logger.info("Return from method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(), response);

        return response;

    }


    private boolean validateTranslationId(long id, long translationId) throws Exception {

        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        "id="+id,
                        "translationId="+translationId
                ), ',')
        );

        boolean isValid = true;

        Bundle selected = this.validateId(id);

        List<Translation> matched = selected.getTranslationList().stream().filter(t -> t.getId() == translationId).collect(Collectors.toList());

        if(matched == null || matched.isEmpty()){
            throw new IdNotExistedException()
                    .set(ApiException.Metadata.ENTITY_NAME, Translation.class.getSimpleName())
                    .set(ApiException.Metadata.ID, translationId);
        }

        logger.info("Return from method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                isValid);

        return isValid;

    }


    @GET
    @Path("/{"+MusicSuiteConstants.ID+"}/translation/{translationId}/promptFile")
    public ApiResponse<ApiRawFileHolder> getTranslationPromptFile(
            @ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.ID) long id,
            @ApiParam(required = true)
            @PathParam("translationId") long translationId
    ) throws Exception {

        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        "id="+id,
                        "translationId="+translationId
                ), ',')
        );

        ApiResponse<ApiRawFileHolder> response = new ApiResponse<>();

        this.validateId(id);
        this.validateTranslationId(id, translationId);

        Bundle artist = coreDAO.getBundleMapper().getById(id);

        Translation selected = artist.getTranslationList().stream()
                .filter(t -> t.getId() == translationId)
                .collect(Collectors.toList()).get(0);

        String actualFileName = FileNameResolver.resolveFileName(selected.getPromptFile());

        File actualFile = new File(actualFileName);

        if(!actualFile.exists()){
            throw new FileMissingException().set(ApiException.Metadata.FILE_NAME, selected.getPromptFile());
        }

        InputStream promptFileInputStream = new FileInputStream(actualFile);

        ApiRawFileHolder apiRawFileHolder = new ApiRawFileHolder();

        apiRawFileHolder.setContentType(URLConnection.guessContentTypeFromName(selected.getPromptFile()));
        apiRawFileHolder.setByteStream(IOUtils.toByteArray(promptFileInputStream));

        IOUtils.closeQuietly(promptFileInputStream);

        response.setData(apiRawFileHolder);

        return response;

    }

    private ApiResponse<Boolean> validateUpdateTranslation(String referenceId,
                                                           long id,
                                                           long translationId,
                                                           String name,
                                                           PromptBeanParam promptBeanParam
    ) throws Exception {

        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        "id="+id,
                        "translationId="+translationId,
                        "name="+name,
                        promptBeanParam.toString()
                ), ',')
        );

        ApiResponse<Boolean> response = new ApiResponse<>();
        response.setData(true);

        //NOTE: this portion may ended up going back and forth to query artist from db
        this.validateId(id);
        this.validateTranslationId(id, translationId);
        this.validateTranslationName(referenceId, id, name);
        this.validateTranslationPromptFile(referenceId, id, promptBeanParam);

        logger.info("Return from method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(), response);

        return response;

    }


    @PUT
    @Consumes(MediaType.MULTIPART_FORM_DATA_VALUE)
    @Path("/{"+MusicSuiteConstants.ID+"}/translation/{translationId}")
    public ApiResponse<Boolean> updateTranslation(
            @ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.ID) long id,
            @ApiParam(required = true)
            @PathParam("translationId") long translationId,
            @ApiParam(required = false) @FormDataParam("name") String name,
            @BeanParam PromptBeanParam promptBeanParam
    ) throws Exception {

        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        "id="+id,
                        "translationId="+translationId,
                        "name="+name,
                        promptBeanParam.toString()
                ), ',')
        );

        ApiResponse<Boolean> response = new ApiResponse<>();
        response.setData(this.validateUpdateTranslation(referenceId, id, translationId, name, promptBeanParam).getData());

        if(response.getData() == true){

            Bundle bundle = coreDAO.getBundleMapper().getById(id);

            Translation selected = bundle.getTranslationList().stream()
                    .filter(t -> t.getId() == translationId)
                    .collect(Collectors.toList()).get(0);

            selected.setName(name);

            if(promptBeanParam.getPromptFileContentDisposition() != null){

                String promptFileName = this.getFullPromptPath(bundle, selected.getLanguage(), promptBeanParam.getPromptFileContentDisposition());
                selected.getPrompt().setPromptFile(promptFileName);
            }

            if(promptBeanParam.getPromptFileInputStream() != null){
                FileUploader.uploadFile(selected.getPromptFile(), promptBeanParam.getPromptFileInputStream());
            }

            logger.info("Updating bundle translation with id: "+translationId+", of bundle with id: "+selected.getId());

            int updated = coreDAO.getBundleTranslationMapper().update(selected);

            response.setData((updated > 0));

        }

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

        Bundle selected = coreDAO.getBundleMapper().getById(id);

        if(selected != null){

            List<Advertisement> linkedAdvertisementList = coreDAO.getAdvertisementMapper().getByLinkedBundleId(selected.getId(), null, null);
            List<DownloadedBundle> downloadedBundleList = profileDAO.getDownloadedBundleMapper().getByBundleId(selected.getId());
            List<DownloadedContent> downloadedContentList = profileDAO.getDownloadedContentMapper().getByBundleId(selected.getId());

            if((linkedAdvertisementList == null || linkedAdvertisementList.isEmpty())
                    && (downloadedBundleList == null || downloadedBundleList.isEmpty())
                    && (downloadedContentList == null || downloadedContentList.isEmpty())){

                logger.info("Deleting all bundle item for bundle with id: "+selected.getId());

                coreDAO.getBundleItemMapper().deleteByBundleId(selected.getId());

                logger.info("Deleting all translation for bundle with id: "+selected.getId());

                coreDAO.getBundleTranslationMapper().deleteByBundleId(selected.getId());

                logger.info("Deleting bundle with id: "+selected.getId());

                int deleted = coreDAO.getBundleMapper().deleteById(selected.getId());

                response.setData(deleted > 0);

            }

        }
        else {
    		throw new IdDeleteException()
            .set(ApiException.Metadata.ENTITY_NAME, Bundle.class.getSimpleName())
            .set(ApiException.Metadata.ID, id);
        }

        logger.info("Return from method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(), response);

        return response;

    }


    @DELETE
    @Path("/{"+MusicSuiteConstants.ID+"}/translation/{translationId}")
    public ApiResponse<Boolean> deleteTranslationById(
            @ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.ID) long id,
            @ApiParam(required = true)
            @PathParam("translationId") long translationId
    ) throws Exception {

        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        "id="+id,
                        "translationId="+translationId
                ), ',')
        );

        ApiResponse<Boolean> response = new ApiResponse<>();
        response.setData(false);

        Bundle selected = coreDAO.getBundleMapper().getById(id);

        if(selected != null){

            if(selected.getTranslationList().stream()
                    .map(t -> t.getId()).collect(Collectors.toList())
                    .contains(translationId)){

                logger.info("Deleting translation with id: "+translationId+", of bundle with id: "+selected.getId());

                int deleted = coreDAO.getBundleTranslationMapper().deleteById(translationId);

//                if(deleted != 1) {
//            		throw new IdDeleteException()
//                    .set(ApiException.Metadata.ENTITY_NAME, BundleTranslations.class.getSimpleName())
//                    .set(ApiException.Metadata.ID, id);
//            	}
                
                response.setData(deleted > 0);

            }

        }
        else {
    		throw new IdDeleteException()
            .set(ApiException.Metadata.ENTITY_NAME, Bundle.class.getSimpleName())
            .set(ApiException.Metadata.ID, id);
        }

        logger.info("Return from method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(), response);

        return response;

    }

    @DELETE
    @Path("/{"+MusicSuiteConstants.ID+"}/item/{itemId}")
    public ApiResponse<Boolean> deleteItemById(
            @ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.ID) long id,
            @ApiParam(required = true)
            @PathParam("itemId") long itemId
    ) throws Exception {

        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        "id="+id,
                        "itemId="+itemId
                ), ',')
        );

        ApiResponse<Boolean> response = new ApiResponse<>();
        response.setData(false);

        Bundle bundle = coreDAO.getBundleMapper().getById(id);

        if(bundle != null){

            List<BundleItem> matched = bundle.getBundleItemList().stream().filter(bi -> bi.getId() == itemId).collect(Collectors.toList());

            if(matched != null && !matched.isEmpty()){

                BundleItem selected = matched.get(0);

                List<Advertisement> linkedAdvertisementList = coreDAO.getAdvertisementMapper().getByLinkedBundleIdAndLinkedContentId(bundle.getId(), selected.getContent().getId(), null, null);
                List<DownloadedContent> downloadedContentList = profileDAO.getDownloadedContentMapper().getByContentIdBundleIdServiceId(selected.getContent().getId(), bundle.getId(), selected.getService().getId());

                if((linkedAdvertisementList == null || linkedAdvertisementList.isEmpty())
                        && (downloadedContentList == null || downloadedContentList.isEmpty())){

                    logger.info("Deleting bundle item with id: "+itemId+", of bundle with id: "+selected.getId());

                    int deleted = coreDAO.getBundleItemMapper().deleteById(itemId);
                    
                    response.setData(deleted > 0);

                }

            }
            else {
        		throw new IdDeleteException()
                .set(ApiException.Metadata.ENTITY_NAME, BundleItem.class.getSimpleName())
                .set(ApiException.Metadata.ID, itemId);
            }

        }
        else {
    		throw new IdDeleteException()
            .set(ApiException.Metadata.ENTITY_NAME, Bundle.class.getSimpleName())
            .set(ApiException.Metadata.ID, id);
        }

        logger.info("Return from method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(), response);

        return response;

    }
    
    
    @GET
    @Path("/count/distinct/approvalStatus")
    public ApiResponse<List<ApiCountWithCriteria>> countDistinctApprovalStatus(
            @ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId
    ) throws Exception {
    	
    	 ApiResponse<List<ApiCountWithCriteria>> response = new ApiResponse<>();

         List<ApiCountWithCriteria> listCountWithCriteria = new ArrayList<>();
         
         Integer cpId = cpIdHttpServletAttributeExtractor.retrieveCpIdFromHttpServlet();

         ApiCountWithCriteria countAll = new ApiCountWithCriteria();
         countAll.setCriteriaName("approvalStatus");
         countAll.setCriteriaValue("ALL");
         countAll.setCriteriaDescription("All");
         countAll.setTotalRecords(coreDAO.getBundleMapper().countAll(cpId));
         listCountWithCriteria.add(countAll);

         ApiCountWithCriteria countPending = new ApiCountWithCriteria();
         countPending.setCriteriaName("approvalStatus");
         countPending.setCriteriaValue(String.valueOf(ApprovalStatus.PENDING));
         countPending.setCriteriaDescription(ApprovalStatus.PENDING.getDescription());
         countPending.setTotalRecords(coreDAO.getBundleMapper().countFiltered(ApprovalStatus.PENDING, null, null, null, cpId));
         listCountWithCriteria.add(countPending);

         ApiCountWithCriteria countApproved = new ApiCountWithCriteria();
         countApproved.setCriteriaName("approvalStatus");
         countApproved.setCriteriaValue(String.valueOf(ApprovalStatus.APPROVED));
         countApproved.setCriteriaDescription(ApprovalStatus.APPROVED.getDescription());
         countApproved.setTotalRecords(coreDAO.getBundleMapper().countFiltered(ApprovalStatus.APPROVED, null, null, null, cpId));
         listCountWithCriteria.add(countApproved);

         ApiCountWithCriteria countRejected = new ApiCountWithCriteria();
         countRejected.setCriteriaName("approvalStatus");
         countRejected.setCriteriaValue(String.valueOf(ApprovalStatus.REJECTED));
         countRejected.setCriteriaDescription(ApprovalStatus.REJECTED.getDescription());
         countRejected.setTotalRecords(coreDAO.getBundleMapper().countFiltered(ApprovalStatus.REJECTED, null, null, null, cpId));
         listCountWithCriteria.add(countRejected);

         response.setData(listCountWithCriteria);

         return response;
    }
    
    
    @GET
    @Path("/filter")
    public ApiResponse<ApiPagination<Bundle>> getFiltered(
            @ApiParam(required = true, value="ID for tracing and troubleshooting purpose")
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
            @BeanParam PaginationBeanParam paginationBeanParam,
            @ApiParam(required = false, value = "Filter by approval status: 0 - Waiting for approval, 1 - Approved, 2 - Rejected , 4 - Approved and edited")
            @QueryParam("approvalStatus") String approvalStatus,
            @ApiParam(required = false, value = "keyword to search id / name")
            @QueryParam("keyword") String keyword,
            @ApiParam(required = false, defaultValue = "false", value = "if true will only show published bundle.")
            @QueryParam("publishedOnly") @DefaultValue(value="false") boolean publishedOnly,
            @ApiParam(required = false)
            @QueryParam("bundleIdsToExclude") List<Long> bundleIdsToExclude
    ) throws Exception {
    	
		 logger.info("Start method: {}. {}",
	                new Object(){}.getClass().getEnclosingMethod().getName(),
	                StringUtils.join(Arrays.asList(
	                        paginationBeanParam.toString(),
	                        "approvalStatus="+approvalStatus,
	                        "keyword="+keyword,
	                        "publishedOnly="+publishedOnly,
	                        "bundleIdsToExclude="+bundleIdsToExclude
	                ), ','));
		 
        String res = bundleIdsToExclude.stream()
        		.map(Object::toString)
        		.collect(Collectors.joining(","));
        
		 return this.getFilteredByExcludedIds(
				 referenceId, 
				 paginationBeanParam, 
				 approvalStatus, 
				 keyword,
				 publishedOnly, 
				 bundleIdsToExclude.size() > 0 ? res : null
				 );
    }
    
    
    @POST
    @Path("/filter-by-excluded-ids")
    public ApiResponse<ApiPagination<Bundle>> getFilteredByExcludedIds(
            @ApiParam(required = true, value="ID for tracing and troubleshooting purpose")
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
            @BeanParam PaginationBeanParam paginationBeanParam,
            @ApiParam(required = false, value = "Filter by approval status: 0 - Waiting for approval, 1 - Approved, 2 - Rejected , 4 - Approved and edited")
            @QueryParam("approvalStatus") String approvalStatus,
            @ApiParam(required = false, value = "keyword to search id / name")
            @QueryParam("keyword") String keyword,
            @ApiParam(required = false, defaultValue = "false", value = "if true will only show published bundle.")
            @QueryParam("publishedOnly") @DefaultValue(value="false") boolean publishedOnly,
            @ApiParam(required = false)
            @FormParam("bundleIdsToExclude") String bundleIdsToExclude
    ) throws Exception {
    	
		 logger.info("Start method: {}. {}",
	                new Object(){}.getClass().getEnclosingMethod().getName(),
	                StringUtils.join(Arrays.asList(
	                        paginationBeanParam.toString(),
	                        "approvalStatus="+approvalStatus,
	                        "keyword="+keyword,
	                        "publishedOnly="+publishedOnly,
	                        "bundleIdsToExclude="+bundleIdsToExclude
	                ), ','));
    	
    	ApiResponse<ApiPagination<Bundle>> response = new ApiResponse<ApiPagination<Bundle>>(); 
    	ApprovalStatus actualApprovalStatus = ApprovalStatus.getEnumFromString(approvalStatus);
		 
        if(keyword==null || keyword.isEmpty()) {
        	keyword = null;
        }
        
        List<Long> bundleIdsToExcludeArr = new ArrayList<Long>();
        if (bundleIdsToExclude == null || bundleIdsToExclude.isEmpty()) {
        	bundleIdsToExclude = null;
        	bundleIdsToExcludeArr = null;
        } else {
        	for (String id: bundleIdsToExclude.split(",")) {
        		bundleIdsToExcludeArr.add(Long.valueOf(id));
        	}
        }
        
        Integer cpId = cpIdHttpServletAttributeExtractor.retrieveCpIdFromHttpServlet();

        ApiPagination<Bundle> pagination = new ApiPagination<>();
        pagination.setPageNumber(paginationBeanParam.getPageNumber() == null ? 1 : paginationBeanParam.getPageNumber());
        pagination.setTotalRecords(coreDAO.getBundleMapper().countFiltered(actualApprovalStatus, keyword, publishedOnly, bundleIdsToExcludeArr, cpId));
        pagination.setPageSize(paginationBeanParam.getPageSize() == null ? pagination.getTotalRecords() : paginationBeanParam.getPageSize());
        pagination.setTotalPages(pagination.getPageSize() == null ? 1 : (int)Math.ceil(pagination.getTotalRecords() / (double) pagination.getPageSize()));

        List<Bundle> bundleList = coreDAO.getBundleMapper().getFiltered(actualApprovalStatus, keyword, publishedOnly, bundleIdsToExcludeArr, cpId, paginationBeanParam.getLimit(), paginationBeanParam.getOffset());

        pagination.setList(bundleList.stream().map(c -> {

            try {
                return bundleResponseBuilder.build(c);
            }
            catch (Exception e){
                throw new RuntimeException(e);
            }

        }).collect(Collectors.toList()));

        response.setData(pagination);

        return response;
    }


    @GET
    @Path("/list/{curatedListId}")
    @ApiOperation("List of bundles by curated_list ID")
    public ApiResponse<ApiPagination<Bundle>> getByCuratedListId(
    		@ApiParam(required=true)
    		@HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
    		@ApiParam(required=true)
    		@PathParam("curatedListId") long curatedListId,
    		@BeanParam PaginationBeanParam paginationBeanParam) throws Exception {
    	
        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        "curatedListId="+curatedListId,
                        paginationBeanParam.toString()
                ), ',')
        );
        
        ApiResponse<ApiPagination<Bundle>> response = new ApiResponse<>();
        
        ApiPagination<Bundle> pagination = new ApiPagination<>();
        pagination.setPageNumber(paginationBeanParam.getPageNumber() == null ? 1 : paginationBeanParam.getPageNumber());
        pagination.setTotalRecords(coreDAO.getBundleMapper().countGetByCuratedListId(curatedListId));
        pagination.setPageSize(paginationBeanParam.getPageSize() == null ? pagination.getTotalRecords() : paginationBeanParam.getPageSize());
        pagination.setTotalPages(pagination.getPageSize() == null ? 1 : (int)Math.ceil(pagination.getTotalRecords() / (double) pagination.getPageSize()));
        
        List<Bundle> bundleList = coreDAO.getBundleMapper().getByCuratedListId(curatedListId, paginationBeanParam.getLimit(), paginationBeanParam.getOffset());
        
        pagination.setList(bundleList.stream().map(c -> {

            try {
                return bundleResponseBuilder.build(c);
            }
            catch (Exception e){
                throw new RuntimeException(e);
            }

        }).collect(Collectors.toList()));
        
        response.setData(pagination);
        return response;
    }
    

    private Boolean validateInsertPicture(
    		String referenceId,
    		long id,
            PictureBeanParam pictureBeanParam
    ) throws Exception {

        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        "id="+id,
                        pictureBeanParam.toString()
                ), ',')
        );
        
        Boolean response = true;

        this.validateId(id);

        String fileType = FileTypeExtractor.extractFileTypeFromContentDisposition(pictureBeanParam.getPictureFileContentDisposition());

        FileTypeValidator.validatePictureType(fileType);

        //read input stream to temp output stream
        //create new temp input stream using temp output stream for validation
        //create new temp input stream put back to bean param, for insertion purposes later

        ByteArrayOutputStream tempPictureFileOutputStream = new ByteArrayOutputStream();
        IOUtils.copy(pictureBeanParam.getPictureFileInputStream(), tempPictureFileOutputStream);

        BufferedImage pictureBufferedImage = ImageIO.read(new ByteArrayInputStream(tempPictureFileOutputStream.toByteArray()));

        pictureBeanParam.setPictureFileInputStream(new ByteArrayInputStream(tempPictureFileOutputStream.toByteArray()));

        if(!FileSizeValidator.isValidAlbumPictureFileSize(pictureBufferedImage)){
        	response = false;
            throw new FileDimensionInvalidException()
                    .set(ApiException.Metadata.WIDTH, pictureBufferedImage.getWidth())
                    .set(ApiException.Metadata.HEIGHT, pictureBufferedImage.getHeight());
        }

        logger.info("Return from method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(), response);

        return response;
    }
    
    @POST
    @Consumes(MediaType.MULTIPART_FORM_DATA_VALUE)
    @Path("/{"+MusicSuiteConstants.ID+"}/picture")
    public ApiResponse<Boolean> insertPicture(
    		@ApiParam(required=true)
    		@HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
    		@ApiParam(required=true)
    		@PathParam(MusicSuiteConstants.ID) long id,
    		@BeanParam PictureBeanParam pictureBeanParam
    		) throws Exception {
    	
        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        "id="+id,
                        pictureBeanParam.toString()
                ), ',')
        );
        
        ApiResponse<Boolean> response = new ApiResponse<>();
        response.setData(this.validateInsertPicture(referenceId, id, pictureBeanParam));
        
        if (response.getData() == true) {
        	Bundle selected = coreDAO.getBundleMapper().getById(id);
        	if (pictureBeanParam.isReset()) {
        		if (pictureBeanParam.getPictureType() != null) {
        			coreDAO.getBundlePictureMapper().deleteByBundleIdAndPictureType(selected.getId(), pictureBeanParam.getPictureType());
        		} else {
        			coreDAO.getBundlePictureMapper().deleteByBundleId(selected.getId());
        		}
        	}
        	
        	Picture picture = new Picture();
        	
        	ByteArrayOutputStream tempPictureFileOutputStream = new ByteArrayOutputStream();
            IOUtils.copy(pictureBeanParam.getPictureFileInputStream(), tempPictureFileOutputStream);
            
            BufferedImage pictureBufferedImage = ImageIO.read(new ByteArrayInputStream(tempPictureFileOutputStream.toByteArray()));

            pictureBeanParam.setPictureFileInputStream(new ByteArrayInputStream(tempPictureFileOutputStream.toByteArray()));

            String pictureFileName = this.getFullPicturePath(selected, pictureBufferedImage, pictureBeanParam.getPictureFileContentDisposition());
            picture.setPictureFile(pictureFileName);
            picture.setPictureFileWidth(pictureBufferedImage.getWidth());
            picture.setPictureFileHeight(pictureBufferedImage.getHeight());
            
            if(pictureBeanParam.getPictureType() != null){
                picture.setPictureType(pictureBeanParam.getPictureType());
            }
            
            selected.setPictureList(new ArrayList<>(Arrays.asList(picture)));

            List<BundlePictures> bundlePictureListByBundleId = coreDAO.getBundlePictureMapper().getByBundleIdAndPictureType(id, (short)1);
            if (bundlePictureListByBundleId != null && bundlePictureListByBundleId.size() > 0) {
            	for (int i = 0 ; i < bundlePictureListByBundleId.size() ; i++) {
            		FileUploader.removePermFile(bundlePictureListByBundleId.get(i).getPictureFile());	
            	}
            	coreDAO.getBundlePictureMapper().deleteByBundleId(id);
            }
            
            FileUploader.uploadFile(picture.getPictureFile(), pictureBeanParam.getPictureFileInputStream());
            logger.info("Inserting picture: {}, for bundle: {}",picture,selected);

            int inserted = coreDAO.getBundlePictureMapper().insertByBundle(selected);
            response.setData((inserted > 0));
        }
        
        logger.info("Return from method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(), response);
        return response;
    }
    
    @GET
    @Path("/{"+MusicSuiteConstants.ID+"}/picture/{pictureId}")
    public ApiResponse<ApiRawFileHolder> getPictureById(
            @ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.ID) long id,
            @ApiParam(required = true)
            @PathParam("pictureId") long pictureId
    ) throws Exception {

        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        "id="+id,
                        "pictureId="+pictureId
                ), ',')
        );

        ApiResponse<ApiRawFileHolder> response = new ApiResponse<>();

        this.validateId(id);
        this.validatePictureId(id, pictureId);

        Bundle bundle = coreDAO.getBundleMapper().getById(id);

        Picture selected = bundle.getPictureList().stream()
                .filter(p -> p.getId() == pictureId)
                .collect(Collectors.toList()).get(0);

        String actualFileName = FileNameResolver.resolveFileName(selected.getPictureFile());

        File actualFile = new File(actualFileName);

        if(!actualFile.exists()){
            throw new FileMissingException().set(ApiException.Metadata.FILE_NAME, selected.getPictureFile());
        }

        InputStream pictureFileInputStream = new FileInputStream(actualFile);

        ApiRawFileHolder apiRawFileHolder = new ApiRawFileHolder();

        apiRawFileHolder.setContentType(URLConnection.guessContentTypeFromName(selected.getPictureFile()));
        apiRawFileHolder.setByteStream(IOUtils.toByteArray(pictureFileInputStream));

        IOUtils.closeQuietly(pictureFileInputStream);

        response.setData(apiRawFileHolder);

        return response;

    }
}
