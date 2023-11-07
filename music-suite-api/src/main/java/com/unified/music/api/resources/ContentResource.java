package com.unified.music.api.resources;

import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;
import java.net.URLConnection;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Collections;
import java.util.Comparator;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.UUID;
import java.util.stream.Collectors;

import javax.ws.rs.BeanParam;
import javax.ws.rs.Consumes;
import javax.ws.rs.DELETE;
import javax.ws.rs.DefaultValue;
import javax.ws.rs.FormParam;
import javax.ws.rs.GET;
import javax.ws.rs.HeaderParam;
import javax.ws.rs.POST;
import javax.ws.rs.PUT;
import javax.ws.rs.Path;
import javax.ws.rs.PathParam;
import javax.ws.rs.QueryParam;

import org.apache.commons.codec.binary.Hex;
import org.apache.commons.io.IOUtils;
import org.apache.commons.lang3.BooleanUtils;
import org.apache.commons.lang3.StringUtils;
import org.glassfish.jersey.media.multipart.FormDataContentDisposition;
import org.glassfish.jersey.media.multipart.FormDataParam;
import org.jboss.logging.MDC;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.http.MediaType;
import org.springframework.jms.core.JmsTemplate;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.unified.music.api.beanparam.CommentBeanParam;
import com.unified.music.api.beanparam.PaginationBeanParam;
import com.unified.music.api.beanparam.PromptBeanParam;
import com.unified.music.api.beanparam.TranslationBeanParam;
import com.unified.music.api.beanparam.content.ContentBeanParam;
import com.unified.music.api.beanparam.content.ContentPlaybackBeanParam;
import com.unified.music.api.beanparam.content.ContentPreviewBeanParam;
import com.unified.music.api.beanparam.content.ContentServiceBeanParam;
import com.unified.music.api.beanparam.content.ContentStreamBeanParam;
import com.unified.music.api.constants.MusicSuiteConstants;
import com.unified.music.api.exception.ApiException;
import com.unified.music.api.exception.ApiException.Metadata;
import com.unified.music.api.exception.error.DataNotAutoApprovedException;
import com.unified.music.api.exception.error.DataRelatedNotModifiedException;
import com.unified.music.api.exception.error.FileMissingException;
import com.unified.music.api.exception.fail.DateAlreadyPassedException;
import com.unified.music.api.exception.fail.IdAlreadyExistsException;
import com.unified.music.api.exception.fail.IdDeleteException;
import com.unified.music.api.exception.fail.IdDisabledException;
import com.unified.music.api.exception.fail.IdNotExistedException;
import com.unified.music.api.exception.fail.IdNotInRangeException;
import com.unified.music.api.exception.fail.IdOverlappedException;
import com.unified.music.api.exception.fail.NameInvalidException;
import com.unified.music.api.exception.fail.TranslationDefaultLanguageException;
import com.unified.music.api.exception.fail.TranslationLanguageExistedException;
import com.unified.music.api.exception.fail.UrlInvalidException;
import com.unified.music.api.exception.fail.content.ContentBatchRejectFailedException;
import com.unified.music.api.exception.fail.content.ContentIsrcCodeInvalidException;
import com.unified.music.api.exception.fail.content.ContentPlaybackFileFormatExistedException;
import com.unified.music.api.exception.fail.content.ContentPreviewChannelExistedException;
import com.unified.music.api.exception.fail.content.ContentPreviewChannelMissingException;
import com.unified.music.api.exception.fail.content.ContentServiceAlreadyExistedException;
import com.unified.music.api.exception.fail.content.ContentServiceNotExistedException;
import com.unified.music.api.exception.fail.contentprovider.ContentProviderIdRangeNotValidException;
import com.unified.music.api.model.ApiCountWithCriteria;
import com.unified.music.api.model.ApiPagination;
import com.unified.music.api.model.ApiRawFileHolder;
import com.unified.music.api.model.ApiResponse;
import com.unified.music.api.model.ApiTempFileHolder;
import com.unified.music.api.responsebuilder.content.ContentResponseBuilder;
import com.unified.music.api.utils.DateConverter;
import com.unified.music.api.utils.FileUploader;
import com.unified.music.api.utils.PromptTempFileHandler;
import com.unified.music.api.utils.extractor.AlbumBatchExtractor;
import com.unified.music.api.utils.extractor.ArtistBatchExtractor;
import com.unified.music.api.utils.extractor.CpIdHttpServletAttributeExtractor;
import com.unified.music.api.utils.extractor.FileTypeExtractor;
import com.unified.music.api.utils.extractor.GenreBatchExtractor;
import com.unified.music.api.utils.extractor.TagBatchExtractor;
import com.unified.music.api.utils.extractor.TranslationNamesBatchExtractor;
import com.unified.music.api.utils.resolver.FileNameResolver;
import com.unified.music.api.validator.AlbumBatchValidator;
import com.unified.music.api.validator.ArtistBatchValidator;
import com.unified.music.api.validator.ContentApprovalValidator;
import com.unified.music.api.validator.DateRangeValidator;
import com.unified.music.api.validator.FileTypeValidator;
import com.unified.music.api.validator.GenreBatchValidator;
import com.unified.music.api.validator.IsrcCodeValidator;
import com.unified.music.api.validator.TagBatchValidator;
import com.unified.music.api.validator.TranslationNamesValidator;
import com.unified.music.core.dao.mapper.CoreDAO;
import com.unified.music.entities.Approvable.ApprovalStatus;
import com.unified.music.entities.Translation;
import com.unified.music.entities.advertisement.Advertisement;
import com.unified.music.entities.album.Album;
import com.unified.music.entities.artist.Artist;
import com.unified.music.entities.bundle.BundleItem;
import com.unified.music.entities.channel.Channel;
import com.unified.music.entities.content.Content;
import com.unified.music.entities.content.ContentAlbum;
import com.unified.music.entities.content.ContentArtist;
import com.unified.music.entities.content.ContentPlayback;
import com.unified.music.entities.content.ContentPreview;
import com.unified.music.entities.content.ContentService;
import com.unified.music.entities.content.ContentServicePackage;
import com.unified.music.entities.content.ContentStream;
import com.unified.music.entities.content.FlatContent;
import com.unified.music.entities.contentprovider.ContentProvider;
import com.unified.music.entities.contentprovider.ContentProviderAdditionalIdRange;
import com.unified.music.entities.downloadedcontent.DownloadedContent;
import com.unified.music.entities.genre.Genre;
import com.unified.music.entities.language.Language;
import com.unified.music.entities.price.Price;
import com.unified.music.entities.recordlabel.RecordLabel;
import com.unified.music.entities.service.Service;
import com.unified.music.entities.tag.Tag;
import com.unified.music.profile.dao.mapper.GlobalScheduleMapper;
import com.unified.music.profile.dao.mapper.ProfileDAO;
import com.unified.template.common.ActionCode;
import com.unified.template.common.ChannelCode;
import com.unified.template.common.EventCode;
import com.unified.template.common.Format;
import com.unified.template.common.UserType;
import com.unified.template.common.request.RequestBody;
import com.unified.template.common.request.RequestHeader;
import com.unified.template.common.request.TemplateRequest;
import com.unified.template.common.util.JsonUtils;

import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import net.minidev.json.JSONObject;
import net.minidev.json.parser.JSONParser;

/*
* Note:
* consider to break this class into a reusable class, inside a lib maybe?
*
* */
@Component
@Transactional(value="musicCoreTransactionManager")
@Path("content")
@Api(value = "Content Services", produces = MediaType.APPLICATION_JSON_VALUE)
public class ContentResource {
	
	@Autowired
	private ObjectMapper mapper;

    @Autowired
    private ContentResponseBuilder contentResponseBuilder;

    @Autowired
    private GenreBatchValidator genreBatchValidator;

    @Autowired
    private TagBatchValidator tagBatchValidator;

    @Autowired
    private ArtistBatchValidator artistBatchValidator;
    
    @Autowired
    private AlbumBatchValidator albumBatchValidator;
    
    @Autowired
    private GlobalScheduleMapper globalScheduleMapper;

    @Autowired
    private PromptTempFileHandler promptTempFileHandler;

    @Autowired
    private TranslationNamesValidator translationNamesValidator;
    
    @Autowired
    private CpIdHttpServletAttributeExtractor cpIdHttpServletAttributeExtractor;
    
    @Autowired
    @Qualifier("genericTemplateJmsTemplate")
    private JmsTemplate jmsTemplateToTemplateModule;
    
    @Autowired
    CoreDAO coreDAO;
    
    @Autowired
    ProfileDAO profileDAO;

    private Logger logger = LoggerFactory.getLogger(this.getClass());

	private String getFullPromptPath(Content content, FormDataContentDisposition contentDisposition){
        return getFullPromptPath(content, null, contentDisposition);
    }
	
	private String getTempPromptPathByChannelId(String promptFolder, String tempFileId, Channel channel, FormDataContentDisposition formDataContentDisposition) {
		String path = promptFolder + tempFileId;
		path = path + "_" + channel.getCode();
		if (formDataContentDisposition != null) {
			path = path + "." + FileTypeExtractor.extractFileTypeFromContentDisposition(formDataContentDisposition);
		}
		return path;
	}

    private String getFullPromptPath(Content content, Language language, FormDataContentDisposition contentDisposition){
        String path = MusicSuiteConstants.CONTENT_PROMPT_PATH + content.getId();
        if(language != null){
            path = path + "_" + language.getLanguageCode() + "-" + language.getCountryCode();
        }
        return path + "." + FileTypeExtractor.extractFileTypeFromContentDisposition(contentDisposition);
    }

    private String getFullPlaybackFilePath(Long contentId, FormDataContentDisposition contentDisposition){
    	Date date = Calendar.getInstance().getTime();
        String path = MusicSuiteConstants.CONTENT_PLAYBACK_FILE_PATH + (contentId % 1000) + "/" + contentId + '_' + MusicSuiteConstants.FILE_DATETIME_FORMAT.format(date);
        return path + "." + FileTypeExtractor.extractFileTypeFromContentDisposition(contentDisposition);
    }

    private String getFullPreviewFilePath(Content content, Channel channel, FormDataContentDisposition contentDisposition){
        String path = MusicSuiteConstants.CONTENT_PREVIEW_FILE_PATH + (content.getId() % 1000) + "/" + content.getId() + "_" + channel.getCode();
        return path + "." + FileTypeExtractor.extractFileTypeFromContentDisposition(contentDisposition);
    }
    
	private String getTempPlaybackPathByContentId(String promptFolder, String tempFileId, Long contentId, FormDataContentDisposition formDataContentDisposition) {
		String path = promptFolder + tempFileId;
		path = path + "_" + contentId;
		if (formDataContentDisposition != null) {
			path = path + "." + FileTypeExtractor.extractFileTypeFromContentDisposition(formDataContentDisposition);
		}
		return path;
	}
    
    private Boolean processInsertionAndDeletionOfContentAlbums(long contentId, String albumIds) throws Exception{
    	
    	int updated = 1;
    	
    	if (albumIds != null && !albumIds.isEmpty()) {
    		String []newAlbumIds = albumIds.split(",");
    		
    		List<ContentAlbum> tempCAList = new ArrayList<>();
    		
    		for (int m = 0 ; m < newAlbumIds.length ; m++) {
    			Long currAlbumId = Long.valueOf(newAlbumIds[m]);
    			ContentAlbum tempCA = coreDAO.getContentAlbumMapper().getByContentIdAndAlbumId(contentId, currAlbumId, false);
    			
    			if (tempCA == null) {
    				// Newly added Album to this Content
    				tempCA = new ContentAlbum();
    				tempCA.setContentId(contentId);
    				tempCA.setAlbumId(currAlbumId);
    				tempCA.setDisplayPosition(-1);
    			}
    			tempCA.setDisplayPositionForContent(m+1L);
    			tempCAList.add(tempCA);
    		}
    		
    		updated = coreDAO.getContentAlbumMapper().deleteByContentId(contentId);
    		
    		for (int n = 0 ; n < tempCAList.size(); n++) {
    			long currDisplayPos = tempCAList.get(n).getDisplayPosition();
    			updated = coreDAO.getContentAlbumMapper().insert(
    					contentId,
    					tempCAList.get(n).getAlbumId(),
    					currDisplayPos != -1 && currDisplayPos != 0 ? currDisplayPos : null, 
    					tempCAList.get(n).getDisplayPositionForContent()
    					);
    			
    			if(updated <= 0) {
    				throw new DataRelatedNotModifiedException()
    				.set(ApiException.Metadata.ENTITY_NAME, ContentAlbum.class.getSimpleName());
    			}
    		}
    		
    	} else {
    		updated = coreDAO.getContentAlbumMapper().deleteByContentId(contentId);
    	}
    	
    	return updated > 0;
    }
    
    private Boolean processInsertionAndDeletionOfContentArtists(long contentId, String artistIds) throws Exception {
    	
    	int updated = 1;
    	
    	if (artistIds != null && !artistIds.isEmpty()) {
    		String []newArtistIds = artistIds.split(",");
    		
    		List<ContentArtist> tempCAList = new ArrayList<>();
    		
    		for (int m = 0 ; m < newArtistIds.length ; m++) {
    			Long currArtistId = Long.valueOf(newArtistIds[m]);
    			ContentArtist tempCA = coreDAO.getContentArtistMapper().getByContentIdAndArtistId(contentId, currArtistId, false);
    			
    			if (tempCA == null) {
    				// Newly added Artist to this Content
    				tempCA = new ContentArtist();
    				tempCA.setContentId(contentId);
    				tempCA.setArtistId(currArtistId);
    				tempCA.setDisplayPosition(-1);
    			}
    			tempCA.setDisplayPositionForContent(m+1L);
    			tempCAList.add(tempCA);
    		}
    		
    		updated = coreDAO.getContentArtistMapper().deleteByContentId(contentId);
    		
    		for (int n = 0 ; n < tempCAList.size(); n++) {
    			long currDisplayPos = tempCAList.get(n).getDisplayPosition();
    			updated = coreDAO.getContentArtistMapper().insert(
    					contentId,
    					tempCAList.get(n).getArtistId(),
    					currDisplayPos != -1 && currDisplayPos != 0 ? currDisplayPos : null, 
    					tempCAList.get(n).getDisplayPositionForContent()
    					);
    			
    			if(updated <= 0) {
    				throw new DataRelatedNotModifiedException()
    				.set(ApiException.Metadata.ENTITY_NAME, ContentArtist.class.getSimpleName());
    			}
    		}
    		
    	} else {
    		updated = coreDAO.getContentArtistMapper().deleteByContentId(contentId);
    	}
    	
    	return updated > 0;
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
    public ApiResponse<ApiPagination<Content>> getAll(
            @ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
            @ApiParam(required = false, defaultValue = "false", value = "if the result shall only show published content.")
            @QueryParam("publishedContentOnly") @DefaultValue(value="false") boolean publishedContentOnly,
            @ApiParam(required = false, defaultValue = "false", value = "If true, it will only show recommended content.")
            @QueryParam("recommendedOnly") @DefaultValue(value="false") boolean recommendedOnly,
            @ApiParam(required = false, defaultValue = "false", value = "If true, it will only offShelf content.")
            @QueryParam("offShelfOnly") @DefaultValue(value="false") boolean offShelfOnly,
            @BeanParam PaginationBeanParam paginationBeanParam
            ) throws Exception {

        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                		"publishedContentOnly="+publishedContentOnly,
                		"recommendedOnly="+recommendedOnly,
                        "offShelfOnly="+offShelfOnly
                		), ','));

        ApiResponse<ApiPagination<Content>> response = new ApiResponse<>();
        
        Integer cpId = cpIdHttpServletAttributeExtractor.retrieveCpIdFromHttpServlet();

        ApiPagination<Content> pagination = new ApiPagination<>();
        pagination.setPageNumber(paginationBeanParam.getPageNumber() == null ? 1 : paginationBeanParam.getPageNumber());
        pagination.setTotalRecords(coreDAO.getContentMapper().countAll(publishedContentOnly, recommendedOnly, offShelfOnly, cpId));
        pagination.setPageSize(paginationBeanParam.getPageSize() == null ? pagination.getTotalRecords() : paginationBeanParam.getPageSize());
        pagination.setTotalPages(pagination.getPageSize() == null ? 1 : (int)Math.ceil(pagination.getTotalRecords() / (double) pagination.getPageSize()));

        List<Content> contentList = coreDAO.getContentMapper().getAll(publishedContentOnly, recommendedOnly, offShelfOnly, cpId, paginationBeanParam.getLimit(), paginationBeanParam.getOffset());

        pagination.setList(contentList.stream().map(c -> {
            try {
                return contentResponseBuilder.build(c);
            }
            catch (Exception e){
                throw new RuntimeException(e);
            }
        }).collect(Collectors.toList()));

        response.setData(pagination);

        return response;
    }
    
    
    @GET
    @Path("/{" + MusicSuiteConstants.ID + "}/countContent")
    public int countContent(
            @ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.ID) Long id
    ) throws Exception {
        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        "id="+id
                ), ',')
        );
        int content = coreDAO.getContentMapper().countContent(id);
        return content;
    }
    
    @GET
    @Path("/record-label/{recordLabelId}")
    public ApiResponse<ApiPagination<Content>> getByRecordLabelId(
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

        ApiResponse<ApiPagination<Content>> response = new ApiResponse<>();

        ApiPagination<Content> pagination = new ApiPagination<>();
        pagination.setPageNumber(paginationBeanParam.getPageNumber() == null ? 1 : paginationBeanParam.getPageNumber());
        pagination.setTotalRecords(coreDAO.getContentMapper().countByRecordLabelId(recordLabelId));
        pagination.setPageSize(paginationBeanParam.getPageSize() == null ? pagination.getTotalRecords() : paginationBeanParam.getPageSize());
        pagination.setTotalPages(pagination.getPageSize() == null ? 1 : (int)Math.ceil(pagination.getTotalRecords() / (double) pagination.getPageSize()));

        List<Content> contentList = coreDAO.getContentMapper().getByRecordLabelId(recordLabelId, paginationBeanParam.getLimit(), paginationBeanParam.getOffset());

        pagination.setList(contentList.stream().map(a -> {
            try {
                return contentResponseBuilder.build(a);
            }
            catch (Exception e){
                throw new RuntimeException(e);
            }
        }).collect(Collectors.toList()));

        response.setData(pagination);

        return response;
    }
    
    @GET
    @Path("/content-service/content-service-package-list")
    public List<ContentServicePackage> getAllContentServicePackage(
    		 @ApiParam(required = true)
             @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId
    		) throws Exception{
    	logger.info("Start method: {}. ",
                new Object(){}.getClass().getEnclosingMethod().getName());
        List<ContentServicePackage> contentList = coreDAO.getContentServicePackageMapper().getAllByContentServicePackage();
        return contentList;
    }
    
    @GET
    @Path("/content-service/serviceId")
    public ApiResponse<ApiPagination<Content>> getByServiceId(
            @ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
            @ApiParam(required = true)
            @QueryParam("serviceIds") List<Long> serviceIds,
            @BeanParam PaginationBeanParam paginationBeanParam
    ) throws Exception {
        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        "serviceIds="+serviceIds,
                        paginationBeanParam.toString()
                ), ',')
        );

        ApiResponse<ApiPagination<Content>> response = new ApiResponse<>();

        ApiPagination<Content> pagination = new ApiPagination<>();
        pagination.setPageNumber(paginationBeanParam.getPageNumber() == null ? 1 : paginationBeanParam.getPageNumber());
        pagination.setTotalRecords(coreDAO.getContentMapper().countByServiceId(serviceIds));
        pagination.setPageSize(paginationBeanParam.getPageSize() == null ? pagination.getTotalRecords() : paginationBeanParam.getPageSize());
        pagination.setTotalPages(pagination.getPageSize() == null ? 1 : (int)Math.ceil(pagination.getTotalRecords() / (double) pagination.getPageSize()));

        List<Content> contentList = coreDAO.getContentMapper().getByServiceIds(serviceIds, paginationBeanParam.getLimit(), paginationBeanParam.getOffset());

        pagination.setList(contentList.stream().map(a -> {
            try {
                return contentResponseBuilder.build(a);
            }
            catch (Exception e){
                throw new RuntimeException(e);
            }
        }).collect(Collectors.toList()));

        response.setData(pagination);

        return response;
    }

    @GET
    @Path("/order/approvedDate")
    public ApiResponse<ApiPagination<Content>> getOrderedByApprovedDate(
            @ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
            @BeanParam PaginationBeanParam paginationBeanParam
    ) throws Exception {

        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(paginationBeanParam.toString()), ','));

        ApiResponse<ApiPagination<Content>> response = new ApiResponse<>();
        
        Integer cpId = cpIdHttpServletAttributeExtractor.retrieveCpIdFromHttpServlet();

        ApiPagination<Content> pagination = new ApiPagination<>();
        pagination.setPageNumber(paginationBeanParam.getPageNumber() == null ? 1 : paginationBeanParam.getPageNumber());
        pagination.setTotalRecords(coreDAO.getContentMapper().countAll(false, false, false, cpId));
        pagination.setPageSize(paginationBeanParam.getPageSize() == null ? pagination.getTotalRecords() : paginationBeanParam.getPageSize());
        pagination.setTotalPages(pagination.getPageSize() == null ? 1 : (int)Math.ceil(pagination.getTotalRecords() / (double) pagination.getPageSize()));

        List<Content> contentList = coreDAO.getContentMapper().getOrderedByApprovedDate(cpId, paginationBeanParam.getLimit(), paginationBeanParam.getOffset());

        pagination.setList(contentList.stream().map(c -> {
            try {
                return contentResponseBuilder.build(c);
            }
            catch (Exception e){
                throw new RuntimeException(e);
            }
        }).collect(Collectors.toList()));

        response.setData(pagination);

        return response;
    }
    
    
    @ApiOperation("Filter content by multiple criterias. Please take note that modification of Approved content wont be reflect in the result.")
    @GET
    @Path("/filter")
    public ApiResponse<ApiPagination<Content>> getFiltered(
            @ApiParam(required = true, value = "ID for tracing and troubleshooting purposes.")
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
            @BeanParam PaginationBeanParam paginationBeanParam,
            @ApiParam(required = false, value = "Filter by approval status: 0 - Waiting for approval, 1 - Approved, 2 - Rejected, 4-Approved and edited, 5- Outdated draft, 6- Reject and archive, 7- Approved and archive  ")
            @QueryParam("approvalStatus") String approvalStatus,
            @ApiParam(required = false, value = "Filter by service ids.")
            @QueryParam("serviceIds") List<Long> serviceIds,
            @ApiParam(required = false, value = "Keywords to filter the column values.")
            @QueryParam("keyword") String keyword,
            @ApiParam(required = false, defaultValue = "false", value = "If true, it will only show published content.")
            @QueryParam("publishedContentOnly") @DefaultValue(value="false") boolean publishedContentOnly,
            @ApiParam(required = false) 
            @QueryParam("contentIdsToExclude") List<Long> contentIdsToExclude,
            @ApiParam(required = false, defaultValue = "false", value = "If true, it will search latest data, and will respond slower.")
            @QueryParam("realTimeSearch") @DefaultValue(value="false") boolean realTimeSearch,
            @ApiParam(required = false, defaultValue = "false", value = "If true, it will only show recommended content.")
            @QueryParam("recommendedOnly") @DefaultValue(value="false") boolean recommendedOnly,
            @ApiParam(required = false, defaultValue = "false", value = "If true, it will only offShelf content.")
            @QueryParam("offShelfOnly") @DefaultValue(value="false") boolean offShelfOnly
    ) throws Exception {

        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        paginationBeanParam.toString(),
                        "approvalStatus="+approvalStatus,
                        "serviceIds="+serviceIds,
                        "keyword="+keyword,
                        "publishedContentOnly="+publishedContentOnly,
                        "contentIdsToExclude="+contentIdsToExclude,
                        "realTimeSearch="+realTimeSearch,
                        "recommendedOnly="+recommendedOnly,
                        "offShelfOnly="+offShelfOnly
                ), ','));
        
        String res = contentIdsToExclude.stream()
        		.map(Object::toString)
        		.collect(Collectors.joining(","));

        return this.getFilteredByExcludedIds(
        		referenceId, 
        		paginationBeanParam, 
        		approvalStatus, 
        		serviceIds, 
        		keyword, 
        		publishedContentOnly, 
        		contentIdsToExclude.size() > 0 ? res : null, 
        		realTimeSearch,
        		null,
        		recommendedOnly,
        		offShelfOnly
        		);
    }
    

    @ApiOperation("Filter content by multiple criterias. Please take note that modification of Approved content wont be reflect in the result.")
    @POST
    @Path("/filter-by-excluded-ids")
    public ApiResponse<ApiPagination<Content>> getFilteredByExcludedIds(
            @ApiParam(required = true, value = "ID for tracing and troubleshooting purposes.")
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
            @BeanParam PaginationBeanParam paginationBeanParam,
            @ApiParam(required = false, value = "Filter by approval status: 0 - Waiting for approval, 1 - Approved, 2 - Rejected, 4-Approved and edited, 5- Outdated draft, 6- Reject and archive, 7- Approved and archive  ")
            @QueryParam("approvalStatus") String approvalStatus,
            @ApiParam(required = false, value = "Filter by service ids.")
            @QueryParam("serviceIds") List<Long> serviceIds,
            @ApiParam(required = false, value = "Keywords to filter the column values.")
            @QueryParam("keyword") String keyword,
            @ApiParam(required = false, defaultValue = "false", value = "If true, it will only show published content.")
            @QueryParam("publishedContentOnly") @DefaultValue(value="false") boolean publishedContentOnly,
            @ApiParam(required = false) 
            @FormParam("contentIdsToExclude") String contentIdsToExclude,
            @ApiParam(required = false, defaultValue = "false", value = "If true, it will search latest data, and will respond slower.")
            @QueryParam("realTimeSearch") @DefaultValue(value="false") boolean realTimeSearch,
            @ApiParam(required = false, value = "If provided, will filter contents by Record Label ID.")
            @QueryParam("recordLabelId") Integer recordLabelId,
            @ApiParam(required = false, defaultValue = "false", value = "If true, it will only show recommended content.")
            @QueryParam("recommendedOnly") @DefaultValue(value="false") boolean recommendedOnly,
            @ApiParam(required = false, defaultValue = "false", value = "If true, it will only offShelf content.")
            @QueryParam("offShelfOnly") @DefaultValue(value="false") boolean offShelfOnly
    ) throws Exception {

        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        paginationBeanParam.toString(),
                        "approvalStatus="+approvalStatus,
                        "serviceIds="+serviceIds,
                        "keyword="+keyword,
                        "publishedContentOnly="+publishedContentOnly,
                        "contentIdsToExclude="+contentIdsToExclude,
                        "realTimeSearch="+realTimeSearch,
                        "recordLabelId="+recordLabelId,
                        "recommendedOnly="+recommendedOnly,
                        "offShelfOnly="+offShelfOnly
                ), ','));

        ApiResponse<ApiPagination<Content>> response = new ApiResponse<>();
        
        ApprovalStatus actualApprovalStatus = ApprovalStatus.getEnumFromString(approvalStatus);
        
        if(keyword==null || keyword.isEmpty()) {
        	keyword = null;
        }
        
        List<Long> contentIdsToExcludeArr = new ArrayList<Long>();
        if (contentIdsToExclude == null || contentIdsToExclude.isEmpty()) {
        	contentIdsToExclude = null;
        	contentIdsToExcludeArr = null;
        } else {
        	for (String id: contentIdsToExclude.split(",")) {
        		contentIdsToExcludeArr.add(Long.valueOf(id));
        	}
        }
        
        if(serviceIds == null || serviceIds.isEmpty()) {
        	serviceIds = null;
        }
        
        Integer cpId = cpIdHttpServletAttributeExtractor.retrieveCpIdFromHttpServlet();
        
        ApiPagination<Content> pagination = new ApiPagination<>();
        pagination.setPageNumber(paginationBeanParam.getPageNumber() == null ? 1 : paginationBeanParam.getPageNumber());
        pagination.setTotalRecords(coreDAO.getContentMapper().countFiltered(actualApprovalStatus, serviceIds, keyword, publishedContentOnly, contentIdsToExcludeArr, realTimeSearch, cpId, recordLabelId,recommendedOnly,offShelfOnly));
        pagination.setPageSize(paginationBeanParam.getPageSize() == null ? pagination.getTotalRecords() : paginationBeanParam.getPageSize());
        pagination.setTotalPages(pagination.getPageSize() == null ? 1 : (int)Math.ceil(pagination.getTotalRecords() / (double) pagination.getPageSize()));
        
        List<Content> contentList = coreDAO.getContentMapper().getFiltered(
        		actualApprovalStatus, 
        		serviceIds, 
        		keyword, 
        		publishedContentOnly, 
        		contentIdsToExcludeArr, 
        		realTimeSearch, 
        		cpId, 
        		recordLabelId,
        		recommendedOnly,
        		offShelfOnly,
        		paginationBeanParam.getLimit(), 
        		paginationBeanParam.getOffset()
        		);

        pagination.setList(contentList.stream().map(c -> {
            try {
                return contentResponseBuilder.build(c);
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
    public ApiResponse<ApiPagination<Content>> getByContentProviderId(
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

        ApiResponse<ApiPagination<Content>> response = new ApiResponse<>();

        ApiPagination<Content> pagination = new ApiPagination<>();
        pagination.setPageNumber(paginationBeanParam.getPageNumber() == null ? 1 : paginationBeanParam.getPageNumber());
        pagination.setTotalRecords(coreDAO.getContentMapper().countByContentProviderId(contentProviderId));
        pagination.setPageSize(paginationBeanParam.getPageSize() == null ? pagination.getTotalRecords() : paginationBeanParam.getPageSize());
        pagination.setTotalPages(pagination.getPageSize() == null ? 1 : (int)Math.ceil(pagination.getTotalRecords() / (double) pagination.getPageSize()));

        List<Content> contentList = coreDAO.getContentMapper().getByContentProviderId(contentProviderId, paginationBeanParam.getLimit(), paginationBeanParam.getOffset());

        pagination.setList(contentList.stream().map(c -> {
            try {
                return contentResponseBuilder.build(c);
            }
            catch (Exception e){
                throw new RuntimeException(e);
            }
        }).collect(Collectors.toList()));

        response.setData(pagination);

        return response;
    }

    @GET
    @Path("/album/{albumId}")
    @ApiOperation("List album content")
    public ApiResponse<ApiPagination<Content>> getByAlbumId(
            @ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
            @ApiParam(required = true)
            @PathParam("albumId") long albumId,
            @ApiParam(required = false, defaultValue = "false", value = "if the result shall only show published content.")
            @QueryParam("publishedContentOnly") @DefaultValue(value="false") boolean publishedContentOnly,
            @ApiParam(required = false, defaultValue = "false", value = "If true, it will only show recommended content.")
            @QueryParam("recommendedOnly") @DefaultValue(value="false") boolean recommendedOnly,
            @ApiParam(required = false, defaultValue = "false", value = "If true, it will only offShelf content.")
            @QueryParam("offShelfOnly") @DefaultValue(value="false") boolean offShelfOnly,
            @ApiParam(required = false)
            @QueryParam("orderByDisplayPosition") Boolean orderByDisplayPosition, 
            @BeanParam PaginationBeanParam paginationBeanParam
    ) throws Exception {

        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        "albumId="+albumId,
                        "publishedContentOnly="+publishedContentOnly,
                        "recommendedOnly="+recommendedOnly,
                        "offShelfOnly="+offShelfOnly,
                        paginationBeanParam.toString()
                ), ',')
        );

        ApiResponse<ApiPagination<Content>> response = new ApiResponse<>();

        ApiPagination<Content> pagination = new ApiPagination<>();
        pagination.setPageNumber(paginationBeanParam.getPageNumber() == null ? 1 : paginationBeanParam.getPageNumber());
        pagination.setTotalRecords(coreDAO.getContentMapper().countByAlbumId(publishedContentOnly, recommendedOnly, offShelfOnly, albumId));
        pagination.setPageSize(paginationBeanParam.getPageSize() == null ? pagination.getTotalRecords() : paginationBeanParam.getPageSize());
        pagination.setTotalPages(pagination.getPageSize() == null ? 1 : (int)Math.ceil(pagination.getTotalRecords() / (double) pagination.getPageSize()));

        List<Content> contentList = coreDAO.getContentMapper().getByAlbumId(publishedContentOnly, recommendedOnly, offShelfOnly, albumId, orderByDisplayPosition, paginationBeanParam.getLimit(), paginationBeanParam.getOffset());

        pagination.setList(contentList.stream().map(c -> {

            try {
                return contentResponseBuilder.build(c);
            }
            catch (Exception e){
                throw new RuntimeException(e);
            }

        }).collect(Collectors.toList()));

        response.setData(pagination);

        return response;
    }
    
    @GET
    @Path("/service/{"+MusicSuiteConstants.SERVICE_CODE+"}/album/flat/{albumId}")
    @ApiOperation("List album content")
    public ApiResponse<ApiPagination<FlatContent>> getFlattenContentByAlbumId(
            @ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
            @ApiParam(required = true)
            @PathParam("albumId") long albumId,
            @ApiParam(required = false, value = "language ID of language to filter the content")
            @QueryParam("languageId") Long languageId,
            @ApiParam(required = false, defaultValue = "false", value = "if the result shall only show published content.")
            @QueryParam("publishedContentOnly") @DefaultValue(value="false") boolean publishedContentOnly,
            @ApiParam(required = false, defaultValue = "false", value = "If true, it will only show recommended content.")
            @QueryParam("recommendedOnly") @DefaultValue(value="false") boolean recommendedOnly,
            @ApiParam(required = false, defaultValue = "false", value = "If true, it will only offShelf content.")
            @QueryParam("offShelfOnly") @DefaultValue(value="false") boolean offShelfOnly,
            @ApiParam(required = false)
            @QueryParam("orderByDisplayPosition") Boolean orderByDisplayPosition, 
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.SERVICE_CODE) String serviceCode,
            @BeanParam PaginationBeanParam paginationBeanParam
    ) throws Exception {

        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        "albumId="+albumId,
                        "publishedContentOnly="+publishedContentOnly,
                        "recommendedOnly="+recommendedOnly,
                        "offShelfOnly="+offShelfOnly,
                        "serviceCode="+serviceCode,
                        paginationBeanParam.toString()
                ), ',')
        );

        ApiResponse<ApiPagination<FlatContent>> response = new ApiResponse<>();

        ApiPagination<FlatContent> pagination = new ApiPagination<>();
        pagination.setPageNumber(paginationBeanParam.getPageNumber() == null ? 1 : paginationBeanParam.getPageNumber());
        pagination.setTotalRecords(coreDAO.getContentMapper().countByAlbumId(publishedContentOnly, recommendedOnly, offShelfOnly, albumId));
        pagination.setPageSize(paginationBeanParam.getPageSize() == null ? pagination.getTotalRecords() : paginationBeanParam.getPageSize());
        pagination.setTotalPages(pagination.getPageSize() == null ? 1 : (int)Math.ceil(pagination.getTotalRecords() / (double) pagination.getPageSize()));
        
        Service service = MusicSuiteConstants.SERVICE_MAP.get(serviceCode);

        List<FlatContent> contentList = coreDAO.getContentMapper().getFlattenContentByAlbumId(publishedContentOnly, recommendedOnly, offShelfOnly, languageId, albumId, service.getId(), orderByDisplayPosition, paginationBeanParam.getLimit(), paginationBeanParam.getOffset());

        pagination.setList(contentList.stream().map(c -> {
            try {
            	c.getContentPlaybackList().stream().forEach(cp -> {
                    if(cp.getFile() != null){
                        if(new File(FileNameResolver.resolveFileName(cp.getFile())).exists()){
                        	cp.setUrl(MusicSuiteConstants.CONTENT_ASSETS_PERM_PATH + cp.getFile());
                        }
                    }
                });
            	
            	c.getArtist().stream().forEach(a -> {
                    if(a.getArtistImageUrl() != null){
                        a.setArtistImageUrl(MusicSuiteConstants.CONTENT_ASSETS_PERM_PATH + a.getArtistImageUrl());
                    }
                });
            	
            	c.getAlbum().stream().forEach(a -> {
                    if(a.getAlbumImageUrl() != null){
                        a.setAlbumImageUrl(MusicSuiteConstants.CONTENT_ASSETS_PERM_PATH + a.getAlbumImageUrl());
                    }
                });
            	
            	return c;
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
    @ApiOperation("List of contents, given the artistId")
    public ApiResponse<ApiPagination<Content>> getByArtistId(
            @ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
            @ApiParam(required = true)
            @PathParam("artistId") long artistId,
            @ApiParam(required = false, defaultValue = "false", value = "if the result shall only show published content.")
            @QueryParam("publishedContentOnly") @DefaultValue(value="false") boolean publishedContentOnly,
            @ApiParam(required = false, defaultValue = "false", value = "If true, it will only show recommended content.")
            @QueryParam("recommendedOnly") @DefaultValue(value="false") boolean recommendedOnly,
            @ApiParam(required = false, defaultValue = "false", value = "If true, it will only offShelf content.")
            @QueryParam("offShelfOnly") @DefaultValue(value="false") boolean offShelfOnly,
            @ApiParam(required = false)
            @QueryParam("orderByDisplayPosition") Boolean orderByDisplayPosition, 
            @BeanParam PaginationBeanParam paginationBeanParam
    ) throws Exception {

        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        "artistId="+artistId,
                        "publishedContentOnly="+publishedContentOnly,
                        "recommendedOnly="+recommendedOnly,
                        "offShelfOnly="+offShelfOnly,
                        paginationBeanParam.toString()
                ), ',')
        );

        ApiResponse<ApiPagination<Content>> response = new ApiResponse<>();

        ApiPagination<Content> pagination = new ApiPagination<>();
        pagination.setPageNumber(paginationBeanParam.getPageNumber() == null ? 1 : paginationBeanParam.getPageNumber());
        pagination.setTotalRecords(coreDAO.getContentMapper().countByArtistId(publishedContentOnly, recommendedOnly, offShelfOnly, artistId));
        pagination.setPageSize(paginationBeanParam.getPageSize() == null ? pagination.getTotalRecords() : paginationBeanParam.getPageSize());
        pagination.setTotalPages(pagination.getPageSize() == null ? 1 : (int)Math.ceil(pagination.getTotalRecords() / (double) pagination.getPageSize()));

        List<Content> contentList = coreDAO.getContentMapper().getByArtistId(publishedContentOnly, recommendedOnly, offShelfOnly, artistId, orderByDisplayPosition, paginationBeanParam.getLimit(), paginationBeanParam.getOffset());
        
        logger.info("{} contents from the artist id: {}", contentList.size(), artistId);

        pagination.setList(contentList.stream().map(c -> {

            try {
                return contentResponseBuilder.build(c);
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
    @ApiOperation("List content within Genre, optionally filter language")
    public ApiResponse<ApiPagination<Content>> getByGenreId(
            @ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
            @ApiParam(required = true)
            @PathParam("genreId") long genreId,
            @ApiParam(required = false, value = "language ID of language to filter the content")
            @QueryParam("languageId") Long languageId,
            @ApiParam(required = false, defaultValue = "false", value = "if the result shall only show published content.")
            @QueryParam("publishedContentOnly") @DefaultValue(value="false") boolean publishedContentOnly,
            @ApiParam(required = false, defaultValue = "false", value = "If true, it will only show recommended content.")
            @QueryParam("recommendedOnly") @DefaultValue(value="false") boolean recommendedOnly,
            @ApiParam(required = false, defaultValue = "false", value = "If true, it will only offShelf content.")
            @QueryParam("offShelfOnly") @DefaultValue(value="false") boolean offShelfOnly,
            @BeanParam PaginationBeanParam paginationBeanParam
    ) throws Exception {

        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        "genreId="+genreId,
                        "languageId="+languageId,
                        "publishedContentOnly="+publishedContentOnly,
                        "recommendedOnly="+recommendedOnly,
                        "offShelfOnly="+offShelfOnly,
                        paginationBeanParam.toString()
                ), ',')
        );
        
        if (languageId == null) {
        	languageId = null;
        }

        ApiResponse<ApiPagination<Content>> response = new ApiResponse<>();

        ApiPagination<Content> pagination = new ApiPagination<>();
        pagination.setPageNumber(paginationBeanParam.getPageNumber() == null ? 1 : paginationBeanParam.getPageNumber());
        pagination.setTotalRecords(coreDAO.getContentMapper().countByGenreId(publishedContentOnly, recommendedOnly, offShelfOnly, languageId, genreId));
        pagination.setPageSize(paginationBeanParam.getPageSize() == null ? pagination.getTotalRecords() : paginationBeanParam.getPageSize());
        pagination.setTotalPages(pagination.getPageSize() == null ? 1 : (int)Math.ceil(pagination.getTotalRecords() / (double) pagination.getPageSize()));

        List<Content> contentList = coreDAO.getContentMapper().getByGenreId(publishedContentOnly, recommendedOnly, offShelfOnly, languageId, genreId, paginationBeanParam.getLimit(), paginationBeanParam.getOffset());

        pagination.setList(contentList.stream().map(c -> {

            try {
                return contentResponseBuilder.build(c);
            }
            catch (Exception e){
                throw new RuntimeException(e);
            }

        }).collect(Collectors.toList()));

        response.setData(pagination);

        return response;

    }
    
    @GET
    @Path("/service/{"+MusicSuiteConstants.SERVICE_CODE+"}/genre/flat/{genreId}")
    @ApiOperation("List content within Genre, optionally filter language")
    public ApiResponse<ApiPagination<FlatContent>> getFlattenContentByGenreId(
            @ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
            @ApiParam(required = true)
            @PathParam("genreId") long genreId,
            @ApiParam(required = false, value = "language ID of language to filter the content")
            @QueryParam("languageId") Long languageId,
            @ApiParam(required = false, defaultValue = "false", value = "if the result shall only show published content.")
            @QueryParam("publishedContentOnly") @DefaultValue(value="false") boolean publishedContentOnly,
            @ApiParam(required = false, defaultValue = "false", value = "If true, it will only show recommended content.")
            @QueryParam("recommendedOnly") @DefaultValue(value="false") boolean recommendedOnly,
            @ApiParam(required = false, defaultValue = "false", value = "If true, it will only offShelf content.")
            @QueryParam("offShelfOnly") @DefaultValue(value="false") boolean offShelfOnly,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.SERVICE_CODE) String serviceCode,
            @BeanParam PaginationBeanParam paginationBeanParam
    ) throws Exception {

        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        "genreId="+genreId,
                        "languageId="+languageId,
                        "publishedContentOnly="+publishedContentOnly,
                        "recommendedOnly="+recommendedOnly,
                        "offShelfOnly="+offShelfOnly,
                        paginationBeanParam.toString()
                ), ',')
        );
        
        if (languageId == null) {
        	languageId = null;
        }

        ApiResponse<ApiPagination<FlatContent>> response = new ApiResponse<>();

        ApiPagination<FlatContent> pagination = new ApiPagination<>();
        pagination.setPageNumber(paginationBeanParam.getPageNumber() == null ? 1 : paginationBeanParam.getPageNumber());
        pagination.setTotalRecords(coreDAO.getContentMapper().countByGenreId(publishedContentOnly, recommendedOnly, offShelfOnly, languageId, genreId));
        pagination.setPageSize(paginationBeanParam.getPageSize() == null ? pagination.getTotalRecords() : paginationBeanParam.getPageSize());
        pagination.setTotalPages(pagination.getPageSize() == null ? 1 : (int)Math.ceil(pagination.getTotalRecords() / (double) pagination.getPageSize()));

        Service service = MusicSuiteConstants.SERVICE_MAP.get(serviceCode);
        List<FlatContent> contentList = coreDAO.getContentMapper().getFlattenContentByGenreId(publishedContentOnly, recommendedOnly, offShelfOnly, languageId, genreId, service.getId(), paginationBeanParam.getLimit(), paginationBeanParam.getOffset());

        pagination.setList(contentList.stream().map(c -> {
            try {
            	c.getContentPlaybackList().stream().forEach(cp -> {
                    if(cp.getFile() != null){
                        if(new File(FileNameResolver.resolveFileName(cp.getFile())).exists()){
                        	cp.setUrl(MusicSuiteConstants.CONTENT_ASSETS_PERM_PATH + cp.getFile());
                        }
                    }
                });

            	c.getArtist().stream().forEach(a -> {
                    if(a.getArtistImageUrl() != null){
                        a.setArtistImageUrl(MusicSuiteConstants.CONTENT_ASSETS_PERM_PATH + a.getArtistImageUrl());
                    }
                });
            	
            	c.getAlbum().stream().forEach(a -> {
                    if(a.getAlbumImageUrl() != null){
                        a.setAlbumImageUrl(MusicSuiteConstants.CONTENT_ASSETS_PERM_PATH + a.getAlbumImageUrl());
                    }
                });
            	
            	return c;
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
    public ApiResponse<ApiPagination<Content>> getByTagId(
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

        ApiResponse<ApiPagination<Content>> response = new ApiResponse<>();

        ApiPagination<Content> pagination = new ApiPagination<>();
        pagination.setPageNumber(paginationBeanParam.getPageNumber() == null ? 1 : paginationBeanParam.getPageNumber());
        pagination.setTotalRecords(coreDAO.getContentMapper().countByTagId(tagId));
        pagination.setPageSize(paginationBeanParam.getPageSize() == null ? pagination.getTotalRecords() : paginationBeanParam.getPageSize());
        pagination.setTotalPages(pagination.getPageSize() == null ? 1 : (int)Math.ceil(pagination.getTotalRecords() / (double) pagination.getPageSize()));

        List<Content> contentList = coreDAO.getContentMapper().getByTagId(tagId, paginationBeanParam.getLimit(), paginationBeanParam.getOffset());

        pagination.setList(contentList.stream().map(c -> {

            try {
                return contentResponseBuilder.build(c);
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
        // Set the 'publishedContentOnly' flag to false since we want to query the number of contents by their approval status
        countAll.setTotalRecords(coreDAO.getContentMapper().countFiltered(null, null, null, false, null, true, cpId, null, false, false));
        listCountWithCriteria.add(countAll);
        
        ApiCountWithCriteria countIncomplete = new ApiCountWithCriteria();
        countIncomplete.setCriteriaName("approvalStatus");
        countIncomplete.setCriteriaValue(String.valueOf(ApprovalStatus.INCOMPLETE));
        countIncomplete.setCriteriaDescription(ApprovalStatus.INCOMPLETE.getDescription());
        countIncomplete.setTotalRecords(coreDAO.getContentMapper().countFiltered(ApprovalStatus.INCOMPLETE, null, null, false, null, true, cpId, null, false, false));
        listCountWithCriteria.add(countIncomplete);

        ApiCountWithCriteria countPending = new ApiCountWithCriteria();
        countPending.setCriteriaName("approvalStatus");
        countPending.setCriteriaValue(String.valueOf(ApprovalStatus.PENDING));
        countPending.setCriteriaDescription(ApprovalStatus.PENDING.getDescription());
        countPending.setTotalRecords(coreDAO.getContentMapper().countFiltered(ApprovalStatus.PENDING, null, null, false, null, true, cpId, null, false, false));
        listCountWithCriteria.add(countPending);

        ApiCountWithCriteria countApproved = new ApiCountWithCriteria();
        countApproved.setCriteriaName("approvalStatus");
        countApproved.setCriteriaValue(String.valueOf(ApprovalStatus.APPROVED));
        countApproved.setCriteriaDescription(ApprovalStatus.APPROVED.getDescription());
        countApproved.setTotalRecords(coreDAO.getContentMapper().countFiltered(ApprovalStatus.APPROVED, null, null, false, null, true, cpId, null, false, false));
        listCountWithCriteria.add(countApproved);

        ApiCountWithCriteria countRejected = new ApiCountWithCriteria();
        countRejected.setCriteriaName("approvalStatus");
        countRejected.setCriteriaValue(String.valueOf(ApprovalStatus.REJECTED));
        countRejected.setCriteriaDescription(ApprovalStatus.REJECTED.getDescription());
        countRejected.setTotalRecords(coreDAO.getContentMapper().countFiltered(ApprovalStatus.REJECTED, null, null, false, null, true, cpId, null, false, false));
        listCountWithCriteria.add(countRejected);
        
        ApiCountWithCriteria countRejectedAndEdited = new ApiCountWithCriteria();
        countRejectedAndEdited.setCriteriaName("approvalStatus");
        countRejectedAndEdited.setCriteriaValue(String.valueOf(ApprovalStatus.REJECTED_AND_EDITED));
        countRejectedAndEdited.setCriteriaDescription(ApprovalStatus.REJECTED_AND_EDITED.getDescription());
        countRejectedAndEdited.setTotalRecords(coreDAO.getContentMapper().countFiltered(ApprovalStatus.REJECTED_AND_EDITED, null, null, false, null, true, cpId, null, false, false));
        listCountWithCriteria.add(countRejectedAndEdited);
        
        ApiCountWithCriteria countApprovedAndEdited = new ApiCountWithCriteria();
        countApprovedAndEdited.setCriteriaName("approvalStatus");
        countApprovedAndEdited.setCriteriaValue(String.valueOf(ApprovalStatus.APPROVED_AND_EDITED));
        countApprovedAndEdited.setCriteriaDescription(ApprovalStatus.APPROVED_AND_EDITED.getDescription());
        countApprovedAndEdited.setTotalRecords(coreDAO.getContentMapper().countFiltered(ApprovalStatus.APPROVED_AND_EDITED, null, null, false, null, true, cpId, null, false, false));
        listCountWithCriteria.add(countApprovedAndEdited);
      
        ApiCountWithCriteria countOutdatedDraft = new ApiCountWithCriteria();
        countOutdatedDraft.setCriteriaName("approvalStatus");
        countOutdatedDraft.setCriteriaValue(String.valueOf(ApprovalStatus.OUTDATED_DRAFT));
        countOutdatedDraft.setCriteriaDescription(ApprovalStatus.OUTDATED_DRAFT.getDescription());
//        countOutdatedDraft.setTotalRecords(coreDAO.getContentMapper().countFiltered(ApprovalStatus.OUTDATED_DRAFT, null, null, false, null, true, cpId, null));
        countOutdatedDraft.setTotalRecords(coreDAO.getContentMapper().countByUnusedApprovalStatuses(cpId, ApprovalStatus.OUTDATED_DRAFT.getValue()));
        listCountWithCriteria.add(countOutdatedDraft);
        
        ApiCountWithCriteria countRejectedAndArchive = new ApiCountWithCriteria();
        countRejectedAndArchive.setCriteriaName("approvalStatus");
        countRejectedAndArchive.setCriteriaValue(String.valueOf(ApprovalStatus.REJECTED_AND_ARCHIVED));
        countRejectedAndArchive.setCriteriaDescription(ApprovalStatus.REJECTED_AND_ARCHIVED.getDescription());
//        countRejectedAndArchive.setTotalRecords(coreDAO.getContentMapper().countFiltered(ApprovalStatus.REJECTED_AND_ARCHIVED, null, null, false, null, true, cpId, null));
        countRejectedAndArchive.setTotalRecords(coreDAO.getContentMapper().countByUnusedApprovalStatuses(cpId, ApprovalStatus.REJECTED_AND_ARCHIVED.getValue()));
        listCountWithCriteria.add(countRejectedAndArchive);
        
        ApiCountWithCriteria countApprovedAndArchived = new ApiCountWithCriteria();
        countApprovedAndArchived.setCriteriaName("approvalStatus");
        countApprovedAndArchived.setCriteriaValue(String.valueOf(ApprovalStatus.APPROVED_AND_ARCHIVED));
        countApprovedAndArchived.setCriteriaDescription(ApprovalStatus.APPROVED_AND_ARCHIVED.getDescription());
//        countApprovedAndArchived.setTotalRecords(coreDAO.getContentMapper().countFiltered(ApprovalStatus.APPROVED_AND_ARCHIVED, null, null, false, null, true, cpId, null));
        countApprovedAndArchived.setTotalRecords(coreDAO.getContentMapper().countByUnusedApprovalStatuses(cpId, ApprovalStatus.APPROVED_AND_ARCHIVED.getValue()));
        listCountWithCriteria.add(countApprovedAndArchived);

        response.setData(listCountWithCriteria);

        return response;
    }


    @GET
    @Path("/{"+MusicSuiteConstants.ID+"}")
    public ApiResponse<Content> getById(
            @ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.ID) long id,
            @ApiParam(required = false)
            @QueryParam("version") Integer version
            ) throws Exception {

        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList("id="+id,"version="+version), ',')
        );


        ApiResponse<Content> response = new ApiResponse<>();

        Content selected = null;
        
        if(version != null ){
        	selected = coreDAO.getContentMapper().getByIdAndVersion(id, version);
        }else{
        	selected = coreDAO.getContentMapper().getById(id);
        }
        
        if(selected == null) {
        	throw new IdNotExistedException().set(Metadata.ENTITY_NAME, "Content").set(Metadata.ID, id);
        }else{
        	if(selected.getApprovalStatus() == ApprovalStatus.APPROVED_AND_EDITED) {
            	String editedJson = selected.getEditedContent();
            	Content editedContent = this.mapper.readValue(editedJson, Content.class);
            	editedContent = contentResponseBuilder.build(editedContent);
            	response.setData(editedContent);
            } else if (selected.getApprovalStatus() == ApprovalStatus.REJECTED_AND_ARCHIVED) {
            	String editedJson = selected.getEditedContent();
            	Content editedContent = this.mapper.readValue(editedJson, Content.class);
            	editedContent = contentResponseBuilder.build(editedContent);
            	editedContent.setApprovalStatus(ApprovalStatus.REJECTED_AND_ARCHIVED);
            	editedContent.setApprovalStatusValue(ApprovalStatus.REJECTED_AND_ARCHIVED.getValue());
            	if (selected.getRejectedDate() != null) {
            		editedContent.setRejectedDate(selected.getRejectedDate());
            		editedContent.setReviewedBy(selected.getReviewedBy());
            		editedContent.setRejectedReason(selected.getRejectedReason());
            	}
            	response.setData(editedContent);
            } else {
            	response.setData(contentResponseBuilder.build(selected));
            }
        }
        logger.info("Return from method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(), response);
        return response;
    }
    
    @GET
    @Path("/{"+MusicSuiteConstants.ID+"}/version")
    public ApiResponse<String> getVersionForEditedContent(
    		@ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
            @ApiParam(required = true)
    		@PathParam(MusicSuiteConstants.ID) long id
    ) throws Exception {
    	logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList("id="+id), ',')
        );
    	ApiResponse<String> response = new ApiResponse<>();
    	// Used for REJECTED_AND_ARCHIVED
    	String selected = coreDAO.getContentMapper().getEditedContentVersion(id, ApprovalStatus.APPROVED_AND_EDITED.getValue());
    	if(selected == null) {
    		// Used for APPROVED_AND_EDITED
    		selected = coreDAO.getContentMapper().getEditedContentVersion(id, null);	
    	} 
    	if (selected == null) {
    		selected = "0";
    		
    	}
    	response.setData(selected);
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

        this.validateIdExists(id);

        Content content = coreDAO.getContentMapper().getById(id);

        String actualFileName = FileNameResolver.resolveFileName(content.getPromptFile());

        File actualFile = new File(actualFileName);

        if(!actualFile.exists()){
            throw new FileMissingException().set(ApiException.Metadata.FILE_NAME, content.getPromptFile());
        }

        InputStream promptFileInputStream = new FileInputStream(actualFile);

        ApiRawFileHolder apiRawFileHolder = new ApiRawFileHolder();

        apiRawFileHolder.setContentType(URLConnection.guessContentTypeFromName(content.getPromptFile()));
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
        response.setData(promptTempFileHandler.getTempPromptFile(MusicSuiteConstants.CONTENT_PROMPT_PATH, languageId, tempFileId));

        return response;
    }
    
    @GET
    @Path("/temp/prompt/channel/{channelId}/{tempFileId}")
    public ApiResponse<ApiRawFileHolder> getTempPromptByChannelId(
            @ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
            @ApiParam(required = true)
            @PathParam("channelId") Long channelId,
            @ApiParam(required = true)
            @PathParam("tempFileId") String tempFileId
    ) throws Exception {

        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        "channelId="+channelId,
                        "tempFileId="+tempFileId
                ), ',')
        );

        ApiResponse<ApiRawFileHolder> response = new ApiResponse<>();
        response.setData(promptTempFileHandler.getTempPromptFileByChannelId(MusicSuiteConstants.CONTENT_CHANNEL_PROMPT_PATH, channelId, tempFileId));

        return response;
    }
    
    @GET
    @Path("/temp/prompt/playback/{playbackId}/{tempFileId}")
    public ApiResponse<ApiRawFileHolder> getTempPromptByPlaybackId(
            @ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
            @ApiParam(required = true)
            @PathParam("playbackId") Long playbackId,
            @ApiParam(required = true)
            @PathParam("tempFileId") String tempFileId
    ) throws Exception {

        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        "playbackId="+playbackId,
                        "tempFileId="+tempFileId
                ), ',')
        );

        ApiResponse<ApiRawFileHolder> response = new ApiResponse<>();
        response.setData(promptTempFileHandler.getTempPromptFileByPlaybackId(MusicSuiteConstants.CONTENT_PLAYBACK_PROMPT_PATH, playbackId, tempFileId));

        return response;
    }
    
    
    /**
     * Validate Content ID should not exist.
     * 
     * @param referenceId
     * @param contentId
     * @param contentProviderId
     * @return
     * @throws Exception
     */
    @POST
    @Consumes(MediaType.APPLICATION_FORM_URLENCODED_VALUE)
    @Path("/validate/content-id")
    public ApiResponse<Boolean> validateContentId( 
    		@ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
    		@ApiParam(required = false) 
    		@FormParam("contentId") Long contentId,
    		@ApiParam(required = false)
    		@FormParam("contentProviderId") Long contentProviderId
    		) throws Exception {
    	
    	logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        "contentId="+contentId,
                        "contentProviderId="+contentProviderId
                ), ',')
        );
    	
    	ApiResponse<Boolean> response = new ApiResponse<>();
        response.setData(true);
        
        // Check for assigned Content ID Range and overlapping with other CP's Content ID Range
        if (contentProviderId != null) {
            ContentProvider currentContentProvider = coreDAO.getContentProviderMapper().getById(contentProviderId);
            if (currentContentProvider != null) {
        		if (currentContentProvider.getContentIdMin() == null || currentContentProvider.getContentIdMax() == null) {
        			
                	List<ContentProvider> contentProviderList = coreDAO.getContentProviderMapper().getAll(null, null);
                	
                    for (ContentProvider contentProvider: contentProviderList) {
                    	
                    	if (!Objects.equals(contentProvider.getId(), contentProviderId)) {
                    		if (contentProvider.getContentIdMin() == null || contentProvider.getContentIdMax() == null) {
                    			continue;
                    		} else {
                    			if (contentId >= contentProvider.getContentIdMin() && contentId <= contentProvider.getContentIdMax()) {
                        			throw new IdOverlappedException()
                            		.set(ApiException.Metadata.ENTITY_NAME, Content.class.getSimpleName())
                            		.set(ApiException.Metadata.ID, contentId);
                    			}
                    		}	
                    	}
                    	
                    }
                    
                    List<ContentProviderAdditionalIdRange> allContentProviderAdditionalIdRange = coreDAO.getContentProviderAdditionalIdRangeMapper().getAll();
                    
                    for (ContentProviderAdditionalIdRange contentProviderAdditionalIdRange: allContentProviderAdditionalIdRange) {
                    	
                    	if (!Objects.equals(contentProviderAdditionalIdRange.getId(), contentProviderId)) {
                    		if (contentProviderAdditionalIdRange.getContentIdMin() == null || contentProviderAdditionalIdRange.getContentIdMax() == null) {
                    			continue;
                    		} else {
                    			if (contentId >= contentProviderAdditionalIdRange.getContentIdMin() && contentId <= contentProviderAdditionalIdRange.getContentIdMax()) {
                        			throw new IdOverlappedException()
                            		.set(ApiException.Metadata.ENTITY_NAME, Content.class.getSimpleName())
                            		.set(ApiException.Metadata.ID, contentId);
                    			}
                    		}	
                    	}
                    	
                    }
        		} else {
        			boolean isInRange = false;
        			if (contentId >= currentContentProvider.getContentIdMin() && contentId <= currentContentProvider.getContentIdMax()) {
        				isInRange = true;
        			}
        			List<ContentProviderAdditionalIdRange> contentProviderAdditionalIdRangeList = coreDAO.getContentProviderAdditionalIdRangeMapper().getByContentProviderId(contentProviderId);
        			if(contentProviderAdditionalIdRangeList != null && !contentProviderAdditionalIdRangeList.isEmpty()) {
        				for(ContentProviderAdditionalIdRange contentProviderAdditionalIdRange : contentProviderAdditionalIdRangeList) {
        					if (contentId >= contentProviderAdditionalIdRange.getContentIdMin() && contentId <= contentProviderAdditionalIdRange.getContentIdMax()) {
        						isInRange = true;
                			}
        				}
        			}
        			
        			if(!isInRange) {
        				throw new IdNotInRangeException()
                		.set(ApiException.Metadata.ENTITY_NAME, Content.class.getSimpleName())
                		.set(ApiException.Metadata.ID, contentId);
        			}
        		}	
            }
        }

        // Check for duplicate Content ID
        Content selected = coreDAO.getContentMapper().getById(contentId);
        if(selected != null){
        	throw new IdAlreadyExistsException()
    		.set(ApiException.Metadata.ENTITY_NAME, Content.class.getSimpleName())
    		.set(ApiException.Metadata.ID, contentId);
        }

        logger.info("Return from method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                response);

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
        }
        else {
            if(artistIds!=null) {
		    	 List<String> artistIdStringList = Arrays.asList(artistIds.split(","));
		
		         artistIdStringList.stream().forEach((String strArtistId) -> {
		
		             try {
		
		                 long artistId;
		
		                 try {
		                     artistId = Long.parseLong(strArtistId);
		                 }
		                 catch(Exception e){
		                     throw new IdNotExistedException()
		                             .set(ApiException.Metadata.ENTITY_NAME, Artist.class.getSimpleName())
		                             .set(ApiException.Metadata.ID, strArtistId);
		                 }
		
		                 //note: might want to consider to better way to check multiple id at one time
		                 //rather than going back and forth to check each db
		                 Artist artist = coreDAO.getArtistMapper().getById(artistId);
		
		                 if(artist == null){
		                     throw new IdNotExistedException()
		                             .set(ApiException.Metadata.ENTITY_NAME, Artist.class.getSimpleName())
		                             .set(ApiException.Metadata.ID, artistId);
		                 }
		                 
		//                       If both content and artist found in db, no exclude, invalid.
		//                       If either content and artist name found in db, valid. 
		                 Content selected = coreDAO.getContentMapper().getByName(name);      
		                 if(selected != null){
		                    List<Artist> artistList = selected.getArtistList();
		                 	for(Artist artistObj : artistList) {
		                 		if(artistObj.equals(artist)) {
		                 			if(excludeId == null) {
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
		                 }
		             }
		             catch(Exception e){
		                 throw new RuntimeException(e);
		             }
		         });
            }
            // This is for web use. Since web create contents first, without artist
            else {
            	Content selected = coreDAO.getContentMapper().getByName(name);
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
    @Path("/validate/languageId")
    public ApiResponse<Boolean> validateLanguageId(
            @ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
            @ApiParam(required = false)
            @FormParam("languageId") Long languageId
    ) throws Exception {

        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        "languageId="+ languageId
                ), ',')
        );

        ApiResponse<Boolean> response = new ApiResponse<>();
        response.setData(true);
        
        if(languageId == null){
            throw new IdNotExistedException()
                    .set(ApiException.Metadata.ENTITY_NAME, Language.class.getSimpleName())
                    .set(ApiException.Metadata.ID, languageId);
        } else {
        	Language language = coreDAO.getLanguageMapper().getById(languageId);

            if(language == null){
                throw new IdNotExistedException()
                        .set(ApiException.Metadata.ENTITY_NAME, Language.class.getSimpleName())
                        .set(ApiException.Metadata.ID, languageId);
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
    @Path("/validate/{" + MusicSuiteConstants.ID + "}/editedContent")
    public ApiResponse<Boolean> validateIsExistApprovedAndEditedResult(
            @ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
            @ApiParam(required = true, value = "check contentId")
            @PathParam(MusicSuiteConstants.ID) Long id
    ) throws Exception {

        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        "id="+id
                ), ',')
        );

        ApiResponse<Boolean> response = new ApiResponse<>();
        int content = coreDAO.getContentMapper().countEditedContent(id);
        response.setData(content > 0);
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

        if(releaseDate != null && !releaseDate.isEmpty()){

            Date actualReleaseDate = DateConverter.convertStringToDateWithDatetimeFormat(releaseDate);
            
            // Put 5 minutes before actual NOW() time to allow batch upload work
            Calendar calendar = Calendar.getInstance();
            calendar.add(Calendar.MINUTE, -5);
            if(!DateRangeValidator.isValidDateRange(calendar.getTime(), actualReleaseDate)){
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

        if(deactivationDate != null && !deactivationDate.isEmpty()){

            Date actualDeactivationDate = DateConverter.convertStringToDateWithDatetimeFormat(deactivationDate);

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
    @Path("/validate/albumIds")
    public ApiResponse<Boolean> validateAlbumIds(
            @ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
            @ApiParam(required = false)
            @FormParam("albumIds") String albumIds
    ) throws Exception {

        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        "albumIds="+albumIds
                ), ',')
        );

        ApiResponse<Boolean> response = new ApiResponse<>();
        response.setData(true);

        if(albumIds != null){
            albumBatchValidator.validateIds(albumIds);
        }
        
        logger.info("Return from method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(), response);
        
        return response;
    }

    @POST
    @Consumes(MediaType.APPLICATION_FORM_URLENCODED_VALUE)
    @Path("/validate/isrcCode")
    public ApiResponse<Boolean> validateIsrcCode(
            @ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
            @ApiParam(required = false)
            @FormParam("isrcCode") String isrcCode
    ) throws Exception {

        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        "isrcCode="+isrcCode
                ), ',')
        );

        ApiResponse<Boolean> response = new ApiResponse<>();
        response.setData(true);

        if(isrcCode != null){

            if(!IsrcCodeValidator.isValidIsrcCode(isrcCode)){
                throw new ContentIsrcCodeInvalidException()
                        .set(ApiException.Metadata.VALUE, isrcCode);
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



    private ApiResponse<Boolean> validateInsert(
    		String referenceId,
    		ContentBeanParam contentBeanParam
    ) throws Exception {

        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        contentBeanParam.toString()
                ), ',')
        );

        ApiResponse<Boolean> response = new ApiResponse<>();
        response.setData(true);

        if(contentBeanParam.getId() != null) {
        	this.validateContentId(referenceId, contentBeanParam.getId(), contentBeanParam.getContentProviderId());	
        }
//      this.validateName(referenceId, contentBeanParam.getName(), contentBeanParam.getId(), contentBeanParam.getArtistIds());
        this.validateContentProviderId(referenceId, contentBeanParam.getContentProviderId());
        this.validateReleaseDate(referenceId, contentBeanParam.getReleaseDate());
        this.validateDeactivationDate(referenceId, contentBeanParam.getDeactivationDate());
        this.validateAlbumIds(referenceId, contentBeanParam.getAlbumIds());
        this.validateIsrcCode(referenceId, contentBeanParam.getIsrcCode());
        this.validateGenreIds(referenceId, contentBeanParam.getGenreIds());
        this.validateTagNames(referenceId, contentBeanParam.getTagNames());
        this.validateArtistIds(referenceId, contentBeanParam.getArtistIds());
//        this.validateTranslationNames(referenceId, contentBeanParam.getTranslationNames());
        this.validateRecordLabelId(referenceId, contentBeanParam.getRecordLabelId());
        this.validateLanguageId(referenceId, contentBeanParam.getLanguageId());

        logger.info("Return from method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(), response);

        return response;
    }
    
    @POST
    @Consumes(MediaType.APPLICATION_FORM_URLENCODED_VALUE)
    public ApiResponse<Long> insert(
            @ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
            @BeanParam ContentBeanParam contentBeanParam,
            @ApiParam(required = false, value="min-max (i.e. 100-200)")
            @FormParam("idRange") String idRange,
            @ApiParam(required = false)
            @FormParam("submittedBy") String submittedBy
            ) throws Exception {

        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        contentBeanParam.toString(),
                        "idRange="+idRange,
                        "submittedBy="+submittedBy
                ), ',')
        );
        
        ApiResponse<Long> response = new ApiResponse<>();
        
        Content content = new Content();
        if(StringUtils.isNotBlank(idRange)) {
        	Long contentIdMin = Long.parseLong(idRange.split("-")[0]);
        	Long contentIdMax = Long.parseLong(idRange.split("-")[1]);
        	
        	Integer isRangeIdAvailable = coreDAO.getContentMapper().isRangeIdAvailable(contentIdMin, contentIdMax);
        	
        	if(Objects.equals(isRangeIdAvailable, 1)) {
        		content.setContentIdMin(Long.parseLong(idRange.split("-")[0]));
                content.setContentIdMax(Long.parseLong(idRange.split("-")[1]));
        	}
        	else {
        		throw new ContentProviderIdRangeNotValidException()
        		.set(ApiException.Metadata.ENTITY_NAME, Content.class.getSimpleName())
        		.set(ApiException.Metadata.VALUE, idRange);
        	}
        }
        
        this.validateInsert(referenceId, contentBeanParam).getData();
        
        if (contentBeanParam.getId() != null) {
			content.setId(contentBeanParam.getId());
			if (contentBeanParam.getVersion() != null) {
				content.setVersion(contentBeanParam.getVersion() + 1);	
			} else {
				content.setVersion(0);
			}
		} else {
			content.setVersion(0);
			Long newContentId = null;
			if (content.getContentIdMin() != null && content.getContentIdMax() != null) {
				newContentId = coreDAO.getContentMapper().getNewNextId(content.getContentIdMin(), content.getContentIdMax());
				if(newContentId != null) {
    				content.setId(newContentId);
    			}
				else {
					content.setId(content.getContentIdMin());
				}
				logger.info("Set content id {} between id range {}", content.getId(), idRange);
			}
			else {
				if (contentBeanParam.getContentProviderId() != null) {
		            ContentProvider currentContentProvider = coreDAO.getContentProviderMapper().getById(contentBeanParam.getContentProviderId());
		            if (currentContentProvider != null) {
		        		if (currentContentProvider.getContentIdMin() != null && currentContentProvider.getContentIdMax() != null) {
		        			newContentId = coreDAO.getContentMapper().getNewNextId(currentContentProvider.getContentIdMin(), currentContentProvider.getContentIdMax());
		        			if(newContentId != null) {
		        				content.setId(newContentId);
		        				logger.info("Set content id {} within main range {}", newContentId, currentContentProvider.getContentIdMin() + "-" + currentContentProvider.getContentIdMax());
		        			}
		        		}
		        		if(newContentId == null) {
		        			List<ContentProviderAdditionalIdRange> contentProviderAdditionalIdRangeList = coreDAO.getContentProviderAdditionalIdRangeMapper().getByContentProviderId(contentBeanParam.getContentProviderId());
		        			for(ContentProviderAdditionalIdRange contentProviderAdditionalIdRange : contentProviderAdditionalIdRangeList) {
		        				newContentId = coreDAO.getContentMapper().getNewNextId(contentProviderAdditionalIdRange.getContentIdMin(), contentProviderAdditionalIdRange.getContentIdMax());
		        				if(newContentId != null) {
		        					content.setId(newContentId);
		        					logger.info("Set content id {} within additional range {}", newContentId, contentProviderAdditionalIdRange.getContentIdMin() + "-" + contentProviderAdditionalIdRange.getContentIdMax());
		        					break;
		        				}
		        			}
		        		}
		            }
				}
			}
		}
        content.setName(contentBeanParam.getName());

        if(contentBeanParam.getTranslationNames() != null && !contentBeanParam.getTranslationNames().isEmpty()){
            content.setTranslationList(TranslationNamesBatchExtractor.extractTranslationNames(contentBeanParam.getTranslationNames()));
        }
        
        if(contentBeanParam.getComment() != null && !contentBeanParam.getComment().isEmpty()) {
        	content.setComment(contentBeanParam.getComment());
        }

        content.setDescription(contentBeanParam.getDescription());

        if(contentBeanParam.getRecommended() != null){
            content.setRecommended(contentBeanParam.getRecommended());
        }
        
        if (contentBeanParam.getVersion() != null) {
        	content.setVersion(contentBeanParam.getVersion());
        }

        ContentProvider contentProvider = new ContentProvider();
        contentProvider.setId(contentBeanParam.getContentProviderId());
        content.setContentProvider(contentProvider);
        
        Language language = new Language();
        language.setId(contentBeanParam.getLanguageId());
        content.setLanguage(language);

        if(contentBeanParam.getReleaseDate() != null && !contentBeanParam.getReleaseDate().isEmpty()){
            Date releaseDate = DateConverter.convertStringToDateWithDatetimeFormat(contentBeanParam.getReleaseDate());
            content.setReleaseDate(releaseDate);
        }

        if(contentBeanParam.getDeactivationDate() != null && !contentBeanParam.getDeactivationDate().isEmpty()){
            Date deactivationDate = DateConverter.convertStringToDateWithDatetimeFormat(contentBeanParam.getDeactivationDate());
            content.setDeactivationDate(deactivationDate);
        }

        content.setIsrcCode(contentBeanParam.getIsrcCode());
        
        if (contentBeanParam.getRecordLabelId() != null) {
        	RecordLabel recordLabel = coreDAO.getRecordLabelMapper().getById(contentBeanParam.getRecordLabelId());
        	content.setRecordLabel(recordLabel);	
        }

        if(contentBeanParam.getGenreIds() != null && !contentBeanParam.getGenreIds().isEmpty()){
            content.setGenreList(GenreBatchExtractor.extractIds(contentBeanParam.getGenreIds()));
        }

        if(contentBeanParam.getTagNames() != null && !contentBeanParam.getTagNames().isEmpty()){
            content.setTagList(TagBatchExtractor.extractNames(contentBeanParam.getTagNames()));
        }

        if(contentBeanParam.getArtistIds() != null && !contentBeanParam.getArtistIds().isEmpty()){
            content.setArtistList(ArtistBatchExtractor.extractFromIds(contentBeanParam.getArtistIds()));
        }
        
        if(contentBeanParam.getAlbumIds() != null && !contentBeanParam.getAlbumIds().isEmpty()) {
        	content.setAlbumList(AlbumBatchExtractor.extractFromIds(contentBeanParam.getAlbumIds()));
        }

        if(submittedBy != null){
            content.setSubmittedBy(submittedBy);
        }
        
        if(contentBeanParam.getApprovedBy() != null && !contentBeanParam.getApprovedBy().isEmpty()){
            content.setApprovedBy(contentBeanParam.getApprovedBy());
        }
        
        content.setCreatedBy((String)MDC.get("_username"));
        content.setLastModifiedBy((String)MDC.get("_username"));
        content.setEditedContent(contentBeanParam.getEditedContent());

        promptTempFileHandler.saveTempFileAsActualPromptFile(contentBeanParam.getPromptTempFileIds(),
                MusicSuiteConstants.CONTENT_PROMPT_PATH, content, 0);

        int inserted = coreDAO.getContentMapper().insert(content);

        if(inserted > 0){

            if(content.getContentGenreList() != null){

                inserted = coreDAO.getContentGenreMapper().insertByContent(content);

                if(inserted <= 0){
                    throw new DataRelatedNotModifiedException()
                            .set(ApiException.Metadata.ENTITY_NAME, Genre.class.getSimpleName());
                }

            }

            if(content.getContentTagList() != null){

                content.getContentTagList().stream().forEach(t -> {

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

                inserted = coreDAO.getContentTagMapper().insertByContent(content);

                if(inserted <= 0){
                    throw new DataRelatedNotModifiedException()
                            .set(ApiException.Metadata.ENTITY_NAME, Tag.class.getSimpleName());
                }

            }

            if(content.getContentArtistList() != null){

                inserted = coreDAO.getContentArtistMapper().insertByContent(content);

                if(inserted <= 0){
                    throw new DataRelatedNotModifiedException()
                            .set(ApiException.Metadata.ENTITY_NAME, Artist.class.getSimpleName());
                }

            }
            
            if(content.getContentAlbumList() != null) {
            	inserted = coreDAO.getContentAlbumMapper().insertByContent(content);
            	if(inserted <= 0) {
            		throw new DataRelatedNotModifiedException()
            		.set(ApiException.Metadata.ENTITY_NAME,  Album.class.getSimpleName());
            	}
            }

            if(content.getTranslationList() != null){

                inserted = coreDAO.getContentTranslationMapper().insertByContent(content);

                if(inserted <= 0){
                    throw new DataRelatedNotModifiedException()
                            .set(ApiException.Metadata.ENTITY_NAME, Translation.class.getSimpleName());
                }

            }

        }

		if (MusicSuiteConstants.CONTENT_AUTO_APPROVAL) {

			inserted = coreDAO.getContentMapper().approve(content);

			if (inserted <= 0) {
				throw new DataNotAutoApprovedException().set(ApiException.Metadata.ENTITY_NAME,
						Content.class.getSimpleName());
			}

		}

        response.setData(content.getId());

        

        logger.info("Return from method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(), response);

        return response;
    }

    private long insertEditedContent(
			@ApiParam(required = true) 
			@HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
			@ApiParam(required = true, value = "Target ID to be updated") 
			@PathParam("target_id") long target_id,
			@ApiParam(required = true) 
			@QueryParam("target_version") Integer target_version,
			@BeanParam ContentBeanParam contentBeanParam,
			@ApiParam(required = false) 
			@QueryParam("serviceCode") String serviceCode,
			@BeanParam ContentServiceBeanParam contentServiceBeanParam
            ) throws Exception {

		logger.info("Start method: {}. {}", new Object() {
		}.getClass().getEnclosingMethod().getName(), StringUtils.join(
				Arrays.asList(
						"target_id=" + target_id, 
						"target_version=" + target_version, 
						contentBeanParam.toString(),
						"serviceCode=" + serviceCode, 
						"contentServiceBeanParam=" + contentServiceBeanParam.toString()),
				','));

        ApiResponse<Long> response = new ApiResponse<>();
        boolean isSuccess = this.validateUpdate(referenceId, target_id, contentBeanParam).getData();
        
        if(isSuccess == true){
        	
        	Content content = coreDAO.getContentMapper().getByIdAndVersion(target_id, target_version);
        	
        	String editedJson = content.getEditedContent();
        	Content editedContent = null;
        	if (editedJson != null && !editedJson.isEmpty()) {
        		editedContent = this.mapper.readValue(editedJson, Content.class);	
        	}

        	target_version = Integer.parseInt(coreDAO.getContentMapper().getLatestVersion(target_id)) + 1;
        	
        	Date earliestRecordCreateDate = DateConverter.convertStringToDateWithDatetimeFormat(coreDAO.getContentMapper().getContentEarliestCreatedDate(target_id));
        	
			content.setId(target_id);
			content.setVersion(target_version);
			content.setApprovalStatus(ApprovalStatus.APPROVED_AND_EDITED);
            content.setName(Optional.ofNullable(contentBeanParam.getName()).orElse(content.getName()));
            content.setRecordCreateDate(earliestRecordCreateDate);

             if(contentBeanParam.getTranslationNames() != null && !contentBeanParam.getTranslationNames().isEmpty()){
                 
            	 List<Translation> editedTranslation = TranslationNamesBatchExtractor.extractTranslationNames(contentBeanParam.getTranslationNames());
            	 
            	 for(Translation t : editedTranslation) {
            		 boolean hasExisting = false;
            		 for(Translation existing : content.getTranslationList()) {
            			 if(Objects.equals(existing.getLanguage().getId(), t.getLanguage().getId())) {
            				 if (t.getName() == null || t.getName().trim().isEmpty()) {
            					 existing.setName(null);
            					 existing.setPromptFile(null);
            					 existing.setPromptUrl(null);
            				 } else {
            					 existing.setName(t.getName());	 
            				 }
            				 hasExisting = true;
            				 break;
            			 }
            		 }
            		 
            		 if(!hasExisting) {
            			 if (t.getName() != null && !t.getName().trim().isEmpty()) {
	            			 Translation translation = new Translation();
	            			 Language language = coreDAO.getLanguageMapper().getById(t.getLanguage().getId());
	            			 translation.setLanguage(language);
	            			 translation.setName(t.getName());
	            			 content.getTranslationList().add(translation);
            			 }
            		 }
            	 }
             }
             
             if(contentBeanParam.getComment() != null && !contentBeanParam.getComment().isEmpty()) {
             	content.setComment(contentBeanParam.getComment());
             }

             content.setDescription(contentBeanParam.getDescription());

             if(contentBeanParam.getRecommended() != null){
                 content.setRecommended(contentBeanParam.getRecommended());
             }

             if(contentBeanParam.getContentProviderId() != null) {
            	 ContentProvider contentProvider = coreDAO.getContentProviderMapper().getById(contentBeanParam.getContentProviderId());
                 contentProvider.setId(contentBeanParam.getContentProviderId());
                 content.setContentProvider(contentProvider); 
             }
             
             if(contentBeanParam.getLanguageId() != null) {
            	 Language language = coreDAO.getLanguageMapper().getById(contentBeanParam.getLanguageId());
                 language.setId(contentBeanParam.getLanguageId());
                 content.setLanguage(language);
             }
             
             if(contentBeanParam.getRecordLabelId() != null) {
             	RecordLabel recordLabel = coreDAO.getRecordLabelMapper().getById(contentBeanParam.getRecordLabelId());
                 recordLabel.setId(contentBeanParam.getRecordLabelId());
                 content.setRecordLabel(recordLabel);
             } else {
             	content.setRecordLabel(null);
             }

             if(contentBeanParam.getReleaseDate() != null && !contentBeanParam.getReleaseDate().isEmpty()){
                 Date releaseDate = DateConverter.convertStringToDateWithDatetimeFormat(contentBeanParam.getReleaseDate());
                 content.setReleaseDate(releaseDate);
             }

             if(contentBeanParam.getDeactivationDate() != null && !contentBeanParam.getDeactivationDate().isEmpty()){
                 Date deactivationDate = DateConverter.convertStringToDateWithDatetimeFormat(contentBeanParam.getDeactivationDate());
                 content.setDeactivationDate(deactivationDate);
             }

             content.setIsrcCode(contentBeanParam.getIsrcCode());

             if(contentBeanParam.getGenreIds() != null && !contentBeanParam.getGenreIds().isEmpty()){
             	content.setGenreList(Arrays.stream(contentBeanParam.getGenreIds().split(",")).map(s -> s.trim()).distinct().map((String genreIdString) -> {
                     Genre genre = null;
 					try {
 						genre = coreDAO.getGenreMapper().getById(Long.parseLong(genreIdString));
 						genre.setId(Long.parseLong(genreIdString));
 					} catch (NumberFormatException e) {
 						logger.error("Failed to parse genreId {}", genreIdString, e);
 					} catch (SQLException e) {
 						logger.error("Failed to retrieve genre", e);
 					}
                     return genre;

                 }).collect(Collectors.toList()));
             } else {
             	content.setGenreList(Collections.<Genre>emptyList());
             }

             if(contentBeanParam.getTagNames() != null && !contentBeanParam.getTagNames().isEmpty()){
             	content.setTagList(Arrays.stream(contentBeanParam.getTagNames().split(",")).distinct().map((String tagIdString) -> {
                     Tag tag = null;
     				try {
     					tag = coreDAO.getTagMapper().getById(Long.parseLong(tagIdString));
     					tag.setName(tagIdString.trim());
     				} catch (NumberFormatException e) {
     					logger.error("Failed to parse tagId: {}", tagIdString, e);
     				} catch (SQLException e) {
     					logger.error("Failed to retrieve tag", e);
     				}
                     return tag;

                 }).collect(Collectors.toList()));
             } else {
             	content.setTagList(Collections.<Tag>emptyList());
             }

             if(contentBeanParam.getArtistIds() != null && !contentBeanParam.getArtistIds().isEmpty()){
             	content.setArtistList(Arrays.stream(contentBeanParam.getArtistIds().split(",")).map(s -> s.trim()).distinct().map((String artistIdString) -> {
                    Artist artist = null;
 					try {
 						artist = coreDAO.getArtistMapper().getById(Long.parseLong(artistIdString));
 						artist.setId(Long.parseLong(artistIdString));
 					} catch (NumberFormatException e) {
 						logger.error("Failed to parse artistId: {}", artistIdString, e);
 					} catch (SQLException e) {
 						logger.error("Failed to retrieve artist", e);
 					}
                     return artist;
                 }).collect(Collectors.toList()));
             } else {
             	content.setArtistList(Collections.<Artist>emptyList());
             }
             
             if(contentBeanParam.getAlbumIds() != null && !contentBeanParam.getAlbumIds().isEmpty()) {
             	content.setAlbumList(Arrays.stream(contentBeanParam.getAlbumIds().split(",")).map(s -> s.trim()).distinct().map((String albumIdString) -> {
                    Album album = null;
 					try {
 						album = coreDAO.getAlbumMapper().getById(Long.parseLong(albumIdString));
 						album.setId(Long.parseLong(albumIdString));
 					} catch (NumberFormatException e) {
 						logger.error("Failed to parse albumId: {}", albumIdString, e);
 					} catch (SQLException e) {
 						logger.error("Failed to retrieve album", e);
 					}
                     return album;
                 }).collect(Collectors.toList()));
             } else {
             	content.setAlbumList(Collections.<Album>emptyList());
             }

             if(contentBeanParam.getApprovedBy() != null && !contentBeanParam.getApprovedBy().isEmpty()){
                 content.setApprovedBy(contentBeanParam.getApprovedBy());
             }
             
             if (editedContent != null) {
            	 if (editedContent.getContentServiceList() != null && !editedContent.getContentServiceList().isEmpty()) {
    				 content.setContentServiceList(editedContent.getContentServiceList());
    			 } 
             }
				
             if (serviceCode != null) {
 				boolean insertNewService = false;
 				Service service = MusicSuiteConstants.SERVICE_MAP.get(serviceCode);
 				ContentService contentService = null;
 				for (ContentService cs: content.getContentServiceList()) {
 					if (cs.getService().getId() == service.getId()) {
 						contentService = cs;
 						break;
 					}
 				}
 				
 				if (contentService == null) {
 					insertNewService = true;
 					contentService = new ContentService();
 					contentService.setService(service);
 				}
 				if (contentServiceBeanParam.getGiftAllowed() != null) {
 					contentService.setGiftAllowed(contentServiceBeanParam.getGiftAllowed());
 				}
 				if (contentServiceBeanParam.getCharged() != null) {
 					contentService.setCharged(contentServiceBeanParam.getCharged());
 				}
 				if (contentServiceBeanParam.getRenewable() != null) {
 					contentService.setRenewable(contentServiceBeanParam.getRenewable());
 				}
 				contentService.setRedemptionPoint(contentServiceBeanParam.getRedemptionPoint());

 				if (contentServiceBeanParam.getDownloadPriceId() != null) {
 					Price downloadPrice = coreDAO.getPriceMapper().getById(contentServiceBeanParam.getDownloadPriceId());
 					contentService.setDownloadPrice(downloadPrice);
 				}
 				if (contentServiceBeanParam.getRenewalPriceId() != null) {
 					Price renewalPrice = coreDAO.getPriceMapper().getById(contentServiceBeanParam.getRenewalPriceId());
 					contentService.setRenewalPrice(renewalPrice);
 				}
 				contentService.setDayLifecycle(contentServiceBeanParam.getDayLifecycle());
 				contentService.setRenewalDayLifecycle(contentServiceBeanParam.getRenewalDayLifecycle());
 				contentService.setDayLifecycleUnit(contentServiceBeanParam.getDayLifecycleUnit());
 				contentService.setRenewalDayLifecycleUnit(contentServiceBeanParam.getRenewalDayLifecycleUnit());
 				
 				if (insertNewService) {
 					content.getContentServiceList().add(contentService);
 				} else {
 					for (ContentService cs: content.getContentServiceList()) {
 						if (cs.getService().getCode().equalsIgnoreCase(contentService.getService().getCode())) {
 							cs = contentService;
 							break;
 						}
 					}
 				}
 			}
             
             content.setLastModifiedBy((String)MDC.get("_username"));

             promptTempFileHandler.saveTempFileAsActualPromptFile(
            		 contentBeanParam.getPromptTempFileIds(),
                     MusicSuiteConstants.CONTENT_PROMPT_PATH, 
                     content, 
                     target_version
                     );
             
             if(contentBeanParam.getPromptPlaybackFileIds() != null) {
            	 
            	 promptTempFileHandler.saveTempFileAsActualPlaybackFile(
            			 contentBeanParam.getPromptPlaybackFileIds(),
                         MusicSuiteConstants.CONTENT_PLAYBACK_FILE_PATH, 
                         content, 
                         target_version, 
                         content,
                         true
                         );
             } else {
         		if (editedContent != null) {
        			content.setContentPlaybackList(editedContent.getContentPlaybackList());
        		} 
             }
             
             if(contentBeanParam.getPromptPreviewFileIds() != null) {
            	 promptTempFileHandler.saveTempFileAsActualPreviewFile(
            			 contentBeanParam.getPromptPreviewFileIds(),
            			 MusicSuiteConstants.CONTENT_PREVIEW_FILE_PATH, 
            			 content, 
            			 target_version, 
            			 content, 
            			 contentBeanParam.getChannelIds(),
            			 true
            			 );
             } else {
        		if (editedContent != null) {
        			content.setContentPreviewList(editedContent.getContentPreviewList());
        		} 
             }

             if (content.getContentPreviewList() != null && !content.getContentPreviewList().isEmpty()) {
            	 content.getContentPreviewList().sort(Comparator.comparing(cp -> cp.getChannel().getId()));	 
             }

        	 content.setEditedContent(this.mapper.writerWithDefaultPrettyPrinter().writeValueAsString(content));
        	 coreDAO.getContentMapper().archive(target_id, target_version);
        	 coreDAO.getContentMapper().insertEditedContent(content);
        	 response.setData(content.getId());
        }

        logger.info("Return from method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(), response);

        return response.getData();
    }

    @POST
    @Consumes(MediaType.MULTIPART_FORM_DATA_VALUE)
    @Path("/temp/prompt/{languageId}")
    public ApiResponse<ApiTempFileHolder> insertTempPrompt(
            @ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
            @ApiParam(required = true)
            @PathParam("languageId") Long languageId,
            @ApiParam(required = true)
            @FormDataParam("contentId") Long contentId,
            @BeanParam PromptBeanParam promptBeanParam
    ) throws Exception {

        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        "languageId="+languageId,
                        "contentId="+contentId,
                        promptBeanParam.toString()
                ), ',')
        );

        ApiResponse<ApiTempFileHolder> response = new ApiResponse<>();

        ApiTempFileHolder tempFileHolder = new ApiTempFileHolder();

        // Validate language id and file type
        promptTempFileHandler.validateInsertTempPrompt(languageId, promptBeanParam);
        // Validate content id
        this.validateIdExists(contentId);

        tempFileHolder = promptTempFileHandler.insertTempPrompt(
        		MusicSuiteConstants.CONTENT_PROMPT_PATH,
                "/content", 
                languageId,
                promptBeanParam
                );
        response.setData(tempFileHolder);

        logger.info("Return from method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(), response);

        return response;
    }
    
    
    
    @POST
    @Consumes(MediaType.MULTIPART_FORM_DATA_VALUE)
    @Path("/temp/prompt/playback/{contentId}")
    public ApiResponse<ApiTempFileHolder> insertTempPromptByPlaybackId(
            @ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
            @ApiParam(required = true)
            @PathParam("contentId") Long contentId,
            @BeanParam PromptBeanParam promptBeanParam
    ) throws Exception {

        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        "contentId="+ contentId,
                        promptBeanParam.toString()
                ), ',')
        );

        ApiResponse<ApiTempFileHolder> response = new ApiResponse<>();
        ApiTempFileHolder tempFileHolder = new ApiTempFileHolder();
        
        // Validate file type
        promptTempFileHandler.validateInsertTempPromptByFileType(promptBeanParam);
        // Validate content id
        this.validateIdExists(contentId);

        tempFileHolder = promptTempFileHandler.insertTempPromptByPlaybackId(MusicSuiteConstants.CONTENT_PLAYBACK_FILE_PATH, "/content", contentId, promptBeanParam);
        response.setData(tempFileHolder);

        logger.info("Return from method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(), response);
        return response;
    }
    
    
    
    @POST
    @Consumes(MediaType.MULTIPART_FORM_DATA_VALUE)
    @Path("/temp/prompt/channel/{channelId}")
    public ApiResponse<ApiTempFileHolder> insertTempPromptByChannelId(
            @ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
            @ApiParam(required = true)
            @PathParam("channelId") Long channelId,
            @ApiParam(required = true)
            @FormDataParam("contentId") Long contentId,
            @BeanParam PromptBeanParam promptBeanParam
    ) throws Exception {

        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        "channelId="+channelId,
                        "contentId="+contentId,
                        promptBeanParam.toString()
                ), ',')
        );

        ApiResponse<ApiTempFileHolder> response = new ApiResponse<>();
        ApiTempFileHolder tempFileHolder = new ApiTempFileHolder();
        
        // Validate channel and file type
        promptTempFileHandler.validateInsertTempPromptByChannelId(channelId, promptBeanParam);
        // Validate content id
        this.validateIdExists(contentId);

    	tempFileHolder = promptTempFileHandler.insertTempPromptByChannelId(
    			MusicSuiteConstants.CONTENT_PREVIEW_FILE_PATH,
                "/content", 
                channelId,
                promptBeanParam
                );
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

        promptTempFileHandler.deleteTempPrompt(MusicSuiteConstants.CONTENT_PROMPT_PATH, languageId, tempFileId);

        logger.info("Return from method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(), response);

        return response;
    }

    /**
     * Validate content ID should exist.
     * @param id
     * @return
     * @throws Exception
     */
    private Content validateIdExists(long id) throws Exception {
        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        "id="+id
                ), ',')
        );

        Content selected = coreDAO.getContentMapper().getById(id);

        if(selected == null){
            throw new IdNotExistedException()
                    .set(ApiException.Metadata.ENTITY_NAME, Content.class.getSimpleName())
                    .set(ApiException.Metadata.ID, id);
        }

        logger.info("Return from method: {}.",
                new Object(){}.getClass().getEnclosingMethod().getName());

        return selected;
    }
    
    private Content validateIdAndVersion(long id, Integer version) throws Exception {

		logger.info("Start method: {}. {}", new Object() {
		}.getClass().getEnclosingMethod().getName(), StringUtils.join(Arrays.asList("id=" + id, "version="+version), ','));

		Content selected = coreDAO.getContentMapper().getByIdAndVersion(id, version);

		if (selected == null) {
			throw new IdNotExistedException().set(ApiException.Metadata.ENTITY_NAME, Content.class.getSimpleName())
					.set(ApiException.Metadata.ID, id);
		}

		logger.info("Return from method: {}. {}", new Object() {
		}.getClass().getEnclosingMethod().getName(), selected);

		return selected;
	}

    
    /**
     * Validate content ID should not exist.
     * @param referenceId
     * @param id
     * @return
     * @throws Exception
     */
    @Deprecated
    @POST
    @Consumes(MediaType.APPLICATION_FORM_URLENCODED_VALUE)
    @Path("/validate/id")
    public ApiResponse<Boolean> validateId( 
    		@ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
    		@ApiParam(required = false) 
    		@FormParam("id") long id
    		) throws Exception {
    	logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        "id="+id
                ), ',')
        );
    	
    	ApiResponse<Boolean> response = new ApiResponse<>();
        response.setData(true);
        Content selected = coreDAO.getContentMapper().getById(id);

        if(selected != null){
            throw new IdNotExistedException()
                    .set(ApiException.Metadata.ENTITY_NAME, Content.class.getSimpleName())
                    .set(ApiException.Metadata.ID, id);
        }

        logger.info("Return from method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                response);

        return response;
    }


    private ApiResponse<Boolean> validateReorder(
    		String referenceId,
            String contentIds
    ) throws Exception {

        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        "contentIds="+contentIds
                ), ',')
        );

        ApiResponse<Boolean> response = new ApiResponse<>();
        response.setData(true);
        
        if (contentIds != null && !contentIds.isEmpty()) {
            String []selectedContentIds = contentIds.split(",");
            for (int valid = 0 ; valid < selectedContentIds.length ; valid++) {
            	this.validateIdExists(Long.valueOf(selectedContentIds[valid]));
            }
        }

        logger.info("Return from method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(), response);

        return response;
    }

    
    @POST
    @Consumes(MediaType.APPLICATION_FORM_URLENCODED_VALUE)
    @Path("/all/reorder-contentalbum/{albumId}")
    public ApiResponse<Boolean> reorderContentsInAlbum(
    		@ApiParam(required = true)
    		@HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
    		@ApiParam(required = false)
    		@PathParam("albumId") Long albumId,
    		@ApiParam(required = false)
    		@FormParam("contentIds") String contentIds,
    		@ApiParam(required = false)
    		@FormParam("orderByDisplayPosition") Boolean orderByDisplayPosition
    		) throws Exception {
    	
        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                		"albumId="+albumId,
                		"contentIds="+contentIds,
                		"orderByDisplayPosition="+orderByDisplayPosition
                ), ',')
        );
        
        ApiResponse<Boolean> response = new ApiResponse<>();
        
        // Check if all the content's IDs and Album ID is valid
        Album album = coreDAO.getAlbumMapper().getById(albumId);
        response.setData(this.validateReorder(referenceId, contentIds).getData() && album != null);
        
        // If content and album are valid
        if(response.getData()) {
        	if (contentIds != null && !contentIds.isEmpty()) {
        		String []selectedContentIds = contentIds.split(",");
        		
        		List<ContentAlbum> tempContentAlbumList = new ArrayList<>();
        		for (int n = 0 ; n < selectedContentIds.length ; n++) {
        			ContentAlbum tempContentAlbum = coreDAO.getContentAlbumMapper().getByContentIdAndAlbumId(Long.valueOf(selectedContentIds[n]), albumId, false);
        			if (tempContentAlbum == null) {
        				// Newly added Content to this Album
        				tempContentAlbum = new ContentAlbum();
        				tempContentAlbum.setContentId(Long.valueOf(selectedContentIds[n]));
        				tempContentAlbum.setAlbumId(albumId);
        				tempContentAlbum.setDisplayPositionForContent(-1);
        			}
        			tempContentAlbum.setDisplayPosition(n+1L);
        			tempContentAlbumList.add(tempContentAlbum);
        		}
        		
        		coreDAO.getContentAlbumMapper().deleteByAlbumId(albumId);
        		
        		for (int m = 0 ; m < tempContentAlbumList.size(); m++) {
        			long currDisplayPos = tempContentAlbumList.get(m).getDisplayPositionForContent();
        			coreDAO.getContentAlbumMapper().insert(
        					tempContentAlbumList.get(m).getContentId(),
        					albumId, 
        					tempContentAlbumList.get(m).getDisplayPosition(),
        					currDisplayPos != -1 && currDisplayPos != 0 ? currDisplayPos : null
        					);
        		}
        	} else {
        		// Remove everything from content_albums
        		coreDAO.getContentAlbumMapper().deleteByAlbumId(albumId);
        	}
        }
        
        logger.info("Return from method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(), response);
        return response;
    }
    
    
    @POST
    @Consumes(MediaType.APPLICATION_FORM_URLENCODED_VALUE)
    @Path("/all/reorder-contentartist/{artistId}")
    public ApiResponse<Boolean> reorderContentsInArtist(
    		@ApiParam(required = true)
    		@HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
    		@ApiParam(required = false)
    		@PathParam("artistId") Long artistId,
    		@ApiParam(required = false)
    		@FormParam("contentIds") String contentIds,
    		@ApiParam(required = false)
    		@FormParam("orderByDisplayPosition") Boolean orderByDisplayPosition
    		) throws Exception {
    	logger.info("Start method: {}. {}",
    			new Object(){}.getClass().getEnclosingMethod().getName(),
    			StringUtils.join(Arrays.asList(
    					"artistId="+artistId,
    					"contentIds="+contentIds,
    					"orderByDisplayPosition="+orderByDisplayPosition
    			), ',')
    	);
    	
    	ApiResponse<Boolean> response = new ApiResponse<>();
    	
    	Artist artist = coreDAO.getArtistMapper().getById(artistId);
    	response.setData(this.validateReorder(referenceId, contentIds).getData() && artist != null);

    	if (response.getData() != null && response.getData()) {
    		if (contentIds != null && !contentIds.isEmpty()) {
    			List<ContentArtist> tempContentArtistList = new ArrayList<>();
    			long i = 0;
    			for (String contentId: contentIds.split(",")) {
    				ContentArtist tempContentArtist = coreDAO.getContentArtistMapper().getByContentIdAndArtistId(Long.valueOf(contentId), artistId, false);
    				if (tempContentArtist == null) {
    					// Newly added Content to this Artist
    					tempContentArtist = new ContentArtist();
    					tempContentArtist.setContentId(Long.valueOf(contentId));
    					tempContentArtist.setArtistId(artistId);
    					tempContentArtist.setDisplayPositionForContent(-1);
    				}
    				tempContentArtist.setDisplayPosition(i + 1L);
    				tempContentArtistList.add(tempContentArtist);
    				i++;
    			}
    			
    			coreDAO.getContentArtistMapper().deleteByArtistId(artistId);
    			
    			for (ContentArtist contentArtist: tempContentArtistList) {
    				long currDisplayPos = contentArtist.getDisplayPositionForContent();
    				coreDAO.getContentArtistMapper().insert(
    						contentArtist.getContentId(),
    						artistId,
    						contentArtist.getDisplayPosition(), 
    						currDisplayPos != -1 && currDisplayPos != 0 ? currDisplayPos : null
    						);
    			}
    		} else {
    			// Remove everything from content_artists
    			coreDAO.getContentArtistMapper().deleteByArtistId(artistId);
    		}
    	}
    	
    	logger.info("Return from method: {}. {}",
    			new Object(){}.getClass().getEnclosingMethod().getName(), response);
    	return response;
    }
    

    private ApiResponse<Boolean> validateUpdate(String referenceId,
                                                long id,
                                                ContentBeanParam contentBeanParam
            ) throws Exception {

        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        "id="+id,
                        contentBeanParam.toString()
                ), ',')
        );

        ApiResponse<Boolean> response = new ApiResponse<>();
        response.setData(true);

        this.validateIdExists(id);
//
//        if(contentBeanParam.getName() != null){
//            this.validateName(referenceId, contentBeanParam.getName(), id, contentBeanParam.getArtistIds());
//        }
//        
//        if(contentBeanParam.getRecordLabelId() != null) {
//        	this.validateRecordLabelId(referenceId, contentBeanParam.getRecordLabelId(), id);
//        }

//        if(contentBeanParam.getTranslationNames() != null){
//            this.validateTranslationNames(referenceId, contentBeanParam.getTranslationNames());
//        }

        if(contentBeanParam.getContentProviderId() != null){
            this.validateContentProviderId(referenceId, contentBeanParam.getContentProviderId());
        }

//        if(contentBeanParam.getReleaseDate() != null && !contentBeanParam.getReleaseDate().isEmpty()){
//            this.validateReleaseDate(referenceId, contentBeanParam.getReleaseDate());
//        }

        if(contentBeanParam.getDeactivationDate() != null && !contentBeanParam.getDeactivationDate().isEmpty()){
            this.validateDeactivationDate(referenceId, contentBeanParam.getDeactivationDate());
        }

        if(contentBeanParam.getAlbumIds() != null && !contentBeanParam.getAlbumIds().isEmpty()){
            this.validateAlbumIds(referenceId, contentBeanParam.getAlbumIds());
        }

        if(contentBeanParam.getIsrcCode() != null){
            this.validateIsrcCode(referenceId, contentBeanParam.getIsrcCode());
        }

        if(contentBeanParam.getGenreIds() != null){
            this.validateGenreIds(referenceId, contentBeanParam.getGenreIds());
        }

        if(contentBeanParam.getTagNames() != null){
            this.validateTagNames(referenceId, contentBeanParam.getTagNames());
        }

        if(contentBeanParam.getArtistIds() != null){
            this.validateArtistIds(referenceId, contentBeanParam.getArtistIds());
        }

        logger.info("Return from method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(), response);

        return response;

    }
    
    private ApiResponse<Boolean> validateUpdateIdAndVersion(String referenceId, long id, Integer version,
			ContentBeanParam contentBeanParam) throws Exception {

		logger.info("Start method: {}. {}", new Object() {
		}.getClass().getEnclosingMethod().getName(),
				StringUtils.join(Arrays.asList("id=" + id, contentBeanParam.toString()), ','));

		ApiResponse<Boolean> response = new ApiResponse<>();
		response.setData(true);

		this.validateIdAndVersion(id, version);

		logger.info("Return from method: {}. {}", new Object() {
		}.getClass().getEnclosingMethod().getName(), response.toString());

		return response;

	}

    /**
     * @param referenceId
     * @param target_id
     * @param contentBeanParam
     * @param target_version
     * @param show
     * @param serviceCode
     * @param contentServiceBeanParam
     * @return
     * @throws Exception
     */
    @PUT
    @Consumes(MediaType.APPLICATION_FORM_URLENCODED_VALUE)
    @Path("/{target_id}")
    public ApiResponse<Boolean> update(
            @ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
            @ApiParam(required = true, value="Target ID to be updated")
            @PathParam("target_id") long target_id,
            @BeanParam ContentBeanParam contentBeanParam,
            @QueryParam("target_version") Integer target_version,
            @ApiParam(required = false)
            @FormParam("show") Boolean show,
			@ApiParam(required = false) 
            @QueryParam("serviceCode") String serviceCode,
			@BeanParam ContentServiceBeanParam contentServiceBeanParam
            ) throws Exception {

		logger.info("Start method: {}. {}", new Object() {
		}.getClass().getEnclosingMethod().getName(), StringUtils.join(
				Arrays.asList(
						"target_id=" + target_id, 
						"target_version=" + target_version, 
						"show=" + show,
						"serviceCode=" + serviceCode, 
						contentBeanParam.toString(), 
						contentServiceBeanParam.toString()),
				','));
        
        String authUsername = (String)MDC.get("_username");
        logger.debug("authUsername: {}", authUsername);

        ApiResponse<Boolean> response = new ApiResponse<>();
        response.setData(this.validateUpdateIdAndVersion(referenceId, target_id, target_version, contentBeanParam).getData());

        if(response.getData() == true){
            Content selected = coreDAO.getContentMapper().getByIdAndVersion(target_id, target_version);
            
            if(selected.getApprovalStatus() == ApprovalStatus.APPROVED_AND_EDITED || selected.getApprovalStatus() == ApprovalStatus.APPROVED) {
            	this.insertEditedContent(referenceId, target_id, target_version, contentBeanParam, serviceCode, contentServiceBeanParam);
            }  else {
            	// Usually is INCOMPLETE or PENDING or REJECTED or REJECTED_AND_EDITED
            	if (selected.getApprovalStatus() == ApprovalStatus.REJECTED) {
            		selected.setApprovalStatus(ApprovalStatus.REJECTED_AND_EDITED);
            	}
            	
            	selected.setIsrcCode(contentBeanParam.getIsrcCode());	
            	
            	if(contentBeanParam.getName() != null){
                    selected.setName(contentBeanParam.getName());
                }
                
                if(contentBeanParam.getComment() != null) {
                	selected.setComment(contentBeanParam.getComment());
                }
                
                if (contentBeanParam.getVersion() != null) {
    				selected.setVersion(contentBeanParam.getVersion());
    			}

                selected.setDescription(contentBeanParam.getDescription());

                if(contentBeanParam.getRecommended() != null){
                    selected.setRecommended(contentBeanParam.getRecommended());
                }

                if(contentBeanParam.getContentProviderId() != null){
                    ContentProvider contentProvider = new ContentProvider();
                    contentProvider.setId(contentBeanParam.getContentProviderId());
                    selected.setContentProvider(contentProvider);
                }

                if(contentBeanParam.getReleaseDate() != null && !contentBeanParam.getReleaseDate().isEmpty()){
                    selected.setReleaseDate(DateConverter.convertStringToDateWithDatetimeFormat(contentBeanParam.getReleaseDate()));
                }

                if(contentBeanParam.getDeactivationDate() != null && !contentBeanParam.getDeactivationDate().isEmpty()){
                    selected.setDeactivationDate(DateConverter.convertStringToDateWithDatetimeFormat(contentBeanParam.getDeactivationDate()));
                }

                selected.setLastModifiedBy(authUsername);
                selected.setEditedContent(contentBeanParam.getEditedContent());

                if(show != null){
                    selected.setShow(show);
                }

                if(contentBeanParam.getGenreIds() != null && !contentBeanParam.getGenreIds().isEmpty()){
                    selected.setGenreList(GenreBatchExtractor.extractIds(contentBeanParam.getGenreIds()));
                }
                else {
                    selected.setGenreList(null);
                }

                if(contentBeanParam.getTagNames() != null && !contentBeanParam.getTagNames().isEmpty()){
                    selected.setTagList(TagBatchExtractor.extractNames(contentBeanParam.getTagNames()));
                }
                else {
                    selected.setTagList(null);
                }

                if(contentBeanParam.getArtistIds() != null && !contentBeanParam.getArtistIds().isEmpty()){
                    selected.setArtistList(ArtistBatchExtractor.extractFromIds(contentBeanParam.getArtistIds()));
                }
                else {
                    selected.setArtistList(null);
                }
                
                if(contentBeanParam.getAlbumIds() != null && !contentBeanParam.getAlbumIds().isEmpty()) {
                	selected.setAlbumList(AlbumBatchExtractor.extractFromIds(contentBeanParam.getAlbumIds()));
                }
                else {
                	selected.setAlbumList(null);
                }
                
                if(contentBeanParam.getRecordLabelId() != null){
                	if (contentBeanParam.getRecordLabelId() == -1) {
                		selected.setRecordLabel(null);	
                	} else {
                		RecordLabel recordLabel = new RecordLabel();
                        recordLabel.setId(contentBeanParam.getRecordLabelId());
                        selected.setRecordLabel(recordLabel);	
                	}
                }
                else {
                    selected.setRecordLabel(null);
                }
                
                if(contentBeanParam.getLanguageId() != null){
                    Language language = new Language();
                    language.setId(contentBeanParam.getLanguageId());
                    selected.setLanguage(language);
                }
                else {
                    selected.setLanguage(null);
                }
                
                if(contentBeanParam.getTranslationNames() != null && !contentBeanParam.getTranslationNames().isEmpty()){
                    List<Translation> translationEditList = TranslationNamesBatchExtractor.extractTranslationNames(contentBeanParam.getTranslationNames());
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
                        	
                        	if (tEdit.getName() != null && !tEdit.getName().trim().isEmpty()) {
	                            Translation translationToInsert = new Translation();
	                            translationToInsert.setLanguage(tEdit.getLanguage());
	                            translationToInsert.setName(tEdit.getName());
	                            selected.getTranslationList().add(translationToInsert);
                        	}
                        }
                    }
                }
                
                // Insert Content Language Translation Prompt Files
                if (contentBeanParam.getPromptTempFileIds() != null) {
                	promptTempFileHandler.saveTempFileAsActualPromptFile(
                    		contentBeanParam.getPromptTempFileIds(),
                            MusicSuiteConstants.CONTENT_PROMPT_PATH, 
                            selected, target_version
                            );	
                }
                
                // Insert Content Preview Channel Files
                if(contentBeanParam.getPromptPreviewFileIds() != null) {
					promptTempFileHandler.saveTempFileAsActualPreviewFile(
							contentBeanParam.getPromptPreviewFileIds(),
							MusicSuiteConstants.CONTENT_PREVIEW_FILE_PATH, 
							selected, 
							target_version, 
							selected,
							contentBeanParam.getChannelIds(),
							false
							);           	 
				}
                
                // Insert Content Playback Files
                if (contentBeanParam.getPromptPlaybackFileIds() != null) {
                	promptTempFileHandler.saveTempFileAsActualPlaybackFile(
                			contentBeanParam.getPromptPlaybackFileIds(), 
                			MusicSuiteConstants.CONTENT_PLAYBACK_FILE_PATH, 
                			selected, 
                			target_version,
                			selected,
                			false
                			);
                }


                logger.debug("Updating content: {}", selected.toString());
                int updated = coreDAO.getContentMapper().update(selected);
                
                if(updated > 0){

                    coreDAO.getContentGenreMapper().deleteByContentId(selected.getId());

                    if(selected.getContentGenreList() != null && !selected.getContentGenreList().isEmpty()){

                        updated = coreDAO.getContentGenreMapper().insertByContent(selected);

                        if(updated <= 0){
                            throw new DataRelatedNotModifiedException()
                                    .set(ApiException.Metadata.ENTITY_NAME, Genre.class.getSimpleName());
                        }
                    }

                    coreDAO.getContentTagMapper().deleteByContentId(selected.getId());

                    if(selected.getContentTagList() != null && !selected.getContentTagList().isEmpty()){

                        selected.getContentTagList().stream().forEach(t -> {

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


                        updated = coreDAO.getContentTagMapper().insertByContent(selected);

                        if(updated <= 0){
                            throw new DataRelatedNotModifiedException()
                                    .set(ApiException.Metadata.ENTITY_NAME, Tag.class.getSimpleName());
                        }
                    }
                    
                    // Process insertion and deletion of "content_artists"
                    updated = this.processInsertionAndDeletionOfContentArtists(selected.getId(), contentBeanParam.getArtistIds()) ? 1 : 0;
                    
                    // Process insertion and deletion of "content_albums"
                    updated = this.processInsertionAndDeletionOfContentAlbums(selected.getId(), contentBeanParam.getAlbumIds()) ? 1 : 0;

                    if(selected.getTranslationList() != null && !selected.getTranslationList().isEmpty()){

                        List<Translation> translationListToInsert = selected.getTranslationList().stream()
                                .filter(t -> t.getId() == null).collect(Collectors.toList());

                        List<Translation> translationListToUpdate = selected.getTranslationList().stream()
                                .filter(t -> t.getId() != null).collect(Collectors.toList());

                        for(Translation t : translationListToUpdate){
                        	
                        	if (t.getName() == null || t.getName().trim().isEmpty() ) {
                        		updated = coreDAO.getContentTranslationMapper().deleteById(t.getId());
                        	} else {
                        		updated = coreDAO.getContentTranslationMapper().update(t);	
                        	}

                            if(updated <= 0){
                                throw new DataRelatedNotModifiedException()
                                        .set(ApiException.Metadata.ENTITY_NAME, Translation.class.getSimpleName());
                            }
                        }

                        if(translationListToInsert != null && !translationListToInsert.isEmpty()){

                            selected.setTranslationList(translationListToInsert);

                            updated = coreDAO.getContentTranslationMapper().insertByContent(selected);

                            if(updated <= 0){
                                throw new DataRelatedNotModifiedException()
                                        .set(ApiException.Metadata.ENTITY_NAME, Translation.class.getSimpleName());
                            }
                        }
                    }
                    
                    if (selected.getApprovalStatus() == ApprovalStatus.INCOMPLETE) {
                    	Content contentCheck = coreDAO.getContentMapper().getByIdAndVersion(target_id, target_version);
                        if (ContentApprovalValidator.validateContentApproval(contentCheck)) {
                        	coreDAO.getContentMapper().updateToPending(contentCheck);
                        	logger.info("Flagged content from Incomplete to Pending");
                        } else {
                        	logger.error("Content is incomplete, dont flag to PENDING yet.");
                        }
                    }
				}

                if(MusicSuiteConstants.CONTENT_AUTO_APPROVAL){

                    logger.debug("Approving content: {}",selected);

                    updated = coreDAO.getContentMapper().approve(selected);

                    if(updated <= 0){
                        throw new DataNotAutoApprovedException()
                                .set(ApiException.Metadata.ENTITY_NAME, Content.class.getSimpleName());
                    }
                }
                response.setData((updated > 0));
            }  
        }

        logger.info("Return from method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(), response);
        return response;
    }
    
    private ApiResponse<Boolean> rejectCopyNoEmail(String referenceId, long id, Integer version,
			String rejectedReason, CommentBeanParam commentBeanParam) throws Exception {
    	
    	ApiResponse<Boolean> response = new ApiResponse<>();
        response.setData(false);
        
        if (id > 0 && version != null) {
            Content selected = this.validateIdAndVersion(id, version);
            selected.setReviewedBy((String)MDC.get("_username"));
            selected.setComment(commentBeanParam.getComment());
            selected.setRejectedReason(rejectedReason);
            
            int updated = coreDAO.getContentMapper().rejectCopy(selected);
            
            Content previousCopy = this.validateIdAndVersion(id, version - 1);
            if (previousCopy != null) {
            	if (previousCopy.getApprovalStatusValue() == 5) {
                	coreDAO.getContentMapper().approvedAndEdited(id, version - 1);
            	}
            }
            response.setData(updated > 0);
        }

    	return response;
    }
    
    @PUT
	@Consumes(MediaType.APPLICATION_FORM_URLENCODED_VALUE)
	@Path("/{" + MusicSuiteConstants.ID + "}/reject-copy/{version}")
	public ApiResponse<Boolean> rejectCopy(
			@ApiParam(required = true)
			@HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
			@ApiParam(required = true)
			@PathParam(MusicSuiteConstants.ID) long id,
			@ApiParam(required = true)
			@PathParam("version") Integer version,
			@ApiParam(required = true)
			@FormParam("rejectedReason") String rejectedReason,
			@BeanParam CommentBeanParam commentBeanParam
			) throws Exception {
        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        "id="+id,
                        "version="+version,
                        "rejectedReason="+rejectedReason,
                        commentBeanParam.toString()
                ), ','));
        
        ApiResponse<Boolean> response = this.rejectCopyNoEmail(referenceId, id, version, rejectedReason, commentBeanParam);
        
        sendEmailToNonTrustedCP(referenceId, Arrays.asList(id), "RBT-batch-reject");
        
        logger.info("Return from method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(), response);
        return response;
	}

    
    @PUT
    @Path("/{"+MusicSuiteConstants.ID+"}/off-shelf")
    @ApiOperation("Remove a content from public download. However subscriber who have this song in the collection can still use the content.")
    public ApiResponse<Boolean> offShelf(
            @ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
            @ApiParam(required = true, value = "content ID to be off-shelf")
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
       
        if(coreDAO.getContentMapper().getById(id) == null ) {
	       	 throw new IdNotExistedException()
	            .set(ApiException.Metadata.VALUE, id);
       }
        int updated = coreDAO.getContentMapper().offShelf(id, username);
        response.setData(updated > 0);
        logger.info("Return from method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(), response);
        return response;
    }
    
    @PUT
    @Path("/{"+MusicSuiteConstants.ID+"}/on-shelf")
    public ApiResponse<Boolean> onShelf(
    		@ApiParam(required=true)
    		@HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
    		@ApiParam(required=true, value="Content ID to be on-shelf")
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
    	
        if(coreDAO.getContentMapper().getById(id) == null ) {
	       	 throw new IdNotExistedException()
	            .set(ApiException.Metadata.VALUE, id);
        }
        
        int updated = coreDAO.getContentMapper().onShelf(id, username);
        response.setData(updated > 0);
        logger.info("Return from method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(), response);
        return response;
    }
    
    
    @PUT
    @Path("/{"+MusicSuiteConstants.ID+"}/replace-with/{newContentId}")
    @ApiOperation("Replace a old content with a new one. This replacement will happen in all subscriber's collection for all services")
    public ApiResponse<Boolean> replaceWith(
            @ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
            @ApiParam(required = true, value = "content ID of old content to be replaced")
            @PathParam(MusicSuiteConstants.ID) Long id,
            @ApiParam(required = true, value = "content ID of new content")
            @PathParam("newContentId") long newId
    ) throws Exception {
    	// TODO actual implementation
    	return null;
    }
    
    @PUT
    @Path("/{"+MusicSuiteConstants.ID+"}/transfer-record-label/{newRecordLabelId}")
    @ApiOperation("Transfer a content to a new record label")
    public ApiResponse<Boolean> transferMusicLabel(
            @ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
            @ApiParam(required = true, value = "content ID of content to be transfer ownership")
            @PathParam(MusicSuiteConstants.ID) Long id,
            @ApiParam(required = true, value = "Music Label ID")
            @PathParam("newRecordLabelId") Long newRecordLabelId
    ) throws Exception {
    	logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        "id="+id, 
                        "newRecordLabelId="+newRecordLabelId
                ), ',')
        );

        ApiResponse<Boolean> response = new ApiResponse<>();
        response.setData(false);
        
        String username = (String)MDC.get("_username");
        
        if(coreDAO.getContentMapper().getById(id) == null ) {
	       	 throw new IdNotExistedException()
	            .set(ApiException.Metadata.VALUE, id);
        }
        if(coreDAO.getRecordLabelMapper().getById(newRecordLabelId) == null ) {
	       	 throw new IdNotExistedException()
	            .set(ApiException.Metadata.VALUE, newRecordLabelId);
        }

        logger.debug("Replace old content id: {} with new music label id: {}", id, newRecordLabelId);

        int updated = coreDAO.getContentMapper().transferMusicLabel(id, newRecordLabelId, username);

        response.setData(updated > 0);

        logger.info("Return from method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(), response);

        return response;
    }
    
    
    @POST
    @Consumes(MediaType.APPLICATION_FORM_URLENCODED_VALUE)
    @Path("/batch-approve")
    public ApiResponse<Boolean> batchApprove(
    		@ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
            @ApiParam(required = true)
    		@QueryParam("approvalStatus") String approvalStatus,
            @ApiParam(required = true) 
            @FormParam("contentIds") String contentIds,
            @ApiParam(required = true) 
            @FormParam("versionIds") String versions
    		) throws Exception {
        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                		"approvalStatus="+approvalStatus,
                        "contentIds="+contentIds,
                        "versions="+versions
                ), ',')
        );
        ApiResponse<Boolean> response = new ApiResponse<>();
        response.setData(true);
        
        List<Long> contentIdsInLong = Arrays.asList(contentIds.split(",")).stream().map(Long::parseLong).collect(Collectors.toList());
        
    	if (approvalStatus.equalsIgnoreCase(ApprovalStatus.PENDING.toString())) {
    		for (Long contentId: contentIdsInLong) {
    			this.approveNoEmail(referenceId, contentId, new CommentBeanParam());
    		}
    	}
    	else if (approvalStatus.equalsIgnoreCase(ApprovalStatus.APPROVED_AND_EDITED.toString())) {
    		String[] version = versions.split(",");
    		int index = 0;
    		for (Long contentId: contentIdsInLong) {
    			this.approvedAfterEditedNoEmail(referenceId, contentId, Integer.parseInt(version[index]));
    			index++;
    		}
        } else {
        	return response;
        }
    	
    	sendEmailToNonTrustedCP(referenceId, contentIdsInLong, "RBT-batch-approve");
        response.setMessage("Content has been batch approved successfully.");
        return response;
    }
    
    private void sendEmailToNonTrustedCP(String referenceId, List<Long> contentIds, String templateName) throws SQLException {
    	
    	Map<ContentProvider, List<Content>> groupsOfContentByCp = contentIds.stream()
    		.map(contentId -> {
	    		try {
					return coreDAO.getContentMapper().getById(contentId);
				} catch (SQLException e) {
					return null;
				}
	    	}).filter(Objects::nonNull)
    		.filter(c -> c.getContentProvider() != null)
    		.collect(Collectors.groupingBy(cp -> cp.getContentProvider()));
    	
    	groupsOfContentByCp.entrySet().stream().forEach(entry -> {
    		ContentProvider cp = entry.getKey();
    		if(!BooleanUtils.toBoolean(cp.getIsTrustedCp())){
    			String contentIdsForCurrentCP = entry.getValue().stream().map(Content::getId).map(String::valueOf).collect(Collectors.joining(","));
    			logger.info("Eligible non trusted CP found: {}, corresponding contentIds attempted to approve: {}", 
    					cp, contentIdsForCurrentCP);
        		List<String> emails = null;
            	if(cp.getEmailGroup() != null) {
            		emails = Arrays.asList(cp.getEmailGroup().split(","));
            	}
            	TemplateRequest templateRequest = new TemplateRequest(
            			RequestHeader.builder()
        	    			.referenceId(referenceId)
        	    			.senderType(UserType.API)
        	    			.senderId(UUID.randomUUID().toString())
        	    			.recipientType(UserType.EMAIL)
        	    			.recipientIds(emails != null ? emails : null)
        	    			.channelCode(ChannelCode.API)
        	    			.actionCode(ActionCode.SEND_EMAIL)
        	    			.eventCode(EventCode.NOTIFY)
        	    			.build(),
            			RequestBody.builder()
            				.serviceParam("contentIds", contentIdsForCurrentCP)
            				.serviceParam("cpName", cp.getName())
            				.attachFile(false)
            				.language(com.unified.template.common.Language.ENGLISH)
            				.templateFormat(Format.HTML)
            				.templateName(templateName)
            				.build());
            	
            	String request = JsonUtils.serialize(templateRequest);
            	
            	jmsTemplateToTemplateModule.convertAndSend(request);
            	logger.info("Sent event to generic-template: {}", request);
    		}
    	});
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
    	
    	ApiResponse<Boolean> response = this.approveNoEmail(referenceId, id, commentBeanParam);
        
    	sendEmailToNonTrustedCP(referenceId, Arrays.asList(id), "RBT-batch-approve");
        
        logger.info("Return from method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(), response);

        return response;
    }
    
    private ApiResponse<Boolean> approveNoEmail(String referenceId, long id, CommentBeanParam commentBeanParam) 
    		throws Exception {

        ApiResponse<Boolean> response = new ApiResponse<>();
        response.setData(false);

        Content selected = this.validateIdExists(id);
        ContentApprovalValidator.validateContentApprovalThrowException(selected);
        
        selected.setReviewedBy((String)MDC.get("_username"));
        selected.setComment(commentBeanParam.getComment());
        selected.setApprovedBy((String)MDC.get("_username"));

        logger.debug("Approving content: {}",selected);

        int updated = coreDAO.getContentMapper().approve(selected);

        response.setData(updated > 0);
        response.setMessage("Content has been Approved successfully.");
        
        return response;
    }
    private ApiResponse<Boolean> approvedAfterEditedNoEmail(String referenceId,
    		long id, Integer target_version) throws Exception {

		ApiResponse<Boolean> response = new ApiResponse<>();
		response.setData(false);
		
		Content existingContent = coreDAO.getContentMapper().getByIdAndVersion(id, target_version);
		
		String editedJson = existingContent.getEditedContent();
    	Content selected = this.mapper.readValue(editedJson, Content.class);
	
    	if(!selected.getContentGenreList().isEmpty()) {
    		coreDAO.getContentGenreMapper().deleteByContentId(id);
        	coreDAO.getContentGenreMapper().insertByContent(selected);	
    	}
    	
    	String albumIds = null;
    	if (selected.getAlbumList().size() > 0) {
    		albumIds = "";
    	}
    	for (int i = 0 ; i < selected.getAlbumList().size(); i++) {
    		albumIds += selected.getAlbumList().get(i).getId();
    		if (i != selected.getAlbumList().size() - 1) {
    			albumIds += ",";
    		}
    	}
    	this.processInsertionAndDeletionOfContentAlbums(id, albumIds);

    	String artistIds = null;
    	if (selected.getArtistList().size() > 0) {
    		artistIds = "";
    	}
    	for (int j = 0 ; j < selected.getArtistList().size(); j++) {
    		artistIds += selected.getArtistList().get(j).getId();
    		if (j != selected.getArtistList().size() - 1) {
    			artistIds += ",";
    		}
    	}
    	this.processInsertionAndDeletionOfContentArtists(id, artistIds);
    	
    	if(!selected.getContentPlaybackList().isEmpty()) {
    		coreDAO.getContentPlaybackMapper().deleteByContentId(id);
    		coreDAO.getContentPlaybackMapper().insertByContent(selected);	
    	}

    	if(!selected.getContentPreviewList().isEmpty()) {
    		coreDAO.getContentPreviewMapper().deleteByContentId(id);
    		coreDAO.getContentPreviewMapper().insertByContent(selected);	
    	}
		
		if(selected.getTranslationList() != null && !selected.getTranslationList().isEmpty()) {
			
			coreDAO.getContentTranslationMapper().deleteByContentId(id);
			
			for (int i = 0 ; i < selected.getTranslationList().size() ; i++) {
				if (selected.getTranslationList().get(i).getName() != null 
						&& !selected.getTranslationList().get(i).getName().trim().isEmpty() ) {
					coreDAO.getContentTranslationMapper().insertByContentIndividually(
							selected.getId(), 
							selected.getTranslationList().get(i).getLanguage(), 
							selected.getTranslationList().get(i).getName(), 
							selected.getTranslationList().get(i).getPrompt()
							);
				}
			}
		}
		
		if(!selected.getContentServiceList().isEmpty()){
			coreDAO.getContentServiceMapper().deleteByContentId(id);
			coreDAO.getContentServiceMapper().insertByContent(selected);	
		}
		
		coreDAO.getContentMapper().approvedAndArchive(id); // flag original approved into 7 (approved and archived)

		int updated = 0;
		
		coreDAO.getContentMapper().deleteByIdAndApprovalStatus(id, ApprovalStatus.OUTDATED_DRAFT.getValue());
		coreDAO.getContentMapper().deleteByIdAndApprovalStatus(id, ApprovalStatus.REJECTED_AND_ARCHIVED.getValue());

		updated = coreDAO.getContentMapper().approvedAfterEdited(selected);
		
		response.setData(updated > 0);
		
		return response;
    }
    
    @PUT
	@Consumes(MediaType.APPLICATION_FORM_URLENCODED_VALUE)
	@Path("/{" + MusicSuiteConstants.ID + "}/approvedAfterEdited/{target_version}")
	public ApiResponse<Boolean> approvedAfterEdited(
			@ApiParam(required = true)
			@HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
			@ApiParam(required = true)
			@PathParam(MusicSuiteConstants.ID) long id, 
			@ApiParam(required = true)
			@PathParam("target_version") Integer target_version) throws Exception {

    	logger.info("Start method: {}. {}", new Object(){}.getClass().getEnclosingMethod().getName(),
				StringUtils.join(Arrays.asList(
						"id=" + id,
						"target_version="+target_version
						), ','));
    	ApiResponse<Boolean> response = this.approvedAfterEditedNoEmail(referenceId, id, target_version);
    	
    	sendEmailToNonTrustedCP(referenceId, Arrays.asList(id), "RBT-batch-approve");
    	
		logger.info("Return from method: {}. {}", 
				new Object() {}.getClass().getEnclosingMethod().getName(), response.toString());

    	return response;
	}

    
	@PUT
	@Consumes(MediaType.APPLICATION_FORM_URLENCODED_VALUE)
	@Path("/{" + MusicSuiteConstants.ID + "}/archive")
	public ApiResponse<Boolean> archive(
			@ApiParam(required = true)
			@HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
			@ApiParam(required = true)
			@PathParam(MusicSuiteConstants.ID) long id,
            @QueryParam("version") @DefaultValue(value="0") Integer version
			) throws Exception {

		logger.info("Start method: {}. {}", new Object() {
		}.getClass().getEnclosingMethod().getName(), StringUtils.join(Arrays.asList("id=" + id), ','));

		ApiResponse<Boolean> response = new ApiResponse<>();
		response.setData(false);
		
		int updated = 0;
		updated = coreDAO.getContentMapper().archive(id, version);

		logger.debug("Update content for archive: {}", updated);

		response.setData(updated > 0);

		logger.info("Return from method: {}. {}", new Object() {
		}.getClass().getEnclosingMethod().getName(), response.toString());

		return response;

	}
	
	@PUT
	@Consumes(MediaType.APPLICATION_FORM_URLENCODED_VALUE)
	@Path("/{" + MusicSuiteConstants.ID + "}/approvedAndEdited")
	public ApiResponse<Boolean> approvedAndEdited(
			@ApiParam(required = true)
			@HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
			@ApiParam(required = true)
			@PathParam(MusicSuiteConstants.ID) long id,
            @QueryParam("version") @DefaultValue(value="0") Integer version
			) throws Exception {

		logger.info("Start method: {}. {}", new Object() {
		}.getClass().getEnclosingMethod().getName(), StringUtils.join(Arrays.asList("id=" + id), ','));

		ApiResponse<Boolean> response = new ApiResponse<>();
		response.setData(false);
		
		int updated = 0;
		updated = coreDAO.getContentMapper().approvedAndEdited(id, version);

		logger.debug("Update content for archive: {}", updated);

		response.setData(updated > 0);

		logger.info("Return from method: {}. {}", new Object() {
		}.getClass().getEnclosingMethod().getName(), response.toString());

		return response;
	}
	
	
	@POST
	@Consumes(MediaType.APPLICATION_FORM_URLENCODED_VALUE)
	@Path("/batch-reject")
	public ApiResponse<Boolean> batchReject(
			@ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
            @ApiParam(required = true)
    		@QueryParam("approvalStatus") String approvalStatus,
            @ApiParam(required = true)
			@FormParam("rejectedReason") String rejectedReason
		) throws Exception {
		
		logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                		"approvalStatus="+approvalStatus,
                        "rejectedReason="+rejectedReason
                ), ',')
        );
		
		ApiResponse<Boolean> response = new ApiResponse<>();
		response.setData(true);
		
		List<String> contentRejectedReasons = new ArrayList<>();
		List<Long> contentIdsReject = new ArrayList<>();
		List<Integer> contentVersionsReject = new ArrayList<>();
		
		JSONParser parser = new JSONParser();  
		JSONObject rejectedReasonJson = (JSONObject) parser.parse(rejectedReason);
		rejectedReasonJson.keySet().forEach(mainKey -> {
	        Object mainRoot = rejectedReasonJson.get(mainKey);

	        // Looping through each contentId
	        if (mainRoot instanceof JSONObject) {
	        	JSONObject contentRoot = (JSONObject) mainRoot;
	        	contentRoot.keySet().forEach(contentId -> {
	        		JSONObject finalRejectReason = new JSONObject();
	        		finalRejectReason.put("rejectedReason", contentRoot.get(contentId));
	        		contentRejectedReasons.add(finalRejectReason.toString());
	        		if (approvalStatus.equalsIgnoreCase(String.join("_", ApprovalStatus.APPROVED_AND_EDITED.getDescription().split(" ")))) {
	        			contentIdsReject.add(Long.parseLong(contentId.split("_")[0]));
	        			contentVersionsReject.add(Integer.parseInt(contentId.split("_")[1]));
	        		} else {
	        			contentIdsReject.add(Long.parseLong(contentId));
	        		}
	        	});
	        }
	    });
		// Reject pending contents
    	if (approvalStatus.equalsIgnoreCase(ApprovalStatus.PENDING.getDescription())) {
    		// Call "reject"
    		for (int i = 0 ; i < contentRejectedReasons.size() ; i++) {
    			try {
    				this.rejectNoEmail(referenceId, contentIdsReject.get(i), new CommentBeanParam(), contentRejectedReasons.get(i));
    			} catch (Exception e) {
    				throw new ContentBatchRejectFailedException().set(ApiException.Metadata.ID, contentIdsReject.get(i));
    			}
    		}
    	} else if (approvalStatus.equalsIgnoreCase(String.join("_", ApprovalStatus.APPROVED_AND_EDITED.getDescription().split(" ")))) {
    		// Reject approved_and_edited contents
    		// Call "rejectCopy"
    		for (int i = 0 ; i < contentVersionsReject.size(); i++) {
        		try {
        			this.rejectCopyNoEmail(referenceId, contentIdsReject.get(i), contentVersionsReject.get(i), contentRejectedReasons.get(i), new CommentBeanParam());
        		} catch (Exception e) {
        			throw new ContentBatchRejectFailedException().set(ApiException.Metadata.ID, contentIdsReject.get(i));
        		}
    		}
        } else {
        	return response;
        }
    	
    	sendEmailToNonTrustedCP(referenceId, contentIdsReject , "RBT-batch-reject");
		
		response.setMessage("Contents has been Batch Rejected successfully.");
		return response;
	}
	
	private ApiResponse<Boolean> rejectNoEmail(String referenceId, long id, CommentBeanParam commentBeanParam,
            String rejectedReason) throws Exception {
		
		logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        "id="+id,
                        commentBeanParam.toString(),
                        "rejectedReason="+rejectedReason
                ), ',')
        );
        
        ApiResponse<Boolean> response = new ApiResponse<>();
        response.setData(false);
        
        Content selected = this.validateIdExists(id);
        selected.setReviewedBy((String)MDC.get("_username"));
        selected.setComment(commentBeanParam.getComment());
        if (rejectedReason != null && !rejectedReason.trim().isEmpty()) {
        	selected.setRejectedReason(rejectedReason);	
        }
        
        int updated = coreDAO.getContentMapper().reject(selected);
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
            @BeanParam CommentBeanParam commentBeanParam,
            @ApiParam(required = true, value="Expects a JSON with key \"rejectedReason\" as root node, \"language\":\"reason\" as child node", 
       		example = "{\"rejectedReason\":{\"en\":\"This is unacceptable\",\"ar\":\"هذا غير مقبول\",\"hi\":\"यह अस्वीकार्य है\"}}")
            @FormParam("rejectedReason") String rejectedReason
    ) throws Exception {
        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        "id="+id,
                        commentBeanParam.toString(),
                        "rejectedReason="+rejectedReason
                ), ',')
        );
        
        ApiResponse<Boolean> response = this.rejectNoEmail(referenceId, id, commentBeanParam, rejectedReason);
        
        sendEmailToNonTrustedCP(referenceId, Arrays.asList(id), "RBT-batch-reject");
        
        logger.info("Return from method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(), response);
        return response;
    }


    @POST
    @Consumes(MediaType.MULTIPART_FORM_DATA_VALUE)
    @Path("/{"+MusicSuiteConstants.ID+"}/playback/validate/file")
    public ApiResponse<Boolean> validatePlaybackFile(
            @ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.ID) long id,
            @BeanParam ContentPlaybackBeanParam contentPlaybackBeanParam
    ) throws Exception {

        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        "id="+id,
                        contentPlaybackBeanParam.toString()
                ), ',')
        );

        ApiResponse<Boolean> response = new ApiResponse<>();
        response.setData(true);

        Content selected = this.validateIdExists(id);

        String fileType = FileTypeExtractor.extractFileTypeFromContentDisposition(contentPlaybackBeanParam.getFileContentDisposition());

        FileTypeValidator.validateContentPlaybackFileType(fileType);

        List<ContentPlayback> contentPlaybackFileFormatList = selected.getContentPlaybackList().stream()
                .filter(cp -> cp.getFileFormat().equalsIgnoreCase(fileType)).collect(Collectors.toList());

        if(contentPlaybackFileFormatList != null && !contentPlaybackFileFormatList.isEmpty()){
            throw new ContentPlaybackFileFormatExistedException()
                    .set(ApiException.Metadata.ID, id)
                    .set(ApiException.Metadata.VALUE, fileType);
        }

        logger.info("Return from method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(), response);

        return response;

    }


    private ApiResponse<Boolean> validateInsertPlayback(String referenceId,
                                                        long id,
                                                        ContentPlaybackBeanParam contentPlaybackBeanParam,
                                                        Integer priorityLevel
    ) throws Exception {

        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        "id="+id,
                        contentPlaybackBeanParam.toString(),
                        "priorityLevel="+priorityLevel
                ), ',')
        );

        ApiResponse<Boolean> response = new ApiResponse<>();
        response.setData(true);

        //NOTE: this portion may ended up going back and forth to query artist from db
        this.validateIdExists(id);
//        to allow replace, please uncomment below
//        this.validatePlaybackFile(referenceId, id, contentPlaybackBeanParam);

        logger.info("Return from method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(), response);

        return response;

    }





    private boolean validatePlaybackId(long id, long playbackId) throws Exception {

        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        "id="+id,
                        "playbackId="+playbackId
                ), ',')
        );

        boolean isValid = true;

        Content selected = this.validateIdExists(id);

        List<ContentPlayback> matched = selected.getContentPlaybackList().stream().filter(cp -> cp.getId() == playbackId).collect(Collectors.toList());

        if(matched == null || matched.isEmpty()){
            throw new IdNotExistedException()
                    .set(ApiException.Metadata.ENTITY_NAME, ContentPlayback.class.getSimpleName())
                    .set(ApiException.Metadata.ID, playbackId);
        }

        logger.info("Return from method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                isValid);

        return isValid;

    }
    
    @GET
    @Path("/play/{hexPath}")
    public ApiResponse<ApiRawFileHolder> getFileByHexPath(
            @ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
            @ApiParam(required = true)
            @PathParam("hexPath") String hexPath
    ) throws Exception {
    	logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        "hexPath="+hexPath
                ), ',')
        );

        ApiResponse<ApiRawFileHolder> response = new ApiResponse<>();
        
        String actualPath = new String(Hex.decodeHex(hexPath.toCharArray()), "UTF-8");


        logger.debug("Actual output: {}", actualPath);

        String actualFileName = FileNameResolver.resolveFileName(actualPath);
        
        logger.debug("ActualFileName output: {}", actualFileName);

        File actualFile = new File(actualFileName);

        if(!actualFile.exists()){
            throw new FileMissingException().set(ApiException.Metadata.FILE_NAME, actualPath);
        }

        InputStream contentPlaybackFileInputStream = new FileInputStream(actualFile);

        ApiRawFileHolder apiRawFileHolder = new ApiRawFileHolder();

        apiRawFileHolder.setContentType(URLConnection.guessContentTypeFromName(actualPath));
        apiRawFileHolder.setByteStream(IOUtils.toByteArray(contentPlaybackFileInputStream));

        response.setData(apiRawFileHolder);

        return response;
    }
    
    @GET
    @Path("/play/temp/{hexPath}")
    public ApiResponse<ApiRawFileHolder> getTempFileByHexPath(
            @ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
            @ApiParam(required = true)
            @PathParam("hexPath") String hexPath
    ) throws Exception {
    	logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        "hexPath="+hexPath
                ), ',')
        );

        ApiResponse<ApiRawFileHolder> response = new ApiResponse<>();
        
        String tempPath = new String(Hex.decodeHex(hexPath.toCharArray()), "UTF-8");


        logger.debug("Actual output: {}", tempPath);
        
        String actualFileName = FileNameResolver.resolveTempFileName(tempPath);
        
        logger.debug("ActualFileName output: {}", actualFileName);

        File actualFile = new File(actualFileName);

        if(!actualFile.exists()){
            throw new FileMissingException().set(ApiException.Metadata.FILE_NAME, tempPath);
        }

        InputStream contentPlaybackFileInputStream = new FileInputStream(actualFile);

        ApiRawFileHolder apiRawFileHolder = new ApiRawFileHolder();

        apiRawFileHolder.setContentType(URLConnection.guessContentTypeFromName(tempPath));
        apiRawFileHolder.setByteStream(IOUtils.toByteArray(contentPlaybackFileInputStream));

        response.setData(apiRawFileHolder);

        return response;
    }

    @GET
    @Path("/{"+MusicSuiteConstants.ID+"}/playback/{playbackId}")
    public ApiResponse<ApiRawFileHolder> getPlaybackById(
            @ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.ID) long id,
            @ApiParam(required = true)
            @PathParam("playbackId") long playbackId
    ) throws Exception {

        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        "id="+id,
                        "playbackId="+playbackId
                ), ',')
        );

        ApiResponse<ApiRawFileHolder> response = new ApiResponse<>();

//        this.validateId(id); //temporary comment out for testing
//        this.validatePlaybackId(id, playbackId); //temporary comment out for testing
        logger.debug("validate the id: {}", id);
        Content content = coreDAO.getContentMapper().getById(id);

        ContentPlayback selected = content.getContentPlaybackList().stream()
                .filter(p -> p.getId() == playbackId)
                .collect(Collectors.toList()).get(0);

        String actualFileName = FileNameResolver.resolveFileName(selected.getFile());
        
        logger.debug("ActualFileName output: {}", actualFileName);

        File actualFile = new File(actualFileName);

        if(!actualFile.exists()){
            throw new FileMissingException().set(ApiException.Metadata.FILE_NAME, selected.getFile());
        }

        InputStream contentPlaybackFileInputStream = new FileInputStream(actualFile);

        ApiRawFileHolder apiRawFileHolder = new ApiRawFileHolder();

        apiRawFileHolder.setContentType(URLConnection.guessContentTypeFromName(selected.getFile()));
        apiRawFileHolder.setByteStream(IOUtils.toByteArray(contentPlaybackFileInputStream));

        response.setData(apiRawFileHolder);

        return response;

    }


    private ApiResponse<Boolean> validateUpdatePlayback(String referenceId,
                                                        long id,
                                                        long playbackId,
                                                        Integer priorityLevel
    ) throws Exception {

        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        "id="+id,
                        "playbackId="+playbackId,
                        "priorityLevel="+priorityLevel
                ), ',')
        );

        ApiResponse<Boolean> response = new ApiResponse<>();
        response.setData(true);

        this.validateIdExists(id);
//      to allow replace, please uncomment below
//        this.validatePlaybackId(id, playbackId);

        logger.info("Return from method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(), response);

        return response;

    }


    @PUT
    @Consumes(MediaType.APPLICATION_FORM_URLENCODED_VALUE)
    @Path("/{"+MusicSuiteConstants.ID+"}/playback/{playbackId}")
    public ApiResponse<Boolean> updatePlayback(
            @ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.ID) long id,
            @ApiParam(required = true)
            @PathParam("playbackId") long playbackId,
            @ApiParam(required = false)
            @FormParam("priorityLevel") Integer priorityLevel
    ) throws Exception {

        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        "id="+id,
                        "playbackId="+playbackId,
                        "priorityLevel="+priorityLevel
                ), ',')
        );

        ApiResponse<Boolean> response = new ApiResponse<>();
        response.setData(this.validateUpdatePlayback(referenceId, id, playbackId, priorityLevel).getData());

        if(response.getData() == true){

            Content content = coreDAO.getContentMapper().getById(id);

            ContentPlayback selected = content.getContentPlaybackList().stream()
                    .filter(cp -> cp.getId() == playbackId)
                    .collect(Collectors.toList()).get(0);

            selected.setPriorityLevel(priorityLevel);

            logger.debug("Updating content playback with id: "+playbackId+", of content with id: "+selected.getId());

            int updated = coreDAO.getContentPlaybackMapper().update(selected);

            response.setData((updated > 0));

        }

        logger.info("Return from method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(), response);

        return response;

    }


    @POST
    @Consumes(MediaType.APPLICATION_FORM_URLENCODED_VALUE)
    @Path("/{"+MusicSuiteConstants.ID+"}/stream/validate/url")
    public ApiResponse<Boolean> validateStreamUrl(
            @ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.ID) long id,
            @ApiParam(required = false)
            @FormParam("url") String url
    ) throws Exception {

        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        "id="+id,
                        "url="+url
                ), ',')
        );

        ApiResponse<Boolean> response = new ApiResponse<>();
        response.setData(true);

        this.validateIdExists(id);

        if(url == null || url.isEmpty()){
            throw new UrlInvalidException()
                    .set(ApiException.Metadata.VALUE, url);
        }

        logger.info("Return from method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(), response);

        return response;

    }

    private ApiResponse<Boolean> validateInsertStream(String referenceId,
                                                      long id,
                                                      ContentStreamBeanParam contentStreamBeanParam,
                                                      Integer priorityLevel
    ) throws Exception {

        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        "id="+id,
                        contentStreamBeanParam.toString(),
                        "priorityLevel="+priorityLevel
                ), ',')
        );

        ApiResponse<Boolean> response = new ApiResponse<>();
        response.setData(true);

        this.validateIdExists(id);
        this.validateStreamUrl(referenceId, id, contentStreamBeanParam.getUrl());

        logger.info("Return from method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(), response);

        return response;

    }


    @POST
    @Consumes(MediaType.APPLICATION_FORM_URLENCODED_VALUE)
    @Path("/{"+MusicSuiteConstants.ID+"}/stream")
    public ApiResponse<Boolean> insertStream(
            @ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.ID) long id,
            @BeanParam ContentStreamBeanParam contentStreamBeanParam,
            @ApiParam(required = false)
            @FormParam("priorityLevel") Integer priorityLevel
    ) throws Exception {

        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        "id="+id,
                        contentStreamBeanParam.toString(),
                        "priorityLevel="+priorityLevel
                ), ',')
        );

        ApiResponse<Boolean> response = new ApiResponse<>();
        response.setData(this.validateInsertStream(referenceId, id, contentStreamBeanParam, priorityLevel).getData());

        if(response.getData() == true){

            Content selected = coreDAO.getContentMapper().getById(id);

            ContentStream contentStream = new ContentStream();
            contentStream.setUrl(contentStreamBeanParam.getUrl());
            contentStream.setPriorityLevel(priorityLevel);

            selected.setContentStreamList(new ArrayList<>(Arrays.asList(contentStream)));

            logger.debug("Inserting content stream: {}, for content: {}", contentStream, selected);

            int inserted = coreDAO.getContentStreamMapper().insertByContent(selected);

            response.setData((inserted > 0));

        }

        logger.info("Return from method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(), response);

        return response;

    }


    private boolean validateStreamId(long id, long streamId) throws Exception {

        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        "id="+id,
                        "streamId="+streamId
                ), ',')
        );

        boolean isValid = true;

        Content selected = this.validateIdExists(id);

        List<ContentStream> matched = selected.getContentStreamList().stream().filter(cs -> cs.getId() == streamId).collect(Collectors.toList());

        if(matched == null || matched.isEmpty()){
            throw new IdNotExistedException()
                    .set(ApiException.Metadata.ENTITY_NAME, ContentStream.class.getSimpleName())
                    .set(ApiException.Metadata.ID, streamId);
        }

        logger.info("Return from method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                isValid);

        return isValid;

    }


    private ApiResponse<Boolean> validateUpdateStream(String referenceId,
                                                      long id,
                                                      long streamId,
                                                      Integer priorityLevel
    ) throws Exception {

        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        "id="+id,
                        "streamId="+streamId,
                        "priorityLevel="+priorityLevel
                ), ',')
        );

        ApiResponse<Boolean> response = new ApiResponse<>();
        response.setData(true);

        this.validateIdExists(id);
        this.validateStreamId(id, streamId);

        logger.info("Return from method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(), response);

        return response;

    }


    @PUT
    @Consumes(MediaType.APPLICATION_FORM_URLENCODED_VALUE)
    @Path("/{"+MusicSuiteConstants.ID+"}/stream/{streamId}")
    public ApiResponse<Boolean> updateStream(
            @ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.ID) long id,
            @ApiParam(required = true)
            @PathParam("streamId") long streamId,
            @ApiParam(required = false)
            @FormParam("priorityLevel") Integer priorityLevel
    ) throws Exception {

        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        "id="+id,
                        "streamId="+streamId,
                        "priorityLevel="+priorityLevel
                ), ',')
        );

        ApiResponse<Boolean> response = new ApiResponse<>();
        response.setData(this.validateUpdateStream(referenceId, id, streamId, priorityLevel).getData());

        if(response.getData() == true){

            Content content = coreDAO.getContentMapper().getById(id);

            ContentStream selected = content.getContentStreamList().stream()
                    .filter(cs -> cs.getId() == streamId)
                    .collect(Collectors.toList()).get(0);

            selected.setPriorityLevel(priorityLevel);

            logger.debug("Updating content stream with id: "+streamId+", of content with id: "+selected.getId());

            int updated = coreDAO.getContentStreamMapper().update(selected);

            response.setData((updated > 0));

        }

        logger.info("Return from method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(), response);

        return response;
    }


    @POST
    @Consumes(MediaType.MULTIPART_FORM_DATA_VALUE)
    @Path("/{"+MusicSuiteConstants.ID+"}/preview/validate/file")
    public ApiResponse<Boolean> validatePreviewFileType(
            @ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.ID) long id,
            @BeanParam ContentPreviewBeanParam contentPreviewBeanParam
    ) throws Exception {
        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        "id="+id,
                        contentPreviewBeanParam.toString()
                ), ',')
        );

        ApiResponse<Boolean> response = new ApiResponse<>();
        response.setData(true);
        String fileType = FileTypeExtractor.extractFileTypeFromContentDisposition(contentPreviewBeanParam.getFileContentDisposition());
        FileTypeValidator.validateContentPreviewFileType(fileType);
        logger.info("Return from method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(), response);
        return response;
    }


    @POST
    @Consumes(MediaType.APPLICATION_FORM_URLENCODED_VALUE)
    @Path("/{"+MusicSuiteConstants.ID+"}/preview/validate/channelId")
    public ApiResponse<Boolean> validatePreviewChannelId(
            @ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.ID) long id,
            @ApiParam(required = false)
            @FormParam("channelId") Integer channelId
    ) throws Exception {
        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        "id="+id,
                        "channelId="+channelId
                ), ',')
        );

        ApiResponse<Boolean> response = new ApiResponse<>();
        response.setData(true);

        Content selected = this.validateIdExists(id);

        if(channelId != null){
            Channel channel = coreDAO.getChannelMapper().getById(channelId);
            if(channel == null){
                throw new IdNotExistedException()
                        .set(ApiException.Metadata.ENTITY_NAME, Channel.class.getSimpleName())
                        .set(ApiException.Metadata.ID, channelId);
            }
            else {
                List<ContentPreview> contentPreviewChannelList = selected.getContentPreviewList().stream()
                        .filter(cf -> Objects.equals(cf.getChannel().getId(), channel.getId()))
                        .collect(Collectors.toList());

                if(contentPreviewChannelList != null && !contentPreviewChannelList.isEmpty()){
                    throw new ContentPreviewChannelExistedException()
                            .set(ApiException.Metadata.ID, id)
                            .set(ApiException.Metadata.RELATED_ID, channelId);
                }
            }
        }
        else {
            throw new ContentPreviewChannelMissingException()
                    .set(ApiException.Metadata.ID, id);
        }

        logger.info("Return from method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(), response);

        return response;
    }

    private boolean validatePreviewId(long id, long previewId) throws Exception {

        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        "id="+id,
                        "previewId="+previewId
                ), ',')
        );

        boolean isValid = true;

        Content selected = this.validateIdExists(id);

        List<ContentPreview> matched = selected.getContentPreviewList().stream().filter(cp -> cp.getId() == previewId).collect(Collectors.toList());

        if(matched == null || matched.isEmpty()){
            throw new IdNotExistedException()
                    .set(ApiException.Metadata.ENTITY_NAME, ContentPreview.class.getSimpleName())
                    .set(ApiException.Metadata.ID, previewId);
        }

        logger.info("Return from method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                isValid);

        return isValid;

    }


    @GET
    @Path("/{"+MusicSuiteConstants.ID+"}/preview/{previewId}")
    public ApiResponse<ApiRawFileHolder> getPreviewById(
            @ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.ID) long id,
            @ApiParam(required = true)
            @PathParam("previewId") long previewId
    ) throws Exception {

        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        "id="+id,
                        "previewId="+previewId
                ), ',')
        );

        ApiResponse<ApiRawFileHolder> response = new ApiResponse<>();

        this.validateIdExists(id);
        this.validatePreviewId(id, previewId);

        Content content = coreDAO.getContentMapper().getById(id);

        ContentPreview selected = content.getContentPreviewList().stream()
                .filter(p -> p.getId() == previewId)
                .collect(Collectors.toList()).get(0);

        String actualFileName = FileNameResolver.resolveFileName(selected.getFile());

        File actualFile = new File(actualFileName);

        if(!actualFile.exists()){
            throw new FileMissingException().set(ApiException.Metadata.FILE_NAME, selected.getFile());
        }

        InputStream contentPlaybackFileInputStream = new FileInputStream(actualFile);

        ApiRawFileHolder apiRawFileHolder = new ApiRawFileHolder();

        apiRawFileHolder.setContentType(URLConnection.guessContentTypeFromName(selected.getFile()));
        apiRawFileHolder.setByteStream(IOUtils.toByteArray(contentPlaybackFileInputStream));

        response.setData(apiRawFileHolder);

        return response;

    }


    @POST
    @Consumes(MediaType.APPLICATION_FORM_URLENCODED_VALUE)
    @Path("/{"+MusicSuiteConstants.ID+"}/service/{"+MusicSuiteConstants.SERVICE_CODE+"}/validate/downloadPriceId")
    public ApiResponse<Boolean> validateServiceDownloadPriceId(
            @ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.ID) long id,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.SERVICE_CODE) String serviceCode,
            @ApiParam(required = false)
            @FormParam("downloadPriceId") Long downloadPriceId
    ) throws Exception {

        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        "id="+id,
                        "serviceCode="+serviceCode,
                        "downloadPriceId="+downloadPriceId
                ), ',')
        );

        ApiResponse<Boolean> response = new ApiResponse<>();
        response.setData(true);

        this.validateIdExists(id);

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
    @Path("/{"+MusicSuiteConstants.ID+"}/service/{"+MusicSuiteConstants.SERVICE_CODE+"}/validate/renewalPriceId")
    public ApiResponse<Boolean> validateServiceRenewalPriceId(
            @ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.ID) long id,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.SERVICE_CODE) String serviceCode,
            @ApiParam(required = false)
            @FormParam("renewalPriceId") Long renewalPriceId
    ) throws Exception {

        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        "id="+id,
                        "serviceCode="+serviceCode,
                        "renewalPriceId="+renewalPriceId
                ), ',')
        );

        ApiResponse<Boolean> response = new ApiResponse<>();
        response.setData(true);

        this.validateIdExists(id);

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


    public ApiResponse<Boolean> validateInsertService(String referenceId,
                                                      long id,
                                                      String serviceCode,
                                                      ContentServiceBeanParam contentServiceBeanParam
    ) throws Exception {

        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        "id="+id,
                        "serviceCode="+serviceCode,
                        contentServiceBeanParam.toString()
                ), ',')
        );

        ApiResponse<Boolean> response = new ApiResponse<>();
        response.setData(true);

        Content selected = this.validateIdExists(id);

        Service service = MusicSuiteConstants.SERVICE_MAP.get(serviceCode);

        List<ContentService> contentServiceList = selected.getContentServiceList().stream()
                .filter(cs -> cs.getService().getId() == service.getId()).collect(Collectors.toList());

        if(contentServiceList != null && !contentServiceList.isEmpty()){
            throw new ContentServiceAlreadyExistedException()
                    .set(ApiException.Metadata.ID, id)
                    .set(ApiException.Metadata.CODE, service.getCode());
        }

        this.validateServiceDownloadPriceId(referenceId, id, serviceCode, contentServiceBeanParam.getDownloadPriceId());
        this.validateServiceRenewalPriceId(referenceId, id, serviceCode, contentServiceBeanParam.getRenewalPriceId());

        logger.info("Return from method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(), response);

        return response;

    }



    @POST
    @Consumes(MediaType.APPLICATION_FORM_URLENCODED_VALUE)
    @Path("/{"+MusicSuiteConstants.ID+"}/service/{"+MusicSuiteConstants.SERVICE_CODE+"}")
    public ApiResponse<Boolean> insertService(
            @ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.ID) long id,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.SERVICE_CODE) String serviceCode,
            @BeanParam ContentServiceBeanParam contentServiceBeanParam,
            @ApiParam(required = false)
            @QueryParam("version") Integer version
    ) throws Exception {

        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        "id="+id,
                        "serviceCode="+serviceCode,
                        "version="+version,
                        contentServiceBeanParam.toString()
                ), ',')
        );

        ApiResponse<Boolean> response = new ApiResponse<>();
        response.setData(this.validateInsertService(referenceId, id, serviceCode, contentServiceBeanParam).getData());

        if(response.getData() == true){

            Content selected = coreDAO.getContentMapper().getById(id);

            ContentService contentService = new ContentService();

            contentService.setService(MusicSuiteConstants.SERVICE_MAP.get(serviceCode));

            if(contentServiceBeanParam.getGiftAllowed() != null){
                contentService.setGiftAllowed(contentServiceBeanParam.getGiftAllowed());
            }

            if(contentServiceBeanParam.getCharged() != null){
                contentService.setCharged(contentServiceBeanParam.getCharged());
            }

            if(contentServiceBeanParam.getRenewable() != null){
                contentService.setRenewable(contentServiceBeanParam.getRenewable());
            }

            contentService.setRedemptionPoint(contentServiceBeanParam.getRedemptionPoint());

            Price downloadPrice = new Price();
            downloadPrice.setId(contentServiceBeanParam.getDownloadPriceId());
            contentService.setDownloadPrice(downloadPrice);

            Price renewalPrice = new Price();
            renewalPrice.setId(contentServiceBeanParam.getRenewalPriceId());
            contentService.setRenewalPrice(renewalPrice);

            contentService.setDayLifecycle(contentServiceBeanParam.getDayLifecycle());
            
            contentService.setRenewalDayLifecycle(contentServiceBeanParam.getRenewalDayLifecycle());
            
            contentService.setDayLifecycleUnit(contentServiceBeanParam.getDayLifecycleUnit());
            
            contentService.setRenewalDayLifecycleUnit(contentServiceBeanParam.getRenewalDayLifecycleUnit());

            selected.setContentServiceList(new ArrayList<>(Arrays.asList(contentService)));

            logger.debug("Inserting content service: {}, for content: {}", contentService, selected);

            int inserted = coreDAO.getContentServiceMapper().insertByContent(selected);
            
            Content checkContent = coreDAO.getContentMapper().getByIdAndVersion(id, version);
            if (checkContent.getApprovalStatus() == ApprovalStatus.INCOMPLETE) {
            	if (ContentApprovalValidator.validateContentApproval(checkContent)) {
                	coreDAO.getContentMapper().updateToPending(checkContent);
                	logger.info("Flagged content from Incomplete to Pending");
                } else {
                	logger.info("Content is incomplete, dont flag to PENDING yet.");
                }
            }

            response.setData((inserted > 0));

        }

        logger.info("Return from method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(), response);

        return response;

    }


    private ApiResponse<Boolean> validateUpdateService(String referenceId,
                                                       long id,
                                                       String serviceCode,
                                                       ContentServiceBeanParam contentServiceBeanParam
    ) throws Exception {

        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        "id="+id,
                        "serviceCode="+serviceCode,
                        contentServiceBeanParam.toString()
                ), ',')
        );

        ApiResponse<Boolean> response = new ApiResponse<>();
        response.setData(true);

        Content selected = this.validateIdExists(id);

        Service service = MusicSuiteConstants.SERVICE_MAP.get(serviceCode);

        List<ContentService> contentServiceList = selected.getContentServiceList().stream()
                .filter(cs -> cs.getService().getId() == service.getId()).collect(Collectors.toList());

        if(contentServiceList == null || contentServiceList.isEmpty()){
            throw new ContentServiceNotExistedException()
                    .set(ApiException.Metadata.ID, id)
                    .set(ApiException.Metadata.CODE, service.getCode());
        }

        if(contentServiceBeanParam.getDownloadPriceId() != null){
            this.validateServiceDownloadPriceId(referenceId, id, serviceCode, contentServiceBeanParam.getDownloadPriceId());
        }

        if(contentServiceBeanParam.getRenewalPriceId() != null){
            this.validateServiceRenewalPriceId(referenceId, id, serviceCode, contentServiceBeanParam.getRenewalPriceId());
        }

        logger.info("Return from method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(), response);

        return response;

    }


    @PUT
    @Consumes(MediaType.APPLICATION_FORM_URLENCODED_VALUE)
    @Path("/{"+MusicSuiteConstants.ID+"}/service/{"+MusicSuiteConstants.SERVICE_CODE+"}")
    public ApiResponse<Boolean> updateService(
            @ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.ID) long id,
            @QueryParam("target_version") Integer target_version,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.SERVICE_CODE) String serviceCode,
            @BeanParam ContentServiceBeanParam contentServiceBeanParam
    ) throws Exception {

        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        "id="+id,
                        "serviceCode="+serviceCode,
                        contentServiceBeanParam.toString()
                ), ',')
        );

        ApiResponse<Boolean> response = new ApiResponse<>();
        response.setData(this.validateUpdateService(referenceId, id, serviceCode, contentServiceBeanParam).getData());

        if(response.getData() == true){

//            Content content = coreDAO.getContentMapper().getById(id);
        	Content content = coreDAO.getContentMapper().getByIdAndVersion(id, target_version);

            Service service = MusicSuiteConstants.SERVICE_MAP.get(serviceCode);

            ContentService selected = content.getContentServiceList().stream()
                    .filter(cs -> cs.getService().getId() == service.getId())
                    .collect(Collectors.toList()).get(0);

            if(contentServiceBeanParam.getGiftAllowed() != null){
                selected.setGiftAllowed(contentServiceBeanParam.getGiftAllowed());
            }

            if(contentServiceBeanParam.getCharged() != null){
                selected.setCharged(contentServiceBeanParam.getCharged());
            }

            if(contentServiceBeanParam.getRenewable() != null){
                selected.setRenewable(contentServiceBeanParam.getRenewable());
            }

            selected.setRedemptionPoint(contentServiceBeanParam.getRedemptionPoint());

            if (contentServiceBeanParam.getDownloadPriceId() != null) {
				Price downloadPrice = new Price();
				downloadPrice = coreDAO.getPriceMapper().getById(contentServiceBeanParam.getDownloadPriceId());
				selected.setDownloadPrice(downloadPrice);
			}

            if (contentServiceBeanParam.getRenewalPriceId() != null) {
				Price renewalPrice = new Price();
				renewalPrice = coreDAO.getPriceMapper().getById(contentServiceBeanParam.getRenewalPriceId());
				selected.setRenewalPrice(renewalPrice);
			}

            selected.setDayLifecycle(contentServiceBeanParam.getDayLifecycle());
            
            selected.setRenewalDayLifecycle(contentServiceBeanParam.getRenewalDayLifecycle());
            
            selected.setDayLifecycleUnit(contentServiceBeanParam.getDayLifecycleUnit());
            
            selected.setRenewalDayLifecycleUnit(contentServiceBeanParam.getRenewalDayLifecycleUnit());

            logger.debug("Updating content service with service code: "+serviceCode+", of content with id: "+selected.getId());
        	int updated = coreDAO.getContentServiceMapper().update(selected);
        	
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

        this.validateIdExists(id);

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

        Content selected = this.validateIdExists(id);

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

            if(Objects.equals(language.getId() , MusicSuiteConstants.DEFAULT_LANGUAGE.getId())){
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

        this.validateIdExists(id);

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

        //NOTE: this portion may ended up going back and forth to query content from db
        this.validateIdExists(id);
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

            Content selected = coreDAO.getContentMapper().getById(id);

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

            logger.debug("Inserting translation: {}, for content: {}", translation, selected);

            int inserted = coreDAO.getContentTranslationMapper().insertByContent(selected);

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

        Content selected = this.validateIdExists(id);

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

        this.validateIdExists(id);
        this.validateTranslationId(id, translationId);

        Content content = coreDAO.getContentMapper().getById(id);

        Translation selected = content.getTranslationList().stream()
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

        //NOTE: this portion may ended up going back and forth to query content from db
        this.validateIdExists(id);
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

            Content content = coreDAO.getContentMapper().getById(id);

            Translation selected = content.getTranslationList().stream()
                    .filter(t -> t.getId() == translationId)
                    .collect(Collectors.toList()).get(0);

            selected.setName(name);

            if(promptBeanParam.getPromptFileContentDisposition() != null){

                String promptFileName = this.getFullPromptPath(content, selected.getLanguage(), promptBeanParam.getPromptFileContentDisposition());
                selected.getPrompt().setPromptFile(promptFileName);
            }

            if(promptBeanParam.getPromptFileInputStream() != null){
                FileUploader.uploadFile(selected.getPromptFile(), promptBeanParam.getPromptFileInputStream());
            }

            logger.debug("Updating content translation with id: "+translationId+", of content with id: "+selected.getId());

            int updated = coreDAO.getContentTranslationMapper().update(selected);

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

        Content selected = coreDAO.getContentMapper().getById(id);

        if(selected != null){

            List<Advertisement> linkedAdvertisementList = coreDAO.getAdvertisementMapper().getByLinkedContentId(selected.getId(), null, null);
            List<BundleItem> bundleItemList = coreDAO.getBundleItemMapper().getByContentId(selected.getId());
            List<DownloadedContent> downloadedContentList = profileDAO.getDownloadedContentMapper().getByContentId(selected.getId());

            if((linkedAdvertisementList == null || linkedAdvertisementList.isEmpty())
                    && (bundleItemList == null || bundleItemList.isEmpty())
                    && (downloadedContentList == null || downloadedContentList.isEmpty())){

                coreDAO.getContentArtistMapper().deleteByContentId(selected.getId());
                coreDAO.getContentAlbumMapper().deleteByContentId(selected.getId());
                coreDAO.getContentGenreMapper().deleteByContentId(selected.getId());
                coreDAO.getContentTagMapper().deleteByContentId(selected.getId());

                logger.debug("Deleting all translation for content with id: "+selected.getId());

                coreDAO.getContentTranslationMapper().deleteByContentId(selected.getId());

                logger.debug("Deleting all content playback for content with id: "+selected.getId());

                coreDAO.getContentPlaybackMapper().deleteByContentId(selected.getId());

                logger.debug("Deleting all content stream for content with id: "+selected.getId());

                coreDAO.getContentStreamMapper().deleteByContentId(selected.getId());

                logger.debug("Deleting all content preview for content with id: "+selected.getId());

                coreDAO.getContentPreviewMapper().deleteByContentId(selected.getId());

                logger.debug("Deleting all content service for content with id: "+selected.getId());

                coreDAO.getContentServiceMapper().deleteByContentId(selected.getId());

                profileDAO.getWishedContentMapper().deleteByContentId(selected.getId());

                logger.debug("Deleting content with id: "+selected.getId());

                int deleted = coreDAO.getContentMapper().deleteById(selected.getId());

                response.setData(deleted > 0);

            }

        } else {
    		throw new IdDeleteException()
            .set(ApiException.Metadata.ENTITY_NAME, Content.class.getSimpleName())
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

        Content selected = coreDAO.getContentMapper().getById(id);

        if(selected != null){

            if(selected.getTranslationList().stream()
                    .map(t -> t.getId()).collect(Collectors.toList())
                    .contains(translationId)){

                logger.debug("Deleting translation with id: {}, of content with id: {}", translationId, selected.getId());

                int deleted = coreDAO.getContentTranslationMapper().deleteById(translationId);

                response.setData(deleted > 0);

            }

        }
        else {
        	throw new IdDeleteException()
        	.set(ApiException.Metadata.ENTITY_NAME, Content.class.getSimpleName())
        	.set(ApiException.Metadata.ID, id);
        }

        logger.info("Return from method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(), response);

        return response;

    }

    @DELETE
    @Path("/{"+MusicSuiteConstants.ID+"}/playback/{playbackId}")
    public ApiResponse<Boolean> deletePlaybackById(
            @ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.ID) long id,
            @ApiParam(required = true)
            @PathParam("playbackId") long playbackId
    ) throws Exception {

        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        "id="+id,
                        "playbackId="+playbackId
                ), ',')
        );

        ApiResponse<Boolean> response = new ApiResponse<>();
        response.setData(false);

        Content selected = coreDAO.getContentMapper().getById(id);

        if(selected != null){

            if(selected.getContentPlaybackList().stream()
                    .map(cp -> cp.getId()).collect(Collectors.toList())
                    .contains(playbackId)){

                logger.debug("Deleting content playback with id: "+playbackId+", of content with id: "+selected.getId());

                int deleted = coreDAO.getContentPlaybackMapper().deleteById(playbackId);

                response.setData(deleted > 0);

            }
            else {
        		throw new IdDeleteException()
                .set(ApiException.Metadata.ENTITY_NAME, ContentPlayback.class.getSimpleName())
                .set(ApiException.Metadata.ID, playbackId);
            }

        }
        else {
    		throw new IdDeleteException()
            .set(ApiException.Metadata.ENTITY_NAME, Content.class.getSimpleName())
            .set(ApiException.Metadata.ID, id);
        }

        logger.info("Return from method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(), response);

        return response;

    }

    @DELETE
    @Path("/{"+MusicSuiteConstants.ID+"}/stream/{streamId}")
    public ApiResponse<Boolean> deleteStreamById(
            @ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.ID) long id,
            @ApiParam(required = true)
            @PathParam("streamId") long streamId
    ) throws Exception {

        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        "id="+id,
                        "streamId="+streamId
                ), ',')
        );

        ApiResponse<Boolean> response = new ApiResponse<>();
        response.setData(false);

        Content selected = coreDAO.getContentMapper().getById(id);

        if(selected != null){

            if(selected.getContentStreamList().stream()
                    .map(cp -> cp.getId()).collect(Collectors.toList())
                    .contains(streamId)){

                logger.debug("Deleting content stream with id: "+streamId+", of content with id: "+selected.getId());

                int deleted = coreDAO.getContentStreamMapper().deleteById(streamId);

                response.setData(deleted > 0);

            }
            else {
        		throw new IdDeleteException()
                .set(ApiException.Metadata.ENTITY_NAME, ContentStream.class.getSimpleName())
                .set(ApiException.Metadata.ID, streamId);
            }

        }
        else {
    		throw new IdDeleteException()
            .set(ApiException.Metadata.ENTITY_NAME, Content.class.getSimpleName())
            .set(ApiException.Metadata.ID, id);
        }

        logger.info("Return from method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(), response);

        return response;

    }

    @DELETE
    @Path("/{"+MusicSuiteConstants.ID+"}/preview/{previewId}")
    public ApiResponse<Boolean> deletePreviewById(
            @ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.ID) long id,
            @ApiParam(required = true)
            @PathParam("previewId") long previewId
    ) throws Exception {

        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        "id="+id,
                        "previewId="+previewId
                ), ',')
        );

        ApiResponse<Boolean> response = new ApiResponse<>();
        response.setData(false);

        Content selected = coreDAO.getContentMapper().getById(id);

        if(selected != null){

            if(selected.getContentPreviewList().stream()
                    .map(cp -> cp.getId()).collect(Collectors.toList())
                    .contains(previewId)){
            	ContentPreview contentPreview = coreDAO.getContentPreviewMapper().getById(previewId);
                int deleted = coreDAO.getContentPreviewMapper().deleteById(previewId);
                response.setData(deleted > 0);
                FileUploader.removePermFile(contentPreview.getFile());
            }
            else {
        		throw new IdDeleteException()
                .set(ApiException.Metadata.ENTITY_NAME, ContentPreview.class.getSimpleName())
                .set(ApiException.Metadata.ID, previewId);
            }
        }
        else {
    		throw new IdDeleteException()
            .set(ApiException.Metadata.ENTITY_NAME, Content.class.getSimpleName())
            .set(ApiException.Metadata.ID, id);
        }

        logger.info("Return from method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(), response);

        return response;
    }

    @DELETE
    @Path("/{"+MusicSuiteConstants.ID+"}/service/{"+MusicSuiteConstants.SERVICE_CODE+"}")
    public ApiResponse<Boolean> deleteService(
            @ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.ID) long id,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.SERVICE_CODE) String serviceCode
    ) throws Exception {

        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        "id="+id,
                        "serviceCode="+serviceCode
                ), ','));

        ApiResponse<Boolean> response = new ApiResponse<>();
        response.setData(false);

        Content content = coreDAO.getContentMapper().getById(id);

        if(content != null){

            Service service = MusicSuiteConstants.SERVICE_MAP.get(serviceCode);

            List<ContentService> matched = content.getContentServiceList().stream()
                    .filter(cs -> cs.getService().getId() == service.getId())
                    .collect(Collectors.toList());

            if(matched != null && !matched.isEmpty()){

                ContentService selected = matched.get(0);

                List<DownloadedContent> downloadedContentList = profileDAO.getDownloadedContentMapper().getByContentIdAndServiceId(content.getId(), service.getId());

                if((downloadedContentList == null || downloadedContentList.isEmpty())){

                    logger.debug("Deleting content service with service code: "+serviceCode+", of content with id: "+selected.getId());

                    int deleted = coreDAO.getContentServiceMapper().deleteById(selected.getId());

                    response.setData(deleted > 0);
                }
            }
            else {
        		throw new IdDeleteException()
                .set(ApiException.Metadata.ENTITY_NAME, ContentService.class.getSimpleName())
                .set(ApiException.Metadata.ID, serviceCode);
            }
        }
        else {
    		throw new IdDeleteException()
            .set(ApiException.Metadata.ENTITY_NAME, Content.class.getSimpleName())
            .set(ApiException.Metadata.ID, id);
        }
        logger.info("Return from method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(), response);
        return response;
    }
    
    
    @GET
    @Path("/all-global-schedule-contents")
    @ApiOperation("Get list of global_schedule contents")
    public ApiResponse<List<Content>> getAllGlobalScheduleContents(
            @ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId
    		) throws Exception {
    	
        logger.info("Start method: {}.", new Object(){}.getClass().getEnclosingMethod().getName());
        
        ApiResponse<List<Content>> response = new ApiResponse<>();
        
        List<Long> contentIdsList = globalScheduleMapper.getAllContentIds();
        List<Content> contentList = coreDAO.getContentMapper().getByListOfIds(contentIdsList);
        
        response.setData(contentList);
        return response;
    }
    
	@GET
	@Path("form-field")
	public Map<String, Object> getContentProfileForms() throws Exception {
		Map<String, Object> returnMap = new HashMap<String, Object>();
		returnMap.put("requiredMusicLabelSelectionFlag", MusicSuiteConstants.REQUIRED_MUSIC_LABEL_SELECTION_FLAG == 1 ? true : false);
		returnMap.put("showContentIdInputFlag", MusicSuiteConstants.SHOW_CONTENT_ID_INPUT_FLAG);
		
		JSONParser jsonParser = new JSONParser();
		Object obj = jsonParser.parse(MusicSuiteConstants.CONTENT_REJECTION_LANGUAGES);
		returnMap.put("contentRejectionLanguages", obj);
		
		returnMap.put("promptFileTypes", String.join(",", MusicSuiteConstants.PROMPT_FILE_TYPE_LIST));
		returnMap.put("contentPreviewFileTypes", String.join(",", MusicSuiteConstants.CONTENT_PREVIEW_FILE_TYPE_LIST));
		returnMap.put("contentPlaybackFileTypes", String.join(",", MusicSuiteConstants.CONTENT_PLAYBACK_FILE_TYPE_LIST));
		
		returnMap.put("extraLanguageForLanguageTranslationValidation", MusicSuiteConstants.EXTRA_LANGUAGE_FOR_LANGUAGE_TRANSLATION_VALIDATION_LIST);
		
		returnMap.put("requiredContentPreviewSelectionFlag", MusicSuiteConstants.REQUIRED_CONTENT_PREVIEW_SELECTION_FLAG);
		returnMap.put("isrcRegex", MusicSuiteConstants.ISRC_CODE_REGEX);
		
		returnMap.put("defaultLanguageId", MusicSuiteConstants.DEFAULT_LANGUAGE.getId());
		
		return returnMap;
	}
	
//	@GET
//    @Path("/multiIdRange/idRange/{contentProviderId}")
//    public ApiResponse<List<String>> getIdRangeByContentProviderId(
//            @ApiParam(required = true)
//            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
//            @ApiParam(required = true)
//            @PathParam("contentProviderId") long contentProviderId
//            ) throws Exception {
//
//        logger.info("Start method: {}. {}",
//                new Object(){}.getClass().getEnclosingMethod().getName(),
//            		"contentProviderId="+contentProviderId);
//
//        ApiResponse<List<String>> response = new ApiResponse<>();
//        
//        List<String> idRangeList = coreDAO.getContentProviderAdditionalIdRangeMapper().getByContentProviderId(contentProviderId);
//
//        response.setData(idRangeList);
//
//        return response;
//    }
}
