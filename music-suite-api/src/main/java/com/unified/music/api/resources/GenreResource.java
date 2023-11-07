package com.unified.music.api.resources;

import com.unified.music.api.beanparam.PaginationBeanParam;
import com.unified.music.api.beanparam.PromptBeanParam;
import com.unified.music.api.beanparam.TranslationBeanParam;
import com.unified.music.api.beanparam.genre.GenreBeanParam;
import com.unified.music.api.constants.MusicSuiteConstants;
import com.unified.music.api.exception.ApiException;
import com.unified.music.api.exception.error.DataRelatedNotModifiedException;
import com.unified.music.api.exception.error.FileMissingException;
import com.unified.music.api.exception.error.ReorderIncompleteException;
import com.unified.music.api.exception.fail.*;
import com.unified.music.api.model.ApiPagination;
import com.unified.music.api.model.ApiRawFileHolder;
import com.unified.music.api.model.ApiResponse;
import com.unified.music.api.model.ApiTempFileHolder;
import com.unified.music.api.responsebuilder.genre.GenreResponseBuilder;
import com.unified.music.api.utils.*;
import com.unified.music.api.utils.extractor.FileTypeExtractor;
import com.unified.music.api.utils.extractor.TranslationNamesBatchExtractor;
import com.unified.music.api.utils.resolver.FileNameResolver;
import com.unified.music.api.validator.FileTypeValidator;
import com.unified.music.api.validator.TranslationNamesValidator;
import com.unified.music.core.dao.mapper.*;
import com.unified.music.entities.Translation;
import com.unified.music.entities.genre.Genre;
import com.unified.music.entities.language.Language;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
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
import java.sql.SQLException;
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
@Path("genre")
@Api(value = "Genre Services", produces = MediaType.APPLICATION_JSON_VALUE)
public class GenreResource {

    @Autowired
    private GenreResponseBuilder genreResponseBuilder;

    @Autowired
    private TranslationNamesValidator translationNamesValidator;

    @Autowired
    private GenreMapper genreMapper;

    @Autowired
    private LanguageMapper languageMapper;

    @Autowired
    private GenreTranslationMapper genreTranslationMapper;

    @Autowired
    private AlbumGenreMapper albumGenreMapper;

    @Autowired
    private ArtistGenreMapper artistGenreMapper;

    @Autowired
    private ContentGenreMapper contentGenreMapper;

    @Autowired
    private PromptTempFileHandler promptTempFileHandler;

    private Logger logger = LoggerFactory.getLogger(this.getClass());

    private String getFullPromptPath(Genre genre, FormDataContentDisposition contentDisposition){

        return getFullPromptPath(genre, null, contentDisposition);
    }

    private String getFullPromptPath(Genre genre, Language language, FormDataContentDisposition contentDisposition){

        String path = MusicSuiteConstants.GENRE_PROMPT_PATH + genre.getId();

        if(language != null){
            path = path + "_" + language.getLanguageCode() + "-" + language.getCountryCode();
        }

        return path + "." + FileTypeExtractor.extractFileTypeFromContentDisposition(contentDisposition);

    }

    private String getTempPromptPath(String tempFileId, Language language, FormDataContentDisposition contentDisposition){

        String path = MusicSuiteConstants.GENRE_PROMPT_PATH + tempFileId;

        path = path + "_" + language.getLanguageCode() + "-" + language.getCountryCode();

        if(contentDisposition != null){
            path = path + "." + FileTypeExtractor.extractFileTypeFromContentDisposition(contentDisposition);
        }

        return path;

    }

    private String getTempPromptPath(String tempFileId, Language language){

        return this.getTempPromptPath(tempFileId, language, null);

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
    @ApiOperation("List all genre (optionally by language of contents)")
    public ApiResponse<ApiPagination<Genre>> getAll(
            @ApiParam(required = true) @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
            @ApiParam(required = false) @BeanParam PaginationBeanParam paginationBeanParam,
            @ApiParam(required = false, value = "Language ID to list genre that contains content in given language") 
            @QueryParam("languageId") Long languageId
            ) throws Exception {   	
    	
        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(paginationBeanParam.toString()), ','));

        ApiResponse<ApiPagination<Genre>> response = new ApiResponse<>();

        ApiPagination<Genre> pagination = new ApiPagination<>();
        pagination.setPageNumber(paginationBeanParam.getPageNumber() == null ? 1 : paginationBeanParam.getPageNumber());
        
        if (languageId == null) {
        	pagination.setTotalRecords(genreMapper.countAll());
        } else {
        	pagination.setTotalRecords(genreMapper.countAllByLanguageId(languageId));
        }
        
        pagination.setPageSize(paginationBeanParam.getPageSize() == null ? pagination.getTotalRecords() : paginationBeanParam.getPageSize());
        pagination.setTotalPages(pagination.getPageSize() == null ? 1 : (int)Math.ceil(pagination.getTotalRecords() / (double) pagination.getPageSize()));

        List<Genre> genreList;
        
        if (languageId == null) {
        	genreList = genreMapper.getAll(paginationBeanParam.getLimit(), paginationBeanParam.getOffset());
        	logger.info("getAll called from genre getall");
        } else {
        	genreList = genreMapper.getAllByLanguageId(languageId, paginationBeanParam.getLimit(), paginationBeanParam.getOffset());
        	logger.info("getallbylanguageid called from genre getall");
        }

        pagination.setList(genreList.stream().map(a -> {

            try {
                return genreResponseBuilder.build(a);
            }
            catch (Exception e){
                throw new RuntimeException(e);
            }

        }).collect(Collectors.toList()));

        response.setData(pagination);

        return response;

    }

    //TODO: might need to fix this, should get other genre that no directly related to parent genre
    //example: genre 1, genre 2->1, genre 3->2->1
    // if select parent genre 1, should get both genre 2 and 3,
    // instead of just genre 2
    @GET
    @Path("/parent-genre/{parentGenreId}")
    public ApiResponse<ApiPagination<Genre>> getByParentGenreId(
            @ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
            @ApiParam(required = true)
            @PathParam("parentGenreId") long parentGenreId,
            @BeanParam PaginationBeanParam paginationBeanParam
    ) throws Exception {

        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        "parentGenreId="+parentGenreId,
                        paginationBeanParam.toString()
                ), ',')
        );

        ApiResponse<ApiPagination<Genre>> response = new ApiResponse<>();

        ApiPagination<Genre> pagination = new ApiPagination<>();
        pagination.setPageNumber(paginationBeanParam.getPageNumber() == null ? 1 : paginationBeanParam.getPageNumber());
        pagination.setTotalRecords(genreMapper.countByParentGenreId(parentGenreId));
        pagination.setPageSize(paginationBeanParam.getPageSize() == null ? pagination.getTotalRecords() : paginationBeanParam.getPageSize());
        pagination.setTotalPages(pagination.getPageSize() == null ? 1 : (int)Math.ceil(pagination.getTotalRecords() / (double) pagination.getPageSize()));

        List<Genre> genreList = genreMapper.getByParentGenreId(parentGenreId, paginationBeanParam.getLimit(), paginationBeanParam.getOffset());

        pagination.setList(genreList.stream().map(a -> {

            try {
                return genreResponseBuilder.build(a);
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
    public ApiResponse<Genre> getById(
            @ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.ID) long id
            ) throws Exception {

        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList("id="+id), ',')
        );

        ApiResponse<Genre> response = new ApiResponse<>();

        Genre selected = genreMapper.getById(id);

        response.setData(genreResponseBuilder.build(selected));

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

        Genre genre = genreMapper.getById(id);

        String actualFileName = FileNameResolver.resolveFileName(genre.getPromptFile());

        File actualFile = new File(actualFileName);

        if(!actualFile.exists()){
            throw new FileMissingException().set(ApiException.Metadata.FILE_NAME, genre.getPromptFile());
        }

        InputStream promptFileInputStream = new FileInputStream(actualFile);

        ApiRawFileHolder apiRawFileHolder = new ApiRawFileHolder();

        apiRawFileHolder.setContentType(URLConnection.guessContentTypeFromName(genre.getPromptFile()));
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
        response.setData(promptTempFileHandler.getTempPromptFile(MusicSuiteConstants.GENRE_PROMPT_PATH, languageId, tempFileId));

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

            Genre selected = genreMapper.getByName(name);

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
    @Path("/validate/parentGenreName")
    public ApiResponse<Boolean> validateParentGenreName(
    		@ApiParam(required = true)
    		@HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
    		@ApiParam(required = false)
    		@FormParam("parentGenreName") String parentGenreName) 
    				throws Exception {
        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        "parentGenreName="+parentGenreName
                ), ',')
        );
    	ApiResponse<Boolean> response = new ApiResponse<>();
        response.setData(true);
        
        if (parentGenreName != null && !parentGenreName.isEmpty()) {
            Genre genre = genreMapper.getByName(parentGenreName);
            if (genre == null) {
        		throw new NameInvalidException()
            	.set(ApiException.Metadata.VALUE, parentGenreName);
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
                                                GenreBeanParam genreBeanParam
    ) throws Exception {

        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        genreBeanParam.toString()
                ), ',')
        );

        ApiResponse<Boolean> response = new ApiResponse<>();
        response.setData(true);

        this.validateName(referenceId, genreBeanParam.getName(), null);
        this.validateParentGenreName(referenceId, genreBeanParam.getParentGenreName());
        this.validateTranslationNames(referenceId, genreBeanParam.getTranslationNames());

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
            @BeanParam GenreBeanParam genreBeanParam
            ) throws Exception {

        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        genreBeanParam.toString()
                ), ',')
        );

        ApiResponse<Long> response = new ApiResponse<>();
        boolean isSuccess = this.validateInsert(referenceId, genreBeanParam).getData();

        if(isSuccess == true){

            Genre genre = new Genre();
            genre.setId(genreMapper.getNextId());
            genre.setName(genreBeanParam.getName());
            
            if(genreBeanParam.getParentGenreName() != null && !genreBeanParam.getParentGenreName().isEmpty()) {
            	genre.setParentGenreId(genreMapper.getByName(genreBeanParam.getParentGenreName()).getId());	
            }

            if(genreBeanParam.getTranslationNames() != null && !genreBeanParam.getTranslationNames().isEmpty()){
                genre.setTranslationList(TranslationNamesBatchExtractor.extractTranslationNames(genreBeanParam.getTranslationNames()));
            }

            promptTempFileHandler.saveTempFileAsActualPromptFile(genreBeanParam.getPromptTempFileIds(),
                    MusicSuiteConstants.GENRE_PROMPT_PATH, genre, 0);

            logger.info("Inserting genre: "+genre.toString());

            int inserted = genreMapper.insert(genre);

            if(inserted > 0){
                if(genre.getTranslationList() != null && !genre.getTranslationList().isEmpty()){
                	for (int i = 0 ; i < genre.getTranslationList().size() ; i++) {
                		if (genre.getTranslationList().get(i).getName() != null 
        						&& !genre.getTranslationList().get(i).getName().trim().isEmpty() ) {
                			
                    		inserted = genreTranslationMapper.insert(
                    				genre.getId(), 
                    				genre.getTranslationList().get(i).getLanguage().getId(), 
                    				genre.getTranslationList().get(i).getName(), 
                    				genre.getTranslationList().get(i).getPrompt().getPromptFile()
                    				);
                            if(inserted <= 0){
                                throw new DataRelatedNotModifiedException()
                                        .set(ApiException.Metadata.ENTITY_NAME, Translation.class.getSimpleName());
                            }
                		}
                	}
                }
            }
            response.setData(genre.getId());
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

            tempFileHolder = promptTempFileHandler.insertTempPrompt(MusicSuiteConstants.GENRE_PROMPT_PATH,
                    "/genre", languageId, promptBeanParam);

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

        promptTempFileHandler.deleteTempPrompt(MusicSuiteConstants.GENRE_PROMPT_PATH, languageId, tempFileId);

        logger.info("Return from method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                response.toString());

        return response;

    }


    private Genre validateId(long id) throws Exception {

        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        "id="+id
                ), ',')
        );

        Genre selected = genreMapper.getById(id);

        if(selected == null){
            throw new IdNotExistedException()
                    .set(ApiException.Metadata.ENTITY_NAME, Genre.class.getSimpleName())
                    .set(ApiException.Metadata.ID, id);
        }

        logger.info("Return from method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                selected);

        return selected;

    }


    private ApiResponse<Boolean> validateUpdate(String referenceId,
                                                long id,
                                                GenreBeanParam genreBeanParam
    ) throws Exception {

        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        "id="+id,
                        genreBeanParam.toString()
                ), ',')
        );

        ApiResponse<Boolean> response = new ApiResponse<>();
        response.setData(true);

        Genre selected = this.validateId(id);

        if(genreBeanParam.getName() != null){
            this.validateName(referenceId, genreBeanParam.getName(), id);
        }
        this.validateParentGenreName(referenceId, genreBeanParam.getParentGenreName());
        if(genreBeanParam.getTranslationNames() != null){
            this.validateTranslationNames(referenceId, genreBeanParam.getTranslationNames());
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
            @BeanParam GenreBeanParam genreBeanParam,
            @ApiParam(required = false)
            @FormParam("show") Boolean show
            ) throws Exception {

        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        "id="+id,
                        genreBeanParam.toString(),
                        "show="+show
                ), ',')
        );

        ApiResponse<Boolean> response = new ApiResponse<>();
        response.setData(this.validateUpdate(referenceId, id, genreBeanParam).getData());

        if(response.getData() == true){
            Genre selected = genreMapper.getById(id);
            if(genreBeanParam.getName() != null){
                selected.setName(genreBeanParam.getName());
            }
            if(show != null){
                selected.setShow(show);
            }
            if(genreBeanParam.getParentGenreName() != null && !genreBeanParam.getParentGenreName().isEmpty()) {
            	Genre parentGenre = genreMapper.getByName(genreBeanParam.getParentGenreName());
            	if (parentGenre != null) {
            		selected.setParentGenreId(parentGenre.getId());
            	}
            } else {
            	selected.setParentGenreId(null);
            }

            if(genreBeanParam.getTranslationNames() != null && !genreBeanParam.getTranslationNames().isEmpty()){
                List<Translation> translationEditList = TranslationNamesBatchExtractor.extractTranslationNames(genreBeanParam.getTranslationNames());
                for(Translation tEdit : translationEditList){
                    List<Translation> matched = selected.getTranslationList().stream()
                            .filter(t -> Objects.equals(t.getLanguage().getId(), tEdit.getLanguage().getId()))
                            .collect(Collectors.toList());

                    if(matched != null && !matched.isEmpty()){
                        Translation translationToEdit = matched.get(0);
                        translationToEdit.setName(tEdit.getName());
                        for (int i = 0 ; i < selected.getTranslationList().size() ; i++) {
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

            promptTempFileHandler.saveTempFileAsActualPromptFile(genreBeanParam.getPromptTempFileIds(),
                    MusicSuiteConstants.GENRE_PROMPT_PATH, selected, 0);

            logger.info("Updating genre: "+selected.toString());

            int updated = genreMapper.update(selected);

            if(updated > 0){

                if(selected.getTranslationList() != null && !selected.getTranslationList().isEmpty()){

                    List<Translation> translationListToInsert = selected.getTranslationList().stream()
                            .filter(t -> t.getId() == null).collect(Collectors.toList());

                    List<Translation> translationListToUpdate = selected.getTranslationList().stream()
                            .filter(t -> t.getId() != null).collect(Collectors.toList());

                    for(Translation t : translationListToUpdate){
                    	if (t.getName() == null || t.getName().trim().isEmpty()) {
                    		// TODO: Future enhancement to delete the uploaded physical prompt files
                    		updated = genreTranslationMapper.deleteById(t.getId());
                    	} else {
                    		updated = genreTranslationMapper.update(t);
                    	}
                    	
                        if(updated <= 0){
                            throw new DataRelatedNotModifiedException()
                                    .set(ApiException.Metadata.ENTITY_NAME, Translation.class.getSimpleName());
                        }
                    }

                    if(translationListToInsert != null && !translationListToInsert.isEmpty()){

                        selected.setTranslationList(translationListToInsert);

                        updated = genreTranslationMapper.insertByGenre(selected);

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

    private ApiResponse<Boolean> validateReorder(String referenceId,
                                                 List<Genre> genreList
    ) throws Exception {

        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        genreList.toString()
                ), ',')
        );

        ApiResponse<Boolean> response = new ApiResponse<>();
        response.setData(true);

        Map<Long, Long> mapIdOccurrence = genreList.stream().filter(g -> g != null)
                .flatMap(i -> i.flatten()).collect(Collectors.groupingBy(i -> i.getId(), Collectors.counting()));

        mapIdOccurrence.entrySet().stream().forEach(e -> {

            if(e.getValue() > 1){
                throw new RuntimeException(new TreeInvalidException());
            }
            else {

                try {
                    this.validateId(e.getKey());
                } catch(Exception ex){
                    throw new RuntimeException(ex);
                }

            }

        });

        logger.info("Return from method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                response.toString());

        return response;

    }

    @POST
    @Consumes(MediaType.APPLICATION_JSON_VALUE)
    @Path("/all/reorder")
    public ApiResponse<Boolean> reorderAll(
            @ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
            List<Genre> genreList
    ) throws Exception {

        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        genreList.toString()
                ), ',')
        );

        ApiResponse<Boolean> response = new ApiResponse<>();

        response.setData(this.validateReorder(referenceId, genreList).getData());

        if(response.getData() == true){

            genreMapper.resetDisplayPositionAll();

            genreMapper.resetParentGenreIdAll();

            genreList = genreList.stream().flatMap(i -> i.flatten()).collect(Collectors.toList());

            for(int i = 0; i < genreList.size(); i++){

                Genre listItem = genreList.get(i);

                Genre selected = genreMapper.getById(listItem.getId());
                selected.setDisplayPosition(i+1);

                if(listItem.getParentId() != null){
                    selected.setParentGenreId(listItem.getParentId());
                }

                logger.info("Reordering genre: "+selected.toString());

                int updated = genreMapper.reorder(selected);

                if(updated <= 0){
                    throw new ReorderIncompleteException()
                            .set(ApiException.Metadata.ENTITY_NAME, Genre.class.getSimpleName());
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

        Genre selected = this.validateId(id);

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

            if( Objects.equals(language.getId(), MusicSuiteConstants.DEFAULT_LANGUAGE.getId())){
                throw new TranslationDefaultLanguageException()
                        .set(ApiException.Metadata.ID, language.getId());
            }

            List<Translation> translationList = selected.getTranslationList().stream()
                    .filter(n ->  Objects.equals( n.getLanguage().getId(), language.getId()))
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

        //NOTE: this portion may ended up going back and forth to query genre from db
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

            Genre selected = genreMapper.getById(id);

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

            logger.info("Inserting translation: "+translation.toString()+", for genre: "+selected.toString());

            int inserted = genreTranslationMapper.insertByGenre(selected);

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

        Genre selected = this.validateId(id);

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

        Genre genre = genreMapper.getById(id);

        Translation selected = genre.getTranslationList().stream()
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

            Genre genre = genreMapper.getById(id);

            Translation selected = genre.getTranslationList().stream()
                    .filter(t -> t.getId() == translationId)
                    .collect(Collectors.toList()).get(0);

            selected.setName(name);

            if(promptBeanParam.getPromptFileContentDisposition() != null){

                String promptFileName = this.getFullPromptPath(genre, selected.getLanguage(), promptBeanParam.getPromptFileContentDisposition());
                selected.getPrompt().setPromptFile(promptFileName);
            }

            if(promptBeanParam.getPromptFileInputStream() != null){
                FileUploader.uploadFile(selected.getPromptFile(), promptBeanParam.getPromptFileInputStream());
            }

            logger.info("Updating artist translation with id: "+translationId+", of artist with id: "+selected.getId());

            int updated = genreTranslationMapper.update(selected);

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

        Genre selected = genreMapper.getById(id);

        if(selected != null){

            albumGenreMapper.deleteByGenreId(selected.getId());
            artistGenreMapper.deleteByGenreId(selected.getId());
            contentGenreMapper.deleteByGenreId(selected.getId());

            logger.info("Deleting all translation for genre with id: "+selected.getId());

            genreTranslationMapper.deleteByGenreId(selected.getId());

            genreMapper.unassignParentGenre(selected);

            logger.info("Deleting genre with id: "+selected.getId());

            int deleted = genreMapper.deleteById(selected.getId());

            response.setData(deleted > 0);

        }
        else {
        	throw new IdDeleteException()
        	.set(ApiException.Metadata.ENTITY_NAME, Genre.class.getSimpleName())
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

        Genre selected = genreMapper.getById(id);

        if(selected != null){

            if(selected.getTranslationList().stream()
                    .map(t -> t.getId()).collect(Collectors.toList())
                    .contains(translationId)){

                logger.info("Deleting translation with id: "+translationId+", of genre with id: "+selected.getId());

                int deleted = genreTranslationMapper.deleteById(translationId);

                response.setData(deleted > 0);

            }

        }
        else {
        	throw new IdDeleteException()
        	.set(ApiException.Metadata.ENTITY_NAME, Genre.class.getSimpleName())
        	.set(ApiException.Metadata.ID, id);
        }

        logger.info("Return from method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                response.toString());

        return response;

    }


	@GET
	@Path("form-field")
	public Map<String, Object> getGenreProfileForms() throws Exception {
		Map<String, Object> returnMap = new HashMap<String, Object>();
		
		returnMap.put("defaultLanguageId", MusicSuiteConstants.DEFAULT_LANGUAGE.getId());
		
		return returnMap;
	}
}
