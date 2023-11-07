package com.unified.music.api.resources;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import javax.servlet.http.HttpServletRequest;
import javax.ws.rs.BeanParam;
import javax.ws.rs.Consumes;
import javax.ws.rs.DELETE;
import javax.ws.rs.GET;
import javax.ws.rs.HeaderParam;
import javax.ws.rs.POST;
import javax.ws.rs.PUT;
import javax.ws.rs.Path;
import javax.ws.rs.PathParam;
import javax.ws.rs.QueryParam;
import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import com.unified.music.api.beanparam.PaginationBeanParam;
import com.unified.music.api.beanparam.callerlist.CallerListBeanParam;
import com.unified.music.api.constants.MusicSuiteConstants;
import com.unified.music.api.exception.ApiException;
import com.unified.music.api.exception.fail.CallerListFullException;
import com.unified.music.api.exception.fail.CallerMsisdnInvalidException;
import com.unified.music.api.exception.fail.CallerNameInvalidException;
import com.unified.music.api.exception.fail.IdNotExistedException;
import com.unified.music.api.exception.fail.MsisdnDeleteException;
import com.unified.music.api.exception.fail.UnrelatedServiceException;
import com.unified.music.api.exception.fail.greeting.GreetingNotApprovedException;
import com.unified.music.api.exception.fail.greeting.GreetingNotExistedException;
import com.unified.music.api.model.ApiPagination;
import com.unified.music.api.model.ApiResponse;
import com.unified.music.api.responsebuilder.callerlist.CallerListResponseBuilder;
import com.unified.music.api.utils.helper.JsonRequestHelper;
import com.unified.music.api.utils.helper.UserTransactionAuditHelper;
import com.unified.music.core.dao.mapper.CoreDAO;
import com.unified.music.entities.ActionCode;
import com.unified.music.entities.Translation;
import com.unified.music.entities.Approvable.ApprovalStatus;
import com.unified.music.entities.callerlist.CallerList;
import com.unified.music.entities.collection.Collection;
import com.unified.music.entities.content.Content;
import com.unified.music.entities.downloadedcontent.DownloadedContent;
import com.unified.music.entities.greeting.Greeting;
import com.unified.music.entities.keymap.Keymap;
import com.unified.music.entities.playlist.Playlist;
import com.unified.music.entities.profileextension.ProfileExtension;
import com.unified.music.entities.schedule.Schedule;
import com.unified.music.entities.service.Service;
import com.unified.music.entities.servicepackage.ServicePackageExtension;
import com.unified.music.entities.usertransactionaudit.UserTransactionAudit;
import com.unified.music.profile.dao.mapper.ProfileDAO;
import com.unified.ups.common.jms.model.JsonRequest;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;

@Component
@Path("service/{"+MusicSuiteConstants.SERVICE_CODE+"}/profile/{"+MusicSuiteConstants.MSISDN+"}/caller-list")
@Api(value = "Caller List Services", produces = MediaType.APPLICATION_JSON_VALUE)
public class CallerListResource {
	
    @Autowired
    CoreDAO coreDAO;
    
    @Autowired
    ProfileDAO profileDAO;
	
	@Autowired 
	HttpServletRequest httpServletRequest;

    @Autowired
    private CallerListResponseBuilder callerListResponseBuilder;
    
    private Logger logger = LoggerFactory.getLogger(this.getClass());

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
    @ApiOperation("Get list of all caller list setting")
    public ApiResponse<List<CallerList>> getByServiceAll(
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
        ApiResponse<List<CallerList>> response = new ApiResponse<>();
        Service service = MusicSuiteConstants.SERVICE_MAP.get(serviceCode);
        List<CallerList> callerListList = profileDAO.getCallerListMapper().getByProfileMsisdnAndServiceId(msisdn, service.getId());
        response.setData(callerListList.stream().map((CallerList cl) -> {
            try {
                return callerListResponseBuilder.build(cl);
            }
            catch (Exception e){
                throw new RuntimeException(e);
            }
        }).collect(Collectors.toList()));
        return response;
    }
    
    
    @GET
    @Path("/filter")
    @ApiOperation("Get list of all caller list setting filtered by keyword if provided")
    public ApiResponse<ApiPagination<CallerList>> getByServiceFiltered(
    		@ApiParam(required = true)
    		@HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
    		@ApiParam(required = true)
    		@PathParam(MusicSuiteConstants.SERVICE_CODE) String serviceCode,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.MSISDN) long msisdn,
            @ApiParam(required = false)
            @QueryParam(MusicSuiteConstants.KEYWORD) String keyword,
            @BeanParam PaginationBeanParam paginationBeanParam,
            @ApiParam(required = false, value = "Starting date to query from (format: yyyy-MM-dd HH:mm:ss)")
			@QueryParam("startDate") String startDate,
			@ApiParam(required = false, value = "Ending date to query to (format: yyyy-MM-dd HH:mm:ss)")
			@QueryParam("endDate") String endDate
    		) throws Exception {
        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        "serviceCode="+serviceCode,
                        "msisdn="+msisdn,
                        "keyword="+keyword,
                        paginationBeanParam.toString(),
                        "startDate="+startDate,
                        "endDate="+endDate
                ), ',')
        );
        ApiResponse<ApiPagination<CallerList>> response = new ApiResponse<>();
        ApiPagination<CallerList> pagination = new ApiPagination<>();
        if (keyword == null || keyword.isEmpty()) {
        	keyword = null;
        }
        Service service = MusicSuiteConstants.SERVICE_MAP.get(serviceCode);
        pagination.setPageNumber(paginationBeanParam.getPageNumber() == null ? 1 : paginationBeanParam.getPageNumber());
        pagination.setTotalRecords(profileDAO.getCallerListMapper().countFilteredByProfileMsisdnAndServiceId(msisdn, service.getId(), keyword, startDate, endDate));
        pagination.setPageSize(paginationBeanParam.getPageSize() == null ? pagination.getTotalRecords() : paginationBeanParam.getPageSize());
        pagination.setTotalPages(pagination.getPageSize() == null ? 1 : (int)Math.ceil(pagination.getTotalRecords() / (double) pagination.getPageSize()));
        
        List<CallerList> callerListList = profileDAO.getCallerListMapper().getFilteredByProfileMsisdnAndServiceId(msisdn, service.getId(), keyword, paginationBeanParam.getLimit(), paginationBeanParam.getOffset(), startDate, endDate);

        pagination.setList(callerListList.stream().map(cl -> {
        	try {
        		return callerListResponseBuilder.build(cl);
        	} catch (Exception e) {
        		throw new RuntimeException(e);
        	}
        }).collect(Collectors.toList()));
        response.setData(pagination);
        return response;
    }
    

    @GET
    @Path("/{callerListId}")
    public ApiResponse<CallerList> getByServiceAndId(
            @ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.SERVICE_CODE) String serviceCode,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.MSISDN) long msisdn,
            @ApiParam(required = true)
            @PathParam("callerListId") long callerListId
    ) throws Exception {

        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        "serviceCode="+serviceCode,
                        "msisdn="+msisdn,
                        "callerListId="+callerListId
                ), ',')
        );

        ApiResponse<CallerList> response = new ApiResponse<>();

        Service service = MusicSuiteConstants.SERVICE_MAP.get(serviceCode);

        CallerList selected = profileDAO.getCallerListMapper().getByProfileMsisdnAndId(msisdn, callerListId);

        if(selected != null && selected.getServiceId() == service.getId()){
            response.setData(callerListResponseBuilder.build(selected));
        }

        logger.info("Return from method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                response.toString());

        return response;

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
            @BeanParam CallerListBeanParam callerListBeanParam
    ) throws Exception {

        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        "serviceCode="+serviceCode,
                        "msisdn="+msisdn,
                        callerListBeanParam.toString()
                ), ',')
        );

        ApiResponse<Boolean> response = new ApiResponse<>();
        response.setData(true);

        Service service = MusicSuiteConstants.SERVICE_MAP.get(serviceCode);

        if(callerListBeanParam.getCallerName() == null || callerListBeanParam.getCallerName().isEmpty()){
            throw new CallerNameInvalidException()
                    .set(ApiException.Metadata.VALUE, callerListBeanParam.getCallerName());
        }

        if(callerListBeanParam.getCallerMsisdn() == null){
            throw new CallerMsisdnInvalidException()
                    .set(ApiException.Metadata.MSISDN, callerListBeanParam.getCallerMsisdn());
        }
               
        CallerList caller = profileDAO.getCallerListMapper().getByProfileMsisdnAndCallerMsisdn(msisdn, callerListBeanParam.getCallerMsisdn());
		boolean isInsert = (caller == null);		
        
		if(isInsert){
			// check if caller list is full
	        ProfileExtension profileExtension = 
	        		profileDAO.getProfileExtensionMapper().getByProfileMsisdnAndServiceId(msisdn, service.getId());
	        if(profileExtension != null){
	        	ServicePackageExtension servicePackageExtension = profileDAO.getServicePackageMapper().getServicePackageExtensionByServicePackageIdAndProperty(
	        			profileExtension.getServicePackageId(), 
	        			MusicSuiteConstants.SERVICE_PACKAGE_PROPERTY_RBT_CALLERLIST_SIZE);
	        	
	        	if(servicePackageExtension != null){
	        		long callerListAllowedSize = Long.parseLong( servicePackageExtension.getValue1() );
	        		
	        		logger.info("Caller List size allowed: {}", callerListAllowedSize);
	            	
	            	List<CallerList> callerList = profileDAO.getCallerListMapper().getByProfileMsisdnAndServiceId(msisdn, service.getId());
	            	
	            	if(callerList != null && callerList.size() >= callerListAllowedSize){
	            		throw new CallerListFullException().set(ApiException.Metadata.VALID_VALUES, callerListAllowedSize);
	            	}
	        	}else{
	        		logger.warn("ServicePackageExtension not found for servicePackageId = {}, property = {}", 
	        				profileExtension.getServicePackageId(), 
	            			MusicSuiteConstants.SERVICE_PACKAGE_PROPERTY_RBT_CALLERLIST_SIZE);
	        	}      	
	        	
	        }
		}
        
        
        if(callerListBeanParam.getCollectionId() == null && callerListBeanParam.getContentId() != null){
        	DownloadedContent downloadedContent = 
        			this.profileDAO.getDownloadedContentMapper().getByProfileMsisdnContentIdServiceId(
        					msisdn, callerListBeanParam.getContentId(), service.getId());
        	
        	if(downloadedContent == null){
        		logger.info("Given content Id not found from user's downloaded content: {}", callerListBeanParam.getContentId());
        		
        		throw new IdNotExistedException()
	                .set(ApiException.Metadata.ENTITY_NAME, Content.class.getSimpleName())
	                .set(ApiException.Metadata.ID, callerListBeanParam.getContentId());
        	}else{
        		Collection collection = this.profileDAO.getCollectionMapper().getByDownloadedContentId(downloadedContent.getId());
        		if(collection == null){
        			logger.info("Given downloaded content ID not found from user's collection: {}", downloadedContent.getId());
        		}else{
        			callerListBeanParam.setCollectionId(collection.getId());
        		}
        	}
        }else if(callerListBeanParam.getCollectionId() != null){

            Collection collection = profileDAO.getCollectionMapper().getByProfileMsisdnAndId(msisdn, callerListBeanParam.getCollectionId());

            if(collection == null){
                throw new IdNotExistedException()
                        .set(ApiException.Metadata.ENTITY_NAME, Collection.class.getSimpleName())
                        .set(ApiException.Metadata.ID, callerListBeanParam.getCollectionId());
            }
            
            if(collection.getServiceId() != service.getId()){
                throw new UnrelatedServiceException()
                        .set(ApiException.Metadata.ENTITY_NAME, Collection.class.getSimpleName())
                        .set(ApiException.Metadata.ID, callerListBeanParam.getCollectionId())
                        .set(ApiException.Metadata.CODE, service.getCode());
            }

        }
        
        // 1 = random greeting
        if(callerListBeanParam.getGreetingId() != null && callerListBeanParam.getGreetingId().longValue() != 1){
        	Greeting greeting = profileDAO.getGreetingMapper().getById(callerListBeanParam.getGreetingId());
        	if(greeting == null || greeting.getProfileMsisdn() != msisdn){
        		throw new GreetingNotExistedException()
        		.set(ApiException.Metadata.ENTITY_NAME, "Greeting")
                .set(ApiException.Metadata.ID, callerListBeanParam.getGreetingId())
                .set(ApiException.Metadata.CODE, service.getCode());
        	}
        	if (greeting.getApprovalStatus() != ApprovalStatus.APPROVED) {
        		throw new GreetingNotApprovedException()
        		.set(ApiException.Metadata.ID, callerListBeanParam.getGreetingId());
        	}
        }

        if(callerListBeanParam.getPlaylistId() != null){

            Playlist playlist = profileDAO.getPlaylistMapper().getByProfileMsisdnAndId(msisdn, callerListBeanParam.getPlaylistId());

            if(playlist == null){
                throw new IdNotExistedException()
                        .set(ApiException.Metadata.ENTITY_NAME, Playlist.class.getSimpleName())
                        .set(ApiException.Metadata.ID, callerListBeanParam.getPlaylistId());
            }

            if(playlist.getServiceId() != service.getId()){
                throw new UnrelatedServiceException()
                        .set(ApiException.Metadata.ENTITY_NAME, Playlist.class.getSimpleName())
                        .set(ApiException.Metadata.ID, callerListBeanParam.getPlaylistId())
                        .set(ApiException.Metadata.CODE, service.getCode());
            }

        }

        if(callerListBeanParam.getKeymapId() != null){

            Keymap keymap = profileDAO.getKeymapMapper().getByProfileMsisdnAndId(msisdn, callerListBeanParam.getKeymapId());

            if(keymap == null){
                throw new IdNotExistedException()
                        .set(ApiException.Metadata.ENTITY_NAME, Keymap.class.getSimpleName())
                        .set(ApiException.Metadata.ID, callerListBeanParam.getKeymapId());
            }

            if(keymap.getServiceId() != service.getId()){
                throw new UnrelatedServiceException()
                        .set(ApiException.Metadata.ENTITY_NAME, Keymap.class.getSimpleName())
                        .set(ApiException.Metadata.ID, callerListBeanParam.getKeymapId())
                        .set(ApiException.Metadata.CODE, service.getCode());
            }

        }

        if(callerListBeanParam.getScheduleId() != null){

            Schedule schedule = profileDAO.getScheduleMapper().getByProfileMsisdnAndId(msisdn, callerListBeanParam.getScheduleId());

            if(schedule == null){
                throw new IdNotExistedException()
                        .set(ApiException.Metadata.ENTITY_NAME, Schedule.class.getSimpleName())
                        .set(ApiException.Metadata.ID, callerListBeanParam.getScheduleId());
            }

            if(schedule.getServiceId() != service.getId()){
                throw new UnrelatedServiceException()
                        .set(ApiException.Metadata.ENTITY_NAME, Schedule.class.getSimpleName())
                        .set(ApiException.Metadata.ID, callerListBeanParam.getScheduleId())
                        .set(ApiException.Metadata.CODE, service.getCode());
            }

        }

        logger.info("Return from method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                response.toString());

        return response;
    }
    
    @POST
    @Path("/insert-by-service")
    @Consumes(MediaType.APPLICATION_FORM_URLENCODED_VALUE)
    @ApiOperation("Create new caller list setting (For CS)")
    public ApiResponse<Boolean> insertByServiceForCS(
            @ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.SERVICE_CODE) String serviceCode,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.MSISDN) long msisdn,
            @BeanParam CallerListBeanParam callerListBeanParam
            ) throws Exception {
    	
        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        "serviceCode="+serviceCode,
                        "msisdn="+msisdn,
                        callerListBeanParam.toString()
                ), ',')
        );
        
        return this.insertByService(referenceId, serviceCode, msisdn, callerListBeanParam);
    }
    

    @POST
    @Consumes(MediaType.APPLICATION_FORM_URLENCODED_VALUE)
    @ApiOperation("Create new caller list setting")
    public ApiResponse<Boolean> insertByService(
            @ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.SERVICE_CODE) String serviceCode,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.MSISDN) long msisdn,
            @BeanParam CallerListBeanParam callerListBeanParam
    ) throws Exception {

        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        "serviceCode="+serviceCode,
                        "msisdn="+msisdn,
                        callerListBeanParam.toString()
                ), ',')
        );
        
        // User audit object into request attribute, to be process by Filter
        UserTransactionAudit audit = UserTransactionAuditHelper.init(msisdn, ActionCode.SET_CALLER_LIST, "" + callerListBeanParam.getCollectionId());
        audit.setActionItemName(ActionCode.SET_CALLER_LIST.getDescription());
        audit.setServiceId(MusicSuiteConstants.SERVICE_MAP.get(serviceCode).getId());

        httpServletRequest.setAttribute(MusicSuiteConstants.ATTR_AUDIT, audit);
        
        // JsonRequest object as notification added into request attribute, to be process by Filter
        JsonRequest request = JsonRequestHelper.init(referenceId, msisdn, ActionCode.SET_CALLER_LIST);
        request.params().setServiceParam("" + callerListBeanParam.getCallerMsisdn());
        request.params().setServiceParam2(callerListBeanParam.getCallerName());

		request.params().getServiceParams().put("callerMsisdn", callerListBeanParam.getCallerMsisdn());
        request.params().getServiceParams().put("callerName", callerListBeanParam.getCallerName());
        
        httpServletRequest.setAttribute(MusicSuiteConstants.ATTR_EVENT, request);
        
        ApiResponse<Boolean> response = new ApiResponse<>();
        response.setData(this.validateInsertByService(referenceId, serviceCode, msisdn, callerListBeanParam).getData());

        if(response.getData() == true){
            
        	// Some audit logging and ups json request formation
        	if(callerListBeanParam.getCollectionId() != null && callerListBeanParam.getCollectionId().longValue() != 0){
        		Collection selectedCollection = profileDAO.getCollectionMapper().getByProfileMsisdnAndId(
                		msisdn, callerListBeanParam.getCollectionId());
                Content selectedContent = coreDAO.getContentMapper().getById(selectedCollection.getDownloadedContent().getContentId());
                
                audit.setCollectionId(selectedCollection.getId());
                audit.setContentId("" + selectedContent.getId());
                audit.setServicePackageId(selectedCollection.getServicePackageId());
                
                            
            	audit.setActionItemId("" + callerListBeanParam.getCallerMsisdn() + " / " + selectedContent.getId());
                audit.setActionItemName(callerListBeanParam.getCallerName() + " / " +  selectedContent.getName());
        		audit.setCpId(-1);
        		audit.setMusicLabelId(-1);      
        		
        		request.params().setServiceParam3("" + selectedContent.getName());
        		request.params().getServiceParams().put("contentId", selectedContent.getId());
        		List<Translation> translationList = selectedContent.getTranslationList();
            	for (Translation translation : translationList) {
            		if(translation.getName() != null){
            		request.params().getServiceParams().put(
            				"contentName-" + translation.getLanguage().getLanguageCode(), translation.getName());
				
            		}
            	}
        		
        	}
            
			CallerList callerList = profileDAO.getCallerListMapper().getByProfileMsisdnAndCallerMsisdn(msisdn, callerListBeanParam.getCallerMsisdn());
			boolean hasExisting = true;
			
			if(callerList == null){
				callerList = new CallerList();
				hasExisting = false;
			}			
			
            callerList.setProfileMsisdn(msisdn);
            callerList.setCallerName(callerListBeanParam.getCallerName());
            callerList.setCallerMsisdn(callerListBeanParam.getCallerMsisdn());
            callerList.setEnabled(true);
            callerList.setServiceId(MusicSuiteConstants.SERVICE_MAP.get(serviceCode).getId());
            if(callerListBeanParam != null && callerListBeanParam.getGreetingEnabled() != null){
            	callerList.setGreetingEnabled(callerListBeanParam.getGreetingEnabled());
            	
            	if(callerList.isGreetingEnabled()){
            		Greeting greeting = new Greeting();
            		greeting.setId(callerListBeanParam.getGreetingId());
            		
            		callerList.setGreeting(greeting);
            		
            		request.params().setServiceParam3(""); // no content name for greeting
            		audit.setGreetingId(callerListBeanParam.getGreetingId());
                    
            		if(callerListBeanParam.getGreetingId().longValue() == 1){
            			// random greeting
            			audit.setActionItemId("" + callerListBeanParam.getCallerMsisdn() + " / Random Greeting");
                        audit.setActionItemName(callerListBeanParam.getCallerName() + " / Random Greeting");
            		}else{
            			audit.setActionItemId("" + callerListBeanParam.getCallerMsisdn() + " / Greeting " +  callerListBeanParam.getGreetingId());
                        audit.setActionItemName(callerListBeanParam.getCallerName() + " / Greeting " +  callerListBeanParam.getGreetingId());                		
            		}
                	audit.setCpId(-1);
            		audit.setMusicLabelId(-1); 
            	}
            }else{
            	callerList.setGreetingEnabled(false);
            }
            

            if(callerListBeanParam.getCollectionId() != null){
                Collection collection = new Collection();
                collection.setId(callerListBeanParam.getCollectionId());
                callerList.setCollection(collection);
            }

            if(callerListBeanParam.getPlaylistId() != null){
                Playlist playlist = new Playlist();
                playlist.setId(callerListBeanParam.getPlaylistId());
                callerList.setPlaylist(playlist);
            }

            if(callerListBeanParam.getKeymapId() != null){
                Keymap keymap = new Keymap();
                keymap.setId(callerListBeanParam.getKeymapId());
                callerList.setKeymap(keymap);
            }

            if(callerListBeanParam.getScheduleId() != null){
                Schedule schedule = new Schedule();
                schedule.setId(callerListBeanParam.getScheduleId());
                callerList.setSchedule(schedule);
            }

            if(hasExisting){
            	logger.info("Updating caller list: {}", callerList);
            	
            	int updated = profileDAO.getCallerListMapper().update(callerList);
                response.setData((updated > 0));
            }else{
            	logger.info("Inserting caller list: {}", callerList);

                int inserted = profileDAO.getCallerListMapper().insert(callerList);
                response.setData(inserted > 0);
            }		
		}
        
        UserTransactionAuditHelper.setResult(audit, response);
        JsonRequestHelper.setResult(request, response);
        
        
        logger.info("Return from method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                response.toString());

        return response;

    }

    @PUT
    @Consumes(MediaType.APPLICATION_FORM_URLENCODED_VALUE)
    @Path("/{callerListId}/validate")
    public ApiResponse<Boolean> validateUpdateByService(
            @ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.SERVICE_CODE) String serviceCode,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.MSISDN) long msisdn,
            @ApiParam(required = true)
            @PathParam("callerListId") long callerListId,
            @BeanParam CallerListBeanParam callerListBeanParam
    ) throws Exception {

        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        "serviceCode="+serviceCode,
                        "msisdn="+msisdn,
                        "callerListId="+callerListId,
                        callerListBeanParam.toString()
                ), ',')
        );

        ApiResponse<Boolean> response = new ApiResponse<>();
        response.setData(true);

        Service service = MusicSuiteConstants.SERVICE_MAP.get(serviceCode);

        CallerList callerList = profileDAO.getCallerListMapper().getByProfileMsisdnAndId(msisdn, callerListId);

        if(callerList == null){
            throw new IdNotExistedException()
                    .set(ApiException.Metadata.ENTITY_NAME, CallerList.class.getSimpleName())
                    .set(ApiException.Metadata.ID, callerListId);
        }

        if(callerList.getServiceId() != service.getId()){
            throw new UnrelatedServiceException()
                    .set(ApiException.Metadata.ENTITY_NAME, CallerList.class.getSimpleName())
                    .set(ApiException.Metadata.ID, callerListId)
                    .set(ApiException.Metadata.CODE, service.getCode());
        }

        if(callerListBeanParam.getCollectionId() != null){

            Collection collection = profileDAO.getCollectionMapper().getByProfileMsisdnAndId(msisdn, callerListBeanParam.getCollectionId());

            if(collection == null){
                throw new IdNotExistedException()
                        .set(ApiException.Metadata.ENTITY_NAME, Collection.class.getSimpleName())
                        .set(ApiException.Metadata.ID, callerListBeanParam.getCollectionId());
            }

            if(collection.getServiceId() != service.getId()){
                throw new UnrelatedServiceException()
                        .set(ApiException.Metadata.ENTITY_NAME, Collection.class.getSimpleName())
                        .set(ApiException.Metadata.ID, callerListBeanParam.getCollectionId())
                        .set(ApiException.Metadata.CODE, service.getCode());
            }

        }
        
        // 1 = random greeting
        if(callerListBeanParam.getGreetingId() != null && callerListBeanParam.getGreetingId().longValue() != 1){
        	Greeting greeting = profileDAO.getGreetingMapper().getById(callerListBeanParam.getGreetingId());
        	if(greeting == null || greeting.getProfileMsisdn() != msisdn){
        		throw new GreetingNotExistedException()
        		.set(ApiException.Metadata.ENTITY_NAME, "Greeting")
        		.set(ApiException.Metadata.MSISDN, msisdn)
                .set(ApiException.Metadata.ID, callerListBeanParam.getGreetingId())
                .set(ApiException.Metadata.CODE, service.getCode());
        	}
        	if (greeting.getApprovalStatus() != ApprovalStatus.APPROVED) {
        		throw new GreetingNotApprovedException()
        		.set(ApiException.Metadata.ID, callerListBeanParam.getGreetingId());
        	}
        }

        if(callerListBeanParam.getPlaylistId() != null){

            Playlist playlist = profileDAO.getPlaylistMapper().getByProfileMsisdnAndId(msisdn, callerListBeanParam.getPlaylistId());

            if(playlist == null){
                throw new IdNotExistedException()
                        .set(ApiException.Metadata.ENTITY_NAME, Playlist.class.getSimpleName())
                        .set(ApiException.Metadata.ID, callerListBeanParam.getPlaylistId());
            }

            if(playlist.getServiceId() != service.getId()){
                throw new UnrelatedServiceException()
                        .set(ApiException.Metadata.ENTITY_NAME, Playlist.class.getSimpleName())
                        .set(ApiException.Metadata.ID, callerListBeanParam.getPlaylistId())
                        .set(ApiException.Metadata.CODE, service.getCode());
            }

        }

        if(callerListBeanParam.getKeymapId() != null){

            Keymap keymap = profileDAO.getKeymapMapper().getByProfileMsisdnAndId(msisdn, callerListBeanParam.getKeymapId());

            if(keymap == null){
                throw new IdNotExistedException()
                        .set(ApiException.Metadata.ENTITY_NAME, Keymap.class.getSimpleName())
                        .set(ApiException.Metadata.ID, callerListBeanParam.getKeymapId());
            }

            if(keymap.getServiceId() != service.getId()){
                throw new UnrelatedServiceException()
                        .set(ApiException.Metadata.ENTITY_NAME, Keymap.class.getSimpleName())
                        .set(ApiException.Metadata.ID, callerListBeanParam.getKeymapId())
                        .set(ApiException.Metadata.CODE, service.getCode());
            }

        }

        if(callerListBeanParam.getScheduleId() != null){

            Schedule schedule = profileDAO.getScheduleMapper().getByProfileMsisdnAndId(msisdn, callerListBeanParam.getScheduleId());

            if(schedule == null){
                throw new IdNotExistedException()
                        .set(ApiException.Metadata.ENTITY_NAME, Schedule.class.getSimpleName())
                        .set(ApiException.Metadata.ID, callerListBeanParam.getScheduleId());
            }

            if(schedule.getServiceId() != service.getId()){
                throw new UnrelatedServiceException()
                        .set(ApiException.Metadata.ENTITY_NAME, Schedule.class.getSimpleName())
                        .set(ApiException.Metadata.ID, callerListBeanParam.getScheduleId())
                        .set(ApiException.Metadata.CODE, service.getCode());
            }

        }

        logger.info("Return from method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                response.toString());

        return response;

    }

    @PUT
    @Consumes(MediaType.APPLICATION_FORM_URLENCODED_VALUE)
    @Path("/{callerListId}")
    @ApiOperation("Deprecated, please use POST for both insert and update")
    @Deprecated
    public ApiResponse<Boolean> updateByService(
            @ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.SERVICE_CODE) String serviceCode,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.MSISDN) long msisdn,
            @ApiParam(required = true)
            @PathParam("callerListId") long callerListId,
            @BeanParam CallerListBeanParam callerListBeanParam
    ) throws Exception {

        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        "serviceCode="+serviceCode,
                        "msisdn="+msisdn,
                        "callerListId="+callerListId,
                        callerListBeanParam.toString()
                ), ',')
        );

        ApiResponse<Boolean> response = new ApiResponse<>();
        response.setData(this.validateUpdateByService(referenceId, serviceCode , msisdn, callerListId, callerListBeanParam).getData());

        if(response.getData() == true){

            CallerList callerList = profileDAO.getCallerListMapper().getByProfileMsisdnAndId(msisdn, callerListId);

            if(callerListBeanParam.getCallerName() != null){
                callerList.setCallerName(callerListBeanParam.getCallerName());
            }

            if(callerListBeanParam.getCallerMsisdn() != null){
                callerList.setCallerMsisdn(callerListBeanParam.getCallerMsisdn());
            }

            if(callerListBeanParam.getGreetingEnabled() != null){
                callerList.setGreetingEnabled(callerListBeanParam.getGreetingEnabled());
            }

            if(callerListBeanParam.getCollectionId() != null){
                Collection collection = new Collection();
                collection.setId(callerListBeanParam.getCollectionId());
                callerList.setCollection(collection);
            }

            if(callerListBeanParam.getPlaylistId() != null){
                Playlist playlist = new Playlist();
                playlist.setId(callerListBeanParam.getPlaylistId());
                callerList.setPlaylist(playlist);
            }

            if(callerListBeanParam.getKeymapId() != null){
                Keymap keymap = new Keymap();
                keymap.setId(callerListBeanParam.getKeymapId());
                callerList.setKeymap(keymap);
            }

            if(callerListBeanParam.getScheduleId() != null){
                Schedule schedule = new Schedule();
                schedule.setId(callerListBeanParam.getScheduleId());
                callerList.setSchedule(schedule);
            }

            logger.info("Updating caller list: "+callerList.toString());

            int updated = profileDAO.getCallerListMapper().update(callerList);
            response.setData((updated > 0));

        }

        logger.info("Return from method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                response.toString());

        return response;

    }

    @PUT
    @Path("/{callerListId}/enable")
    public ApiResponse<Boolean> enableByService(
            @ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.SERVICE_CODE) String serviceCode,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.MSISDN) long msisdn,
            @ApiParam(required = true)
            @PathParam("callerListId") long callerListId
    ) throws Exception {

        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        "serviceCode="+serviceCode,
                        "msisdn="+msisdn,
                        "callerListId="+callerListId
                ), ',')
        );

        ApiResponse<Boolean> response = new ApiResponse<>();
        response.setData(false);

        Service service = MusicSuiteConstants.SERVICE_MAP.get(serviceCode);

        CallerList selected = profileDAO.getCallerListMapper().getByProfileMsisdnAndId(msisdn, callerListId);

        if(selected != null && selected.getServiceId() == service.getId()){

            selected.setEnabled(true);

            logger.info("Enabling caller list: "+selected.toString());

            int updated = profileDAO.getCallerListMapper().enableOrDisable(selected);

            response.setData(updated > 0);

        }

        logger.info("Return from method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                response.toString());

        return response;

    }


    @PUT
    @Path("/{callerListId}/disable")
    public ApiResponse<Boolean> disableByService(
            @ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.SERVICE_CODE) String serviceCode,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.MSISDN) long msisdn,
            @ApiParam(required = true)
            @PathParam("callerListId") long callerListId
    ) throws Exception {

        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        "serviceCode="+serviceCode,
                        "msisdn="+msisdn,
                        "callerListId="+callerListId
                ), ',')
        );

        ApiResponse<Boolean> response = new ApiResponse<>();
        response.setData(false);

        Service service = MusicSuiteConstants.SERVICE_MAP.get(serviceCode);

        CallerList selected = profileDAO.getCallerListMapper().getByProfileMsisdnAndId(msisdn, callerListId);

        if(selected != null && selected.getServiceId() == service.getId()){

            selected.setEnabled(false);

            logger.info("Disabling caller list: "+selected.toString());

            int updated = profileDAO.getCallerListMapper().enableOrDisable(selected);

            response.setData(updated > 0);

        }

        logger.info("Return from method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                response.toString());

        return response;

    }
    @DELETE
    @Path("/caller/{callerMsisdn}")
    @ApiOperation("Delete caller list setting by caller MSISDN")
    public ApiResponse<Boolean> deleteByServiceAndCallerMsisdn(
            @ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.SERVICE_CODE) String serviceCode,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.MSISDN) long msisdn,
            @ApiParam(required = true)
            @PathParam("callerMsisdn") long callerMsisdn
    ) throws Exception {
    	logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        "serviceCode="+serviceCode,
                        "msisdn="+msisdn,
                        "callerMsisdn="+callerMsisdn
                ), ',')
        );
        
        UserTransactionAudit audit = UserTransactionAuditHelper.init(msisdn, ActionCode.REMOVE_CALLER_LIST, "" + callerMsisdn);
        audit.setActionItemName(ActionCode.REMOVE_CALLER_LIST.getDescription());
        audit.setServiceId(MusicSuiteConstants.SERVICE_MAP.get(serviceCode).getId());
        
        httpServletRequest.setAttribute(MusicSuiteConstants.ATTR_AUDIT, audit);
        
        JsonRequest request = JsonRequestHelper.init(referenceId, msisdn, ActionCode.REMOVE_CALLER_LIST);

        httpServletRequest.setAttribute(MusicSuiteConstants.ATTR_EVENT, request);
       

        ApiResponse<Boolean> response = new ApiResponse<>();
        response.setData(false);

        Service service = MusicSuiteConstants.SERVICE_MAP.get(serviceCode);

        CallerList selected = profileDAO.getCallerListMapper().getByProfileMsisdnAndCallerMsisdn(msisdn, callerMsisdn);
        
        request.params().setServiceParam("" + callerMsisdn);
        request.params().getServiceParams().put("callerMsisdn", callerMsisdn);

        if(selected != null && selected.getServiceId() == service.getId()){
        	
        	audit.setActionItemId("" + selected.getCallerMsisdn());
            audit.setActionItemName(selected.getCallerName());
                        
            request.params().setServiceParam2(selected.getCallerName());

            if(selected.getCollection() != null && selected.getCollection().getDownloadedContent() != null){
            	long selectedContentId = selected.getCollection().getDownloadedContent().getContentId();
            	
            	request.params().getServiceParams().put("contentId", selectedContentId);
            }
            
            logger.info("Deleting caller list with caller msisdn: {}", callerMsisdn);

            int deleted = profileDAO.getCallerListMapper().deleteByProfileMsisdnAndCallerMsisdn(msisdn, callerMsisdn);

            response.setData(deleted > 0);

        }
        else {
    		throw new MsisdnDeleteException()
            .set(ApiException.Metadata.ENTITY_NAME, CallerList.class.getSimpleName())
            .set(ApiException.Metadata.MSISDN, msisdn)
            .set(ApiException.Metadata.CODE, serviceCode);
        }
        
        UserTransactionAuditHelper.setResult(audit, response);
        JsonRequestHelper.setResult(request, response);

        logger.info("Return from method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                response.toString());

        return response;
    }

    @DELETE
    @Path("/{callerListId}")
    @ApiOperation("Delete caller list setting")
    public ApiResponse<Boolean> deleteByService(
            @ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.SERVICE_CODE) String serviceCode,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.MSISDN) long msisdn,
            @ApiParam(required = true)
            @PathParam("callerListId") long callerListId
    ) throws Exception {

        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        "serviceCode="+serviceCode,
                        "msisdn="+msisdn,
                        "callerListId="+callerListId
                ), ',')
        );
        
        UserTransactionAudit audit = UserTransactionAuditHelper.init(msisdn, ActionCode.REMOVE_CALLER_LIST, "" + callerListId);
        audit.setActionItemName(ActionCode.REMOVE_CALLER_LIST.getDescription());
        audit.setServiceId(MusicSuiteConstants.SERVICE_MAP.get(serviceCode).getId());
        
        httpServletRequest.setAttribute(MusicSuiteConstants.ATTR_AUDIT, audit);
        
        JsonRequest request = JsonRequestHelper.init(referenceId, msisdn, ActionCode.REMOVE_CALLER_LIST);

        httpServletRequest.setAttribute(MusicSuiteConstants.ATTR_EVENT, request);

        ApiResponse<Boolean> response = new ApiResponse<>();
        response.setData(false);

        Service service = MusicSuiteConstants.SERVICE_MAP.get(serviceCode);

        CallerList selected = profileDAO.getCallerListMapper().getByProfileMsisdnAndId(msisdn, callerListId);

        if(selected != null && selected.getServiceId() == service.getId()){
        	
        	audit.setActionItemId("" + selected.getCallerMsisdn());
            audit.setActionItemName(selected.getCallerName());
    		audit.setCpId(-1);
    		audit.setMusicLabelId(-1);
            
            request.params().setServiceParam("" + selected.getCallerMsisdn());
            request.params().setServiceParam2(selected.getCallerName());                       

    		request.params().getServiceParams().put("callerMsisdn", selected.getCallerMsisdn());
            request.params().getServiceParams().put("callerName", selected.getCallerName());
            
            if(selected.getCollection() != null && selected.getCollection().getDownloadedContent() != null){
            	long selectedContentId = selected.getCollection().getDownloadedContent().getContentId();
            	
            	request.params().getServiceParams().put("contentId", selectedContentId);
            }

            logger.info("Deleting caller list with id: {}", callerListId);

            int deleted = profileDAO.getCallerListMapper().deleteByProfileMsisdnAndId(msisdn, callerListId);

            response.setData(deleted > 0);
        }
        else {
    		throw new MsisdnDeleteException()
            .set(ApiException.Metadata.ENTITY_NAME, CallerList.class.getSimpleName())
            .set(ApiException.Metadata.MSISDN, msisdn)
            .set(ApiException.Metadata.CODE, serviceCode);
        }
        
        UserTransactionAuditHelper.setResult(audit, response);
        JsonRequestHelper.setResult(request, response);

        logger.info("Return from method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                response.toString());

        return response;

    }



}
