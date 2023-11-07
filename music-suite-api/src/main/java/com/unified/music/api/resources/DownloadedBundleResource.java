package com.unified.music.api.resources;

import java.sql.SQLException;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.Period;
import java.time.ZoneId;
import java.time.ZoneOffset;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Comparator;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.OptionalLong;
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

import org.apache.commons.lang.time.DateUtils;
import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.util.Assert;

import com.google.common.collect.Multimap;
import com.unified.music.api.beanparam.ErrorCodeBeanParam;
import com.unified.music.api.beanparam.PaginationBeanParam;
import com.unified.music.api.beanparam.RenewalBeanParam;
import com.unified.music.api.beanparam.StepdownInfoBeanParam;
import com.unified.music.api.beanparam.profile.downloadedBundle.DownloadedBundleBeanParam;
import com.unified.music.api.constants.MusicSuiteConstants;
import com.unified.music.api.constants.ResponseCodeMapper;
import com.unified.music.api.constants.ResponseCodeMapper.ResponseProperties;
import com.unified.music.api.exception.ApiException;
import com.unified.music.api.exception.ApiException.Metadata;
import com.unified.music.api.exception.error.ChargingCallbackDownloadNotYetReceivedException;
import com.unified.music.api.exception.error.ChargingCallbackRenewalNotYetReceivedException;
import com.unified.music.api.exception.fail.AlreadyDeactivatedException;
import com.unified.music.api.exception.fail.AlreadyDownloadedException;
import com.unified.music.api.exception.fail.CodeDisabledException;
import com.unified.music.api.exception.fail.CollectionFullException;
import com.unified.music.api.exception.fail.DateAlreadyPassedException;
import com.unified.music.api.exception.fail.DateRangeInvalidException;
import com.unified.music.api.exception.fail.IdDisabledException;
import com.unified.music.api.exception.fail.IdNotExistedException;
import com.unified.music.api.exception.fail.MsisdnBlacklistedException;
import com.unified.music.api.exception.fail.MsisdnDeleteException;
import com.unified.music.api.exception.fail.NotActiveException;
import com.unified.music.api.exception.fail.NotApprovedException;
import com.unified.music.api.exception.fail.NotRenewableException;
import com.unified.music.api.exception.fail.NotSuccessDownloadException;
import com.unified.music.api.exception.fail.NotYetReleasedException;
import com.unified.music.api.exception.fail.bundle.BundleNotAllowedAsGiftException;
import com.unified.music.api.exception.fail.bundle.BundleNotAllowedForSwapException;
import com.unified.music.api.exception.fail.bundle.NotEligibleException;
import com.unified.music.api.exception.fail.bundle.NotEligibleForUserException;
import com.unified.music.api.exception.fail.profile.ProfileNotFoundException;
import com.unified.music.api.model.ApiPagination;
import com.unified.music.api.model.ApiResponse;
import com.unified.music.api.model.ApiResponseStatus;
import com.unified.music.api.responsebuilder.downloadedbundle.DownloadedBundleResponseBuilder;
import com.unified.music.api.services.CommonServices;
import com.unified.music.api.services.DownloadedBundleServices;
import com.unified.music.api.services.UpsServices;
import com.unified.music.api.utils.CmsAdapter;
import com.unified.music.api.utils.DateConverter;
import com.unified.music.api.utils.DownloadedBundleBuilder;
import com.unified.music.api.utils.DownloadedContentBuilder;
import com.unified.music.api.utils.extractor.BundleItemBatchExtractor;
import com.unified.music.api.utils.helper.ChargingHelper;
import com.unified.music.api.utils.helper.JsonRequestHelper;
import com.unified.music.api.utils.helper.PricingApiHelper;
import com.unified.music.api.utils.helper.UpsMappingHelper;
import com.unified.music.api.utils.helper.UserTransactionAuditHelper;
import com.unified.music.api.validator.BundleItemBatchValidator;
import com.unified.music.api.validator.DateRangeValidator;
import com.unified.music.core.dao.mapper.CoreDAO;
import com.unified.music.entities.ActionCode;
import com.unified.music.entities.Activatable.ActivationStatus;
import com.unified.music.entities.Approvable.ApprovalStatus;
import com.unified.music.entities.Errorable.ErrorCode;
import com.unified.music.entities.Renewal;
import com.unified.music.entities.Translation;
import com.unified.music.entities.bundle.Bundle;
import com.unified.music.entities.bundle.BundleItem;
import com.unified.music.entities.channel.Channel;
import com.unified.music.entities.chargingqueue.ChargingQueue;
import com.unified.music.entities.collection.Collection;
import com.unified.music.entities.content.Content;
import com.unified.music.entities.content.ContentService;
import com.unified.music.entities.curatedlist.CuratedListOfBundles;
import com.unified.music.entities.downloadedbundle.DownloadedBundle;
import com.unified.music.entities.downloadedcontent.DownloadedContent;
import com.unified.music.entities.downloadqueue.DownloadQueue;
import com.unified.music.entities.greeting.Greeting;
import com.unified.music.entities.price.Price;
import com.unified.music.entities.profile.Profile;
import com.unified.music.entities.profileextension.ProfileExtension;
import com.unified.music.entities.recordlabel.RecordLabel;
import com.unified.music.entities.service.Service;
import com.unified.music.entities.servicefeatureblacklist.ServiceFeatureBlacklist;
import com.unified.music.entities.servicepackage.ServicePackage;
import com.unified.music.entities.servicepackage.ServicePackageExtension;
import com.unified.music.entities.stepdownchargingsetting.StepdownChargingSetting;
import com.unified.music.entities.usertransactionaudit.UserTransactionAudit;
import com.unified.music.profile.dao.mapper.ProfileDAO;
import com.unified.music.security.dao.mapper.SecurityDAO;
import com.unified.ups.common.jms.model.JsonRequest;
import com.unified.ups.rest.spec.model.UpsQueryResponse;

import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;

@Component
@Path("profile/{"+MusicSuiteConstants.MSISDN+"}/downloaded-bundle")
@Api(value = "Downloaded Bundle Services", produces = MediaType.APPLICATION_JSON_VALUE)
public class DownloadedBundleResource {

	@Autowired HttpServletRequest httpServletRequest;
	
	@Autowired
	CommonServices commonServices;
	
	@Autowired
	UpsServices upsServices;
	
	@Autowired
	CoreDAO coreDAO;
	
	@Autowired
	ProfileDAO profileDAO;
	
	@Autowired
	SecurityDAO securityDAO;
	
	@Autowired
	DownloadedBundleServices downloadedBundleServices;
	
    @Autowired
    private BundleItemBatchValidator bundleItemBatchValidator;

    @Autowired
    private BundleItemBatchExtractor bundleItemBatchExtractor;

    @Autowired
    private DownloadedBundleResponseBuilder downloadedBundleResponseBuilder;
    
    @Autowired
    private CmsAdapter cmsAdapter;
    
    @Autowired
    private PricingApiHelper pricingApiHelper;
    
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
    public ApiResponse<List<DownloadedBundle>> getAll(
            @ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.MSISDN) long msisdn
    ) throws Exception {
        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList("msisdn="+msisdn), ',')
        );
        ApiResponse<List<DownloadedBundle>> response = new ApiResponse<>();
        List<DownloadedBundle> downloadedBundleList = profileDAO.getDownloadedBundleMapper().getByProfileMsisdn(msisdn);
        response.setData(downloadedBundleList.stream().map((DownloadedBundle db) -> {
            try {
                return downloadedBundleResponseBuilder.build(db);
            }
            catch (Exception e){
                throw new RuntimeException(e);
            }
        }).collect(Collectors.toList()));
        return response;
    }
    
    @ApiOperation("Filter downloaded bundles by multiple columns")
    @GET
    @Path("/filter")
    public ApiResponse<ApiPagination<DownloadedBundle>> getFiltered(
    		@ApiParam(required = true, value="ID for tracing and troubleshooting purposes")
    		@HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
    		@BeanParam PaginationBeanParam paginationBeanParam,
    		@ApiParam(required = true)
            @PathParam(MusicSuiteConstants.MSISDN) long msisdn,
			@ApiParam(required = false, defaultValue = "false", value = "Sort the list by Ascending or Descending order by download_date")
			@QueryParam("sortByAscOrder") @DefaultValue(value = "false") Boolean sortByAscOrder,
            @ApiParam(required = false)
            @QueryParam("keyword") String keyword,
			@ApiParam(required = false, value = "Starting date to query from (format: yyyy-MM-dd HH:mm:ss)")
			@QueryParam("startDate") String startDate,
			@ApiParam(required = false, value = "Ending date to query to (format: yyyy-MM-dd HH:mm:ss)")
			@QueryParam("endDate") String endDate
    		) throws Exception {
    	
        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        paginationBeanParam.toString(),
                        "sortByAscOrder="+sortByAscOrder,
                        "keyword="+keyword,
                        "startDate="+startDate,
                        "endDate="+endDate
                ), ','));
        
        DateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");
        
        ApiResponse<ApiPagination<DownloadedBundle>> response = new ApiResponse<>();
        
        ApiPagination<DownloadedBundle> pagination = new ApiPagination<>();
        pagination.setPageNumber(paginationBeanParam.getPageNumber() == null ? 1 : paginationBeanParam.getPageNumber());
        pagination.setTotalRecords(profileDAO.getDownloadedBundleMapper().countFiltered(msisdn, keyword, startDate, endDate));
        pagination.setPageSize(paginationBeanParam.getPageSize() == null ? pagination.getTotalRecords() : paginationBeanParam.getPageSize());
        pagination.setTotalPages(pagination.getPageSize() == null ? 1 : (int)Math.ceil(pagination.getTotalRecords() / (double) pagination.getPageSize()));
        
        List<DownloadedBundle> downloadedBundleList = profileDAO.getDownloadedBundleMapper().getFiltered(msisdn, keyword, sortByAscOrder, 1000, paginationBeanParam.getOffset(), startDate, endDate);

        pagination.setList(downloadedBundleList.stream().map((DownloadedBundle db) -> {
        	try {
        		return downloadedBundleResponseBuilder.build(db);
        	}catch(Exception e) {
        		throw new RuntimeException(e);
        	}
        }).filter(db -> {
        	if (keyword == null || keyword.isEmpty()) {
        		return true;
        	} else {
        		if (dateFormat.format(db.getDownloadDate()).toString().contains(keyword) ||
        				db.getBundle().getId().toString().contains(keyword) || 
        				db.getBundle().getName().toString().toLowerCase().contains(keyword.toLowerCase()) ||
        				db.getDayLifecycle().toString().contains(keyword) ||
        				db.getDownloadChannel().toString().toLowerCase().contains(keyword.toLowerCase()) ||
        				dateFormat.format(db.getExpiryDate()).toString().contains(keyword)) {
        			return true;
        		} else {
        			for(int i = 0 ; i < db.getBundle().getBundleItemList().size(); i++) {
        				if (db.getBundle().getBundleItemList().get(i).getContent().getName().toString().toLowerCase().contains(keyword.toLowerCase())) {
        					return true;
        				}
        			}
        		}
        		return false;
        	}
        }).limit(paginationBeanParam.getPageSize()).collect(Collectors.toList()));
        
        if (keyword != null && !keyword.isEmpty()) {
        	int totalRecords = 0;
        	for(int i = 0 ; i < downloadedBundleList.size() ; i++) {
        		if (dateFormat.format(downloadedBundleList.get(i).getDownloadDate()).toString().contains(keyword) ||
        				downloadedBundleList.get(i).getBundle().getId().toString().contains(keyword) || 
        				downloadedBundleList.get(i).getBundle().getName().toLowerCase().toString().contains(keyword.toLowerCase()) ||
        				downloadedBundleList.get(i).getDayLifecycle().toString().contains(keyword) ||
        				downloadedBundleList.get(i).getDownloadChannel().toString().toLowerCase().contains(keyword.toLowerCase()) ||
        				dateFormat.format(downloadedBundleList.get(i).getExpiryDate()).toString().contains(keyword)) {
        			totalRecords++;
        		} else {
        			for (int j = 0 ; j < downloadedBundleList.get(i).getBundle().getBundleItemList().size(); j++) {
        				if (downloadedBundleList.get(i).getBundle().getBundleItemList().get(j).getContent().getName().toString().toLowerCase().contains(keyword.toLowerCase())) {
        					totalRecords++;
        				}
        			}
        		}
        	}
        	pagination.setTotalRecords(totalRecords);
        }
        response.setData(pagination);
        return response;
    }
    

    @GET
    @Path("/{downloadedBundleId}")
    public ApiResponse<DownloadedBundle> getById(
            @ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.MSISDN) long msisdn,
            @ApiParam(required = true)
            @PathParam("downloadedBundleId") long downloadedBundleId
    ) throws Exception {

        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        "msisdn="+msisdn,
                        "downloadedBundleId="+downloadedBundleId
                ), ',')
        );

        ApiResponse<DownloadedBundle> response = new ApiResponse<>();

        DownloadedBundle selected = profileDAO.getDownloadedBundleMapper().getByProfileMsisdnAndId(msisdn, downloadedBundleId);

        if(selected != null){
            response.setData(downloadedBundleResponseBuilder.build(selected));
        }

        logger.info("Return from method: {}. {}",
        		new Object(){}.getClass().getEnclosingMethod().getName(), response);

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
            @BeanParam DownloadedBundleBeanParam downloadedBundleBeanParam,
            @BeanParam RenewalBeanParam renewalBeanParam,
            @BeanParam ErrorCodeBeanParam errorCodeBeanParam
            ) throws Exception {

        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        "msisdn="+msisdn,
                        downloadedBundleBeanParam.toString(),
                        renewalBeanParam.toString(),
                        errorCodeBeanParam.toString()
                ), ',')
        );

        ApiResponse<Boolean> response = new ApiResponse<>();
        response.setData(true);

        if(downloadedBundleBeanParam.getBundleId() == null){
            throw new IdNotExistedException()
                    .set(ApiException.Metadata.ENTITY_NAME, BundleItem.class.getSimpleName())
                    .set(ApiException.Metadata.ID, downloadedBundleBeanParam.getBundleId());
        }
        
        // TODO enhance feature blacklist to universal service
        if(profileDAO.getServiceFeatureBlacklistMapper().getBlacklistCountByMsisdnServiceIdAndFeatureId(
        		msisdn, MusicSuiteConstants.SERVICE_MAP.get("rbt").getId(), ServiceFeatureBlacklist.FEATURE_DOWNLOAD_AND_GIFT) > 0){
        	throw new MsisdnBlacklistedException().set(ApiException.Metadata.MSISDN, msisdn);
        };

        Bundle bundle = coreDAO.getBundleMapper().getById(downloadedBundleBeanParam.getBundleId());

        if(bundle == null){
            throw new IdNotExistedException()
                    .set(ApiException.Metadata.ENTITY_NAME, BundleItem.class.getSimpleName())
                    .set(ApiException.Metadata.ID, downloadedBundleBeanParam.getBundleId());
        }

        if(bundle.getApprovalStatus() != ApprovalStatus.APPROVED){
            throw new NotApprovedException()
                    .set(ApiException.Metadata.ENTITY_NAME, Bundle.class.getSimpleName())
                    .set(ApiException.Metadata.ID, downloadedBundleBeanParam.getBundleId());
        }

        if(bundle.getReleaseDate() == null){
            throw new NotYetReleasedException()
                    .set(ApiException.Metadata.ENTITY_NAME, Bundle.class.getSimpleName())
                    .set(ApiException.Metadata.ID, downloadedBundleBeanParam.getBundleId());
        }
        else {
            if(DateRangeValidator.isValidDateRange(new Date(), bundle.getReleaseDate())){
                throw new NotYetReleasedException()
                        .set(ApiException.Metadata.ENTITY_NAME, Bundle.class.getSimpleName())
                        .set(ApiException.Metadata.ID, downloadedBundleBeanParam.getBundleId());
            }
        }

        if(bundle.getDeactivationDate() != null && !DateRangeValidator.isValidDateRange(new Date(), bundle.getDeactivationDate())){
            throw new DateAlreadyPassedException()
                    .set(ApiException.Metadata.DATE, bundle.getDeactivationDate());
        }

        if(downloadedBundleBeanParam.getBundleItemIds() != null){
            bundleItemBatchValidator.validateIds(downloadedBundleBeanParam.getBundleItemIds(), bundle, msisdn);
        }
        else {
            bundleItemBatchValidator.validateBundleItem(bundle.getDefaultBundleItemList(), msisdn);
        }

        DownloadedBundle downloadedBundle = profileDAO.getDownloadedBundleMapper().getByProfileMsisdnAndBundleId(msisdn, bundle.getId());

        if(downloadedBundle != null){
            throw new AlreadyDownloadedException()
                    .set(ApiException.Metadata.ENTITY_NAME, Bundle.class.getSimpleName())
                    .set(ApiException.Metadata.ID, bundle.getId());
        }

        if(downloadedBundleBeanParam.getChannelId() != null){

            Channel channel = coreDAO.getChannelMapper().getByIdWithCache(downloadedBundleBeanParam.getChannelId());

            if(channel == null){
                throw new IdNotExistedException()
                        .set(ApiException.Metadata.ENTITY_NAME, Channel.class.getSimpleName())
                        .set(ApiException.Metadata.ID, downloadedBundleBeanParam.getChannelId());
            }
            else {

                if(!channel.isEnabled()){
                    throw new IdDisabledException()
                            .set(ApiException.Metadata.ENTITY_NAME, Channel.class.getSimpleName())
                            .set(ApiException.Metadata.ID, downloadedBundleBeanParam.getChannelId());
                }

            }

        }
        
        ProfileExtension profileExtension = null;
        if(downloadedBundleBeanParam.getServicePackageId() != null) {
        	ServicePackage servicePackage = profileDAO.getServicePackageMapper().getServicePackageById(downloadedBundleBeanParam.getServicePackageId());
        	profileExtension = profileDAO.getProfileExtensionMapper().getByProfileMsisdnAndServiceId(msisdn, servicePackage.getServiceId());
        	List<DownloadedContent> downloadedContentList = profileDAO.getDownloadedContentMapper().getByProfileMsisdnAndServiceId(msisdn, servicePackage.getServiceId());
        	if(profileExtension != null && downloadedContentList != null && !downloadedContentList.isEmpty()){
        		String limitType = MusicSuiteConstants.getValueBool("COLLECTION_LIMIT_BY_SERVICE_PACKAGE") ? "servicePackage" : "global";
        		logger.info("Collection limit type: {}", limitType);
        		
        		int servicePackageToCheck;
            	List<DownloadedContent> downloadedContentToCheck = null;
            	if("global".equalsIgnoreCase(limitType)){
            		servicePackageToCheck = profileExtension.getServicePackageId();
            		downloadedContentToCheck = downloadedContentList;
            	}else{
            		servicePackageToCheck = downloadedBundleBeanParam.getServicePackageId();
            		downloadedContentToCheck = downloadedContentList.stream()
            				.filter(dc -> dc.getServicePackageId() == servicePackageToCheck)
            				.collect(Collectors.toList());
            	}
            	
            	ServicePackageExtension servicePackageExtension = profileDAO.getServicePackageMapper().getServicePackageExtensionByServicePackageIdAndProperty(
            			servicePackageToCheck, 
            			MusicSuiteConstants.SERVICE_PACKAGE_PROPERTY_RBT_COLLECTION_SIZE);
            	
            	if(servicePackageExtension != null){
            		long collectionSizeAllowed = Long.parseLong( servicePackageExtension.getValue1() );
            		int bundleSize = bundle.getBundleItemList().size();
            		
            		logger.info("Collection size allowed: {}, bundle size: {}", collectionSizeAllowed, bundleSize);
            		            		                	
                	if(downloadedContentList != null && (downloadedContentToCheck.size() + bundleSize) >= collectionSizeAllowed){
                		throw new CollectionFullException().set(ApiException.Metadata.VALID_VALUES, collectionSizeAllowed);
                	}
            	}else{
            		logger.warn("ServicePackageExtension not found for servicePackageId = {}, property = {}", 
            				profileExtension.getServicePackageId(), 
                			MusicSuiteConstants.SERVICE_PACKAGE_PROPERTY_RBT_COLLECTION_SIZE);
            	}
        	}
        }
        
        if((profileExtension == null || profileExtension.getServicePackageId() == -1) && !downloadedBundleBeanParam.getAutoSubscribe()){
        	throw new ProfileNotFoundException().set(ApiException.Metadata.MSISDN, msisdn);
        }

        if(downloadedBundleBeanParam.getGifterMsisdn() != null && !bundle.isGiftAllowed()){
        	throw new BundleNotAllowedAsGiftException()
            	.set(ApiException.Metadata.ID, bundle.getId());
        }

        if(renewalBeanParam.getExpiryDate() != null){

            Date expiryDate = DateConverter.convertStringToDateWithDateFormat(renewalBeanParam.getExpiryDate());

            if(!DateRangeValidator.isValidDateRange(new Date(), expiryDate)){
                throw new DateAlreadyPassedException()
                        .set(ApiException.Metadata.DATE, expiryDate);
            }

        }

        logger.info("Return from method: {}. {}",
        		new Object(){}.getClass().getEnclosingMethod().getName(), response);

        return response;

    }
    
    private List<Long> validateAndRetrieveMatchedCampaignIds(String referenceId, long msisdn, Long bundleId, int serviceId, boolean isRetriggerFromAutoSub)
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
			previousDownloadCount = this.profileDAO.getDownloadedBundleMapper().getArchiveCountByProfileMsisdnAndBundleId(
					msisdn, bundleId);
		}else{
			previousDownloadCount = this.profileDAO.getDownloadedBundleMapper().getArchiveCountByProfileMsisdnBundleIdAndCooldown(
					msisdn, bundleId, cooldownDuration);
		}
    	
		int matchedCampaignCount = 0;
    	List<Long> matchedCampaignsList = new ArrayList<>();
    	matchedCampaignsList.addAll(retrieveEligibleForCurated(referenceId, msisdn, bundleId, joinType));
    	matchedCampaignsList.addAll(retrieveEligibleForBundle(referenceId, msisdn, bundleId, joinType));
    	
		if(!matchedCampaignsList.isEmpty()) {
    		matchedCampaignCount = matchedCampaignsList.size();
    	}
		logger.info("Matched campaigns list: {}", matchedCampaignsList);
    	logger.info("Matched campaign count = {}, previous download count = {}", matchedCampaignCount, previousDownloadCount);
    	
    	boolean isEligibleForPromotion = (matchedCampaignCount > previousDownloadCount);
    	if(!isEligibleForPromotion){
			logger.info("User not eligible for promotion, msisdn = {}, bundleId = {}", msisdn, bundleId);
			if(previousDownloadCount > 0){
				// previously downloaded
				throw new NotEligibleException().set(ApiException.Metadata.ID, bundleId);
			}else if(!joinType.equals(MusicSuiteConstants.JOINTYPE_NEW)){
				// no eligible campaign MIGHT due to user not a new user
				throw new NotEligibleForUserException().set(ApiException.Metadata.ID, bundleId);
			}
			else{
				throw new NotEligibleException().set(ApiException.Metadata.ID, bundleId);
			}
		}
    	else{
			return matchedCampaignsList;
		}
    }

	private List<Long> retrieveEligibleForCurated(String referenceId, long msisdn, Long bundleId, String joinType)
			throws SQLException {
		Multimap<Long, Long> curatedIdToCampaignId = cmsAdapter.getEligibleCampaignBundleListId(referenceId, "" + msisdn, 20, "RBT_DOWNLOAD", joinType);
    	
    	List<Long> matchedCampaignsList = new ArrayList<>();
    	
    	List<CuratedListOfBundles> curatedList = coreDAO.getCuratedListOfBundlesMapper().getByBundleId(bundleId);
    	for (CuratedListOfBundles curatedListOfBundles : curatedList) {
    		java.util.Collection<Long> matchedCampaign = curatedIdToCampaignId.get(curatedListOfBundles.getId());
    		
    		if(matchedCampaign != null && !matchedCampaign.isEmpty()){
    			matchedCampaignsList.addAll(matchedCampaign);
    		}
		}
    	return matchedCampaignsList;
	}
	
	private List<Long> retrieveEligibleForBundle(String referenceId, long msisdn, Long bundleId, String joinType)
			throws SQLException {
		Multimap<Long, Long> bundleIdToCampaignId = cmsAdapter.getEligibleCampaignBundleId(referenceId, "" + msisdn, 20, "RBT_DOWNLOAD", joinType);
    	
    	return (List<Long>) bundleIdToCampaignId.get(bundleId);
	}
    
	private String determineUserJoinType(String referenceId, long msisdn, int serviceId) throws Exception {
		String joinType = MusicSuiteConstants.JOINTYPE_NEW;
		
		ProfileExtension profileExtension = this.profileDAO.getProfileExtensionMapper().getByProfileMsisdnAndServiceId(msisdn, serviceId);
		if(profileExtension != null){
			logger.info("Existing subscriber of serviceId {}, skip checking at UPS.", serviceId);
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
							if(subInfo.get("serviceBundleId") != null && upsServiceBundleIdList.contains( String.valueOf( subInfo.get("serviceBundleId") ))){
								String status = String.valueOf( subInfo.get("status") );
								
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
	
	private int queueDownload(String referenceId, long msisdn, 
			DownloadedBundleBeanParam downloadedBundleBeanParam, RenewalBeanParam renewalBeanParam, 
			long selectedCampaignId, int bundleDayLifeCycle) throws Exception {
		
		DownloadQueue downloadQueue = new DownloadQueue();
		downloadQueue.setReferenceId(referenceId);
		downloadQueue.setServiceCode("rbt"); // TODO to un-hardcode this 
		downloadQueue.setMsisdn(msisdn);
		downloadQueue.setBundleId(downloadedBundleBeanParam.getBundleId());
		downloadQueue.setDownloadType(DownloadQueue.DOWNLOAD_TYPE_BUNDLE);
		downloadQueue.setChargable(downloadedBundleBeanParam.getCharged() ? 1: 0);
		downloadQueue.setServicePackageId(downloadedBundleBeanParam.getServicePackageId());
		downloadQueue.setCampaignId(selectedCampaignId);
		if(renewalBeanParam.getRenewable() != null) {
			downloadQueue.setRenewable(renewalBeanParam.getRenewable() ? 1: 0);
		}
		if(renewalBeanParam.getDayLifecycle() != null){
			downloadQueue.setRenewalDayLifecycle(renewalBeanParam.getDayLifecycle());
		}else{
			downloadQueue.setRenewalDayLifecycle(bundleDayLifeCycle);
		}
		if(renewalBeanParam.getExpiryDate() != null){
			downloadQueue.setExpiryDate(
					DateConverter.convertStringToDateWithDateFormat(renewalBeanParam.getExpiryDate())); 
		} 
		if(downloadedBundleBeanParam.getChannelId() != null){
			downloadQueue.setChannelId(downloadedBundleBeanParam.getChannelId());
		}     		           		
		if(downloadedBundleBeanParam.getGifterMsisdn() != null && downloadedBundleBeanParam.getGifterMsisdn() != 0){
			downloadQueue.setGifterMsisdn(downloadedBundleBeanParam.getGifterMsisdn());
		}
		int queueId = profileDAO.getDownloadQueueMapper().insert(downloadQueue);
		if(queueId < 0){
			logger.error("Failed to queue download with autoSubscribe request.");
			throw new NotSuccessDownloadException()
				.set(ApiException.Metadata.ENTITY_NAME, Bundle.class.getSimpleName())
				.set(ApiException.Metadata.ID, downloadedBundleBeanParam.getBundleId());
		}
		return queueId;
	}
	
	@POST
	@Path("/cancel-pending-download")
	@Consumes(MediaType.APPLICATION_FORM_URLENCODED_VALUE)
    @ApiOperation("Cancel pending download request by MSISDN and Bundle ID, audit log and notification as failed download")
	public ApiResponse<Boolean> cancelPendingDownload(
			@ApiParam(required = true) @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
		    @ApiParam(required = true) @PathParam(MusicSuiteConstants.SERVICE_CODE) String serviceCode,
		    @ApiParam(required = true) @PathParam(MusicSuiteConstants.MSISDN) long msisdn,
            @ApiParam(required = true) @FormParam("bundleId") Long bundleId,
            @ApiParam(required = true) @BeanParam ErrorCodeBeanParam errorCodeBeanParam
	) throws Exception{
		
        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        "serviceCode=" + serviceCode,
                        "msisdn=" + msisdn,
                        "bundleId=" + bundleId,
                        errorCodeBeanParam.toString()
                ), ',')
        );
        
        UserTransactionAudit audit = UserTransactionAuditHelper.init(msisdn, ActionCode.DOWNLOAD_BUNDLE_ATTEMPT, "" + bundleId);
        httpServletRequest.setAttribute(MusicSuiteConstants.ATTR_AUDIT, audit);
        
        JsonRequest request = JsonRequestHelper.init(referenceId, msisdn, ActionCode.DOWNLOAD_BUNDLE_ATTEMPT);
        httpServletRequest.setAttribute(MusicSuiteConstants.ATTR_EVENT, request);
                
        ApiResponse<Boolean> response = new ApiResponse<>();
        
        audit.setServiceId(MusicSuiteConstants.SERVICE_MAP.get(serviceCode).getId());

        
        List<DownloadQueue> downloadQueueItems = this.profileDAO.getDownloadQueueMapper().getByMsisdnBundleIdAndRecordStatus(msisdn, bundleId, 0); // 0 - pending
        if(downloadQueueItems == null || downloadQueueItems.isEmpty()){
        	throw new IdNotExistedException().set(Metadata.ID, msisdn + "-" + bundleId);
        }
        
        DownloadQueue downloadQueueItemForAudit = downloadQueueItems.get(0);
        
    	audit.setChannel(MusicSuiteConstants.CHANNEL_ID_TO_CODE_MAP.get((long)downloadQueueItemForAudit.getChannelId()));
        audit.setServicePackageId(downloadQueueItemForAudit.getServicePackageId());
        audit.setCampaignId("" + downloadQueueItemForAudit.getCampaignId());
        
        int mappedUpsChannelId = UpsMappingHelper.getByChannelId(downloadQueueItemForAudit.getChannelId());
        request.params().setChannel(mappedUpsChannelId);
        request.params().getServiceParams().put("campaignId", downloadQueueItemForAudit.getCampaignId());
        
        
        // Assuming the data is correct for contentId and service code to log audit and send outgoing adapter
        Bundle auditBundle = this.coreDAO.getBundleMapper().getById(downloadQueueItemForAudit.getContentId());
        
        if(auditBundle != null) {
        	
        	
        	audit.setActionItemId("" + auditBundle.getId());
            audit.setActionItemName(auditBundle.getName());
            audit.setCpId(auditBundle.getContentProvider().getId().intValue());
//            audit.setMusicLabelId(auditBundle.getRecordLabel() == null ? -1 : auditBundle.getRecordLabel().getId().intValue());
            audit.setPriceId(auditBundle.getDownloadPrice().getId().intValue());
            audit.setPriceAmount(auditBundle.getDownloadPrice().getValue());
                       
            request.params().setServiceParam("" + auditBundle.getId());
            request.params().setServiceParam2(auditBundle.getName());
            request.params().setServiceParam4("" +auditBundle.getDownloadPrice().getValue());
            request.params().setServiceParam5("" +auditBundle.getRenewalPrice().getValue());
            
        	List<Translation> translationList = auditBundle.getTranslationList();
        	for (Translation translation : translationList) {
        		if(translation.getName() != null){
        		request.params().getServiceParams().put(
        				"bundleName-" + translation.getLanguage().getLanguageCode(), translation.getName());			
        		}
        	}
        }
        
        
        for (DownloadQueue downloadQueue : downloadQueueItems) {
        	logger.info("Cancelling DownloadQueue item: {}", downloadQueue);
        	int cancelledCount = this.profileDAO.getDownloadQueueMapper().updateDownloadQueueStatusById(downloadQueue.getId(), 3); // cancel
        	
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
    @Consumes(MediaType.APPLICATION_FORM_URLENCODED_VALUE)
    @ApiOperation("Download content bundle into collection. Response from this method is acknowledgement, not final result.")
    public ApiResponse<Boolean> insert(
            @ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.MSISDN) long msisdn,
            @BeanParam DownloadedBundleBeanParam downloadedBundleBeanParam,
            @BeanParam RenewalBeanParam renewalBeanParam,
            @BeanParam ErrorCodeBeanParam errorCodeBeanParam,
            @BeanParam StepdownInfoBeanParam stepdownInfoBeanParam
    ) throws Exception {

        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        "msisdn="+msisdn,
                        downloadedBundleBeanParam,
                        renewalBeanParam,
                        errorCodeBeanParam,
                        stepdownInfoBeanParam
                ), ',')
        );
        
        UserTransactionAudit audit = UserTransactionAuditHelper.init(msisdn, ActionCode.DOWNLOAD_BUNDLE_ATTEMPT,"" + downloadedBundleBeanParam.getBundleId());
        audit.setChannel(MusicSuiteConstants.CHANNEL_ID_TO_CODE_MAP.get(downloadedBundleBeanParam.getChannelId().longValue()));
    	audit.setServicePackageId(downloadedBundleBeanParam.getServicePackageId());
        httpServletRequest.setAttribute(MusicSuiteConstants.ATTR_AUDIT, audit);
        
        JsonRequest request = JsonRequestHelper.init(referenceId, msisdn, ActionCode.DOWNLOAD_BUNDLE_ATTEMPT); 
        int mappedUpsChannelId = UpsMappingHelper.getByChannelId(downloadedBundleBeanParam.getChannelId());
        request.params().setChannel(mappedUpsChannelId);
        request.params().getServiceParams().put("campaignId", downloadedBundleBeanParam.getCampaignId());
        httpServletRequest.setAttribute(MusicSuiteConstants.ATTR_EVENT, request);

        // Assuming the data is correct for bundleId for log audit and send outgoing adapter
        Bundle bundle = coreDAO.getBundleMapper().getById(downloadedBundleBeanParam.getBundleId());
        if(bundle != null) {
        	audit.setActionItemId("" + bundle.getId());
            audit.setActionItemName(bundle.getName());
            audit.setCpId(bundle.getContentProvider().getId().intValue());
        	audit.setPriceId(bundle.getDownloadPrice().getId().intValue());
            audit.setPriceAmount(bundle.getDownloadPrice().getValue());
            audit.setCampaignId("" + downloadedBundleBeanParam.getCampaignId());
            bundle.getBundleItemList().stream()
	        	.map(BundleItem::getContent).filter(Objects::nonNull)  // Possible null content & record label for Stream#map
	        	.map(Content::getRecordLabel).filter(Objects::nonNull) // When stream lists + findFirst, element has null, will NPE
	        	.map(RecordLabel::getId)
	        	.mapToInt(Long::intValue)
	        	.findFirst().ifPresent(audit::setMusicLabelId);
                
            request.params().setServiceParam("" + bundle.getId());
            request.params().setServiceParam2(bundle.getName());
            request.params().setServiceParam3(renewalBeanParam.getExpiryDate() != null ? renewalBeanParam.getExpiryDate() : "");
            request.params().setServiceParam4("" +bundle.getDownloadPrice().getValue());
            request.params().setServiceParam5("" +bundle.getRenewalPrice().getValue());
            request.params().getServiceParams().put("gifteeMsisdn", downloadedBundleBeanParam.getGifterMsisdn() != null ? msisdn : "");
            request.params().getServiceParams().put("renewalDayLifecycle", renewalBeanParam.getDayLifecycle() != null ? renewalBeanParam.getDayLifecycle() : "");
            request.params().getServiceParams().put("serviceParams7", renewalBeanParam.getDayLifecycle() != null ? renewalBeanParam.getDayLifecycle() : "");
        }

        ApiResponse<Boolean> response = new ApiResponse<>();
        response.setData(this.validateInsert(referenceId, msisdn, downloadedBundleBeanParam, renewalBeanParam, errorCodeBeanParam).getData());
    	
		ProfileExtension profileExtension = null;
    	int serviceId = -1;
		if(downloadedBundleBeanParam.getServicePackageId() != null) {
        	ServicePackage servicePackage = profileDAO.getServicePackageMapper().getServicePackageById(downloadedBundleBeanParam.getServicePackageId());
        	if(servicePackage != null){
        		serviceId = servicePackage.getServiceId();
    			profileExtension = profileDAO.getProfileExtensionMapper().getByProfileMsisdnAndServiceId(msisdn, servicePackage.getServiceId());
        	}
		}

		long selectedCampaignId = -1;
		if(MusicSuiteConstants.getValueBool("CMS_INTEGRATION")){
			selectedCampaignId = checkFocEligibility(referenceId, msisdn, downloadedBundleBeanParam, bundle, serviceId);	            
		}else{
			selectedCampaignId = downloadedBundleBeanParam.getCampaignId();
		}
		request.params().getServiceParams().put("campaignId", selectedCampaignId);
        audit.setCampaignId("" + selectedCampaignId);
        
        int languageId = this.retrieveLanguageIdFromHeader();
		boolean proceedDownload = true;
		if(profileExtension != null 
				&& profileExtension.getServicePackageId() != downloadedBundleBeanParam.getServicePackageId() 
				&& Boolean.TRUE.equals(downloadedBundleBeanParam.getAutoSubscribe())) {
			ServicePackageExtension subscriberSuperServicePackage = profileDAO.getServicePackageMapper().getServicePackageExtensionByServicePackageIdAndProperty(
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
			else {
				ServicePackageExtension switchUpsBundleConfig = profileDAO.getServicePackageMapper().getServicePackageExtensionByServicePackageIdAndProperty(
	    						profileExtension.getServicePackageId(), MusicSuiteConstants.SERVICE_PACKAGE_PROPERTY_SWITCH_UPS_BUNDLE_ON_UNMATCH_DOWNLOAD);
				if(switchUpsBundleConfig != null && "true".equalsIgnoreCase(switchUpsBundleConfig.getValue1())){
	    			logger.info("User's profile extension is not the matching servicePackageId, and it is not super package. Will queue download, will trigger switchBundle");
	    			int queueId = queueDownload(referenceId, msisdn, downloadedBundleBeanParam, renewalBeanParam, selectedCampaignId, bundle.getDayLifecycle());
	    			boolean success = this.upsServices.triggerSwitchUpsBundle(referenceId, msisdn, mappedUpsChannelId, profileExtension.getServicePackageId(), queueId, languageId);
    				if(!success) {
    					response.setData(false);
        				response.setMessage("Failed to trigger switchBundle. Content purchase not proceed.");	
    				}
	    			proceedDownload = false; // will not perform download immediately, but to queue the download for later processing
				}
				else{
	    			logger.info("User's profile extension is not the matching servicePackageId, and it is not super package. Will queue download, will trigger autoSubscribe");
	    			int queueId = queueDownload(referenceId, msisdn, downloadedBundleBeanParam, renewalBeanParam, selectedCampaignId, bundle.getDayLifecycle());
	    			boolean success = this.upsServices.triggerUpsSub(referenceId, msisdn, mappedUpsChannelId, profileExtension.getServicePackageId(), queueId, languageId);
        			if(!success) {
    					response.setData(false);
    					response.setMessage("Failed to trigger auto subscribe. Content purchase not proceed.");
    				}
	    			proceedDownload = false; // will not perform download immediately, but to queue the download for later processing
				}
			}
			
			// TODO purge pending download periodically
		}
		else if(profileExtension == null) {
			if(downloadedBundleBeanParam.getAutoSubscribe()){
	          	audit.setActionCode(ActionCode.DOWNLOAD_BUNDLE_POSTPONED_ATTEMPT.getCode());
	          	request = JsonRequestHelper.changeActionCode(ActionCode.DOWNLOAD_CONTENT_POSTPONED_ATTEMPT, request);
	    		logger.info("User not subscriber. Will queue download, will trigger autoSubscribe");
	    		int queueId = queueDownload(referenceId, msisdn, downloadedBundleBeanParam, renewalBeanParam, selectedCampaignId, bundle.getDayLifecycle());
	    		boolean success = this.upsServices.triggerUpsSub(referenceId, msisdn, mappedUpsChannelId, downloadedBundleBeanParam.getServicePackageId(), queueId, languageId);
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
        
        logger.info("proceedDownload: {}", proceedDownload);
        if(proceedDownload){

        	if(downloadedBundleBeanParam.getGifterMsisdn() != null && downloadedBundleBeanParam.getGifterMsisdn() > 0){
            	request = downloadBundle(referenceId, msisdn, downloadedBundleBeanParam,
						renewalBeanParam, errorCodeBeanParam, stepdownInfoBeanParam, audit, request, bundle, profileExtension,
						selectedCampaignId, ActionCode.RECEIVE_GIFT);
            }
            else {
            	downloadBundle(referenceId, msisdn, downloadedBundleBeanParam,
						renewalBeanParam, errorCodeBeanParam, stepdownInfoBeanParam, audit, request, bundle, profileExtension,
						selectedCampaignId, ActionCode.DOWNLOAD_BUNDLE);
            }
//        	request = downloadBundle(referenceId, msisdn, downloadedBundleBeanParam, renewalBeanParam,
//					errorCodeBeanParam, stepdownInfoBeanParam, audit, request, bundle, response, profileExtension);
        }
        
        

        UserTransactionAuditHelper.setResult(audit, response);
        JsonRequestHelper.setResult(request, response);

        logger.info("Return from method: {}. {}",
        		new Object(){}.getClass().getEnclosingMethod().getName(), response);

        return response;

    }

	private JsonRequest downloadBundle(String referenceId, long msisdn,
			DownloadedBundleBeanParam downloadedBundleBeanParam, RenewalBeanParam renewalBeanParam,
			ErrorCodeBeanParam errorCodeBeanParam, StepdownInfoBeanParam stepdownInfoBeanParam,
			UserTransactionAudit audit, JsonRequest request, Bundle bundle,
			ProfileExtension profileExtension, long selectedCampaignId, ActionCode actionCode) throws SQLException, Exception {
		if(downloadedBundleBeanParam.getCharged() != null){
		    bundle.setCharged(downloadedBundleBeanParam.getCharged());
		}

		if(renewalBeanParam.getRenewable() != null){
		    bundle.setRenewable(renewalBeanParam.getRenewable());
		}

		if(renewalBeanParam.getDayLifecycle() != null){
		    bundle.setDayLifecycle(renewalBeanParam.getDayLifecycle());
		}
		
		Date reminderDate = null;
		Date expiryDate = null;
		ServicePackageExtension servicePackageExtension = 
					profileDAO.getServicePackageMapper().getServicePackageExtensionByServicePackageIdAndProperty(
							downloadedBundleBeanParam.getServicePackageId(), "rbt.reminder.offset.day");	
		if(renewalBeanParam.getExpiryDate() != null){
		    expiryDate = DateConverter.convertStringToDateWithDateFormat(renewalBeanParam.getExpiryDate());
		    if(servicePackageExtension != null && renewalBeanParam.getRenewable() == true){
		    	request.params().setServiceParam3(DateConverter.convertDateToStringWithUpsDateTimeFormat(expiryDate));
		    	Calendar calendar = Calendar.getInstance();
		        calendar.setTime(expiryDate);
				// Minus date
		        calendar.add(Calendar.DATE, -Integer.parseInt(servicePackageExtension.getValue1()));
		        reminderDate = calendar.getTime();
			}
		}
		else {

		    if(bundle.getDayLifecycle() != null){
		        Calendar calendar = Calendar.getInstance();
		        calendar.setTime(new Date());
		        calendar.add(Calendar.DATE, bundle.getDayLifecycle());
		        expiryDate = calendar.getTime();
		        request.params().setServiceParam3(DateConverter.convertDateToStringWithUpsDateTimeFormat(expiryDate));
				
				if(servicePackageExtension != null && renewalBeanParam.getRenewable() == true){
					// Minus date
		            calendar.add(Calendar.DATE, -Integer.parseInt(servicePackageExtension.getValue1()));
		            reminderDate = calendar.getTime();
				}
		    }

		}

		Channel channel = MusicSuiteConstants.DEFAULT_CHANNEL;
		if(downloadedBundleBeanParam.getChannelId() != null){
		    channel = coreDAO.getChannelMapper().getByIdWithCache(downloadedBundleBeanParam.getChannelId());
		}

		DownloadedBundle downloadedBundle = new DownloadedBundleBuilder.Builder(msisdn, bundle)
				.withGifterMsisdn(downloadedBundleBeanParam.getGifterMsisdn())
				.withChannel(channel)
				.withReminderDate(reminderDate)
				.withExpiryDate(expiryDate)
				.build();
		audit.setTransactionId(downloadedBundle.getTransactionId());
		audit.setDurationInDay(bundle.getDayLifecycle());
		if(audit.getCampaignId() != null){
			downloadedBundle.setCampaignId(Integer.parseInt(audit.getCampaignId()));
		}
		
		boolean isOriginalPrice = downloadedBundleServices.processStepdownDownloadAttempt(referenceId, downloadedBundle, bundle,
	    		actionCode == ActionCode.RECEIVE_GIFT ? ActionCode.RECEIVE_GIFT_ATTEMPT : ActionCode.DOWNLOAD_BUNDLE_ATTEMPT,
	    		stepdownInfoBeanParam, audit, request);
	    
		Price p = null;
	    // Overwrite download price based on stepdownDownloadPriceId if present
 		if(stepdownInfoBeanParam.getPriceId() != null) {
 			p = coreDAO.getPriceMapper().getById(stepdownInfoBeanParam.getPriceId());
 			if(p != null) {
 				downloadedBundle.setDownloadPrice(p);
 				downloadedBundle.setDownloadPriceValue(p.getValue());
 				downloadedBundle.setDownloadPriceDescription(p.getDescription());
 				audit.setPriceId(p.getId().intValue());
 				audit.setPriceAmount(p.getValue());				
 			}
 		}
 		audit.setOriginalPrice(isOriginalPrice);
 		
 		request.params().setServiceParam4(String.valueOf(downloadedBundle.getDownloadPriceValue()));
 		request.params().getServiceParams().put("isOriginalPrice", "" + isOriginalPrice);
 		
		if(errorCodeBeanParam.getErrorCode() != null){
		    downloadedBundle.setErrorCode(errorCodeBeanParam.getErrorCode());
		    downloadedBundle.setErrorDescription(errorCodeBeanParam.getErrorDescription());
		    logger.info("Charging is skipped because already have error code for downloaded bundle: {}", downloadedBundle);
		}
		else {
		    //if error code is null, allow it to be updated later
		    if(!bundle.isCharged() || MusicSuiteConstants.DOWNLOADED_BUNDLE_SKIP_CHARGING){
		    	// if charged = false, means redeem
            	audit.setPriceId(100);
            	audit.setPriceAmount(0);
            	request.params().setServiceParam4("" + 0);
		        downloadedBundle.setErrorCode(ErrorCode.SUCCESS.getValue());
		        downloadedBundle.setErrorDescription(null);
		        logger.info("Charging is skipped because charge flag is turned off for downloaded bundle: {}", downloadedBundle);
		    }
		}

		logger.info("Inserting downloaded bundle: {}", downloadedBundle);

		profileDAO.getDownloadedBundleMapper().insert(downloadedBundle);

	

	    List<BundleItem> bundleItemList;

	    if(downloadedBundleBeanParam.getBundleItemIds() == null){
	        bundleItemList = bundle.getDefaultBundleItemList();
	    }
	    else {
	        bundleItemList = bundleItemBatchExtractor.extractIds(downloadedBundleBeanParam.getBundleItemIds());
	    }

	    if(downloadedBundleBeanParam.getServicePackageId() == null  || downloadedBundleBeanParam.getServicePackageId() == 0){
	    	downloadedBundleBeanParam.setServicePackageId(commonServices.defaultServicePackageIdForBundle);
	    }
    
	    for(BundleItem bi : bundleItemList){
	    	audit.setServiceId(bi.getService().getId());
	    	
	    	// TODO this is originally meant for only download the content of a particular service, temporary disabled
//                    	profileExtension = 
//                    			this.profileDAO.getProfileExtensionMapper().getByProfileMsisdnAndServiceId(msisdn, bi.getService().getId());
	    	
	    	if(profileExtension == null && downloadedBundleBeanParam.getCharged()) {
	            // Reset action code to DOWNLOAD_CONTENT_POSTPONED_ATTEMPT if non Sub, autoSubscribe == true
	          	audit.setActionCode(ActionCode.DOWNLOAD_BUNDLE_POSTPONED_ATTEMPT.getCode());
	          	request = JsonRequestHelper.changeActionCode(ActionCode.DOWNLOAD_BUNDLE_POSTPONED_ATTEMPT, request);
	    	}
	    	
	    	DownloadedContent downloadedContent = new DownloadedContentBuilder.Builder(msisdn, bi.getContent())
	    			.withGifterMsisdn(downloadedBundleBeanParam.getGifterMsisdn())
	    			.withBundle(bundle)
	    			.withChannel(channel)
	    			.withReminderDate(reminderDate)
	    			.withExpiryDate(expiryDate)
	    			.withService(bi.getService())
	    			.build();
	    	
	        downloadedContent.setTransactionId(downloadedBundle.getTransactionId());
	        downloadedContent.setErrorCode(downloadedBundle.getErrorCode());
	        downloadedContent.setErrorDescription(downloadedBundle.getErrorDescription());
	        downloadedContent.setServicePackageId(downloadedBundleBeanParam.getServicePackageId());
	        if(p != null) {
	        	downloadedBundle.setDownloadPrice(p);
				downloadedBundle.setDownloadPriceValue(p.getValue());
				downloadedBundle.setDownloadPriceDescription(p.getDescription());	
	        }
	        
	        if(audit.getCampaignId() != null){
	        	downloadedContent.setCampaignId(Integer.parseInt(audit.getCampaignId()));
	        }
	        
	        logger.info("Inserting downloaded content: {}",downloadedContent);

	        profileDAO.getDownloadedContentMapper().insert(downloadedContent);

	        if(downloadedContent.getErrorCode() != null
                    && downloadedContent.getErrorCode() == ErrorCode.SUCCESS.getValue()){
            	
                // Finalize action code to DOWNLOAD_BUNDLE if no charging is done
            	audit.setActionCode(ActionCode.DOWNLOAD_BUNDLE.getCode());
              	request = JsonRequestHelper.changeActionCode(ActionCode.DOWNLOAD_BUNDLE, request);
                logger.info("Activating downloaded content: {}",downloadedContent);

                profileDAO.getDownloadedContentMapper().activate(downloadedContent);
                
                Collection collection = new Collection();
                collection.setProfileMsisdn(msisdn);
                collection.setDownloadedContent(downloadedContent);
                collection.setServiceId(bi.getService().getId());
                collection.setEnabled(true);
                collection.setCopyAllowed(bi.getService().isCopyAllowed());
                collection.setServicePackageId(downloadedBundleBeanParam.getServicePackageId());

                logger.info("Inserting collection: {}",collection);

                profileDAO.getCollectionMapper().insert(collection);

                this.collectionMonitoringLogger.info("BUNDLE-DOWNLOAD, {}, {}, {}", 
            			msisdn, downloadedContent.getContent().getId(), downloadedBundleBeanParam.getServicePackageId());

            }

	    }
	    
        if(downloadedBundle.getErrorCode() == null){

            ChargingQueue chargingQueue = new ChargingQueue();
            chargingQueue.setProfileMsisdn(msisdn);
            chargingQueue.setTransactionId(downloadedBundle.getTransactionId());
            Price price = coreDAO.getPriceMapper().getById(downloadedBundle.getDownloadPrice().getId());
            
            chargingQueue.setExternalBillId(price.getExternalId());
            
            chargingQueue.setActionCode(UpsMappingHelper.mapActionCode(ActionCode.DOWNLOAD_BUNDLE.getCode()));
            chargingQueue.setDownloadedBundleId(downloadedBundle.getId());
            chargingQueue.setPriceId(downloadedBundle.getDownloadPrice().getId());
            chargingQueue.setPriceDescription(downloadedBundle.getDownloadPriceDescription());
            chargingQueue.setPriceValue(downloadedBundle.getDownloadPriceValue());
            chargingQueue.setChannel(MusicSuiteConstants.CHANNEL_ID_TO_CODE_MAP.get(downloadedBundleBeanParam.getChannelId().longValue()));
            chargingQueue.setCampaignId(audit.getCampaignId() != null ? Integer.parseInt(audit.getCampaignId()) : null);
			Optional.ofNullable(httpServletRequest.getHeader(MusicSuiteConstants.HEADER_LANG)).ifPresent(languageStr -> {
				chargingQueue.setReserved3(!languageStr.isEmpty() ? languageStr : null);
			});
			chargingQueue.setReserved5("" + isOriginalPrice); // reserved_4 for gifter msisdn
			chargingQueue.setReserved2("" + audit.getDurationInDay()); // ensure duration of attempt and callback based on same duration

            logger.info("Inserting charging queue: {}", chargingQueue);

            profileDAO.getChargingQueueMapper().insert(chargingQueue);

            
        	Profile profile = profileDAO.getProfileMapper().getByMsisdn(msisdn);
        	ChargingHelper chargingHelperObj = new ChargingHelper.Builder(referenceId)
        		.withRequestId(chargingQueue.getTransactionId())
        		.withMsisdn(msisdn)
        		.withActionCode(UpsMappingHelper.mapActionCode(ActionCode.DOWNLOAD_BUNDLE.getCode()))
        		.withPriceValue(downloadedBundle.getDownloadPriceValue())
        		.withPriceDescription(downloadedBundle.getDownloadPriceDescription())
        		.withBillId(chargingQueue.getExternalBillId())
        		.withItemId("" + bundle.getId())
        		.withItemDesc(bundle.getName())
        		.withAdditionalData1(bundle.getDefaultBundleItemList() == null || 
    				bundle.getDefaultBundleItemList().get(0) == null || 
        			bundle.getDefaultBundleItemList().get(0).getContent() == null || 
        			bundle.getDefaultBundleItemList().get(0).getContent().getRecordLabel() == null || 
        			bundle.getDefaultBundleItemList().get(0).getContent().getRecordLabel().getName() == null
        			? "NA" : bundle.getDefaultBundleItemList().get(0).getContent().getRecordLabel().getName())
        		.withAdditionalData2(bundle.getContentProvider().getCpCode() != null ? bundle.getContentProvider().getCpCode() : null)
        		.withAdditionalData3("" + UpsMappingHelper.getByChannelId(downloadedBundleBeanParam.getChannelId()))
        		.withAdditionalData4("" + profile.getSubType())	
        		.build();
        	
        	Boolean chargingResponse = ChargingHelper.forwardForCharging(chargingHelperObj);                        
            logger.info("Response from charging helper: {}", chargingResponse);

            if(chargingResponse == true){
                profileDAO.getChargingQueueMapper().markAsSuccess(chargingQueue);
            }
            else {
                profileDAO.getChargingQueueMapper().markAsFailed(chargingQueue);
            }
        }
        else if(downloadedBundle.getErrorCode() != null
                && downloadedBundle.getErrorCode() == ErrorCode.SUCCESS.getValue()){
            logger.info("Activating downloaded bundle: {}",downloadedBundle);
            profileDAO.getDownloadedBundleMapper().activate(downloadedBundle);
        }
		    
		
		return request;
	}

	private long checkFocEligibility(String referenceId, long msisdn,
			DownloadedBundleBeanParam downloadedBundleBeanParam, Bundle bundle, int serviceId)
			throws Exception {
		// TODO check free download eligibility 
		long selectedCampaignId = -1;
		if(downloadedBundleBeanParam.getCharged() && bundle.getDownloadPrice().getValue() == 0){
			logger.info("Download price is zero with charge flag on, is Promotional download. Checking eligibility");
			
			List<Long> matchedCampaignsList = this.validateAndRetrieveMatchedCampaignIds(
					referenceId, msisdn, downloadedBundleBeanParam.getBundleId(), serviceId, downloadedBundleBeanParam.getIsRetriggerAfterAutoSub());
			
			Assert.notEmpty(matchedCampaignsList, "matchedCampaignsList must not be empty after validation pass.");
			
			if(downloadedBundleBeanParam.getCampaignId() != -1){
				if(matchedCampaignsList.contains(downloadedBundleBeanParam.getCampaignId())){
					selectedCampaignId = downloadedBundleBeanParam.getCampaignId();
				}else{
					logger.info("User not eligible for specific promotion, msisdn = {}, bundleId = {}, campaignId = {}", msisdn, bundle.getId(), downloadedBundleBeanParam.getCampaignId());
					
					throw new NotEligibleException().set(ApiException.Metadata.ID, bundle.getId());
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
    @Path("/{downloadedBundleId}/validate")
    public ApiResponse<Boolean> validateUpdate(
            @ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.MSISDN) long msisdn,
            @ApiParam(required = true)
            @PathParam("downloadedBundleId") long downloadedBundleId,
            @ApiParam(required = false)
            @FormParam("renewalPriceId") Long renewalPriceId,
            @BeanParam RenewalBeanParam renewalBeanParam
    ) throws Exception {

        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        "msisdn="+msisdn,
                        "downloadedBundleId="+downloadedBundleId,
                        "renewalPriceId="+renewalPriceId,
                        renewalBeanParam.toString()
                ), ',')
        );

        ApiResponse<Boolean> response = new ApiResponse<>();
        response.setData(true);

        DownloadedBundle downloadedBundle = profileDAO.getDownloadedBundleMapper().getByProfileMsisdnAndId(msisdn, downloadedBundleId);

        if(downloadedBundle == null){
            throw new IdNotExistedException()
                    .set(ApiException.Metadata.ENTITY_NAME, DownloadedBundle.class.getSimpleName())
                    .set(ApiException.Metadata.ID, downloadedBundleId);
        }
        
        if(downloadedBundle.getErrorCode() == null){
            throw new ChargingCallbackDownloadNotYetReceivedException()
                    .set(ApiException.Metadata.ENTITY_NAME, DownloadedBundle.class.getSimpleName())
                    .set(ApiException.Metadata.ID, downloadedBundleId);
        }

        if(downloadedBundle.getErrorCode() != ErrorCode.SUCCESS.getValue()){
            throw new NotSuccessDownloadException()
                    .set(ApiException.Metadata.ENTITY_NAME, DownloadedBundle.class.getSimpleName())
                    .set(ApiException.Metadata.ID, downloadedBundleId);
        }

        if(renewalPriceId != null){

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

        if(renewalBeanParam.getExpiryDate() != null){

            Date expiryDate = DateConverter.convertStringToDateWithDateFormat(renewalBeanParam.getExpiryDate());

            if(!DateRangeValidator.isValidDateRange(new Date(), expiryDate)){
                throw new DateAlreadyPassedException()
                        .set(ApiException.Metadata.DATE, expiryDate);
            }

        }

        logger.info("Return from method: {}. {}",
        		new Object(){}.getClass().getEnclosingMethod().getName(), response);

        return response;

    }

    @PUT
    @Consumes(MediaType.APPLICATION_FORM_URLENCODED_VALUE)
    @Path("/{downloadedBundleId}")
    public ApiResponse<Boolean> update(
            @ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.MSISDN) long msisdn,
            @ApiParam(required = true)
            @PathParam("downloadedBundleId") long downloadedBundleId,
            @ApiParam(required = false)
            @FormParam("renewalPriceId") Long renewalPriceId,
            @BeanParam RenewalBeanParam renewalBeanParam
    ) throws Exception {

        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        "msisdn="+msisdn,
                        "downloadedBundleId="+downloadedBundleId,
                        "renewalPriceId="+renewalPriceId,
                        renewalBeanParam.toString()
                ), ',')
        );

        ApiResponse<Boolean> response = new ApiResponse<>();
        response.setData(this.validateUpdate(referenceId, msisdn, downloadedBundleId, renewalPriceId, renewalBeanParam).getData());

        if(response.getData() == true){

            DownloadedBundle downloadedBundle = profileDAO.getDownloadedBundleMapper().getByProfileMsisdnAndId(msisdn, downloadedBundleId);

            if(renewalPriceId != null){
                downloadedBundle.getRenewalPrice().setId(renewalPriceId);
            }

            if(renewalBeanParam.getRenewable() != null){
                downloadedBundle.setRenewable(renewalBeanParam.getRenewable());
            }

            downloadedBundle.setDayLifecycle(renewalBeanParam.getDayLifecycle());
            downloadedBundle.setExpiryDate(DateConverter.convertStringToDateWithDateFormat(renewalBeanParam.getExpiryDate()));

            logger.info("Updating downloaded bundle: {}",downloadedBundle);

            int updated = profileDAO.getDownloadedBundleMapper().update(downloadedBundle);

            response.setData(updated > 0);

        }

        logger.info("Return from method: {}. {}",
        		new Object(){}.getClass().getEnclosingMethod().getName(), response);

        return response;

    }

    @PUT
    @Consumes(MediaType.APPLICATION_FORM_URLENCODED_VALUE)
    @Path("/{downloadedBundleId}/callback")
    public ApiResponse<Boolean> callback(
            @ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.MSISDN) long msisdn,
            @ApiParam(required = true)
            @PathParam("downloadedBundleId") long downloadedBundleId,
            @ApiParam(required = true)
            @FormParam("transactionId") String transactionId,
            @ApiParam(required = false, value="Campaign ID (for logging purpose only)")
            @FormParam("campaignId") @DefaultValue(value="-1") Long campaignId, 
            @BeanParam ErrorCodeBeanParam errorCodeBeanParam
    ) throws Exception {

        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        "msisdn="+msisdn,
                        "downloadedBundleId="+downloadedBundleId,
                        "transactionId="+transactionId,
                        "campaignId="+campaignId,
                        errorCodeBeanParam.toString()
                ), ',')
        );
        
        UserTransactionAudit audit = UserTransactionAuditHelper.init(msisdn, ActionCode.DOWNLOAD_BUNDLE,"" + downloadedBundleId);
        audit.setTransactionId(transactionId);
        audit.setCampaignId("" + campaignId);
        httpServletRequest.setAttribute(MusicSuiteConstants.ATTR_AUDIT, audit);
        
        JsonRequest request = JsonRequestHelper.init(referenceId, msisdn, ActionCode.DOWNLOAD_BUNDLE);
        httpServletRequest.setAttribute(MusicSuiteConstants.ATTR_EVENT, request);
        
        int channelId = MusicSuiteConstants.DEFAULT_CHANNEL.getId().intValue();
        ChargingQueue chargingQueue = profileDAO.getChargingQueueMapper().getByProfileMsisdnAndTransactionId(msisdn, transactionId);
        if(chargingQueue != null) {
        	channelId = MusicSuiteConstants.CHANNEL_CODE_TO_ID_MAP.getOrDefault(chargingQueue.getChannel(), MusicSuiteConstants.DEFAULT_CHANNEL.getId()).intValue();
        	
        	audit.setChannel(chargingQueue.getChannel());
        	audit.setDurationInDay(Integer.parseInt(chargingQueue.getReserved2()));
            int mappedUpsChannelId = UpsMappingHelper.getByChannelCode(chargingQueue.getChannel());
            request.params().setChannel(mappedUpsChannelId);
            request.params().getServiceParams().put("isOriginalPrice",  chargingQueue.getReserved5());
            request.params().setLanguage(chargingQueue.getReserved3() != null ? 
            		Integer.parseInt(chargingQueue.getReserved3()) : null);
            
            request.params().getServiceParams().put("downloadDayLifecycle",  chargingQueue.getReserved2());
            request.params().getServiceParams().put("serviceParams7", chargingQueue.getReserved2());
            
            msisdn = chargingQueue.getReserved4() != null ? 
            		profileDAO.getProfileMapper().getById(Long.parseLong(chargingQueue.getReserved4())).getMsisdn() : msisdn;
            audit.setProfileMsisdn(msisdn);
            request.getHeader().setMsid(""+msisdn);
        }
       
        ApiResponse<Boolean> response = new ApiResponse<>();
        response.setData(false);
        
        DownloadedBundle selected = profileDAO.getDownloadedBundleMapper().getByTransactionId(transactionId);

        if(selected != null && selected.getErrorCode() == null && errorCodeBeanParam.getErrorCode() != null){

        	Bundle auditBundle = coreDAO.getBundleMapper().getById(selected.getBundle().getId());
            
            audit.setActionItemId("" + auditBundle.getId());
            audit.setActionItemName(auditBundle.getName());
            audit.setCpId(auditBundle.getContentProvider().getId().intValue());
            audit.setServiceId(auditBundle.getDefaultBundleItemList().get(0).getService().getId());
            audit.setCampaignId("" + campaignId);
            Price downloadPrice = coreDAO.getPriceMapper().getById(selected.getDownloadPrice().getId());
            Price renewalPrice = coreDAO.getPriceMapper().getById(selected.getRenewalPrice().getId());
        	audit.setPriceId(downloadPrice.getId().intValue());
            audit.setPriceAmount(downloadPrice.getValue());
            auditBundle.getBundleItemList().stream()
            	.map(BundleItem::getContent).filter(Objects::nonNull)
	        	.map(Content::getRecordLabel).filter(Objects::nonNull)
	        	.map(RecordLabel::getId)
	        	.mapToInt(Long::intValue)
	        	.findFirst().ifPresent(audit::setMusicLabelId);
            
            request.params().setServiceParam("" + auditBundle.getId());
            request.params().setServiceParam2(auditBundle.getName());
            request.params().setServiceParam3(DateConverter.convertDateToStringWithUpsDateTimeFormat(selected.getExpiryDate()));
            request.params().setServiceParam4("" + downloadPrice.getValue());
            request.params().setServiceParam5("" + renewalPrice.getValue());
        	request.params().getServiceParams().put("serviceParams7", selected.getDayLifecycle() != null ? selected.getDayLifecycle() : "");
        	request.params().getServiceParams().put("campaignId", campaignId);
        	
        	List<Translation> translationList = auditBundle.getTranslationList();
        	for (Translation translation : translationList) {
				if(translation.getName() != null && !translation.getName().isEmpty()){
					request.params().getServiceParams().put("bundleName-" + translation.getLanguage().getLanguageCode(), translation.getName());
				}
			}

            selected.setErrorCode(errorCodeBeanParam.getErrorCode());
            selected.setErrorDescription(errorCodeBeanParam.getErrorDescription());

            logger.info("Callback update downloaded bundle: {}",selected);

            profileDAO.getDownloadedBundleMapper().callbackUpdate(selected);

            populateBundleContents(msisdn, audit, selected);

            if(selected.getErrorCode() != null
                    && selected.getErrorCode() == ErrorCode.SUCCESS.getValue()){
                
                logger.info("Activating downloaded bundle: {}" , selected);

                profileDAO.getDownloadedBundleMapper().activate(selected);

            }else{
            	ResponseProperties responseProperties = ResponseCodeMapper.retrieveByErrorCode(errorCodeBeanParam.getErrorCode());
            	response.setCode(responseProperties.getCode());
            	response.setMessage(responseProperties.getMsg());
            	
            	if(selected.getErrorCode() == ErrorCode.CHARGING_LOW_BALANCE.getValue()) {
            		
            		downloadedBundleServices.processStepdownDownloadCallback(referenceId, selected,
            				selected.getGifterMsisdn() != null ? ActionCode.GIFT_INSERTION : ActionCode.DOWNLOAD_BUNDLE,
            				channelId, chargingQueue, audit, request);
            	}
            	
            	request.params().getEventResult().setResultCode(""+errorCodeBeanParam.getErrorCode());

            	if(MusicSuiteConstants.getValueBool("KEEP_CHARGE_FAILED_CONTENT_AND_BUNDLE")){
            		logger.info("KEEP_CHARGE_FAILED_CONTENT_AND_BUNDLE is true, flagging bundle as suspended and expired today");
            		
            		Calendar reminder = Calendar.getInstance();
            		reminder.setTime(new Date());
            		reminder.add(Calendar.DATE, -1);
            		
            		selected.setActivationStatus(ActivationStatus.SUSPENDED);
            		selected.setExpiryDate(new Date());
            		selected.setReminderDate(reminder.getTime());
            		
            		profileDAO.getDownloadedBundleMapper().update(selected);                        		
            		profileDAO.getDownloadedBundleMapper().suspend(selected);                        	
            		logger.info("Downloaded bundle updated: {}", selected);
            		
            		request.params().getServiceParams().put("keepChargedFailedContent", true);
            	}else{
                    profileDAO.getDownloadedBundleMapper().deleteByProfileMsisdnAndId(msisdn, selected.getId());
                    profileDAO.getDownloadedContentMapper().deleteByProfileMsisdnAndBundleId(msisdn, selected.getBundle().getId());
                    logger.info("Downloaded bundle deleted: {}", selected);
            	}
            }
        }
        
        UserTransactionAuditHelper.setResult(audit, response);
        JsonRequestHelper.setResult(request, response);

        logger.info("Return from method: {}. {}",
        		new Object(){}.getClass().getEnclosingMethod().getName(), response);

        return response;

    }

	private void populateBundleContents(long msisdn, UserTransactionAudit audit, DownloadedBundle selected)
			throws SQLException {
		List<DownloadedContent> downloadedContentList = profileDAO.getDownloadedContentMapper().getByProfileMsisdnAndBundleId(msisdn, selected.getBundle().getId());

		Map<Integer, Service> serviceIdMap = MusicSuiteConstants.SERVICE_MAP.values().stream()
		        .collect(Collectors.toMap(s -> s.getId(), s -> s));

		for(DownloadedContent dc : downloadedContentList){
			audit.setServiceId(dc.getServiceId());
			audit.setServicePackageId(dc.getServicePackageId());

		    dc.setErrorCode(selected.getErrorCode());
		    dc.setErrorDescription(selected.getErrorDescription());

		    logger.info("Callback update downloaded content: {}", selected);

		    profileDAO.getDownloadedContentMapper().callbackUpdate(dc);

	        if(selected.getErrorCode() != null
	                && selected.getErrorCode() == ErrorCode.SUCCESS.getValue()){

	            logger.info("Activating downloaded content: {}", dc);            
	            profileDAO.getDownloadedContentMapper().activate(dc);            

	        }else{
	        	logger.info("Suspending downloaded content: {}", dc);            
	            profileDAO.getDownloadedContentMapper().suspend(dc);            
	            
	        }
	        
            Collection collection = new Collection();
            collection.setProfileMsisdn(msisdn);
            collection.setDownloadedContent(dc);
            collection.setServicePackageId(dc.getServicePackageId());
            collection.setServiceId(dc.getServiceId());
            collection.setEnabled(true);
            collection.setCopyAllowed(serviceIdMap.get(dc.getServiceId()).isCopyAllowed());

            logger.info("Inserting collection: {}", collection);

            profileDAO.getCollectionMapper().insert(collection);

            this.collectionMonitoringLogger.info("BUNDLE-DOWNLOAD, {}, {}, {}", 
        			msisdn, dc.getContent().getId(), dc.getServicePackageId());
		}
	}

    @PUT
    @Path("/{downloadedBundleId}/deactivate")
    public ApiResponse<Boolean> deactivate(
            @ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.MSISDN) long msisdn,
            @ApiParam(required = true)
            @PathParam("downloadedBundleId") long downloadedBundleId
    ) throws Exception {

        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        "msisdn="+msisdn,
                        "downloadedBundleId="+downloadedBundleId
                ), ',')
        );
        
        ApiResponse<Boolean> response = new ApiResponse<>();
        response.setData(false);
        
        // If download bundle already deactivated, no need repeatedly log audit & send SMS
        DownloadedBundle selected = profileDAO.getDownloadedBundleMapper().getByProfileMsisdnAndId(msisdn, downloadedBundleId);
        
        if(selected != null && selected.getActivationStatus().getValue() != 0) {
        	UserTransactionAudit audit = UserTransactionAuditHelper.init(msisdn, ActionCode.DEACTIVATE_BUNDLE,"" + downloadedBundleId);
            httpServletRequest.setAttribute(MusicSuiteConstants.ATTR_AUDIT, audit);
            
            JsonRequest request = JsonRequestHelper.init(referenceId, msisdn, ActionCode.DEACTIVATE_BUNDLE);
            
            httpServletRequest.setAttribute(MusicSuiteConstants.ATTR_EVENT, request);

            if(selected.getErrorCode() != null
                    && selected.getErrorCode() == ErrorCode.SUCCESS.getValue()){
            	
            	Bundle auditBundle = coreDAO.getBundleMapper().getById(selected.getBundle().getId());
            	
                audit.setActionItemId("" + auditBundle.getId());
                audit.setActionItemName(auditBundle.getName());
                audit.setCpId(auditBundle.getContentProvider().getId().intValue());
                
                request.params().setServiceParam("" + auditBundle.getId());
                request.params().setServiceParam2(auditBundle.getName());

                logger.info("Deactivating downloaded bundle: {}",selected);

                int updated = profileDAO.getDownloadedBundleMapper().deactivate(selected);

                if(updated > 0){

                    List<DownloadedContent> downloadedContentList = profileDAO.getDownloadedContentMapper().getByProfileMsisdnAndBundleId(msisdn, selected.getBundle().getId());

                    for(DownloadedContent dc : downloadedContentList) {
                    	
                    	ServicePackage auditServicePackage = profileDAO.getServicePackageMapper().getServicePackageById(dc.getServicePackageId());
                    	audit.setServiceId(auditServicePackage != null ? auditServicePackage.getServiceId() : 0);
                        audit.setServicePackageId(dc.getServicePackageId());

                        logger.info("Deactivating downloaded content: {}",dc);

                        updated = profileDAO.getDownloadedContentMapper().deactivate(dc);

                        if (updated <= 0) {
                            break;
                        }


                    }

                }

                response.setData(updated > 0);

            }
            UserTransactionAuditHelper.setResult(audit, response); 
            JsonRequestHelper.setResult(request, response);
        }

        logger.info("Return from method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(), response);

        return response;

    }

    @PUT
    @Path("/{downloadedBundleId}/activate")
    public ApiResponse<Boolean> activate(
            @ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.MSISDN) long msisdn,
            @ApiParam(required = true)
            @PathParam("downloadedBundleId") long downloadedBundleId
    ) throws Exception {

        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        "msisdn="+msisdn,
                        "downloadedBundleId="+downloadedBundleId
                ), ',')
        );
        
        UserTransactionAudit audit = UserTransactionAuditHelper.init(msisdn, ActionCode.ACTIVATE_BUNDLE,"" + downloadedBundleId);
        httpServletRequest.setAttribute(MusicSuiteConstants.ATTR_AUDIT, audit);
        
        JsonRequest request = JsonRequestHelper.init(referenceId, msisdn, ActionCode.ACTIVATE_BUNDLE);

        httpServletRequest.setAttribute(MusicSuiteConstants.ATTR_EVENT, request);

        ApiResponse<Boolean> response = new ApiResponse<>();
        response.setData(false);

        DownloadedBundle selected = profileDAO.getDownloadedBundleMapper().getByProfileMsisdnAndId(msisdn, downloadedBundleId);

        if(selected != null && selected.getErrorCode() != null
                && selected.getErrorCode() == ErrorCode.SUCCESS.getValue()){
        	
        	Bundle auditBundle = coreDAO.getBundleMapper().getById(selected.getBundle().getId());
        	
            audit.setActionItemId("" + auditBundle.getId());
            audit.setActionItemName(auditBundle.getName());
            audit.setCpId(auditBundle.getContentProvider().getId().intValue());
            
            request.params().setServiceParam("" + auditBundle.getId());
            request.params().setServiceParam2(auditBundle.getName());

            logger.info("Activating downloaded bundle: {}",selected);

            int updated = profileDAO.getDownloadedBundleMapper().activate(selected);

            if(updated > 0){

                List<DownloadedContent> downloadedContentList = profileDAO.getDownloadedContentMapper().getByProfileMsisdnAndBundleId(msisdn, selected.getBundle().getId());

                for(DownloadedContent dc : downloadedContentList) {
                	
                	ServicePackage auditServicePackage = profileDAO.getServicePackageMapper().getServicePackageById(dc.getServicePackageId());
                	audit.setServiceId(auditServicePackage != null ? auditServicePackage.getServiceId() : 0);
                    audit.setServicePackageId(dc.getServicePackageId());
                	
                    logger.info("Activating downloaded content: {}",dc);

                    updated = profileDAO.getDownloadedContentMapper().activate(dc);

                    if (updated <= 0) {
                        break;
                    }                  

                }

            }

            response.setData(updated > 0);

        }
        UserTransactionAuditHelper.setResult(audit, response);
        JsonRequestHelper.setResult(request, response);

        logger.info("Return from method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(), response);

        return response;

    }

    @PUT
    @Path("/{downloadedBundleId}/suspend")
    public ApiResponse<Boolean> suspend(
            @ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.MSISDN) long msisdn,
            @ApiParam(required = true)
            @PathParam("downloadedBundleId") long downloadedBundleId
    ) throws Exception {

        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        "msisdn="+msisdn,
                        "downloadedBundleId="+downloadedBundleId
                ), ',')
        );

        UserTransactionAudit audit = UserTransactionAuditHelper.init(msisdn, ActionCode.DEACTIVATE_BUNDLE,"" + downloadedBundleId);
        httpServletRequest.setAttribute(MusicSuiteConstants.ATTR_AUDIT, audit);

        ApiResponse<Boolean> response = new ApiResponse<>();
        response.setData(false);

        DownloadedBundle selected = profileDAO.getDownloadedBundleMapper().getByProfileMsisdnAndId(msisdn, downloadedBundleId);

        if(selected != null && selected.getErrorCode() != null && selected.getActivationStatus().getValue() != 2
                && selected.getErrorCode() == ErrorCode.SUCCESS.getValue()){
        	
        	Bundle auditBundle = coreDAO.getBundleMapper().getById(selected.getBundle().getId());
        	audit.setActionItemId("" + auditBundle.getId());
            audit.setActionItemName(auditBundle.getName());
            audit.setCpId(auditBundle.getContentProvider().getId().intValue());

            logger.info("Suspending downloaded bundle: {}", selected);

            int updated = profileDAO.getDownloadedBundleMapper().suspend(selected);

            if(updated > 0){

                List<DownloadedContent> downloadedContentList = profileDAO.getDownloadedContentMapper().getByProfileMsisdnAndBundleId(msisdn, selected.getBundle().getId());

                for(DownloadedContent dc : downloadedContentList) {

                    logger.info("Suspending downloaded content: {}",dc);

                    updated = profileDAO.getDownloadedContentMapper().suspend(dc);
                    
                    JsonRequest request = JsonRequestHelper.init(referenceId, msisdn, ActionCode.DEACTIVATE_BUNDLE);
                    httpServletRequest.setAttribute(MusicSuiteConstants.ATTR_EVENT, request);
                    request.params().setServiceParam("" + auditBundle.getId());
                    request.params().setServiceParam2(auditBundle.getName());
                    request.params().setServiceParam3(DateConverter.convertDateToStringWithUpsDateTimeFormat(selected.getExpiryDate()));
                    request.params().setServiceParam4("" + selected.getDownloadPriceValue());
                    request.params().setServiceParam5("" + selected.getRenewalPrice().getValue());
                	request.params().getServiceParams().put("serviceParams7", selected.getDayLifecycle() != null ? selected.getDayLifecycle() : "");
                	JsonRequestHelper.setResult(request, response);

                    if (updated <= 0) {
                        break;
                    }


                }

            }

            response.setData(updated > 0);

        }
        
        UserTransactionAuditHelper.setResult(audit, response);

        logger.info("Return from method: {}. {}",
        		new Object(){}.getClass().getEnclosingMethod().getName(), response);

        return response;

    }

    private ApiResponse<Boolean> validateInsertRenewal(
            long msisdn, long downloadedBundleId, Integer channelId,
            DownloadedBundle downloadedBundle) throws Exception {

        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        "msisdn="+msisdn,
                        "downloadedBundleId="+downloadedBundleId,
                        "channelId="+channelId,
                        "downloadedBundle="+downloadedBundle
                ), ',')
        );

        ApiResponse<Boolean> response = new ApiResponse<>();
        response.setData(true);
        
        ChargingQueue chargingQueue = profileDAO.getChargingQueueMapper().getByProfileMsisdnActionCodeAndDownloadedId(msisdn, 
        		ActionCode.RENEW_CONTENT_BUNDLE.getCode(), null, downloadedBundleId, null);
        
        if(chargingQueue != null) {
            throw new ChargingCallbackDownloadNotYetReceivedException()
            		.set(ApiException.Metadata.ENTITY_NAME, DownloadedBundle.class.getSimpleName())
            		.set(ApiException.Metadata.ID, downloadedBundleId);
        }

        if(downloadedBundle == null){
            throw new IdNotExistedException()
                    .set(ApiException.Metadata.ENTITY_NAME, DownloadedBundle.class.getSimpleName())
                    .set(ApiException.Metadata.ID, downloadedBundleId);
        }
        
        List<Renewal> renewalList = downloadedBundle.getRenewalList();
        for(Renewal renewal : renewalList) {
            if(renewal.getErrorCode() == null){
                throw new ChargingCallbackRenewalNotYetReceivedException()
                        .set(ApiException.Metadata.ENTITY_NAME, DownloadedBundle.class.getSimpleName())
                        .set(ApiException.Metadata.ID, downloadedBundleId);
            }
        }

        if(!downloadedBundle.isRenewable() || downloadedBundle.getDayLifecycle() == null
                || downloadedBundle.getExpiryDate() == null){
            throw new NotRenewableException()
                    .set(ApiException.Metadata.ENTITY_NAME, DownloadedBundle.class.getSimpleName())
                    .set(ApiException.Metadata.ID, downloadedBundleId);
        }
        
        if(downloadedBundle.getExpiryDate().after(new Date())) {
        	throw new DateRangeInvalidException()
	        	.set(ApiException.Metadata.START_DATE, downloadedBundle.getExpiryDate())
	            .set(ApiException.Metadata.END_DATE, new Date());
        }

        List<Integer> downloadedContentServiceList = profileDAO.getDownloadedContentMapper().getDistinctServiceIdByProfileMsisdnAndBundleId(msisdn, downloadedBundle.getBundle().getId());

        Map<Integer, Service> serviceIdMap = MusicSuiteConstants.SERVICE_MAP.values().stream()
                .collect(Collectors.toMap(s -> s.getId(), s -> s));

        downloadedContentServiceList.stream().forEach((Integer serviceId) -> {

            try {

                Service service = serviceIdMap.get(serviceId);

                if(!service.isEnabled()){
                    throw new CodeDisabledException()
                            .set(ApiException.Metadata.ENTITY_NAME, Service.class.getSimpleName())
                            .set(ApiException.Metadata.CODE, service.getCode());
                }

                // profileExtensionValidator.validateProfileExtension(msisdn, service);

            } catch (Exception e){
                throw new RuntimeException(e);
            }

        });

        Bundle bundle = coreDAO.getBundleMapper().getById(downloadedBundle.getBundle().getId());

        if(bundle == null){
            throw new IdNotExistedException()
                    .set(ApiException.Metadata.ENTITY_NAME, BundleItem.class.getSimpleName())
                    .set(ApiException.Metadata.ID, downloadedBundle.getBundle().getId());
        }

        if(bundle.getApprovalStatus() != ApprovalStatus.APPROVED){
            throw new NotApprovedException()
                    .set(ApiException.Metadata.ENTITY_NAME, Bundle.class.getSimpleName())
                    .set(ApiException.Metadata.ID, downloadedBundle.getBundle().getId());
        }


        if(channelId != null){

            Channel channel = coreDAO.getChannelMapper().getByIdWithCache(channelId);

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
    
    
    private ApiResponse<Boolean> validateInsertReminder(
            long msisdn, long downloadedBundleId, Integer channelId,
            DownloadedBundle downloadedBundle) throws Exception {

        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        "msisdn="+msisdn,
                        "downloadedBundleId="+downloadedBundleId,
                        "channelId="+channelId,
                        "downloadedBundle="+downloadedBundle
                ), ',')
        );

        ApiResponse<Boolean> response = new ApiResponse<>();
        response.setData(true);
        
        ChargingQueue chargingQueue = profileDAO.getChargingQueueMapper().getByProfileMsisdnActionCodeAndDownloadedId(msisdn, 
        		ActionCode.RENEW_CONTENT_BUNDLE.getCode(), null, downloadedBundleId, null);
        
        if(chargingQueue != null) {
            throw new ChargingCallbackDownloadNotYetReceivedException()
            		.set(ApiException.Metadata.ENTITY_NAME, DownloadedBundle.class.getSimpleName())
            		.set(ApiException.Metadata.ID, downloadedBundleId);
        }

        if(downloadedBundle == null){
            throw new IdNotExistedException()
                    .set(ApiException.Metadata.ENTITY_NAME, DownloadedBundle.class.getSimpleName())
                    .set(ApiException.Metadata.ID, downloadedBundleId);
        }
        
        List<Renewal> renewalList = downloadedBundle.getRenewalList();
        for(Renewal renewal : renewalList) {
            if(renewal.getErrorCode() == null){
                throw new ChargingCallbackRenewalNotYetReceivedException()
                        .set(ApiException.Metadata.ENTITY_NAME, DownloadedBundle.class.getSimpleName())
                        .set(ApiException.Metadata.ID, downloadedBundleId);
            }
        }

        if(!downloadedBundle.isRenewable() || downloadedBundle.getDayLifecycle() == null
                || downloadedBundle.getExpiryDate() == null){
            throw new NotRenewableException()
                    .set(ApiException.Metadata.ENTITY_NAME, DownloadedBundle.class.getSimpleName())
                    .set(ApiException.Metadata.ID, downloadedBundleId);
        }

        List<DownloadedContent> downloadedContentList = profileDAO.getDownloadedContentMapper().getByProfileMsisdnAndBundleId(msisdn, downloadedBundle.getBundle().getId());

        List<Integer> downloadedContentServiceList = downloadedContentList.stream().map(dc -> dc.getServiceId())
                .distinct().collect(Collectors.toList());

        Map<Integer, Service> serviceIdMap = MusicSuiteConstants.SERVICE_MAP.values().stream()
                .collect(Collectors.toMap(s -> s.getId(), s -> s));

        downloadedContentServiceList.stream().forEach((Integer serviceId) -> {

            try {

                Service service = serviceIdMap.get(serviceId);

                if(!service.isEnabled()){
                    throw new CodeDisabledException()
                            .set(ApiException.Metadata.ENTITY_NAME, Service.class.getSimpleName())
                            .set(ApiException.Metadata.CODE, service.getCode());
                }

                // profileExtensionValidator.validateProfileExtension(msisdn, service);

            } catch (Exception e){
                throw new RuntimeException(e);
            }

        });

        Bundle bundle = coreDAO.getBundleMapper().getById(downloadedBundle.getBundle().getId());

        if(bundle == null){
            throw new IdNotExistedException()
                    .set(ApiException.Metadata.ENTITY_NAME, BundleItem.class.getSimpleName())
                    .set(ApiException.Metadata.ID, downloadedBundle.getBundle().getId());
        }

        if(bundle.getApprovalStatus() != ApprovalStatus.APPROVED){
            throw new NotApprovedException()
                    .set(ApiException.Metadata.ENTITY_NAME, Bundle.class.getSimpleName())
                    .set(ApiException.Metadata.ID, downloadedBundle.getBundle().getId());
        }

        if(channelId != null){

            Channel channel = coreDAO.getChannelMapper().getByIdWithCache(channelId);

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
    @Path("/{downloadedBundleId}/renewal")
    public ApiResponse<Boolean> insertRenewal(
            @ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.MSISDN) long msisdn,
            @ApiParam(required = true)
            @PathParam("downloadedBundleId") long downloadedBundleId,
            @ApiParam(required = false)
            @FormParam("channelId") Integer channelId,
            @BeanParam ErrorCodeBeanParam errorCodeBeanParam,
            @BeanParam StepdownInfoBeanParam stepdownInfoBeanParam
    ) throws Exception {

        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        "msisdn="+msisdn,
                        "downloadedBundleId="+downloadedBundleId,
                        "channelId="+channelId,
                        errorCodeBeanParam.toString(),
                        stepdownInfoBeanParam.toString()
                ), ',')
        );
        
        UserTransactionAudit audit = UserTransactionAuditHelper.init(msisdn, ActionCode.RENEW_CONTENT_BUNDLE_ATTEMPT,"" + downloadedBundleId);
        httpServletRequest.setAttribute(MusicSuiteConstants.ATTR_AUDIT, audit);
        
        JsonRequest request = JsonRequestHelper.init(referenceId, msisdn, ActionCode.RENEW_CONTENT_BUNDLE_ATTEMPT);
        request.params().setChannel(UpsMappingHelper.getByChannelId(channelId));
        httpServletRequest.setAttribute(MusicSuiteConstants.ATTR_EVENT, request);
        
        boolean isOriginalPrice = true;
        DownloadedBundle downloadedBundle = profileDAO.getDownloadedBundleMapper().getByProfileMsisdnAndId(msisdn, downloadedBundleId);
        if(downloadedBundle != null) {
        	
        	Bundle auditBundle = coreDAO.getBundleMapper().getAdditionalRecordLabelIdColumnById(downloadedBundle.getBundle().getId());
        	
        	audit.setDurationInDay(auditBundle.getDayLifecycle());
        	isOriginalPrice = downloadedBundleServices.processStepdownRenewAttempt(referenceId, downloadedBundle, auditBundle,
        			stepdownInfoBeanParam, audit, request);
        	audit.setOriginalPrice(isOriginalPrice);
        	request.params().getServiceParams().put("isOriginalPrice", isOriginalPrice);
        	
        	// Get content name for SMS if validation failed
        	audit.setActionItemId("" + auditBundle.getId());
            audit.setActionItemName(auditBundle.getName());
            audit.setChannel(MusicSuiteConstants.CHANNEL_ID_TO_CODE_MAP.get((long)channelId));
            audit.setCpId(auditBundle.getContentProvider().getId().intValue());
            audit.setInitialCampaignId("" + downloadedBundle.getCampaignId());
            if(auditBundle.getRecordLabelId() != null) {
            	audit.setMusicLabelId(auditBundle.getRecordLabelId());
            }
            
            request.params().setServiceParam("" + auditBundle.getId());
            request.params().setServiceParam2(auditBundle.getName());
            // Missing serviceParam 3,4,5,6        	
        	request.params().getServiceParams().put("serviceParams7", downloadedBundle.getDayLifecycle() != null ? downloadedBundle.getDayLifecycle() : "");
        	request.params().getServiceParams().put("initialCampaignId", downloadedBundle.getCampaignId());
        }

        ApiResponse<Boolean> response = new ApiResponse<>();
        response.setData(this.validateInsertRenewal(msisdn, downloadedBundleId, channelId, downloadedBundle).getData());

        if(response.getData() == true){
            
            Bundle auditBundle = coreDAO.getBundleMapper().getById(downloadedBundle.getBundle().getId());

            Channel channel = MusicSuiteConstants.DEFAULT_CHANNEL;

            if(channelId != null){
                channel = coreDAO.getChannelMapper().getByIdWithCache(channelId);
            }

            Renewal downloadedBundleRenewal = new Renewal();

            downloadedBundleRenewal.setRenewalDate(new Date());
            downloadedBundleRenewal.setRenewalChannel(channel.getCode());

            Price downloadPrice = coreDAO.getPriceMapper().getById(downloadedBundle.getDownloadPrice().getId());
            Price renewalPrice = coreDAO.getPriceMapper().getById(downloadedBundle.getRenewalPrice().getId());

            downloadedBundleRenewal.getRenewalPrice().setId(renewalPrice.getId());
            downloadedBundleRenewal.setRenewalPriceDescription(renewalPrice.getDescription());
            downloadedBundleRenewal.setRenewalPriceValue(renewalPrice.getValue());
            
            audit.setPriceId(renewalPrice.getId().intValue());
            audit.setPriceAmount(renewalPrice.getValue());
            audit.setTransactionId(downloadedBundleRenewal.getTransactionId());
            request.params().setServiceParam4("" + downloadPrice.getValue());
            request.params().setServiceParam5("" + renewalPrice.getValue());
            if(errorCodeBeanParam.getErrorCode() != null){
                downloadedBundleRenewal.setErrorCode(errorCodeBeanParam.getErrorCode());
                downloadedBundleRenewal.setErrorDescription(errorCodeBeanParam.getErrorDescription());
                logger.info("Charging is skipped because already have error code for downloaded bundle renewal: {}", downloadedBundleRenewal);
            }
            else {
                //if error code is null, allow it to be updated later
                if(MusicSuiteConstants.DOWNLOADED_BUNDLE_RENEWAL_SKIP_CHARGING == true){
                    downloadedBundleRenewal.setErrorCode(ErrorCode.SUCCESS.getValue());
                    downloadedBundleRenewal.setErrorDescription(null);
                    logger.info("Charging is skipped because charge flag is turned off for downloaded bundle renewal: {}", downloadedBundleRenewal);
                }
            }

            downloadedBundle.setRenewalList(new ArrayList<>(Arrays.asList(downloadedBundleRenewal)));

            logger.info("Inserting renewal: {}, for downloaded bundle: {}", downloadedBundleRenewal, downloadedBundle);

            profileDAO.getDownloadedBundleRenewalMapper().insertByDownloadedBundle(downloadedBundle);

            List<DownloadedContent> downloadedContentList = profileDAO.getDownloadedContentMapper().getByProfileMsisdnAndBundleId(msisdn, downloadedBundle.getBundle().getId());

            ServicePackageExtension servicePackageExtension = null;
            for(DownloadedContent dc : downloadedContentList){
            	
            	ServicePackage auditServicePackage = profileDAO.getServicePackageMapper().getServicePackageById(dc.getServicePackageId());
            	audit.setServiceId(auditServicePackage != null ? auditServicePackage.getServiceId() : 0);
                audit.setServicePackageId(dc.getServicePackageId());

                Renewal downloadedContentRenewal = new Renewal();

                downloadedContentRenewal.setTransactionId(downloadedBundleRenewal.getTransactionId());
                downloadedContentRenewal.setRenewalDate(new Date());
                downloadedContentRenewal.setRenewalChannel(channel.getCode());
                downloadedContentRenewal.getRenewalPrice().setId(renewalPrice.getId());
                downloadedContentRenewal.setRenewalPriceDescription(renewalPrice.getDescription());
                downloadedContentRenewal.setRenewalPriceValue(renewalPrice.getValue());
                downloadedContentRenewal.setErrorCode(downloadedBundleRenewal.getErrorCode());
                downloadedContentRenewal.setErrorDescription(downloadedBundleRenewal.getErrorDescription());

                dc.setRenewalList(new ArrayList<>(Arrays.asList(downloadedContentRenewal)));

                logger.info("Inserting renewal: {}, for downloaded content: {}", downloadedContentRenewal, dc);

                profileDAO.getDownloadedContentRenewalMapper().insertByDownloadedContent(dc);


                if(downloadedContentRenewal.getErrorCode() != null
                        && downloadedContentRenewal.getErrorCode() == ErrorCode.SUCCESS.getValue()){

                    Calendar calendar = Calendar.getInstance();
                    if(dc.getExpiryDate().after(new Date())) {
                    	// future expiry day but charge again then extend regardless status
                    	calendar.setTime(dc.getExpiryDate());
                    	calendar.add(Calendar.DATE, dc.getDayLifecycle());
                    }
                    else if(dc.getActivationStatus().getValue() == 1){
                    	// active then extend and add one day to match UPS
                    	calendar.setTime(dc.getExpiryDate());
                    	calendar.add(Calendar.DATE, dc.getDayLifecycle() + 1); 
                    }
                    else {
                    	// other activationStatus then extend from current date
                    	calendar.setTime(new Date());
                    	calendar.add(Calendar.DATE, dc.getDayLifecycle());
                    }
                    
                    dc.setExpiryDate(calendar.getTime());
                    
                    servicePackageExtension = 
            				profileDAO.getServicePackageMapper().getServicePackageExtensionByServicePackageIdAndProperty(
            						dc.getServicePackageId(), "rbt.reminder.offset.day");
                    
            		if(servicePackageExtension != null && dc.getReminderDate() != null){
            			// Minus date
                        calendar.add(Calendar.DATE, -Integer.parseInt(servicePackageExtension.getValue1()));
                        Date reminderDate = calendar.getTime();
                        dc.setReminderDate(reminderDate);
            		}

                    logger.info("Updating downloaded content: {}",dc);
                    profileDAO.getDownloadedContentMapper().update(dc);
                }
            }

            if(downloadedBundleRenewal.getErrorCode() != null
                    && downloadedBundleRenewal.getErrorCode() == ErrorCode.SUCCESS.getValue()){

            	Calendar calendar = Calendar.getInstance();
                if(downloadedBundle.getExpiryDate().after(new Date())) {
                	// future expiry day but charge again then extend regardless status
                	calendar.setTime(downloadedBundle.getExpiryDate());
                	calendar.add(Calendar.DATE, downloadedBundle.getDayLifecycle());
                }
                else if(downloadedBundle.getActivationStatus().getValue() == 1){
                	// active then extend and add one day to match UPS
                	calendar.setTime(downloadedBundle.getExpiryDate());
                	calendar.add(Calendar.DATE, downloadedBundle.getDayLifecycle() + 1); 
                }
                else if(downloadedBundle.getActivationStatus().getValue() == 2){
                	// suspended then extend
                	calendar.setTime(new Date());
                	calendar.add(Calendar.DATE, downloadedBundle.getDayLifecycle());
                }
                downloadedBundle.setExpiryDate(calendar.getTime());
                request.params().setServiceParam3(DateConverter.convertDateToStringWithUpsDateTimeFormat(calendar.getTime()));

                if(servicePackageExtension != null && downloadedBundle.getReminderDate() != null){
        			// Minus date
                    calendar.add(Calendar.DATE, -Integer.parseInt(servicePackageExtension.getValue1()));
                    Date reminderDate = calendar.getTime();
                    downloadedBundle.setReminderDate(reminderDate);
        		}

                logger.info("Updating downloaded bundle: {}",downloadedBundle);

                profileDAO.getDownloadedBundleMapper().update(downloadedBundle);

            }

            if(Objects.equals(downloadedBundleRenewal.getErrorCode(), ErrorCode.SUCCESS.getValue())) {
            	audit.setPriceId(downloadedBundle.getRenewalPrice().getId().intValue());
            	audit.setPriceAmount(downloadedBundle.getRenewalPrice().getValue());
            	
            	UserTransactionAuditHelper.setResult(audit, response);
	            JsonRequestHelper.setResult(request, response);
	            this.commonServices.manualInsertAuditAndSendJson(httpServletRequest);

                response.setData(this.activate(referenceId, msisdn, downloadedBundleId).getData());
            }
            else if(Objects.equals(downloadedBundleRenewal.getErrorCode(), ErrorCode.CHARGING_INVALID_USER_STATUS.getValue())){
            	ResponseProperties responseProperties = ResponseCodeMapper.retrieveByErrorCode(errorCodeBeanParam.getErrorCode());
//            	request.params().getEventResult().setResultCode(""+errorCodeBeanParam.getErrorCode());
            	
            	response.setCode(responseProperties.getCode());
            	response.setMessage(responseProperties.getMsg());
            	
            	UserTransactionAuditHelper.setResult(audit, response);
            	JsonRequestHelper.setResult(request, response);
	            this.commonServices.manualInsertAuditAndSendJson(httpServletRequest);
	            
                response.setData(this.deactivate(referenceId, msisdn, downloadedBundleId).getData());
            }
            else {

                DownloadedBundle renewed = profileDAO.getDownloadedBundleMapper().getByProfileMsisdnAndId(msisdn, downloadedBundleId);
                Renewal lastRenewal = renewed.getRenewalList().stream()
                        .sorted(Comparator.comparing(Renewal::getId).reversed()).collect(Collectors.toList()).get(0);

                ChargingQueue chargingQueue = new ChargingQueue();
                chargingQueue.setProfileMsisdn(msisdn);
                chargingQueue.setTransactionId(lastRenewal.getTransactionId());
                Price price = coreDAO.getPriceMapper().getById(lastRenewal.getRenewalPrice().getId());
                chargingQueue.setExternalBillId(price.getExternalId());
                chargingQueue.setActionCode(UpsMappingHelper.mapActionCode(ActionCode.RENEW_CONTENT_BUNDLE.getCode()));
                chargingQueue.setDownloadedBundleId(downloadedBundle.getId());
                chargingQueue.setRenewalId(lastRenewal.getId());
                chargingQueue.setPriceId(lastRenewal.getRenewalPrice().getId());
                chargingQueue.setPriceDescription(lastRenewal.getRenewalPriceDescription());
                chargingQueue.setPriceValue(lastRenewal.getRenewalPriceValue());
                chargingQueue.setChannel(MusicSuiteConstants.CHANNEL_ID_TO_CODE_MAP.get((long)channelId));
                chargingQueue.setReserved2("" + downloadedBundle.getDayLifecycle());
                chargingQueue.setReserved3("" + isOriginalPrice);

                logger.info("Inserting charging queue: {}",chargingQueue);

                profileDAO.getChargingQueueMapper().insert(chargingQueue);
                	
            	Profile profile = profileDAO.getProfileMapper().getByMsisdn(msisdn);
            	
            	RecordLabel recordLabel = coreDAO.getRecordLabelMapper().getByBundleId(downloadedBundle.getBundle().getId());

            	ChargingHelper chargingHelperObj = new ChargingHelper.Builder(referenceId)
                		.withRequestId(chargingQueue.getTransactionId())
                		.withMsisdn(msisdn)
                		.withActionCode(UpsMappingHelper.mapActionCode(ActionCode.RENEW_CONTENT_BUNDLE.getCode()))
                		.withPriceValue(downloadedBundleRenewal.getRenewalPriceValue())
                		.withPriceDescription(downloadedBundleRenewal.getRenewalPriceDescription())
                		.withBillId(chargingQueue.getExternalBillId())
                		.withItemId("" + auditBundle.getId())
                		.withItemDesc(auditBundle.getName())
                		.withAdditionalData1(recordLabel == null ? "NA" : recordLabel.getName()) // TODO for Celcom, this shall be music label
                		.withAdditionalData2(auditBundle.getContentProvider().getCpCode() != null ? auditBundle.getContentProvider().getCpCode() : null)
                		.withAdditionalData3("" + UpsMappingHelper.getByChannelId(channelId))
	            		.withAdditionalData4("" + profile.getSubType())	
                		.build();
            	
                Boolean chargingResponse = ChargingHelper.forwardForCharging(chargingHelperObj);
                logger.info("Response from charging helper: {}", chargingResponse);                   
               

                if(chargingResponse == true){
                    profileDAO.getChargingQueueMapper().markAsSuccess(chargingQueue);
                }
                else {
                    profileDAO.getChargingQueueMapper().markAsFailed(chargingQueue);
                }

            }

        }
        UserTransactionAuditHelper.setResult(audit, response);
        JsonRequestHelper.setResult(request, response);

        logger.info("Return from method: {}. {}",
        		new Object(){}.getClass().getEnclosingMethod().getName(), response);

        return response;

    }

    @PUT
    @Consumes(MediaType.APPLICATION_FORM_URLENCODED_VALUE)
    @Path("/{downloadedBundleId}/renewal/{renewalId}/callback")
    public ApiResponse<Boolean> callbackRenewal(
            @ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.MSISDN) long msisdn,
            @ApiParam(required = true)
            @PathParam("downloadedBundleId") long downloadedBundleId,
            @ApiParam(required = true)
            @PathParam("renewalId") long renewalId,
            @ApiParam(required = true)
            @FormParam("transactionId") String transactionId,
            @BeanParam ErrorCodeBeanParam errorCodeBeanParam
    ) throws Exception {

        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        "msisdn="+msisdn,
                        "downloadedBundleId="+downloadedBundleId,
                        "renewalId="+renewalId,
                        "transactionId="+transactionId,
                        errorCodeBeanParam.toString()
                ), ',')
        );
        
        UserTransactionAudit audit = UserTransactionAuditHelper.init(msisdn, ActionCode.RENEW_CONTENT_BUNDLE,"" + downloadedBundleId);
        audit.setTransactionId(transactionId);
        httpServletRequest.setAttribute(MusicSuiteConstants.ATTR_AUDIT, audit);
        
        JsonRequest request = JsonRequestHelper.init(referenceId, msisdn, ActionCode.RENEW_CONTENT_BUNDLE);
        httpServletRequest.setAttribute(MusicSuiteConstants.ATTR_EVENT, request);
        
        int channelId = MusicSuiteConstants.DEFAULT_CHANNEL.getId().intValue();
        ChargingQueue chargingQueue = profileDAO.getChargingQueueMapper().getByProfileMsisdnAndTransactionId(msisdn, transactionId);
        if(chargingQueue != null) {
        	channelId = MusicSuiteConstants.CHANNEL_CODE_TO_ID_MAP.getOrDefault(chargingQueue.getChannel(), MusicSuiteConstants.DEFAULT_CHANNEL.getId()).intValue();
        	audit.setChannel(chargingQueue.getChannel());
            audit.setDurationInDay(Integer.parseInt(chargingQueue.getReserved2()));
            audit.setOriginalPrice(Boolean.parseBoolean(chargingQueue.getReserved3()));
            int mappedUpsChannelId = UpsMappingHelper.getByChannelCode(chargingQueue.getChannel());
            request.params().setChannel(mappedUpsChannelId);
            request.params().getServiceParams().put("isOriginalPrice", chargingQueue.getReserved3());
            request.params().getServiceParams().put("renewalDayLifeCycle", chargingQueue.getReserved2());
            request.params().getServiceParams().put("serviceParams7", chargingQueue.getReserved2());
        }

        ApiResponse<Boolean> response = new ApiResponse<>();
        response.setData(false);

        DownloadedBundle selected = profileDAO.getDownloadedBundleMapper().getByProfileMsisdnAndId(msisdn, downloadedBundleId);

        int initialDayLifeCycle = selected.getDayLifecycle();

        if(selected != null){
        	Price renewalPrice = null;
        	if(chargingQueue != null){
        		logger.info("chargingQueue not NULL, use priceId and duration from charging queue. priceId = {}, extendDuration: {}", 
        				chargingQueue.getPriceId(), chargingQueue.getReserved2());
        		
        		renewalPrice = coreDAO.getPriceMapper().getById(chargingQueue.getPriceId());
        		selected.setDayLifecycle(Integer.valueOf(chargingQueue.getReserved2()));
        	}else{
        		renewalPrice = coreDAO.getPriceMapper().getById(selected.getRenewalPrice().getId());
        	}
        	
        	Bundle auditBundle = coreDAO.getBundleMapper().getById(selected.getBundle().getId());
        	audit.setActionItemId("" + auditBundle.getId());
        	audit.setActionItemName(auditBundle.getName());
        	audit.setCpId(auditBundle.getContentProvider().getId().intValue());
        	audit.setInitialCampaignId("" + selected.getCampaignId());
            Price downloadPrice = coreDAO.getPriceMapper().getById(selected.getDownloadPrice().getId());
        	audit.setPriceId(renewalPrice.getId().intValue());
            audit.setPriceAmount(renewalPrice.getValue());
            auditBundle.getBundleItemList().stream()
	        	.map(BundleItem::getContent).filter(Objects::nonNull)
	        	.map(Content::getRecordLabel).filter(Objects::nonNull)
	        	.map(RecordLabel::getId)
	        	.mapToInt(Long::intValue)
	        	.findFirst().ifPresent(audit::setMusicLabelId);
            
            request.params().setServiceParam("" + auditBundle.getId());
            request.params().setServiceParam2(auditBundle.getName());
//            request.params().setServiceParam3(DateConverter.convertDateToUpsStringWithDateTimeFormat(selected.getExpiryDate()));
            request.params().setServiceParam4("" + downloadPrice.getValue());
            request.params().setServiceParam5("" + renewalPrice.getValue());
        	request.params().getServiceParams().put("serviceParams7", selected.getDayLifecycle() != null ? selected.getDayLifecycle() : "");
        	request.params().getServiceParams().put("initialCampaignId", selected.getCampaignId());

        	List<Translation> translationList = auditBundle.getTranslationList();
        	for (Translation translation : translationList) {
				if(translation.getName() != null && !translation.getName().isEmpty()){
					request.params().getServiceParams().put("bundleName-" + translation.getLanguage().getLanguageCode(), translation.getName());
				}
			}
        	
            List<Renewal> matched = selected.getRenewalList().stream().filter(r -> r.getId() == renewalId).collect(Collectors.toList());

            if(matched != null && !matched.isEmpty()){

                Renewal renewal = matched.get(0);

                if(renewal.getErrorCode() == null && errorCodeBeanParam.getErrorCode() != null){

                    renewal.setErrorCode(errorCodeBeanParam.getErrorCode());
                    renewal.setErrorDescription(errorCodeBeanParam.getErrorDescription());

                    logger.info("Callback update downloaded bundle renewal: {}", renewal);

                    profileDAO.getDownloadedBundleRenewalMapper().callbackUpdate(renewal);

                    List<DownloadedContent> downloadedContentList = profileDAO.getDownloadedContentMapper().getByProfileMsisdnAndBundleId(msisdn, selected.getBundle().getId());

                    // ServicePackageExtension is same for each bundle. TODO maybe add servicePackageId column to each bundle?
                    ServicePackageExtension servicePackageExtension = null;
                    for(DownloadedContent dc : downloadedContentList){

                        List<Renewal> dcMatched = dc.getRenewalList().stream().filter(r -> r.getErrorCode() == null).collect(Collectors.toList());

                        if(dcMatched != null && !dcMatched.isEmpty()){

                            Renewal dcRenewal = dcMatched.get(0);

                            dcRenewal.setErrorCode(renewal.getErrorCode());
                            dcRenewal.setErrorDescription(renewal.getErrorDescription());

                            logger.info("Callback update downloaded content renewal: {}",dcRenewal);

                            profileDAO.getDownloadedContentRenewalMapper().callbackUpdate(dcRenewal);

                            if(dcRenewal.getErrorCode() != null
                                    && dcRenewal.getErrorCode() == ErrorCode.SUCCESS.getValue()){

                                Calendar calendar = Calendar.getInstance();
                                if(dc.getExpiryDate().after(new Date())) {
                                	// future expiry day but charge again then extend regardless status
                                	calendar.setTime(dc.getExpiryDate());
                                	calendar.add(Calendar.DATE, dc.getDayLifecycle());
                                }
                                else if(dc.getActivationStatus().getValue() == 1){
                                	// active then extend and add one day to match UPS
                                	calendar.setTime(dc.getExpiryDate());
                                	calendar.add(Calendar.DATE, dc.getDayLifecycle() + 1); 
                                }
                                else {
                                	// other status then extend
                                	calendar.setTime(new Date());
                                	calendar.add(Calendar.DATE, dc.getDayLifecycle());
                                }
                                
                                dc.setExpiryDate(calendar.getTime());
                                
                                servicePackageExtension = 
                        				profileDAO.getServicePackageMapper().getServicePackageExtensionByServicePackageIdAndProperty(
                        						dc.getServicePackageId(), "rbt.reminder.offset.day");
                                if(servicePackageExtension != null && dc.getReminderDate() != null){
                        			// Minus date
                                    calendar.add(Calendar.DATE, -Integer.parseInt(servicePackageExtension.getValue1()));
                                    Date reminderDate = calendar.getTime();
                                    dc.setReminderDate(reminderDate);
                        		}

                                logger.info("Updating downloaded content: {}",dc);
                                
                                // restore initial daylife cycle so next renewal restart from initial setting without stepdown
                                dc.setDayLifecycle(initialDayLifeCycle);
                                

                                profileDAO.getDownloadedContentMapper().update(dc);
                            }

                        }
                    }

                    if(renewal.getErrorCode() != null
                            && renewal.getErrorCode() == ErrorCode.SUCCESS.getValue()){

                    	Calendar calendar = Calendar.getInstance();
                        if(selected.getExpiryDate().after(new Date())) {
                        	// future expiry day but charge again then extend regardless status
                        	calendar.setTime(selected.getExpiryDate());
                        	calendar.add(Calendar.DATE, selected.getDayLifecycle());
                        }
                        else if(selected.getActivationStatus().getValue() == 1){
                        	// active then extend and add one day to match UPS
                        	calendar.setTime(selected.getExpiryDate());
                        	calendar.add(Calendar.DATE, selected.getDayLifecycle() + 1); 
                        }
                        else if(selected.getActivationStatus().getValue() == 2){
                        	// suspended then extend
                        	calendar.setTime(new Date());
                        	calendar.add(Calendar.DATE, selected.getDayLifecycle());
                        }
                        
                        selected.setExpiryDate(calendar.getTime());
                        request.params().setServiceParam3(DateConverter.convertDateToStringWithUpsDateTimeFormat(calendar.getTime()));
                        
                        if(servicePackageExtension != null && selected.getReminderDate() != null){
                			// Minus date
                            calendar.add(Calendar.DATE, -Integer.parseInt(servicePackageExtension.getValue1()));
                            Date reminderDate = calendar.getTime();
                            selected.setReminderDate(reminderDate);
                		}

                        logger.info("Updating downloaded bundle: {}",selected);
                        
                        // restore initial daylife cycle so next renewal restart from initial setting without stepdown
                        selected.setDayLifecycle(initialDayLifeCycle);                                    

                        profileDAO.getDownloadedBundleMapper().update(selected);

                    }



                    if(Objects.equals(renewal.getErrorCode(), ErrorCode.SUCCESS.getValue())) {
                    	
                    	UserTransactionAuditHelper.setResult(audit, response);
                        JsonRequestHelper.setResult(request, response);
                        this.commonServices.manualInsertAuditAndSendJson(httpServletRequest);
                    	
                    	response.setData(this.activate(referenceId, msisdn, downloadedBundleId).getData());
                    }
                    else {
                    	ResponseProperties responseProperties = ResponseCodeMapper.retrieveByErrorCode(errorCodeBeanParam.getErrorCode());
                    	response.setCode(responseProperties.getCode());
                    	response.setMessage(responseProperties.getMsg());

                    	UserTransactionAuditHelper.setResult(audit, response);
                    	JsonRequestHelper.setResult(request, response);
//                        	request.params().getEventResult().setResultCode(""+errorCodeBeanParam.getErrorCode());
                    	this.commonServices.manualInsertAuditAndSendJson(httpServletRequest);
                    	
                    	if(renewal.getErrorCode().intValue() == ErrorCode.CHARGING_INVALID_USER_STATUS.getValue()){
                    		response.setData(this.deactivate(referenceId, msisdn, downloadedBundleId).getData());
                    	}else{
                    		if(selected.getExpiryDate().before(new Date())) {
                    			response.setData(this.suspend(referenceId, msisdn, downloadedBundleId).getData());                        		
                    		}
                    		
                    		if(renewal.getErrorCode().intValue() == ErrorCode.CHARGING_LOW_BALANCE.getValue()){
                    			
                    			selected.setDayLifecycle(initialDayLifeCycle);
                    			downloadedBundleServices.processStepdownRenewCallback(referenceId, selected, 
                    					ActionCode.RENEW_CONTENT_BUNDLE, channelId, chargingQueue, audit, request);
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

        // Do not set result here. Latest audit with all info is already provided.
        UserTransactionAuditHelper.setResult(audit, response);
        JsonRequestHelper.setResult(request, response);

        logger.info("Return from method: {}. {}",
        		new Object(){}.getClass().getEnclosingMethod().getName(), response);

        return response;

    }
    
    @POST
    @Consumes(MediaType.APPLICATION_FORM_URLENCODED_VALUE)
    @Path("/replace/{existingContentId}/with/{newContentId}/system")
    @ApiOperation("Replace song from bundle, system trigger")
    public ApiResponse<Boolean> replaceContentSystem(
            @ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
            @ApiParam(required = true)
            @FormParam("serviceCode") String serviceCode,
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
        
        int serviceId = MusicSuiteConstants.SERVICE_MAP.get(serviceCode).getId();
        UserTransactionAudit audit = UserTransactionAuditHelper.init(msisdn, ActionCode.REPLACE_CONTENT_IN_BUNDLE_SYSTEM,"" + newContentId);
        audit.setServiceId(serviceId);
        httpServletRequest.setAttribute(MusicSuiteConstants.ATTR_AUDIT, audit);
        JsonRequest request = JsonRequestHelper.init(referenceId, msisdn, ActionCode.REPLACE_CONTENT_IN_BUNDLE_SYSTEM);
        httpServletRequest.setAttribute(MusicSuiteConstants.ATTR_EVENT, request);
        
        ApiResponse<Boolean> response = new ApiResponse<>();
        DownloadedContent existingDownloadedContent = profileDAO.getDownloadedContentMapper().getByProfileMsisdnContentIdServiceId(msisdn, existingContentId, serviceId);
        Content toBeReplacedContent = coreDAO.getContentMapper().getById(newContentId);
        if(existingDownloadedContent == null || existingDownloadedContent.getBundle().getId() == null) {
            throw new IdNotExistedException()
            .set(ApiException.Metadata.ENTITY_NAME, Content.class.getSimpleName())
            .set(ApiException.Metadata.ID, existingContentId);
        }
        if(toBeReplacedContent == null) {
        	throw new IdNotExistedException()
            .set(ApiException.Metadata.ENTITY_NAME, Content.class.getSimpleName())
            .set(ApiException.Metadata.ID, newContentId);
        }
        
        audit.setActionItemName(toBeReplacedContent.getName());
        audit.setMusicLabelId(toBeReplacedContent.getRecordLabel() != null ? toBeReplacedContent.getRecordLabel().getId().intValue() : -1);
        audit.setRemark2(toBeReplacedContent.getArtistList().stream().map(s -> s.getName()).collect(Collectors.joining(",")));
        
        Content existingContent = coreDAO.getContentMapper().getById(existingDownloadedContent.getContentId());
        Bundle bundle = coreDAO.getBundleMapper().getById(existingDownloadedContent.getBundle().getId());
        request.params().getServiceParams().put("existingContentId", existingContent.getId());
        request.params().getServiceParams().put("existingContentName", existingContent.getName());
        request.params().getServiceParams().put("newContentId", toBeReplacedContent.getId());
        request.params().getServiceParams().put("newContentName", toBeReplacedContent.getName());
        request.params().getServiceParams().put("bundleId", bundle.getId());
        request.params().getServiceParams().put("bundleName", bundle.getName());
        
        existingDownloadedContent.setContent(toBeReplacedContent);
        profileDAO.getDownloadedContentMapper().updateIfNotNull(existingDownloadedContent);
        
        UserTransactionAuditHelper.setResult(audit, response);
        JsonRequestHelper.setResult(request, response);

        logger.info("Return from method: {}. {}",
        		new Object(){}.getClass().getEnclosingMethod().getName(), response);

        return response;
    }
    
    @POST
    @Consumes(MediaType.APPLICATION_FORM_URLENCODED_VALUE)
    @Path("/replace/{existingContentId}/with/{newContentId}/user")
    @ApiOperation("Replace song from bundle, user trigger")
    public ApiResponse<Boolean> replaceContentUser(
            @ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
            @ApiParam(required = true)
            @FormParam("serviceCode") String serviceCode,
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
        
        int serviceId = MusicSuiteConstants.SERVICE_MAP.get(serviceCode).getId();
        UserTransactionAudit audit = UserTransactionAuditHelper.init(msisdn, ActionCode.REPLACE_CONTENT_IN_BUNDLE_USER,"" + newContentId);
        audit.setServiceId(serviceId);
        httpServletRequest.setAttribute(MusicSuiteConstants.ATTR_AUDIT, audit);
        JsonRequest request = JsonRequestHelper.init(referenceId, msisdn, ActionCode.REPLACE_CONTENT_IN_BUNDLE_USER);
        httpServletRequest.setAttribute(MusicSuiteConstants.ATTR_EVENT, request);
        
        ApiResponse<Boolean> response = new ApiResponse<>();
        DownloadedContent existingDownloadedContent = profileDAO.getDownloadedContentMapper().getByProfileMsisdnContentIdServiceId(msisdn, existingContentId, serviceId);
        Content toBeReplacedContent = coreDAO.getContentMapper().getById(newContentId);
        if(existingDownloadedContent == null || existingDownloadedContent.getBundle().getId() == null) {
            throw new IdNotExistedException()
            .set(ApiException.Metadata.ENTITY_NAME, Content.class.getSimpleName())
            .set(ApiException.Metadata.ID, existingContentId);
        }
        if(toBeReplacedContent == null) {
        	throw new IdNotExistedException()
            .set(ApiException.Metadata.ENTITY_NAME, Content.class.getSimpleName())
            .set(ApiException.Metadata.ID, newContentId);
        }
        
        audit.setActionItemName(toBeReplacedContent.getName());
        audit.setMusicLabelId(toBeReplacedContent.getRecordLabel() != null ? toBeReplacedContent.getRecordLabel().getId().intValue() : -1);
        audit.setRemark2(toBeReplacedContent.getArtistList().stream().map(s -> s.getName()).collect(Collectors.joining(",")));
        
        Content existingContent = coreDAO.getContentMapper().getById(existingDownloadedContent.getContentId());
        Bundle bundle = coreDAO.getBundleMapper().getById(existingDownloadedContent.getBundle().getId());
        request.params().getServiceParams().put("existingContentId", existingContent.getId());
    	request.params().getServiceParams().put("existingContentName", existingContent.getName());
    	request.params().getServiceParams().put("newContentId", toBeReplacedContent.getId());
    	request.params().getServiceParams().put("newContentName", toBeReplacedContent.getName());
    	request.params().getServiceParams().put("bundleId", bundle.getId());
    	request.params().getServiceParams().put("bundleName", bundle.getName());
        
        existingDownloadedContent.setContent(toBeReplacedContent);
        profileDAO.getDownloadedContentMapper().updateIfNotNull(existingDownloadedContent);
        
        UserTransactionAuditHelper.setResult(audit, response);
        JsonRequestHelper.setResult(request, response);

        logger.info("Return from method: {}. {}",
        		new Object(){}.getClass().getEnclosingMethod().getName(), response);

        return response;
    }

    @POST
    @Consumes(MediaType.APPLICATION_FORM_URLENCODED_VALUE)
    @Path("/{downloadedBundleId}/swap/validate")
    public ApiResponse<Boolean> validateSwap(
            @ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.MSISDN) long msisdn,
            @ApiParam(required = true)
            @PathParam("downloadedBundleId") long downloadedBundleId,
            @ApiParam(required = false)
            @FormParam("channelId") Integer channelId,
            @ApiParam(required = false)
            @FormParam("bundleItemIds") String bundleItemIds
    ) throws Exception {

        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        "msisdn="+msisdn,
                        "downloadedBundleId="+downloadedBundleId,
                        "channelId="+channelId,
                        "bundleItemIds="+bundleItemIds
                ), ',')
        );

        ApiResponse<Boolean> response = new ApiResponse<>();
        response.setData(true);

        DownloadedBundle downloadedBundle = profileDAO.getDownloadedBundleMapper().getByProfileMsisdnAndId(msisdn, downloadedBundleId);

        if(downloadedBundle == null){
            throw new IdNotExistedException()
                    .set(ApiException.Metadata.ENTITY_NAME, DownloadedBundle.class.getSimpleName())
                    .set(ApiException.Metadata.ID, downloadedBundleId);
        }

        List<Renewal> renewalList = downloadedBundle.getRenewalList();
        for(Renewal renewal : renewalList) {
            if(renewal.getErrorCode() != ErrorCode.SUCCESS.getValue()){
                throw new NotSuccessDownloadException()
                        .set(ApiException.Metadata.ENTITY_NAME, DownloadedBundle.class.getSimpleName())
                        .set(ApiException.Metadata.ID, downloadedBundleId);
            }
        }

        if(downloadedBundle.getActivationStatus() != DownloadedBundle.ActivationStatus.ACTIVE){
            throw new NotActiveException()
                    .set(ApiException.Metadata.ENTITY_NAME, DownloadedBundle.class.getSimpleName())
                    .set(ApiException.Metadata.ID, downloadedBundleId);
        }

        Bundle bundle = coreDAO.getBundleMapper().getById(downloadedBundle.getBundle().getId());

        if(bundle == null){
            throw new IdNotExistedException()
                    .set(ApiException.Metadata.ENTITY_NAME, BundleItem.class.getSimpleName())
                    .set(ApiException.Metadata.ID, downloadedBundle.getBundle().getId());
        }

        if(bundle.getApprovalStatus() != ApprovalStatus.APPROVED){
            throw new NotApprovedException()
                    .set(ApiException.Metadata.ENTITY_NAME, Bundle.class.getSimpleName())
                    .set(ApiException.Metadata.ID, downloadedBundle.getBundle().getId());
        }

        if(bundle.getDeactivationDate() != null && 
        		!DateRangeValidator.isValidDateRange(new Date(), bundle.getDeactivationDate())){
            throw new AlreadyDeactivatedException()
            .set(ApiException.Metadata.ENTITY_NAME, Bundle.class.getSimpleName())
            .set(ApiException.Metadata.ID, downloadedBundle.getBundle().getId());

        }

        if(!bundle.isSwapAllowed()){
            throw new BundleNotAllowedForSwapException()
                    .set(ApiException.Metadata.ID, downloadedBundle.getBundle().getId());
        }

        if(bundleItemIds != null){
            bundleItemBatchValidator.validateIds(bundleItemIds, bundle, msisdn);
        }

        if(channelId != null){

            Channel channel = coreDAO.getChannelMapper().getByIdWithCache(channelId);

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
    @Path("/{downloadedBundleId}/swap")
    public ApiResponse<Boolean> swap(
            @ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.MSISDN) long msisdn,
            @ApiParam(required = true)
            @PathParam("downloadedBundleId") long downloadedBundleId,
            @ApiParam(required = false)
            @FormParam("channelId") Integer channelId,
            @ApiParam(required = false)
            @FormParam("bundleItemIds") String bundleItemIds
    ) throws Exception {

        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        "msisdn="+msisdn,
                        "downloadedBundleId="+downloadedBundleId,
                        "channelId="+channelId,
                        "bundleItemIds="+bundleItemIds
                ), ',')
        );

        ApiResponse<Boolean> response = new ApiResponse<>();
        response.setData(this.validateSwap(referenceId, msisdn, downloadedBundleId, channelId, bundleItemIds).getData());

        if(response.getData() == true){

            DownloadedBundle downloadedBundle = profileDAO.getDownloadedBundleMapper().getByProfileMsisdnAndId(msisdn, downloadedBundleId);

            Channel channel = MusicSuiteConstants.DEFAULT_CHANNEL;

            if(channelId != null){
                channel = coreDAO.getChannelMapper().getByIdWithCache(channelId);
            }

            List<BundleItem> swappedBundleItemList = null;

            if(bundleItemIds != null){
                swappedBundleItemList = bundleItemBatchExtractor.extractIds(bundleItemIds);
            }

            if(swappedBundleItemList != null && !swappedBundleItemList.isEmpty()){

                //deleting old content
                List<DownloadedContent> downloadedContentList = profileDAO.getDownloadedContentMapper().getByProfileMsisdnAndBundleId(msisdn, downloadedBundle.getBundle().getId());

                downloadedContentList.stream().forEach(dc -> {

                    try {

                        Collection collection = profileDAO.getCollectionMapper().getByDownloadedContentId(dc.getId());

                        if(collection != null){

                            logger.info("Deleting playlist item with collection id: "+collection.getId());

                            profileDAO.getPlaylistItemMapper().deleteByCollectionId(collection.getId());

                            logger.info("Deleting keymap part with collection id: "+collection.getId());

                            profileDAO.getKeymapPartMapper().deleteByCollectionId(collection.getId());

                            profileDAO.getRecursiveScheduleMapper().unassignCollection(collection);
                            profileDAO.getScheduleMapper().unassignCollection(collection);

                            profileDAO.getCallerGroupMapper().unassignCollection(collection);
                            profileDAO.getCallerListMapper().unassignCollection(collection);
                            profileDAO.getPrefixMapper().unassignCollection(collection);

                            profileDAO.getProfileExtensionMapper().unassignDefaultCollection(collection);

                            logger.info("Deleting collection with id: "+collection.getId());

                            profileDAO.getCollectionMapper().deleteByProfileMsisdnAndId(msisdn, collection.getId());

                        }

                        profileDAO.getDownloadedContentMapper().archive(dc);

                        logger.info("Deleting downloaded content with id: "+dc.getId());

                        profileDAO.getDownloadedContentMapper().deleteByProfileMsisdnAndId(msisdn, dc.getId());


                    } catch(Exception e){
                        throw new RuntimeException(e);
                    }

                });

                //inserting new content
                int inserted = 0;

                for(BundleItem bi : swappedBundleItemList){
                	DownloadedContent downloadedContent = new DownloadedContentBuilder.Builder(msisdn, bi.getContent())
                			.withBundle(downloadedBundle.getBundle())
                			.withChannel(channel)
                			.withService(bi.getService())
                			.build();
//                    DownloadedContent downloadedContent = DownloadedContentBuilder.build
//                    		(bi.getContent(), downloadedBundle, channel, bi.getService());
                    //TODO should it need to change error code again if only swapping
                    downloadedContent.setErrorCode(downloadedBundle.getErrorCode());
                    downloadedContent.setErrorDescription(downloadedBundle.getErrorDescription());

                    logger.info("Inserting downloaded content: {}", downloadedContent);

                    inserted = profileDAO.getDownloadedContentMapper().insert(downloadedContent);

                    if(inserted > 0){

                        logger.info("Activating downloaded content: {}", downloadedContent);

                        inserted = profileDAO.getDownloadedContentMapper().activate(downloadedContent);

                        if(inserted > 0){

                            Collection collection = new Collection();
                            collection.setProfileMsisdn(msisdn);
                            collection.setDownloadedContent(downloadedContent);
                            collection.setServiceId(bi.getService().getId());
                            collection.setEnabled(true);
                            collection.setCopyAllowed(bi.getService().isCopyAllowed());

                            logger.info("Inserting collection: {}", collection);

                            inserted = profileDAO.getCollectionMapper().insert(collection);

                        }

                    }
                    else {
                        break;
                    }

                }

                response.setData(inserted > 0);

            }

        }

        logger.info("Return from method: {}. {}",
        		new Object(){}.getClass().getEnclosingMethod().getName(), response);

        return response;

    }
    
    @DELETE
    @Path("/{downloadedBundleId}/channel/{channelId}/force-terminate/{reason}")
    @ApiOperation("Forced delete of bundle from collection for a specified reason."
    		+ " Used by music-suite-daemon only")
    public ApiResponse<Boolean> forceTerminate(
            @ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.MSISDN) long msisdn,
            @ApiParam(required = true)
            @PathParam("downloadedBundleId") long downloadedBundleId,
            @ApiParam(required = true)
            @PathParam("channelId") long channelId,
            @ApiParam(required = true)
            @PathParam("reason") String reason
    ) throws Exception {

        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        "msisdn="+msisdn,
                        "downloadedBundleId="+downloadedBundleId,
                        "channelId="+channelId,
                        "reason="+reason
                ), ',')
        );
        
        UserTransactionAudit audit = UserTransactionAuditHelper.init(msisdn, ActionCode.FORCE_TERMINATE_BUNDLE,"" + downloadedBundleId);
        audit.setChannel(MusicSuiteConstants.CHANNEL_ID_TO_CODE_MAP.get(channelId));
        httpServletRequest.setAttribute(MusicSuiteConstants.ATTR_AUDIT, audit);
        
        JsonRequest request = JsonRequestHelper.init(referenceId, msisdn, ActionCode.FORCE_TERMINATE_BUNDLE);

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
        	DownloadedBundle selected = profileDAO.getDownloadedBundleMapper().getByProfileMsisdnAndId(msisdn, downloadedBundleId);

            int extractedServicePackageId = 0;
            if(selected != null){
            	
            	Bundle auditBundle = coreDAO.getBundleMapper().getById(selected.getBundle().getId());
            	
            	audit.setActionItemId("" + auditBundle.getId());
                audit.setActionItemName(auditBundle.getName());
                audit.setCpId(auditBundle.getContentProvider().getId().intValue());
                audit.setInitialCampaignId("" + selected.getCampaignId());
                
                request.params().setChannel(UpsMappingHelper.getByChannelId((int)channelId));
                request.params().setServiceParam("" + auditBundle.getId());
                request.params().setServiceParam2(auditBundle.getName());
            	request.params().getServiceParams().put("serviceParams8", reason != null ? reason : "");
            	request.params().getServiceParams().put("initialCampaignId", selected.getCampaignId());

                List<DownloadedContent> downloadedContentList = profileDAO.getDownloadedContentMapper().getByProfileMsisdnAndBundleId(msisdn, selected.getBundle().getId());

                // Assumption: content downloaded under same bundle have same servicePackageId
                if(downloadedContentList  != null && !downloadedContentList.isEmpty()){
                	extractedServicePackageId = downloadedContentList.get(0).getServicePackageId();

                	downloadedContentList.stream().forEach(dc -> {
	                	
	                    try {
	//                    	ServicePackage auditServicePackage = profileDAO.getServicePackageMapper().getServicePackageById(dc.getServicePackageId());
	//                    	audit.setServiceId(auditServicePackage != null ? auditServicePackage.getServiceId() : 0);
	//                    	audit.setServicePackageId(dc.getServicePackageId());
	
	                        Collection collection = profileDAO.getCollectionMapper().getByDownloadedContentId(dc.getId());
	
	                        if(collection != null){
	
	                            logger.info("Deleting playlist item with collection id: "+collection.getId());
	
	                            profileDAO.getPlaylistItemMapper().deleteByCollectionId(collection.getId());
	
	                            logger.info("Deleting keymap part with collection id: "+collection.getId());
	
	                            profileDAO.getKeymapPartMapper().deleteByCollectionId(collection.getId());
	
	                            profileDAO.getRecursiveScheduleMapper().unassignCollection(collection);
	                            profileDAO.getScheduleMapper().unassignCollection(collection);
	
	                            profileDAO.getCallerGroupMapper().unassignCollection(collection);
	                            profileDAO.getCallerListMapper().unassignCollection(collection);
	                            profileDAO.getPrefixMapper().unassignCollection(collection);
	
	                            profileDAO.getProfileExtensionMapper().unassignDefaultCollection(collection);
	
	                            logger.info("Deleting collection with id: "+collection.getId());
	
	                            profileDAO.getCollectionMapper().deleteByProfileMsisdnAndId(msisdn, collection.getId());
	
	                        }
	
	                        profileDAO.getDownloadedContentMapper().archive(dc);
	
	                        logger.info("Deleting downloaded content with id: "+dc.getId());
	
	                        profileDAO.getDownloadedContentMapper().deleteByProfileMsisdnAndId(msisdn, dc.getId());                    
	                    } catch(Exception e){
	                        throw new RuntimeException(e);
	                    }
	
	                });
                }
                logger.info("Deleting all renewal of downloaded bundle with id: "+selected.getId());

                profileDAO.getDownloadedBundleRenewalMapper().deleteByDownloadedBundleId(selected.getId());

                int deleted = profileDAO.getDownloadedBundleMapper().archive(selected);

                if(deleted > 0){

                    logger.info("Deleting downloaded bundle with id: "+selected.getId());

                    deleted = profileDAO.getDownloadedBundleMapper().deleteByProfileMsisdnAndId(msisdn, selected.getId());
                    
                    
                 // check if collection empty, if yes, trigger termination
                    List<Collection> remainingCollection = profileDAO.getCollectionMapper().getByProfileMsisdnAndServiceId(msisdn, 1); // TODO temporary hardcode to check only RBT (service 1)
                    if(remainingCollection == null || remainingCollection.isEmpty() ){
                    	int upsChannelId = UpsMappingHelper.getByChannelId((int)channelId);
                    	int languageId = this.retrieveLanguageIdFromHeader();
                    	if(MusicSuiteConstants.getValueBool("EMPTY_ALBUM_TERMINATE_BY_UPS_GROUP")){
                    		this.upsServices.triggerUpsTerminationByGroup(referenceId, msisdn, upsChannelId, languageId);
                    	}else{
                        	this.upsServices.triggerUpsTermination(referenceId, msisdn, extractedServicePackageId, upsChannelId, languageId);
                    	}
                    }

                }

                response.setData(deleted > 0);

            }
            else {
        		throw new MsisdnDeleteException()
                .set(ApiException.Metadata.ENTITY_NAME, DownloadedBundle.class.getSimpleName())
                .set(ApiException.Metadata.MSISDN, msisdn)
                .set(ApiException.Metadata.RELATED_ID, downloadedBundleId);
            }
        }

        UserTransactionAuditHelper.setResult(audit, response);
        JsonRequestHelper.setResult(request, response);

        logger.info("Return from method: {}. {}",
        		new Object(){}.getClass().getEnclosingMethod().getName(), response);

        return response;

    }   
    
    @POST
    @Path("/delete-by-bundle-id/{bundleId}")
    @ApiOperation("Delete songs from collection by bundleId")
    public ApiResponse<Boolean> postDeleteByBundleId(
            @ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.MSISDN) long msisdn,
            @ApiParam(required = true)
            @PathParam("bundleId") String bundleId
    ) throws Exception {
    	
        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        "msisdn="+msisdn,
                        "bundleId="+bundleId
                ), ',')
        );
        
        JsonRequest request = JsonRequestHelper.init(referenceId, msisdn, ActionCode.REMOVE_BUNDLE);
    	request.params().getServiceParams().put("serviceParams9", bundleId);

        ApiResponse<Boolean> response = new ApiResponse<>();
        response.setData(false);
        
        if(StringUtils.isNumeric(bundleId)) {
        	
        	long validatedBundleId = Long.parseLong(bundleId);
        	List<Collection> collectionList = profileDAO.getCollectionMapper().getByProfileMsisdn(msisdn);
            List<Collection> filteredCollectionList = collectionList.stream()
            		.filter(collection -> collection.getDownloadedContent().getBundle().getId() != null)
            		.filter(collection -> collection.getDownloadedContent().getBundle().getId() == validatedBundleId)
            		.collect(Collectors.toList());
            
            if(filteredCollectionList.size() != 0) {
            	logger.info("Return from method: {}. {}",
            			new Object(){}.getClass().getEnclosingMethod().getName(), response);
            	
            	DownloadedBundle downloadedBundle = profileDAO.getDownloadedBundleMapper()
            			.getByProfileMsisdnAndBundleId(msisdn, filteredCollectionList.get(0).getDownloadedContent().getBundle().getId());
            	
                // filteredCollectionList only has 1 result since API restricts when insert
            	return this.delete(referenceId, msisdn, downloadedBundle.getId());
            }
            else {

                // TODO fix this emulated validation
            	response.setCode(10001);
            	response.setMessage("Entity: Bundle with id: " + bundleId +" is not existed");
            	response.setData(null);
            	response.setUnderlyingError("com.unified.music.api.exception.fail.IdNotExistedException");
            	
            	JsonRequestHelper.setResult(request, response);
                httpServletRequest.setAttribute(MusicSuiteConstants.ATTR_EVENT, request);
            	
            	logger.info("Return from method: {}. {}",
            			new Object(){}.getClass().getEnclosingMethod().getName(), response);
            	
            	return response;
            }
        	
        }
        else {
            
            // TODO fix this emulated validation
        	response.setCode(10001);
        	response.setMessage("Entity: Bundle with id: " + bundleId +" is not existed");
        	response.setData(null);
        	response.setUnderlyingError("com.unified.music.api.exception.fail.IdNotExistedException");

        	JsonRequestHelper.setResult(request, response);
            httpServletRequest.setAttribute(MusicSuiteConstants.ATTR_EVENT, request);
        	
        	logger.info("Return from method: {}. {}",
        			new Object(){}.getClass().getEnclosingMethod().getName(), response);
        	
        	return response;
        }
    }
    
    @POST
    @Path("/delete/{downloadedBundleId}")
    @ApiOperation("Delete songs from collection by downloadedBundleId")
    public ApiResponse<Boolean> postDelete(
            @ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.MSISDN) long msisdn,
            @ApiParam(required = true)
            @PathParam("downloadedBundleId") long downloadedBundleId
    ) throws Exception {
		return this.delete(referenceId, msisdn, downloadedBundleId);
    }

    @DELETE
    @Path("/{downloadedBundleId}")
    @ApiOperation("Delete songs from collection by downloadedBundleId")
    public ApiResponse<Boolean> delete(
            @ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.MSISDN) long msisdn,
            @ApiParam(required = true)
            @PathParam("downloadedBundleId") long downloadedBundleId
    ) throws Exception {

        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        "msisdn="+msisdn,
                        "downloadedBundleId="+downloadedBundleId
                ), ',')
        );
        
        UserTransactionAudit audit = UserTransactionAuditHelper.init(msisdn, ActionCode.REMOVE_BUNDLE,"" + downloadedBundleId);
        httpServletRequest.setAttribute(MusicSuiteConstants.ATTR_AUDIT, audit);
        
        JsonRequest request = JsonRequestHelper.init(referenceId, msisdn, ActionCode.REMOVE_BUNDLE);
        String channelCode = httpServletRequest.getHeader("_channel");
        int upsChannelId = UpsMappingHelper.getByChannelCode(channelCode);
        request.params().setChannel(upsChannelId);
        
        httpServletRequest.setAttribute(MusicSuiteConstants.ATTR_EVENT, request);
        

        ApiResponse<Boolean> response = new ApiResponse<>();
        response.setData(false);

        DownloadedBundle selected = profileDAO.getDownloadedBundleMapper().getByProfileMsisdnAndId(msisdn, downloadedBundleId);

        int extractedServicePackageId = 0;
        int extractedServiceId = 0;
        if(selected != null){
        	Bundle auditBundle = coreDAO.getBundleMapper().getById(selected.getBundle().getId());        	
        	audit.setActionItemId("" + auditBundle.getId());
            audit.setActionItemName(auditBundle.getName());
            audit.setCpId(auditBundle.getContentProvider().getId().intValue());
            audit.setInitialCampaignId("" + selected.getCampaignId());
            auditBundle.getBundleItemList().stream()
	        	.map(BundleItem::getContent).filter(Objects::nonNull)
	        	.map(Content::getRecordLabel).filter(Objects::nonNull)
	        	.map(RecordLabel::getId)
	        	.mapToInt(Long::intValue)
	        	.findFirst().ifPresent(audit::setMusicLabelId);
            
            request.params().setServiceParam("" + auditBundle.getId());
            request.params().setServiceParam2(auditBundle.getName());

            List<DownloadedContent> downloadedContentList = profileDAO.getDownloadedContentMapper().getByProfileMsisdnAndBundleId(msisdn, selected.getBundle().getId());

            // Assumption: content downloaded under same bundle have same servicePackageId
            if(downloadedContentList  != null && !downloadedContentList.isEmpty()){
            	extractedServicePackageId = downloadedContentList.get(0).getServicePackageId();
            	extractedServiceId = downloadedContentList.get(0).getServiceId();
                        
	            downloadedContentList.stream().forEach(dc -> {
	            	
	                try {
	//                	ServicePackage auditServicePackage = profileDAO.getServicePackageMapper().getServicePackageById(dc.getServicePackageId());
	//                	audit.setServiceId(auditServicePackage != null ? auditServicePackage.getServiceId() : 0);
	//                	audit.setServicePackageId(dc.getServicePackageId());
	
	                    Collection collection = profileDAO.getCollectionMapper().getByDownloadedContentId(dc.getId());
	
	                    if(collection != null){
	
	                        logger.info("Deleting playlist item with collection id: "+collection.getId());
	
	                        profileDAO.getPlaylistItemMapper().deleteByCollectionId(collection.getId());
	
	                        logger.info("Deleting keymap part with collection id: "+collection.getId());
	
	                        profileDAO.getKeymapPartMapper().deleteByCollectionId(collection.getId());
	
	                        profileDAO.getRecursiveScheduleMapper().unassignCollection(collection);
	                        profileDAO.getScheduleMapper().unassignCollection(collection);
	
	                        profileDAO.getCallerGroupMapper().unassignCollection(collection);
	                        profileDAO.getCallerListMapper().unassignCollection(collection);
	                        profileDAO.getPrefixMapper().unassignCollection(collection);
	
	                        profileDAO.getProfileExtensionMapper().unassignDefaultCollection(collection);
	
	                        logger.info("Deleting collection with id: "+collection.getId());
	
	                        profileDAO.getCollectionMapper().deleteByProfileMsisdnAndId(msisdn, collection.getId());
	
	                    }
	
	                    profileDAO.getDownloadedContentMapper().archive(dc);
	
	                    logger.info("Deleting downloaded content with id: "+dc.getId());
	
	                    profileDAO.getDownloadedContentMapper().deleteByProfileMsisdnAndId(msisdn, dc.getId());                    
	                } catch(Exception e){
	                    throw new RuntimeException(e);
	                }
	
	            });
            }

            logger.info("Deleting all renewal of downloaded bundle with id: "+selected.getId());

            profileDAO.getDownloadedBundleRenewalMapper().deleteByDownloadedBundleId(selected.getId());

            int deleted = profileDAO.getDownloadedBundleMapper().archive(selected);

            if(deleted > 0){

                logger.info("Deleting downloaded bundle with id: {}", selected.getId());

                deleted = profileDAO.getDownloadedBundleMapper().deleteByProfileMsisdnAndId(msisdn, selected.getId());
                
                
                int languageId = this.retrieveLanguageIdFromHeader();
                
                List<Greeting> greetingList = this.profileDAO.getGreetingMapper().getAllByProfileMsisdnServiceIdOrApprovalStatus(msisdn, 1, ApprovalStatus.APPROVED); // TODO temporary hardcode to check only RBT (service 1)
                
                if(greetingList != null && !greetingList.isEmpty()){
                	logger.info("User still have {} approved greeting(s), skip checking of auto-termination of subscription.", greetingList.size());
                }else{
                	// check if collection empty, if yes, trigger termination
                    List<Collection> remainingCollection = profileDAO.getCollectionMapper().getByProfileMsisdnAndServiceId(msisdn, 1); // TODO temporary hardcode to check only RBT (service 1)
                    if(remainingCollection == null || remainingCollection.isEmpty() ){
                    	if(MusicSuiteConstants.getValueBool("EMPTY_ALBUM_TERMINATE_BY_UPS_GROUP")){
                    		this.upsServices.triggerUpsTerminationByGroup(referenceId, msisdn, upsChannelId, languageId);
                    	}else{
                        	this.upsServices.triggerUpsTermination(referenceId, msisdn, extractedServicePackageId, upsChannelId, languageId);
                    	}
                    }else{
                    	// check if collection of particular servicePackage is empty, if yes, trigger termination
                    	remainingCollection = profileDAO.getCollectionMapper().getByProfileMsisdnServiceIdAndServicePackageId(
                    					msisdn, extractedServiceId, extractedServicePackageId);
                    	
                    	if(remainingCollection == null || remainingCollection.isEmpty() ){
                    		logger.info("Collection of servicePackageId {} is empty, trigger termination to UPS.", extractedServicePackageId);
                    		
                        	this.upsServices.triggerUpsTermination(referenceId, msisdn, extractedServicePackageId, upsChannelId, languageId);
                    	}
                    }
                }                

            }

            response.setData(deleted > 0);

        }
        else {
    		throw new MsisdnDeleteException()
            .set(ApiException.Metadata.ENTITY_NAME, DownloadedBundle.class.getSimpleName())
            .set(ApiException.Metadata.MSISDN, msisdn)
            .set(ApiException.Metadata.RELATED_ID, downloadedBundleId);
        }
        
        UserTransactionAuditHelper.setResult(audit, response);
        JsonRequestHelper.setResult(request, response);

        logger.info("Return from method: {}. {}",
        		new Object(){}.getClass().getEnclosingMethod().getName(), response);

        return response;

    }
    
    @POST
    @Consumes(MediaType.APPLICATION_FORM_URLENCODED_VALUE)
    @Path("/{downloadedBundleId}/channel/{channelId}/reminder")
	public ApiResponse<Boolean> triggerUpsReminder(
			@ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.MSISDN) long msisdn,
            @ApiParam(required = true)
            @PathParam("downloadedBundleId") long downloadedBundleId,
            @ApiParam(required = true)
            @PathParam("channelId") long channelId
            ) throws Exception{
    	
    	logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        "msisdn="+msisdn,
                        "downloadedBundleId="+downloadedBundleId,
                        "channelId="+channelId
                ), ',')
        );
        
		UserTransactionAudit audit = UserTransactionAuditHelper.init(msisdn, ActionCode.REMINDER_RENEW_CONTENT_BUNDLE,"" + downloadedBundleId);
		audit.setChannel(MusicSuiteConstants.CHANNEL_ID_TO_CODE_MAP.get((long)channelId));
        
        httpServletRequest.setAttribute(MusicSuiteConstants.ATTR_AUDIT, audit);
        
    	ApiResponse<Boolean> response = new ApiResponse<>();
    	DownloadedBundle downloadedBundle = profileDAO.getDownloadedBundleMapper().getByProfileMsisdnAndId(msisdn, downloadedBundleId);
        response.setData(this.validateInsertReminder(msisdn, downloadedBundleId, (int)channelId, downloadedBundle).getData());
        if(response.getData() == true){
        	
        	List<DownloadedContent> dc = profileDAO.getDownloadedContentMapper().getByProfileMsisdnAndBundleId(msisdn, downloadedBundle.getBundle().getId());
        	audit.setServicePackageId(dc.get(0).getServicePackageId());
            
            Bundle bundle = coreDAO.getBundleMapper().getById(downloadedBundle.getBundle().getId()); 
            audit.setActionItemId("" + bundle.getId());
            audit.setActionItemName(bundle.getName());
            audit.setCpId(bundle.getContentProvider().getId().intValue());
        	audit.setPriceId(bundle.getDownloadPrice().getId().intValue());
            audit.setPriceAmount(bundle.getDownloadPrice().getValue());
            bundle.getBundleItemList().stream()
	        	.map(BundleItem::getContent).filter(Objects::nonNull)
	        	.map(Content::getRecordLabel).filter(Objects::nonNull)
	        	.map(RecordLabel::getId)
	        	.mapToInt(Long::intValue)
	        	.findFirst().ifPresent(audit::setMusicLabelId);
        	
        	Calendar selectedCalendar = Calendar.getInstance();
        	selectedCalendar.setTime(downloadedBundle.getReminderDate());
        	
        	Calendar calendarNow = Calendar.getInstance();
        	calendarNow.setTime(new Date());
        	
        	// Block accident triggers if not same date as reminder
        	if (downloadedBundle.getReminderDate() != null &&
        			selectedCalendar.get(Calendar.YEAR) == calendarNow.get(Calendar.YEAR) &&
					selectedCalendar.get(Calendar.MONTH) == calendarNow.get(Calendar.MONTH) &&
					selectedCalendar.get(Calendar.DAY_OF_MONTH) == calendarNow.get(Calendar.DAY_OF_MONTH)) {
        		
            	JsonRequest request = JsonRequestHelper.init(referenceId, msisdn, ActionCode.REMINDER_RENEW_CONTENT_BUNDLE);
                httpServletRequest.setAttribute(MusicSuiteConstants.ATTR_EVENT, request);
        		
                Bundle auditBundle = coreDAO.getBundleMapper().getById(downloadedBundle.getBundle().getId());
                
                request.params().setChannel((int)channelId);
                request.params().setServiceParam("" + auditBundle.getId());
                request.params().setServiceParam2(auditBundle.getName());
                request.params().setServiceParam3(DateConverter.convertDateToStringWithUpsDateTimeFormat(downloadedBundle.getExpiryDate()));
                Price renewalPrice = coreDAO.getPriceMapper().getById(downloadedBundle.getRenewalPrice().getId());
                request.params().setServiceParam4("" + downloadedBundle.getDownloadPriceValue());
                request.params().setServiceParam5("" + renewalPrice.getValue());
            	request.params().getServiceParams().put("gifteeMsisdn", downloadedBundle.getGifterMsisdn() != null ? downloadedBundle.getProfileMsisdn() : "");
            	request.params().getServiceParams().put("serviceParams7", downloadedBundle.getDayLifecycle() != null ? downloadedBundle.getDayLifecycle() : "");
                JsonRequestHelper.setResult(request, response);
        	}
        }
        UserTransactionAuditHelper.setResult(audit, response);
    	logger.info("Return from method: {}. {}",
    			new Object(){}.getClass().getEnclosingMethod().getName(), response);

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
