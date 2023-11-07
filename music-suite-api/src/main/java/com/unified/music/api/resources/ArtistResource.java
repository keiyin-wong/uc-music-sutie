package com.unified.music.api.resources;

import com.unified.music.api.beanparam.*;
import com.unified.music.api.beanparam.artist.ArtistBeanParam;
import com.unified.music.api.constants.MusicSuiteConstants;
import com.unified.music.api.exception.ApiException;
import com.unified.music.api.exception.error.DataNotAutoApprovedException;
import com.unified.music.api.exception.error.DataRelatedNotModifiedException;
import com.unified.music.api.exception.error.FileMissingException;
import com.unified.music.api.exception.error.ReorderIncompleteException;
import com.unified.music.api.exception.fail.*;
import com.unified.music.api.model.*;
import com.unified.music.api.responsebuilder.artist.ArtistResponseBuilder;
import com.unified.music.api.utils.*;
import com.unified.music.api.utils.extractor.CpIdHttpServletAttributeExtractor;
import com.unified.music.api.utils.extractor.FileTypeExtractor;
import com.unified.music.api.utils.extractor.GenreBatchExtractor;
import com.unified.music.api.utils.extractor.TagBatchExtractor;
import com.unified.music.api.utils.extractor.TranslationNamesBatchExtractor;
import com.unified.music.api.utils.resolver.FileNameResolver;
import com.unified.music.api.validator.*;
import com.unified.music.core.dao.mapper.*;
import com.unified.music.entities.Approvable.ApprovalStatus;
import com.unified.music.entities.Picture;
import com.unified.music.entities.Translation;
import com.unified.music.entities.album.Album;
import com.unified.music.entities.artist.Artist;
import com.unified.music.entities.content.Content;
import com.unified.music.entities.contentprovider.ContentProvider;
import com.unified.music.entities.genre.Genre;
import com.unified.music.entities.language.Language;
import com.unified.music.entities.tag.Tag;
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
@Path("artist")
@Api(value = "Artist Services", produces = MediaType.APPLICATION_JSON_VALUE)
public class ArtistResource {

    @Autowired
    private ArtistResponseBuilder artistResponseBuilder;

    @Autowired
    private GenreBatchValidator genreBatchValidator;

    @Autowired
    private TagBatchValidator tagBatchValidator;

    @Autowired
    private TranslationNamesValidator translationNamesValidator;

    @Autowired
    private PromptTempFileHandler promptTempFileHandler;
    
    @Autowired
    private CpIdHttpServletAttributeExtractor cpIdHttpServletAttributeExtractor;
    
    @Autowired
    CoreDAO coreDAO;

    private Logger logger = LoggerFactory.getLogger(this.getClass());

    private String getFullPromptPath(Artist artist, Language language, FormDataContentDisposition contentDisposition){
        String path = MusicSuiteConstants.ARTIST_PROMPT_PATH + artist.getId();
        path = path + "_" + language.getLanguageCode() + "-" + language.getCountryCode();
        if(contentDisposition != null){
            path = path + "." + FileTypeExtractor.extractFileTypeFromContentDisposition(contentDisposition);
        }
        return path;
    }

    private String getFullPromptPath(Artist artist, Language language){
        return this.getFullPromptPath(artist, language, null);
    }

    private String getTempPromptPath(String tempFileId, Language language, FormDataContentDisposition contentDisposition){
        String path = MusicSuiteConstants.ARTIST_PROMPT_PATH + tempFileId;
        path = path + "_" + language.getLanguageCode() + "-" + language.getCountryCode();
        if(contentDisposition != null){
            path = path + "." + FileTypeExtractor.extractFileTypeFromContentDisposition(contentDisposition);
        }
        return path;
    }

    private String getTempPromptPath(String tempFileId, Language language){
        return this.getTempPromptPath(tempFileId, language, null);
    }

    private String getFullPicturePath(Artist artist, BufferedImage image, FormDataContentDisposition contentDisposition){
        return MusicSuiteConstants.ARTIST_PICTURE_PATH + (artist.getId() % 1000) + "/" + artist.getId() + "_" + image.getWidth() + "x" + image.getHeight() + "." + FileTypeExtractor.extractFileTypeFromContentDisposition(contentDisposition);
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
    public ApiResponse<ApiPagination<Artist>> getAll(
            @ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
            @ApiParam(required = false, value = "language ID of language to filter the artist")
            @QueryParam("languageId") Long languageId,
            @ApiParam(required = false, defaultValue = "false", value = "If the result wants the Album without considering the values of 'display_order', then set to 'false'")
            @QueryParam("filterByDisplayPosition") @DefaultValue(value="false") boolean filterByDisplayPosition,
            @ApiParam(required = false, defaultValue = "false", value = "If the result only wants translated albums with a value in its display position")
            @QueryParam("displayPositionIsNotNull") @DefaultValue(value="false") boolean displayPositionIsNotNull,
            @ApiParam(required = false)
            @QueryParam("keyword") @DefaultValue(value="") String keyword,
            @ApiParam(required = false, defaultValue = "true", value = "if the result shall only show published content.")
            @QueryParam("publishedOnly") @DefaultValue(value="true") boolean publishedOnly,
            @ApiParam(required = false) 
            @QueryParam("artistIdsToExclude") List<Long> artistIdsToExclude,
            @BeanParam PaginationBeanParam paginationBeanParam
            ) throws Exception {

        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        "languageId="+languageId,
                        "filterByDisplayPosition="+filterByDisplayPosition,
                        "displayPositionIsNotNull="+displayPositionIsNotNull,
                        "keyword="+keyword,
                        "publishedOnly="+publishedOnly,
                        "artistIdsToExclude="+artistIdsToExclude,
                		paginationBeanParam.toString()
                		), ','));
        
        String res = artistIdsToExclude.stream()
        		.map(Object::toString)
        		.collect(Collectors.joining(","));

        return this.getAllByExcludedIds(
        		referenceId, 
        		languageId, 
        		filterByDisplayPosition, 
        		displayPositionIsNotNull, 
        		keyword, 
        		publishedOnly, 
        		artistIdsToExclude.size() > 0 ? res : null, 
				paginationBeanParam
				);
    }
    
    
    
    @POST
    @Path("/all-by-excluded-ids")
    public ApiResponse<ApiPagination<Artist>> getAllByExcludedIds(
            @ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
            @ApiParam(required = false, value = "language ID of language to filter the artist")
            @QueryParam("languageId") Long languageId,
            @ApiParam(required = false, defaultValue = "false", value = "If the result wants the Album without considering the values of 'display_order', then set to 'false'")
            @QueryParam("filterByDisplayPosition") @DefaultValue(value="false") boolean filterByDisplayPosition,
            @ApiParam(required = false, defaultValue = "false", value = "If the result only wants translated albums with a value in its display position")
            @QueryParam("displayPositionIsNotNull") @DefaultValue(value="false") boolean displayPositionIsNotNull,
            @ApiParam(required = false)
            @QueryParam("keyword") @DefaultValue(value="") String keyword,
            @ApiParam(required = false, defaultValue = "true", value = "if the result shall only show published content.")
            @QueryParam("publishedOnly") @DefaultValue(value="true") boolean publishedOnly,
            @ApiParam(required = false) 
            @FormParam("artistIdsToExclude") String artistIdsToExclude,
            @BeanParam PaginationBeanParam paginationBeanParam
            ) throws Exception {

        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        "languageId="+languageId,
                        "filterByDisplayPosition="+filterByDisplayPosition,
                        "displayPositionIsNotNull="+displayPositionIsNotNull,
                        "keyword="+keyword,
                        "publishedOnly="+publishedOnly,
                        "artistIdsToExclude="+artistIdsToExclude,
                		paginationBeanParam.toString()
                		), ','));

        ApiResponse<ApiPagination<Artist>> response = new ApiResponse<>();

        ApiPagination<Artist> pagination = new ApiPagination<>();
        
        if (keyword == null || keyword.isEmpty()) {
        	keyword = null;
        }
        
        List<Long> artistIdsToExcludeArr = new ArrayList<Long>();
        if (artistIdsToExclude == null || artistIdsToExclude.isEmpty()) {
        	artistIdsToExclude = null;
        	artistIdsToExcludeArr = null;
        } else {
        	for (String id: artistIdsToExclude.split(",")) {
        		artistIdsToExcludeArr.add(Long.valueOf(id));
        	}
        }
        
        Integer cpId = cpIdHttpServletAttributeExtractor.retrieveCpIdFromHttpServlet();
                
        List<Artist> artistList = Collections.emptyList();
        if (languageId == null) {
        	pagination.setTotalRecords(coreDAO.getArtistMapper().countAll(filterByDisplayPosition, displayPositionIsNotNull, keyword, publishedOnly, artistIdsToExcludeArr, cpId));	
        	artistList = coreDAO.getArtistMapper().getAll(filterByDisplayPosition, displayPositionIsNotNull, keyword, publishedOnly, artistIdsToExcludeArr, cpId, paginationBeanParam.getLimit(), paginationBeanParam.getOffset());  
        } else {
        	pagination.setTotalRecords(coreDAO.getArtistMapper().countAllByLanguageId(languageId, filterByDisplayPosition, displayPositionIsNotNull, keyword, publishedOnly, artistIdsToExcludeArr));
        	artistList = coreDAO.getArtistMapper().getAllByLanguageId(languageId, filterByDisplayPosition, displayPositionIsNotNull, keyword, publishedOnly, artistIdsToExcludeArr, paginationBeanParam.getLimit(), paginationBeanParam.getOffset());
        }
        
        pagination.setPageNumber(paginationBeanParam.getPageNumber() == null ? 1 : paginationBeanParam.getPageNumber());
        pagination.setPageSize(paginationBeanParam.getPageSize() == null ? pagination.getTotalRecords() : paginationBeanParam.getPageSize());
        pagination.setTotalPages(pagination.getPageSize() == null ? 1 : (int)Math.ceil(pagination.getTotalRecords() / (double) pagination.getPageSize()));
        
        pagination.setList(artistList.stream().map(a -> {

            try {
                return artistResponseBuilder.build(a);
            }
            catch (Exception e){
                throw new RuntimeException(e);
            }

        }).collect(Collectors.toList()));

        response.setData(pagination);

        return response;
    }
    
    
    @POST
    @Path("/all-by-excluded-ids-optional-cpid")
    public ApiResponse<ApiPagination<Artist>> getAllByExcludedIdsOptionalCpId(
            @ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
            @ApiParam(required = false, value = "language ID of language to filter the artist")
            @QueryParam("languageId") Long languageId,
            @ApiParam(required = false, defaultValue = "false", value = "If the result wants the Album without considering the values of 'display_order', then set to 'false'")
            @QueryParam("filterByDisplayPosition") @DefaultValue(value="false") boolean filterByDisplayPosition,
            @ApiParam(required = false, defaultValue = "false", value = "If the result only wants translated albums with a value in its display position")
            @QueryParam("displayPositionIsNotNull") @DefaultValue(value="false") boolean displayPositionIsNotNull,
            @ApiParam(required = false)
            @QueryParam("keyword") @DefaultValue(value="") String keyword,
            @ApiParam(required = false, defaultValue = "true", value = "If the result shall only show published content.")
            @QueryParam("publishedOnly") @DefaultValue(value="true") boolean publishedOnly,
            @ApiParam(required = false)
            @FormParam("artistIdsToExclude") String artistIdsToExclude,
            @BeanParam PaginationBeanParam paginationBeanParam
            ) throws Exception {

        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        "languageId="+languageId,
                        "filterByDisplayPosition="+filterByDisplayPosition,
                        "displayPositionIsNotNull="+displayPositionIsNotNull,
                        "keyword="+keyword,
                        "publishedOnly="+publishedOnly,
                        "artistIdsToExclude="+artistIdsToExclude,
                		paginationBeanParam.toString()
                		), ','));

        ApiResponse<ApiPagination<Artist>> response = new ApiResponse<>();

        ApiPagination<Artist> pagination = new ApiPagination<>();
        
        if (keyword == null || keyword.isEmpty()) {
        	keyword = null;
        }
        
        List<Long> artistIdsToExcludeArr = new ArrayList<Long>();
        if (artistIdsToExclude == null || artistIdsToExclude.isEmpty()) {
        	artistIdsToExclude = null;
        	artistIdsToExcludeArr = null;
        } else {
        	for (String id: artistIdsToExclude.split(",")) {
        		artistIdsToExcludeArr.add(Long.valueOf(id));
        	}
        }
        
        Integer cpId = cpIdHttpServletAttributeExtractor.retrieveCpIdFromHttpServlet();
        if (MusicSuiteConstants.CONTENT_UPLOAD_FILTER_ARTIST_BY_CP_FLAG == true) {
        	cpId = null;
        }
                
        List<Artist> artistList = Collections.emptyList();
        if (languageId == null) {
        	pagination.setTotalRecords(coreDAO.getArtistMapper().countAll(filterByDisplayPosition, displayPositionIsNotNull, keyword, publishedOnly, artistIdsToExcludeArr, cpId));	
        	artistList = coreDAO.getArtistMapper().getAll(filterByDisplayPosition, displayPositionIsNotNull, keyword, publishedOnly, artistIdsToExcludeArr, cpId, paginationBeanParam.getLimit(), paginationBeanParam.getOffset());  
        } else {
        	pagination.setTotalRecords(coreDAO.getArtistMapper().countAllByLanguageId(languageId, filterByDisplayPosition, displayPositionIsNotNull, keyword, publishedOnly, artistIdsToExcludeArr));
        	artistList = coreDAO.getArtistMapper().getAllByLanguageId(languageId, filterByDisplayPosition, displayPositionIsNotNull, keyword, publishedOnly, artistIdsToExcludeArr, paginationBeanParam.getLimit(), paginationBeanParam.getOffset());
        }
        
        pagination.setPageNumber(paginationBeanParam.getPageNumber() == null ? 1 : paginationBeanParam.getPageNumber());
        pagination.setPageSize(paginationBeanParam.getPageSize() == null ? pagination.getTotalRecords() : paginationBeanParam.getPageSize());
        pagination.setTotalPages(pagination.getPageSize() == null ? 1 : (int)Math.ceil(pagination.getTotalRecords() / (double) pagination.getPageSize()));
        
        pagination.setList(artistList.stream().map(a -> {

            try {
                return artistResponseBuilder.build(a);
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
    public ApiResponse<ApiPagination<Artist>> getFiltered(
            @ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
            @BeanParam PaginationBeanParam paginationBeanParam,
            @ApiParam(required = false)
            @QueryParam("approvalStatus") String approvalStatus,
            @ApiParam(required = false, value = "filter by id / name / translation name")
            @QueryParam("keyword") String keyword,
            @ApiParam(required = false)
            @QueryParam("orderedOnly") Boolean orderedOnly,
            @ApiParam(required = false)
            @QueryParam("orderByDisplayPosition") Boolean orderByDisplayPosition,
            @ApiParam(required = false, defaultValue = "false", value = "if true will search latest data, and will response slower.")
            @QueryParam("realTimeSearch") @DefaultValue(value="false") boolean realTimeSearch,
            @ApiParam(required = false, defaultValue = "true", value = "if the result shall only show published content.")
            @QueryParam("publishedOnly") @DefaultValue(value="true") boolean publishedOnly
    ) throws Exception {

        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        paginationBeanParam.toString(),
                        "approvalStatus="+approvalStatus,
                        "keyword="+keyword,
                        "orderedOnly="+orderedOnly,
                        "orderByDisplayPosition="+orderByDisplayPosition,
                        "realTimeSearch="+realTimeSearch,
                        "publishedOnly="+publishedOnly
                ), ','));

        ApiResponse<ApiPagination<Artist>> response = new ApiResponse<>();

        ApprovalStatus actualApprovalStatus = ApprovalStatus.getEnumFromString(approvalStatus);
        
        if(keyword==null || keyword.isEmpty()) {
        	keyword = null;
        }
        
        Integer cpId = cpIdHttpServletAttributeExtractor.retrieveCpIdFromHttpServlet();

        ApiPagination<Artist> pagination = new ApiPagination<>();
        pagination.setPageNumber(paginationBeanParam.getPageNumber() == null ? 1 : paginationBeanParam.getPageNumber());
        pagination.setTotalRecords(coreDAO.getArtistMapper().countFiltered(actualApprovalStatus, keyword, orderedOnly, publishedOnly, realTimeSearch, cpId));
        pagination.setPageSize(paginationBeanParam.getPageSize() == null ? pagination.getTotalRecords() : paginationBeanParam.getPageSize());
        pagination.setTotalPages(pagination.getPageSize() == null ? 1 : (int)Math.ceil(pagination.getTotalRecords() / (double) pagination.getPageSize()));

        List<Artist> artistList = coreDAO.getArtistMapper().getFiltered(
        		actualApprovalStatus, keyword, orderedOnly, orderByDisplayPosition,
        		publishedOnly, realTimeSearch, cpId, paginationBeanParam.getLimit(), paginationBeanParam.getOffset());

        pagination.setList(artistList.stream().map(a -> {

            try {
                return artistResponseBuilder.build(a);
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
    public ApiResponse<ApiPagination<Artist>> getByContentProviderId(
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

        ApiResponse<ApiPagination<Artist>> response = new ApiResponse<>();

        ApiPagination<Artist> pagination = new ApiPagination<>();
        pagination.setPageNumber(paginationBeanParam.getPageNumber() == null ? 1 : paginationBeanParam.getPageNumber());
        pagination.setTotalRecords(coreDAO.getArtistMapper().countByContentProviderId(contentProviderId));
        pagination.setPageSize(paginationBeanParam.getPageSize() == null ? pagination.getTotalRecords() : paginationBeanParam.getPageSize());
        pagination.setTotalPages(pagination.getPageSize() == null ? 1 : (int)Math.ceil(pagination.getTotalRecords() / (double) pagination.getPageSize()));

        List<Artist> artistList = coreDAO.getArtistMapper().getByContentProviderId(contentProviderId, paginationBeanParam.getLimit(), paginationBeanParam.getOffset());

        pagination.setList(artistList.stream().map(a -> {

            try {
                return artistResponseBuilder.build(a);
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
    public ApiResponse<ApiPagination<Artist>> getByGenreId(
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

        ApiResponse<ApiPagination<Artist>> response = new ApiResponse<>();

        ApiPagination<Artist> pagination = new ApiPagination<>();
        pagination.setPageNumber(paginationBeanParam.getPageNumber() == null ? 1 : paginationBeanParam.getPageNumber());
        pagination.setTotalRecords(coreDAO.getArtistMapper().countByGenreId(genreId));
        pagination.setPageSize(paginationBeanParam.getPageSize() == null ? pagination.getTotalRecords() : paginationBeanParam.getPageSize());
        pagination.setTotalPages(pagination.getPageSize() == null ? 1 : (int)Math.ceil(pagination.getTotalRecords() / (double) pagination.getPageSize()));

        List<Artist> artistList = coreDAO.getArtistMapper().getByGenreId(genreId, paginationBeanParam.getLimit(), paginationBeanParam.getOffset());

        pagination.setList(artistList.stream().map(a -> {

            try {
                return artistResponseBuilder.build(a);
            }
            catch (Exception e){
                throw new RuntimeException(e);
            }

        }).collect(Collectors.toList()));

        response.setData(pagination);

        return response;
    }
    
    @GET
    @Path("/name/{artistName}/content-provider/{contentProviderId}")
    public ApiResponse<Artist> getByNameAndCpId(
    		@ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
            @ApiParam(required = true)
    		@PathParam("artistName") String artistName,
    		@ApiParam(required = true)
            @PathParam("contentProviderId") Long contentProviderId
    		) throws Exception {
        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                		"artistName="+artistName,
                		"contentProviderId="+contentProviderId
                		), ',')
        );
        
        ApiResponse<Artist> response = new ApiResponse<>();
        Artist selected = coreDAO.getArtistMapper().getByNameAndContentProviderId(artistName, contentProviderId);
        response.setData(artistResponseBuilder.build(selected));
        logger.info("Return from method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(), response);
        return response;
    }
    
    
    @GET
    @Path("/name/{artistName}")
    public ApiResponse<ApiPagination<Artist>> getByName(
    		@ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
            @ApiParam(required = true)
    		@PathParam("artistName") String artistName,
    		@BeanParam PaginationBeanParam paginationBeanParam
    		) throws Exception {
        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                		"artistName="+artistName,
                		paginationBeanParam.toString()
                		), ',')
        );
        
        ApiResponse<ApiPagination<Artist>> response = new ApiResponse<>();
        
        ApiPagination<Artist> pagination = new ApiPagination<>();
        pagination.setPageNumber(paginationBeanParam.getPageNumber() == null ? 1 : paginationBeanParam.getPageNumber());
        pagination.setTotalRecords(coreDAO.getArtistMapper().countByName(artistName, paginationBeanParam.getLimit(), paginationBeanParam.getOffset()));
        pagination.setPageSize(paginationBeanParam.getPageSize() == null ? pagination.getTotalRecords() : paginationBeanParam.getPageSize());
        pagination.setTotalPages(pagination.getPageSize() == null ? 1 : (int)Math.ceil(pagination.getTotalRecords() / (double) pagination.getPageSize()));
        
        List<Artist> selected = coreDAO.getArtistMapper().getByName(
        		artistName,
        		paginationBeanParam.getLimit(), 
        		paginationBeanParam.getOffset()
        		);

        pagination.setList(selected.stream().map(ar -> {
        	try {
				return artistResponseBuilder.build(ar);
			} catch (Exception e) {
				throw new RuntimeException(e);
			}
        }).collect(Collectors.toList()));
        response.setData(pagination);
        logger.info("Return from method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(), response);
        return response;
    }

    
    @GET
    @Path("/tag/{tagId}")
    public ApiResponse<ApiPagination<Artist>> getByTagId(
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

        ApiResponse<ApiPagination<Artist>> response = new ApiResponse<>();

        ApiPagination<Artist> pagination = new ApiPagination<>();
        pagination.setPageNumber(paginationBeanParam.getPageNumber() == null ? 1 : paginationBeanParam.getPageNumber());
        pagination.setTotalRecords(coreDAO.getArtistMapper().countByTagId(tagId));
        pagination.setPageSize(paginationBeanParam.getPageSize() == null ? pagination.getTotalRecords() : paginationBeanParam.getPageSize());
        pagination.setTotalPages(pagination.getPageSize() == null ? 1 : (int)Math.ceil(pagination.getTotalRecords() / (double) pagination.getPageSize()));

        List<Artist> artistList = coreDAO.getArtistMapper().getByTagId(tagId, paginationBeanParam.getLimit(), paginationBeanParam.getOffset());

        pagination.setList(artistList.stream().map(a -> {

            try {
                return artistResponseBuilder.build(a);
            }
            catch (Exception e){
                throw new RuntimeException(e);
            }

        }).collect(Collectors.toList()));

        response.setData(pagination);

        return response;

    }

    @GET
    @Path("/count/distinct/approvalStatus")
    public ApiResponse<List<ApiCountWithCriteria>> countDistinctApprovalStatus(
            @ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId
    ) throws Exception {

        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join("", ','));

        ApiResponse<List<ApiCountWithCriteria>> response = new ApiResponse<>();

        List<ApiCountWithCriteria> listCountWithCriteria = new ArrayList<>();
        
        Integer cpId = cpIdHttpServletAttributeExtractor.retrieveCpIdFromHttpServlet();

        //count all
        ApiCountWithCriteria countAll = new ApiCountWithCriteria();
        countAll.setCriteriaName("approvalStatus");
        countAll.setCriteriaValue("ALL");
        countAll.setCriteriaDescription("All");
        countAll.setTotalRecords(coreDAO.getArtistMapper().countAll(false, false, null, false, null, cpId));
        listCountWithCriteria.add(countAll);

        ApiCountWithCriteria countPending = new ApiCountWithCriteria();
        countPending.setCriteriaName("approvalStatus");
        countPending.setCriteriaValue(String.valueOf(ApprovalStatus.PENDING));
        countPending.setCriteriaDescription(ApprovalStatus.PENDING.getDescription());
        countPending.setTotalRecords(coreDAO.getArtistMapper().countFiltered(ApprovalStatus.PENDING, null, null, false, true, cpId));
        listCountWithCriteria.add(countPending);

        ApiCountWithCriteria countApproved = new ApiCountWithCriteria();
        countApproved.setCriteriaName("approvalStatus");
        countApproved.setCriteriaValue(String.valueOf(ApprovalStatus.APPROVED));
        countApproved.setCriteriaDescription(ApprovalStatus.APPROVED.getDescription());
        countApproved.setTotalRecords(coreDAO.getArtistMapper().countFiltered(ApprovalStatus.APPROVED, null, null, false, true, cpId));
        listCountWithCriteria.add(countApproved);

        ApiCountWithCriteria countRejected = new ApiCountWithCriteria();
        countRejected.setCriteriaName("approvalStatus");
        countRejected.setCriteriaValue(String.valueOf(ApprovalStatus.REJECTED));
        countRejected.setCriteriaDescription(ApprovalStatus.REJECTED.getDescription());
        countRejected.setTotalRecords(coreDAO.getArtistMapper().countFiltered(ApprovalStatus.REJECTED, null, null, false, true, cpId));
        listCountWithCriteria.add(countRejected);

        response.setData(listCountWithCriteria);

        return response;

    }

    @GET
    @Path("/{"+MusicSuiteConstants.ID+"}")
    public ApiResponse<Artist> getById(
            @ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.ID) long id
            ) throws Exception {

        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList("id="+id), ',')
        );

        ApiResponse<Artist> response = new ApiResponse<>();

        Artist selected = coreDAO.getArtistMapper().getById(id);

        response.setData(artistResponseBuilder.build(selected));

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

        Artist artist = coreDAO.getArtistMapper().getById(id);

        String actualFileName = FileNameResolver.resolveFileName(artist.getPromptFile());

        File actualFile = new File(actualFileName);

        if(!actualFile.exists()){
            throw new FileMissingException().set(ApiException.Metadata.FILE_NAME, artist.getPromptFile());
        }

        InputStream promptFileInputStream = new FileInputStream(actualFile);

        ApiRawFileHolder apiRawFileHolder = new ApiRawFileHolder();

        apiRawFileHolder.setContentType(URLConnection.guessContentTypeFromName(artist.getPromptFile()));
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
        response.setData(promptTempFileHandler.getTempPromptFile(MusicSuiteConstants.ARTIST_PROMPT_PATH, languageId, tempFileId));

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
            @FormParam("contentProviderId") Long contentProviderId,
            @ApiParam(required = false)
            @FormParam("excludeId") Long excludeId
            ) throws Exception {

        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        "name="+name,
                        "contentProviderId"+contentProviderId,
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
        	
        	if(contentProviderId != null) {
        		Artist selected = coreDAO.getArtistMapper().getByNameAndContentProviderId(name, contentProviderId);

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
        	} else {
        		List<Artist> selectedList = coreDAO.getArtistMapper().getByName(name, null, null);
        		if(!selectedList.isEmpty()) {
        			if(excludeId == null){
                        throw new NameInvalidException()
                                .set(ApiException.Metadata.VALUE, name);
                    }
        			if(selectedList.stream().noneMatch(artist -> artist.getId().equals(excludeId))){
        				throw new NameInvalidException().set(ApiException.Metadata.VALUE, name);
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

        if(contentProviderId != null){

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


    private ApiResponse<Boolean> validateInsert(String referenceId,
                                                ArtistBeanParam artistBeanParam,
                                                Long contentProviderId
    ) throws Exception {

        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        artistBeanParam.toString(),
                        "contentProviderId="+contentProviderId
                ), ',')
        );

        ApiResponse<Boolean> response = new ApiResponse<>();
        response.setData(true);

        this.validateContentProviderId(referenceId, contentProviderId);
        this.validateName(referenceId, artistBeanParam.getName(), contentProviderId, null);
        this.validateGenreIds(referenceId, artistBeanParam.getGenreIds());
        this.validateTagNames(referenceId, artistBeanParam.getTagNames());
        this.validateTranslationNames(referenceId, artistBeanParam.getTranslationNames());

        logger.info("Return from method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(), response);

        return response;

    }


    @POST
    @Consumes(MediaType.APPLICATION_FORM_URLENCODED_VALUE)
    public ApiResponse<Long> insert(
            @ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
            @BeanParam ArtistBeanParam artistBeanParam,
            @ApiParam(required = false)
            @FormParam("contentProviderId") Long contentProviderId,
            @ApiParam(required = false)
            @FormParam("submittedBy") String submittedBy
            ) throws Exception {

        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        artistBeanParam.toString(),
                        "contentProviderId="+contentProviderId,
                        "submittedBy="+submittedBy
                ), ',')
        );

        ApiResponse<Long> response = new ApiResponse<>();
        boolean isSuccess = this.validateInsert(referenceId, artistBeanParam, contentProviderId).getData();

        String authUsername = (String)MDC.get("_username");
        logger.debug("authUsername: {}", authUsername);
        
        if(isSuccess == true){

            Artist artist = new Artist();
            artist.setId(coreDAO.getArtistMapper().getNextId());
            artist.setName(artistBeanParam.getName());
            if (artistBeanParam.getDescription() != null) {
            	artist.setDescription(artistBeanParam.getDescription());	
            } else {
            	artist.setDescription("");
            }

            if(artistBeanParam.getRecommended() != null){
                artist.setRecommended(artistBeanParam.getRecommended());
            }

            ContentProvider contentProvider = new ContentProvider();
            contentProvider.setId(contentProviderId);
            artist.setContentProvider(contentProvider);

            if(artistBeanParam.getGenreIds() != null && !artistBeanParam.getGenreIds().isEmpty()){
                artist.setGenreList(GenreBatchExtractor.extractIds(artistBeanParam.getGenreIds()));
            }

            if(artistBeanParam.getTagNames() != null && !artistBeanParam.getTagNames().isEmpty()){
                artist.setTagList(TagBatchExtractor.extractNames(artistBeanParam.getTagNames()));
            }

            if(artistBeanParam.getTranslationNames() != null && !artistBeanParam.getTranslationNames().isEmpty()){
                artist.setTranslationList(TranslationNamesBatchExtractor.extractTranslationNames(artistBeanParam.getTranslationNames()));
            }

            if(submittedBy != null){
                artist.setSubmittedBy(submittedBy);
            }
            
            artist.setCreatedBy(authUsername);
            artist.setLastModifiedBy(authUsername);
            artist.setApprovedBy(authUsername); //TODO:temp due to after save approve

            promptTempFileHandler.saveTempFileAsActualPromptFile(artistBeanParam.getPromptTempFileIds(),
                    MusicSuiteConstants.ARTIST_PROMPT_PATH, artist, 0);

            logger.info("Inserting artist: {}",artist);

            int inserted = coreDAO.getArtistMapper().insert(artist);

            if(inserted > 0){

                if(artist.getArtistGenreList() != null && !artist.getArtistGenreList().isEmpty()){

                    inserted = coreDAO.getArtistGenreMapper().insertByArtist(artist);

                    if(inserted <= 0){
                        throw new DataRelatedNotModifiedException()
                                .set(ApiException.Metadata.ENTITY_NAME, Genre.class.getSimpleName());
                    }

                }

                if(artist.getArtistTagList() != null && !artist.getArtistTagList().isEmpty()){

                    artist.getArtistTagList().stream().forEach(t -> {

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

                    inserted = coreDAO.getArtistTagMapper().insertByArtist(artist);

                    if(inserted <= 0){
                        throw new DataRelatedNotModifiedException()
                                .set(ApiException.Metadata.ENTITY_NAME, Tag.class.getSimpleName());
                    }

                }

                if(artist.getTranslationList() != null && !artist.getTranslationList().isEmpty()){

                    inserted = coreDAO.getArtistTranslationMapper().insertByArtist(artist);

                    if(inserted <= 0){
                        throw new DataRelatedNotModifiedException()
                                .set(ApiException.Metadata.ENTITY_NAME, Translation.class.getSimpleName());
                    }

                }

            }

            if(MusicSuiteConstants.ARTIST_AUTO_APPROVAL){

                logger.info("Artist auto approval. Approving artist: {}",artist);
                
                inserted = coreDAO.getArtistMapper().approve(artist);

                if(inserted <= 0){
                    throw new DataNotAutoApprovedException()
                            .set(ApiException.Metadata.ENTITY_NAME, Artist.class.getSimpleName());
                }	
            }
            else {
            	Integer cpId = cpIdHttpServletAttributeExtractor.retrieveCpIdFromHttpServlet();
            	
            	//no cpId means created by CM
            	if(MusicSuiteConstants.ARTIST_AUTO_APPROVAL_CM && cpId == null){

                    logger.info("Artist auto approval CM. Approving artist: {}",artist);
                    
                    inserted = coreDAO.getArtistMapper().approve(artist);

                    if(inserted <= 0){
                        throw new DataNotAutoApprovedException()
                                .set(ApiException.Metadata.ENTITY_NAME, Artist.class.getSimpleName());
                    }	
                }
            	
            	Integer isTrustedCp = 0;
            	if(contentProviderId != null) {
            		ContentProvider cp = coreDAO.getContentProviderMapper().getById(contentProviderId);
            		if(cp != null) {
            			isTrustedCp = cp.getIsTrustedCp();
            		}
            	}
            	else if(cpId != null) {
            		ContentProvider cp = coreDAO.getContentProviderMapper().getById(cpId);
            		if(cp != null) {
            			isTrustedCp = cp.getIsTrustedCp();
            		}
            	}
            	
            	if(cpId != null && MusicSuiteConstants.ARTIST_AUTO_APPROVAL_TRUSTED_CP && isTrustedCp == 1){

                    logger.info("Artist auto approval trusted CP. Approving artist: {}",artist);
                    
                    inserted = coreDAO.getArtistMapper().approve(artist);

                    if(inserted <= 0){
                        throw new DataNotAutoApprovedException()
                                .set(ApiException.Metadata.ENTITY_NAME, Artist.class.getSimpleName());
                    }	
                }
            	if(cpId != null && MusicSuiteConstants.ARTIST_AUTO_APPROVAL_UNTRUSTED_CP && isTrustedCp == 0){

                    logger.info("Artist auto approval untrusted CP. Approving artist: {}",artist);
                    
                    inserted = coreDAO.getArtistMapper().approve(artist);

                    if(inserted <= 0){
                        throw new DataNotAutoApprovedException()
                                .set(ApiException.Metadata.ENTITY_NAME, Artist.class.getSimpleName());
                    }	
                }
            }

            response.setData(artist.getId());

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
            		MusicSuiteConstants.ARTIST_PROMPT_PATH,
                    "/artist", 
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

        promptTempFileHandler.deleteTempPrompt(MusicSuiteConstants.ARTIST_PROMPT_PATH, languageId, tempFileId);

        logger.info("Return from method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(), response);

        return response;

    }

    private Artist validateId(long id) throws Exception {

        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        "id="+id
                ), ',')
        );

        Artist selected = coreDAO.getArtistMapper().getById(id);

        if(selected == null){
            throw new IdNotExistedException()
                    .set(ApiException.Metadata.ENTITY_NAME, Artist.class.getSimpleName())
                    .set(ApiException.Metadata.ID, id);
        }

        logger.info("Return from method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                selected);

        return selected;

    }


    private ApiResponse<Boolean> validateReorder(String referenceId,
                                                 List<Artist> artistList
    ) throws Exception {

        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        artistList.toString()
                ), ',')
        );

        ApiResponse<Boolean> response = new ApiResponse<>();
        response.setData(true);

        artistList.stream().filter(i -> i != null).forEach(i -> {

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
            @ApiParam(required = false, value = "Language ID of language re-order artist")
            @QueryParam("languageId") Long languageId,
            List<Artist> artistList
    ) throws Exception {

        logger.info("Start method: {}. languageId = {}, artistList = {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                languageId,
                StringUtils.join(Arrays.asList(
                        artistList.toString()
                ), ',')
        );

        ApiResponse<Boolean> response = new ApiResponse<>();

        response.setData(this.validateReorder(referenceId, artistList).getData());

        if(response.getData() == true){
        	if(languageId == null){
        		coreDAO.getArtistMapper().resetDisplayPositionAll();
        	}else{
        		coreDAO.getArtistTranslationMapper().resetDisplayOrderByLanguageId(languageId);
        	}
            

            for(int displayOrder = 1; displayOrder <= artistList.size(); displayOrder++){
            	
            	logger.info("artist: {}", artistList.get(displayOrder-1));

                Artist listItem = artistList.get(displayOrder-1);

                Artist selected = coreDAO.getArtistMapper().getById(listItem.getId());
                selected.setDisplayPosition(displayOrder);

                logger.info("Reordering artist: {}",selected);

                int updated = -1;
                
                if(languageId == null){
                	updated = coreDAO.getArtistMapper().reorder(selected);
                }else{
                	updated = coreDAO.getArtistTranslationMapper().reorderByLanguageId(
                			selected.getId(), languageId, displayOrder);
                }

                if(updated <= 0){
                    throw new ReorderIncompleteException()
                            .set(ApiException.Metadata.ENTITY_NAME, Artist.class.getSimpleName());
                }

            }

        }

        logger.info("Return from method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(), response);

        return response;

    }


    // TODO revise do we really need this method?
//    private ApiResponse<Boolean> validateUpdate(String referenceId,
//                                                long id,
//                                                ArtistBeanParam artistBeanParam
//    ) throws Exception {
//
//        logger.info("Start method: {}. {}",
//                new Object(){}.getClass().getEnclosingMethod().getName(),
//                StringUtils.join(Arrays.asList(
//                        "id="+id,
//                        artistBeanParam.toString()
//                ), ',')
//        );
//
//        ApiResponse<Boolean> response = new ApiResponse<>();
//        response.setData(true);
//
//        Artist selected = this.validateId(id);
//
//        if(artistBeanParam.getName() != null){
//            this.validateName(referenceId, artistBeanParam.getName(), id);
//        }
//
//        if(artistBeanParam.getGenreIds() != null){
//            this.validateGenreIds(referenceId, artistBeanParam.getGenreIds());
//        }
//
//        if(artistBeanParam.getTagNames() != null){
//            this.validateTagNames(referenceId, artistBeanParam.getTagNames());
//        }
//
//        if(artistBeanParam.getTranslationNames() != null){
//            this.validateTranslationNames(referenceId, artistBeanParam.getTranslationNames());
//        }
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
            @BeanParam ArtistBeanParam artistBeanParam,
            @ApiParam(required = false)
            @FormParam("show") Boolean show
            ) throws Exception {

        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        "id="+id,
                        artistBeanParam.toString(),
                        "show="+show
                ), ',')
        );

        ApiResponse<Boolean> response = new ApiResponse<>();
        response.setData(true);//this.validateUpdate(referenceId, id, artistBeanParam).getData());

        String authUsername = (String)MDC.get("_username");
        logger.debug("authUsername: {}", authUsername);
        
        if(response.getData() == true){

            Artist selected = coreDAO.getArtistMapper().getById(id);

            if(artistBeanParam.getName() != null){
                selected.setName(artistBeanParam.getName());
            }
            
            if (artistBeanParam.getDescription() != null) {
            	selected.setDescription(artistBeanParam.getDescription());	
            }
            
            if(artistBeanParam.getRecommended() != null){
                selected.setRecommended(artistBeanParam.getRecommended());
            }

            if(show != null){
                selected.setShow(show);
            }

            if(artistBeanParam.getGenreIds() != null && !artistBeanParam.getGenreIds().isEmpty()){
                selected.setGenreList(GenreBatchExtractor.extractIds(artistBeanParam.getGenreIds()));
            } else {
                selected.setGenreList(null);
            }

            if(artistBeanParam.getTagNames() != null && !artistBeanParam.getTagNames().isEmpty()){
                selected.setTagList(TagBatchExtractor.extractNames(artistBeanParam.getTagNames()));
            }
            else {
                selected.setTagList(null);
            }

            if(artistBeanParam.getTranslationNames() != null && !artistBeanParam.getTranslationNames().isEmpty()){
            	logger.info("Heya artistbeanparam got translationname: {}", artistBeanParam.getTranslationNames());

                List<Translation> translationEditList = TranslationNamesBatchExtractor.extractTranslationNames(artistBeanParam.getTranslationNames());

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
	                        Language language = coreDAO.getLanguageMapper().getById(tEdit.getLanguage().getId());
	                        translationToInsert.setLanguage(language);
	                        translationToInsert.setName(tEdit.getName());
	                        selected.getTranslationList().add(translationToInsert);
                    	}
                    }

                }
                logger.info("heya see selected after: {}", selected);

            }
            
            selected.setLastModifiedBy(authUsername);

            promptTempFileHandler.saveTempFileAsActualPromptFile(
            		artistBeanParam.getPromptTempFileIds(),
                    MusicSuiteConstants.ARTIST_PROMPT_PATH, 
                    selected, 
                    0);


            logger.info("Updating artist: {}",selected);

            int updated = coreDAO.getArtistMapper().update(selected);

            if(updated > 0){

                coreDAO.getArtistGenreMapper().deleteByArtistId(selected.getId());

                if(selected.getArtistGenreList() != null && !selected.getArtistGenreList().isEmpty()){

                    updated = coreDAO.getArtistGenreMapper().insertByArtist(selected);

                    if(updated <= 0){
                        throw new DataRelatedNotModifiedException()
                                .set(ApiException.Metadata.ENTITY_NAME, Genre.class.getSimpleName());
                    }
                }

                coreDAO.getArtistTagMapper().deleteByArtistId(selected.getId());

                if(selected.getArtistTagList() != null && !selected.getArtistTagList().isEmpty()){

                    selected.getArtistTagList().stream().forEach(t -> {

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


                    updated = coreDAO.getArtistTagMapper().insertByArtist(selected);

                    if(updated <= 0){
                        throw new DataRelatedNotModifiedException()
                                .set(ApiException.Metadata.ENTITY_NAME, Tag.class.getSimpleName());
                    }
                }

                if(selected.getTranslationList() != null && !selected.getTranslationList().isEmpty()){
                	logger.info("heya selected got translation list: {}", selected.getTranslationList());
                    List<Translation> translationListToInsert = selected.getTranslationList().stream()
                            .filter(t -> t.getId() == null).collect(Collectors.toList());
                    
                    List<Translation> translationListToUpdate = selected.getTranslationList().stream()
                            .filter(t -> t.getId() != null).collect(Collectors.toList());
                    
                    for(Translation t : translationListToUpdate){
                    	
                    	if (t.getName() == null || t.getName().isEmpty() ) {
                    		// TODO: Future enhancement to delete the uploaded physical prompt files
                    		updated = coreDAO.getArtistTranslationMapper().deleteById(t.getId());
                    	} else {
                    		updated = coreDAO.getArtistTranslationMapper().update(t);	
                    	}
                        
                        if(updated <= 0){
                            throw new DataRelatedNotModifiedException()
                                    .set(ApiException.Metadata.ENTITY_NAME, Translation.class.getSimpleName());
                        }
                    }

                    if(translationListToInsert != null && !translationListToInsert.isEmpty()){

                        selected.setTranslationList(translationListToInsert);

                        updated = coreDAO.getArtistTranslationMapper().insertByArtist(selected);
                        
                        if(updated <= 0){
                            throw new DataRelatedNotModifiedException()
                                    .set(ApiException.Metadata.ENTITY_NAME, Translation.class.getSimpleName());
                        }
                    }
                }
            }

            /* Artist update no longer need approval as only CM and admin can edit*/
//            if(MusicSuiteConstants.ARTIST_AUTO_APPROVAL){
//                logger.info("Approving artist: {}",selected);
//                if (ArtistApprovalValidator.validateArtistApproval(selected)) {
//                	selected.setApprovedBy(authUsername);
//                    updated = coreDAO.getArtistMapper().approve(selected);
//                    if(updated <= 0){
//                        throw new DataNotAutoApprovedException()
//                                .set(ApiException.Metadata.ENTITY_NAME, Artist.class.getSimpleName());
//                    }	
//                }
//            }
//            response.setData((updated > 0));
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

        Artist selected = this.validateId(id);
        selected.setReviewedBy(commentBeanParam.getReviewedBy());
        selected.setComment(commentBeanParam.getComment());
        selected.setApprovedBy((String)MDC.get("_username"));

        logger.info("Approving content: {}",selected);

        int updated = coreDAO.getArtistMapper().approve(selected);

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

        Artist selected = this.validateId(id);
        selected.setReviewedBy(commentBeanParam.getReviewedBy());
        selected.setComment(commentBeanParam.getComment());

        logger.info("Rejecting content: {}",selected);

        int updated = coreDAO.getArtistMapper().reject(selected);

        response.setData(updated > 0);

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

        Artist selected = this.validateId(id);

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
//Comment: comment due to allow default language save in translation
//            if(language.getId() == MusicSuiteConstants.DEFAULT_LANGUAGE.getId()){
//                throw new TranslationDefaultLanguageException()
//                        .set(ApiException.Metadata.ID, language.getId());
//            }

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

        //NOTE: this portion may ended up going back and forth to query artist from db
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

            Artist selected = coreDAO.getArtistMapper().getById(id);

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

            logger.info("Inserting translation: {}, for artist: {}", translation, selected);

            int inserted = coreDAO.getArtistTranslationMapper().insertByArtist(selected);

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

        Artist selected = this.validateId(id);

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

        Artist artist = coreDAO.getArtistMapper().getById(id);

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

            Artist artist = coreDAO.getArtistMapper().getById(id);

            Translation selected = artist.getTranslationList().stream()
                    .filter(t -> t.getId() == translationId)
                    .collect(Collectors.toList()).get(0);

            selected.setName(name);

            if(promptBeanParam.getPromptFileContentDisposition() != null){

                String promptFileName = this.getFullPromptPath(artist, selected.getLanguage(), promptBeanParam.getPromptFileContentDisposition());
                selected.getPrompt().setPromptFile(promptFileName);
            }

            if(promptBeanParam.getPromptFileInputStream() != null){
                FileUploader.uploadFile(selected.getPromptFile(), promptBeanParam.getPromptFileInputStream());
            }

            logger.info("Updating artist translation with id: {}, of artist with id: {}",translationId, selected.getId());

            int updated = coreDAO.getArtistTranslationMapper().update(selected);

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

        if(!FileSizeValidator.isValidArtistPictureFileSize(pictureBufferedImage)){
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

            Artist selected = coreDAO.getArtistMapper().getById(id);

            if(pictureBeanParam.isReset()){

                if(pictureBeanParam.getPictureType() != null){
                    logger.info("Deleting picture type: {} for artist with id: {}", pictureBeanParam.getPictureType(), selected.getId());
                    coreDAO.getArtistPictureMapper().deleteByArtistIdAndPictureType(selected.getId(), pictureBeanParam.getPictureType());
                }
                else {
                    logger.info("Deleting all picture for artist with id: {}", selected.getId());
                    coreDAO.getArtistPictureMapper().deleteByArtistId(selected.getId());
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

            logger.info("Inserting picture: {}, for artist: {}", picture, selected);

            int inserted = coreDAO.getArtistPictureMapper().insertByArtist(selected);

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

        Artist selected = this.validateId(id);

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

        Artist artist = coreDAO.getArtistMapper().getById(id);

        Picture selected = artist.getPictureList().stream()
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

        Artist selected = coreDAO.getArtistMapper().getById(id);

        if(selected != null){
        	// TODO Currently set value of 'publishedContentOnly' and 'orderByDisplayPosition' to false to retrieve all of the contents
            List<Content> contentList = coreDAO.getContentMapper().getByArtistId(false, false, false, selected.getId(), false, null, null);
            List<Album> albumList = coreDAO.getAlbumMapper().getByArtistId(selected.getId(), null, null, null);

            if((contentList == null || contentList.isEmpty())
                    && (albumList == null || albumList.isEmpty())){

                coreDAO.getArtistGenreMapper().deleteByArtistId(selected.getId());
                coreDAO.getArtistTagMapper().deleteByArtistId(selected.getId());

                logger.info("Deleting all translation for artist with id: {}", selected.getId());

                coreDAO.getArtistTranslationMapper().deleteByArtistId(selected.getId());
                
                

                logger.info("Deleting all picture for artist with id: {}", selected.getId());

                coreDAO.getArtistPictureMapper().deleteByArtistId(selected.getId());
                

                logger.info("Deleting artist with id: {}", selected.getId());

                int deleted = coreDAO.getArtistMapper().deleteById(selected.getId());

                response.setData(deleted > 0);

            }

        }
        else {
    		throw new IdDeleteException()
            .set(ApiException.Metadata.ENTITY_NAME, Artist.class.getSimpleName())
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

        Artist selected = coreDAO.getArtistMapper().getById(id);

        if(selected != null){

            if(selected.getTranslationList().stream()
                    .map(t -> t.getId()).collect(Collectors.toList())
                    .contains(translationId)){

                logger.info("Deleting translation with id: {}, of artist with id: {}", translationId, selected.getId());

                int deleted = coreDAO.getArtistTranslationMapper().deleteById(translationId);

                response.setData(deleted > 0);

            }

        }
        else {
    		throw new IdDeleteException()
            .set(ApiException.Metadata.ENTITY_NAME, Artist.class.getSimpleName())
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

        Artist selected = coreDAO.getArtistMapper().getById(id);

        if(selected != null){

            if(selected.getPictureList().stream()
                    .map(p -> p.getId()).collect(Collectors.toList())
                    .contains(pictureId)){

                logger.info("Deleting picture with id: {}, of artist with id: {}", pictureId, selected.getId());

                int deleted = coreDAO.getArtistPictureMapper().deleteById(pictureId);

                response.setData(deleted > 0);

            }

        }
        else {
    		throw new IdDeleteException()
            .set(ApiException.Metadata.ENTITY_NAME, Artist.class.getSimpleName())
            .set(ApiException.Metadata.ID, id);
        }

        logger.info("Return from method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(), response);

        return response;
    }

    
	@GET
	@Path("form-field")
	public Map<String, Object> getArtistProfileForms() throws Exception {
		Map<String, Object> returnMap = new HashMap<String, Object>();
		
		returnMap.put("extraLanguageForLanguageTranslationValidation", MusicSuiteConstants.EXTRA_LANGUAGE_FOR_LANGUAGE_TRANSLATION_VALIDATION_LIST);
		returnMap.put("defaultLanguageId", MusicSuiteConstants.DEFAULT_LANGUAGE.getId());
		
		return returnMap;
	}
}
