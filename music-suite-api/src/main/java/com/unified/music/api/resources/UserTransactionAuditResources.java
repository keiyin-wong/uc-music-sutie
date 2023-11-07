package com.unified.music.api.resources;

import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.stream.Collectors;
import javax.ws.rs.BeanParam;
import javax.ws.rs.DefaultValue;
import javax.ws.rs.GET;
import javax.ws.rs.HeaderParam;
import javax.ws.rs.Path;
import javax.ws.rs.QueryParam;
import org.apache.commons.lang3.StringUtils;
import org.slf4j.LoggerFactory;
import org.slf4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import com.unified.music.api.beanparam.PaginationBeanParam;
import com.unified.music.api.constants.MusicSuiteConstants;
import com.unified.music.api.model.ApiPagination;
import com.unified.music.api.model.ApiResponse;
import com.unified.music.api.responsebuilder.collection.CollectionResponseBuilder;
import com.unified.music.entities.callergroup.CallerGroup;
import com.unified.music.entities.callerlist.CallerList;
import com.unified.music.entities.collection.Collection;
import com.unified.music.entities.collection.CollectionDefault;
import com.unified.music.entities.collection.CollectionEnableDisable;
import com.unified.music.entities.profileextension.ProfileExtension;
import com.unified.music.entities.service.Service;
import com.unified.music.entities.servicefeatureblacklist.ServiceFeature;
import com.unified.music.entities.servicefeatureblacklist.ServiceFeatureBlacklist;
import com.unified.music.entities.systemconstants.SystemConstants;
import com.unified.music.entities.usertransactionaudit.UserTransactionAudit;
import com.unified.music.profile.dao.mapper.ProfileDAO;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;

@Component
@Path("user-transaction-audit")
@Api(value = "User Transaction Audit Services", produces = MediaType.APPLICATION_JSON_VALUE)
public class UserTransactionAuditResources {
	
    @Autowired
    CollectionResponseBuilder collectionResponseBuilder;
	
	@Autowired
	private ProfileDAO profileDAO; 
	
    private Logger logger = LoggerFactory.getLogger(this.getClass());
	
	@GET
	@Path("/filter-event-history")
	@ApiOperation("Filter UserTransactionAudit by MSISDN, startDate, endDate(optional), paginationBeanParam, sortingOrder(optional, default=asc)")
	public ApiResponse<ApiPagination<UserTransactionAudit>> getFiltered(
            @ApiParam(required = true, value = "ID for tracing and troubleshooting purposes")
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
			@ApiParam(required = true, value = "Mobile Phone Number")
			@QueryParam("profileMsisdn") @DefaultValue(value = " ") String profileMsisdn,
			@ApiParam(required = true, value = "Starting date to query from (format: yyyy-MM-dd)")
			@QueryParam("startDate") String startDate,
			@ApiParam(required = false, value = "Ending date to query to (format: yyyy-MM-dd)")
			@QueryParam("endDate") String endDate,
			@BeanParam PaginationBeanParam paginationBeanParam,
			@ApiParam(required = false, defaultValue = "false", value = "Sort the list by Ascending or Descending order by transaction_date")
			@QueryParam("sortByAscOrder") @DefaultValue(value = "false") Boolean sortByAscOrder,
			@ApiParam(required = false, defaultValue = "", value="Find row based on typed keyword")
            @QueryParam("keyword") String keyword
			) throws Exception{
		
		if (logger.isInfoEnabled()) {
	        logger.info("Start method: {}. {}",
	        		new Object(){}.getClass().getEnclosingMethod().getName(),
	                StringUtils.join(Arrays.asList(
	                        "profileMsisdn="+profileMsisdn,
	                        "startDate="+startDate,
	                        "endDate="+endDate,
	                        "sortByAscOrder="+sortByAscOrder,
	                        paginationBeanParam.toString()
	                ), ',')
	        );	
		}
		
		ApiResponse<ApiPagination<UserTransactionAudit>> response = new ApiResponse<>();
		if (keyword == null || keyword.isEmpty()) {
			keyword = null;
		}
		if (endDate == null || endDate.isEmpty()) {
			endDate = null;
		}
		ApiPagination<UserTransactionAudit> pagination = new ApiPagination<>();
		pagination.setPageNumber(paginationBeanParam.getPageNumber() == null ? 1 : paginationBeanParam.getPageNumber());
		pagination.setTotalRecords(profileDAO.getUserTransactionAuditMapper().countFiltered(profileMsisdn, startDate, endDate, keyword));
		pagination.setPageSize(paginationBeanParam.getPageSize() == null ? pagination.getTotalRecords() : paginationBeanParam.getPageSize());
		pagination.setTotalPages(pagination.getPageSize() == null ? 1 : (int)Math.ceil(pagination.getTotalRecords() / (double) pagination.getPageSize()));
		
		List<UserTransactionAudit> userTransactionAuditList = profileDAO.getUserTransactionAuditMapper().getFiltered(profileMsisdn, startDate, endDate, sortByAscOrder, paginationBeanParam.getLimit(), paginationBeanParam.getOffset(), keyword);
		pagination.setList(userTransactionAuditList);
		response.setData(pagination);
		return response;	
	}
	
	
	@GET
    @Path("/filter-album-details")
    @ApiOperation("List all songs in subscriber's collections for a given service")
    public ApiResponse<ApiPagination<Collection>> getFilteredCollection(
            @ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
            @ApiParam(required = true)
            @QueryParam(MusicSuiteConstants.SERVICE_CODE) String serviceCode,
            @ApiParam(required = true)
            @QueryParam(MusicSuiteConstants.MSISDN) String msisdn,
            @ApiParam(required = false, defaultValue = "", value = "filter by keyword")
            @QueryParam("keyword") String keyword,
            @ApiParam(required = false)
            @BeanParam PaginationBeanParam paginationBeanParam,
			@ApiParam(required = false, defaultValue = "false", value = "Sort the list by Ascending or Descending order by download_date")
			@QueryParam("sortByAscOrder") @DefaultValue(value = "false") Boolean sortByAscOrder,
			@ApiParam(required = false, value = "Starting date to query from (format: yyyy-MM-dd HH:mm:ss)")
			@QueryParam("startDate") String startDate,
			@ApiParam(required = false, value = "Ending date to query to (format: yyyy-MM-dd HH:mm:ss)")
			@QueryParam("endDate") String endDate
            ) throws Exception {
		if (logger.isInfoEnabled()) {
	        logger.info("Start method: {}. {}",
	        		new Object(){}.getClass().getEnclosingMethod().getName(),
	                StringUtils.join(Arrays.asList(
	                        "serviceCode="+serviceCode,
	                        "msisdn="+msisdn,
	                        "keyword="+keyword,
	                        "pagination="+paginationBeanParam.toString(),
	                        "sortByAscOrder="+sortByAscOrder,
	                        "startDate="+startDate,
	                        "endDate="+endDate
	                ), ',')
	        );
		}


        ApiResponse<ApiPagination<Collection>> response = new ApiResponse<>();
        
        Service service = MusicSuiteConstants.SERVICE_MAP.get(serviceCode);
        
        ApiPagination<Collection> pagination = new ApiPagination<>();
        pagination.setPageNumber(paginationBeanParam.getPageNumber() == null ? 1 : paginationBeanParam.getPageNumber());
        pagination.setTotalRecords(profileDAO.getCollectionMapper().countFilteredCollection(msisdn, service.getId(), null, startDate, endDate));
        pagination.setPageSize(paginationBeanParam.getPageSize() == null ? pagination.getTotalRecords() : paginationBeanParam.getPageSize());
        pagination.setTotalPages(pagination.getPageSize() == null ? 1 : (int)Math.ceil(pagination.getTotalRecords() / (double) pagination.getPageSize()));
        
        List<Collection> collectionList = profileDAO.getCollectionMapper().getFilteredCollection(
        		msisdn, 
        		service.getId(), 
        		null, 
        		1000, 
        		paginationBeanParam.getOffset(), 
        		sortByAscOrder,
        		startDate,
        		endDate
        		);
        
        long convertedMsisdn = 0;
        if (msisdn != null && !msisdn.isEmpty()) {
        	convertedMsisdn = Long.parseLong(msisdn);
        }
        List<CallerList> callerListList = profileDAO.getCallerListMapper().getFilteredByProfileMsisdnAndServiceId(convertedMsisdn, service.getId(), null, null, null, null, null);
        List<CallerGroup> callerGroupList = profileDAO.getCallerGroupMapper().getFilteredByProfileMsisdnAndServiceId(convertedMsisdn, service.getId(), null, null, null, null, null);
        
        ProfileExtension profileExtension = profileDAO.getProfileExtensionMapper().getByProfileMsisdnAndServiceId(convertedMsisdn, service.getId());

        pagination.setList(collectionList.stream().map((Collection c) -> {
            try {
            	// Logic to allow set collection as default 
            	CollectionDefault collectionDefault = new CollectionDefault();
                if (profileExtension != null) {
                	// Greeting as default
                	if (profileExtension.isGreetingAsDefault() && profileExtension.getDefaultGreetingId() != null) {
                		collectionDefault.setDefaultCollection(false);
                	} else if ((profileExtension.getDefaultCollection() != null && profileExtension.getDefaultCollection().getDownloadedContent() != null
                			&& profileExtension.getDefaultCollection().getDownloadedContent().getContent() != null 
                			&& c.getDownloadedContent() != null && c.getDownloadedContent().getContent() != null)
                			&& profileExtension.getDefaultCollection().getDownloadedContent().getContent().getId().equals(c.getDownloadedContent().getContent().getId())) {
                		// Got default content
                		collectionDefault.setDefaultCollection(true);
                	} else {
                		collectionDefault.setDefaultCollection(false);
                	}
                }
                boolean allowSetAsDefault = false;
                if (c.getActivationStatus() == 1 && !collectionDefault.isDefaultCollection()) {
                	allowSetAsDefault = true;
            		for (CallerList callerList: callerListList) {
            			if ((c.getDownloadedContent() != null && c.getDownloadedContent().getContent() != null
            					&& callerList.getCollection() != null && callerList.getCollection().getDownloadedContent() != null && callerList.getCollection().getDownloadedContent().getContent() != null)
            					&& (c.getDownloadedContent().getContent().getId().equals(callerList.getCollection().getDownloadedContent().getContent().getId()))) {
            				allowSetAsDefault = false;
            				break;
            			}
            		}
            		for (CallerGroup callerGroup: callerGroupList) {
            			if ((c.getDownloadedContent() != null && c.getDownloadedContent().getContent() != null
            					&& callerGroup.getCollection() != null && callerGroup.getCollection().getDownloadedContent() != null && callerGroup.getCollection().getDownloadedContent().getContent() != null) 
            					&& c.getDownloadedContent().getContent().getId().equals(callerGroup.getCollection().getDownloadedContent().getContent().getId())) {
            				allowSetAsDefault = false;
            				break;
            			}
            		}
                }
                collectionDefault.setAllowSetAsDefault(allowSetAsDefault);
                
                // Logic to allow enable/disable the collection
                CollectionEnableDisable collectionEnableDisable = new CollectionEnableDisable();
                collectionEnableDisable.setActivationStatus(c.getActivationStatus());
                collectionEnableDisable.setEnabled(c.isEnabled());
                
                c.setCollectionDefault(collectionDefault);
                c.setCollectionEnableDisable(collectionEnableDisable);
                return collectionResponseBuilder.build(c);
            }
            catch (Exception e){
                throw new RuntimeException(e);
            }
        })
        .filter(c -> {
        	if(keyword == null || keyword.isEmpty()) {
        		return true;
        	} else {
            	return this.collectionListFilterByKeyword(c, keyword);
        	}
        })
        .limit(paginationBeanParam.getPageSize() == null ? pagination.getTotalRecords() : paginationBeanParam.getPageSize())
        .collect(Collectors.toList()));
        
        if (keyword != null && !keyword.isEmpty()) {
        	int totalRecords = 0;
        	for (Collection collection: collectionList) { 
        		if(this.collectionListFilterByKeyword(collection, keyword)) {
            		totalRecords++;
            	}
        	}
            pagination.setTotalRecords(totalRecords);
        }
        response.setData(pagination);
        return response;
    }
	
	
	private boolean collectionListFilterByKeyword(Collection c, String keyword) {
		DateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");
		return dateFormat.format(c.getDownloadedContent().getDownloadDate()).contains(keyword) ||
    			(c.getServicePackageName() != null && !c.getServicePackageName().isEmpty() && 
    			c.getServicePackageName().toLowerCase().contains(keyword.toLowerCase())) ||
    			c.getDownloadedContent().getContent().getId().toString().contains(keyword) ||
    			c.getDownloadedContent().getContent().getName().toLowerCase().contains(keyword.toLowerCase()) ||
    			c.getDownloadedContent().getDayLifecycle().toString().contains(keyword) ||
    			c.getDownloadChannel().toLowerCase().contains(keyword.toLowerCase()) ||
    			(c.getCollectionDefault().isDefaultCollection() && "default".contains(keyword)) ||
    			dateFormat.format(c.getDownloadedContent().getExpiryDate()).contains(keyword);
	}
	
	
	@GET
	@Path("/form-field")
	public Map<String, Object> getCustomerServiceForms() throws Exception {
		Map<String, Object> returnMap = new HashMap<>();
		returnMap.put("serviceBundleIdPriorityList", MusicSuiteConstants.SERVICE_BUNDLE_ID_PRIORITY_LIST);
		returnMap.put("serviceBundleIdWhenSubscribe", MusicSuiteConstants.SERVICE_BUNDLE_ID_WHEN_SUBSCRIBE);
		    	
    	List<SystemConstants> serviceFeatureBlacklistConstants = this.profileDAO.getSystemConstantsMapper().getSystemConstantsByConstantName("SERVICE_FEATURE_BLACKLIST");
    	List<ServiceFeature> serviceFeatureBlacklistList = serviceFeatureBlacklistConstants.stream()
    			.filter(Objects::nonNull)
    			.map(feature -> {
    				ServiceFeature serviceFeature = new ServiceFeature();
    	    		serviceFeature.setFeatureId(Integer.parseInt(feature.getConstantKey()));
    	    		serviceFeature.setFeatureName(feature.getConstantDisplay());
    	    		return serviceFeature;
    			})
    			.sorted(Comparator.comparingInt(ServiceFeature::getFeatureId)) // ensure "Disable All" as first item
    			.collect(Collectors.toList());
    	    	
    	returnMap.put("serviceBundleIdWhenBlacklistSubscription", MusicSuiteConstants.SERVICE_BUNDLE_ID_WHEN_BLACKLIST_SUBSCRIPTION);
    	returnMap.put("serviceBundleIdWhenToggleServiceAvailability", MusicSuiteConstants.SERVICE_BUNDLE_ID_WHEN_TOGGLE_SERVICE_AVAILABILITY);
    	returnMap.put("msisdnRegex", MusicSuiteConstants.MSISDN_REGEX);
    	returnMap.put("servicePackageList", profileDAO.getServicePackageMapper().getAllServicePackages());
    	
    	returnMap.put("setContentDefaultSupport", MusicSuiteConstants.SET_CONTENT_DEFAULT_SUPPORT);
    	returnMap.put("enableDisablePlaybackRBTSupport", MusicSuiteConstants.ENABLE_DISABLE_PLAYBACK_RBT_SUPPORT);
    	
    	returnMap.put("showCallerListTab", MusicSuiteConstants.SHOW_CALLER_LIST_TAB);
    	returnMap.put("allowEditCallerListGroup", MusicSuiteConstants.ALLOW_EDIT_CALLER_LIST_GROUP);

    	returnMap.put("serviceFeatureBlacklistList", serviceFeatureBlacklistList);
    	
    	returnMap.put("callerGroupOverwriteValue", MusicSuiteConstants.CALLER_GROUP_OVERWRITE_VALUE);
		return returnMap;
	}
}