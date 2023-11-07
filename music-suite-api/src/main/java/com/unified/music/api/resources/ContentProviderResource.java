package com.unified.music.api.resources;

import com.unified.music.api.beanparam.PaginationBeanParam;
import com.unified.music.api.beanparam.PromptBeanParam;
import com.unified.music.api.beanparam.TranslationBeanParam;
import com.unified.music.api.beanparam.contentprovider.ContentProviderAdditionalIdRangeBeanParam;
import com.unified.music.api.beanparam.contentprovider.ContentProviderBeanParam;
import com.unified.music.api.constants.MusicSuiteConstants;
import com.unified.music.api.exception.ApiException;
import com.unified.music.api.exception.error.DataRelatedNotModifiedException;
import com.unified.music.api.exception.error.FileMissingException;
import com.unified.music.api.exception.fail.*;
import com.unified.music.api.exception.fail.contentprovider.ContentIsNotWithinNewIdRangeException;
import com.unified.music.api.exception.fail.contentprovider.ContentProviderIdRangeDuplicateException;
import com.unified.music.api.exception.fail.contentprovider.ContentProviderIdRangeListEmptyException;
import com.unified.music.api.exception.fail.contentprovider.ContentProviderIdRangeOverlapException;
import com.unified.music.api.exception.fail.contentprovider.ContentProviderIdRangeOverlapWithOtherContentProviderException;
import com.unified.music.api.model.ApiPagination;
import com.unified.music.api.model.ApiRawFileHolder;
import com.unified.music.api.model.ApiResponse;
import com.unified.music.api.model.ApiTempFileHolder;
import com.unified.music.api.responsebuilder.contentprovider.ContentProviderResponseBuilder;
import com.unified.music.api.utils.*;
import com.unified.music.api.utils.extractor.FileTypeExtractor;
import com.unified.music.api.utils.extractor.TranslationNamesBatchExtractor;
import com.unified.music.api.utils.extractor.UsernameExtractor;
import com.unified.music.api.utils.resolver.FileNameResolver;
import com.unified.music.api.validator.FileTypeValidator;
import com.unified.music.api.validator.TranslationNamesValidator;
import com.unified.music.core.dao.mapper.*;
import com.unified.music.entities.Translation;
import com.unified.music.entities.advertisement.Advertisement;
import com.unified.music.entities.artist.Artist;
import com.unified.music.entities.bundle.Bundle;
import com.unified.music.entities.content.Content;
import com.unified.music.entities.contentprovider.ContentProvider;
import com.unified.music.entities.contentprovider.ContentProviderAdditionalIdRange;
import com.unified.music.entities.contentprovideraccess.ContentProviderAccess;
import com.unified.music.entities.language.Language;
import com.unified.music.security.dao.mapper.SecurityDAO;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiParam;
import org.apache.commons.io.IOUtils;
import org.apache.commons.lang3.StringUtils;
import org.glassfish.jersey.media.multipart.FormDataContentDisposition;
import org.glassfish.jersey.media.multipart.FormDataParam;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import javax.ws.rs.*;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;
import java.net.URLConnection;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

/*
* Note:
* consider to break this class into a reusable class, inside a lib maybe?
*
* */
@Component
@Path("content-provider")
@Api(value = "Content Provider Services", produces = MediaType.APPLICATION_JSON_VALUE)
public class ContentProviderResource {
	
    @Autowired
    CoreDAO coreDAO;
    
    @Autowired
    SecurityDAO securityDAO;

    @Autowired
    private ContentProviderResponseBuilder contentProviderResponseBuilder;

    @Autowired
    private PromptTempFileHandler promptTempFileHandler;

    @Autowired
    private TranslationNamesValidator translationNamesValidator;

    private Logger logger = LoggerFactory.getLogger(this.getClass());

    private String getFullPromptPath(ContentProvider contentProvider, FormDataContentDisposition contentDisposition){
        return getFullPromptPath(contentProvider, null, contentDisposition);
    }

    private String getFullPromptPath(ContentProvider contentProvider, Language language, FormDataContentDisposition contentDisposition){
        String path = MusicSuiteConstants.CONTENT_PROVIDER_PROMPT_PATH + contentProvider.getId();
        if(language != null){
            path = path + "_" + language.getLanguageCode() + "-" + language.getCountryCode();
        }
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
    public ApiResponse<ApiPagination<ContentProvider>> getAll(
            @ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
            @BeanParam PaginationBeanParam paginationBeanParam
            ) throws Exception {

        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(paginationBeanParam.toString()), ','));

        ApiResponse<ApiPagination<ContentProvider>> response = new ApiResponse<>();

        ApiPagination<ContentProvider> pagination = new ApiPagination<>();
        pagination.setPageNumber(paginationBeanParam.getPageNumber() == null ? 1 : paginationBeanParam.getPageNumber());
        pagination.setTotalRecords(coreDAO.getContentProviderMapper().countAll());
        pagination.setPageSize(paginationBeanParam.getPageSize() == null ? pagination.getTotalRecords() : paginationBeanParam.getPageSize());
        pagination.setTotalPages(pagination.getPageSize() == null ? 1 : (int)Math.ceil(pagination.getTotalRecords() / (double) pagination.getPageSize()));

        List<ContentProvider> contentProviderList = coreDAO.getContentProviderMapper().getAll(paginationBeanParam.getLimit(), paginationBeanParam.getOffset());

        pagination.setList(contentProviderList.stream().map(a -> {

            try {
                return contentProviderResponseBuilder.build(a);
            }
            catch (Exception e){
                throw new RuntimeException(e);
            }

        }).collect(Collectors.toList()));

        response.setData(pagination);

        return response;
    }
    
    @GET
    @Path("/filter")
    public ApiResponse<ApiPagination<ContentProvider>> getFiltered(
    		@ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
            @BeanParam PaginationBeanParam paginationBeanParam,
            @ApiParam(required = false)
    		@QueryParam("keyword") String keyword
    		) throws Exception {
        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                		paginationBeanParam.toString(),
                		"keyword="+keyword
                		),','));
        ApiResponse<ApiPagination<ContentProvider>> response = new ApiResponse<>();
        ApiPagination<ContentProvider> pagination = new ApiPagination<>();
        if (keyword == null || keyword.isEmpty()) {
        	keyword = null;
        }
        pagination.setPageNumber(paginationBeanParam.getPageNumber() == null ? 1 : paginationBeanParam.getPageNumber());
        pagination.setTotalRecords(coreDAO.getContentProviderMapper().countFiltered(keyword));
        pagination.setPageSize(paginationBeanParam.getPageSize() == null ? pagination.getTotalRecords() : paginationBeanParam.getPageSize());
        pagination.setTotalPages(pagination.getPageSize() == null ? 1 : (int)Math.ceil(pagination.getTotalRecords() / (double) pagination.getPageSize()));
    	
        List<ContentProvider> contentProviderList = coreDAO.getContentProviderMapper().getFiltered(keyword, paginationBeanParam.getLimit(), paginationBeanParam.getOffset());

        pagination.setList(contentProviderList.stream().map(c -> {
            try {
                return contentProviderResponseBuilder.build(c);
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
    public ApiResponse<ContentProvider> getById(
            @ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.ID) long id
            ) throws Exception {
        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList("id="+id), ',')
        );

        ApiResponse<ContentProvider> response = new ApiResponse<>();

        ContentProvider selected = coreDAO.getContentProviderMapper().getById(id);
        
        if(selected != null) {
        	if(selected.getContentIdMin() != null && selected.getContentIdMax() != null) {
        		selected.setIsRangeIdAvailable(coreDAO.getContentMapper().isRangeIdAvailable(selected.getContentIdMin(), selected.getContentIdMax()));
        	}
        	List<ContentProviderAdditionalIdRange> contentProviderAdditionalIdRangeList = coreDAO.getContentProviderAdditionalIdRangeMapper().getByContentProviderId(id);
        	for(ContentProviderAdditionalIdRange contentProviderAdditionalIdRange : contentProviderAdditionalIdRangeList) {
        		contentProviderAdditionalIdRange.setIsRangeIdAvailable(coreDAO.getContentMapper().isRangeIdAvailable(contentProviderAdditionalIdRange.getContentIdMin(), contentProviderAdditionalIdRange.getContentIdMax()));
        	}
        	
            selected.setContentProviderAdditionalIdRangeList(contentProviderAdditionalIdRangeList);
            
            response.setData(contentProviderResponseBuilder.build(selected));
        }

        logger.info("Return from method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                response.toString());

        return response;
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

        ContentProvider contentProvider = coreDAO.getContentProviderMapper().getById(id);

        String actualFileName = FileNameResolver.resolveFileName(contentProvider.getPromptFile());

        File actualFile = new File(actualFileName);

        if(!actualFile.exists()){
            throw new FileMissingException().set(ApiException.Metadata.FILE_NAME, contentProvider.getPromptFile());
        }

        InputStream promptFileInputStream = new FileInputStream(actualFile);

        ApiRawFileHolder apiRawFileHolder = new ApiRawFileHolder();

        apiRawFileHolder.setContentType(URLConnection.guessContentTypeFromName(contentProvider.getPromptFile()));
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
        response.setData(promptTempFileHandler.getTempPromptFile(MusicSuiteConstants.CONTENT_PROVIDER_PROMPT_PATH, languageId, tempFileId));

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
            ContentProvider selected = coreDAO.getContentProviderMapper().getByName(name);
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
                new Object(){}.getClass().getEnclosingMethod().getName(),
                response.toString());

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
                new Object(){}.getClass().getEnclosingMethod().getName(),
                response.toString());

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
                new Object(){}.getClass().getEnclosingMethod().getName(),
                response.toString());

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

            tempFileHolder = promptTempFileHandler.insertTempPrompt(MusicSuiteConstants.CONTENT_PROVIDER_PROMPT_PATH,
                    "/content-provider", languageId, promptBeanParam);

        }

        response.setData(tempFileHolder);

        logger.info("Return from method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                response.toString());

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

        promptTempFileHandler.deleteTempPrompt(MusicSuiteConstants.CONTENT_PROVIDER_PROMPT_PATH, languageId, tempFileId);

        logger.info("Return from method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                response.toString());

        return response;

    }


    private ContentProvider validateId(long id) throws Exception {

        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        "id="+id
                ), ',')
        );

        ContentProvider selected = coreDAO.getContentProviderMapper().getById(id);

        if(selected == null){
            throw new IdNotExistedException()
                    .set(ApiException.Metadata.ENTITY_NAME, ContentProvider.class.getSimpleName())
                    .set(ApiException.Metadata.ID, id);
        }

        logger.info("Return from method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                selected);

        return selected;

    }


    private ApiResponse<Boolean> validateUpdate(String referenceId,
                                                long id,
                                                ContentProviderBeanParam contentProviderBeanParam
    ) throws Exception {

        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        "id="+id,
                        contentProviderBeanParam.toString()
                ), ',')
        );

        ApiResponse<Boolean> response = new ApiResponse<>();
        response.setData(true);

        this.validateId(id);

        if(contentProviderBeanParam.getName() != null){
            this.validateName(referenceId, contentProviderBeanParam.getName(), id);
        }

        if(contentProviderBeanParam.getTranslationNames() != null){
            this.validateTranslationNames(referenceId, contentProviderBeanParam.getTranslationNames());
        }

        logger.info("Return from method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                response.toString());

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
                new Object(){}.getClass().getEnclosingMethod().getName(),
                response.toString());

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

        ContentProvider selected = this.validateId(id);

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
                throw new TranslationLanguageExistedException()
                        .set(ApiException.Metadata.ID, language.getId());
            }

        }

        logger.info("Return from method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                response.toString());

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
                new Object(){}.getClass().getEnclosingMethod().getName(),
                response.toString());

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

        //NOTE: this portion may ended up going back and forth to query artist from db
        this.validateId(id);
        this.validateTranslationLanguageId(referenceId, id, translationBeanParam.getLanguageId());
        this.validateTranslationName(referenceId, id, translationBeanParam.getName());
        this.validateTranslationPromptFile(referenceId, id, promptBeanParam);

        logger.info("Return from method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                response.toString());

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

            ContentProvider selected = coreDAO.getContentProviderMapper().getById(id);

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

            logger.info("Inserting translation: "+translation.toString()+", for content provider: "+selected.toString());

            int inserted = coreDAO.getContentProviderTranslationMapper().insertByContentProvider(selected);

            response.setData((inserted > 0));

        }

        logger.info("Return from method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                response.toString());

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

        ContentProvider selected = this.validateId(id);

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

        ContentProvider contentProvider = coreDAO.getContentProviderMapper().getById(id);

        Translation selected = contentProvider.getTranslationList().stream()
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
                new Object(){}.getClass().getEnclosingMethod().getName(),
                response.toString());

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

            ContentProvider contentProvider = coreDAO.getContentProviderMapper().getById(id);

            Translation selected = contentProvider.getTranslationList().stream()
                    .filter(t -> t.getId() == translationId)
                    .collect(Collectors.toList()).get(0);

            selected.setName(name);

            if(promptBeanParam.getPromptFileContentDisposition() != null){

                String promptFileName = this.getFullPromptPath(contentProvider, selected.getLanguage(), promptBeanParam.getPromptFileContentDisposition());
                selected.getPrompt().setPromptFile(promptFileName);
            }

            if(promptBeanParam.getPromptFileInputStream() != null){
                FileUploader.uploadFile(selected.getPromptFile(), promptBeanParam.getPromptFileInputStream());
            }

            logger.info("Updating artist translation with id: "+translationId+", of artist with id: "+selected.getId());

            int updated = coreDAO.getContentProviderTranslationMapper().update(selected);

            response.setData((updated > 0));

        }

        logger.info("Return from method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                response.toString());

        return response;

    }



    private ApiResponse<Boolean> validateInsertAccess(String authorization,
                                                      long id
    ) throws Exception {

        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        "id="+id
                ), ',')
        );

        ApiResponse<Boolean> response = new ApiResponse<>();
        response.setData(true);

        this.validateId(id);

        List<ContentProviderAccess> accessList = securityDAO.getContentProviderAccessMapper().getByContentProviderId(id);

        int accessListSize = accessList == null ? 0 : accessList.size();

        if(accessListSize >= MusicSuiteConstants.MAX_CONTENT_PROVIDER_USERNAME){
            throw new MaxAccessExceededException()
                    .set(ApiException.Metadata.ENTITY_NAME, ContentProvider.class.getSimpleName())
                    .set(ApiException.Metadata.ID, id);
        }
        else {

            String username = UsernameExtractor.extractUsername(authorization);

            if(accessList != null && accessList.stream().map(cpa -> cpa.getUsername()).collect(Collectors.toList()).contains(username)){
                throw new InvalidAccessException()
                        .set(ApiException.Metadata.ENTITY_NAME, ContentProvider.class.getSimpleName())
                        .set(ApiException.Metadata.ID, id);
            }

        }

        logger.info("Return from method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                response.toString());

        return response;

    }


    @POST
    @Path("/{"+MusicSuiteConstants.ID+"}/access")
    public ApiResponse<Boolean> insertAccess(
            @ApiParam(required = true)
            @HeaderParam(HttpHeaders.AUTHORIZATION) String authorization,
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
        response.setData(this.validateInsertAccess(authorization, id).getData());

        if(response.getData() == true){

            ContentProvider selected = coreDAO.getContentProviderMapper().getById(id);

            ContentProviderAccess access = new ContentProviderAccess();
            access.setUsername(UsernameExtractor.extractUsername(authorization));
            access.setContentProviderId(selected.getId());

            logger.info("Inserting access: "+access.toString()+", for content provider: "+selected.toString());

            int inserted = securityDAO.getContentProviderAccessMapper().insert(access);

            response.setData((inserted > 0));

        }

        logger.info("Return from method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                response.toString());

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

        ContentProvider selected = coreDAO.getContentProviderMapper().getById(id);

        if(selected != null){

            List<Advertisement> advertisementList = coreDAO.getAdvertisementMapper().getByContentProviderId(selected.getId(), null, null);
            List<Artist> artistList = coreDAO.getArtistMapper().getByContentProviderId(selected.getId(), null, null);
            List<Bundle> bundleList = coreDAO.getBundleMapper().getByContentProviderId(selected.getId(), null, null);
            List<Content> contentList = coreDAO.getContentMapper().getByContentProviderId(selected.getId(), null, null);

            if((advertisementList == null || advertisementList.isEmpty())
                    && (artistList == null || artistList.isEmpty())
                    && (bundleList == null || bundleList.isEmpty())
                    && (contentList == null || contentList.isEmpty())){

                logger.info("Deleting all translation for content provider with id: "+selected.getId());

                coreDAO.getContentProviderTranslationMapper().deleteByContentProviderId(selected.getId());
                
                logger.info("Deleting all additional ID range for content provider with id: "+selected.getId());

                coreDAO.getContentProviderAdditionalIdRangeMapper().deleteByContentProviderId(selected.getId());

                logger.info("Deleting content provider with id: "+selected.getId());

                int deleted = coreDAO.getContentProviderMapper().deleteById(selected.getId());

                response.setData(deleted > 0);
            }
        }
        else {
    		throw new IdDeleteException()
            .set(ApiException.Metadata.ENTITY_NAME, ContentProvider.class.getSimpleName())
            .set(ApiException.Metadata.ID, id);
        }

        logger.info("Return from method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                response.toString());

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

        ContentProvider selected = coreDAO.getContentProviderMapper().getById(id);

        if(selected != null){

            if(selected.getTranslationList().stream()
                    .map(t -> t.getId()).collect(Collectors.toList())
                    .contains(translationId)){

                logger.info("Deleting translation with id: "+translationId+", of content provider with id: "+selected.getId());

                int deleted = coreDAO.getContentProviderTranslationMapper().deleteById(translationId);

                response.setData(deleted > 0);
            }
        }
        else {
    		throw new IdDeleteException()
            .set(ApiException.Metadata.ENTITY_NAME, ContentProvider.class.getSimpleName())
            .set(ApiException.Metadata.ID, id);
        }

        logger.info("Return from method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                response.toString());

        return response;
    }
    
    
    @POST
    @Consumes(MediaType.APPLICATION_FORM_URLENCODED_VALUE)
    public ApiResponse<Long> insert(
            @ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
            @BeanParam ContentProviderAdditionalIdRangeBeanParam contentProviderAdditionalIdRangeBeanParam
            ) throws Exception {

        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                		contentProviderAdditionalIdRangeBeanParam.toString()
                ), ',')
        );

        ApiResponse<Long> response = new ApiResponse<>();
        String rangeList = contentProviderAdditionalIdRangeBeanParam.getRangeList();
        
        List<String> idRangeList = new ArrayList<>();
        
        if(contentProviderAdditionalIdRangeBeanParam.getContentIdMin() != null && contentProviderAdditionalIdRangeBeanParam.getContentIdMax() != null && StringUtils.isNotBlank(rangeList)) {
        	idRangeList = Arrays.asList(rangeList.split(","));
        	this.validateNewIdRange(referenceId, -1L, contentProviderAdditionalIdRangeBeanParam.getContentIdMin(), contentProviderAdditionalIdRangeBeanParam.getContentIdMax(), rangeList).getData();
        }
    	
        boolean isSuccess = this.validateInsert(referenceId, contentProviderAdditionalIdRangeBeanParam).getData();

        if(isSuccess == true){

            ContentProvider contentProvider = new ContentProvider();
            contentProvider.setId(coreDAO.getContentProviderMapper().getNextId());
            contentProvider.setName(contentProviderAdditionalIdRangeBeanParam.getName());
            contentProvider.setCpCode(contentProviderAdditionalIdRangeBeanParam.getCpCode());
            contentProvider.setIsTrustedCp(contentProviderAdditionalIdRangeBeanParam.getIsTrustedCp());
        	contentProvider.setContentIdMin(contentProviderAdditionalIdRangeBeanParam.getContentIdMin());	
        	contentProvider.setContentIdMax(contentProviderAdditionalIdRangeBeanParam.getContentIdMax());	

            if(contentProviderAdditionalIdRangeBeanParam.getTranslationNames() != null && !contentProviderAdditionalIdRangeBeanParam.getTranslationNames().isEmpty()){
                contentProvider.setTranslationList(TranslationNamesBatchExtractor.extractTranslationNames(contentProviderAdditionalIdRangeBeanParam.getTranslationNames()));
            }
            if (contentProviderAdditionalIdRangeBeanParam.getEmailGroup() != null && !contentProviderAdditionalIdRangeBeanParam.getEmailGroup().isEmpty()) {
            	contentProvider.setEmailGroup(contentProviderAdditionalIdRangeBeanParam.getEmailGroup());
            }

            promptTempFileHandler.saveTempFileAsActualPromptFile(contentProviderAdditionalIdRangeBeanParam.getPromptTempFileIds(),
                    MusicSuiteConstants.CONTENT_PROVIDER_PROMPT_PATH, contentProvider, 0);

            logger.info("Inserting content provider: "+contentProvider.toString());

            int insertedContentProvider = coreDAO.getContentProviderMapper().insert(contentProvider);

            if(insertedContentProvider > 0){

                if(contentProvider.getTranslationList() != null && !contentProvider.getTranslationList().isEmpty()){

                	insertedContentProvider = coreDAO.getContentProviderTranslationMapper().insertByContentProvider(contentProvider);

                    if(insertedContentProvider <= 0){
                        throw new DataRelatedNotModifiedException()
                                .set(ApiException.Metadata.ENTITY_NAME, Translation.class.getSimpleName());
                    }

                }
                
                if(idRangeList.size() > 0) {
                	for(int i = 0; i < idRangeList.size(); i++) {
                		logger.info("insert content provider additional id range : {}", idRangeList.get(i));
                		ContentProviderAdditionalIdRange contentProviderAdditionalIdRange = new ContentProviderAdditionalIdRange();
                		contentProviderAdditionalIdRange.setContentProviderId(contentProvider.getId());
                		contentProviderAdditionalIdRange.setContentIdMin(Long.valueOf(idRangeList.get(i).split("-")[0]));
                		contentProviderAdditionalIdRange.setContentIdMax(Long.valueOf(idRangeList.get(i).split("-")[1]));
                		int insertedContentProviderAdditionalIdRange = coreDAO.getContentProviderAdditionalIdRangeMapper().insertByContentProvider(contentProviderAdditionalIdRange);
                	}
                	
                }

            }

            response.setData(contentProvider.getId());

        }

        logger.info("Return from method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                response.toString());

        return response;

    }
    
    private ApiResponse<Boolean> validateInsert(
    		String referenceId,
    		ContentProviderAdditionalIdRangeBeanParam contentProviderAdditionalIdRangeBeanParam
    ) throws Exception {

        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                		contentProviderAdditionalIdRangeBeanParam.toString()
                ), ',')
        );

        ApiResponse<Boolean> response = new ApiResponse<>();
        response.setData(true);

        this.validateName(referenceId, contentProviderAdditionalIdRangeBeanParam.getName(), null);
        this.validateTranslationNames(referenceId, contentProviderAdditionalIdRangeBeanParam.getTranslationNames());

        logger.info("Return from method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                response.toString());

        return response;
    }
    
    @POST
    @Consumes(MediaType.APPLICATION_FORM_URLENCODED_VALUE)
    @Path("/validate/idRange")
    public ApiResponse<Boolean> validateNewIdRange(
            @ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
            @ApiParam(value = "if you want to update content provider, fill this field with the content provider id", required = false)
            @FormParam("contentProviderId") Long contentProviderId,
            @ApiParam(required = false, value="primary ID min")
            @FormParam("contentIdMin") Long contentIdMin,
            @ApiParam(required = false, value="primary ID max")
            @FormParam("contentIdMax") Long contentIdMax,
            @ApiParam(required = false, value="Additional ID range. Format: min-max and each range separated by comma (i.e. 101-200,201-300)")
            @FormParam("rangeList") String rangeList
            ) throws Exception {

        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        "rangeList="+rangeList
                ), ',')
        );
        List<String> invalidRangeListException = new ArrayList<>();
        List<String> duplicateRangeListException = new ArrayList<>();
        List<String> overlapRange = new ArrayList<>();
        
//        if(rangeList == null) {
//        	throw new ContentProviderIdRangeListEmptyException().set(ApiException.Metadata.VALUE, null);
//        }
        
        if (contentProviderId == null) {
        	contentProviderId = -1L;
        }

        int countExistingIdRangeUsingPrimerId = coreDAO.getContentProviderAdditionalIdRangeMapper().countExistingIdRange(contentProviderId, contentIdMin, contentIdMax);
        if(countExistingIdRangeUsingPrimerId > 0){
        	overlapRange.add(String.valueOf(contentIdMin) + "-" + String.valueOf(contentIdMax));
        }
        
        if(StringUtils.isNotBlank(rangeList)) {
	    	String[] rangeArr = rangeList.split(",");
	    	List<String> duplicateRangeList = new ArrayList<>();
	    	
	    	for(String rangeB : rangeArr) {
				Long minB = Long.parseLong(rangeB.split("-")[0]);
	    		Long maxB = Long.parseLong(rangeB.split("-")[1]);
	    		
	    		if(minB.equals(contentIdMin) && maxB.equals(contentIdMax) && !duplicateRangeList.contains(rangeB)) {
	    			duplicateRangeList.add(rangeB);
        		}
	    		
	    		if((contentIdMin <= minB && contentIdMax >= maxB
	    			|| contentIdMin >= minB && contentIdMax <= maxB
	    			|| contentIdMin <= minB && contentIdMax >= minB && contentIdMax <= maxB
	    			|| contentIdMin >= minB && contentIdMin <= maxB && contentIdMax >= maxB)
	    			&& (!minB.equals(contentIdMin) && !maxB.equals(contentIdMax))) {
	    			
	    			invalidRangeListException.add(contentIdMin.toString() + "-" + contentIdMax.toString() + " is overlapped with " + rangeB);
	    		}
	    		
			}
	    	
	    	for(String rangeA : rangeArr) {
	    		Long minA = Long.parseLong(rangeA.split("-")[0]);
	    		Long maxA = Long.parseLong(rangeA.split("-")[1]);
	    		
	    		int counter = 0;
	    		for(String rangeB : rangeArr) {
	    			Long minB = Long.parseLong(rangeB.split("-")[0]);
	        		Long maxB = Long.parseLong(rangeB.split("-")[1]);
	        		
	        		if((minA <= minB && maxA >= maxB
	            			|| minA >= minB && maxA <= maxB
	            			|| minA <= minB && maxA >= minB && maxA <= maxB
	            			|| minA >= minB && minA <= maxB && maxA >= maxB) 
	            			&& (!rangeA.equals(rangeB))) {
	        			
	        			invalidRangeListException.add(rangeA + " is overlapped with " + rangeB);
	        		}
	        		
	        		if(rangeA.equals(rangeB)) {
	        			counter++;
	        		}
	        		
	    		}
	    		
	    		if(counter > 1 && !duplicateRangeList.contains(rangeA)) {
	    			duplicateRangeList.add(rangeA);
	    		}
	    	}
	    	
	    	for(String duplicateRange : duplicateRangeList) {
	    		duplicateRangeListException.add(duplicateRange + " has duplicate");
	    	}
	    	
	    	if(!duplicateRangeListException.isEmpty()) {
	    		throw new ContentProviderIdRangeDuplicateException().set(ApiException.Metadata.VALUE, String.join(",", duplicateRangeListException));
	    	}
	    	
	    	if(!invalidRangeListException.isEmpty()) {
	    		throw new ContentProviderIdRangeOverlapException().set(ApiException.Metadata.VALUE, String.join(",", invalidRangeListException));
	    	}
	    	
	    	for(String range : rangeArr) {
	    		int countExistingIdRange = coreDAO.getContentProviderAdditionalIdRangeMapper().countExistingIdRange(contentProviderId, Long.parseLong(range.split("-")[0]), Long.parseLong(range.split("-")[1]));
	            if(countExistingIdRange > 0){
	            	overlapRange.add(range);
	            }
	    	}
        }
        
    	if(!overlapRange.isEmpty()) {
    		throw new ContentProviderIdRangeOverlapWithOtherContentProviderException().set(ApiException.Metadata.VALUE, String.join(",", overlapRange));
    	}
    	
    	
    	if(contentProviderId != null && contentProviderId != -1L) {
    		ContentProvider selected = coreDAO.getContentProviderMapper().getById(contentProviderId);
            List<ContentProviderAdditionalIdRange> contentProviderAdditionalIdRangeList = coreDAO.getContentProviderAdditionalIdRangeMapper().getByContentProviderId(contentProviderId);
            
            List<Long> existingContentIdList = new ArrayList<>();
            
            if(selected != null) {
            	List<Long> contentIdList = coreDAO.getContentMapper().getIdListByContentProviderIdAndIdRange(contentProviderId, selected.getContentIdMin(),selected.getContentIdMax());
            	if(contentIdList != null) {
            		existingContentIdList.addAll(contentIdList);
            	}
            	
            	if(contentProviderAdditionalIdRangeList != null) {
            		for(ContentProviderAdditionalIdRange contentProviderAdditionalIdRange : contentProviderAdditionalIdRangeList) {
            			List<Long> contentIdListFromAdditionalIdRange = coreDAO.getContentMapper().getIdListByContentProviderIdAndIdRange(contentProviderId, contentProviderAdditionalIdRange.getContentIdMin(), contentProviderAdditionalIdRange.getContentIdMax());
            			if(contentIdListFromAdditionalIdRange != null) {
            				existingContentIdList.addAll(contentIdListFromAdditionalIdRange);
            			}
            		}
            	}
            }
            
            if(existingContentIdList.size() > 0) {
            	for(Long contentId : existingContentIdList) {
            		boolean contentIsWithinRange = false;
            		if(contentId >= contentIdMin && contentId <= contentIdMax) {
        				contentIsWithinRange = true;
        			}
            		if(StringUtils.isNotBlank(rangeList)) {
            			String[] rangeArr = rangeList.split(",");
            			for(String range : rangeArr) {
                			if(contentId >= Long.parseLong(range.split("-")[0]) && contentId <= Long.parseLong(range.split("-")[1])) {
                				contentIsWithinRange = true;
                			}
                		}
            		}
            		
            		if(!contentIsWithinRange) {
            			throw new ContentIsNotWithinNewIdRangeException().set(ApiException.Metadata.VALUE, contentId);
            		}
            	}
            }
    	}

    	ApiResponse<Boolean> response = new ApiResponse<>();
        response.setData(true);
        logger.info("Return from method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                response.toString());

        return response;
    }
    
    @PUT
    @Consumes(MediaType.APPLICATION_FORM_URLENCODED_VALUE)
    @Path("/{"+MusicSuiteConstants.ID+"}")
    public ApiResponse<Boolean> update(
            @ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.ID) long id,
            @BeanParam ContentProviderAdditionalIdRangeBeanParam contentProviderAdditionalIdRangeBeanParam
            ) throws Exception {

        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        "id="+id,
                        contentProviderAdditionalIdRangeBeanParam.toString()
                ), ',')
        );

        ApiResponse<Boolean> response = new ApiResponse<>();
        
        String rangeList = contentProviderAdditionalIdRangeBeanParam.getRangeList();
        List<String> idRangeList = new ArrayList<>();
        
        if(contentProviderAdditionalIdRangeBeanParam.getContentIdMin() != null && contentProviderAdditionalIdRangeBeanParam.getContentIdMax() != null && StringUtils.isNotBlank(rangeList)) {
        	idRangeList = Arrays.asList(rangeList.split(","));
        	this.validateNewIdRange(referenceId, id, contentProviderAdditionalIdRangeBeanParam.getContentIdMin(), contentProviderAdditionalIdRangeBeanParam.getContentIdMax(), rangeList).getData();
        }
        
        response.setData(this.validateUpdate(referenceId, id, contentProviderAdditionalIdRangeBeanParam).getData());

        if(response.getData() == true){

            ContentProvider selected = coreDAO.getContentProviderMapper().getById(id);

            if(contentProviderAdditionalIdRangeBeanParam.getName() != null){
                selected.setName(contentProviderAdditionalIdRangeBeanParam.getName());
            }
            
            if (contentProviderAdditionalIdRangeBeanParam.getCpCode() != null) {
            	selected.setCpCode(contentProviderAdditionalIdRangeBeanParam.getCpCode());
            } else {
            	selected.setCpCode(null);
            }
            
            if (contentProviderAdditionalIdRangeBeanParam.getIsTrustedCp() != null) {
            	selected.setIsTrustedCp(contentProviderAdditionalIdRangeBeanParam.getIsTrustedCp());
            }
            
            if (contentProviderAdditionalIdRangeBeanParam.getContentIdMin() != null) {
            	selected.setContentIdMin(contentProviderAdditionalIdRangeBeanParam.getContentIdMin());	
            }
            
            if (contentProviderAdditionalIdRangeBeanParam.getContentIdMax() != null) {
            	selected.setContentIdMax(contentProviderAdditionalIdRangeBeanParam.getContentIdMax());	
            }

            if(contentProviderAdditionalIdRangeBeanParam.getTranslationNames() != null && !contentProviderAdditionalIdRangeBeanParam.getTranslationNames().isEmpty()){

                List<Translation> translationEditList = TranslationNamesBatchExtractor.extractTranslationNames(contentProviderAdditionalIdRangeBeanParam.getTranslationNames());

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
            
            if (contentProviderAdditionalIdRangeBeanParam.getEmailGroup() != null && !contentProviderAdditionalIdRangeBeanParam.getEmailGroup().isEmpty()) {
            	selected.setEmailGroup(contentProviderAdditionalIdRangeBeanParam.getEmailGroup());
            } else {
            	selected.setEmailGroup(null);
            }

            promptTempFileHandler.saveTempFileAsActualPromptFile(contentProviderAdditionalIdRangeBeanParam.getPromptTempFileIds(),
                    MusicSuiteConstants.CONTENT_PROVIDER_PROMPT_PATH, selected, 0);

            logger.info("Updating content provider: "+selected.toString());

            int updated = coreDAO.getContentProviderMapper().update(selected);

            if(updated > 0){

                if(selected.getTranslationList() != null && !selected.getTranslationList().isEmpty()){

                    List<Translation> translationListToInsert = selected.getTranslationList().stream()
                            .filter(t -> t.getId() == null).collect(Collectors.toList());

                    List<Translation> translationListToUpdate = selected.getTranslationList().stream()
                            .filter(t -> t.getId() != null).collect(Collectors.toList());

                    for(Translation t : translationListToUpdate){

                        updated = coreDAO.getContentProviderTranslationMapper().update(t);

                        if(updated <= 0){
                            throw new DataRelatedNotModifiedException()
                                    .set(ApiException.Metadata.ENTITY_NAME, Translation.class.getSimpleName());
                        }
                    }

                    if(translationListToInsert != null && !translationListToInsert.isEmpty()){

                        selected.setTranslationList(translationListToInsert);

                        updated = coreDAO.getContentProviderTranslationMapper().insertByContentProvider(selected);

                        if(updated <= 0){
                            throw new DataRelatedNotModifiedException()
                                    .set(ApiException.Metadata.ENTITY_NAME, Translation.class.getSimpleName());
                        }
                    }
                }
                coreDAO.getContentProviderAdditionalIdRangeMapper().deleteByContentProviderId(selected.getId());
                
                if(rangeList != null && !StringUtils.isEmpty(rangeList)) {
                    if(idRangeList.size() > 0) {
                    	for(int i = 0; i < idRangeList.size(); i++) {
                    		logger.info("insert content provider additional id range : {}", idRangeList.get(i));
                    		ContentProviderAdditionalIdRange contentProviderAdditionalIdRange = new ContentProviderAdditionalIdRange();
                    		contentProviderAdditionalIdRange.setContentProviderId(selected.getId());
                    		contentProviderAdditionalIdRange.setContentIdMin(Long.valueOf(idRangeList.get(i).split("-")[0]));
                    		contentProviderAdditionalIdRange.setContentIdMax(Long.valueOf(idRangeList.get(i).split("-")[1]));
                    		int insertedContentProviderAdditionalIdRange = coreDAO.getContentProviderAdditionalIdRangeMapper().insertByContentProvider(contentProviderAdditionalIdRange);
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
    
    private ApiResponse<Boolean> validateUpdate(String referenceId, long id,
			ContentProviderAdditionalIdRangeBeanParam contentProviderAdditionalIdRangeBeanParam) throws Exception {

		logger.info("Start method: {}. {}", new Object() {
		}.getClass().getEnclosingMethod().getName(),
				StringUtils.join(Arrays.asList("id=" + id, contentProviderAdditionalIdRangeBeanParam.toString()), ','));

		ApiResponse<Boolean> response = new ApiResponse<>();
		response.setData(true);

		if (contentProviderAdditionalIdRangeBeanParam.getName() != null) {
			this.validateName(referenceId, contentProviderAdditionalIdRangeBeanParam.getName(), id);
		}

		if (contentProviderAdditionalIdRangeBeanParam.getTranslationNames() != null) {
			this.validateTranslationNames(referenceId, contentProviderAdditionalIdRangeBeanParam.getTranslationNames());
		}

		logger.info("Return from method: {}. {}", new Object() {
		}.getClass().getEnclosingMethod().getName(), response.toString());

		return response;
	}
    
}
