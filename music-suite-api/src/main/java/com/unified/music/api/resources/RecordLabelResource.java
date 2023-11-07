package com.unified.music.api.resources;

import com.unified.music.api.beanparam.PaginationBeanParam;
import com.unified.music.api.beanparam.PromptBeanParam;
import com.unified.music.api.beanparam.TranslationBeanParam;
import com.unified.music.api.beanparam.recordlabel.RecordLabelBeanParam;
import com.unified.music.api.constants.MusicSuiteConstants;
import com.unified.music.api.exception.ApiException;
import com.unified.music.api.exception.error.DataRelatedNotModifiedException;
import com.unified.music.api.exception.error.FileMissingException;
import com.unified.music.api.exception.fail.IdDeleteException;
import com.unified.music.api.exception.fail.IdNotExistedException;
import com.unified.music.api.exception.fail.NameInvalidException;
import com.unified.music.api.exception.fail.TranslationLanguageExistedException;
import com.unified.music.api.model.ApiPagination;
import com.unified.music.api.model.ApiRawFileHolder;
import com.unified.music.api.model.ApiResponse;
import com.unified.music.api.model.ApiTempFileHolder;
import com.unified.music.api.responsebuilder.recordlabel.RecordLabelResponseBuilder;
import com.unified.music.api.utils.*;
import com.unified.music.api.utils.extractor.CpIdHttpServletAttributeExtractor;
import com.unified.music.api.utils.extractor.FileTypeExtractor;
import com.unified.music.api.utils.extractor.TranslationNamesBatchExtractor;
import com.unified.music.api.utils.resolver.FileNameResolver;
import com.unified.music.api.validator.FileTypeValidator;
import com.unified.music.api.validator.TranslationNamesValidator;
import com.unified.music.core.dao.mapper.AlbumMapper;
import com.unified.music.core.dao.mapper.LanguageMapper;
import com.unified.music.core.dao.mapper.RecordLabelMapper;
import com.unified.music.core.dao.mapper.RecordLabelTranslationMapper;
import com.unified.music.entities.Translation;
import com.unified.music.entities.language.Language;
import com.unified.music.entities.recordlabel.RecordLabel;
import io.swagger.annotations.Api;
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
import javax.ws.rs.*;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;
import java.net.URLConnection;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.stream.Collectors;

/*
* Note:
* consider to break this class into a reusable class, inside a lib maybe?
*
* */
@Component
@Transactional(value="musicCoreTransactionManager")
@Path("record-label")
@Api(value = "Record Label Services", produces = MediaType.APPLICATION_JSON_VALUE)
public class RecordLabelResource {

    @Autowired
    private RecordLabelResponseBuilder recordLabelResponseBuilder;

    @Autowired
    private RecordLabelMapper recordLabelMapper;

    @Autowired
    private LanguageMapper languageMapper;

    @Autowired
    private RecordLabelTranslationMapper recordLabelTranslationMapper;

    @Autowired
    private AlbumMapper albumMapper;

    @Autowired
    private TranslationNamesValidator translationNamesValidator;

    @Autowired
    private PromptTempFileHandler promptTempFileHandler;
    
    @Autowired
    private CpIdHttpServletAttributeExtractor cpIdHttpServletAttributeExtractor;

    private Logger logger = LoggerFactory.getLogger(this.getClass());
    

    private String getFullPromptPath(RecordLabel recordLabel, FormDataContentDisposition contentDisposition){
        return getFullPromptPath(recordLabel, null, contentDisposition);
    }

    private String getFullPromptPath(RecordLabel recordLabel, Language language, FormDataContentDisposition contentDisposition){
        String path = MusicSuiteConstants.RECORD_LABEL_PROMPT_PATH + recordLabel.getId();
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
    public ApiResponse<ApiPagination<RecordLabel>> getAll(
            @ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
            @BeanParam PaginationBeanParam paginationBeanParam
            ) throws Exception {

        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(paginationBeanParam.toString()), ','));
        
        ApiResponse<ApiPagination<RecordLabel>> response = new ApiResponse<>();
        
        Integer cpId = cpIdHttpServletAttributeExtractor.retrieveCpIdFromHttpServlet();

        ApiPagination<RecordLabel> pagination = new ApiPagination<>();
        pagination.setPageNumber(paginationBeanParam.getPageNumber() == null ? 1 : paginationBeanParam.getPageNumber());
        pagination.setTotalRecords(recordLabelMapper.countAll(cpId));
        pagination.setPageSize(paginationBeanParam.getPageSize() == null ? pagination.getTotalRecords() : paginationBeanParam.getPageSize());
        pagination.setTotalPages(pagination.getPageSize() == null ? 1 : (int)Math.ceil(pagination.getTotalRecords() / (double) pagination.getPageSize()));

        
        List<RecordLabel> recordLabelList = recordLabelMapper.getAll(
        		cpId, paginationBeanParam.getLimit(), paginationBeanParam.getOffset());

        pagination.setList(recordLabelList.stream().map(a -> {

            try {
                return recordLabelResponseBuilder.build(a);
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
    public ApiResponse<RecordLabel> getById(
            @ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.ID) long id
            ) throws Exception {

        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList("id="+id), ',')
        );

        ApiResponse<RecordLabel> response = new ApiResponse<>();

        RecordLabel selected = recordLabelMapper.getById(id);

        response.setData(recordLabelResponseBuilder.build(selected));

        logger.info("Return from method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                response.toString());

        return response;

    }
    
    @GET
    @Path("/filter")
    public ApiResponse<ApiPagination<RecordLabel>> getFiltered(
            @ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
            @BeanParam PaginationBeanParam paginationBeanParam,
            @ApiParam(required = false, value="filter by id / name")
            @QueryParam("keyword") String keyword
            ) throws Exception {

        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                		paginationBeanParam.toString(),
                		"keyword="+keyword
                		),',')
        );
        ApiResponse<ApiPagination<RecordLabel>> response = new ApiResponse<>();
        ApiPagination<RecordLabel> pagination = new ApiPagination<>();
        if(keyword==null || keyword.isEmpty()) {
        	keyword = null;
        }
        Integer cpId = cpIdHttpServletAttributeExtractor.retrieveCpIdFromHttpServlet();
        pagination.setPageNumber(paginationBeanParam.getPageNumber() == null ? 1 : paginationBeanParam.getPageNumber());
        pagination.setTotalRecords(recordLabelMapper.countFiltered(keyword, cpId));
        pagination.setPageSize(paginationBeanParam.getPageSize() == null ? pagination.getTotalRecords() : paginationBeanParam.getPageSize());
        pagination.setTotalPages(pagination.getPageSize() == null ? 1 : (int)Math.ceil(pagination.getTotalRecords() / (double) pagination.getPageSize()));
        
        List<RecordLabel> recordLabelList = recordLabelMapper.getFiltered(keyword, cpId, paginationBeanParam.getLimit(), paginationBeanParam.getOffset());

        pagination.setList(recordLabelList.stream().map(c -> {
            try {
                return recordLabelResponseBuilder.build(c);
            }
            catch (Exception e){
                throw new RuntimeException(e);
            }
        }).collect(Collectors.toList()));
        response.setData(pagination);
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

        RecordLabel recordLabel = recordLabelMapper.getById(id);

        String actualFileName = FileNameResolver.resolveFileName(recordLabel.getPromptFile());

        File actualFile = new File(actualFileName);

        if(!actualFile.exists()){
            throw new FileMissingException().set(ApiException.Metadata.FILE_NAME, recordLabel.getPromptFile());
        }

        InputStream promptFileInputStream = new FileInputStream(actualFile);

        ApiRawFileHolder apiRawFileHolder = new ApiRawFileHolder();

        apiRawFileHolder.setContentType(URLConnection.guessContentTypeFromName(recordLabel.getPromptFile()));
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
        response.setData(promptTempFileHandler.getTempPromptFile(MusicSuiteConstants.RECORD_LABEL_PROMPT_PATH, languageId, tempFileId));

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

            RecordLabel selected = recordLabelMapper.getByName(name);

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


    private ApiResponse<Boolean> validateInsert(String referenceId,
                                                RecordLabelBeanParam recordLabelBeanParam
    ) throws Exception {

        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        recordLabelBeanParam.toString()
                ), ',')
        );

        ApiResponse<Boolean> response = new ApiResponse<>();
        response.setData(true);

        this.validateName(referenceId, recordLabelBeanParam.getName(), null);
        this.validateTranslationNames(referenceId, recordLabelBeanParam.getTranslationNames());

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
            @BeanParam RecordLabelBeanParam recordLabelBeanParam
            ) throws Exception {

        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        recordLabelBeanParam.toString()
                ), ',')
        );

        ApiResponse<Long> response = new ApiResponse<>();
        boolean isSuccess = this.validateInsert(referenceId, recordLabelBeanParam).getData();

        if(isSuccess){

            RecordLabel recordLabel = new RecordLabel();
            recordLabel.setId(recordLabelMapper.getNextId());
            recordLabel.setName(recordLabelBeanParam.getName());
            
            if (recordLabelBeanParam.getContentProviderId() != null) {
            	recordLabel.setContentProviderId(recordLabelBeanParam.getContentProviderId());
            }

            if(recordLabelBeanParam.getTranslationNames() != null && !recordLabelBeanParam.getTranslationNames().isEmpty()){
                recordLabel.setTranslationList(TranslationNamesBatchExtractor.extractTranslationNames(recordLabelBeanParam.getTranslationNames()));
            }
            
        	recordLabel.setCreatedBy((String)MDC.get("_username"));
        	recordLabel.setLastModifiedBy((String)MDC.get("_username"));

            promptTempFileHandler.saveTempFileAsActualPromptFile(recordLabelBeanParam.getPromptTempFileIds(),
                    MusicSuiteConstants.RECORD_LABEL_PROMPT_PATH, recordLabel, 0);

            logger.info("Inserting record label: "+recordLabel.toString());

            Long inserted = (long) recordLabelMapper.insert(recordLabel);

            if(inserted > 0){

                if(recordLabel.getTranslationList() != null && !recordLabel.getTranslationList().isEmpty()){

                    inserted = (long) recordLabelTranslationMapper.insertByRecordLabel(recordLabel);

                    if(inserted <= 0){
                        throw new DataRelatedNotModifiedException()
                                .set(ApiException.Metadata.ENTITY_NAME, Translation.class.getSimpleName());
                    }

                }

            }

            response.setData(recordLabel.getId());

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

            tempFileHolder = promptTempFileHandler.insertTempPrompt(
            		MusicSuiteConstants.RECORD_LABEL_PROMPT_PATH,
                    "/record-label", 
                    languageId, 
                    promptBeanParam
                    );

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

        promptTempFileHandler.deleteTempPrompt(MusicSuiteConstants.RECORD_LABEL_PROMPT_PATH, languageId, tempFileId);

        logger.info("Return from method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                response.toString());

        return response;

    }


    private RecordLabel validateId(long id) throws Exception {

        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        "id="+id
                ), ',')
        );

        RecordLabel selected = recordLabelMapper.getById(id);

        if(selected == null){
            throw new IdNotExistedException()
                    .set(ApiException.Metadata.ENTITY_NAME, RecordLabel.class.getSimpleName())
                    .set(ApiException.Metadata.ID, id);
        }

        logger.info("Return from method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                selected);

        return selected;

    }


    private ApiResponse<Boolean> validateUpdate(String referenceId,
                                                long id,
                                                RecordLabelBeanParam recordLabelBeanParam
    ) throws Exception {

        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        "id="+id,
                        recordLabelBeanParam.toString()
                ), ',')
        );

        ApiResponse<Boolean> response = new ApiResponse<>();
        response.setData(true);

        RecordLabel selected = this.validateId(id);

        if(recordLabelBeanParam.getName() != null){
            this.validateName(referenceId, recordLabelBeanParam.getName(), id);
        }

        if(recordLabelBeanParam.getTranslationNames() != null){
            this.validateTranslationNames(referenceId, recordLabelBeanParam.getTranslationNames());
        }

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
            @BeanParam RecordLabelBeanParam recordLabelBeanParam
            ) throws Exception {

        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        "id="+id,
                        recordLabelBeanParam.toString()
                ), ',')
        );
        
        String authUsername = (String)MDC.get("_username");
        logger.debug("authUsername: {}", authUsername);

        ApiResponse<Boolean> response = new ApiResponse<>();
        response.setData(this.validateUpdate(referenceId, id, recordLabelBeanParam).getData());

        if(response.getData() == true){

            RecordLabel selected = recordLabelMapper.getById(id);

            if(recordLabelBeanParam.getName() != null){
                selected.setName(recordLabelBeanParam.getName());
            }

            if(recordLabelBeanParam.getTranslationNames() != null && !recordLabelBeanParam.getTranslationNames().isEmpty()){

                List<Translation> translationEditList = TranslationNamesBatchExtractor.extractTranslationNames(recordLabelBeanParam.getTranslationNames());

                for(Translation tEdit : translationEditList){

                    List<Translation> matched = selected.getTranslationList().stream()
                            .filter(t ->  Objects.equals(t.getLanguage().getId(), tEdit.getLanguage().getId()))
                            .collect(Collectors.toList());

                    if(matched != null && !matched.isEmpty()){

                        Translation translationToEdit = matched.get(0);
                        translationToEdit.setName(tEdit.getName());
                        
                        for(int i = 0 ; i < selected.getTranslationList().size() ; i++) {
                        	if ( Objects.equals(translationToEdit.getLanguage().getId(), selected.getTranslationList().get(i).getLanguage().getId())) {
                        		selected.getTranslationList().set(i, translationToEdit);
                        		break;
                        	}
                        }
                    }
                    else {

                    	if (tEdit.getName() != null && !tEdit.getName().trim().isEmpty()) {
	                        Translation translationToInsert = new Translation();
	                        translationToInsert.setLanguage(tEdit.getLanguage());
	                        translationToInsert.setName(tEdit.getName());
	                        selected.getTranslationList().add(translationToInsert);
                    	}
                    }
                }
            }
            
            selected.setLastModifiedBy(authUsername);

            promptTempFileHandler.saveTempFileAsActualPromptFile(recordLabelBeanParam.getPromptTempFileIds(),
                    MusicSuiteConstants.RECORD_LABEL_PROMPT_PATH, selected, 0);

            logger.info("Updating record label: "+selected.toString());

            int updated = recordLabelMapper.update(selected);

            if(updated > 0){

                if(selected.getTranslationList() != null && !selected.getTranslationList().isEmpty()){

                    List<Translation> translationListToInsert = selected.getTranslationList().stream()
                            .filter(t -> t.getId() == null).collect(Collectors.toList());

                    List<Translation> translationListToUpdate = selected.getTranslationList().stream()
                            .filter(t -> t.getId() != null).collect(Collectors.toList());

                    for(Translation t : translationListToUpdate){
                    	
                    	if (t.getName() == null || t.getName().trim().isEmpty()) {
                    		// TODO: Future enhancement to delete the uploaded physical prompt files
                    		updated = recordLabelTranslationMapper.deleteById(t.getId());
                    	} else {
                    		updated = recordLabelTranslationMapper.update(t);	
                    	}

                        if(updated <= 0){
                            throw new DataRelatedNotModifiedException()
                                    .set(ApiException.Metadata.ENTITY_NAME, Translation.class.getSimpleName());
                        }
                    }

                    if(translationListToInsert != null && !translationListToInsert.isEmpty()){
                        selected.setTranslationList(translationListToInsert);
                        updated = recordLabelTranslationMapper.insertByRecordLabel(selected);

                        if(updated <= 0){
                            throw new DataRelatedNotModifiedException()
                                    .set(ApiException.Metadata.ENTITY_NAME, Translation.class.getSimpleName());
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

        RecordLabel selected = this.validateId(id);

        if(languageId == null){
            throw new IdNotExistedException()
                    .set(ApiException.Metadata.ENTITY_NAME, Language.class.getSimpleName())
                    .set(ApiException.Metadata.ID, languageId);
        }
        else {

            Language language = languageMapper.getById(languageId);

            if(language == null){
                throw new IdNotExistedException()
                        .set(ApiException.Metadata.ENTITY_NAME, Language.class.getSimpleName())
                        .set(ApiException.Metadata.ID, languageId);
            }
//Comment: allow the default language save to translation
//            if(language.getId() == MusicSuiteConstants.DEFAULT_LANGUAGE.getId()){
//                throw new TranslationDefaultLanguageException()
//                        .set(ApiException.Metadata.ID, language.getId());
//            }

            List<Translation> translationList = selected.getTranslationList().stream()
                    .filter(n ->  Objects.equals(n.getLanguage().getId(), language.getId()))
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

        //NOTE: this portion may ended up going back and forth to query record label from db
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

            RecordLabel selected = recordLabelMapper.getById(id);

            Translation translation = new Translation();

            Language language = languageMapper.getById(translationBeanParam.getLanguageId());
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


            logger.info("Inserting translation: "+translation.toString()+", for record label: "+selected.toString());

            int inserted = recordLabelTranslationMapper.insertByRecordLabel(selected);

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

        RecordLabel selected = this.validateId(id);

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

        RecordLabel recordLabel = recordLabelMapper.getById(id);

        Translation selected = recordLabel.getTranslationList().stream()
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

            RecordLabel recordLabel = recordLabelMapper.getById(id);

            Translation selected = recordLabel.getTranslationList().stream()
                    .filter(t -> t.getId() == translationId)
                    .collect(Collectors.toList()).get(0);

            selected.setName(name);

            if(promptBeanParam.getPromptFileContentDisposition() != null){

                String promptFileName = this.getFullPromptPath(recordLabel, selected.getLanguage(), promptBeanParam.getPromptFileContentDisposition());
                selected.getPrompt().setPromptFile(promptFileName);
            }

            if(promptBeanParam.getPromptFileInputStream() != null){
                FileUploader.uploadFile(selected.getPromptFile(), promptBeanParam.getPromptFileInputStream());
            }

            logger.info("Updating record label translation with id: "+translationId+", of record label with id: "+selected.getId());

            int updated = recordLabelTranslationMapper.update(selected);

            response.setData((updated > 0));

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

        RecordLabel selected = recordLabelMapper.getById(id);

        if(selected != null){

            logger.info("Deleting all translation for record label with id: "+selected.getId());

            recordLabelTranslationMapper.deleteByRecordLabelId(selected.getId());

            albumMapper.unassignRecordLabel(selected);

            logger.info("Deleting record label with id: "+selected.getId());

            int deleted = recordLabelMapper.deleteById(selected.getId());

            response.setData(deleted > 0);

        }
        else {
        	throw new IdDeleteException()
        	.set(ApiException.Metadata.ENTITY_NAME, RecordLabel.class.getSimpleName())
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

        RecordLabel selected = recordLabelMapper.getById(id);

        if(selected != null){

            if(selected.getTranslationList().stream()
                    .map(t -> t.getId()).collect(Collectors.toList())
                    .contains(translationId)){

                logger.info("Deleting translation with id: "+translationId+", of record label with id: "+selected.getId());

                int deleted = recordLabelTranslationMapper.deleteById(translationId);

                response.setData(deleted > 0);

            }

        }
        else {
        	throw new IdDeleteException()
        	.set(ApiException.Metadata.ENTITY_NAME, RecordLabel.class.getSimpleName())
        	.set(ApiException.Metadata.ID, id);
        }

        logger.info("Return from method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                response.toString());

        return response;
    }
    
    
	@GET
	@Path("form-field")
	public Map<String, Object> getRecordLabelProfileForms() throws Exception {
		Map<String, Object> returnMap = new HashMap<String, Object>();
		
		returnMap.put("extraLanguageForLanguageTranslationValidation", MusicSuiteConstants.EXTRA_LANGUAGE_FOR_LANGUAGE_TRANSLATION_VALIDATION_LIST);
		returnMap.put("defaultLanguageId", MusicSuiteConstants.DEFAULT_LANGUAGE.getId());
		
		return returnMap;
	}

}
