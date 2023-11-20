package com.unified.music.api.resources;

import java.sql.SQLException;
import java.time.LocalDateTime;
import java.time.ZoneOffset;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.concurrent.TimeUnit;
import java.util.stream.Collectors;

import javax.servlet.http.HttpServletRequest;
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
import javax.ws.rs.core.Response;

import com.unified.music.api.exception.fail.*;
import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.util.Assert;

import com.google.common.collect.Multimap;
import com.unified.music.api.beanparam.ErrorCodeBeanParam;
import com.unified.music.api.beanparam.RenewalBeanParam;
import com.unified.music.api.beanparam.StepdownInfoBeanParam;
import com.unified.music.api.beanparam.profile.downloadedContent.DownloadedContentBeanParam;
import com.unified.music.api.constants.MusicSuiteConstants;
import com.unified.music.api.constants.ResponseCodeMapper;
import com.unified.music.api.constants.ResponseCodeMapper.ResponseProperties;
import com.unified.music.api.exception.ApiException;
import com.unified.music.api.exception.ApiException.Metadata;
import com.unified.music.api.exception.error.ChargingCallbackDownloadNotYetReceivedException;
import com.unified.music.api.exception.error.ChargingCallbackRenewalNotYetReceivedException;
import com.unified.music.api.exception.fail.content.ContentServiceNotAllowedAsGiftException;
import com.unified.music.api.exception.fail.downloadedcontent.DownloadedContentRelatedBundleException;
import com.unified.music.api.exception.fail.downloadedcontent.NotEligibleException;
import com.unified.music.api.exception.fail.downloadedcontent.NotEligibleForUserException;
import com.unified.music.api.exception.fail.profile.ProfileNotFoundException;
import com.unified.music.api.model.ApiResponse;
import com.unified.music.api.model.ApiResponseStatus;
import com.unified.music.api.responsebuilder.downloadedcontent.DownloadedContentResponseBuilder;
import com.unified.music.api.services.CommonServices;
import com.unified.music.api.services.DownloadedContentServices;
import com.unified.music.api.services.UpsServices;
import com.unified.music.api.utils.CmsAdapter;
import com.unified.music.api.utils.DateConverter;
import com.unified.music.api.utils.DownloadedContentBuilder;
import com.unified.music.api.utils.helper.ChargingHelper;
import com.unified.music.api.utils.helper.JsonRequestHelper;
import com.unified.music.api.utils.helper.UpsMappingHelper;
import com.unified.music.api.utils.helper.UserTransactionAuditHelper;
import com.unified.music.api.validator.DateRangeValidator;
import com.unified.music.core.dao.mapper.ChannelMapper;
import com.unified.music.core.dao.mapper.ContentMapper;
import com.unified.music.core.dao.mapper.PriceMapper;
import com.unified.music.entities.ActionCode;
import com.unified.music.entities.Errorable;
import com.unified.music.entities.Activatable.ActivationStatus;
import com.unified.music.entities.Approvable.ApprovalStatus;
import com.unified.music.entities.Errorable.ErrorCode;
import com.unified.music.entities.Renewal;
import com.unified.music.entities.Translation;
import com.unified.music.entities.album.Album;
import com.unified.music.entities.artist.Artist;
import com.unified.music.entities.channel.Channel;
import com.unified.music.entities.chargingqueue.ChargingQueue;
import com.unified.music.entities.collection.Collection;
import com.unified.music.entities.collection.FlatCollection;
import com.unified.music.entities.content.Content;
import com.unified.music.entities.content.ContentService;
import com.unified.music.entities.downloadedcontent.DownloadedContent;
import com.unified.music.entities.downloadedcontent.FlatDownloadedContent;
import com.unified.music.entities.downloadqueue.DownloadQueue;
import com.unified.music.entities.globalschedule.GlobalSchedule;
import com.unified.music.entities.greeting.Greeting;
import com.unified.music.entities.price.Price;
import com.unified.music.entities.profile.Profile;
import com.unified.music.entities.profileextension.ProfileExtension;
import com.unified.music.entities.service.Service;
import com.unified.music.entities.servicefeatureblacklist.ServiceFeatureBlacklist;
import com.unified.music.entities.servicepackage.ServicePackageExtension;
import com.unified.music.entities.usertransactionaudit.UserTransactionAudit;
import com.unified.music.profile.dao.mapper.CallerGroupMapper;
import com.unified.music.profile.dao.mapper.CallerListMapper;
import com.unified.music.profile.dao.mapper.ChargingQueueMapper;
import com.unified.music.profile.dao.mapper.CollectionMapper;
import com.unified.music.profile.dao.mapper.DownloadQueueMapper;
import com.unified.music.profile.dao.mapper.DownloadedContentMapper;
import com.unified.music.profile.dao.mapper.DownloadedContentRenewalMapper;
import com.unified.music.profile.dao.mapper.GlobalScheduleMapper;
import com.unified.music.profile.dao.mapper.GreetingMapper;
import com.unified.music.profile.dao.mapper.KeymapPartMapper;
import com.unified.music.profile.dao.mapper.PlaylistItemMapper;
import com.unified.music.profile.dao.mapper.PrefixMapper;
import com.unified.music.profile.dao.mapper.ProfileExtensionMapper;
import com.unified.music.profile.dao.mapper.ProfileMapper;
import com.unified.music.profile.dao.mapper.RecursiveScheduleMapper;
import com.unified.music.profile.dao.mapper.ScheduleMapper;
import com.unified.music.profile.dao.mapper.ServiceFeatureBlacklistMapper;
import com.unified.music.profile.dao.mapper.ServicePackageMapper;
import com.unified.ups.common.jms.model.JsonRequest;
import com.unified.ups.rest.spec.model.UpsQueryResponse;

import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;

@Component
@Path("service/{"+MusicSuiteConstants.SERVICE_CODE+"}/profile/{"+MusicSuiteConstants.MSISDN+"}/downloaded-content")
@Api(value = "Downloaded Content Services", produces = MediaType.APPLICATION_JSON_VALUE)
public class DownloadedContentResource {

	@Autowired HttpServletRequest httpServletRequest;
	
	@Autowired
	CommonServices commonServices;
	
	@Autowired
	UpsServices upsServices;
	
	@Autowired
	DownloadedContentServices downloadedContentServices;
	
	@Autowired
	private ProfileMapper profileMapper;

    @Autowired
    private ChannelMapper channelMapper;

    @Autowired
    private PriceMapper priceMapper;

    @Autowired
    private ContentMapper contentMapper;
    
    @Autowired
    private GreetingMapper greetingMapper;

    @Autowired
    private DownloadedContentMapper downloadedContentMapper;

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
    private DownloadedContentRenewalMapper downloadedContentRenewalMapper;

    @Autowired
    private ChargingQueueMapper chargingQueueMapper;
    
    @Autowired
    private ServicePackageMapper servicePackageMapper;
    
    @Autowired
    private DownloadQueueMapper downloadQueueMapper;
    
    @Autowired 
    private ServiceFeatureBlacklistMapper serviceFeatureBlacklistMapper;

    @Autowired
    private GlobalScheduleMapper globalScheduleMapper;
    
    @Autowired
    private DownloadedContentResponseBuilder downloadedContentResponseBuilder;
    
    @Autowired
    private CmsAdapter cmsAdapter;

    private Logger logger = LoggerFactory.getLogger(this.getClass());
    
    private Logger collectionMonitoringLogger = LoggerFactory.getLogger("COLLECTION-MONITOR");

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
    public ApiResponse<List<DownloadedContent>> getByServiceAll(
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

        ApiResponse<List<DownloadedContent>> response = new ApiResponse<>();

        Service service = MusicSuiteConstants.SERVICE_MAP.get(serviceCode);

        List<DownloadedContent> downloadedContentList = downloadedContentMapper.getByProfileMsisdnAndServiceId(msisdn, service.getId());

        response.setData(downloadedContentList.stream().map((DownloadedContent dc) -> {

            try {
                return downloadedContentResponseBuilder.build(dc);
            }
            catch (Exception e){
                throw new RuntimeException(e);
            }

        }).collect(Collectors.toList()));

        return response;

    }
    
    @GET
    @Path("/flat/all")
    public ApiResponse<List<FlatDownloadedContent>> getFlattenDownloadedContentByServiceAll(
            @ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.SERVICE_CODE) String serviceCode,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.MSISDN) long msisdn,
            @ApiParam(required = false, defaultValue = "false", value = "If true, it will include Pray RBT.")
            @QueryParam("includePrayRbt") @DefaultValue(value="false") boolean includePrayRbt
    ) throws Exception {

        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        "serviceCode="+serviceCode,
                        "msisdn="+msisdn,
                        "includePrayRbt="+includePrayRbt
                ), ',')
        );

        ApiResponse<List<FlatDownloadedContent>> response = new ApiResponse<>();

        Service service = MusicSuiteConstants.SERVICE_MAP.get(serviceCode);

        List<FlatDownloadedContent> downloadedContentList = downloadedContentMapper.getFlattenDownloadedContentByProfileMsisdnAndServiceId(msisdn, service.getId(), includePrayRbt);

        response.setData(downloadedContentList.stream().map((FlatDownloadedContent dc) -> {

            try {
                return downloadedContentResponseBuilder.buildFlatten(dc, service.getId());
            }
            catch (Exception e){
                throw new RuntimeException(e);
            }

        }).collect(Collectors.toList()));

        return response;

    }
    
    @GET
    @Path("/global-schedule-only")
    @ApiOperation("Get list of global schedule content downloaded (i.e. Prayer RBT)")
    public ApiResponse<List<DownloadedContent>> getGlobalScheduleOnlyByService(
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

        ApiResponse<List<DownloadedContent>> response = new ApiResponse<>();

        Service service = MusicSuiteConstants.SERVICE_MAP.get(serviceCode);

        List<DownloadedContent> downloadedContentList = downloadedContentMapper.getGlobalScheduleByProfileMsisdnAndServiceId(msisdn, service.getId());

        response.setData(downloadedContentList.stream().map((DownloadedContent dc) -> {

            try {
                return downloadedContentResponseBuilder.build(dc);
            }
            catch (Exception e){
                throw new RuntimeException(e);
            }

        }).collect(Collectors.toList()));

        return response;
    }


    @GET
    @Path("/{downloadedContentId}")
    public ApiResponse<DownloadedContent> getByServiceAndId(
            @ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.SERVICE_CODE) String serviceCode,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.MSISDN) long msisdn,
            @ApiParam(required = true)
            @PathParam("downloadedContentId") long downloadedContentId
    ) throws Exception {

        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        "msisdn="+msisdn,
                        "downloadedContentId="+downloadedContentId
                ), ',')
        );

        ApiResponse<DownloadedContent> response = new ApiResponse<>();

        Service service = MusicSuiteConstants.SERVICE_MAP.get(serviceCode);

        DownloadedContent selected = downloadedContentMapper.getByProfileMsisdnAndId(msisdn, downloadedContentId);

        if(selected != null && selected.getServiceId() == service.getId()){
            response.setData(downloadedContentResponseBuilder.build(selected));
        }

        logger.info("Return from method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                response.toString());

        return response;

    }
    
    public ApiResponse<Boolean> validateInsertByService(
            @ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.SERVICE_CODE) String serviceCode,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.MSISDN) long msisdn,
            @ApiParam(required = false)
            @FormParam("gifterMsisdn") Long gifterMsisdn,
            @ApiParam(required = false)
            @FormParam("contentId") Long contentId,
            @ApiParam(required = false)
            @FormParam("channelId") Integer channelId,
            @ApiParam(required = false)
            @FormParam("charged") Boolean charged,
            @BeanParam RenewalBeanParam renewalBeanParam,
            @BeanParam ErrorCodeBeanParam errorCodeBeanParam
            ) throws Exception {
    	// TODO verify if this is valid
    	DownloadedContentBeanParam downloadedContentBeanParam = new DownloadedContentBeanParam();
    	downloadedContentBeanParam.setGifterMsisdn(gifterMsisdn);
    	downloadedContentBeanParam.setContentId(contentId);
    	downloadedContentBeanParam.setChannelId(channelId);
    	downloadedContentBeanParam.setCharged(charged);
    	downloadedContentBeanParam.setServicePackageId(-1);
    	downloadedContentBeanParam.setAutoSubscribe(false);
    	downloadedContentBeanParam.setIsRetriggerAfterAutoSub(false);
    	return this.validateInsertByService(referenceId, serviceCode, msisdn, downloadedContentBeanParam, renewalBeanParam, errorCodeBeanParam);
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
            @BeanParam DownloadedContentBeanParam downloadedContentBeanParam,
            @BeanParam RenewalBeanParam renewalBeanParam,
            @BeanParam ErrorCodeBeanParam errorCodeBeanParam
            ) throws Exception {

        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        "serviceCode="+serviceCode,
                        "msisdn="+msisdn,
                        downloadedContentBeanParam.toString(),
                        renewalBeanParam.toString(),
                        errorCodeBeanParam.toString()
                ), ',')
        );

        ApiResponse<Boolean> response = new ApiResponse<>();
        response.setData(true);

        Service service = MusicSuiteConstants.SERVICE_MAP.get(serviceCode);

        if(downloadedContentBeanParam.getContentId() == null){
            throw new IdNotExistedException()
                    .set(ApiException.Metadata.ENTITY_NAME, Content.class.getSimpleName())
                    .set(ApiException.Metadata.ID, downloadedContentBeanParam.getContentId());
        }
        
        String channelCode = MusicSuiteConstants.CHANNEL_ID_TO_CODE_MAP.get(downloadedContentBeanParam.getChannelId().longValue());
        int featureId = "MUSIC-RBT-CALL".equals(channelCode)? ServiceFeatureBlacklist.FEATURE_ADVANCE_COPY: ServiceFeatureBlacklist.FEATURE_DOWNLOAD_AND_GIFT;
        if(serviceFeatureBlacklistMapper.getBlacklistCountByMsisdnServiceIdAndFeatureId(msisdn, service.getId(), featureId) > 0){
        	throw new MsisdnBlacklistedException().set(ApiException.Metadata.MSISDN, msisdn);
        };

        Content content = contentMapper.getById(downloadedContentBeanParam.getContentId());

        if(content == null){
            throw new IdNotExistedException()
                    .set(ApiException.Metadata.ENTITY_NAME, Content.class.getSimpleName())
                    .set(ApiException.Metadata.ID, downloadedContentBeanParam.getContentId());
        }
        
        Optional<ContentService> contentService = content.getContentServiceList().stream()
                .filter(cs -> cs.getService().getId() == service.getId())
                .findFirst();
        if(!contentService.isPresent()){
        	throw new UnrelatedServiceException()
	            .set(ApiException.Metadata.ENTITY_NAME, Content.class.getSimpleName())
	            .set(ApiException.Metadata.ID, downloadedContentBeanParam.getContentId())
	            .set(ApiException.Metadata.CODE, service.getCode());
        }

        if(content.getApprovalStatus() != ApprovalStatus.APPROVED){
            throw new NotApprovedException()
                    .set(ApiException.Metadata.ENTITY_NAME, Content.class.getSimpleName())
                    .set(ApiException.Metadata.ID, downloadedContentBeanParam.getContentId());
        }

        if(content.getReleaseDate() == null){
            throw new NotYetReleasedException()
                    .set(ApiException.Metadata.ENTITY_NAME, Content.class.getSimpleName())
                    .set(ApiException.Metadata.ID, downloadedContentBeanParam.getContentId());
        }
        else {
            if(DateRangeValidator.isValidDateRange(new Date(), content.getReleaseDate())){
                throw new NotYetReleasedException()
                        .set(ApiException.Metadata.ENTITY_NAME, Content.class.getSimpleName())
                        .set(ApiException.Metadata.ID, downloadedContentBeanParam.getContentId());
            }
        }

        if(content.getDeactivationDate() != null){
            if(!DateRangeValidator.isValidDateRange(new Date(), content.getDeactivationDate())){
                throw new DateAlreadyPassedException()
                        .set(ApiException.Metadata.DATE, content.getDeactivationDate());
            }
        }
        
        List<DownloadedContent> downloadedContentList = downloadedContentMapper.getByProfileMsisdnAndServiceId(msisdn, service.getId());
        downloadedContentList.addAll( downloadedContentMapper.getGlobalScheduleByProfileMsisdnAndServiceId(msisdn, service.getId()) );
        
        ProfileExtension profileExtension = null;
        if(downloadedContentBeanParam.getServicePackageId() != null){
        	profileExtension = 
        			this.profileExtensionMapper.getByProfileMsisdnServiceIdAndServicePackageId(msisdn, service.getId(), downloadedContentBeanParam.getServicePackageId());
        	
        	if(profileExtension == null){
        		logger.info("Profile extension not found for servicePackage {}, look for servicePackage of same service.", downloadedContentBeanParam.getServicePackageId());
        		
        		profileExtension = 
                		this.profileExtensionMapper.getByProfileMsisdnAndServiceId(msisdn, service.getId());
        	}
        }else{
        	profileExtension = 
            		this.profileExtensionMapper.getByProfileMsisdnAndServiceId(msisdn, service.getId());
        }
        
        if((profileExtension == null || profileExtension.getServicePackageId() == -1) && !downloadedContentBeanParam.getAutoSubscribe()){
        	throw new ProfileNotFoundException().set(ApiException.Metadata.MSISDN, msisdn);
        }

        if(profileExtension != null && !profileExtension.isEnabled() && !MusicSuiteConstants.getValueBool("DOWNLOAD_ALLOWED_FOR_NOT_ENABLED_PROFILE")) {
            logger.info("Profile is not enabled, download is NOT allowed for not enabled profile.");
            throw new NotActiveException()
                    .set(ApiException.Metadata.ENTITY_NAME, ProfileExtension.class.getSimpleName())
                    .set(ApiException.Metadata.ID, msisdn);
        }
        
        if(profileExtension != null && downloadedContentList != null && !downloadedContentList.isEmpty()){
        	// validation of collection have 2 implementation: global limit / limit by service package
        	String limitType = MusicSuiteConstants.getValueBool("COLLECTION_LIMIT_BY_SERVICE_PACKAGE") ? "servicePackage" : "global";   	
        	logger.info("Collection limit type: {}", limitType);
        	
        	int servicePackageToCheck;
        	List<DownloadedContent> downloadedContentToCheck = null;
        	if("global".equalsIgnoreCase(limitType)){
        		servicePackageToCheck = profileExtension.getServicePackageId();
        		downloadedContentToCheck = downloadedContentList;
        	}else{
        		servicePackageToCheck = downloadedContentBeanParam.getServicePackageId();
        		downloadedContentToCheck = downloadedContentList.stream()
        				.filter(dc -> dc.getServicePackageId() == servicePackageToCheck)
        				.collect(Collectors.toList());
        	}
        	
        	ServicePackageExtension servicePackageExtension = this.servicePackageMapper.getServicePackageExtensionByServicePackageIdAndProperty(
        			servicePackageToCheck, 
        			MusicSuiteConstants.SERVICE_PACKAGE_PROPERTY_RBT_COLLECTION_SIZE);
        	
        	if(servicePackageExtension != null){
        		long collectionSizeAllowed = Long.parseLong( servicePackageExtension.getValue1() );
        		
        		logger.info("Collection size allowed: {}", collectionSizeAllowed);
            	
            	if(downloadedContentList != null && downloadedContentToCheck.size() >= collectionSizeAllowed){
            		throw new CollectionFullException().set(ApiException.Metadata.VALID_VALUES, collectionSizeAllowed);
            	}
        	}else{
        		logger.warn("ServicePackageExtension not found for servicePackageId = {}, property = {}", 
        				profileExtension.getServicePackageId(), 
            			MusicSuiteConstants.SERVICE_PACKAGE_PROPERTY_RBT_COLLECTION_SIZE);
        	}
        }
        
        if(downloadedContentList != null && !downloadedContentList.isEmpty()){
        	DownloadedContent downloadedContent = 
        			downloadedContentList.stream()
        			.filter(dc -> dc.getServiceId() == service.getId() && dc.getContentId() == content.getId())
        			.findFirst()
        			.orElse(null);
        	
			if(downloadedContent != null){
			     throw new AlreadyDownloadedException()
			             .set(ApiException.Metadata.ENTITY_NAME, Content.class.getSimpleName())
			             .set(ApiException.Metadata.ID, content.getId());
			}
        }

        if(downloadedContentBeanParam.getChannelId() != null){

            Channel channel = channelMapper.getByIdWithCache(downloadedContentBeanParam.getChannelId());

            if(channel == null){
                throw new IdNotExistedException()
                        .set(ApiException.Metadata.ENTITY_NAME, Channel.class.getSimpleName())
                        .set(ApiException.Metadata.ID, downloadedContentBeanParam.getChannelId());
            }
            else {

                if(!channel.isEnabled()){
                    throw new IdDisabledException()
                            .set(ApiException.Metadata.ENTITY_NAME, Channel.class.getSimpleName())
                            .set(ApiException.Metadata.ID, downloadedContentBeanParam.getChannelId());
                }

            }

        }

        if(downloadedContentBeanParam.getGifterMsisdn() != null){
        	
        	if(downloadedContentBeanParam.getGifterMsisdn() < 0) {
        		throw new ProfileNotFoundException().set(ApiException.Metadata.MSISDN, downloadedContentBeanParam.getGifterMsisdn());
        	}

            if(!contentService.get().isGiftAllowed()){
                throw new ContentServiceNotAllowedAsGiftException()
                        .set(ApiException.Metadata.ID, downloadedContentBeanParam.getContentId())
                        .set(ApiException.Metadata.CODE, serviceCode);
            }

        }

        if(renewalBeanParam.getExpiryDate() != null){

            Date expiryDate = DateConverter.convertStringToDateWithDateFormat(renewalBeanParam.getExpiryDate());

            if(!DateRangeValidator.isValidDateRange(new Date(), expiryDate)){
                throw new DateAlreadyPassedException()
                        .set(ApiException.Metadata.DATE, expiryDate);
            }

        }
        
        
//        // check free download eligibility                  
//        if(charged && contentService.getDownloadPrice().getValue() == 0){               	
//        	logger.info("Download price is zero with charge flag on, is Promotional download. Checking eligibility");
//        	
//        	this.validateAndRetrieveMatchedCampaigns(referenceId, msisdn, contentId, service.getId(), isRetriggerAfterAutoSub);
//        }
        
        
        

        logger.info("Return from method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                response.toString());

        return response;

    }

	private List<Long> validateAndRetrieveMatchedCampaigns(String referenceId, long msisdn, Long contentId, int serviceId, boolean isRetriggerFromAutoSub)
			throws Exception {
		
		String joinType = isRetriggerFromAutoSub ? MusicSuiteConstants.JOINTYPE_NEW : determineUserJoinType(referenceId, msisdn, serviceId);
		logger.info("User joinType: {}", joinType);
		
		int cooldownDuration = -1;
		if(joinType.equals(MusicSuiteConstants.JOINTYPE_NEW)){
			cooldownDuration = MusicSuiteConstants.getValueInt("PROMOTION_COOLDOWN");
			logger.info("Promo cooldown found: {}", cooldownDuration);
		}
		int previousDownloadCount = 0;
		if(cooldownDuration == -1){
			previousDownloadCount = this.downloadedContentMapper.getArchiveCountByProfileMsisdnAndContentId(
					msisdn, contentId);
		}else{
			previousDownloadCount = this.downloadedContentMapper.getArchiveCountByProfileMsisdnContentIdAndCooldown(
					msisdn, contentId, cooldownDuration);
		}
		
		int matchedCampaignCount = 0;
		List<Long> matchedCampaignsList = new ArrayList<>();
    	matchedCampaignsList.addAll(retrieveEligibleForContent(referenceId, msisdn, contentId, joinType));
    	
    	
    	if(!matchedCampaignsList.isEmpty()) {
    		matchedCampaignCount = matchedCampaignsList.size();
    	}
		logger.info("Matched campaigns list: {}", matchedCampaignsList);
		logger.info("Matched campaign count = {}, previous download count = {}", matchedCampaignCount, previousDownloadCount);
		
		boolean isEligibleForPromotion = (matchedCampaignCount > previousDownloadCount);
		
		logger.info("Is eligible for promotion campaign? : {}", isEligibleForPromotion);          	
		
		if(!isEligibleForPromotion){
			logger.info("User not eligible for promotion, msisdn = {}, contentId = {}", msisdn, contentId);
			
			if(previousDownloadCount > 0){
				// previously downloaded
				throw new NotEligibleException().set(ApiException.Metadata.ID, contentId);
			}else if(! joinType.equals(MusicSuiteConstants.JOINTYPE_NEW) && matchedCampaignCount == 0){
				// no eligible campaign MIGHT due to user not a new user
				throw new NotEligibleForUserException().set(ApiException.Metadata.ID, contentId);
			}else{
				throw new NotEligibleException().set(ApiException.Metadata.ID, contentId);
			}
		}else{
			return matchedCampaignsList;
		}
	}
	
	private List<Long> retrieveEligibleForContent(String referenceId, long msisdn, Long contentId, String joinType)
			throws SQLException {
    	
		List<Long> matchedCampaignsList = new ArrayList<>();
		Content content = contentMapper.getById(contentId);
		Multimap<Long, Long> albumIdToCampaignId = this.cmsAdapter.getEligibleCampaignAlbumId(referenceId, "" + msisdn, 20, "RBT_DOWNLOAD", joinType);
		for (Album contentAlbum : content.getAlbumList()){
			java.util.Collection<Long> matchedCampaign = albumIdToCampaignId.get(contentAlbum.getId());
			
			if(!matchedCampaign.isEmpty()){
				matchedCampaignsList.addAll(matchedCampaign);
			}
		}
		return matchedCampaignsList;
	}

	private String determineUserJoinType(String referenceId, long msisdn, int serviceId) throws Exception {
		String joinType = MusicSuiteConstants.JOINTYPE_NEW;
		
		ProfileExtension profileExtension = this.profileExtensionMapper.getByProfileMsisdnAndServiceId(msisdn, serviceId);
		if(profileExtension != null){
			logger.info("Existing subscriber of serviceId {}, skip checking at UPS.", profileExtension.getServiceId());
			joinType = MusicSuiteConstants.JOINTYPE_REJOIN;
		}else{		  
			Response upsResponse = this.upsServices.query(referenceId, msisdn);
						
			if(upsResponse.hasEntity()){
				upsResponse.bufferEntity();
				UpsQueryResponse upsQueryResponse = upsResponse.readEntity(UpsQueryResponse.class);
				String resultCode = upsQueryResponse.getResultCode();
				logger.info("UPS query response: statusInfo = {}, resultCode = {}", upsResponse.getStatusInfo(), resultCode);
				
				if(!resultCode.equals("0")){
					logger.warn("Failed to trigger Query to UPS. resultCode = {}, resultDesc = {}", resultCode, upsQueryResponse.getResultDesc());
					joinType = MusicSuiteConstants.JOINTYPE_NEW;
				}else{
					List<String> upsServiceBundleIdList = Arrays.asList("5", "6", "7"); // TODO read this from config
					if (upsQueryResponse.getData() != null ){
						List<Map<Object,Object>> subscriptionList = upsQueryResponse.getData();
						
						for (Map<Object, Object> subInfo : subscriptionList) {
							if(subInfo.get("serviceBundleId") != null && upsServiceBundleIdList.contains(String.valueOf( subInfo.get("serviceBundleId")))){
								String status = String.valueOf(subInfo.get("status"));
								
								if("1".equals(status) || "2".equals(status)){
									// 1 - active , 2- suspended
									logger.info("Is existing subscriber with serviceBundleId {}, status = {}", subInfo.get("serviceBundleId"), status);
									joinType = MusicSuiteConstants.JOINTYPE_REJOIN;
									break;
								}else{
									// terminated
									String lastTerminateDate = (String) subInfo.get("lastTerminateDate");
									if(lastTerminateDate != null){
										Date lastTerminate = DateConverter.convertStringToDateWithUpsDateTimeFormat(lastTerminateDate);
										
										int promoCooldownInDay = MusicSuiteConstants.getValueInt("PROMOTION_COOLDOWN");
										Date cooldownThreshold = Date.from( LocalDateTime.now().minusDays(promoCooldownInDay).toInstant(ZoneOffset.UTC) );
										logger.info("Cooldown threshold: {}", cooldownThreshold);
										if(lastTerminate.after(cooldownThreshold)){
											logger.info("Last terminate date within cooldown threshold, treated as rejoin user: {} > {}", lastTerminate, cooldownThreshold);
											joinType = MusicSuiteConstants.JOINTYPE_REJOIN;
											break;
										}
									}								
								}
							}
						}
					}
				}
			}
		}
		
		return joinType;
	}
	
	@POST
	@Path("/cancel-pending-download")
	@Consumes(MediaType.APPLICATION_FORM_URLENCODED_VALUE)
    @ApiOperation("Cancel pending download request by MSISDN and Content ID, audit log and notification as failed download")
	public ApiResponse<Boolean> cancelPendingDownload(
			@ApiParam(required = true) @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
		    @ApiParam(required = true) @PathParam(MusicSuiteConstants.SERVICE_CODE) String serviceCode,
		    @ApiParam(required = true) @PathParam(MusicSuiteConstants.MSISDN) long msisdn,
            @ApiParam(required = true) @FormParam("contentId") Long contentId,
            @ApiParam(required = true) @BeanParam ErrorCodeBeanParam errorCodeBeanParam
	) throws Exception{
		
        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        "serviceCode=" + serviceCode,
                        "msisdn=" + msisdn,
                        "contentId=" + contentId,
                        errorCodeBeanParam.toString()
                ), ',')
        );
        
        UserTransactionAudit audit = UserTransactionAuditHelper.init(msisdn, ActionCode.DOWNLOAD_CONTENT_ATTEMPT, "" + contentId);
        httpServletRequest.setAttribute(MusicSuiteConstants.ATTR_AUDIT, audit);
        
        JsonRequest request = JsonRequestHelper.init(referenceId, msisdn, ActionCode.DOWNLOAD_CONTENT_ATTEMPT);
        httpServletRequest.setAttribute(MusicSuiteConstants.ATTR_EVENT, request);
                
        ApiResponse<Boolean> response = new ApiResponse<>();
        
        audit.setServiceId(MusicSuiteConstants.SERVICE_MAP.get(serviceCode).getId());

        
        List<DownloadQueue> downloadQueueItems = this.downloadQueueMapper.getByMsisdnContentIdAndRecordStatus(msisdn, contentId, 0); // 0 - pending
        if(downloadQueueItems == null || downloadQueueItems.isEmpty()){
        	throw new IdNotExistedException().set(Metadata.ID, msisdn + "-" + contentId);
        }
        
        DownloadQueue downloadQueueItemForAudit = downloadQueueItems.get(0);
        
    	audit.setChannel(MusicSuiteConstants.CHANNEL_ID_TO_CODE_MAP.get((long)downloadQueueItemForAudit.getChannelId()));
        audit.setServicePackageId(downloadQueueItemForAudit.getServicePackageId());
        audit.setCampaignId("" + downloadQueueItemForAudit.getCampaignId());
        audit.setSetAsDefault("" + downloadQueueItemForAudit.getReserved1()); 
        
        int mappedUpsChannelId = UpsMappingHelper.getByChannelId(downloadQueueItemForAudit.getChannelId());
        
        request.params().setChannel(mappedUpsChannelId);
        request.params().getServiceParams().put("campaignId", downloadQueueItemForAudit.getCampaignId());
        request.params().getServiceParams().put("setAsDefault", downloadQueueItemForAudit.getReserved1()); 
        
        if(downloadQueueItemForAudit.getGifterMsisdn() != 0) {
        	audit.setActionCode(ActionCode.RECEIVE_GIFT_ATTEMPT.getCode());
        	audit.setGifteeMsisdn(msisdn);
        	audit.setGifterMsisdn(downloadQueueItemForAudit.getGifterMsisdn());
        	request.getHeader().setMsid("" + downloadQueueItemForAudit.getGifterMsisdn());
        	request = JsonRequestHelper.changeActionCode(ActionCode.RECEIVE_GIFT_ATTEMPT, request);
        }
        
        // Assuming the data is correct for contentId and service code to log audit and send outgoing adapter
        Content auditContent = contentMapper.getById(downloadQueueItemForAudit.getContentId());
        
        GlobalSchedule globalSchedule = this.globalScheduleMapper.getGlobalScheduleByContentId(downloadQueueItemForAudit.getContentId());
        boolean isGlobalSchedule = (globalSchedule != null);
        if(auditContent != null) {
        	Optional<ContentService> contentService = auditContent.getContentServiceList().stream()
            		.filter(cs -> cs.getService().getId() == MusicSuiteConstants.SERVICE_MAP.get(serviceCode).getId())
            		.findFirst();
        	if(contentService.isPresent()) {
        		audit.setPriceId(contentService.get().getDownloadPrice().getId().intValue());
                audit.setPriceAmount(contentService.get().getDownloadPrice().getValue());
        		request.params().setServiceParam4("" +contentService.get().getDownloadPrice().getValue());
                request.params().setServiceParam5("" +contentService.get().getRenewalPrice().getValue());
        	}
        	
        	audit.setActionItemId("" + auditContent.getId());
            audit.setActionItemName(auditContent.getName());
            audit.setCpId(auditContent.getContentProvider().getId().intValue());
            audit.setMusicLabelId(auditContent.getRecordLabel() == null ? -1 : auditContent.getRecordLabel().getId().intValue());
            audit.setArtistName(auditContent.getArtistList().stream().map(s -> s.getName()).collect(Collectors.joining(",")));
                       
            request.params().setServiceParam("" + auditContent.getId());
            request.params().setServiceParam2(auditContent.getName());
            request.params().getServiceParams().put("gifteeMsisdn", downloadQueueItemForAudit.getGifterMsisdn() != 0 ? msisdn : "");
        	
        	List<Translation> translationList = auditContent.getTranslationList();
        	for (Translation translation : translationList) {
        		if(translation.getName() != null){
        		request.params().getServiceParams().put(
        				"contentName-" + translation.getLanguage().getLanguageCode(), translation.getName());			
        		}
        	}
            
        	
        	if(isGlobalSchedule){
        		logger.info("This content is linked to globalSchedule: {}", globalSchedule);
        		
        		audit.setActionItemId("" + globalSchedule.getId());
        		audit.setActionItemName("" + globalSchedule.getName());
        		audit.setContentId("" + auditContent.getId());
        		audit.setGlobalScheduleId(globalSchedule.getId());
        		
        		request.params().getServiceParams().put("globalScheduleId", globalSchedule.getId());
        		request.params().getServiceParams().put("globalScheduleName", globalSchedule.getName());       		
        	}
        }
        
        
        for (DownloadQueue downloadQueue : downloadQueueItems) {
        	logger.info("Cancelling DownloadQueue item: {}", downloadQueue);
        	int cancelledCount = this.downloadQueueMapper.updateDownloadQueueStatusById(downloadQueue.getId(), 3); // cancel
        	
        	if(cancelledCount > 0){
        		logger.info("Download queue item cancelled: {}", downloadQueue);
        	}
		}
        
        
        // response as success , but audit and notification as download failed
        response.setData(true);
        response.setCode(0); // success cancel
        response.setMessage("success cancel");
        
        audit.setResultCode(errorCodeBeanParam.getErrorCode());
        audit.setResultDescription(errorCodeBeanParam.getErrorDescription());
        
		request.params().getEventResult().setResultCode("" + errorCodeBeanParam.getErrorCode());	
		
        
        logger.info("Return from method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                response);
        
        return response;
		
	}

	
	@POST
	@Path("/insert-by-service")
	@Consumes(MediaType.APPLICATION_FORM_URLENCODED_VALUE)
    @ApiOperation("Download song into collection. Response from this method is acknowledgement, not final result. (For CS)")
	public ApiResponse<Boolean> insertByServiceForCS(
            @ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.SERVICE_CODE) String serviceCode,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.MSISDN) long msisdn,
            @BeanParam DownloadedContentBeanParam downloadedContentBeanParam,
            @BeanParam RenewalBeanParam renewalBeanParam,
            @BeanParam ErrorCodeBeanParam errorCodeBeanParam,
            @BeanParam StepdownInfoBeanParam stepdownInfoBeanParam
            ) throws Exception {
		
        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        "serviceCode="+serviceCode,
                        "msisdn="+msisdn,
                        downloadedContentBeanParam.toString(),
                        renewalBeanParam.toString(),
                        errorCodeBeanParam.toString(),
                        stepdownInfoBeanParam.toString()
                ), ',')
        );
        
        return this.insertByService(referenceId, serviceCode, msisdn, downloadedContentBeanParam, renewalBeanParam, errorCodeBeanParam, stepdownInfoBeanParam);
	}
	
	
	@POST
    @Consumes(MediaType.APPLICATION_FORM_URLENCODED_VALUE)
    @ApiOperation("Download song into collection. Response from this method is acknowledgement, not final result.")
    public ApiResponse<Boolean> insertByService(
            @ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.SERVICE_CODE) String serviceCode,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.MSISDN) long msisdn,
            @BeanParam DownloadedContentBeanParam downloadedContentBeanParam,
            @BeanParam RenewalBeanParam renewalBeanParam,
            @BeanParam ErrorCodeBeanParam errorCodeBeanParam,
            @BeanParam StepdownInfoBeanParam stepdownInfoBeanParam
    ) throws Exception {
    	
        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        "serviceCode="+serviceCode,
                        "msisdn="+msisdn,
                        downloadedContentBeanParam.toString(),
                        renewalBeanParam.toString(),
                        errorCodeBeanParam.toString(),
                        stepdownInfoBeanParam.toString()
                ), ',')
        );
        
        UserTransactionAudit audit = UserTransactionAuditHelper.init(msisdn, ActionCode.DOWNLOAD_CONTENT_ATTEMPT, "" + downloadedContentBeanParam.getContentId());
        audit.setServiceId(MusicSuiteConstants.SERVICE_MAP.get(serviceCode).getId());
        audit.setChannel(MusicSuiteConstants.CHANNEL_ID_TO_CODE_MAP.get(downloadedContentBeanParam.getChannelId().longValue()));
        audit.setServicePackageId(downloadedContentBeanParam.getServicePackageId());
        audit.setCampaignId("" + downloadedContentBeanParam.getCampaignId());
        audit.setSetAsDefault("" + downloadedContentBeanParam.getSetAsDefault());
        httpServletRequest.setAttribute(MusicSuiteConstants.ATTR_AUDIT, audit);
        
        JsonRequest request = JsonRequestHelper.init(referenceId, msisdn, ActionCode.DOWNLOAD_CONTENT_ATTEMPT);
        
        int mappedUpsChannelId = UpsMappingHelper.getByChannelId(downloadedContentBeanParam.getChannelId());
        request.params().setChannel(mappedUpsChannelId);
        request.params().getServiceParams().put("campaignId", downloadedContentBeanParam.getCampaignId());
        request.params().getServiceParams().put("setAsDefault", downloadedContentBeanParam.getSetAsDefault());
        httpServletRequest.setAttribute(MusicSuiteConstants.ATTR_EVENT, request);
        
        if(downloadedContentBeanParam.getGifterMsisdn() != null) {
        	audit.setActionCode(ActionCode.RECEIVE_GIFT_ATTEMPT.getCode());
        	audit.setGifteeMsisdn(msisdn);
        	audit.setGifterMsisdn(downloadedContentBeanParam.getGifterMsisdn());
        	request.getHeader().setMsid("" + downloadedContentBeanParam.getGifterMsisdn());
        	request = JsonRequestHelper.changeActionCode(ActionCode.RECEIVE_GIFT_ATTEMPT, request);
        }
        if(downloadedContentBeanParam.getCopySourceMsisdn() != null) {
        	audit.setCopySourceMsisdn(downloadedContentBeanParam.getCopySourceMsisdn());
        	request.params().getServiceParams().put("copySourceMsisdn", downloadedContentBeanParam.getCopySourceMsisdn());
        }
        
        // Assuming the data is correct for contentId and service code to log audit and send outgoing adapter
        Content content = contentMapper.getById(downloadedContentBeanParam.getContentId());
        
        GlobalSchedule globalSchedule = this.globalScheduleMapper.getGlobalScheduleByContentId(downloadedContentBeanParam.getContentId());
        boolean isGlobalSchedule = (globalSchedule != null);
        if(content != null) {
        	
        	Optional<ContentService> contentService = content.getContentServiceList().stream()
            		.filter(cs -> cs.getService().getId() == MusicSuiteConstants.SERVICE_MAP.get(serviceCode).getId())
            		.findFirst();
        	if(contentService.isPresent()) {
        		audit.setPriceId(contentService.get().getDownloadPrice().getId().intValue());
                audit.setPriceAmount(contentService.get().getDownloadPrice().getValue());
                request.params().setServiceParam4("" +contentService.get().getDownloadPrice().getValue());
                request.params().setServiceParam5("" +contentService.get().getRenewalPrice().getValue());
        	}
        	
        	audit.setActionItemId("" + content.getId());
            audit.setActionItemName(content.getName());
            audit.setCpId(content.getContentProvider().getId().intValue());
            audit.setMusicLabelId(content.getRecordLabel() == null ? -1 : content.getRecordLabel().getId().intValue());
            audit.setArtistName(content.getArtistList().stream().map(Artist::getName).collect(Collectors.joining(",")));
                       
            request.params().setServiceParam("" + content.getId());
            request.params().setServiceParam2(content.getName());
            request.params().getServiceParams().put("gifteeMsisdn", downloadedContentBeanParam.getGifterMsisdn() != null ? msisdn : "");
            request.params().getServiceParams().put("renewalDayLifecycle", renewalBeanParam.getDayLifecycle() != null ? renewalBeanParam.getDayLifecycle() : "");
        	
            // for backward compatible
            request.params().getServiceParams().put("serviceParams7", renewalBeanParam.getDayLifecycle() != null ? renewalBeanParam.getDayLifecycle() : "");
        	
            List<Translation> translationList = content.getTranslationList();
        	for (Translation translation : translationList) {
        		if(translation.getName() != null){
        		request.params().getServiceParams().put(
        				"contentName-" + translation.getLanguage().getLanguageCode(), translation.getName());
			
        		}
        	}
            
        	if(isGlobalSchedule){
        		logger.info("This content is linked to globalSchedule: {}", globalSchedule);
        		
        		audit.setActionItemId("" + globalSchedule.getId());
        		audit.setActionItemName("" + globalSchedule.getName());
        		audit.setContentId("" + content.getId());
        		audit.setGlobalScheduleId(globalSchedule.getId());
        		
        		request.params().getServiceParams().put("globalScheduleId", globalSchedule.getId());
        		request.params().getServiceParams().put("globalScheduleName", globalSchedule.getName());       		
        	}
        }

        ApiResponse<Boolean> response = new ApiResponse<>();
        response.setData(
        		this.validateInsertByService(
        				referenceId, serviceCode, msisdn, downloadedContentBeanParam, renewalBeanParam, errorCodeBeanParam)
        		.getData());

        if(response.getData() == true){

        	Service service = MusicSuiteConstants.SERVICE_MAP.get(serviceCode);
            ContentService contentService = content.getContentServiceList().stream()
            		.filter(cs -> cs.getService().getId() == service.getId())
            		.findFirst().orElseThrow(() -> new CodeNotExistedException()
                            .set(ApiException.Metadata.ENTITY_NAME, Service.class.getSimpleName())
                            .set(ApiException.Metadata.CODE, serviceCode));
			
			boolean cmsIntegration = MusicSuiteConstants.getValueBool("CMS_INTEGRATION");
			long selectedCampaignId = -1;
			if(cmsIntegration){
				selectedCampaignId = checkFocEligibility(referenceId, msisdn, downloadedContentBeanParam, service,
						content, contentService);	            
			}else{
				selectedCampaignId = downloadedContentBeanParam.getCampaignId();
			}
			request.params().getServiceParams().put("campaignId", selectedCampaignId);
            audit.setCampaignId("" + selectedCampaignId);
            
			// trigger subscription to UPS
        	boolean proceedDownload = true;
        	ProfileExtension profileExtension = null;
        	int languageId = this.retrieveLanguageIdFromHeader();        	
            if(downloadedContentBeanParam.getServicePackageId() != null){
            	
            	// profile validation by service, as system expect only 1 profile for each service
            	profileExtension = this.profileExtensionMapper.getByProfileMsisdnAndServiceId(msisdn, service.getId());
            	if(profileExtension != null &&
            			profileExtension.getServicePackageId() != downloadedContentBeanParam.getServicePackageId() &&
            			downloadedContentBeanParam.getAutoSubscribe()){
            		ServicePackageExtension subscriberSuperServicePackage = this.servicePackageMapper.getServicePackageExtensionByServicePackageIdAndProperty(
            						profileExtension.getServicePackageId(), MusicSuiteConstants.SERVICE_PACKAGE_PROPERTY_IS_SUPER_SERVICE_PACKAGE);
            		if(subscriberSuperServicePackage != null && "true".equals(subscriberSuperServicePackage.getValue1())){  
            			// shall still trigger subscription to UPS but download may proceed concurrently
            			logger.info("User's profile extension is not the matching servicePackageId, but it is super package. Will NOT queue download, will trigger autoSubscribe");
            			int queueId = -1;
        				proceedDownload = this.upsServices.triggerUpsSub(referenceId, msisdn, mappedUpsChannelId, profileExtension.getServicePackageId(), queueId, languageId);
        				if(!proceedDownload) {
        					response.setData(false);
        					response.setMessage("Failed to trigger auto subscribe. Content purchase not proceed.");
        				}
            		}
            		else{
            			// not the same service package ID, will flag as postponed attempt
            			audit.setActionCode(ActionCode.DOWNLOAD_CONTENT_POSTPONED_ATTEMPT.getCode());
    	              	request = JsonRequestHelper.changeActionCode(ActionCode.DOWNLOAD_CONTENT_POSTPONED_ATTEMPT, request);
                		
            			// to decide if to switch package or to subscribe
            			ServicePackageExtension switchUpsBundleConfig = 
                				this.servicePackageMapper.getServicePackageExtensionByServicePackageIdAndProperty(
                						profileExtension.getServicePackageId(), MusicSuiteConstants.SERVICE_PACKAGE_PROPERTY_SWITCH_UPS_BUNDLE_ON_UNMATCH_DOWNLOAD);
            			if(switchUpsBundleConfig != null && "true".equalsIgnoreCase(switchUpsBundleConfig.getValue1())){
                			logger.info("User's profile extension is not the matching servicePackageId, and it is not super package. Will queue download, will trigger switchBundle");	                			
                			int queueId = queueDownload(referenceId, serviceCode, msisdn, downloadedContentBeanParam, renewalBeanParam, contentService, selectedCampaignId);
                			boolean success = this.upsServices.triggerSwitchUpsBundle(referenceId, msisdn, mappedUpsChannelId, profileExtension.getServicePackageId(), queueId, languageId);
            				if(!success) {
            					response.setData(false);
                				response.setMessage("Failed to trigger switchBundle. Content purchase not proceed.");	
            				}
                		}else{
                			logger.info("User's profile extension is not the matching servicePackageId, and it is not super package. Will queue download, will trigger autoSubscribe");               			
                			int queueId = queueDownload(referenceId, serviceCode, msisdn, downloadedContentBeanParam, renewalBeanParam, contentService, selectedCampaignId);
                			boolean success = this.upsServices.triggerUpsSub(referenceId, msisdn, mappedUpsChannelId, profileExtension.getServicePackageId(), queueId, languageId);
                			if(!success) {
            					response.setData(false);
            					response.setMessage("Failed to trigger auto subscribe. Content purchase not proceed.");
            				}
                		}
            			proceedDownload = false; // will not perform download immediately, but to queue the download for later processing
            		}
            	}else if(profileExtension == null){
            		if(downloadedContentBeanParam.getAutoSubscribe()){
    	                // Reset action code to DOWNLOAD_CONTENT_POSTPONED_ATTEMPT if non Sub, autoSubscribe == true
    	              	audit.setActionCode(ActionCode.DOWNLOAD_CONTENT_POSTPONED_ATTEMPT.getCode());
    	              	request = JsonRequestHelper.changeActionCode(ActionCode.DOWNLOAD_CONTENT_POSTPONED_ATTEMPT, request);
                		
    	              	logger.info("User not subscriber. Will queue download, will trigger autoSubscribe");
                		int queueId = queueDownload(referenceId, serviceCode, msisdn, downloadedContentBeanParam, renewalBeanParam, contentService, selectedCampaignId);
                		boolean success = this.upsServices.triggerUpsSub(referenceId, msisdn, mappedUpsChannelId, downloadedContentBeanParam.getServicePackageId(), queueId, languageId);
                		if(!success) {
        					response.setData(false);
        					response.setMessage("Failed to trigger auto subscribe. Content purchase not proceed.");
        				}
        	    		proceedDownload = false; // will not perform download immediately, but to queue the download for later processing
            		}
            		else{
            			logger.info("User not subscriber. Transaction end");
            			proceedDownload = false;
            		}
            	}
            }
        	logger.info("proceedDownload: {}", proceedDownload);
            if(proceedDownload){
            	
	            if(downloadedContentBeanParam.getGifterMsisdn() != null && downloadedContentBeanParam.getGifterMsisdn() > 0){
	            	request = downloadContent(referenceId, serviceCode, msisdn, downloadedContentBeanParam,
							renewalBeanParam, errorCodeBeanParam, stepdownInfoBeanParam, audit, request, response, service, content,
							contentService, selectedCampaignId, ActionCode.RECEIVE_GIFT, globalSchedule);
	            }
	            else {
	            	request = downloadContent(referenceId, serviceCode, msisdn, downloadedContentBeanParam,
							renewalBeanParam, errorCodeBeanParam, stepdownInfoBeanParam, audit, request, response, service, content,
							contentService, selectedCampaignId, ActionCode.DOWNLOAD_CONTENT, globalSchedule);
	            }
            }
        }
        
        UserTransactionAuditHelper.setResult(audit, response);
        JsonRequestHelper.setResult(request, response);

        logger.info("Return from method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                response.toString());

        return response;
    }

	private JsonRequest downloadContent(String referenceId, String serviceCode, long gifteeMsisdn,
			DownloadedContentBeanParam downloadedContentBeanParam, RenewalBeanParam renewalBeanParam,
			ErrorCodeBeanParam errorCodeBeanParam, StepdownInfoBeanParam stepdownInfoBeanParam, 
			UserTransactionAudit audit, JsonRequest request,
			ApiResponse<Boolean> response, Service service, Content content,
			ContentService contentService, long selectedCampaignId, ActionCode actionCode, GlobalSchedule globalSchedule) throws SQLException, Exception {
		if(downloadedContentBeanParam.getCharged() != null){
		    contentService.setCharged(downloadedContentBeanParam.getCharged());
		}
		if(renewalBeanParam.getRenewable() != null){
		    contentService.setRenewable(renewalBeanParam.getRenewable());
		}
		if(renewalBeanParam.getDayLifecycle() != null){
		    contentService.setDayLifecycle(renewalBeanParam.getDayLifecycle());
		}

		Date reminderDate = null;
		Date expiryDate = null;
		ServicePackageExtension servicePackageExtension = 
				this.servicePackageMapper.getServicePackageExtensionByServicePackageIdAndProperty(
						downloadedContentBeanParam.getServicePackageId(), "rbt.reminder.offset.day");
		if(renewalBeanParam.getExpiryDate() != null){
		    expiryDate = DateConverter.convertStringToDateWithDateFormat(renewalBeanParam.getExpiryDate());
		    
		    long diffInMillies = Math.abs(expiryDate.getTime() - System.currentTimeMillis());
		    long diff = TimeUnit.DAYS.convert(diffInMillies, TimeUnit.MILLISECONDS);
		    
		    request.params().getServiceParams().put("downloadDayLifecycle", diff);
	        audit.setDurationInDay((int) diff);
		    
		    if(servicePackageExtension != null && renewalBeanParam.getRenewable().booleanValue() == true){
		    	request.params().setServiceParam3(DateConverter.convertDateToStringWithUpsDateTimeFormat(expiryDate));
		    	Calendar calendar = Calendar.getInstance();
		        calendar.setTime(expiryDate);
				// Minus date
		        calendar.add(Calendar.DATE, -Integer.parseInt(servicePackageExtension.getValue1()));
		        reminderDate = calendar.getTime();
			}
		}
		else {
		    if(contentService.getDayLifecycle() != null){
		        Calendar calendar = Calendar.getInstance();
		        calendar.setTime(new Date());
		        calendar.add(Calendar.DATE, contentService.getDayLifecycle());
		        expiryDate = calendar.getTime();
		        
		        request.params().setServiceParam3(DateConverter.convertDateToStringWithUpsDateTimeFormat(expiryDate));
		        request.params().getServiceParams().put("downloadDayLifecycle", contentService.getDayLifecycle());
		        
		        audit.setDurationInDay(contentService.getDayLifecycle());
		        
				if(servicePackageExtension != null && renewalBeanParam.getRenewable() == true){
					// Minus date
		            calendar.add(Calendar.DATE, -Integer.parseInt(servicePackageExtension.getValue1()));
		            reminderDate = calendar.getTime();
				}
		    }
		}

		Channel channel = MusicSuiteConstants.DEFAULT_CHANNEL;
		if(downloadedContentBeanParam.getChannelId() != null){
		    channel = channelMapper.getByIdWithCache(downloadedContentBeanParam.getChannelId());
		}

		DownloadedContent downloadedContent = new DownloadedContentBuilder.Builder(gifteeMsisdn, content)
				.withGifterMsisdn(downloadedContentBeanParam.getGifterMsisdn())
				.withService(MusicSuiteConstants.SERVICE_MAP.get(serviceCode))
				.withContentService(contentService)
				.withChannel(channel)
				.withReminderDate(reminderDate)
				.withExpiryDate(expiryDate)
				.build();
		
		if(audit.getCampaignId() != null){
			downloadedContent.setCampaignId(Integer.parseInt(audit.getCampaignId()));
		}
		
		if(globalSchedule != null){
			downloadedContent.setGlobalScheduleId(globalSchedule.getId());
		}
		
		if(downloadedContentBeanParam.getCopySourceMsisdn() != null) {
			downloadedContent.setRemark1(downloadedContentBeanParam.getCopySourceMsisdn().toString());
		}
		
		// FIXME verify if this impact external parameter for duration
		boolean isOriginalPrice = downloadedContentServices.processStepdownDownloadAttempt(referenceId, downloadedContent,
				content,
				actionCode == ActionCode.RECEIVE_GIFT ? ActionCode.RECEIVE_GIFT_ATTEMPT : ActionCode.DOWNLOAD_CONTENT_ATTEMPT,
				stepdownInfoBeanParam, audit, request);
		
		// Overwrite download price based on stepdownDownloadPriceId if present
		if(stepdownInfoBeanParam.getPriceId() != null) {
			Price p = priceMapper.getById(stepdownInfoBeanParam.getPriceId());
			if(p != null) {
				downloadedContent.setDownloadPrice(p);
				downloadedContent.setDownloadPriceValue(p.getValue());
				downloadedContent.setDownloadPriceDescription(p.getDescription());
				audit.setPriceId(p.getId().intValue());
				audit.setPriceAmount(p.getValue());				
			}
		}
		audit.setOriginalPrice(isOriginalPrice);
		
		request.params().setServiceParam4(String.valueOf(downloadedContent.getDownloadPriceValue()));
		request.params().getServiceParams().put("isOriginalPrice", "" + isOriginalPrice);

		audit.setTransactionId(downloadedContent.getTransactionId());
		if(errorCodeBeanParam.getErrorCode() != null){
		    downloadedContent.setErrorCode(errorCodeBeanParam.getErrorCode());
		    downloadedContent.setErrorDescription(errorCodeBeanParam.getErrorDescription());
		    logger.info("Charging is skipped because already have error code for downloaded content: {}", downloadedContent);
		}
		else {
		    //if error code is null, allow it to be updated later
		    if(!contentService.isCharged() || MusicSuiteConstants.DOWNLOADED_CONTENT_SKIP_CHARGING){
		    	// if charged = false, means redeem
            	audit.setPriceId(100);
            	audit.setPriceAmount(0);
            	request.params().setServiceParam4("" + 0);
		        downloadedContent.setErrorCode(ErrorCode.SUCCESS.getValue());
		        downloadedContent.setErrorDescription(null);
		        logger.info("Charging is skipped because charge flag is turned off for downloaded content: {}", downloadedContent);
		    }
		}
		if(downloadedContentBeanParam.getServicePackageId() != null){
			downloadedContent.setServicePackageId(downloadedContentBeanParam.getServicePackageId());
		}
		
		logger.info("Inserting downloaded content: {}", downloadedContent);
		
		int inserted = downloadedContentMapper.insert(downloadedContent);
		if(inserted > 0){
		    if(downloadedContent.getErrorCode() == null){

		        ChargingQueue chargingQueue = new ChargingQueue();
		        chargingQueue.setProfileMsisdn(Optional.ofNullable(downloadedContentBeanParam.getGifterMsisdn()).orElse(gifteeMsisdn));
		        chargingQueue.setTransactionId(downloadedContent.getTransactionId());
		        Price price = priceMapper.getById(downloadedContent.getDownloadPrice().getId());
		        chargingQueue.setExternalBillId(price.getExternalId());
		        chargingQueue.setActionCode(UpsMappingHelper.mapActionCode(actionCode.getCode()));
		        chargingQueue.setDownloadedContentId(downloadedContent.getId());
		        chargingQueue.setPriceId(downloadedContent.getDownloadPrice().getId());
		        chargingQueue.setPriceDescription(downloadedContent.getDownloadPriceDescription());
		        chargingQueue.setPriceValue(downloadedContent.getDownloadPriceValue());
		        chargingQueue.setChannel(MusicSuiteConstants.CHANNEL_ID_TO_CODE_MAP.get(downloadedContentBeanParam.getChannelId().longValue()));
		        chargingQueue.setCampaignId(selectedCampaignId);
		        chargingQueue.setReserved1("" + downloadedContentBeanParam.getSetAsDefault());
				Optional.ofNullable(httpServletRequest.getHeader(MusicSuiteConstants.HEADER_LANG)).ifPresent(languageStr -> {
					chargingQueue.setReserved3(!languageStr.isEmpty() ? languageStr : null);
				});
				chargingQueue.setReserved5("" + isOriginalPrice); // reserved_4 for gifter msisdn
				chargingQueue.setReserved2("" + audit.getDurationInDay()); // ensure duration of attempt and callback based on same duration

		        logger.info("Inserting charging queue: {}", chargingQueue);
		        inserted = chargingQueueMapper.insert(chargingQueue);
		        if(inserted > 0){
		        	
		        	Profile profile = this.profileMapper.getByMsisdn(Optional.ofNullable(downloadedContentBeanParam.getGifterMsisdn()).orElse(gifteeMsisdn));

		        	ChargingHelper chargingHelperObj = new ChargingHelper.Builder(referenceId)
		            		.withRequestId(chargingQueue.getTransactionId())
		            		.withMsisdn(Optional.ofNullable(downloadedContentBeanParam.getGifterMsisdn()).orElse(gifteeMsisdn))
		            		.withActionCode(UpsMappingHelper.mapActionCode(actionCode.getCode()))
		            		.withPriceValue(downloadedContent.getDownloadPriceValue())
		            		.withPriceDescription(downloadedContent.getDownloadPriceDescription())
		            		.withBillId(chargingQueue.getExternalBillId())
		            		.withItemId("" + downloadedContentBeanParam.getContentId())
		            		.withItemDesc(content.getName())
		            		.withAdditionalData1(content.getRecordLabel() == null || content.getRecordLabel().getName() == null 
                    			? "NA" : content.getRecordLabel().getName())
		            		.withAdditionalData2(content.getContentProvider().getCpCode() != null ? content.getContentProvider().getCpCode() : null)
		            		.withAdditionalData3("" + UpsMappingHelper.getByChannelId(downloadedContentBeanParam.getChannelId()))
		            		.withAdditionalData4("" + profile.getSubType())
		            		.withAdditionalData5(downloadedContentBeanParam.getGifterMsisdn() == null ? "NA" : "" + gifteeMsisdn)
		            		.withAdditionalData6("" + (globalSchedule != null))
		            		.withAdditionalData7("" + isOriginalPrice)
		            		// TODO map content provider name ?
		            		.build();
		        	
		            boolean requestSent = ChargingHelper.forwardForCharging(chargingHelperObj);
		            logger.info("Response from charging helper: {}", requestSent);

		            if(requestSent){
		                inserted = chargingQueueMapper.markAsSuccess(chargingQueue);
		            }
		            else {
		                inserted = chargingQueueMapper.markAsFailed(chargingQueue);
		            }
		        }
		    }
		    else if(downloadedContent.getErrorCode() != null
		            && downloadedContent.getErrorCode() == ErrorCode.SUCCESS.getValue()){
		    	
		    	// Finalize action code if no charging is done
		    	audit.setActionCode(actionCode.getCode());
		      	request = JsonRequestHelper.changeActionCode(actionCode, request);

		        logger.info("Activating downloaded content: {}", downloadedContent.toString());
		        inserted = downloadedContentMapper.activate(downloadedContent);
		        if(inserted > 0){

		            Collection collection = new Collection();
		            collection.setProfileMsisdn(gifteeMsisdn);
		            collection.setDownloadedContent(downloadedContent);
		            collection.setServiceId(MusicSuiteConstants.SERVICE_MAP.get(serviceCode).getId());
		            collection.setServicePackageId(downloadedContentBeanParam.getServicePackageId());
		            collection.setEnabled(true);
		            collection.setCopyAllowed(service.isCopyAllowed());

		            logger.info("Inserting collection: {}", collection);
		            inserted = collectionMapper.insert(collection);
		            
		            
		            if(inserted > 0){
		            	// additional audit for Data mining
		            	this.collectionMonitoringLogger.info("DOWNLOAD, {}, {}, {}", gifteeMsisdn, downloadedContentBeanParam.getContentId(), downloadedContentBeanParam.getServicePackageId());
		            	
		            	if(downloadedContentBeanParam.getSetAsDefault().booleanValue()){
		            		logger.info("Setting downloaded content as default. Collection ID = {}", collection.getId());
		            		
		            		ProfileExtension profileExtension = this.profileExtensionMapper.getByProfileMsisdnAndServiceId(gifteeMsisdn, service.getId());
		            		
		            		Assert.notNull(profileExtension, "MSISDN must already be a subscriber at this stage");
		            		
		            		profileExtension.setDefaultCollection(collection);
		            		
		            		int updated = this.profileExtensionMapper.update(profileExtension);
		            		
		            		logger.info("Collection set as default ? {}", (updated > 0));
		            	}
		            }
		            
		        }
		    }
		}
		response.setData(inserted > 0);
		return request;
	}

	private int queueDownload(String referenceId, String serviceCode, long msisdn,
			DownloadedContentBeanParam downloadedContentBeanParam, RenewalBeanParam renewalBeanParam,
			ContentService contentService, long selectedCampaignId) throws Exception, SQLException {
		
		DownloadQueue downloadQueue = new DownloadQueue();
		downloadQueue.setReferenceId(referenceId);
		downloadQueue.setServiceCode(serviceCode);
		downloadQueue.setMsisdn(msisdn);
		downloadQueue.setContentId(downloadedContentBeanParam.getContentId());
		downloadQueue.setDownloadType(DownloadQueue.DOWNLOAD_TYPE_CONTENT);
		downloadQueue.setChargable(downloadedContentBeanParam.getCharged()? 1: 0);
		downloadQueue.setServicePackageId(downloadedContentBeanParam.getServicePackageId());
		downloadQueue.setCampaignId(selectedCampaignId);
		downloadQueue.setReserved1("" + downloadedContentBeanParam.getSetAsDefault());
		
		if(renewalBeanParam.getRenewable() != null) {
			downloadQueue.setRenewable(renewalBeanParam.getRenewable() ? 1: 0);
		}
		if(renewalBeanParam.getDayLifecycle() != null){
			downloadQueue.setRenewalDayLifecycle(renewalBeanParam.getDayLifecycle());
		}else{
			downloadQueue.setRenewalDayLifecycle(contentService.getDayLifecycle());
		}
		if(renewalBeanParam.getExpiryDate() != null){
			downloadQueue.setExpiryDate(
					DateConverter.convertStringToDateWithDateFormat(renewalBeanParam.getExpiryDate())); 
		} 
		if(downloadedContentBeanParam.getChannelId() != null){
			downloadQueue.setChannelId(downloadedContentBeanParam.getChannelId());
		}     		           		
		if(downloadedContentBeanParam.getGifterMsisdn() != null && downloadedContentBeanParam.getGifterMsisdn() != 0){
			downloadQueue.setGifterMsisdn(downloadedContentBeanParam.getGifterMsisdn());
		}
		if(downloadedContentBeanParam.getCopySourceMsisdn() != null && downloadedContentBeanParam.getCopySourceMsisdn() != 0){
			downloadQueue.setReserved2("" + downloadedContentBeanParam.getCopySourceMsisdn());
		}
		
		int queueId = this.downloadQueueMapper.insert(downloadQueue);
		if(queueId < 0){
			logger.error("Failed to queue download with autoSubscribe request.");
			throw new NotSuccessDownloadException()
				.set(ApiException.Metadata.ENTITY_NAME, Content.class.getSimpleName())
				.set(ApiException.Metadata.ID, downloadedContentBeanParam.getContentId());
		}
		return queueId;
	}


	private long checkFocEligibility(String referenceId, long msisdn,
			DownloadedContentBeanParam downloadedContentBeanParam, Service service, Content content,
			ContentService contentService) throws Exception {
		// TODO check free download eligibility 
		long selectedCampaignId = -1;
		if(downloadedContentBeanParam.getCharged() && contentService.getDownloadPrice().getValue() == 0){               	
			logger.info("Download price is zero with charge flag on, is Promotional download. Checking eligibility");
			
			List<Long> matchedCampaignsList = this.validateAndRetrieveMatchedCampaigns(referenceId, msisdn, downloadedContentBeanParam.getContentId(), service.getId(), downloadedContentBeanParam.getIsRetriggerAfterAutoSub());
			
			Assert.notEmpty(matchedCampaignsList, "matchedCampaignsList must not be empty after validation pass.");
			
			if(downloadedContentBeanParam.getCampaignId() != -1){
				if(matchedCampaignsList.contains(downloadedContentBeanParam.getCampaignId())){
					selectedCampaignId = downloadedContentBeanParam.getCampaignId();
				}else{
					logger.info("User not eligible for promotion, msisdn = {}, contentId = {}, campaignId = {}", msisdn, content.getId(), downloadedContentBeanParam.getCampaignId());
					
					throw new NotEligibleException().set(ApiException.Metadata.ID, content.getId());
				}
			}else{
				// take the first matched as selected
				selectedCampaignId = matchedCampaignsList.get(0);
			}
		}
		return selectedCampaignId;
	}

    @PUT
    @Consumes(MediaType.APPLICATION_FORM_URLENCODED_VALUE)
    @Path("/{downloadedContentId}/validate")
    public ApiResponse<Boolean> validateUpdateByService(
            @ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.SERVICE_CODE) String serviceCode,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.MSISDN) long msisdn,
            @ApiParam(required = true)
            @PathParam("downloadedContentId") long downloadedContentId,
            @ApiParam(required = false)
            @FormParam("renewalPriceId") Long renewalPriceId,
            @BeanParam RenewalBeanParam renewalBeanParam
    ) throws Exception {

        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        "serviceCode="+serviceCode,
                        "msisdn="+msisdn,
                        "downloadedContentId="+downloadedContentId,
                        "renewalPriceId="+renewalPriceId,
                        renewalBeanParam.toString()
                ), ',')
        );

        ApiResponse<Boolean> response = new ApiResponse<>();
        response.setData(true);

        Service service = MusicSuiteConstants.SERVICE_MAP.get(serviceCode);

        DownloadedContent downloadedContent = downloadedContentMapper.getByProfileMsisdnAndId(msisdn, downloadedContentId);

        if(downloadedContent == null){
            throw new IdNotExistedException()
                    .set(ApiException.Metadata.ENTITY_NAME, DownloadedContent.class.getSimpleName())
                    .set(ApiException.Metadata.ID, downloadedContentId);
        }

        if(downloadedContent.getServiceId() != service.getId()){
            throw new UnrelatedServiceException()
                    .set(ApiException.Metadata.ENTITY_NAME, DownloadedContent.class.getSimpleName())
                    .set(ApiException.Metadata.ID, downloadedContentId)
                    .set(ApiException.Metadata.CODE, service.getCode());
        }

        if(downloadedContent.getBundle().getId() != null){
            throw new DownloadedContentRelatedBundleException()
                    .set(ApiException.Metadata.ID, downloadedContentId);
        }
        
        if(downloadedContent.getErrorCode() == null){
            throw new ChargingCallbackDownloadNotYetReceivedException()
                    .set(ApiException.Metadata.ENTITY_NAME, DownloadedContent.class.getSimpleName())
                    .set(ApiException.Metadata.ID, downloadedContentId);
        }

        if(downloadedContent.getErrorCode() != ErrorCode.SUCCESS.getValue()){
            throw new NotSuccessDownloadException()
                    .set(ApiException.Metadata.ENTITY_NAME, DownloadedContent.class.getSimpleName())
                    .set(ApiException.Metadata.ID, downloadedContentId);
        }

        if(renewalPriceId != null){

            Price renewalPrice = priceMapper.getById(renewalPriceId);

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

        if(renewalBeanParam.getExpiryDate() != null){

            Date expiryDate = DateConverter.convertStringToDateWithDateFormat(renewalBeanParam.getExpiryDate());

           
            if(!DateRangeValidator.isValidDateRange(new Date(), expiryDate)){
                throw new DateAlreadyPassedException()
                        .set(ApiException.Metadata.DATE, expiryDate);
            }

        }

        logger.info("Return from method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                response.toString());

        return response;

    }

    @PUT
    @Consumes(MediaType.APPLICATION_FORM_URLENCODED_VALUE)
    @Path("/{downloadedContentId}")
    public ApiResponse<Boolean> updateByService(
            @ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.SERVICE_CODE) String serviceCode,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.MSISDN) long msisdn,
            @ApiParam(required = true)
            @PathParam("downloadedContentId") long downloadedContentId,
            @ApiParam(required = false)
            @FormParam("renewalPriceId") Long renewalPriceId,
            @BeanParam RenewalBeanParam renewalBeanParam
    ) throws Exception {

        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        "serviceCode="+serviceCode,
                        "msisdn="+msisdn,
                        "downloadedContentId="+downloadedContentId,
                        "renewalPriceId="+renewalPriceId,
                        renewalBeanParam.toString()
                ), ',')
        );

        ApiResponse<Boolean> response = new ApiResponse<>();
        response.setData(this.validateUpdateByService(referenceId, serviceCode, msisdn, downloadedContentId, renewalPriceId, renewalBeanParam).getData());

        if(response.getData() == true){

            DownloadedContent downloadedContent = downloadedContentMapper.getByProfileMsisdnAndId(msisdn, downloadedContentId);

            if(renewalPriceId != null){
                downloadedContent.getRenewalPrice().setId(renewalPriceId);
            }

            if(renewalBeanParam.getRenewable() != null){
                downloadedContent.setRenewable(renewalBeanParam.getRenewable());
            }

            downloadedContent.setDayLifecycle(renewalBeanParam.getDayLifecycle());
            downloadedContent.setExpiryDate(DateConverter.convertStringToDateWithDateFormat(renewalBeanParam.getExpiryDate()));

            logger.info("Updating downloaded content: {}",downloadedContent);

            int updated = downloadedContentMapper.update(downloadedContent);

            response.setData(updated > 0);

        }

        logger.info("Return from method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                response.toString());

        return response;

    }

    @PUT
    @Consumes(MediaType.APPLICATION_FORM_URLENCODED_VALUE)
    @Path("/{downloadedContentId}/callback")
    public ApiResponse<Boolean> callbackByService(
            @ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.SERVICE_CODE) String serviceCode,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.MSISDN) long msisdn,
            @ApiParam(required = true)
            @PathParam("downloadedContentId") long downloadedContentId,
            @ApiParam(required = true)
            @FormParam("transactionId") String transactionId,
            @ApiParam(required = false, value="Campaign ID (for logging purpose only)")
            @FormParam("campaignId") @DefaultValue(value="-1") Long campaignId, 
            @BeanParam ErrorCodeBeanParam errorCodeBeanParam
    ) throws Exception {

        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        "serviceCode="+serviceCode,
                        "msisdn="+msisdn,
                        "downloadedContentId="+downloadedContentId,
                        "transactionId="+transactionId,
                        "campaignId=" + campaignId,
                        errorCodeBeanParam.toString()
                ), ',')
        );
        
        UserTransactionAudit audit = UserTransactionAuditHelper.init(msisdn, ActionCode.DOWNLOAD_CONTENT,"" + downloadedContentId);
        audit.setServiceId(MusicSuiteConstants.SERVICE_MAP.get(serviceCode).getId());
        audit.setTransactionId(transactionId);
        audit.setCampaignId("" + campaignId);
        httpServletRequest.setAttribute(MusicSuiteConstants.ATTR_AUDIT, audit);
        
        JsonRequest request = JsonRequestHelper.init(referenceId, msisdn, ActionCode.DOWNLOAD_CONTENT);
        request.params().getServiceParams().put("campaignId", campaignId);
        httpServletRequest.setAttribute(MusicSuiteConstants.ATTR_EVENT, request);
        
        int channelId = MusicSuiteConstants.DEFAULT_CHANNEL.getId().intValue();
        ChargingQueue chargingQueue = chargingQueueMapper.getByProfileMsisdnAndTransactionId(msisdn, transactionId);
        if(chargingQueue != null) {
        	channelId = MusicSuiteConstants.CHANNEL_CODE_TO_ID_MAP.getOrDefault(chargingQueue.getChannel(), MusicSuiteConstants.DEFAULT_CHANNEL.getId()).intValue();
        	audit.setChannel(chargingQueue.getChannel());
        	audit.setSetAsDefault(chargingQueue.getReserved1());
        	
            int mappedUpsChannelId = UpsMappingHelper.getByChannelCode(chargingQueue.getChannel());
            request.params().setChannel(mappedUpsChannelId);
            request.params().getServiceParams().put("setAsDefault",  chargingQueue.getReserved1());
            request.params().getServiceParams().put("isOriginalPrice",  chargingQueue.getReserved5());            
            request.params().setLanguage(chargingQueue.getReserved3() != null ? 
            		Integer.parseInt(chargingQueue.getReserved3()) : null);
            
            msisdn = chargingQueue.getReserved4() != null ? 
            		profileMapper.getById(Long.parseLong(chargingQueue.getReserved4())).getMsisdn() : msisdn;
            request.getHeader().setMsid(""+msisdn);
            		
            audit.setProfileMsisdn(msisdn);
            audit.setOriginalPrice(Boolean.parseBoolean(chargingQueue.getReserved5()));
            
            if(chargingQueue.getReserved2() != null){
            	audit.setDurationInDay(Integer.parseInt(chargingQueue.getReserved2()));
            	request.params().getServiceParams().put("downloadDayLifecycle",  chargingQueue.getReserved2());
                request.params().getServiceParams().put("serviceParams7", chargingQueue.getReserved2());
            }            
            
        }

        ApiResponse<Boolean> response = new ApiResponse<>();
        response.setData(false);

        Service service = MusicSuiteConstants.SERVICE_MAP.get(serviceCode);

        DownloadedContent selected = downloadedContentMapper.getByTransactionId(transactionId);

        if(selected != null && selected.getServiceId() == service.getId()
                && selected.getBundle().getId() == null
                && selected.getErrorCode() == null){
        	
        	if(selected.getGifterMsisdn() != null) {
        		// Override action code for gift insertion
        		audit.setActionCode(ActionCode.GIFT_INSERTION.getCode());
        		audit.setGifteeMsisdn(selected.getProfileMsisdn());
        		request.params().getServiceParams().put("gifteeMsisdn", selected.getProfileMsisdn());
        		request = JsonRequestHelper.changeActionCode(ActionCode.GIFT_INSERTION, request);
        	}

            if(errorCodeBeanParam.getErrorCode() != null){
            	
            	Content auditContent = contentMapper.getById(selected.getContentId());
            	
            	GlobalSchedule globalSchedule = this.globalScheduleMapper.getGlobalScheduleByContentId(selected.getContentId());
                boolean isGlobalSchedule = (globalSchedule != null);
            	
                audit.setActionItemId("" + auditContent.getId());
                audit.setActionItemName(auditContent.getName());
                audit.setCpId(auditContent.getContentProviderId());
                audit.setMusicLabelId(auditContent.getRecordLabelId());
                audit.setArtistName(auditContent.getArtistList().stream().map(Artist::getName).collect(Collectors.joining(",")));
                audit.setCampaignId("" + campaignId);
                audit.setServicePackageId(selected.getServicePackageId());
                Price downloadPrice = priceMapper.getById(selected.getDownloadPrice().getId());
                Price renewalPrice = priceMapper.getById(selected.getRenewalPrice().getId());
            	audit.setPriceId(downloadPrice.getId().intValue());
                audit.setPriceAmount(downloadPrice.getValue());
                
                request.params().setServiceParam("" + auditContent.getId());
                request.params().setServiceParam2(auditContent.getName());
                request.params().setServiceParam3(DateConverter.convertDateToStringWithUpsDateTimeFormat(selected.getExpiryDate()));
                request.params().setServiceParam4("" + downloadPrice.getValue());
                request.params().setServiceParam5("" + renewalPrice.getValue());
            	request.params().getServiceParams().put("campaignId", campaignId);
            	request.params().getServiceParams().put("setAsDefault", chargingQueue.getReserved1());
            	
            	List<Translation> translationList = auditContent.getTranslationList();
            	for (Translation translation : translationList) {
            		if(translation.getName() != null){
            		request.params().getServiceParams().put(
            				"contentName-" + translation.getLanguage().getLanguageCode(), translation.getName());
				
            		}
            	}
                
            	if(isGlobalSchedule){
            		logger.info("This content is linked to globalSchedule: {}", globalSchedule);
            		
            		audit.setActionItemId("" + globalSchedule.getId());
            		audit.setActionItemName("" + globalSchedule.getName());
            		audit.setContentId("" + auditContent.getId());
            		audit.setGlobalScheduleId(globalSchedule.getId());
            		
            		request.params().getServiceParams().put("globalScheduleId", globalSchedule.getId());
            		request.params().getServiceParams().put("globalScheduleName", globalSchedule.getName());       		
            	}
            	
            	if(selected.getRemark1() != null) {
                	audit.setCopySourceMsisdn(Long.parseLong(selected.getRemark1()));
                	request.params().getServiceParams().put("copySourceMsisdn", selected.getRemark1());
                }
            	
                selected.setErrorCode(errorCodeBeanParam.getErrorCode());
                selected.setErrorDescription(errorCodeBeanParam.getErrorDescription());

                logger.info("Callback update downloaded content: {}", selected);

                int updated = downloadedContentMapper.callbackUpdate(selected);

                if(updated > 0){

                    if(selected.getErrorCode() != null
                            && selected.getErrorCode() == ErrorCode.SUCCESS.getValue()){

                        logger.info("Activating downloaded content: {}", selected);
                        request.params().getServiceParams().put("finalStepdown", true);

                        updated = downloadedContentMapper.activate(selected);

                        if(updated > 0){

                            Collection collection = new Collection();
                            collection.setProfileMsisdn(selected.getProfileMsisdn());
                            collection.setDownloadedContent(selected);
                            collection.setServiceId(MusicSuiteConstants.SERVICE_MAP.get(serviceCode).getId());
                            collection.setServicePackageId(selected.getServicePackageId());
                            collection.setEnabled(true);
                            collection.setCopyAllowed(service.isCopyAllowed());

                            logger.info("Inserting collection: {}", collection);

                            updated = collectionMapper.insert(collection);
                            
                            if(updated > 0){
                            	this.collectionMonitoringLogger.info("DOWNLOAD, {}, {}, {}", 
                            			selected.getProfileMsisdn(), selected.getContentId(), selected.getServicePackageId());
                            	contentMapper.updateDownloadCounter(collection.getDownloadedContent().getContentId());
                            	
                            	if("true".equalsIgnoreCase(chargingQueue.getReserved1())){
        		            		logger.info("Setting downloaded content as default. Collection ID = {}", collection.getId());
        		            		
        		            		ProfileExtension profileExtension = this.profileExtensionMapper.getByProfileMsisdnAndServiceId(
        		            				selected.getProfileMsisdn(), service.getId());
        		            		
        		            		Assert.notNull(profileExtension, "MSISDN must already be a subscriber at this stage");
        		            		
        		            		profileExtension.setDefaultCollection(collection);
        		            		
        		            		int profileUpdated = this.profileExtensionMapper.update(profileExtension);
        		            		
        		            		logger.info("Collection set as default ? {}", (profileUpdated > 0));
        		            	}
                            }

                        }

                    } else {
                    	ResponseProperties responseProperties = ResponseCodeMapper.retrieveByErrorCode(errorCodeBeanParam.getErrorCode());
                    	response.setCode(responseProperties.getCode());
                    	response.setMessage(responseProperties.getMsg());
                    	
                    	if(selected.getErrorCode() == ErrorCode.CHARGING_LOW_BALANCE.getValue()) {     
                    		
                    		downloadedContentServices.processStepdownDownloadCallback(referenceId, selected,
                    				selected.getGifterMsisdn() != null ? ActionCode.GIFT_INSERTION : ActionCode.DOWNLOAD_CONTENT,
                    				channelId, chargingQueue, audit, request);
                    	}
                    	
                    	// KEEP_CHARGE_FAILED_CONTENT_AND_BUNDLE flow shall exclude gift
                    	if(MusicSuiteConstants.getValueBool("KEEP_CHARGE_FAILED_CONTENT_AND_BUNDLE") && selected.getGifterMsisdn() == null){
                    		logger.info("KEEP_CHARGE_FAILED_CONTENT_AND_BUNDLE is true, and is not a gifting content, flagging content as suspended and expired today");
                    		
                    		Calendar reminder = Calendar.getInstance();
                    		reminder.setTime(new Date());
                    		reminder.add(Calendar.DATE, -1);
                    		
                    		selected.setActivationStatus(ActivationStatus.SUSPENDED);
                    		selected.setExpiryDate(new Date());
                    		selected.setReminderDate(reminder.getTime());
                    		
                    		updated = downloadedContentMapper.update(selected);
                    		
                    		downloadedContentMapper.suspend(selected);
                    	
                    		logger.info("Downloaded content updated: {} : {}", downloadedContentId, (updated > 0));
                    		
                    		Collection collection = new Collection();
                            collection.setProfileMsisdn(msisdn);
                            collection.setDownloadedContent(selected);
                            collection.setServiceId(MusicSuiteConstants.SERVICE_MAP.get(serviceCode).getId());
                            collection.setServicePackageId(selected.getServicePackageId());
                            collection.setEnabled(true);
                            collection.setCopyAllowed(service.isCopyAllowed());

                            logger.info("Inserting collection: {}", collection);

                            updated = collectionMapper.insert(collection);
                    		
                    		request.params().getServiceParams().put("keepChargedFailedContent", true);
                    	}else{
                    		logger.info("Deleting downloaded content: {}", selected);

                            updated = downloadedContentMapper.deleteByProfileMsisdnAndId(selected.getProfileMsisdn(), downloadedContentId);
                            
                            logger.info("Downloaded content deleted: {} : {}", downloadedContentId, (updated > 0));
                    	}                   	
                    	
                    }

                }

                response.setData(updated > 0);
            }

        }
        UserTransactionAuditHelper.setResult(audit, response);
        JsonRequestHelper.setResult(request, response);
        
        if(selected.getGifterMsisdn() != null) {
    		// Manual log audit for previous gift insert event
        	this.commonServices.manualInsertAuditAndSendJson(httpServletRequest);
        	
        	//Override msisdn and action code for receive gift
        	audit.setProfileMsisdn(selected.getProfileMsisdn());
        	audit.setActionCode(ActionCode.RECEIVE_GIFT.getCode());
        	audit.setGifterMsisdn(selected.getGifterMsisdn());
        	request.getHeader().setMsid("" + selected.getProfileMsisdn());
        	request = JsonRequestHelper.changeActionCode(ActionCode.RECEIVE_GIFT, request);
        	request.params().setServiceParam4("" +selected.getDownloadPriceValue());
        	request.params().getServiceParams().put("gifterMsisdn", msisdn);
        }

        logger.info("Return from method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                response.toString());

        return response;

    }

    @PUT
    @Path("/{downloadedContentId}/deactivate")
    public ApiResponse<Boolean> deactivateByService(
            @ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.SERVICE_CODE) String serviceCode,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.MSISDN) long msisdn,
            @ApiParam(required = true)
            @PathParam("downloadedContentId") long downloadedContentId
    ) throws Exception {

        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        "serviceCode="+serviceCode,
                        "msisdn="+msisdn,
                        "downloadedContentId="+downloadedContentId
                ), ',')
        );
        
        ApiResponse<Boolean> response = new ApiResponse<>();
        response.setData(false);
        
        // If download content already deactivated, no need repeatedly log audit & send SMS
        DownloadedContent selected = downloadedContentMapper.getByProfileMsisdnAndId(msisdn, downloadedContentId);
        if(selected.getActivationStatus().getValue() != 0) {
        	UserTransactionAudit audit = UserTransactionAuditHelper.init(msisdn, ActionCode.DEACTIVATE_CONTENT,"" + downloadedContentId);
            audit.setServiceId(MusicSuiteConstants.SERVICE_MAP.get(serviceCode).getId());
            
            httpServletRequest.setAttribute(MusicSuiteConstants.ATTR_AUDIT, audit);
            
            JsonRequest request = JsonRequestHelper.init(referenceId, msisdn, ActionCode.DEACTIVATE_CONTENT);
            httpServletRequest.setAttribute(MusicSuiteConstants.ATTR_EVENT, request);

            Service service = MusicSuiteConstants.SERVICE_MAP.get(serviceCode);

            if(selected != null && selected.getServiceId() == service.getId()
                    && selected.getBundle().getId() == null
                    && selected.getErrorCode() != null
                    && selected.getErrorCode() == ErrorCode.SUCCESS.getValue()){
            	
            	Content auditContent = contentMapper.getById(selected.getContentId());
            	
                audit.setActionItemId("" + auditContent.getId());
                audit.setActionItemName(auditContent.getName());
                audit.setCpId(auditContent.getContentProvider().getId().intValue());
                audit.setMusicLabelId(auditContent.getRecordLabel() == null ? -1 : auditContent.getRecordLabel().getId().intValue());
                audit.setServicePackageId(selected.getServicePackageId());
                audit.setRemark2(auditContent.getArtistList().stream().map(s -> s.getName()).collect(Collectors.joining(",")));
                
                request.params().setServiceParam("" + auditContent.getId());
                request.params().setServiceParam2(auditContent.getName());

                logger.info("Deactivating downloaded content: {}",selected);

                int updated = downloadedContentMapper.deactivate(selected);

                response.setData(updated > 0);

            }
            
            
            UserTransactionAuditHelper.setResult(audit, response);
            JsonRequestHelper.setResult(request, response);
	
        }
        
        logger.info("Return from method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                response.toString());

        return response;

    }

    @PUT
    @Path("/{downloadedContentId}/activate")
    public ApiResponse<Boolean> activateByService(
            @ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.SERVICE_CODE) String serviceCode,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.MSISDN) long msisdn,
            @ApiParam(required = true)
            @PathParam("downloadedContentId") long downloadedContentId
    ) throws Exception {

        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        "serviceCode="+serviceCode,
                        "msisdn="+msisdn,
                        "downloadedContentId="+downloadedContentId
                ), ',')
        );
        
        UserTransactionAudit audit = UserTransactionAuditHelper.init(msisdn, ActionCode.ACTIVATE_CONTENT,"" + downloadedContentId);
        audit.setServiceId(MusicSuiteConstants.SERVICE_MAP.get(serviceCode).getId());
        httpServletRequest.setAttribute(MusicSuiteConstants.ATTR_AUDIT, audit);
        
        JsonRequest request = JsonRequestHelper.init(referenceId, msisdn, ActionCode.ACTIVATE_CONTENT);
        httpServletRequest.setAttribute(MusicSuiteConstants.ATTR_EVENT, request);

        ApiResponse<Boolean> response = new ApiResponse<>();
        response.setData(false);

        Service service = MusicSuiteConstants.SERVICE_MAP.get(serviceCode);

        DownloadedContent selected = downloadedContentMapper.getByProfileMsisdnAndId(msisdn, downloadedContentId);

        if(selected != null && selected.getServiceId() == service.getId() 
                && selected.getBundle().getId() == null
                && selected.getErrorCode() != null && selected.getActivationStatus().getValue() != 1
                && selected.getErrorCode() == ErrorCode.SUCCESS.getValue()){
        	
        	Content auditContent = contentMapper.getById(selected.getContentId());
        	
            audit.setActionItemId("" + auditContent.getId());
            audit.setActionItemName(auditContent.getName());
            audit.setCpId(auditContent.getContentProvider().getId().intValue());
            audit.setMusicLabelId(auditContent.getRecordLabel() == null ? -1 : auditContent.getRecordLabel().getId().intValue());
            audit.setServicePackageId(selected.getServicePackageId());
            audit.setRemark2(auditContent.getArtistList().stream().map(s -> s.getName()).collect(Collectors.joining(",")));
            
            
            request.params().setServiceParam("" + auditContent.getId());
            request.params().setServiceParam2(auditContent.getName());

            logger.info("Activating downloaded content: {}",selected);

            int updated = downloadedContentMapper.activate(selected);

            response.setData(updated > 0);

        }

        UserTransactionAuditHelper.setResult(audit, response);
        JsonRequestHelper.setResult(request, response);

        logger.info("Return from method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                response.toString());

        return response;

    }

    @PUT
    @Path("/{downloadedContentId}/suspend")
    public ApiResponse<Boolean> suspendByService(
            @ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.SERVICE_CODE) String serviceCode,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.MSISDN) long msisdn,
            @ApiParam(required = true)
            @PathParam("downloadedContentId") long downloadedContentId
    ) throws Exception {

        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        "serviceCode="+serviceCode,
                        "msisdn="+msisdn,
                        "downloadedContentId="+downloadedContentId
                ), ',')
        );

        UserTransactionAudit audit = UserTransactionAuditHelper.init(msisdn, ActionCode.DEACTIVATE_CONTENT,"" + downloadedContentId);
        httpServletRequest.setAttribute(MusicSuiteConstants.ATTR_AUDIT, audit);
        
        ApiResponse<Boolean> response = new ApiResponse<>();
        response.setData(false);

        Service service = MusicSuiteConstants.SERVICE_MAP.get(serviceCode);
        audit.setServiceId(service.getId());

        DownloadedContent selected = downloadedContentMapper.getByProfileMsisdnAndId(msisdn, downloadedContentId);

        if(selected != null && selected.getServiceId() == service.getId()
                && selected.getBundle().getId() == null
                && selected.getErrorCode() != null && selected.getActivationStatus().getValue() != 2
                && selected.getErrorCode() == ErrorCode.SUCCESS.getValue()){
        	
        	Content auditContent = contentMapper.getById(selected.getContentId());
            audit.setActionItemId("" + auditContent.getId());
            audit.setActionItemName(auditContent.getName());
            audit.setCpId(auditContent.getContentProvider().getId().intValue());
            audit.setMusicLabelId(auditContent.getRecordLabel() == null ? -1 : auditContent.getRecordLabel().getId().intValue());
            audit.setServicePackageId(selected.getServicePackageId());     
            audit.setRemark2(auditContent.getArtistList().stream().map(s -> s.getName()).collect(Collectors.joining(",")));

            logger.info("Suspending downloaded content: {}",selected);

            int updated = downloadedContentMapper.suspend(selected);
            
            JsonRequest request = JsonRequestHelper.init(referenceId, msisdn, ActionCode.DEACTIVATE_CONTENT);
            httpServletRequest.setAttribute(MusicSuiteConstants.ATTR_EVENT, request);
            request.params().setServiceParam("" + auditContent.getId());
            request.params().setServiceParam2(auditContent.getName());
            request.params().setServiceParam3(DateConverter.convertDateToStringWithUpsDateTimeFormat(selected.getExpiryDate()));
            request.params().setServiceParam4("" + selected.getDownloadPriceValue());
            request.params().setServiceParam5("" + selected.getRenewalPrice().getValue());
        	request.params().getServiceParams().put("serviceParams7", selected.getDayLifecycle() != null ? selected.getDayLifecycle() : "");
        	JsonRequestHelper.setResult(request, response);            

            response.setData(updated > 0);
        }

        UserTransactionAuditHelper.setResult(audit, response);

        logger.info("Return from method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                response.toString());

        return response;

    }

    private boolean validateInsertRenewalByService(
    		String serviceCode, long msisdn, long downloadedContentId, Integer channelId,
    		DownloadedContent downloadedContent, Content content ) throws Exception {

        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        "serviceCode="+serviceCode,
                        "msisdn="+msisdn,
                        "downloadedContentId="+downloadedContentId,
                        "channelId="+channelId,
                        "downloadedContent="+downloadedContent
                ), ',')
        );

        boolean response = true;

        Service service = MusicSuiteConstants.SERVICE_MAP.get(serviceCode);
        
        int matchedCount = chargingQueueMapper.getCountByProfileMsisdnActionCodeAndDownloadedId(msisdn, 
        		ActionCode.RENEW_CONTENT.getCode(), downloadedContentId, null);       
        if(matchedCount > 0) {
            throw new ChargingCallbackDownloadNotYetReceivedException()
            		.set(ApiException.Metadata.ENTITY_NAME, DownloadedContent.class.getSimpleName())
            		.set(ApiException.Metadata.ID, downloadedContentId);
        }

        if(downloadedContent == null){
            throw new IdNotExistedException()
                    .set(ApiException.Metadata.ENTITY_NAME, DownloadedContent.class.getSimpleName())
                    .set(ApiException.Metadata.ID, downloadedContentId);
        }
        
        if(this.downloadedContentRenewalMapper.getCountByDownloadedContentIdAndNullErrorCode(downloadedContent.getId()) > 0){
        	throw new ChargingCallbackRenewalNotYetReceivedException()
            .set(ApiException.Metadata.ENTITY_NAME, DownloadedContent.class.getSimpleName())
            .set(ApiException.Metadata.ID, downloadedContentId);
        }

        if(!downloadedContent.isRenewable() || downloadedContent.getDayLifecycle() == null
                || downloadedContent.getExpiryDate() == null){
            throw new NotRenewableException()
                    .set(ApiException.Metadata.ENTITY_NAME, DownloadedContent.class.getSimpleName())
                    .set(ApiException.Metadata.ID, downloadedContentId);
        }

        if(downloadedContent.getServiceId() != service.getId()){
            throw new UnrelatedServiceException()
                    .set(ApiException.Metadata.ENTITY_NAME, DownloadedContent.class.getSimpleName())
                    .set(ApiException.Metadata.ID, downloadedContentId)
                    .set(ApiException.Metadata.CODE, service.getCode());
        }

        if(downloadedContent.getBundle().getId() != null){
            throw new DownloadedContentRelatedBundleException()
                    .set(ApiException.Metadata.ID, downloadedContentId);
        }
        
        if(downloadedContent.getExpiryDate().after(new Date())) {
        	throw new DateRangeInvalidException()
	        	.set(ApiException.Metadata.START_DATE, downloadedContent.getExpiryDate())
	            .set(ApiException.Metadata.END_DATE, new Date());
        }

        if(content == null){
            throw new IdNotExistedException()
                    .set(ApiException.Metadata.ENTITY_NAME, Content.class.getSimpleName())
                    .set(ApiException.Metadata.ID, downloadedContent.getContent().getId());
        }

        if(content.getApprovalStatus() != Content.ApprovalStatus.APPROVED){
            throw new NotApprovedException()
                    .set(ApiException.Metadata.ENTITY_NAME, Content.class.getSimpleName())
                    .set(ApiException.Metadata.ID, downloadedContent.getContent().getId());
        }

        if(channelId != null){

            Channel channel = channelMapper.getByIdWithCache(channelId);

            if(channel == null){
                throw new IdNotExistedException()
                        .set(ApiException.Metadata.ENTITY_NAME, Channel.class.getSimpleName())
                        .set(ApiException.Metadata.ID, channelId);
            }
            else {

                if(!channel.isEnabled()){
                    throw new IdDisabledException()
                            .set(ApiException.Metadata.ENTITY_NAME, Channel.class.getSimpleName())
                            .set(ApiException.Metadata.ID, channelId);
                }

            }

        }

        logger.info("Return from method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(), response);

        return response;

    }


    @POST
    @Consumes(MediaType.APPLICATION_FORM_URLENCODED_VALUE)
    @Path("/{downloadedContentId}/renewal")
    public ApiResponse<Boolean> insertRenewalByService(
            @ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.SERVICE_CODE) String serviceCode,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.MSISDN) long msisdn,
            @ApiParam(required = true)
            @PathParam("downloadedContentId") long downloadedContentId,
            @ApiParam(required = false)
            @FormParam("channelId") Integer channelId,
            @BeanParam ErrorCodeBeanParam errorCodeBeanParam,
            @BeanParam StepdownInfoBeanParam stepdownInfoBeanParam
    ) throws Exception {

        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        "serviceCode="+serviceCode,
                        "msisdn="+msisdn,
                        "downloadedContentId="+downloadedContentId,
                        "channelId="+channelId,
                        errorCodeBeanParam.toString(),
                        stepdownInfoBeanParam.toString()
                ), ',')
        );
        
        UserTransactionAudit audit = UserTransactionAuditHelper.init(msisdn, ActionCode.RENEW_CONTENT_ATTEMPT,"" + downloadedContentId);
        audit.setServiceId(MusicSuiteConstants.SERVICE_MAP.get(serviceCode).getId());
        httpServletRequest.setAttribute(MusicSuiteConstants.ATTR_AUDIT, audit);
        
        JsonRequest request = JsonRequestHelper.init(referenceId, msisdn, ActionCode.RENEW_CONTENT_ATTEMPT);
        request.params().setChannel(UpsMappingHelper.getByChannelId(channelId));
        httpServletRequest.setAttribute(MusicSuiteConstants.ATTR_EVENT, request);
        
        DownloadedContent downloadedContent = downloadedContentMapper.getByProfileMsisdnAndId(msisdn, downloadedContentId);
        
        boolean isOriginalPrice = true;
        
        Content auditContent = null;
        if(downloadedContent != null) {
        	auditContent = contentMapper.getById(downloadedContent.getContentId());
        	downloadedContentServices.setAuditAndJsonByContent(downloadedContent, audit, request, auditContent);
        	
        	isOriginalPrice = downloadedContentServices.processStepdownRenewAttempt(referenceId, downloadedContent,
        			stepdownInfoBeanParam, audit, request);
        	
        	audit.setOriginalPrice(false);
        	request.params().getServiceParams().put("isOriginalPrice", false);
        }
        
        boolean isGlobalSchedule = downloadedContentServices.checkIfGlobalSchedule(downloadedContent, audit, request);
        

        ApiResponse<Boolean> response = new ApiResponse<>();

        boolean validatedOk = this.validateInsertRenewalByService(
        		serviceCode, msisdn, downloadedContentId, channelId, downloadedContent, auditContent); 
        response.setData(validatedOk);
            
        Channel channel = MusicSuiteConstants.DEFAULT_CHANNEL;
        if(channelId != null){
            channel = channelMapper.getById(channelId);
            audit.setChannel(channel.getCode());
        }
        
        Renewal downloadedContentRenewal = downloadedContentServices
        		.insertRenewalByDownloadedContent(errorCodeBeanParam, downloadedContent, channel, audit, request);
        
        if(downloadedContentRenewal.getErrorCode() != null
                && downloadedContentRenewal.getErrorCode() == ErrorCode.SUCCESS.getValue()) {
            downloadedContentServices.updateDownloadedContentReminderAndExpiryDate(downloadedContent, request);
        }
        
        if (Objects.equals(downloadedContentRenewal.getErrorCode(), ErrorCode.SUCCESS.getValue())){
        	
        	audit.setPriceId(downloadedContent.getRenewalPrice().getId().intValue());
        	audit.setPriceAmount(downloadedContent.getRenewalPrice().getValue());
        	
        	UserTransactionAuditHelper.setResult(audit, response);
            JsonRequestHelper.setResult(request, response);
            this.commonServices.manualInsertAuditAndSendJson(httpServletRequest);

            response.setData(this.activateByService(referenceId, serviceCode, msisdn, downloadedContentId).getData());
        }
        else if(Objects.equals(downloadedContentRenewal.getErrorCode(), ErrorCode.CHARGING_INVALID_USER_STATUS.getValue())){
        	
        	ResponseProperties responseProperties = ResponseCodeMapper.retrieveByErrorCode(errorCodeBeanParam.getErrorCode());
//            	request.params().getEventResult().setResultCode(""+errorCodeBeanParam.getErrorCode());
        	
        	response.setCode(responseProperties.getCode());
        	response.setMessage(responseProperties.getMsg());
        	
        	UserTransactionAuditHelper.setResult(audit, response);
        	JsonRequestHelper.setResult(request, response);
        	this.commonServices.manualInsertAuditAndSendJson(httpServletRequest);
            
            response.setData(this.deactivateByService(referenceId, serviceCode, msisdn, downloadedContentId).getData());
        } 
        else {
        	Renewal lastRenewal = this.downloadedContentRenewalMapper.getLatestByDownloadedContentId(downloadedContentId);

            ChargingQueue chargingQueue = new ChargingQueue();
            chargingQueue.setProfileMsisdn(msisdn);
            chargingQueue.setTransactionId(lastRenewal.getTransactionId());
            Price price = priceMapper.getById(lastRenewal.getRenewalPrice().getId());
            chargingQueue.setExternalBillId(price.getExternalId());
            chargingQueue.setActionCode(UpsMappingHelper.mapActionCode( ActionCode.RENEW_CONTENT.getCode()));
            chargingQueue.setDownloadedContentId(downloadedContent.getId());
            chargingQueue.setRenewalId(lastRenewal.getId());
            chargingQueue.setPriceId(lastRenewal.getRenewalPrice().getId());
            chargingQueue.setPriceDescription(lastRenewal.getRenewalPriceDescription());
            chargingQueue.setPriceValue(lastRenewal.getRenewalPriceValue());
            chargingQueue.setChannel(MusicSuiteConstants.CHANNEL_ID_TO_CODE_MAP.get((long)channelId));
            chargingQueue.setReserved2("" + audit.getDurationInDay()); // ensure attempt and callback audit use the same duration
            chargingQueue.setReserved3("" + isOriginalPrice);

            logger.info("Inserting charging queue: {}", chargingQueue);
            chargingQueueMapper.insert(chargingQueue);
            Profile profile = this.profileMapper.getByMsisdn(msisdn);
        	
        	auditContent = contentMapper.getById(downloadedContent.getContentId());
        	ChargingHelper chargingHelperObj = new ChargingHelper.Builder(referenceId)
            		.withRequestId(chargingQueue.getTransactionId())
            		.withMsisdn(msisdn)
            		.withActionCode(UpsMappingHelper.mapActionCode(ActionCode.RENEW_CONTENT.getCode()))
            		.withPriceValue(downloadedContentRenewal.getRenewalPriceValue())
            		.withPriceDescription(downloadedContentRenewal.getRenewalPriceDescription())
            		.withBillId(chargingQueue.getExternalBillId())
            		.withItemId("" + downloadedContent.getContentId())
            		.withItemDesc(auditContent.getName())
            		.withAdditionalData1(auditContent.getRecordLabel() == null || auditContent.getRecordLabel().getName() == null 
            		? "NA" : auditContent.getRecordLabel().getName())
            		.withAdditionalData2(auditContent.getContentProvider().getCpCode() != null ? auditContent.getContentProvider().getCpCode() : null)
            		.withAdditionalData3("" + UpsMappingHelper.getByChannelId(channelId))
            		.withAdditionalData4("" + profile.getSubType())	
            		.withAdditionalData6("" + isGlobalSchedule)
            		.withAdditionalData7("" + isOriginalPrice)
            		.build();
        	
            boolean requestSent = ChargingHelper.forwardForCharging(chargingHelperObj);
            logger.info("Response from charging helper: {}", requestSent);

            if(requestSent){
                chargingQueueMapper.markAsSuccess(chargingQueue);
            }
            else {
                chargingQueueMapper.markAsFailed(chargingQueue);
            }
        } 
        
        UserTransactionAuditHelper.setResult(audit, response);
        JsonRequestHelper.setResult(request, response);
       
        logger.info("Return from method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                response.toString());

        return response;

    }

    public ApiResponse<Boolean> callbackRenewalByService(
            String referenceId, String serviceCode, long msisdn, long downloadedContentId, long renewalId, String transactionId,
            ErrorCodeBeanParam errorCodeBeanParam, ChargingQueue chargingQueue, 
            DownloadedContent downloadedContent, Content auditContent
    ) throws Exception {

        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        "serviceCode="+serviceCode,
                        "msisdn="+msisdn,
                        "downloadedContentId="+downloadedContentId,
                        "renewalId="+renewalId,
                        "transactionId="+transactionId,
                        errorCodeBeanParam.toString()
                ), ',')
        );

        UserTransactionAudit audit = UserTransactionAuditHelper.init(msisdn, ActionCode.RENEW_CONTENT,"" + downloadedContentId);
        audit.setServiceId(MusicSuiteConstants.SERVICE_MAP.get(serviceCode).getId());
        audit.setTransactionId(transactionId);
        httpServletRequest.setAttribute(MusicSuiteConstants.ATTR_AUDIT, audit);
        
        JsonRequest request = JsonRequestHelper.init(referenceId, msisdn, ActionCode.RENEW_CONTENT);
        httpServletRequest.setAttribute(MusicSuiteConstants.ATTR_EVENT, request);
        
        int channelId = MusicSuiteConstants.DEFAULT_CHANNEL.getId().intValue();
        if(chargingQueue != null) {
        	channelId = MusicSuiteConstants.CHANNEL_CODE_TO_ID_MAP.getOrDefault(chargingQueue.getChannel(), MusicSuiteConstants.DEFAULT_CHANNEL.getId()).intValue();
        	audit.setChannel(chargingQueue.getChannel());
        	audit.setOriginalPrice(Boolean.parseBoolean(chargingQueue.getReserved3()));
        	
            int mappedUpsChannelId = UpsMappingHelper.getByChannelCode(chargingQueue.getChannel());
            request.params().setChannel(mappedUpsChannelId);
            
            request.params().getServiceParams().put("isOriginalPrice", chargingQueue.getReserved3());
            
            if(chargingQueue.getReserved2() != null){
                audit.setDurationInDay(Integer.parseInt(chargingQueue.getReserved2()));
                request.params().getServiceParams().put("renewalDayLifeCycle", chargingQueue.getReserved2());
                request.params().getServiceParams().put("serviceParams7", chargingQueue.getReserved2());
            }
        }
        
        ApiResponse<Boolean> response = new ApiResponse<>();
        response.setData(false);

        Service service = MusicSuiteConstants.SERVICE_MAP.get(serviceCode);
        DownloadedContent selected = downloadedContentMapper.getByProfileMsisdnAndId(msisdn, downloadedContentId);
        
        int initialDayLifeCycle = selected.getDayLifecycle();

        if(selected != null && selected.getServiceId() == service.getId() &&
                selected.getBundle().getId() == null){
        	Price renewalPrice = null;
        	if(chargingQueue != null){
        		logger.info("chargingQueue not NULL, use priceId and duration from charging queue. priceId = {}, extendDuration: {}", 
        				chargingQueue.getPriceId(), chargingQueue.getReserved2());
        		
        		renewalPrice = priceMapper.getById(chargingQueue.getPriceId());
        		selected.setDayLifecycle(Integer.valueOf(chargingQueue.getReserved2()));
        	}else{
        		renewalPrice = priceMapper.getById(downloadedContent.getRenewalPrice().getId());
        	}
        	
        	audit.setActionItemId("" + auditContent.getId());
        	audit.setActionItemName(auditContent.getName());
        	audit.setCpId(auditContent.getContentProviderId());
        	audit.setMusicLabelId(auditContent.getRecordLabelId());
        	audit.setServicePackageId(downloadedContent.getServicePackageId());
        	audit.setArtistName(auditContent.getArtistList().stream().map(s -> s.getName()).collect(Collectors.joining(",")));
            audit.setInitialCampaignId("" + selected.getCampaignId());
        	Price downloadPrice = priceMapper.getById(downloadedContent.getDownloadPrice().getId());
        	audit.setPriceId(renewalPrice.getId().intValue());
            audit.setPriceAmount(renewalPrice.getValue());
            
            request.params().setServiceParam("" + auditContent.getId());
            request.params().setServiceParam2(auditContent.getName());
//            request.params().setServiceParam3(DateConverter.convertDateToUpsStringWithDateTimeFormat(selected.getExpiryDate()));
            request.params().setServiceParam4("" + downloadPrice.getValue());
            request.params().setServiceParam5("" + renewalPrice.getValue());
        	request.params().getServiceParams().put("initialCampaignId", selected.getCampaignId());
        	
        	List<Translation> translationList = auditContent.getTranslationList();
        	for (Translation translation : translationList) {
        		if(translation.getName() != null){
        		request.params().getServiceParams().put(
        				"contentName-" + translation.getLanguage().getLanguageCode(), translation.getName());
			
        		}
        	}
        	
            if(selected.getGlobalScheduleId() > 0){
            	GlobalSchedule globalSchedule = this.globalScheduleMapper.getGlobalScheduleById(selected.getGlobalScheduleId());
            	
            	if(globalSchedule != null){
            		logger.info("This content is linked to globalSchedule: {}", globalSchedule);
            		
            		audit.setActionItemId("" + globalSchedule.getId());
            		audit.setActionItemName("" + globalSchedule.getName());
            		audit.setContentId("" + auditContent.getId());
            		audit.setGlobalScheduleId(globalSchedule.getId());
            		
            		request.params().getServiceParams().put("globalScheduleId", globalSchedule.getId());
            		request.params().getServiceParams().put("globalScheduleName", globalSchedule.getName());       		

            	}
            }        	

        	
            Renewal renewal = this.downloadedContentRenewalMapper.getLatestByDownloadedContentIdAndId(
            		downloadedContent.getId(), renewalId);
            if(renewal != null){
            	
                if(renewal.getErrorCode() == null){
                    if(errorCodeBeanParam.getErrorCode() != null){
                    	
                        renewal.setErrorCode(errorCodeBeanParam.getErrorCode());
                        renewal.setErrorDescription(errorCodeBeanParam.getErrorDescription());
                        logger.info("Callback update downloaded content renewal: {}", renewal);
                        
                        int updated = downloadedContentRenewalMapper.callbackUpdate(renewal);
                        if(updated > 0){
                        	
                            if(renewal.getErrorCode() != null
                                    && renewal.getErrorCode() == ErrorCode.SUCCESS.getValue()){
                            	
                                Calendar calendar = Calendar.getInstance();
                                if(downloadedContent.getExpiryDate().after(new Date())) {
                                	// future expiry day but charge again then extend regardless status
                                	calendar.setTime(downloadedContent.getExpiryDate());
                                	calendar.add(Calendar.DATE, downloadedContent.getDayLifecycle());
                                }
                                else if(downloadedContent.getActivationStatus().getValue() == 1){
                                	// active then extend and add one day to match UPS
                                	calendar.setTime(downloadedContent.getExpiryDate());
                                	calendar.add(Calendar.DATE, downloadedContent.getDayLifecycle() + 1); 
                                }
                                else {
                                	// other activationStatus then extend from current date
                                	calendar.setTime(new Date());
                                	calendar.add(Calendar.DATE, downloadedContent.getDayLifecycle());
                                }
                                
                                downloadedContent.setExpiryDate(calendar.getTime());
                                request.params().setServiceParam3(DateConverter.convertDateToStringWithUpsDateTimeFormat(calendar.getTime()));
                                
                                ServicePackageExtension servicePackageExtension = 
                        				this.servicePackageMapper.getServicePackageExtensionByServicePackageIdAndProperty(
                        						downloadedContent.getServicePackageId(), "rbt.reminder.offset.day");
                        		if(servicePackageExtension != null && downloadedContent.getReminderDate() != null){
                        			
                        			// Minus date
                                    calendar.add(Calendar.DATE, -Integer.parseInt(servicePackageExtension.getValue1()));
                                    Date reminderDate = calendar.getTime();
                                    downloadedContent.setReminderDate(reminderDate);
                        		}
                                logger.info("Updating downloaded content: {}",downloadedContent);

                                // restore initial daylife cycle so next renewal restart from initial setting without stepdown
                                downloadedContent.setDayLifecycle(initialDayLifeCycle);
                                
                                updated = downloadedContentMapper.update(downloadedContent);
                            }
                        }

                        response.setData(updated > 0);
                        if(Objects.equals(renewal.getErrorCode(), ErrorCode.SUCCESS.getValue())) {
                        	
                        	request.params().getServiceParams().put("finalStepdown", true);
                        	
                        	UserTransactionAuditHelper.setResult(audit, response);
                        	JsonRequestHelper.setResult(request, response);
                        	this.commonServices.manualInsertAuditAndSendJson(httpServletRequest);
                        	
                        	response.setData(this.activateByService(referenceId, serviceCode, msisdn, downloadedContentId).getData());
                        }                       
                        else {
                        	ResponseProperties responseProperties = ResponseCodeMapper.retrieveByErrorCode(errorCodeBeanParam.getErrorCode());
                        	response.setCode(responseProperties.getCode());
                        	response.setMessage(responseProperties.getMsg());
                        	
                        	UserTransactionAuditHelper.setResult(audit, response);
                        	JsonRequestHelper.setResult(request, response);
                        	this.commonServices.manualInsertAuditAndSendJson(httpServletRequest);
                        	
                        	if(renewal.getErrorCode().intValue() == ErrorCode.CHARGING_INVALID_USER_STATUS.getValue()){
                        		response.setData(this.deactivateByService(referenceId, serviceCode, msisdn, downloadedContentId).getData());
                        	}else{
                        		if(downloadedContent.getExpiryDate().before(new Date())) {
                        			response.setData(this.suspendByService(referenceId, serviceCode, msisdn, downloadedContentId).getData());	
                        		}
                        		
                        		if(renewal.getErrorCode().intValue() == ErrorCode.CHARGING_LOW_BALANCE.getValue()) {
                        			
                        			downloadedContent.setDayLifecycle(initialDayLifeCycle);
                        			downloadedContentServices.processStepdownRenewCallback(referenceId, downloadedContent, 
                        					ActionCode.RENEW_CONTENT, channelId, chargingQueue, audit, request);
                            		
                        		}
                        		
                        		
                        	}            	
                            
                        }
                    }
                }
            }
        }
        
        // Tap into latest full blown audit, but change channel only.
        audit = (UserTransactionAudit) httpServletRequest.getAttribute(MusicSuiteConstants.ATTR_AUDIT);
        audit.setChannel(chargingQueue != null ? chargingQueue.getChannel() : null);
        httpServletRequest.setAttribute(MusicSuiteConstants.ATTR_AUDIT, audit);

        UserTransactionAuditHelper.setResult(audit, response);
        JsonRequestHelper.setResult(request, response);
        

        logger.info("Return from method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                response.toString());

        return response;

    }
    
    @POST
    @Path("/replace/{existingContentId}/with/{newContentId}/system")
    @ApiOperation("Replace song from collection, system trigger")
    public ApiResponse<Boolean> replaceContentSystem(
            @ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.SERVICE_CODE) String serviceCode,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.MSISDN) long msisdn,
            @ApiParam(required = true)
            @PathParam("existingContentId") long existingContentId,
            @ApiParam(required = true)
            @PathParam("newContentId") long newContentId
    ) throws Exception {
        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        "serviceCode="+serviceCode,
                        "msisdn="+msisdn,
                        "existingContentId="+existingContentId,
                        "newContentId="+newContentId
                ), ',')
        );
        
        UserTransactionAudit audit = UserTransactionAuditHelper.init(msisdn, ActionCode.REPLACE_CONTENT_SYSTEM,"" + newContentId);
        httpServletRequest.setAttribute(MusicSuiteConstants.ATTR_AUDIT, audit);
        
        JsonRequest request = JsonRequestHelper.init(referenceId, msisdn, ActionCode.REPLACE_CONTENT_SYSTEM);
        httpServletRequest.setAttribute(MusicSuiteConstants.ATTR_EVENT, request);
        
        ApiResponse<Boolean> response = new ApiResponse<>();
        
        int serviceId = MusicSuiteConstants.SERVICE_MAP.get(serviceCode).getId();
        audit.setServiceId(serviceId);
        
        downloadedContentServices.replaceContent(msisdn, serviceId, existingContentId, newContentId, audit, request);
        
        UserTransactionAuditHelper.setResult(audit, response);
        JsonRequestHelper.setResult(request, response);

        logger.info("Return from method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                response.toString());

        return response;
    }
    
    @POST
    @Path("/replace/{existingContentId}/with/{newContentId}/user")
    @ApiOperation("Replace song from collection, user trigger")
    public ApiResponse<Boolean> replaceContentUser(
            @ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.SERVICE_CODE) String serviceCode,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.MSISDN) long msisdn,
            @ApiParam(required = true)
            @PathParam("existingContentId") long existingContentId,
            @ApiParam(required = true)
            @PathParam("newContentId") long newContentId
    ) throws Exception {
        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        "serviceCode="+serviceCode,
                        "msisdn="+msisdn,
                        "existingContentId="+existingContentId,
                        "newContentId="+newContentId
                ), ',')
        );
        
        UserTransactionAudit audit = UserTransactionAuditHelper.init(msisdn, ActionCode.REPLACE_CONTENT_USER,"" + newContentId);
        httpServletRequest.setAttribute(MusicSuiteConstants.ATTR_AUDIT, audit);
        
        JsonRequest request = JsonRequestHelper.init(referenceId, msisdn, ActionCode.REPLACE_CONTENT_USER);
        httpServletRequest.setAttribute(MusicSuiteConstants.ATTR_EVENT, request);
        
        ApiResponse<Boolean> response = new ApiResponse<>();
        
        int serviceId = MusicSuiteConstants.SERVICE_MAP.get(serviceCode).getId();
        audit.setServiceId(serviceId);

        // TODO validation rules for eligibility of content replace trigger by user
        
        downloadedContentServices.replaceContent(msisdn, serviceId, existingContentId, newContentId, audit, request);
        
        UserTransactionAuditHelper.setResult(audit, response);
        JsonRequestHelper.setResult(request, response);

        logger.info("Return from method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                response.toString());

        return response;
    }

    @DELETE
    @Path("/{downloadedContentId}/channel/{channelId}/force-terminate/{reason}")
    @ApiOperation("Forced delete of song from collection for a specified reason."
    		+ " Used by music-suite-daemon only")
    public ApiResponse<Boolean> forceTerminate(
            @ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.SERVICE_CODE) String serviceCode,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.MSISDN) long msisdn,
            @ApiParam(required = true)
            @PathParam("downloadedContentId") long downloadedContentId,
            @ApiParam(required = true)
            @PathParam("channelId") long channelId,
            @ApiParam(required = true)
            @PathParam("reason") String reason
    ) throws Exception {

        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        "serviceCode="+serviceCode,
                        "msisdn="+msisdn,
                        "downloadedContentId="+downloadedContentId,
                        "channelId="+channelId,
                        "reason="+reason
                ), ',')
        );
        
        UserTransactionAudit audit = UserTransactionAuditHelper.init(msisdn, ActionCode.FORCE_TERMINATE_CONTENT,"" + downloadedContentId);
        audit.setChannel(MusicSuiteConstants.CHANNEL_ID_TO_CODE_MAP.get(channelId));
        audit.setServiceId(MusicSuiteConstants.SERVICE_MAP.get(serviceCode).getId());
        
        httpServletRequest.setAttribute(MusicSuiteConstants.ATTR_AUDIT, audit);
        
        JsonRequest request = JsonRequestHelper.init(referenceId, msisdn, ActionCode.FORCE_TERMINATE_CONTENT);
        httpServletRequest.setAttribute(MusicSuiteConstants.ATTR_EVENT, request);

        ApiResponse<Boolean> response = new ApiResponse<>();
        response.setData(false);

        if(channelId != 6) {
        	response.setStatus(ApiResponseStatus.FAILED.getValue());
        	response.setCode(ResponseCodeMapper.retrieveByName(ResponseCodeMapper.CHANNEL_INVALID_CONTEXT).getCode());
        	response.setMessage(ResponseCodeMapper.retrieveByName(ResponseCodeMapper.CHANNEL_INVALID_CONTEXT).getMsg());
        	response.setData(null);
        	response.setUnderlyingError(ResponseCodeMapper.class.getName());
        }
        else {
        	Service service = MusicSuiteConstants.SERVICE_MAP.get(serviceCode);

            DownloadedContent selected = downloadedContentMapper.getByProfileMsisdnAndId(msisdn, downloadedContentId);

            if(selected != null && selected.getServiceId() == service.getId()
                    && selected.getBundle().getId() == null){
            	
            	Content auditContent = contentMapper.getById(selected.getContentId());
            	
                audit.setActionItemId("" + auditContent.getId());
                audit.setActionItemName(auditContent.getName());
                audit.setCpId(auditContent.getContentProvider().getId().intValue());
                audit.setMusicLabelId(auditContent.getRecordLabel() == null ? -1 : auditContent.getRecordLabel().getId().intValue());
                audit.setServicePackageId(selected.getServicePackageId());
                audit.setArtistName(auditContent.getArtistList().stream().map(s -> s.getName()).collect(Collectors.joining(",")));
                audit.setInitialCampaignId("" + selected.getCampaignId());
                request.params().setChannel(UpsMappingHelper.getByChannelId((int)channelId));
                request.params().setServiceParam("" + auditContent.getId());
                request.params().setServiceParam2(auditContent.getName());
            	request.params().getServiceParams().put("serviceParams8", reason != null ? reason : "");
            	request.params().getServiceParams().put("initialCampaignId", selected.getCampaignId());
            	
            	

            	boolean isGlobalSchedule = false;
                if(selected.getGlobalScheduleId() > 0){
                	GlobalSchedule globalSchedule = this.globalScheduleMapper.getGlobalScheduleById(selected.getGlobalScheduleId());
                	
                	if(globalSchedule != null){
                		isGlobalSchedule = true;
                		logger.info("This content is linked to globalSchedule: {}", globalSchedule);
                		
                		audit.setActionItemId("" + globalSchedule.getId());
                		audit.setActionItemName("" + globalSchedule.getName());
                		audit.setContentId("" + auditContent.getId());
                		audit.setGlobalScheduleId(globalSchedule.getId());
                		
                		request.params().getServiceParams().put("globalScheduleId", globalSchedule.getId());
                		request.params().getServiceParams().put("globalScheduleName", globalSchedule.getName());       		

                	}
                }        	


                Collection collection = collectionMapper.getByDownloadedContentId(selected.getId());

                if(collection != null){

                    logger.info("Deleting playlist item with collection id: {}", collection.getId());

                    playlistItemMapper.deleteByCollectionId(collection.getId());

                    logger.info("Deleting keymap part with collection id: "+collection.getId());

                    keymapPartMapper.deleteByCollectionId(collection.getId());

                    recursiveScheduleMapper.unassignCollection(collection);
                    scheduleMapper.unassignCollection(collection);

                    callerGroupMapper.unassignCollection(collection);
                    callerListMapper.unassignCollection(collection); // TODO unassigned? or to remove setting ?
                    prefixMapper.unassignCollection(collection);

                    profileExtensionMapper.unassignDefaultCollection(collection);

                    logger.info("Deleting collection with id: "+collection.getId());

                    collectionMapper.deleteByProfileMsisdnAndId(msisdn, collection.getId());

                }

                logger.info("Deleting all renewal of downloaded content with id: "+selected.getId());

                downloadedContentRenewalMapper.deleteByDownloadedContentId(selected.getId());

                int deleted = downloadedContentMapper.archive(selected);

                if(deleted > 0){

                    logger.info("Deleting downloaded content with id: "+selected.getId());

                    int downloadedContentDeleted = downloadedContentMapper.deleteByProfileMsisdnAndId(msisdn, selected.getId());          
                    logger.info("DownloadedContent deleted: {}", (downloadedContentDeleted > 0));
                }
                
                response.setData(deleted > 0);
                
                // check if collection empty, if yes, trigger termination
                List<Collection> remainingCollection = this.collectionMapper.getByProfileMsisdnAndServiceId(msisdn, service.getId());
                if(remainingCollection == null || remainingCollection.isEmpty() ){
                	int upsChannelId = UpsMappingHelper.getByChannelId((int)channelId);
                	int languageId = this.retrieveLanguageIdFromHeader();
                	if(MusicSuiteConstants.getValueBool("EMPTY_ALBUM_TERMINATE_BY_UPS_GROUP")){
                		this.upsServices.triggerUpsTerminationByGroup(referenceId, msisdn, upsChannelId, languageId);
                	}else{
                		this.upsServices.triggerUpsTermination(referenceId, msisdn, selected.getServicePackageId(), upsChannelId, languageId);
                	}
                }
            }
            else{
        		throw new MsisdnDeleteException()
                .set(ApiException.Metadata.ENTITY_NAME, DownloadedContent.class.getSimpleName())
                .set(ApiException.Metadata.MSISDN, msisdn)
                .set(ApiException.Metadata.RELATED_ID, downloadedContentId);
            }
        }
        
        UserTransactionAuditHelper.setResult(audit, response);
        JsonRequestHelper.setResult(request, response);

        logger.info("Return from method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                response.toString());

        return response;

    }
    
    @POST
    @Path("/delete-by-content-id/{contentId}")
    @ApiOperation("Delete song from collection, by content ID")
    public ApiResponse<Boolean> postDeleteByServiceAndContentId(
            @ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.SERVICE_CODE) String serviceCode,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.MSISDN) long msisdn,
            @ApiParam(required = true)
            @PathParam("contentId") String contentId
    ) throws Exception {
        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        "serviceCode="+serviceCode,
                        "msisdn="+msisdn,
                        "contentId="+contentId
                ), ',')
        );
        
    	JsonRequest request = JsonRequestHelper.init(referenceId, msisdn, ActionCode.REMOVE_CONTENT);
    	request.params().getServiceParams().put("serviceParams9", contentId);
        
        ApiResponse<Boolean> response = new ApiResponse<>();
        response.setData(false);
        
        if(StringUtils.isNumeric(contentId)) {
        	
        	long validatedContentId = Long.parseLong(contentId);
        	Service service = MusicSuiteConstants.SERVICE_MAP.get(serviceCode);
        	List<FlatCollection> flatCollectionList = collectionMapper.getFlattenCollectionByServiceIdAndProfileMsisdn(service.getId(), msisdn );
            List<FlatCollection> filteredFlatCollectionList = flatCollectionList.stream()
            		.filter(flatCollection -> flatCollection.getContentId() == validatedContentId)
            		.collect(Collectors.toList());
            
            if(filteredFlatCollectionList.size() != 0) {
            	logger.info("Return from method: {}. {}",
                        new Object(){}.getClass().getEnclosingMethod().getName(),
                        response.toString());
            	
                // filteredFlatCollectionList only has 1 result since database unique keys restrict
            	return deleteByService(referenceId, serviceCode, msisdn, filteredFlatCollectionList.get(0).getDownloadedContentId());
            }
            else {
                
                // TODO fix this emulated validation
            	response.setStatus("failed");
            	response.setCode(10001);
            	response.setMessage("Entity: Content with id: " + contentId +" is not existed");
            	response.setData(null);
            	response.setUnderlyingError("com.unified.music.api.exception.fail.IdNotExistedException");
            	
            	
            	JsonRequestHelper.setResult(request, response);
                httpServletRequest.setAttribute(MusicSuiteConstants.ATTR_EVENT, request);
            	
            	logger.info("Return from method: {}. {}",
                        new Object(){}.getClass().getEnclosingMethod().getName(),
                        response.toString());
            	
            	return response;
            }
        }
        else {

        	// TODO fix this emulated validation
        	response.setStatus("failed");
        	response.setCode(10001);
        	response.setMessage("Entity: Content with id: " + contentId +" is not existed");
        	response.setData(null);
        	response.setUnderlyingError("com.unified.music.api.exception.fail.IdNotExistedException");
        	
        	JsonRequestHelper.setResult(request, response);
            httpServletRequest.setAttribute(MusicSuiteConstants.ATTR_EVENT, request);
        	
        	logger.info("Return from method: {}. {}",
                    new Object(){}.getClass().getEnclosingMethod().getName(),
                    response.toString());
        	
        	return response;
        }
    }
    
    @POST
    @Path("/delete/{downloadedContentId}")
    @ApiOperation("Delete song from collection")
    public ApiResponse<Boolean> postDeleteByService(
            @ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.SERVICE_CODE) String serviceCode,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.MSISDN) long msisdn,
            @ApiParam(required = true)
            @PathParam("downloadedContentId") long downloadedContentId
    ) throws Exception {
    	return deleteByService(referenceId, serviceCode, msisdn, downloadedContentId);
    }


    @DELETE
    @Path("/{downloadedContentId}")
    @ApiOperation("Delete song from collection")
    public ApiResponse<Boolean> deleteByService(
            @ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.SERVICE_CODE) String serviceCode,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.MSISDN) long msisdn,
            @ApiParam(required = true)
            @PathParam("downloadedContentId") long downloadedContentId
    ) throws Exception {

        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        "serviceCode="+serviceCode,
                        "msisdn="+msisdn,
                        "downloadedContentId="+downloadedContentId
                ), ',')
        );
        
        UserTransactionAudit audit = UserTransactionAuditHelper.init(msisdn, ActionCode.REMOVE_CONTENT,"" + downloadedContentId);
        audit.setServiceId(MusicSuiteConstants.SERVICE_MAP.get(serviceCode).getId());
        
        httpServletRequest.setAttribute(MusicSuiteConstants.ATTR_AUDIT, audit);
        
        JsonRequest request = JsonRequestHelper.init(referenceId, msisdn, ActionCode.REMOVE_CONTENT);

        String channelCode = httpServletRequest.getHeader("_channel");
        int upsChannelId = UpsMappingHelper.getByChannelCode(channelCode);
        request.params().setChannel(upsChannelId);
        
        httpServletRequest.setAttribute(MusicSuiteConstants.ATTR_EVENT, request);

        ApiResponse<Boolean> response = new ApiResponse<>();
        response.setData(false);

        Service service = MusicSuiteConstants.SERVICE_MAP.get(serviceCode);

        DownloadedContent selected = downloadedContentMapper.getByProfileMsisdnAndId(msisdn, downloadedContentId);

        if(selected != null && selected.getServiceId() == service.getId()
                && selected.getBundle().getId() == null){
        	
        	Content auditContent = contentMapper.getById(selected.getContentId());
        	
            audit.setActionItemId("" + auditContent.getId());
            audit.setActionItemName(auditContent.getName());
            audit.setCpId(auditContent.getContentProvider().getId().intValue());
            audit.setMusicLabelId(auditContent.getRecordLabel() == null ? -1 : auditContent.getRecordLabel().getId().intValue());
            audit.setServicePackageId(selected.getServicePackageId());
            audit.setArtistName(auditContent.getArtistList().stream().map(s -> s.getName()).collect(Collectors.joining(",")));
            audit.setInitialCampaignId("" + selected.getCampaignId());
            
            request.params().setServiceParam("" + auditContent.getId());
            request.params().setServiceParam2(auditContent.getName());
            
            

            Collection collection = collectionMapper.getByDownloadedContentId(selected.getId());

            if(collection != null){

                logger.info("Deleting playlist item with collection id: "+collection.getId());

                playlistItemMapper.deleteByCollectionId(collection.getId());

                logger.info("Deleting keymap part with collection id: "+collection.getId());

                keymapPartMapper.deleteByCollectionId(collection.getId());

                recursiveScheduleMapper.unassignCollection(collection);
                scheduleMapper.unassignCollection(collection);

                callerGroupMapper.unassignCollection(collection);
                callerListMapper.unassignCollection(collection); // TODO unassigned? or to remove setting ?
                prefixMapper.unassignCollection(collection);

                profileExtensionMapper.unassignDefaultCollection(collection);

                logger.info("Deleting collection with id: "+collection.getId());

                collectionMapper.deleteByProfileMsisdnAndId(msisdn, collection.getId());
                            
            	
                DownloadedContent downloadedContent = collection.getDownloadedContent();
                
                if(downloadedContent.getGlobalScheduleId() != 0){
                	GlobalSchedule globalSchedule = this.globalScheduleMapper.getGlobalScheduleById(downloadedContent.getGlobalScheduleId());
                	
                	if(globalSchedule != null){
                		logger.info("This content is linked to globalSchedule: {}", globalSchedule);
                		
                		audit.setActionItemId("" + globalSchedule.getId());
                		audit.setActionItemName("" + globalSchedule.getName());
                		audit.setContentId("" + auditContent.getId());
                		
                		request.params().getServiceParams().put("globalScheduleId", globalSchedule.getId());
                		request.params().getServiceParams().put("globalScheduleName", globalSchedule.getName());       		

                	}
                }

            }

            logger.info("Deleting all renewal of downloaded content with id: "+selected.getId());

            downloadedContentRenewalMapper.deleteByDownloadedContentId(selected.getId());

            int deleted = downloadedContentMapper.archive(selected);

            if(deleted > 0){

                logger.info("Deleting downloaded content with id: "+selected.getId());

                int downloadedContentDeleted = downloadedContentMapper.deleteByProfileMsisdnAndId(msisdn, selected.getId());          
                logger.info("DownloadedContent deleted: {}", (downloadedContentDeleted > 0));
            }
            
            response.setData(deleted > 0);
            
            int languageId = this.retrieveLanguageIdFromHeader();
            
            
            List<Greeting> greetingList = this.greetingMapper.getAllByProfileMsisdnServiceIdOrApprovalStatus(msisdn, service.getId(), ApprovalStatus.APPROVED);
            List<DownloadedContent> globalScheduleContent = this.downloadedContentMapper.getGlobalScheduleByProfileMsisdnAndServiceId(msisdn, service.getId());
            
            if(greetingList != null && !greetingList.isEmpty()){
            	logger.info("User still have {} approved greeting(s), skip checking of auto-termination of subscription.", greetingList.size());
            }else if(globalScheduleContent != null && !globalScheduleContent.isEmpty()){
            	logger.info("User still have {} global schedule(s), skip checking of auto-termination of subscription.", globalScheduleContent.size());            
            }else{
            	// check if collection empty, if yes, trigger termination                
                List<Collection> remainingCollection = this.collectionMapper.getByProfileMsisdnAndServiceId(msisdn, service.getId());
                
                if(remainingCollection == null || remainingCollection.isEmpty()){                	
                	if(MusicSuiteConstants.getValueBool("EMPTY_ALBUM_TERMINATE_BY_UPS_GROUP")){
                		this.upsServices.triggerUpsTerminationByGroup(referenceId, msisdn, upsChannelId, languageId);
                	}else{
                		this.upsServices.triggerUpsTermination(referenceId, msisdn, selected.getServicePackageId(), upsChannelId, languageId);
                	}
                }else{
                	// check if collection of particular servicePackage is empty, if yes, trigger termination
                	remainingCollection = this.collectionMapper.getByProfileMsisdnServiceIdAndServicePackageId(
                					msisdn, service.getId(), selected.getServicePackageId());
                	
                	if(remainingCollection == null || remainingCollection.isEmpty() ){
                		logger.info("Collection of servicePackageId {} is empty, trigger termination to UPS.", selected.getServicePackageId());
                		
                		this.upsServices.triggerUpsTermination(referenceId, msisdn, selected.getServicePackageId(), upsChannelId, languageId);
                	}
                }
            }
        }
        else {
    		throw new MsisdnDeleteException()
            .set(ApiException.Metadata.ENTITY_NAME, DownloadedContent.class.getSimpleName())
            .set(ApiException.Metadata.MSISDN, msisdn)
            .set(ApiException.Metadata.RELATED_ID, downloadedContentId);
        }
        
        
        UserTransactionAuditHelper.setResult(audit, response);
        JsonRequestHelper.setResult(request, response);

        logger.info("Return from method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                response.toString());

        return response;

    }
	
    @POST
    @Consumes(MediaType.APPLICATION_FORM_URLENCODED_VALUE)
    @Path("/{downloadedContentId}/channel/{channelId}/reminder")
	public ApiResponse<Boolean> triggerUpsReminder(
			@ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.SERVICE_CODE) String serviceCode,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.MSISDN) long msisdn,
            @ApiParam(required = true)
            @PathParam("downloadedContentId") long downloadedContentId,
            @ApiParam(required = true)
            @PathParam("channelId") long channelId
            ) throws Exception{
    	
    	logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        "serviceCode="+serviceCode,
                        "msisdn="+msisdn,
                        "downloadedContentId="+downloadedContentId,
                        "channelId="+channelId
                ), ',')
        );
    	
    	UserTransactionAudit audit = UserTransactionAuditHelper.init(msisdn, ActionCode.REMINDER_RENEW_CONTENT,"" + downloadedContentId);
        audit.setServiceId(MusicSuiteConstants.SERVICE_MAP.get(serviceCode).getId());
        audit.setChannel(MusicSuiteConstants.CHANNEL_ID_TO_CODE_MAP.get(channelId));
        
        httpServletRequest.setAttribute(MusicSuiteConstants.ATTR_AUDIT, audit);
        
    	ApiResponse<Boolean> response = new ApiResponse<>();
        response.setData(false);

        Service service = MusicSuiteConstants.SERVICE_MAP.get(serviceCode);

        DownloadedContent selected = downloadedContentMapper.getByProfileMsisdnAndId(msisdn, downloadedContentId);
        if(selected == null){
            throw new IdNotExistedException()
                    .set(ApiException.Metadata.ENTITY_NAME, DownloadedContent.class.getSimpleName())
                    .set(ApiException.Metadata.ID, downloadedContentId);
        }

        if(selected.getServiceId() != service.getId()){
            throw new UnrelatedServiceException()
                    .set(ApiException.Metadata.ENTITY_NAME, DownloadedContent.class.getSimpleName())
                    .set(ApiException.Metadata.ID, downloadedContentId)
                    .set(ApiException.Metadata.CODE, service.getCode());
        }

        if(selected.getBundle().getId() != null){
            throw new DownloadedContentRelatedBundleException()
                    .set(ApiException.Metadata.ID, downloadedContentId);
        }
        
        if(!MusicSuiteConstants.CHANNEL_CODE_TO_ID_MAP.containsValue(channelId)) {
        	ResponseProperties responseProperties = ResponseCodeMapper.retrieveByName(ResponseCodeMapper.CHANNEL_INVALID_CONTEXT);
        	response.setStatus("fail");
        	response.setCode(responseProperties.getCode());
        	response.setMessage(responseProperties.getMsg());
        	return response;
        }
        
    	audit.setServicePackageId(selected.getServicePackageId());
    	audit.setInitialCampaignId("" + selected.getCampaignId());
    	Content auditContent = contentMapper.getById(selected.getContentId());
    	audit.setActionItemId("" + auditContent.getId());
        audit.setActionItemName(auditContent.getName());
        audit.setCpId(auditContent.getContentProvider().getId().intValue());
        audit.setMusicLabelId(auditContent.getRecordLabel() == null ? -1 : auditContent.getRecordLabel().getId().intValue());
        audit.setRemark2(auditContent.getArtistList().stream().map(Artist::getName).collect(Collectors.joining(",")));
    	Calendar selectedCalendar = Calendar.getInstance();
    	selectedCalendar.setTime(selected.getReminderDate());
    	
    	Calendar calendarNow = Calendar.getInstance();
    	calendarNow.setTime(new Date());

    	// Block accident triggers if not same date as reminder
    	if (selected.getReminderDate() != null &&
    			selectedCalendar.get(Calendar.YEAR) == calendarNow.get(Calendar.YEAR) &&
				selectedCalendar.get(Calendar.MONTH) == calendarNow.get(Calendar.MONTH) &&
				selectedCalendar.get(Calendar.DAY_OF_MONTH) == calendarNow.get(Calendar.DAY_OF_MONTH)) {

    		JsonRequest request = JsonRequestHelper.init(referenceId, msisdn, ActionCode.REMINDER_RENEW_CONTENT);
            httpServletRequest.setAttribute(MusicSuiteConstants.ATTR_EVENT, request);
            logger.info("after JsonRequest init");
            request.params().setChannel((int)channelId);
            request.params().setServiceParam("" + auditContent.getId());
            request.params().setServiceParam2(auditContent.getName());
            request.params().setServiceParam3(DateConverter.convertDateToStringWithUpsDateTimeFormat(selected.getExpiryDate()));
            Price renewalPrice = priceMapper.getById(selected.getRenewalPrice().getId());
            request.params().setServiceParam4("" + selected.getDownloadPriceValue());
            request.params().setServiceParam5("" + renewalPrice.getValue());
        	request.params().getServiceParams().put("gifteeMsisdn", selected.getGifterMsisdn() != null ? selected.getProfileMsisdn() : "");
        	request.params().getServiceParams().put("serviceParams7", selected.getDayLifecycle() != null ? selected.getDayLifecycle() : "");
        	request.params().getServiceParams().put("initialCampaignId", selected.getCampaignId());

            JsonRequestHelper.setResult(request, response);
    	}
        

        UserTransactionAuditHelper.setResult(audit, response);
    	logger.info("Return from method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                response.toString());

        return response;
		
	}
    
    
    private int retrieveLanguageIdFromHeader(){
    	int languageId = -1;
    	
    	if(httpServletRequest.getHeader(MusicSuiteConstants.HEADER_LANG) != null && StringUtils.isNumeric(httpServletRequest.getHeader(MusicSuiteConstants.HEADER_LANG))){
    		languageId = Integer.parseInt(httpServletRequest.getHeader(MusicSuiteConstants.HEADER_LANG));
    		logger.debug("languageId from header: {}", languageId);
    	}
    	
    	return languageId;
    }

}
