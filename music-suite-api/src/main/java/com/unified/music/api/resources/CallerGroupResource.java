package com.unified.music.api.resources;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.stream.Collectors;
import javax.servlet.http.HttpServletRequest;
import javax.ws.rs.BeanParam;
import javax.ws.rs.Consumes;
import javax.ws.rs.DELETE;
import javax.ws.rs.FormParam;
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
import com.unified.music.api.beanparam.callergroup.CallerGroupBeanParam;
import com.unified.music.api.constants.MusicSuiteConstants;
import com.unified.music.api.exception.ApiException;
import com.unified.music.api.exception.error.DataRelatedNotModifiedException;
import com.unified.music.api.exception.fail.IdNotExistedException;
import com.unified.music.api.exception.fail.MsisdnDeleteException;
import com.unified.music.api.exception.fail.NameInvalidException;
import com.unified.music.api.exception.fail.UnrelatedServiceException;
import com.unified.music.api.exception.fail.greeting.GreetingNotExistedException;
import com.unified.music.api.model.ApiPagination;
import com.unified.music.api.model.ApiResponse;
import com.unified.music.api.responsebuilder.callergroup.CallerGroupResponseBuilder;
import com.unified.music.api.utils.extractor.CallerListBatchExtractor;
import com.unified.music.api.utils.helper.JsonRequestHelper;
import com.unified.music.api.utils.helper.UserTransactionAuditHelper;
import com.unified.music.api.validator.CallerListBatchValidator;
import com.unified.music.api.validator.ProfileExtensionValidator;
import com.unified.music.core.dao.mapper.CoreDAO;
import com.unified.music.entities.ActionCode;
import com.unified.music.entities.Approvable.ApprovalStatus;
import com.unified.music.entities.callergroup.CallerGroup;
import com.unified.music.entities.callerlist.CallerList;
import com.unified.music.entities.collection.Collection;
import com.unified.music.entities.content.Content;
import com.unified.music.entities.greeting.Greeting;
import com.unified.music.entities.keymap.Keymap;
import com.unified.music.entities.playlist.Playlist;
import com.unified.music.entities.schedule.Schedule;
import com.unified.music.entities.service.Service;
import com.unified.music.entities.usertransactionaudit.UserTransactionAudit;
import com.unified.music.profile.dao.mapper.ProfileDAO;
import com.unified.ups.common.jms.model.JsonRequest;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;

@Component
@Path("service/{"+MusicSuiteConstants.SERVICE_CODE+"}/profile/{"+MusicSuiteConstants.MSISDN+"}/caller-group")
@Api(value = "Caller Group Services", produces = MediaType.APPLICATION_JSON_VALUE)
public class CallerGroupResource {
	
	@Autowired HttpServletRequest httpServletRequest;

    @Autowired
    ProfileExtensionValidator profileExtensionValidator;

    @Autowired
    CallerGroupResponseBuilder callerGroupResponseBuilder;

    @Autowired
    CallerListBatchValidator callerListBatchValidator;
    
    @Autowired
    CoreDAO coreDAO;
    
    @Autowired
    ProfileDAO profileDAO;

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
    public ApiResponse<List<CallerGroup>> getByServiceAll(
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

        ApiResponse<List<CallerGroup>> response = new ApiResponse<>();

        Service service = MusicSuiteConstants.SERVICE_MAP.get(serviceCode);

        List<CallerGroup> callerGroupList = profileDAO.getCallerGroupMapper().getByProfileMsisdnAndServiceId(msisdn, service.getId());
        response.setData(callerGroupList.stream().map((CallerGroup cg) -> {
            try {
                return callerGroupResponseBuilder.build(cg);
            }
            catch (Exception e){
                throw new RuntimeException(e);
            }
        }).collect(Collectors.toList()));
        return response;
    }
    
    
    
    @GET
    @Path("/filter")
    @ApiOperation("Get list of all caller group setting filtered by keyword if provided")
    public ApiResponse<ApiPagination<CallerGroup>> getByServiceFiltered(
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
        ApiResponse<ApiPagination<CallerGroup>> response = new ApiResponse<>();
        ApiPagination<CallerGroup> pagination = new ApiPagination<>();
        if (keyword == null || keyword.isEmpty()) {
        	keyword = null;
        }
        Service service = MusicSuiteConstants.SERVICE_MAP.get(serviceCode);
        pagination.setPageNumber(paginationBeanParam.getPageNumber() == null ? 1 : paginationBeanParam.getPageNumber());
        pagination.setTotalRecords(profileDAO.getCallerGroupMapper().countFilteredByProfileMsisdnAndServiceId(msisdn, service.getId(), keyword, startDate, endDate));
        pagination.setPageSize(paginationBeanParam.getPageSize() == null ? pagination.getTotalRecords() : paginationBeanParam.getPageSize());
        pagination.setTotalPages(pagination.getPageSize() == null ? 1 : (int)Math.ceil(pagination.getTotalRecords() / (double) pagination.getPageSize()));
        
        List<CallerGroup> callerGroupList = profileDAO.getCallerGroupMapper().getFilteredByProfileMsisdnAndServiceId(
        		msisdn, 
        		service.getId(), 
        		keyword, 
        		paginationBeanParam.getLimit(), 
        		paginationBeanParam.getOffset(), 
        		startDate, 
        		endDate
        		);
        pagination.setList(callerGroupList.stream().map(cl -> {
        	try {
        		return callerGroupResponseBuilder.build(cl);
        	} catch (Exception e) {
        		throw new RuntimeException(e);
        	}
        }).collect(Collectors.toList()));
        response.setData(pagination);
        return response;
    }
    

    @GET
    @Path("/{callerGroupId}")
    public ApiResponse<CallerGroup> getByServiceAndId(
            @ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.SERVICE_CODE) String serviceCode,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.MSISDN) long msisdn,
            @ApiParam(required = true)
            @PathParam("callerGroupId") long callerGroupId
    ) throws Exception {

        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        "serviceCode="+serviceCode,
                        "msisdn="+msisdn,
                        "callerGroupId="+callerGroupId
                ), ',')
        );

        ApiResponse<CallerGroup> response = new ApiResponse<>();

        Service service = MusicSuiteConstants.SERVICE_MAP.get(serviceCode);

        CallerGroup selected = profileDAO.getCallerGroupMapper().getByProfileMsisdnAndId(msisdn, callerGroupId);

        if(selected != null && selected.getServiceId() == service.getId()){
            response.setData(callerGroupResponseBuilder.build(selected));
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
            @BeanParam CallerGroupBeanParam callerGroupBeanParam
    ) throws Exception {

        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        "serviceCode="+serviceCode,
                        "msisdn="+msisdn,
                        callerGroupBeanParam.toString()
                ), ',')
        );

        ApiResponse<Boolean> response = new ApiResponse<>();
        response.setData(true);

        Service service = MusicSuiteConstants.SERVICE_MAP.get(serviceCode);

        if(callerGroupBeanParam.getName() == null || callerGroupBeanParam.getName().isEmpty()){
            throw new NameInvalidException()
                    .set(ApiException.Metadata.VALUE, callerGroupBeanParam.getName());
        }

        if(callerGroupBeanParam.getCollectionId() != null){

            Collection collection = profileDAO.getCollectionMapper().getByProfileMsisdnAndId(msisdn, callerGroupBeanParam.getCollectionId());

            if(collection == null){
                throw new IdNotExistedException()
                        .set(ApiException.Metadata.ENTITY_NAME, Collection.class.getSimpleName())
                        .set(ApiException.Metadata.ID, callerGroupBeanParam.getCollectionId());
            }

            if(collection.getServiceId() != service.getId()){
                throw new UnrelatedServiceException()
                        .set(ApiException.Metadata.ENTITY_NAME, Collection.class.getSimpleName())
                        .set(ApiException.Metadata.ID, callerGroupBeanParam.getCollectionId())
                        .set(ApiException.Metadata.CODE, service.getCode());
            }

        }
        
        // 1 = random greeting
        if(callerGroupBeanParam.getGreetingId() != null && callerGroupBeanParam.getGreetingId().longValue() != 1){
        	Greeting greeting = profileDAO.getGreetingMapper().getById(callerGroupBeanParam.getGreetingId());
        	
        	if(greeting == null || greeting.getProfileMsisdn() != msisdn || greeting.getApprovalStatus() != ApprovalStatus.APPROVED){
        		throw new GreetingNotExistedException()
        		.set(ApiException.Metadata.ENTITY_NAME, "Greeting")
                .set(ApiException.Metadata.ID, callerGroupBeanParam.getGreetingId())
                .set(ApiException.Metadata.CODE, service.getCode());
        	}
        }

        if(callerGroupBeanParam.getPlaylistId() != null){

            Playlist playlist = profileDAO.getPlaylistMapper().getByProfileMsisdnAndId(msisdn, callerGroupBeanParam.getPlaylistId());

            if(playlist == null){
                throw new IdNotExistedException()
                        .set(ApiException.Metadata.ENTITY_NAME, Playlist.class.getSimpleName())
                        .set(ApiException.Metadata.ID, callerGroupBeanParam.getPlaylistId());
            }

            if(playlist.getServiceId() != service.getId()){
                throw new UnrelatedServiceException()
                        .set(ApiException.Metadata.ENTITY_NAME, Playlist.class.getSimpleName())
                        .set(ApiException.Metadata.ID, callerGroupBeanParam.getPlaylistId())
                        .set(ApiException.Metadata.CODE, service.getCode());
            }

        }

        if(callerGroupBeanParam.getKeymapId() != null){

            Keymap keymap = profileDAO.getKeymapMapper().getByProfileMsisdnAndId(msisdn, callerGroupBeanParam.getKeymapId());

            if(keymap == null){
                throw new IdNotExistedException()
                        .set(ApiException.Metadata.ENTITY_NAME, Keymap.class.getSimpleName())
                        .set(ApiException.Metadata.ID, callerGroupBeanParam.getKeymapId());
            }

            if(keymap.getServiceId() != service.getId()){
                throw new UnrelatedServiceException()
                        .set(ApiException.Metadata.ENTITY_NAME, Keymap.class.getSimpleName())
                        .set(ApiException.Metadata.ID, callerGroupBeanParam.getKeymapId())
                        .set(ApiException.Metadata.CODE, service.getCode());
            }

        }

        if(callerGroupBeanParam.getScheduleId() != null){

            Schedule schedule = profileDAO.getScheduleMapper().getByProfileMsisdnAndId(msisdn, callerGroupBeanParam.getScheduleId());

            if(schedule == null){
                throw new IdNotExistedException()
                        .set(ApiException.Metadata.ENTITY_NAME, Schedule.class.getSimpleName())
                        .set(ApiException.Metadata.ID, callerGroupBeanParam.getScheduleId());
            }

            if(schedule.getServiceId() != service.getId()){
                throw new UnrelatedServiceException()
                        .set(ApiException.Metadata.ENTITY_NAME, Schedule.class.getSimpleName())
                        .set(ApiException.Metadata.ID, callerGroupBeanParam.getScheduleId())
                        .set(ApiException.Metadata.CODE, service.getCode());
            }

        }

        if(callerGroupBeanParam.getCallerListIds() != null){
            callerListBatchValidator.validateIds(msisdn, callerGroupBeanParam.getCallerListIds());
        }

        logger.info("Return from method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                response.toString());

        return response;

    }
    
    @POST
    @Path("/insert-by-service")
    @Consumes(MediaType.APPLICATION_FORM_URLENCODED_VALUE)
    @ApiOperation("Create new caller group setting (For CS)")
    public ApiResponse<Boolean> insertByServiceForCS(
            @ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.SERVICE_CODE) String serviceCode,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.MSISDN) long msisdn,
            @ApiParam(required = true, defaultValue="true")
            @QueryParam("overwrite") boolean overwrite,
            @BeanParam CallerGroupBeanParam callerGroupBeanParam
    		) throws Exception {
        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        "serviceCode="+serviceCode,
                        "msisdn="+msisdn,
                        "overwrite="+overwrite,
                        callerGroupBeanParam.toString()
                ), ',')
        );
        List<String> callerListIds = new ArrayList<>();
        
        String[] callerListIdsStr = callerGroupBeanParam.getCallerListMsisdns().split(",");
        
        for (String callerListId: callerListIdsStr) {
        	boolean needInsert = false;
        	if (overwrite) {
        		CallerList checkCallerList = profileDAO.getCallerListMapper().getByProfileMsisdnAndCallerMsisdn(msisdn, Long.parseLong(callerListId));
        		if (checkCallerList != null) {
        			callerListIds.add(checkCallerList.getId().toString());
        			needInsert = false;
        		} else {
        			needInsert = true;
        		}
        	} else {
        		needInsert = true;
        	}
        	if (needInsert) {
        		CallerList callerList = new CallerList();
            	callerList.setProfileMsisdn(msisdn);
            	callerList.setCallerName(callerListId);
            	callerList.setCallerMsisdn(Long.parseLong(callerListId));
            	int inserted = profileDAO.getCallerListMapper().insert(callerList);
            	if (inserted > 0) {
            		callerListIds.add(callerList.getId().toString());
            	}
        	}
        }
        callerGroupBeanParam.setCallerListIds(String.join(",", callerListIds));
        
    	return this.insertByService(referenceId, serviceCode, msisdn, callerGroupBeanParam);
    }


    // TODO: Retrieve MSISDN based on callerListIds, write to JSON for outgoing-adapter (SMS)
    // TODO: support for callerListMsisdns with format of <msisdn>|<nickname>,<msisdn>|<nickname>
    @POST
    @Consumes(MediaType.APPLICATION_FORM_URLENCODED_VALUE)
    public ApiResponse<Boolean> insertByService(
            @ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.SERVICE_CODE) String serviceCode,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.MSISDN) long msisdn,
            @BeanParam CallerGroupBeanParam callerGroupBeanParam
    ) throws Exception {

        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        "serviceCode="+serviceCode,
                        "msisdn="+msisdn,
                        callerGroupBeanParam.toString()
                ), ',')
        );
        
        UserTransactionAudit audit = UserTransactionAuditHelper.init(msisdn, ActionCode.SET_CALLER_GROUP_RESOURCE, "" + callerGroupBeanParam.getCollectionId());
        audit.setActionItemName(ActionCode.SET_CALLER_GROUP_RESOURCE.getDescription());
        audit.setServiceId(MusicSuiteConstants.SERVICE_MAP.get(serviceCode).getId());
        
        httpServletRequest.setAttribute(MusicSuiteConstants.ATTR_AUDIT, audit);
        
        JsonRequest request = JsonRequestHelper.init(referenceId, msisdn, ActionCode.SET_CALLER_GROUP_RESOURCE);
 
        httpServletRequest.setAttribute(MusicSuiteConstants.ATTR_EVENT, request);

        ApiResponse<Boolean> response = new ApiResponse<>();
        response.setData(this.validateInsertByService(referenceId, serviceCode, msisdn, callerGroupBeanParam).getData());

        if(response.getData() == true){

            CallerGroup callerGroup = new CallerGroup();
            callerGroup.setProfileMsisdn(msisdn);
            callerGroup.setName(callerGroupBeanParam.getName());
            callerGroup.setEnabled(true);
            callerGroup.setServiceId(MusicSuiteConstants.SERVICE_MAP.get(serviceCode).getId());
            callerGroup.setGreetingEnabled(callerGroupBeanParam.getGreetingEnabled());
            
            if(callerGroupBeanParam.getGreetingEnabled() != null && callerGroupBeanParam.getGreetingEnabled().booleanValue() == true 
            		&& callerGroupBeanParam.getGreetingId() > 0){
            	Greeting greeting = new Greeting();
            	greeting.setId(callerGroupBeanParam.getGreetingId());            	
            	callerGroup.setGreeting(greeting);
            	
            	audit.setGreetingId(callerGroupBeanParam.getGreetingId());
            	audit.setActionItemId("" + callerGroupBeanParam.getGreetingId());
            	
            	if(callerGroupBeanParam.getGreetingId().longValue() == 1){
            		audit.setActionItemName(callerGroup.getName() + " / Random Greeting");            		
            	}else{
            		audit.setActionItemName(callerGroup.getName() + " / Greeting " +  callerGroupBeanParam.getGreetingId());
            	}
                 
            }

            if(callerGroupBeanParam.getCollectionId() != null){
                Collection collection = new Collection();
                collection.setId(callerGroupBeanParam.getCollectionId());
                callerGroup.setCollection(collection);
                
                audit.setCollectionId(callerGroupBeanParam.getCollectionId());
                
                // audit for content id, content name
                Collection selectedCollection = profileDAO.getCollectionMapper().getByProfileMsisdnAndId(
                		msisdn, callerGroupBeanParam.getCollectionId());
                Content selectedContent = coreDAO.getContentMapper().getById(selectedCollection.getDownloadedContent().getContentId());
                
               	audit.setActionItemId("" + selectedContent.getId());
                audit.setActionItemName(callerGroup.getName() + " / " +  selectedContent.getName());            
                
                request.params().getServiceParams().put("Msisdn", msisdn);
                request.params().getServiceParams().put("name", callerGroup.getName());
                request.params().getServiceParams().put("collectionId", selectedContent.getId());
                request.params().getServiceParams().put("contentId", selectedContent.getId());
                request.params().getServiceParams().put("contentName", selectedContent.getName());
            }

            if(callerGroupBeanParam.getPlaylistId() != null){
                Playlist playlist = new Playlist();
                playlist.setId(callerGroupBeanParam.getPlaylistId());
                callerGroup.setPlaylist(playlist);
            }

            if(callerGroupBeanParam.getKeymapId() != null){
                Keymap keymap = new Keymap();
                keymap.setId(callerGroupBeanParam.getKeymapId());
                callerGroup.setKeymap(keymap);
            }

            if(callerGroupBeanParam.getScheduleId() != null){
                Schedule schedule = new Schedule();
                schedule.setId(callerGroupBeanParam.getScheduleId());
                callerGroup.setSchedule(schedule);
            }

            if(callerGroupBeanParam.getCallerListIds() != null && !callerGroupBeanParam.getCallerListIds().isEmpty()){
                // TODO: Retrieve MSISDN based on callerListIds, write to JSON for outgoing-adapter (SMS)
                callerGroup.setCallerListList(CallerListBatchExtractor.extractIds(callerGroupBeanParam.getCallerListIds()));
            }
            
            

            logger.info("Inserting caller group: "+callerGroup.toString());

            int inserted = profileDAO.getCallerGroupMapper().insert(callerGroup);

            if(inserted > 0){

                if(callerGroup.getCallerListList() != null && !callerGroup.getCallerListList().isEmpty()){

                    inserted = profileDAO.getCallerListMapper().assignCallerGroup(callerGroup);

                    if(inserted <= 0){
                        throw new DataRelatedNotModifiedException()
                                .set(ApiException.Metadata.ENTITY_NAME, CallerList.class.getSimpleName());
                    }
                }

            }

            response.setData(inserted > 0);

        }

        logger.info("Return from method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                response.toString());
        
        UserTransactionAuditHelper.setResult(audit, response);
        JsonRequestHelper.setResult(request, response);

        return response;

    }

    @PUT
    @Consumes(MediaType.APPLICATION_FORM_URLENCODED_VALUE)
    @Path("/{callerGroupId}/validate")
    public ApiResponse<Boolean> validateUpdateByService(
            @ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.SERVICE_CODE) String serviceCode,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.MSISDN) long msisdn,
            @ApiParam(required = true)
            @PathParam("callerGroupId") long callerGroupId,
            @BeanParam CallerGroupBeanParam callerGroupBeanParam
    ) throws Exception {

        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        "serviceCode="+serviceCode,
                        "msisdn="+msisdn,
                        "callerGroupId="+callerGroupId,
                        callerGroupBeanParam.toString()
                ), ',')
        );

        ApiResponse<Boolean> response = new ApiResponse<>();
        response.setData(true);

        Service service = MusicSuiteConstants.SERVICE_MAP.get(serviceCode);

        CallerGroup callerGroup = profileDAO.getCallerGroupMapper().getByProfileMsisdnAndId(msisdn, callerGroupId);

        if(callerGroup == null){
            throw new IdNotExistedException()
                    .set(ApiException.Metadata.ENTITY_NAME, CallerGroup.class.getSimpleName())
                    .set(ApiException.Metadata.ID, callerGroupId);
        }

        if(callerGroup.getServiceId() != service.getId()){
            throw new UnrelatedServiceException()
                    .set(ApiException.Metadata.ENTITY_NAME, CallerGroup.class.getSimpleName())
                    .set(ApiException.Metadata.ID, callerGroupId)
                    .set(ApiException.Metadata.CODE, service.getCode());
        }

        if(callerGroupBeanParam.getCollectionId() != null){

            Collection collection = profileDAO.getCollectionMapper().getByProfileMsisdnAndId(msisdn, callerGroupBeanParam.getCollectionId());

            if(collection == null){
                throw new IdNotExistedException()
                        .set(ApiException.Metadata.ENTITY_NAME, Collection.class.getSimpleName())
                        .set(ApiException.Metadata.ID, callerGroupBeanParam.getCollectionId());
            }

            if(collection.getServiceId() != service.getId()){
                throw new UnrelatedServiceException()
                        .set(ApiException.Metadata.ENTITY_NAME, Collection.class.getSimpleName())
                        .set(ApiException.Metadata.ID, callerGroupBeanParam.getCollectionId())
                        .set(ApiException.Metadata.CODE, service.getCode());
            }

        }
        
        // 1 = random greeting
        if(callerGroupBeanParam.getGreetingId() != null && callerGroupBeanParam.getGreetingId().longValue() != 1){
        	Greeting greeting = profileDAO.getGreetingMapper().getById(callerGroupBeanParam.getGreetingId());
        	
        	if(greeting == null || greeting.getProfileMsisdn() != msisdn || greeting.getApprovalStatus() != ApprovalStatus.APPROVED){
        		throw new GreetingNotExistedException()
        		.set(ApiException.Metadata.ENTITY_NAME, "Greeting")
                .set(ApiException.Metadata.ID, callerGroupBeanParam.getGreetingId())
                .set(ApiException.Metadata.CODE, service.getCode());
        	}
        }

        if(callerGroupBeanParam.getPlaylistId() != null){

            Playlist playlist = profileDAO.getPlaylistMapper().getByProfileMsisdnAndId(msisdn, callerGroupBeanParam.getPlaylistId());

            if(playlist == null){
                throw new IdNotExistedException()
                        .set(ApiException.Metadata.ENTITY_NAME, Playlist.class.getSimpleName())
                        .set(ApiException.Metadata.ID, callerGroupBeanParam.getPlaylistId());
            }

            if(playlist.getServiceId() != service.getId()){
                throw new UnrelatedServiceException()
                        .set(ApiException.Metadata.ENTITY_NAME, Playlist.class.getSimpleName())
                        .set(ApiException.Metadata.ID, callerGroupBeanParam.getPlaylistId())
                        .set(ApiException.Metadata.CODE, service.getCode());
            }

        }

        if(callerGroupBeanParam.getKeymapId() != null){

            Keymap keymap = profileDAO.getKeymapMapper().getByProfileMsisdnAndId(msisdn, callerGroupBeanParam.getKeymapId());

            if(keymap == null){
                throw new IdNotExistedException()
                        .set(ApiException.Metadata.ENTITY_NAME, Keymap.class.getSimpleName())
                        .set(ApiException.Metadata.ID, callerGroupBeanParam.getKeymapId());
            }

            if(keymap.getServiceId() != service.getId()){
                throw new UnrelatedServiceException()
                        .set(ApiException.Metadata.ENTITY_NAME, Keymap.class.getSimpleName())
                        .set(ApiException.Metadata.ID, callerGroupBeanParam.getKeymapId())
                        .set(ApiException.Metadata.CODE, service.getCode());
            }

        }

        if(callerGroupBeanParam.getScheduleId() != null){

            Schedule schedule = profileDAO.getScheduleMapper().getByProfileMsisdnAndId(msisdn, callerGroupBeanParam.getScheduleId());

            if(schedule == null){
                throw new IdNotExistedException()
                        .set(ApiException.Metadata.ENTITY_NAME, Schedule.class.getSimpleName())
                        .set(ApiException.Metadata.ID, callerGroupBeanParam.getScheduleId());
            }

            if(schedule.getServiceId() != service.getId()){
                throw new UnrelatedServiceException()
                        .set(ApiException.Metadata.ENTITY_NAME, Schedule.class.getSimpleName())
                        .set(ApiException.Metadata.ID, callerGroupBeanParam.getScheduleId())
                        .set(ApiException.Metadata.CODE, service.getCode());
            }

        }

        if(callerGroupBeanParam.getCallerListIds() != null){
            callerListBatchValidator.validateIds(msisdn, callerGroupBeanParam.getCallerListIds());
        }

        logger.info("Return from method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                response.toString());

        return response;
    }
    
    
    @PUT
    @Path("/update-by-service/{callerGroupId}")
    @Consumes(MediaType.APPLICATION_FORM_URLENCODED_VALUE)
    @ApiOperation("Update caller group settings (For CS)")
    public ApiResponse<Boolean> updateByServiceForCS(
            @ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.SERVICE_CODE) String serviceCode,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.MSISDN) long msisdn,
            @ApiParam(required = true)
            @PathParam("callerGroupId") long callerGroupId,
            @ApiParam(required = true, defaultValue="true")
            @QueryParam("overwrite") boolean overwrite,
            @BeanParam CallerGroupBeanParam callerGroupBeanParam
    		) throws Exception {
    	
        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        "serviceCode="+serviceCode,
                        "msisdn="+msisdn,
                        "callerGroupId="+callerGroupId,
                        "overwrite="+overwrite,
                        callerGroupBeanParam.toString()
                ), ',')
        );
        
        List<String> callerListIds = new ArrayList<>();
        
        String[] callerListIdsStr = callerGroupBeanParam.getCallerListMsisdns().split(",");
        
        for (String callerListId: callerListIdsStr) {
        	boolean needInsert = false;
        	if (overwrite) {
        		CallerList checkCallerList = profileDAO.getCallerListMapper().getByProfileMsisdnAndCallerMsisdnAndCallerGroupId(msisdn, Long.parseLong(callerListId), callerGroupId);
        		if (checkCallerList != null) {
        			callerListIds.add(checkCallerList.getId().toString());
        			needInsert = false;
        		} else {
        			needInsert = true;
        		}
        	} else {
        		needInsert = true;
        	}
        	if (needInsert) {
        		CallerList callerList = new CallerList();
            	callerList.setProfileMsisdn(msisdn);
            	callerList.setCallerName(callerListId);
            	callerList.setCallerMsisdn(Long.parseLong(callerListId));
            	int inserted = profileDAO.getCallerListMapper().insert(callerList);
            	if (inserted > 0) {
            		callerListIds.add(callerList.getId().toString());
            	}
        	}
        }
        callerGroupBeanParam.setCallerListIds(String.join(",", callerListIds));
        
        return this.updateByService(referenceId, serviceCode, msisdn, callerGroupId, callerGroupBeanParam);
    }
    
    
    @PUT
    @Consumes(MediaType.APPLICATION_FORM_URLENCODED_VALUE)
    @Path("/{callerGroupId}")
    public ApiResponse<Boolean> updateByService(
            @ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.SERVICE_CODE) String serviceCode,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.MSISDN) long msisdn,
            @ApiParam(required = true)
            @PathParam("callerGroupId") long callerGroupId,
            @BeanParam CallerGroupBeanParam callerGroupBeanParam
    ) throws Exception {

        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        "serviceCode="+serviceCode,
                        "msisdn="+msisdn,
                        "callerGroupId="+callerGroupId,
                        callerGroupBeanParam.toString()
                ), ',')
        );
        
        UserTransactionAudit audit = UserTransactionAuditHelper.init(msisdn, ActionCode.UPDATE_CALLER_GROUP_RESOURCE, "" + callerGroupBeanParam.getCollectionId());
        audit.setActionItemName(ActionCode.UPDATE_CALLER_GROUP_RESOURCE.getDescription());
        audit.setServiceId(MusicSuiteConstants.SERVICE_MAP.get(serviceCode).getId());
        
        httpServletRequest.setAttribute(MusicSuiteConstants.ATTR_AUDIT, audit);
        
        JsonRequest request = JsonRequestHelper.init(referenceId, msisdn, ActionCode.UPDATE_CALLER_GROUP_RESOURCE);
 
        httpServletRequest.setAttribute(MusicSuiteConstants.ATTR_EVENT, request);

        ApiResponse<Boolean> response = new ApiResponse<>();
        response.setData(this.validateUpdateByService(referenceId, serviceCode, msisdn, callerGroupId, callerGroupBeanParam).getData());

        if(response.getData() == true){

            CallerGroup callerGroup = profileDAO.getCallerGroupMapper().getByProfileMsisdnAndId(msisdn, callerGroupId);

            if(callerGroupBeanParam.getName() != null){
                callerGroup.setName(callerGroupBeanParam.getName());
            }

            if(callerGroupBeanParam.getGreetingEnabled() != null){
                callerGroup.setGreetingEnabled(callerGroupBeanParam.getGreetingEnabled());
                
                if(callerGroupBeanParam.getGreetingEnabled() == true && callerGroupBeanParam.getGreetingId() > 0){
                	Greeting greeting = new Greeting();
                	greeting.setId(callerGroupBeanParam.getGreetingId());            	
                	callerGroup.setGreeting(greeting);
                	
                	audit.setGreetingId(callerGroupBeanParam.getGreetingId());
                	audit.setActionItemId("" + callerGroupBeanParam.getGreetingId());
                	
                	if(callerGroupBeanParam.getGreetingId().longValue() == 1){
                		audit.setActionItemName(callerGroup.getName() + " / Random Greeting");            		
                	}else{
                		audit.setActionItemName(callerGroup.getName() + " / Greeting " +  callerGroupBeanParam.getGreetingId());
                	}
                }
            }else{
            	callerGroup.setGreetingEnabled(false);
            }
            
            
            if(callerGroupBeanParam.getCollectionId() != null){
                Collection collection = new Collection();
                collection.setId(callerGroupBeanParam.getCollectionId());
                callerGroup.setCollection(collection);
                
                Collection selectedCollection = profileDAO.getCollectionMapper().getByProfileMsisdnAndId(
                		msisdn, callerGroupBeanParam.getCollectionId());
                Content selectedContent = coreDAO.getContentMapper().getById(selectedCollection.getDownloadedContent().getContentId());
                
               	audit.setActionItemId("" + msisdn + " / " + selectedContent.getId());
                audit.setActionItemName(callerGroup.getName() + " / " +  selectedContent.getName()); 
                audit.setCollectionId(callerGroupBeanParam.getCollectionId());
                audit.setContentId("" + selectedContent.getId());
                
                request.params().getServiceParams().put("Msisdn", msisdn);
                request.params().getServiceParams().put("name", callerGroup.getName());
                request.params().getServiceParams().put("collectionId", selectedContent.getId());
                request.params().getServiceParams().put("contentId", selectedContent.getId());
                request.params().getServiceParams().put("contentName", selectedContent.getName());
            }

            if(callerGroupBeanParam.getPlaylistId() != null){
                Playlist playlist = new Playlist();
                playlist.setId(callerGroupBeanParam.getPlaylistId());
                callerGroup.setPlaylist(playlist);
            }

            if(callerGroupBeanParam.getKeymapId() != null){
                Keymap keymap = new Keymap();
                keymap.setId(callerGroupBeanParam.getKeymapId());
                callerGroup.setKeymap(keymap);
            }

            if(callerGroupBeanParam.getScheduleId() != null){
                Schedule schedule = new Schedule();
                schedule.setId(callerGroupBeanParam.getScheduleId());
                callerGroup.setSchedule(schedule);
            }

            if(callerGroupBeanParam.getCallerListIds() != null){

                if(!callerGroupBeanParam.getCallerListIds().isEmpty()){
                    callerGroup.setCallerListList(CallerListBatchExtractor.extractIds(callerGroupBeanParam.getCallerListIds()));
                }
                else {
                    callerGroup.setCallerListList(null);
                }

            }           

            logger.info("Updating caller group: "+callerGroup.toString());

            int updated = profileDAO.getCallerGroupMapper().update(callerGroup);

            if(updated > 0){

                profileDAO.getCallerListMapper().unassignCallerGroup(callerGroup);

                if(callerGroup.getCallerListList() != null && !callerGroup.getCallerListList().isEmpty()){

                    updated = profileDAO.getCallerListMapper().assignCallerGroup(callerGroup);

                    if(updated <= 0){
                        throw new DataRelatedNotModifiedException()
                                .set(ApiException.Metadata.ENTITY_NAME, CallerList.class.getSimpleName());
                    }

                }

            }

            response.setData((updated > 0));

        }

        logger.info("Return from method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                response.toString());
        
        UserTransactionAuditHelper.setResult(audit, response);
        JsonRequestHelper.setResult(request, response);

        return response;

    }

    @PUT
    @Path("/{callerGroupId}/enable")
    public ApiResponse<Boolean> enableByService(
            @ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.SERVICE_CODE) String serviceCode,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.MSISDN) long msisdn,
            @ApiParam(required = true)
            @PathParam("callerGroupId") long callerGroupId
    ) throws Exception {

        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        "serviceCode="+serviceCode,
                        "msisdn="+msisdn,
                        "callerGroupId="+callerGroupId
                ), ',')
        );
        
        UserTransactionAudit audit = UserTransactionAuditHelper.init(msisdn, ActionCode.ENABLE_CALLER_GROUP_RESOURCE, "" + callerGroupId);
        audit.setActionItemName(ActionCode.ENABLE_CALLER_GROUP_RESOURCE.getDescription());
        audit.setServiceId(MusicSuiteConstants.SERVICE_MAP.get(serviceCode).getId());
        
        httpServletRequest.setAttribute(MusicSuiteConstants.ATTR_AUDIT, audit);
        
        JsonRequest request = JsonRequestHelper.init(referenceId, msisdn, ActionCode.ENABLE_CALLER_GROUP_RESOURCE);
 
        httpServletRequest.setAttribute(MusicSuiteConstants.ATTR_EVENT, request);
        

        ApiResponse<Boolean> response = new ApiResponse<>();
        response.setData(false);

        Service service = MusicSuiteConstants.SERVICE_MAP.get(serviceCode);

        CallerGroup selected = profileDAO.getCallerGroupMapper().getByProfileMsisdnAndId(msisdn, callerGroupId);

        if(selected != null && selected.getServiceId() == service.getId()){

            selected.setEnabled(true);
            
           	audit.setActionItemId("" + callerGroupId);         
            
            request.params().getServiceParams().put("Msisdn", msisdn);
            request.params().getServiceParams().put("callerGroupId", callerGroupId);
            request.params().getServiceParams().put("enabled", 1);

            logger.info("Enabling caller group: "+selected.toString());

            int updated = profileDAO.getCallerGroupMapper().enableOrDisable(selected);

            response.setData(updated > 0);

        }

        logger.info("Return from method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                response.toString());
        
        UserTransactionAuditHelper.setResult(audit, response);
        JsonRequestHelper.setResult(request, response);

        return response;

    }

    @PUT
    @Path("/{callerGroupId}/disable")
    public ApiResponse<Boolean> disableByService(
            @ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.SERVICE_CODE) String serviceCode,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.MSISDN) long msisdn,
            @ApiParam(required = true)
            @PathParam("callerGroupId") long callerGroupId
    ) throws Exception {

        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        "serviceCode="+serviceCode,
                        "msisdn="+msisdn,
                        "callerGroupId="+callerGroupId
                ), ',')
        );
        
        UserTransactionAudit audit = UserTransactionAuditHelper.init(msisdn, ActionCode.DISABLE_CALLER_GROUP_RESOURCE, "" + callerGroupId);
        audit.setActionItemName(ActionCode.DISABLE_CALLER_GROUP_RESOURCE.getDescription());
        audit.setServiceId(MusicSuiteConstants.SERVICE_MAP.get(serviceCode).getId());
        
        httpServletRequest.setAttribute(MusicSuiteConstants.ATTR_AUDIT, audit);
        
        JsonRequest request = JsonRequestHelper.init(referenceId, msisdn, ActionCode.DISABLE_CALLER_GROUP_RESOURCE);
 
        httpServletRequest.setAttribute(MusicSuiteConstants.ATTR_EVENT, request);

        ApiResponse<Boolean> response = new ApiResponse<>();
        response.setData(false);

        Service service = MusicSuiteConstants.SERVICE_MAP.get(serviceCode);

        CallerGroup selected = profileDAO.getCallerGroupMapper().getByProfileMsisdnAndId(msisdn, callerGroupId);

        if(selected != null && selected.getServiceId() == service.getId()){

            selected.setEnabled(false);
            
           	audit.setActionItemId("" + callerGroupId);      
            
            request.params().getServiceParams().put("Msisdn", msisdn);
            request.params().getServiceParams().put("callerGroupId", callerGroupId);
            request.params().getServiceParams().put("enabled", 0);

            logger.info("Disabling caller group: "+selected.toString());

            int updated = profileDAO.getCallerGroupMapper().enableOrDisable(selected);

            response.setData(updated > 0);

        }

        logger.info("Return from method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                response.toString());
        
        UserTransactionAuditHelper.setResult(audit, response);
        JsonRequestHelper.setResult(request, response);

        return response;

    }


    @DELETE
    @Path("/{callerGroupId}")
    public ApiResponse<Boolean> deleteByService(
            @ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.SERVICE_CODE) String serviceCode,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.MSISDN) long msisdn,
            @ApiParam(required = true)
            @PathParam("callerGroupId") long callerGroupId
    ) throws Exception {

        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        "serviceCode="+serviceCode,
                        "msisdn="+msisdn,
                        "callerGroupId="+callerGroupId
                ), ',')
        );
        
        UserTransactionAudit audit = UserTransactionAuditHelper.init(msisdn, ActionCode.DELETE_CALLER_GROUP_RESOURCE, "" + callerGroupId);
        audit.setActionItemName(ActionCode.DELETE_CALLER_GROUP_RESOURCE.getDescription());
        audit.setServiceId(MusicSuiteConstants.SERVICE_MAP.get(serviceCode).getId());
        
        httpServletRequest.setAttribute(MusicSuiteConstants.ATTR_AUDIT, audit);
        
        JsonRequest request = JsonRequestHelper.init(referenceId, msisdn, ActionCode.DELETE_CALLER_GROUP_RESOURCE);
 
        httpServletRequest.setAttribute(MusicSuiteConstants.ATTR_EVENT, request);

        ApiResponse<Boolean> response = new ApiResponse<>();
        response.setData(false);

        Service service = MusicSuiteConstants.SERVICE_MAP.get(serviceCode);

        CallerGroup selected = profileDAO.getCallerGroupMapper().getByProfileMsisdnAndId(msisdn, callerGroupId);

        if(selected != null && selected.getServiceId() == service.getId()){

            profileDAO.getCallerListMapper().unassignCallerGroup(selected);
            
           	audit.setActionItemId("" + callerGroupId);      
            
            request.params().getServiceParams().put("Msisdn", msisdn);
            request.params().getServiceParams().put("callerGroupId", callerGroupId);

            logger.info("Deleting caller group with id: "+callerGroupId);

            int deleted = profileDAO.getCallerGroupMapper().deleteByProfileMsisdnAndId(msisdn, callerGroupId);

            response.setData(deleted > 0);

        }
        else {
    		throw new MsisdnDeleteException()
            .set(ApiException.Metadata.ENTITY_NAME, CallerGroup.class.getSimpleName())
            .set(ApiException.Metadata.MSISDN, msisdn)
            .set(ApiException.Metadata.RELATED_ID, callerGroupId);
        }

        logger.info("Return from method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                response.toString());
        
        UserTransactionAuditHelper.setResult(audit, response);
        JsonRequestHelper.setResult(request, response);

        return response;

    }


}
