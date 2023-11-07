package com.unified.music.api.resources;

import com.unified.music.api.beanparam.*;
import com.unified.music.api.beanparam.album.AlbumBeanParam;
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
import com.unified.music.api.responsebuilder.album.AlbumResponseBuilder;
import com.unified.music.api.utils.*;
import com.unified.music.api.utils.extractor.ArtistBatchExtractor;
import com.unified.music.api.utils.extractor.CpIdHttpServletAttributeExtractor;
import com.unified.music.api.utils.extractor.FileTypeExtractor;
import com.unified.music.api.utils.extractor.GenreBatchExtractor;
import com.unified.music.api.utils.extractor.TagBatchExtractor;
import com.unified.music.api.utils.extractor.TranslationNamesBatchExtractor;
import com.unified.music.api.utils.resolver.FileNameResolver;
import com.unified.music.api.validator.*;
import com.unified.music.core.dao.mapper.*;
import com.unified.music.entities.Picture;
import com.unified.music.entities.Translation;
import com.unified.music.entities.album.Album;
import com.unified.music.entities.artist.Artist;
import com.unified.music.entities.genre.Genre;
import com.unified.music.entities.language.Language;
import com.unified.music.entities.recordlabel.RecordLabel;
import com.unified.music.entities.tag.Tag;
import com.unified.music.profile.dao.mapper.ProfileDAO;

import io.swagger.annotations.Api;
import io.swagger.annotations.ApiParam;
import org.apache.commons.io.IOUtils;
import org.apache.commons.lang3.StringUtils;
import org.glassfish.jersey.media.multipart.FormDataContentDisposition;
import org.glassfish.jersey.media.multipart.FormDataParam;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.slf4j.MDC;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;
import javax.imageio.ImageIO;
import javax.ws.rs.*;
import java.awt.image.BufferedImage;
import java.io.*;
import java.net.URLConnection;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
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
@Path("album")
@Api(value = "Album Services", produces = MediaType.APPLICATION_JSON_VALUE)
public class AlbumResource {

    @Autowired
    private AlbumResponseBuilder albumResponseBuilder;

    @Autowired
    private GenreBatchValidator genreBatchValidator;

    @Autowired
    private TagBatchValidator tagBatchValidator;

    @Autowired
    private ArtistBatchValidator artistBatchValidator;
    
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

    private String getFullPromptPath(Album album, FormDataContentDisposition contentDisposition){
        return getFullPromptPath(album, null, contentDisposition);
    }

    private String getFullPromptPath(Album album, Language language, FormDataContentDisposition contentDisposition){
        String path = MusicSuiteConstants.ALBUM_PROMPT_PATH + album.getId();
        if(language != null){
            path = path + "_" + language.getLanguageCode() + "-" + language.getCountryCode();
        }
        return path + "." + FileTypeExtractor.extractFileTypeFromContentDisposition(contentDisposition);
    }

    private String getFullPicturePath(Album album, BufferedImage image, FormDataContentDisposition contentDisposition){
        return MusicSuiteConstants.ALBUM_PICTURE_PATH + (album.getId() % 1000) + "/" + album.getId() + "_" + image.getWidth() + "x" + image.getHeight() + "." + FileTypeExtractor.extractFileTypeFromContentDisposition(contentDisposition);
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
    public ApiResponse<ApiPagination<Album>> getAll(
            @ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
            @ApiParam(required = false, value = "language ID of language to filter the artist")
            @QueryParam("languageId") Long languageId,
            @ApiParam(required = false, defaultValue = "false", value = "If the result wants the Album without considering the values of 'display_order', then set to 'false'")
            @QueryParam("filterByDisplayPosition") boolean filterByDisplayPosition,
            @ApiParam(required = false, defaultValue = "false", value = "If the result only wants translated albums with a value in its display position")
            @QueryParam("displayPositionIsNotNull") boolean displayPositionIsNotNull,
            @ApiParam(required = false)
            @QueryParam("keyword") String keyword,
            @ApiParam(required = false, defaultValue = "false", value = "if true will only show published content.")
            @QueryParam("publishedContentOnly") @DefaultValue(value="true") boolean publishedContentOnly,
            @ApiParam(required = false) 
            @QueryParam("albumIdsToExclude") List<Long> albumIdsToExclude,
            @BeanParam PaginationBeanParam paginationBeanParam
            ) throws Exception {        
        
        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                		"languageId="+languageId,
                		"filterByDisplayPosition="+filterByDisplayPosition,
                		"displayPositionIsNotNull="+displayPositionIsNotNull,
                		"keyword="+keyword,
                		"publishedContentOnly="+publishedContentOnly,
                        "albumIdsToExclude="+albumIdsToExclude,
                        paginationBeanParam.toString()
                ), ',')
        );
        
        String res = albumIdsToExclude.stream()
        		.map(Object::toString)
        		.collect(Collectors.joining(","));
        
        return this.getAllByExcludedIds(
        		referenceId, 
        		languageId, 
        		filterByDisplayPosition, 
        		displayPositionIsNotNull, 
        		keyword, 
        		publishedContentOnly, 
        		albumIdsToExclude.size() > 0 ? res : null, 
				paginationBeanParam
				);
    }
    
    
    
    @POST
    @Path("/all-by-excluded-ids")
    public ApiResponse<ApiPagination<Album>> getAllByExcludedIds(
            @ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
            @ApiParam(required = false, value = "language ID of language to filter the artist")
            @QueryParam("languageId") Long languageId,
            @ApiParam(required = false, defaultValue = "false", value = "If the result wants the Album without considering the values of 'display_order', then set to 'false'")
            @QueryParam("filterByDisplayPosition") boolean filterByDisplayPosition,
            @ApiParam(required = false, defaultValue = "false", value = "If the result only wants translated albums with a value in its display position")
            @QueryParam("displayPositionIsNotNull") boolean displayPositionIsNotNull,
            @ApiParam(required = false)
            @QueryParam("keyword") String keyword,
            @ApiParam(required = false, defaultValue = "false", value = "if true will only show published content.")
            @QueryParam("publishedContentOnly") @DefaultValue(value="true") boolean publishedContentOnly,
            @ApiParam(required = false) 
            @FormParam("albumIdsToExclude") String albumIdsToExclude,
            @BeanParam PaginationBeanParam paginationBeanParam
            ) throws Exception {        
        
        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                		"languageId="+languageId,
                		"filterByDisplayPosition="+filterByDisplayPosition,
                		"displayPositionIsNotNull="+displayPositionIsNotNull,
                		"keyword="+keyword,
                		"publishedContentOnly="+publishedContentOnly,
                        "albumIdsToExclude="+albumIdsToExclude,
                        paginationBeanParam.toString()
                ), ',')
        );

        ApiResponse<ApiPagination<Album>> response = new ApiResponse<>();

        ApiPagination<Album> pagination = new ApiPagination<>();
        
        if (keyword == null || keyword.isEmpty()) {
        	keyword = "";
        }
        
        List<Long> albumIdsToExcludeArr = new ArrayList<Long>();
        if (albumIdsToExclude == null || albumIdsToExclude.isEmpty()) {
        	albumIdsToExclude = null;
        	albumIdsToExcludeArr = null;
        } else {
        	for (String id: albumIdsToExclude.split(",")) {
        		albumIdsToExcludeArr.add(Long.valueOf(id));
        	}
        }
        
        Integer cpId = cpIdHttpServletAttributeExtractor.retrieveCpIdFromHttpServlet();
        
        List<Album> albumList = Collections.emptyList();
        if(languageId == null){
        	pagination.setTotalRecords(coreDAO.getAlbumMapper().countAll(filterByDisplayPosition, displayPositionIsNotNull, keyword, publishedContentOnly, albumIdsToExcludeArr, cpId));
        	albumList = coreDAO.getAlbumMapper().getAll(filterByDisplayPosition, displayPositionIsNotNull, keyword, publishedContentOnly, albumIdsToExcludeArr, cpId, paginationBeanParam.getLimit(), paginationBeanParam.getOffset());
        }else{
        	pagination.setTotalRecords(coreDAO.getAlbumMapper().countAllByLanguageId(languageId, filterByDisplayPosition, displayPositionIsNotNull, keyword, publishedContentOnly, albumIdsToExcludeArr, cpId));
        	albumList = coreDAO.getAlbumMapper().getAllByLanguageId(languageId, filterByDisplayPosition, displayPositionIsNotNull, keyword, publishedContentOnly, albumIdsToExcludeArr, cpId, paginationBeanParam.getLimit(), paginationBeanParam.getOffset());
        }

        pagination.setPageNumber(paginationBeanParam.getPageNumber() == null ? 1 : paginationBeanParam.getPageNumber());
        pagination.setPageSize(paginationBeanParam.getPageSize() == null ? pagination.getTotalRecords() : paginationBeanParam.getPageSize());
        pagination.setTotalPages(pagination.getPageSize() == null ? 1 : (int)Math.ceil(pagination.getTotalRecords() / (double) pagination.getPageSize()));

        pagination.setList(albumList.stream().map(a -> {

            try {
                return albumResponseBuilder.build(a);
            }
            catch (Exception e){
                throw new RuntimeException(e);
            }

        }).collect(Collectors.toList()));

        response.setData(pagination);

        return response;
    }

    @GET
    @Path("/record-label/{recordLabelId}")
    public ApiResponse<ApiPagination<Album>> getByRecordLabelId(
            @ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
            @ApiParam(required = true)
            @PathParam("recordLabelId") long recordLabelId,
            @BeanParam PaginationBeanParam paginationBeanParam
    ) throws Exception {

        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        "recordLabelId="+recordLabelId,
                        paginationBeanParam.toString()
                ), ',')
        );

        ApiResponse<ApiPagination<Album>> response = new ApiResponse<>();

        ApiPagination<Album> pagination = new ApiPagination<>();
        pagination.setPageNumber(paginationBeanParam.getPageNumber() == null ? 1 : paginationBeanParam.getPageNumber());
        pagination.setTotalRecords(coreDAO.getAlbumMapper().countByRecordLabelId(recordLabelId));
        pagination.setPageSize(paginationBeanParam.getPageSize() == null ? pagination.getTotalRecords() : paginationBeanParam.getPageSize());
        pagination.setTotalPages(pagination.getPageSize() == null ? 1 : (int)Math.ceil(pagination.getTotalRecords() / (double) pagination.getPageSize()));

        List<Album> albumList = coreDAO.getAlbumMapper().getByRecordLabelId(recordLabelId, paginationBeanParam.getLimit(), paginationBeanParam.getOffset());

        pagination.setList(albumList.stream().map(a -> {

            try {
                return albumResponseBuilder.build(a);
            }
            catch (Exception e){
                throw new RuntimeException(e);
            }

        }).collect(Collectors.toList()));

        response.setData(pagination);

        return response;

    }


    @GET
    @Path("/artist/{artistId}")
    public ApiResponse<ApiPagination<Album>> getByArtistId(
            @ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
            @ApiParam(required = true)
            @PathParam("artistId") long artistId,
            @ApiParam(required = false, defaultValue = "true", value = "if the result shall only show published album only.")
            @QueryParam("publishedContentOnly") @DefaultValue(value="true") Boolean publishedContentOnly,
            @BeanParam PaginationBeanParam paginationBeanParam
    ) throws Exception {

        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        "artistId="+artistId,
                        "publishedContentOnly="+publishedContentOnly,
                        paginationBeanParam.toString()
                ), ',')
        );

        ApiResponse<ApiPagination<Album>> response = new ApiResponse<>();

        ApiPagination<Album> pagination = new ApiPagination<>();
        pagination.setPageNumber(paginationBeanParam.getPageNumber() == null ? 1 : paginationBeanParam.getPageNumber());
        pagination.setTotalRecords(coreDAO.getAlbumMapper().countByArtistId(artistId, publishedContentOnly));
        pagination.setPageSize(paginationBeanParam.getPageSize() == null ? pagination.getTotalRecords() : paginationBeanParam.getPageSize());
        pagination.setTotalPages(pagination.getPageSize() == null ? 1 : (int)Math.ceil(pagination.getTotalRecords() / (double) pagination.getPageSize()));

        List<Album> albumList = coreDAO.getAlbumMapper().getByArtistId(artistId, publishedContentOnly, paginationBeanParam.getLimit(), paginationBeanParam.getOffset());

        pagination.setList(albumList.stream().map(a -> {

            try {
                return albumResponseBuilder.build(a);
            }
            catch (Exception e){
                throw new RuntimeException(e);
            }

        }).collect(Collectors.toList()));

        response.setData(pagination);

        return response;

    }


    @GET
    @Path("/genre/{genreId}")
    public ApiResponse<ApiPagination<Album>> getByGenreId(
            @ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
            @ApiParam(required = true)
            @PathParam("genreId") long genreId,
            @BeanParam PaginationBeanParam paginationBeanParam
    ) throws Exception {

        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        "genreId="+genreId,
                        paginationBeanParam.toString()
                ), ',')
        );

        ApiResponse<ApiPagination<Album>> response = new ApiResponse<>();

        ApiPagination<Album> pagination = new ApiPagination<>();
        pagination.setPageNumber(paginationBeanParam.getPageNumber() == null ? 1 : paginationBeanParam.getPageNumber());
        pagination.setTotalRecords(coreDAO.getAlbumMapper().countByGenreId(genreId));
        pagination.setPageSize(paginationBeanParam.getPageSize() == null ? pagination.getTotalRecords() : paginationBeanParam.getPageSize());
        pagination.setTotalPages(pagination.getPageSize() == null ? 1 : (int)Math.ceil(pagination.getTotalRecords() / (double) pagination.getPageSize()));

        List<Album> albumList = coreDAO.getAlbumMapper().getByGenreId(genreId, paginationBeanParam.getLimit(), paginationBeanParam.getOffset());

        pagination.setList(albumList.stream().map(a -> {

            try {
                return albumResponseBuilder.build(a);
            }
            catch (Exception e){
                throw new RuntimeException(e);
            }

        }).collect(Collectors.toList()));

        response.setData(pagination);

        return response;

    }

    @GET
    @Path("/tag/{tagId}")
    public ApiResponse<ApiPagination<Album>> getByTagId(
            @ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
            @ApiParam(required = true)
            @PathParam("tagId") long tagId,
            @BeanParam PaginationBeanParam paginationBeanParam
    ) throws Exception {

        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        "tagId="+tagId,
                        paginationBeanParam.toString()
                ), ',')
        );

        ApiResponse<ApiPagination<Album>> response = new ApiResponse<>();

        ApiPagination<Album> pagination = new ApiPagination<>();
        pagination.setPageNumber(paginationBeanParam.getPageNumber() == null ? 1 : paginationBeanParam.getPageNumber());
        pagination.setTotalRecords(coreDAO.getAlbumMapper().countByTagId(tagId));
        pagination.setPageSize(paginationBeanParam.getPageSize() == null ? pagination.getTotalRecords() : paginationBeanParam.getPageSize());
        pagination.setTotalPages(pagination.getPageSize() == null ? 1 : (int)Math.ceil(pagination.getTotalRecords() / (double) pagination.getPageSize()));

        List<Album> albumList = coreDAO.getAlbumMapper().getByTagId(tagId, paginationBeanParam.getLimit(), paginationBeanParam.getOffset());

        pagination.setList(albumList.stream().map(a -> {

            try {
                return albumResponseBuilder.build(a);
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
    public ApiResponse<ApiPagination<Album>> getFiltered(
            @ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
            @BeanParam PaginationBeanParam paginationBeanParam,
            @ApiParam(required = false, value = "filter by id, upcCode, name, translation_name, year_released")
            @QueryParam("keyword") String keyword,
            @ApiParam(required = false, defaultValue = "false", value = "if true will only show published content.")
            @QueryParam("publishedContentOnly") @DefaultValue(value="true") boolean publishedContentOnly,
            @ApiParam(required = false)
            @QueryParam("orderedOnly") Boolean orderedOnly,
            @ApiParam(required = false)
            @QueryParam("orderByDisplayPosition") Boolean orderByDisplayPosition,
            @ApiParam(required = false, defaultValue = "false", value = "if true will search latest data, and will response slower.")
            @QueryParam("realTimeSearch") @DefaultValue(value="false") boolean realTimeSearch
    ) throws Exception {

        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        paginationBeanParam.toString(),
                        "keyword="+keyword,
                        "publishedContentOnly="+publishedContentOnly,
                        "orderedOnly="+orderedOnly,
                        "orderByDisplayPosition="+orderByDisplayPosition,
                        "realTimeSearch="+realTimeSearch
                ), ','));

        ApiResponse<ApiPagination<Album>> response = new ApiResponse<>();
        
        if(keyword == null || keyword.isEmpty()) {
        	keyword = null;
        }
        
        Integer cpId = cpIdHttpServletAttributeExtractor.retrieveCpIdFromHttpServlet();

        ApiPagination<Album> pagination = new ApiPagination<>();
        pagination.setPageNumber(paginationBeanParam.getPageNumber() == null ? 1 : paginationBeanParam.getPageNumber());
        pagination.setTotalRecords(coreDAO.getAlbumMapper().countFiltered(keyword, publishedContentOnly, orderedOnly, realTimeSearch, cpId));
        pagination.setPageSize(paginationBeanParam.getPageSize() == null ? pagination.getTotalRecords() : paginationBeanParam.getPageSize());
        pagination.setTotalPages(pagination.getPageSize() == null ? 1 : (int)Math.ceil(pagination.getTotalRecords() / (double) pagination.getPageSize()));

        List<Album> albumList = coreDAO.getAlbumMapper().getFiltered(keyword, publishedContentOnly, orderedOnly, orderByDisplayPosition, realTimeSearch, cpId, paginationBeanParam.getLimit(), paginationBeanParam.getOffset());

        pagination.setList(albumList.stream().map(c -> {
            try {
                return albumResponseBuilder.build(c);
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
    public ApiResponse<Album> getById(
            @ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.ID) long id
            ) throws Exception {

        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList("id="+id), ',')
        );

        ApiResponse<Album> response = new ApiResponse<>();

        Album selected = coreDAO.getAlbumMapper().getById(id);
        
        response.setData(albumResponseBuilder.build(selected));

        logger.info("Return from method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(), response);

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

        Album album = coreDAO.getAlbumMapper().getById(id);

        String actualFileName = FileNameResolver.resolveFileName(album.getPromptFile());

        File actualFile = new File(actualFileName);

        if(!actualFile.exists()){
            throw new FileMissingException().set(ApiException.Metadata.FILE_NAME, album.getPromptFile());
        }

        InputStream promptFileInputStream = new FileInputStream(actualFile);

        ApiRawFileHolder apiRawFileHolder = new ApiRawFileHolder();

        apiRawFileHolder.setContentType(URLConnection.guessContentTypeFromName(album.getPromptFile()));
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
        response.setData(promptTempFileHandler.getTempPromptFile(MusicSuiteConstants.ALBUM_PROMPT_PATH, languageId, tempFileId));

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
            @FormParam("excludeId") Long excludeId,
            @ApiParam(required = false)
            @FormParam("artistIds") String artistIds
            ) throws Exception {

        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        "name="+name,
                        "excludeId="+excludeId,
                        "artistIds="+artistIds
                ), ',')
        );

        ApiResponse<Boolean> response = new ApiResponse<>();
        response.setData(true);
        
        if(name == null || name.isEmpty()){
            throw new NameInvalidException()
                    .set(ApiException.Metadata.VALUE, name);
        } else {
        	if(artistIds == null) {
        		int matchCount = this.coreDAO.getAlbumMapper().countByNameAndExcludeId(name, excludeId);
        		if(matchCount > 0) {
        			// duplicate
        			throw new NameInvalidException()
                	.set(ApiException.Metadata.VALUE, name);
        		}
        	}else {
        		List<String> artistIdStringList = Arrays.asList(artistIds.split(","));
        		
        		for (String artistIdStr : artistIdStringList) {
        			if( !StringUtils.isNumeric(artistIdStr)) {
        				throw new IdNotExistedException()
                        .set(ApiException.Metadata.ENTITY_NAME, Artist.class.getSimpleName())
                        .set(ApiException.Metadata.ID, artistIdStr);
        			}else {
        				long artistId = Long.valueOf(artistIdStr);
    					
    					if(coreDAO.getArtistMapper().getById(artistId) == null) {
    						throw new IdNotExistedException()
                            .set(ApiException.Metadata.ENTITY_NAME, Artist.class.getSimpleName())
                            .set(ApiException.Metadata.ID, artistId);
    					}else {
    						int matchCount = this.coreDAO.getAlbumMapper().countByNameArtistAndExcludeId(name, artistId, excludeId);
    		        		if(matchCount > 0) {
    		        			// duplicate
    		        			throw new NameInvalidException()
    		                	.set(ApiException.Metadata.VALUE, name);
    		        		}
    					}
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
    @Path("/validate/recordLabelId")
    public ApiResponse<Boolean> validateRecordLabelId(
            @ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
            @ApiParam(required = false)
            @FormParam("recordLabelId") Long recordLabelId
    ) throws Exception {

        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        "recordLabelId="+recordLabelId
                ), ',')
        );

        ApiResponse<Boolean> response = new ApiResponse<>();
        response.setData(true);

        if(recordLabelId != null){

            RecordLabel recordLabel = coreDAO.getRecordLabelMapper().getById(recordLabelId);

            if(recordLabel == null){
                throw new IdNotExistedException()
                        .set(ApiException.Metadata.ENTITY_NAME, RecordLabel.class.getSimpleName())
                        .set(ApiException.Metadata.ID, recordLabelId);
            }

        }

        logger.info("Return from method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(), response);

        return response;

    }


    @POST
    @Consumes(MediaType.APPLICATION_FORM_URLENCODED_VALUE)
    @Path("/validate/genreIds")
    public ApiResponse<Boolean> validateGenreIds(
            @ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
            @ApiParam(required = false)
            @FormParam("genreIds") String genreIds
    ) throws Exception {

        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        "genreIds="+genreIds
                ), ',')
        );

        ApiResponse<Boolean> response = new ApiResponse<>();
        response.setData(true);

        if(genreIds != null){
            genreBatchValidator.validateIds(genreIds);
        }

        logger.info("Return from method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(), response);

        return response;

    }



    @POST
    @Consumes(MediaType.APPLICATION_FORM_URLENCODED_VALUE)
    @Path("/validate/tagNames")
    public ApiResponse<Boolean> validateTagNames(
            @ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
            @ApiParam(required = false)
            @FormParam("tagNames") String tagNames
    ) throws Exception {

        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        "tagNames="+tagNames
                ), ',')
        );

        ApiResponse<Boolean> response = new ApiResponse<>();
        response.setData(true);

        if(tagNames != null){
            tagBatchValidator.validateNames(tagNames);
        }

        logger.info("Return from method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(), response);

        return response;

    }


    @POST
    @Consumes(MediaType.APPLICATION_FORM_URLENCODED_VALUE)
    @Path("/validate/artistIds")
    public ApiResponse<Boolean> validateArtistIds(
            @ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
            @ApiParam(required = false)
            @FormParam("artistIds") String artistIds
    ) throws Exception {

        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        "artistIds="+artistIds
                ), ',')
        );

        ApiResponse<Boolean> response = new ApiResponse<>();
        response.setData(true);

        if(artistIds != null){
            artistBatchValidator.validateIds(artistIds);
        }

        logger.info("Return from method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(), response);

        return response;

    }


    public ApiResponse<Boolean> validateInsert(String referenceId,
                                               AlbumBeanParam albumBeanParam
    ) throws Exception {

        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        albumBeanParam.toString()
                ), ',')
        );

        ApiResponse<Boolean> response = new ApiResponse<>();
        response.setData(true);

        this.validateName(referenceId, albumBeanParam.getName(), null, albumBeanParam.getArtistIds());
        this.validateTranslationNames(referenceId, albumBeanParam.getTranslationNames());
        this.validateRecordLabelId(referenceId, albumBeanParam.getRecordLabelId());
        this.validateGenreIds(referenceId, albumBeanParam.getGenreIds());
        this.validateTagNames(referenceId, albumBeanParam.getTagNames());
        this.validateArtistIds(referenceId, albumBeanParam.getArtistIds());
        
//      Allow duplication on UPC code when insert
//    	this.validateUpcCode(referenceId, albumBeanParam.getUpcCode());


        logger.info("Return from method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(), response);

        return response;

    }


    @POST
    @Consumes(MediaType.APPLICATION_FORM_URLENCODED_VALUE)
    public ApiResponse<Long> insert(
            @ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
            @BeanParam AlbumBeanParam albumBeanParam
            ) throws Exception {

        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        albumBeanParam.toString()
                ), ',')
        );

        ApiResponse<Long> response = new ApiResponse<>();
        boolean isSuccess = this.validateInsert(referenceId, albumBeanParam).getData();

        String authUsername = (String)MDC.get("_username");
        
        if(isSuccess == true){

            Album album = new Album();
            album.setId(coreDAO.getAlbumMapper().getNextId());
            album.setName(albumBeanParam.getName());
            if (albumBeanParam.getContentProviderId() != null) {
            	album.setContentProviderId(albumBeanParam.getContentProviderId());
            }

            if(albumBeanParam.getTranslationNames() != null && !albumBeanParam.getTranslationNames().isEmpty()){
                album.setTranslationList(TranslationNamesBatchExtractor.extractTranslationNames(albumBeanParam.getTranslationNames()));
            }

            if (albumBeanParam.getDescription() != null) {
            	album.setDescription(albumBeanParam.getDescription());	
            } else {
            	album.setDescription("");
            }
            
            if(albumBeanParam.getUpcCode() != null){
                album.setUpcCode(albumBeanParam.getUpcCode());
            } else {
            	album.setUpcCode("");
            }

            if(albumBeanParam.getRecommended() != null){
                album.setRecommended(albumBeanParam.getRecommended());
            }

            album.setYearReleased(albumBeanParam.getYearReleased());

            if(albumBeanParam.getRecordLabelId() != null){
                RecordLabel recordLabel = new RecordLabel();
                recordLabel.setId(albumBeanParam.getRecordLabelId());
                album.setRecordLabel(recordLabel);
            }

            if(albumBeanParam.getGenreIds() != null && !albumBeanParam.getGenreIds().isEmpty()){
                album.setGenreList(GenreBatchExtractor.extractIds(albumBeanParam.getGenreIds()));
            }

            if(albumBeanParam.getTagNames() != null && !albumBeanParam.getTagNames().isEmpty()){
                album.setTagList(TagBatchExtractor.extractNames(albumBeanParam.getTagNames()));
            }

            if(albumBeanParam.getArtistIds() != null && !albumBeanParam.getArtistIds().isEmpty()){
                album.setArtistList(ArtistBatchExtractor.extractFromIds(albumBeanParam.getArtistIds()));
            }

            album.setCreatedBy(authUsername);

            promptTempFileHandler.saveTempFileAsActualPromptFile(albumBeanParam.getPromptTempFileIds(),
                    MusicSuiteConstants.ALBUM_PROMPT_PATH, album,0);
            
            logger.info("Inserting album: "+album.toString());

            int inserted = coreDAO.getAlbumMapper().insert(album);

            if(inserted > 0){

                if(album.getAlbumGenreList() != null && !album.getAlbumGenreList().isEmpty()){

                    inserted = coreDAO.getAlbumGenreMapper().insertByAlbum(album);

                    if(inserted <= 0){
                        throw new DataRelatedNotModifiedException()
                                .set(ApiException.Metadata.ENTITY_NAME, Genre.class.getSimpleName());
                    }
                }

                if(album.getAlbumTagList() != null && !album.getAlbumTagList().isEmpty()){

                    album.getAlbumTagList().stream().forEach(t -> {

                        try {

                            //query tag by name, if existed assign id, if not existed insert and assign id
                            Tag tagByName = coreDAO.getTagMapper().getByName(t.getTag().getName());

                            if(tagByName != null){
                                t.getTag().setId(tagByName.getId());
                            }
                            else {

                                int tagInserted = coreDAO.getTagMapper().insert(t.getTag());

                                if(tagInserted <= 0){
                                    throw new RuntimeException(new DataRelatedNotModifiedException()
                                            .set(ApiException.Metadata.ENTITY_NAME, Tag.class.getSimpleName()));
                                }

                            }

                        } catch(Exception e){
                            throw new RuntimeException(new DataRelatedNotModifiedException()
                                    .set(ApiException.Metadata.ENTITY_NAME, Tag.class.getSimpleName()));
                        }

                    });

                    inserted = coreDAO.getAlbumTagMapper().insertByAlbum(album);

                    if(inserted <= 0){
                        throw new DataRelatedNotModifiedException()
                                .set(ApiException.Metadata.ENTITY_NAME, Tag.class.getSimpleName());
                    }

                }

                if(album.getAlbumArtistList() != null && !album.getAlbumArtistList().isEmpty()){

                    inserted = coreDAO.getAlbumArtistMapper().insertByAlbum(album);

                    if(inserted <= 0){
                        throw new DataRelatedNotModifiedException()
                                .set(ApiException.Metadata.ENTITY_NAME, Artist.class.getSimpleName());
                    }

                }


                if(album.getTranslationList() != null && !album.getTranslationList().isEmpty()){

                    inserted = coreDAO.getAlbumTranslationMapper().insertByAlbum(album);

                    if(inserted <= 0){
                        throw new DataRelatedNotModifiedException()
                                .set(ApiException.Metadata.ENTITY_NAME, Translation.class.getSimpleName());
                    }

                }


            }

            response.setData(album.getId());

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

            tempFileHolder = promptTempFileHandler.insertTempPrompt(
            		MusicSuiteConstants.ALBUM_PROMPT_PATH,
                    "/album", 
                    languageId, 
                    promptBeanParam
                    );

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

        promptTempFileHandler.deleteTempPrompt(MusicSuiteConstants.ALBUM_PROMPT_PATH, languageId, tempFileId);

        logger.info("Return from method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(), response);

        return response;

    }



    private Album validateId(long id) throws Exception {

        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        "id="+id
                ), ',')
        );

        Album selected = coreDAO.getAlbumMapper().getById(id);

        if(selected == null){
            throw new IdNotExistedException()
                    .set(ApiException.Metadata.ENTITY_NAME, Album.class.getSimpleName())
                    .set(ApiException.Metadata.ID, id);
        }

        logger.info("Return from method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                selected);

        return selected;

    }


    private ApiResponse<Boolean> validateReorder(String referenceId,
                                                 List<Album> albumList
    ) throws Exception {

        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        albumList.toString()
                ), ',')
        );

        ApiResponse<Boolean> response = new ApiResponse<>();
        response.setData(true);

        albumList.stream().filter(i -> i != null).forEach(i -> {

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
            @ApiParam(required = false, value = "Language ID of language re-order album")
            @QueryParam("languageId") Long languageId,
            List<Album> albumList
    ) throws Exception {

        logger.info("Start method: {}. languageId = {}, albumList = {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                languageId, 
                StringUtils.join(Arrays.asList(
                        albumList.toString()
                ), ',')
        );

        ApiResponse<Boolean> response = new ApiResponse<>();

        response.setData(this.validateReorder(referenceId, albumList).getData());

        if(response.getData() == true){

        	if(languageId == null){
        		coreDAO.getAlbumMapper().resetDisplayPositionAll();
        	}else{
        		coreDAO.getAlbumTranslationMapper().resetDisplayOrderByLanguageId(languageId);
        	}
            

            for(int displayOrder = 1; displayOrder <= albumList.size(); displayOrder++){

                Album listItem = albumList.get(displayOrder-1);

                Album selected = coreDAO.getAlbumMapper().getById(listItem.getId());
                selected.setDisplayPosition(displayOrder);

                logger.info("Reordering album: "+selected.toString());

                int updated= -1;
                if(languageId == null){
                	updated = coreDAO.getAlbumMapper().reorder(selected);
                }else{
                	updated = coreDAO.getAlbumTranslationMapper().reorderByLanguageId(
                			selected.getId(), languageId, displayOrder);
                }
                if(updated <= 0){
                    throw new ReorderIncompleteException()
                            .set(ApiException.Metadata.ENTITY_NAME, Album.class.getSimpleName());
                }

            }

        }

        logger.info("Return from method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(), response);

        return response;

    }


    //TODO revise do we really need this method?
//    private ApiResponse<Boolean> validateUpdate(String referenceId,
//                                                long id,
//                                                AlbumBeanParam albumBeanParam
//            ) throws Exception {
//
//        logger.info("Start method: {}. {}",
//                new Object(){}.getClass().getEnclosingMethod().getName(),
//                StringUtils.join(Arrays.asList(
//                        "id="+id,
//                        albumBeanParam.toString()
//                ), ',')
//        );
//
//        ApiResponse<Boolean> response = new ApiResponse<>();
//        response.setData(true);
//
//        Album selected = this.validateId(id);
//
//        if(albumBeanParam.getName() != null){
//            this.validateName(referenceId, albumBeanParam.getName(), id, albumBeanParam.getArtistIds());
//        }
//
//        if(albumBeanParam.getTranslationNames() != null){
//            this.validateTranslationNames(referenceId, albumBeanParam.getTranslationNames());
//        }
//
//        if(albumBeanParam.getRecordLabelId() != null){
//            this.validateRecordLabelId(referenceId, albumBeanParam.getRecordLabelId());
//        }
//
//        if(albumBeanParam.getGenreIds() != null){
//            this.validateGenreIds(referenceId, albumBeanParam.getGenreIds());
//        }
//
//        if(albumBeanParam.getTagNames() != null){
//            this.validateTagNames(referenceId, albumBeanParam.getTagNames());
//        }
//
//        if(albumBeanParam.getArtistIds() != null){
//            this.validateArtistIds(referenceId, albumBeanParam.getArtistIds());
//        }
//        
//        if(albumBeanParam.getUpcCode() != null){
//        	this.validateUpcCode(referenceId, albumBeanParam.getUpcCode());
//        }
//        
//
//        logger.info("Return from method: {}. {}",
//                new Object(){}.getClass().getEnclosingMethod().getName(),
//                response.toString());
//
//        return response;
//
//    }
    
    @PUT
    @Consumes(MediaType.APPLICATION_FORM_URLENCODED_VALUE)
    @Path("/{"+MusicSuiteConstants.ID+"}")
    public ApiResponse<Boolean> update(
            @ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.ID) long id,
            @BeanParam AlbumBeanParam albumBeanParam,
            @ApiParam(required = false)
            @FormParam("show") Boolean show,
            @ApiParam(required = false, value="Empty this field will set data to null")
            @FormParam("displayPosition") Integer displayPosition
            ) throws Exception {

        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        "id="+id,
                        albumBeanParam.toString(),
                        "show="+show,
                        "displayPosition="+displayPosition
                ), ',')
        );

        ApiResponse<Boolean> response = new ApiResponse<>();
        response.setData(true);//this.validateUpdate(referenceId, id, albumBeanParam).getData());

        String authUsername = (String)MDC.get("_username");
        logger.debug("authUsername: {}", authUsername);
        
        if(response.getData() == true){

            Album selected = coreDAO.getAlbumMapper().getById(id);

            if(albumBeanParam.getName() != null){
                selected.setName(albumBeanParam.getName());
            }
            
            if (albumBeanParam.getDescription() != null) {
            	selected.setDescription(albumBeanParam.getDescription());	
            }
            
            if(albumBeanParam.getUpcCode() != null) {
            	selected.setUpcCode(albumBeanParam.getUpcCode());
            }
            
            if(albumBeanParam.getRecommended() != null){
                selected.setRecommended(albumBeanParam.getRecommended());
            }
            
            if(albumBeanParam.getYearReleased() != null) {
            	selected.setYearReleased(albumBeanParam.getYearReleased());
            }
            
            if(show != null){
                selected.setShow(show);
            }
            
            // This one needs to be removed because after updated the Album, 
            // the display_position value in 'album' table will be null,
            // if it exists in Featured Albums it will be removed
            // selected.setDisplayPosition(displayPosition);

            if(albumBeanParam.getRecordLabelId() != null){
                RecordLabel recordLabel = new RecordLabel();
                recordLabel.setId(albumBeanParam.getRecordLabelId());
                selected.setRecordLabel(recordLabel);
            }

            if(albumBeanParam.getGenreIds() != null && !albumBeanParam.getGenreIds().isEmpty()){
                selected.setGenreList(GenreBatchExtractor.extractIds(albumBeanParam.getGenreIds()));
            }
            else {
                selected.setGenreList(null);
            }

            if(albumBeanParam.getTagNames() != null && !albumBeanParam.getTagNames().isEmpty()){
                selected.setTagList(TagBatchExtractor.extractNames(albumBeanParam.getTagNames()));
            }
            else {
                selected.setTagList(null);
            }

            if(albumBeanParam.getArtistIds() != null && !albumBeanParam.getArtistIds().isEmpty()){
                selected.setArtistList(ArtistBatchExtractor.extractFromIds(albumBeanParam.getArtistIds()));
            }
            else {
                selected.setArtistList(null);
            }

            if(albumBeanParam.getTranslationNames() != null && !albumBeanParam.getTranslationNames().isEmpty()){

                List<Translation> translationEditList = TranslationNamesBatchExtractor.extractTranslationNames(albumBeanParam.getTranslationNames());

                for(Translation tEdit : translationEditList){

                    List<Translation> matched = selected.getTranslationList().stream()
                            .filter(t -> Objects.equals(t.getLanguage().getId(), tEdit.getLanguage().getId()))
                            .collect(Collectors.toList());

                    if(matched != null && !matched.isEmpty()){

                        Translation translationToEdit = matched.get(0);
                        translationToEdit.setName(tEdit.getName());
  
                        for(int i = 0 ; i < selected.getTranslationList().size() ; i++) {
                        	if (Objects.equals(translationToEdit.getLanguage().getId(), selected.getTranslationList().get(i).getLanguage().getId())) {
                        		selected.getTranslationList().set(i, translationToEdit);
                        		break;
                        	}
                        }
                    }
                    else {
                    	
                    	if (tEdit.getName() != null && !tEdit.getName().isEmpty() && tEdit.getName().trim().length() > 0) {
                            Translation translationToInsert = new Translation();
                            translationToInsert.setLanguage(tEdit.getLanguage());
                            translationToInsert.setName(tEdit.getName());
                            selected.getTranslationList().add(translationToInsert);
                    	}
                    }
                }
            }
            
            selected.setLastModifiedBy(authUsername);

            promptTempFileHandler.saveTempFileAsActualPromptFile(
            		albumBeanParam.getPromptTempFileIds(),
                    MusicSuiteConstants.ALBUM_PROMPT_PATH, 
                    selected, 
                    0);


            logger.info("Updating album: {}", selected.toString());

            int updated = coreDAO.getAlbumMapper().update(selected);

            if(updated > 0){

                coreDAO.getAlbumGenreMapper().deleteByAlbumId(selected.getId());

                if(selected.getAlbumGenreList() != null && !selected.getAlbumGenreList().isEmpty()){

                    updated = coreDAO.getAlbumGenreMapper().insertByAlbum(selected);

                    if(updated <= 0){
                        throw new DataRelatedNotModifiedException()
                                .set(ApiException.Metadata.ENTITY_NAME, Genre.class.getSimpleName());
                    }
                }

                coreDAO.getAlbumTagMapper().deleteByAlbumId(selected.getId());

                if(selected.getAlbumTagList() != null && !selected.getAlbumTagList().isEmpty()){

                    selected.getAlbumTagList().stream().forEach(t -> {

                        try {
                            //query tag by name, if existed assign id, if not existed insert and assign id
                            Tag tagByName = coreDAO.getTagMapper().getByName(t.getTag().getName());

                            if(tagByName != null){
                                t.getTag().setId(tagByName.getId());
                            }
                            else {

                                int tagInserted = coreDAO.getTagMapper().insert(t.getTag());

                                if(tagInserted <= 0){
                                    throw new RuntimeException(new DataRelatedNotModifiedException()
                                            .set(ApiException.Metadata.ENTITY_NAME, Tag.class.getSimpleName()));
                                }
                            }
                        } catch(Exception e){
                            throw new RuntimeException(new DataRelatedNotModifiedException()
                                    .set(ApiException.Metadata.ENTITY_NAME, Tag.class.getSimpleName()));
                        }
                    });


                    updated = coreDAO.getAlbumTagMapper().insertByAlbum(selected);

                    if(updated <= 0){
                        throw new DataRelatedNotModifiedException()
                                .set(ApiException.Metadata.ENTITY_NAME, Tag.class.getSimpleName());
                    }
                }

                 coreDAO.getAlbumArtistMapper().deleteByAlbumId(selected.getId());

                if(selected.getAlbumArtistList() != null && !selected.getAlbumArtistList().isEmpty()){

                    updated = coreDAO.getAlbumArtistMapper().insertByAlbum(selected);

                    if(updated <= 0){
                        throw new DataRelatedNotModifiedException()
                                .set(ApiException.Metadata.ENTITY_NAME, Artist.class.getSimpleName());
                    }
                }

                if(selected.getTranslationList() != null && !selected.getTranslationList().isEmpty()){

                    List<Translation> translationListToInsert = selected.getTranslationList().stream()
                            .filter(t -> t.getId() == null).collect(Collectors.toList());

                    List<Translation> translationListToUpdate = selected.getTranslationList().stream()
                            .filter(t -> t.getId() != null).collect(Collectors.toList());

                    for(Translation t : translationListToUpdate){

                    	if (t.getName() == null || t.getName().trim().isEmpty()) {
                  
                    		// TODO: Future enhancement to delete the uploaded physical prompt files
                    		updated = coreDAO.getAlbumTranslationMapper().deleteById(t.getId());
                    	} else {
                    		updated = coreDAO.getAlbumTranslationMapper().update(t);	
                    	}
                        
                        if(updated <= 0){
                            throw new DataRelatedNotModifiedException()
                                    .set(ApiException.Metadata.ENTITY_NAME, Translation.class.getSimpleName());
                        }
                    }

                    if(translationListToInsert != null && !translationListToInsert.isEmpty()){

                        selected.setTranslationList(translationListToInsert);

                        updated = coreDAO.getAlbumTranslationMapper().insertByAlbum(selected);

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

        Album selected = this.validateId(id);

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
// Comment: allow the default language save to translation
//            if(language.getId() == MusicSuiteConstants.DEFAULT_LANGUAGE.getId()){
//                throw new TranslationDefaultLanguageException()
//                        .set(ApiException.Metadata.ID, language.getId());
//            }

            List<Translation> translationList = selected.getTranslationList().stream()
                    .filter(n -> Objects.equals(n.getLanguage().getId(), language.getId()))
                    .collect(Collectors.toList());

            if(translationList != null && !translationList.isEmpty()){
                throw new TranslationLanguageExistedException()
                        .set(ApiException.Metadata.ID, language.getId());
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
    
    @POST
    @Consumes(MediaType.APPLICATION_FORM_URLENCODED_VALUE)
    @Path("/validate/upcCode")
    public ApiResponse<Boolean> validateUpcCode(
            @ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
            @ApiParam(required = false)
            @FormParam("upcCode") String upcCode
            ) throws Exception {

        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        "upcCode="+upcCode
                ), ',')
        );

        ApiResponse<Boolean> response = new ApiResponse<>();
        response.setData(true);

        if(upcCode != null) {
            Album selected = coreDAO.getAlbumMapper().getByUpcCode(upcCode);

            if(selected != null){
            	throw new UpcCodeNotExistedException()
                .set(ApiException.Metadata.VALUE, upcCode);
            }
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

        //NOTE: this portion may ended up going back and forth to query album from db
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

            Album selected = coreDAO.getAlbumMapper().getById(id);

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

            logger.info("Inserting translation: "+translation.toString()+", for album: "+selected.toString());

            int inserted = coreDAO.getAlbumTranslationMapper().insertByAlbum(selected);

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

        Album selected = this.validateId(id);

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

        Album album = coreDAO.getAlbumMapper().getById(id);

        Translation selected = album.getTranslationList().stream()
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

            Album album = coreDAO.getAlbumMapper().getById(id);

            Translation selected = album.getTranslationList().stream()
                    .filter(t -> t.getId() == translationId)
                    .collect(Collectors.toList()).get(0);

            selected.setName(name);

            if(promptBeanParam.getPromptFileContentDisposition() != null){

                String promptFileName = this.getFullPromptPath(album, selected.getLanguage(), promptBeanParam.getPromptFileContentDisposition());
                selected.getPrompt().setPromptFile(promptFileName);
            }

            if(promptBeanParam.getPromptFileInputStream() != null){
                FileUploader.uploadFile(selected.getPromptFile(), promptBeanParam.getPromptFileInputStream());
            }

            logger.info("Updating album translation with id: "+translationId+", of album with id: "+selected.getId());

            int updated = coreDAO.getAlbumTranslationMapper().update(selected);

            response.setData((updated > 0));

        }

        logger.info("Return from method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(), response);

        return response;

    }



    @POST
    @Consumes(MediaType.MULTIPART_FORM_DATA_VALUE)
    @Path("/{"+MusicSuiteConstants.ID+"}/picture/validate")
    public ApiResponse<Boolean> validateInsertPicture(
            @ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
            @ApiParam(required = true)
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
        response.setData(true);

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
            @ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
            @ApiParam(required = true)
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
        response.setData(this.validateInsertPicture(referenceId, id, pictureBeanParam).getData());

        if(response.getData() == true){

            Album selected = coreDAO.getAlbumMapper().getById(id);

            if(pictureBeanParam.isReset()){

                if(pictureBeanParam.getPictureType() != null){
                    logger.info("Deleting picture type: {} for album with id: {}", pictureBeanParam.getPictureType(), selected.getId());
                    coreDAO.getAlbumPictureMapper().deleteByAlbumIdAndPictureType(selected.getId(), pictureBeanParam.getPictureType());
                }
                else {
                    logger.info("Deleting all picture for album with id: "+selected.getId());
                    coreDAO.getAlbumPictureMapper().deleteByAlbumId(selected.getId());
                }

            }


            Picture picture = new Picture();

            //read input stream to temp output stream
            //create new temp input stream using temp output stream for validation
            //create new temp input stream put back to bean param, for insertion purposes later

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

            FileUploader.uploadFile(picture.getPictureFile(), pictureBeanParam.getPictureFileInputStream());

            logger.info("Inserting picture: "+picture.toString()+", for album: "+selected.toString());

            int inserted = coreDAO.getAlbumPictureMapper().insertByAlbum(selected);

            response.setData((inserted > 0));

        }

        logger.info("Return from method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(), response);

        return response;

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

        Album selected = this.validateId(id);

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

        Album album = coreDAO.getAlbumMapper().getById(id);

        Picture selected = album.getPictureList().stream()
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

        Album selected = coreDAO.getAlbumMapper().getById(id);

        if(selected != null){
        

            coreDAO.getAlbumArtistMapper().deleteByAlbumId(selected.getId());
            coreDAO.getAlbumGenreMapper().deleteByAlbumId(selected.getId());
            coreDAO.getAlbumTagMapper().deleteByAlbumId(selected.getId());

            logger.info("Deleting all translation for album with id: "+selected.getId());

            coreDAO.getAlbumTranslationMapper().deleteByAlbumId(selected.getId());
            
            

            logger.info("Deleting all picture for album with id: "+selected.getId());

            coreDAO.getAlbumPictureMapper().deleteByAlbumId(selected.getId());
            
            logger.info("Deleting album with id: "+selected.getId());

            int deleted = coreDAO.getAlbumMapper().deleteById(selected.getId());

            response.setData(deleted > 0);

        }
        else {
    		throw new IdDeleteException()
            .set(ApiException.Metadata.ENTITY_NAME, Album.class.getSimpleName())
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

        Album selected = coreDAO.getAlbumMapper().getById(id);

        if(selected != null){

            if(selected.getTranslationList().stream()
                    .map(t -> t.getId()).collect(Collectors.toList())
                    .contains(translationId)){

                logger.info("Deleting translation with id: "+translationId+", of album with id: "+selected.getId());

                int deleted = coreDAO.getAlbumTranslationMapper().deleteById(translationId);

                response.setData(deleted > 0);

            }

        }
        else {
    		throw new IdDeleteException()
            .set(ApiException.Metadata.ENTITY_NAME, Album.class.getSimpleName())
            .set(ApiException.Metadata.ID, id);
        }

        logger.info("Return from method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(), response);

        return response;

    }


    @DELETE
    @Path("/{"+MusicSuiteConstants.ID+"}/picture/{pictureId}")
    public ApiResponse<Boolean> deletePictureById(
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

        ApiResponse<Boolean> response = new ApiResponse<>();
        response.setData(false);

        Album selected = coreDAO.getAlbumMapper().getById(id);

        if(selected != null){

            if(selected.getPictureList().stream()
                    .map(p -> p.getId()).collect(Collectors.toList())
                    .contains(pictureId)){

                logger.info("Deleting picture with id: "+pictureId+", of artist with id: "+selected.getId());

                int deleted = coreDAO.getAlbumPictureMapper().deleteById(pictureId);

                response.setData(deleted > 0);

            }

        }
        else {
    		throw new IdDeleteException()
            .set(ApiException.Metadata.ENTITY_NAME, Album.class.getSimpleName())
            .set(ApiException.Metadata.ID, id);
        }

        logger.info("Return from method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(), response);

        return response;
    }
    
	@GET
	@Path("form-field")
	public Map<String, Object> getAlbumProfileForms() throws Exception {
		Map<String, Object> returnMap = new HashMap<String, Object>();
		
		returnMap.put("extraLanguageForLanguageTranslationValidation", MusicSuiteConstants.EXTRA_LANGUAGE_FOR_LANGUAGE_TRANSLATION_VALIDATION_LIST);
		returnMap.put("defaultLanguageId", MusicSuiteConstants.DEFAULT_LANGUAGE.getId());
		
		return returnMap;
	}
}
