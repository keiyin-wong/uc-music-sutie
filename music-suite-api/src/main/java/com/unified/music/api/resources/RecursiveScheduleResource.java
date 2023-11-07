package com.unified.music.api.resources;

import java.sql.Time;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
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

import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;

import com.unified.music.api.beanparam.recursiveschedule.RecursiveScheduleBeanParam;
import com.unified.music.api.beanparam.recursiveschedule.RecursiveSchedulePartBeanParam;
import com.unified.music.api.constants.MusicSuiteConstants;
import com.unified.music.api.exception.ApiException;
import com.unified.music.api.exception.fail.DateAlreadyPassedException;
import com.unified.music.api.exception.fail.DateRangeInvalidException;
import com.unified.music.api.exception.fail.DayOfWeekInvalidException;
import com.unified.music.api.exception.fail.DayOfWeekOverlappedException;
import com.unified.music.api.exception.fail.IdNotExistedException;
import com.unified.music.api.exception.fail.MsisdnDeleteException;
import com.unified.music.api.exception.fail.NameInvalidException;
import com.unified.music.api.exception.fail.ScheduleRangeOverlappedException;
import com.unified.music.api.exception.fail.TimeInvalidException;
import com.unified.music.api.exception.fail.TimeRangeInvalidException;
import com.unified.music.api.exception.fail.TimeRangeOverlappedException;
import com.unified.music.api.exception.fail.UnrelatedServiceException;
import com.unified.music.api.exception.fail.greeting.GreetingNotExistedException;
import com.unified.music.api.model.ApiResponse;
import com.unified.music.api.responsebuilder.recursiveschedule.RecursiveScheduleResponseBuilder;
import com.unified.music.api.utils.DateConverter;
import com.unified.music.api.utils.helper.JsonRequestHelper;
import com.unified.music.api.utils.helper.UserTransactionAuditHelper;
import com.unified.music.api.validator.DateRangeValidator;
import com.unified.music.api.validator.ProfileExtensionValidator;
import com.unified.music.core.dao.mapper.ContentMapper;
import com.unified.music.entities.ActionCode;
import com.unified.music.entities.Approvable.ApprovalStatus;
import com.unified.music.entities.collection.Collection;
import com.unified.music.entities.content.Content;
import com.unified.music.entities.greeting.Greeting;
import com.unified.music.entities.keymap.Keymap;
import com.unified.music.entities.playlist.Playlist;
import com.unified.music.entities.recursiveschedule.RecursiveSchedule;
import com.unified.music.entities.recursiveschedule.RecursiveSchedulePart;
import com.unified.music.entities.schedule.Schedule;
import com.unified.music.entities.service.Service;
import com.unified.music.entities.usertransactionaudit.UserTransactionAudit;
import com.unified.music.profile.dao.mapper.CollectionMapper;
import com.unified.music.profile.dao.mapper.GreetingMapper;
import com.unified.music.profile.dao.mapper.KeymapMapper;
import com.unified.music.profile.dao.mapper.PlaylistMapper;
import com.unified.music.profile.dao.mapper.RecursiveScheduleMapper;
import com.unified.music.profile.dao.mapper.RecursiveSchedulePartMapper;
import com.unified.music.profile.dao.mapper.ScheduleMapper;
import com.unified.ups.common.jms.model.JsonRequest;

import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;

@Component
@Path("service/{"+MusicSuiteConstants.SERVICE_CODE+"}/profile/{"+MusicSuiteConstants.MSISDN+"}/recursive-schedule")
@Api(value = "Recursive Schedule Services", produces = MediaType.APPLICATION_JSON_VALUE)
public class RecursiveScheduleResource {
	
	@Autowired HttpServletRequest httpServletRequest;

    @Autowired
    ProfileExtensionValidator profileExtensionValidator;

    @Autowired
    CollectionMapper collectionMapper;

    @Autowired
    PlaylistMapper playlistMapper;

    @Autowired
    KeymapMapper keymapMapper;

    @Autowired
    ScheduleMapper scheduleMapper;

    @Autowired
    RecursiveScheduleMapper recursiveScheduleMapper;

    @Autowired
    RecursiveSchedulePartMapper recursiveSchedulePartMapper;
    
    @Autowired
    private GreetingMapper greetingMapper;
    
    @Autowired
    private ContentMapper contentMapper;

    @Autowired
    RecursiveScheduleResponseBuilder recursiveScheduleResponseBuilder;

    private Logger logger = LoggerFactory.getLogger(this.getClass());
    
    
    // TODO temporary disable overlapping schedule validation to simplify edit schedule 
    // TODO roadmap: to support overlapping schedule + edit schedule start end date
    private boolean allowOverlappingSchedule = true;
    
    private SimpleDateFormat timeFormat = new SimpleDateFormat("HH:mm");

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
    @ApiOperation("List all recursive schedule settings")
    public ApiResponse<List<RecursiveSchedule>> getByServiceAll(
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

        ApiResponse<List<RecursiveSchedule>> response = new ApiResponse<>();

        Service service = MusicSuiteConstants.SERVICE_MAP.get(serviceCode);

        List<RecursiveSchedule> recursiveScheduleList = recursiveScheduleMapper.getByProfileMsisdnAndServiceId(msisdn, service.getId());

        response.setData(recursiveScheduleList.stream().map((RecursiveSchedule rs) -> {

            try {
                return recursiveScheduleResponseBuilder.build(rs);
            }
            catch (Exception e){
                throw new RuntimeException(e);
            }

        }).collect(Collectors.toList()));

        return response;

    }

    @GET
    @Path("/{recursiveScheduleId}")
    public ApiResponse<RecursiveSchedule> getByServiceAndId(
            @ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.SERVICE_CODE) String serviceCode,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.MSISDN) long msisdn,
            @ApiParam(required = true)
            @PathParam("recursiveScheduleId") long recursiveScheduleId
    ) throws Exception {

        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        "serviceCode="+serviceCode,
                        "msisdn="+msisdn,
                        "recursiveScheduleId="+recursiveScheduleId
                ), ',')
        );

        ApiResponse<RecursiveSchedule> response = new ApiResponse<>();

        Service service = MusicSuiteConstants.SERVICE_MAP.get(serviceCode);

        RecursiveSchedule selected = recursiveScheduleMapper.getByProfileMsisdnAndId(msisdn, recursiveScheduleId);

        if(selected != null && selected.getServiceId() == service.getId()){
            response.setData(recursiveScheduleResponseBuilder.build(selected));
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
            @BeanParam RecursiveScheduleBeanParam recursiveScheduleBeanParam
            ) throws Exception {

        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        "serviceCode="+serviceCode,
                        "msisdn="+msisdn,
                        recursiveScheduleBeanParam.toString()
                ), ',')
        );

        ApiResponse<Boolean> response = new ApiResponse<>();
        response.setData(true);

        Service service = MusicSuiteConstants.SERVICE_MAP.get(serviceCode);

        if(recursiveScheduleBeanParam.getName() == null || recursiveScheduleBeanParam.getName().isEmpty()){
            throw new NameInvalidException()
                    .set(ApiException.Metadata.VALUE, recursiveScheduleBeanParam.getName());
        }

        Date endSchedule = DateConverter.convertStringToDateWithDateFormat(recursiveScheduleBeanParam.getEndSchedule());

        if(!DateRangeValidator.isValidDateRange(new Date(), endSchedule)){
            throw new DateAlreadyPassedException()
                    .set(ApiException.Metadata.DATE, endSchedule);
        }

        Date startSchedule = DateConverter.convertStringToDateWithDateFormat(recursiveScheduleBeanParam.getStartSchedule());

        if(!DateRangeValidator.isValidDateRange(startSchedule, endSchedule)){
            throw new DateRangeInvalidException()
                    .set(ApiException.Metadata.START_DATE, startSchedule)
                    .set(ApiException.Metadata.END_DATE, endSchedule);
        }

        if(recursiveScheduleBeanParam.getCollectionId() != null){

            Collection collection = collectionMapper.getByProfileMsisdnAndId(msisdn, recursiveScheduleBeanParam.getCollectionId());

            if(collection == null){
                throw new IdNotExistedException()
                        .set(ApiException.Metadata.ENTITY_NAME, Collection.class.getSimpleName())
                        .set(ApiException.Metadata.ID, recursiveScheduleBeanParam.getCollectionId());
            }

            if(collection.getServiceId() != service.getId()){
                throw new UnrelatedServiceException()
                        .set(ApiException.Metadata.ENTITY_NAME, Collection.class.getSimpleName())
                        .set(ApiException.Metadata.ID, recursiveScheduleBeanParam.getCollectionId())
                        .set(ApiException.Metadata.CODE, service.getCode());
            }

        }
        
        // 1 = random greeting
        if(recursiveScheduleBeanParam.getGreetingId() != null && recursiveScheduleBeanParam.getGreetingId().longValue() != 1){
        	Greeting greeting = greetingMapper.getById(recursiveScheduleBeanParam.getGreetingId());
        	
        	if(greeting == null || greeting.getProfileMsisdn() != msisdn || greeting.getApprovalStatus() != ApprovalStatus.APPROVED){
        		throw new GreetingNotExistedException()
        		.set(ApiException.Metadata.ENTITY_NAME, "Greeting")
                .set(ApiException.Metadata.ID, recursiveScheduleBeanParam.getGreetingId())
                .set(ApiException.Metadata.CODE, service.getCode());
        	}
        }

        if(recursiveScheduleBeanParam.getPlaylistId() != null){

            Playlist playlist = playlistMapper.getByProfileMsisdnAndId(msisdn, recursiveScheduleBeanParam.getPlaylistId());

            if(playlist == null){
                throw new IdNotExistedException()
                        .set(ApiException.Metadata.ENTITY_NAME, Playlist.class.getSimpleName())
                        .set(ApiException.Metadata.ID, recursiveScheduleBeanParam.getPlaylistId());
            }

            if(playlist.getServiceId() != service.getId()){
                throw new UnrelatedServiceException()
                        .set(ApiException.Metadata.ENTITY_NAME, Playlist.class.getSimpleName())
                        .set(ApiException.Metadata.ID, recursiveScheduleBeanParam.getPlaylistId())
                        .set(ApiException.Metadata.CODE, service.getCode());
            }

        }

        if(recursiveScheduleBeanParam.getKeymapId() != null){

            Keymap keymap = keymapMapper.getByProfileMsisdnAndId(msisdn, recursiveScheduleBeanParam.getKeymapId());

            if(keymap == null){
                throw new IdNotExistedException()
                        .set(ApiException.Metadata.ENTITY_NAME, Keymap.class.getSimpleName())
                        .set(ApiException.Metadata.ID, recursiveScheduleBeanParam.getKeymapId());
            }

            if(keymap.getServiceId() != service.getId()){
                throw new UnrelatedServiceException()
                        .set(ApiException.Metadata.ENTITY_NAME, Keymap.class.getSimpleName())
                        .set(ApiException.Metadata.ID, recursiveScheduleBeanParam.getKeymapId())
                        .set(ApiException.Metadata.CODE, service.getCode());
            }

        }

        
        if(! this.allowOverlappingSchedule){
        	//check with overlapping schedule
            List<Schedule> existingScheduleList = scheduleMapper.getByProfileMsisdnAndServiceId(msisdn, service.getId());

            existingScheduleList.stream().forEach((Schedule s) -> {

                try {

                    if(DateRangeValidator.isNewDateRangeWithinExistingDateRange(s.getStartSchedule(), s.getEndSchedule(), startSchedule, endSchedule)){
                        throw new ScheduleRangeOverlappedException()
                                .set(ApiException.Metadata.START_DATE, s.getStartSchedule())
                                .set(ApiException.Metadata.END_DATE, s.getEndSchedule());
                    }

                }
                catch (Exception e){
                    throw new RuntimeException(e);
                }

            });
        }
        
        logger.info("Return from method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                response.toString());

        return response;

    }


    @POST
    @Consumes(MediaType.APPLICATION_FORM_URLENCODED_VALUE)
    @ApiOperation("Create new recursive schedule setting (start end date)")
    public ApiResponse<Boolean> insertByService(
            @ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.SERVICE_CODE) String serviceCode,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.MSISDN) long msisdn,
            @BeanParam RecursiveScheduleBeanParam recursiveScheduleBeanParam
    ) throws Exception {

        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        "serviceCode="+serviceCode,
                        "msisdn="+msisdn,
                        recursiveScheduleBeanParam.toString()
                ), ',')
        );
        
        UserTransactionAudit audit = UserTransactionAuditHelper.init(msisdn, ActionCode.SET_RECURSIVE_SCHEDULE, "" + recursiveScheduleBeanParam.getCollectionId());
        audit.setActionItemName(ActionCode.SET_SCHEDULE.getDescription());
        audit.setServiceId(MusicSuiteConstants.SERVICE_MAP.get(serviceCode).getId());
        
        httpServletRequest.setAttribute(MusicSuiteConstants.ATTR_AUDIT, audit);
        
        JsonRequest request = JsonRequestHelper.init(referenceId, msisdn, ActionCode.SET_RECURSIVE_SCHEDULE);
        
        httpServletRequest.setAttribute(MusicSuiteConstants.ATTR_EVENT, request);

        ApiResponse<Boolean> response = new ApiResponse<>();
        response.setData(this.validateInsertByService(referenceId, serviceCode, msisdn, recursiveScheduleBeanParam).getData());

        if(response.getData() == true){

            RecursiveSchedule recursiveSchedule = new RecursiveSchedule();
            recursiveSchedule.setProfileMsisdn(msisdn);
            recursiveSchedule.setName(recursiveScheduleBeanParam.getName());
            recursiveSchedule.setEnabled(true);
            recursiveSchedule.setServiceId(MusicSuiteConstants.SERVICE_MAP.get(serviceCode).getId());
            recursiveSchedule.setStartSchedule(DateConverter.convertStringToDateWithDateFormat(recursiveScheduleBeanParam.getStartSchedule()));
            recursiveSchedule.setEndSchedule(DateConverter.convertStringToDateWithDateFormat(recursiveScheduleBeanParam.getEndSchedule()));
            
            String startDate = DateConverter.convertDateToStringWithUpsDateTimeFormat(recursiveSchedule.getStartSchedule());
        	String endDate = DateConverter.convertDateToStringWithUpsDateTimeFormat(recursiveSchedule.getEndSchedule());
        	
            request.params().getServiceParams().put("startDate", startDate);
            request.params().getServiceParams().put("endDate", endDate);
            
            String startEndDate = 
            		DateConverter.convertDateToStringWithDateFormat(recursiveSchedule.getStartSchedule()) + " - " + 
            				DateConverter.convertDateToStringWithDateFormat(recursiveSchedule.getEndSchedule());
            audit.setActionItemName(startEndDate);
            
            if(recursiveScheduleBeanParam.getGreetingEnabled() != null){
            	recursiveSchedule.setGreetingEnabled(recursiveScheduleBeanParam.getGreetingEnabled());
            }
            if(recursiveScheduleBeanParam.getGreetingEnabled() != null && recursiveScheduleBeanParam.getGreetingEnabled().booleanValue() == true 
            		&& recursiveScheduleBeanParam.getGreetingId() > 0){
            	Greeting greeting = new Greeting();
            	greeting.setId(recursiveScheduleBeanParam.getGreetingId());            	
            	recursiveSchedule.setGreeting(greeting);
            	
            	audit.setGreetingId(recursiveScheduleBeanParam.getGreetingId());
            	audit.setActionItemId("" + recursiveScheduleBeanParam.getGreetingId());
            	
            	if(recursiveScheduleBeanParam.getGreetingId().longValue() == 1){
            		audit.setActionItemName(recursiveSchedule.getName() + " / Random Greeting");            		
            	}else{
            		audit.setActionItemName(recursiveSchedule.getName() + " / Greeting " +  recursiveScheduleBeanParam.getGreetingId());
            	}                 
            }
            
            if(recursiveScheduleBeanParam.getCollectionId() != null){
                Collection collection = new Collection();
                collection.setId(recursiveScheduleBeanParam.getCollectionId());
                recursiveSchedule.setCollection(collection);
                
                Collection selectedCollection = collectionMapper.getByProfileMsisdnAndId(
    			 		msisdn, recursiveSchedule.getCollection().getId());
    			Content selectedContent = contentMapper.getById(selectedCollection.getDownloadedContent().getContentId());

               	audit.setActionItemId("" + msisdn + "/" + selectedContent.getId());        
                audit.setContentId(String.valueOf(selectedContent.getId())); 
                audit.setContentName(String.valueOf(selectedContent.getName()));            
                
                request.params().getServiceParams().put("Msisdn", msisdn);
                request.params().getServiceParams().put("collectionId", selectedContent.getId());            
                request.params().getServiceParams().put("contentId", selectedContent.getId());
                request.params().getServiceParams().put("contentName", selectedContent.getName());
            }


            if(recursiveScheduleBeanParam.getPlaylistId() != null){
                Playlist playlist = new Playlist();
                playlist.setId(recursiveScheduleBeanParam.getPlaylistId());
                recursiveSchedule.setPlaylist(playlist);
            }

            if(recursiveScheduleBeanParam.getKeymapId() != null){
                Keymap keymap = new Keymap();
                keymap.setId(recursiveScheduleBeanParam.getKeymapId());
                recursiveSchedule.setKeymap(keymap);
            }

            logger.info("Inserting recursive schedule: "+recursiveSchedule.toString());

            int inserted = recursiveScheduleMapper.insert(recursiveSchedule);

            // TODO recursive schedule implementation is not completed yet
            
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
    @Path("/{recursiveScheduleId}/validate")
    public ApiResponse<Boolean> validateUpdateByService(
            @ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.SERVICE_CODE) String serviceCode,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.MSISDN) long msisdn,
            @ApiParam(required = true)
            @PathParam("recursiveScheduleId") long recursiveScheduleId,
            @BeanParam RecursiveScheduleBeanParam recursiveScheduleBeanParam
    ) throws Exception {

        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        "serviceCode="+serviceCode,
                        "msisdn="+msisdn,
                        "recursiveScheduleId="+recursiveScheduleId,
                        recursiveScheduleBeanParam.toString()
                ), ',')
        );

        ApiResponse<Boolean> response = new ApiResponse<>();
        response.setData(true);

        Service service = MusicSuiteConstants.SERVICE_MAP.get(serviceCode);

        RecursiveSchedule recursiveSchedule = recursiveScheduleMapper.getByProfileMsisdnAndId(msisdn, recursiveScheduleId);

        if(recursiveSchedule == null){
            throw new IdNotExistedException()
                    .set(ApiException.Metadata.ENTITY_NAME, RecursiveSchedule.class.getSimpleName())
                    .set(ApiException.Metadata.ID, recursiveScheduleId);
        }

        if(recursiveSchedule.getServiceId() != service.getId()){
            throw new UnrelatedServiceException()
                    .set(ApiException.Metadata.ENTITY_NAME, RecursiveSchedule.class.getSimpleName())
                    .set(ApiException.Metadata.ID, recursiveScheduleId)
                    .set(ApiException.Metadata.CODE, service.getCode());
        }

        if(recursiveScheduleBeanParam.getCollectionId() != null){

            Collection collection = collectionMapper.getByProfileMsisdnAndId(msisdn, recursiveScheduleBeanParam.getCollectionId());

            if(collection == null){
                throw new IdNotExistedException()
                        .set(ApiException.Metadata.ENTITY_NAME, Collection.class.getSimpleName())
                        .set(ApiException.Metadata.ID, recursiveScheduleBeanParam.getCollectionId());
            }

            if(collection.getServiceId() != service.getId()){
                throw new UnrelatedServiceException()
                        .set(ApiException.Metadata.ENTITY_NAME, Collection.class.getSimpleName())
                        .set(ApiException.Metadata.ID, recursiveScheduleBeanParam.getCollectionId())
                        .set(ApiException.Metadata.CODE, service.getCode());
            }

        }
        
        // 1 = random greeting
        if(recursiveScheduleBeanParam.getGreetingId() != null && recursiveScheduleBeanParam.getGreetingId().longValue() != 1){
        	Greeting greeting = greetingMapper.getById(recursiveScheduleBeanParam.getGreetingId());
        	
        	if(greeting == null || greeting.getProfileMsisdn() != msisdn || greeting.getApprovalStatus() != ApprovalStatus.APPROVED){
        		throw new GreetingNotExistedException()
        		.set(ApiException.Metadata.ENTITY_NAME, "Greeting")
                .set(ApiException.Metadata.ID, recursiveScheduleBeanParam.getGreetingId())
                .set(ApiException.Metadata.CODE, service.getCode());
        	}
        }

        if(recursiveScheduleBeanParam.getPlaylistId() != null){

            Playlist playlist = playlistMapper.getByProfileMsisdnAndId(msisdn, recursiveScheduleBeanParam.getPlaylistId());

            if(playlist == null){
                throw new IdNotExistedException()
                        .set(ApiException.Metadata.ENTITY_NAME, Playlist.class.getSimpleName())
                        .set(ApiException.Metadata.ID, recursiveScheduleBeanParam.getPlaylistId());
            }

            if(playlist.getServiceId() != service.getId()){
                throw new UnrelatedServiceException()
                        .set(ApiException.Metadata.ENTITY_NAME, Playlist.class.getSimpleName())
                        .set(ApiException.Metadata.ID, recursiveScheduleBeanParam.getPlaylistId())
                        .set(ApiException.Metadata.CODE, service.getCode());
            }

        }

        if(recursiveScheduleBeanParam.getKeymapId() != null){

            Keymap keymap = keymapMapper.getByProfileMsisdnAndId(msisdn, recursiveScheduleBeanParam.getKeymapId());

            if(keymap == null){
                throw new IdNotExistedException()
                        .set(ApiException.Metadata.ENTITY_NAME, Keymap.class.getSimpleName())
                        .set(ApiException.Metadata.ID, recursiveScheduleBeanParam.getKeymapId());
            }

            if(keymap.getServiceId() != service.getId()){
                throw new UnrelatedServiceException()
                        .set(ApiException.Metadata.ENTITY_NAME, Keymap.class.getSimpleName())
                        .set(ApiException.Metadata.ID, recursiveScheduleBeanParam.getKeymapId())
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
    @Path("/{recursiveScheduleId}")
    public ApiResponse<Boolean> updateByService(
            @ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.SERVICE_CODE) String serviceCode,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.MSISDN) long msisdn,
            @ApiParam(required = true)
            @PathParam("recursiveScheduleId") long recursiveScheduleId,
            @BeanParam RecursiveScheduleBeanParam recursiveScheduleBeanParam
    ) throws Exception {

        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        "serviceCode="+serviceCode,
                        "msisdn="+msisdn,
                        "recursiveScheduleId="+recursiveScheduleId,
                        recursiveScheduleBeanParam.toString()
                ), ',')
        );
        
        UserTransactionAudit audit = UserTransactionAuditHelper.init(msisdn, ActionCode.UPDATE_RECURSIVE_SCHEDULE, "" + recursiveScheduleBeanParam.getCollectionId());
        audit.setActionItemName(ActionCode.SET_SCHEDULE.getDescription());
        audit.setServiceId(MusicSuiteConstants.SERVICE_MAP.get(serviceCode).getId());
        
        httpServletRequest.setAttribute(MusicSuiteConstants.ATTR_AUDIT, audit);
        
        JsonRequest request = JsonRequestHelper.init(referenceId, msisdn, ActionCode.UPDATE_RECURSIVE_SCHEDULE);
        httpServletRequest.setAttribute(MusicSuiteConstants.ATTR_EVENT, request);


        ApiResponse<Boolean> response = new ApiResponse<>();
        response.setData(this.validateUpdateByService(referenceId, serviceCode, msisdn, recursiveScheduleId, recursiveScheduleBeanParam).getData());

        if(response.getData() == true){

            RecursiveSchedule recursiveSchedule = recursiveScheduleMapper.getByProfileMsisdnAndId(msisdn, recursiveScheduleId);

            
            
            if(recursiveScheduleBeanParam.getGreetingEnabled() != null){
            	recursiveSchedule.setGreetingEnabled(recursiveScheduleBeanParam.getGreetingEnabled());
            }
            if(recursiveScheduleBeanParam.getGreetingEnabled() != null && recursiveScheduleBeanParam.getGreetingEnabled().booleanValue() == true 
            		&& recursiveScheduleBeanParam.getGreetingId() > 0){
            	Greeting greeting = new Greeting();
            	greeting.setId(recursiveScheduleBeanParam.getGreetingId());            	
            	recursiveSchedule.setGreeting(greeting);
            	
            	audit.setGreetingId(recursiveScheduleBeanParam.getGreetingId());
            	audit.setActionItemId("" + recursiveScheduleBeanParam.getGreetingId());
            	
            	if(recursiveScheduleBeanParam.getGreetingId().longValue() == 1){
            		audit.setActionItemName(recursiveSchedule.getName() + " / Random Greeting");            		
            	}else{
            		audit.setActionItemName(recursiveSchedule.getName() + " / Greeting " +  recursiveScheduleBeanParam.getGreetingId());
            	}                 
            }
            
            if(recursiveScheduleBeanParam.getCollectionId() != null){
                Collection collection = new Collection();
                collection.setId(recursiveScheduleBeanParam.getCollectionId());
                recursiveSchedule.setCollection(collection);
                
                Collection selectedCollection = collectionMapper.getByProfileMsisdnAndId(
    			 		msisdn, recursiveSchedule.getCollection().getId());
    			Content selectedContent = contentMapper.getById(selectedCollection.getDownloadedContent().getContentId());

               	audit.setActionItemId("" + msisdn + "/" + selectedContent.getId());        
                audit.setContentId(String.valueOf(selectedContent.getId())); 
                audit.setContentName(String.valueOf(selectedContent.getName()));            
                
                request.params().getServiceParams().put("Msisdn", msisdn);
                request.params().getServiceParams().put("collectionId", selectedContent.getId());            
                request.params().getServiceParams().put("contentId", selectedContent.getId());
                request.params().getServiceParams().put("contentName", selectedContent.getName());
            }

            
            if(recursiveScheduleBeanParam.getGreetingEnabled() != null){
                recursiveSchedule.setGreetingEnabled(recursiveScheduleBeanParam.getGreetingEnabled());
            }

            if(recursiveScheduleBeanParam.getCollectionId() != null){
                Collection collection = new Collection();
                collection.setId(recursiveScheduleBeanParam.getCollectionId());
                recursiveSchedule.setCollection(collection);
            }

            if(recursiveScheduleBeanParam.getPlaylistId() != null){
                Playlist playlist = new Playlist();
                playlist.setId(recursiveScheduleBeanParam.getPlaylistId());
                recursiveSchedule.setPlaylist(playlist);
            }

            if(recursiveScheduleBeanParam.getKeymapId() != null){
                Keymap keymap = new Keymap();
                keymap.setId(recursiveScheduleBeanParam.getKeymapId());
                recursiveSchedule.setKeymap(keymap);
            }
            
            if(recursiveScheduleBeanParam.getStartSchedule() != null){
            	recursiveSchedule.setStartSchedule(DateConverter.convertStringToDateWithDateFormat(recursiveScheduleBeanParam.getStartSchedule()));
            }
            
            if(recursiveScheduleBeanParam.getEndSchedule() != null){
            	recursiveSchedule.setEndSchedule(DateConverter.convertStringToDateWithDateFormat(recursiveScheduleBeanParam.getEndSchedule()));
            }
            
            String startDate = DateConverter.convertDateToStringWithUpsDateTimeFormat(recursiveSchedule.getStartSchedule());
        	String endDate = DateConverter.convertDateToStringWithUpsDateTimeFormat(recursiveSchedule.getEndSchedule());
        	
            request.params().getServiceParams().put("startDate", startDate);
            request.params().getServiceParams().put("endDate", endDate);
            
            String startEndDate = 
            		DateConverter.convertDateToStringWithDateFormat(recursiveSchedule.getStartSchedule()) + " - " + 
            				DateConverter.convertDateToStringWithDateFormat(recursiveSchedule.getEndSchedule());
            audit.setActionItemName(startEndDate);

            logger.info("Updating recursive schedule: "+recursiveSchedule.toString());

            int updated = recursiveScheduleMapper.update(recursiveSchedule);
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
    @Path("/{recursiveScheduleId}/enable")
    public ApiResponse<Boolean> enableByService(
            @ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.SERVICE_CODE) String serviceCode,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.MSISDN) long msisdn,
            @ApiParam(required = true)
            @PathParam("recursiveScheduleId") long recursiveScheduleId
    ) throws Exception {

        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        "serviceCode="+serviceCode,
                        "msisdn="+msisdn,
                        "recursiveScheduleId="+recursiveScheduleId
                ), ',')
        );

        ApiResponse<Boolean> response = new ApiResponse<>();
        response.setData(false);

        Service service = MusicSuiteConstants.SERVICE_MAP.get(serviceCode);

        RecursiveSchedule selected = recursiveScheduleMapper.getByProfileMsisdnAndId(msisdn, recursiveScheduleId);

        if(selected != null && selected.getServiceId() == service.getId()){

            selected.setEnabled(true);

            logger.info("Enabling recursive schedule: "+selected.toString());

            int updated = recursiveScheduleMapper.enableOrDisable(selected);

            response.setData(updated > 0);

        }

        logger.info("Return from method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                response.toString());

        return response;

    }

    @PUT
    @Path("/{recursiveScheduleId}/disable")
    public ApiResponse<Boolean> disableByService(
            @ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.SERVICE_CODE) String serviceCode,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.MSISDN) long msisdn,
            @ApiParam(required = true)
            @PathParam("recursiveScheduleId") long recursiveScheduleId
    ) throws Exception {

        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        "serviceCode="+serviceCode,
                        "msisdn="+msisdn,
                        "recursiveScheduleId="+recursiveScheduleId
                ), ',')
        );

        ApiResponse<Boolean> response = new ApiResponse<>();
        response.setData(false);

        Service service = MusicSuiteConstants.SERVICE_MAP.get(serviceCode);

        RecursiveSchedule selected = recursiveScheduleMapper.getByProfileMsisdnAndId(msisdn, recursiveScheduleId);

        if(selected != null && selected.getServiceId() == service.getId()){

            selected.setEnabled(false);

            logger.info("Disabling recursive schedule: "+selected.toString());

            int updated = recursiveScheduleMapper.enableOrDisable(selected);

            response.setData(updated > 0);

        }

        logger.info("Return from method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                response.toString());

        return response;

    }

    @POST
    @Consumes(MediaType.APPLICATION_FORM_URLENCODED_VALUE)
    @Path("/{recursiveScheduleId}/part/validate")
    public ApiResponse<Boolean> validateInsertPartByService(
            @ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.SERVICE_CODE) String serviceCode,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.MSISDN) long msisdn,
            @ApiParam(required = true)
            @PathParam("recursiveScheduleId") long recursiveScheduleId,
            @BeanParam RecursiveSchedulePartBeanParam recursiveSchedulePartBeanParam
    ) throws Exception {

        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        "serviceCode="+serviceCode,
                        "msisdn="+msisdn,
                        "recursiveScheduleId="+recursiveScheduleId,
                        recursiveSchedulePartBeanParam.toString()
                ), ',')
        );

        ApiResponse<Boolean> response = new ApiResponse<>();
        response.setData(true);

        Service service = MusicSuiteConstants.SERVICE_MAP.get(serviceCode);

        RecursiveSchedule recursiveSchedule = recursiveScheduleMapper.getByProfileMsisdnAndId(msisdn, recursiveScheduleId);

        if(recursiveSchedule == null){
            throw new IdNotExistedException()
                    .set(ApiException.Metadata.ENTITY_NAME, RecursiveSchedule.class.getSimpleName())
                    .set(ApiException.Metadata.ID, recursiveScheduleId);
        }

        if(recursiveSchedule.getServiceId() != service.getId()){
            throw new UnrelatedServiceException()
                    .set(ApiException.Metadata.ENTITY_NAME, RecursiveSchedule.class.getSimpleName())
                    .set(ApiException.Metadata.ID, recursiveScheduleId)
                    .set(ApiException.Metadata.CODE, service.getCode());
        }

        if(recursiveSchedulePartBeanParam.getDayOfWeek() == null
                || recursiveSchedulePartBeanParam.getDayOfWeek() < RecursiveSchedulePart.MIN_DAY_OF_WEEK
                || recursiveSchedulePartBeanParam.getDayOfWeek() > RecursiveSchedulePart.MAX_DAY_OF_WEEK){
            throw new DayOfWeekInvalidException()
                    .set(ApiException.Metadata.VALUE, recursiveSchedulePartBeanParam.getDayOfWeek())
                    .set(ApiException.Metadata.START_RANGE, RecursiveSchedulePart.MIN_DAY_OF_WEEK)
                    .set(ApiException.Metadata.END_RANGE, RecursiveSchedulePart.MAX_DAY_OF_WEEK);
        }

        
        if(! isValidTime(recursiveSchedulePartBeanParam.getStartTime())){
        	throw new TimeInvalidException()
        		.set(ApiException.Metadata.VALUE, recursiveSchedulePartBeanParam.getStartTime());
        }
        
        if(! isValidTime(recursiveSchedulePartBeanParam.getEndTime())){
        	throw new TimeInvalidException()
        		.set(ApiException.Metadata.VALUE, recursiveSchedulePartBeanParam.getEndTime());
        }
        
        if(! isValidTimeRange(recursiveSchedulePartBeanParam.getStartTime(), recursiveSchedulePartBeanParam.getEndTime())){
        	throw new TimeRangeInvalidException()
        		.set(ApiException.Metadata.START_TIME, recursiveSchedulePartBeanParam.getStartTime())
        		.set(ApiException.Metadata.END_TIME, recursiveSchedulePartBeanParam.getEndTime());
        }

        
        if(! this.allowOverlappingSchedule){
        	//check with existing recursive schedule part
            List<RecursiveSchedulePart> recursiveSchedulePartList = recursiveSchedule.getRecursiveSchedulePartList();

            if(!recursiveSchedulePartList.stream()
                    .filter((RecursiveSchedulePart rsp) -> rsp.getDayOfWeek() == recursiveSchedulePartBeanParam.getDayOfWeek())
                    .collect(Collectors.toList()).isEmpty()){

                throw new DayOfWeekOverlappedException()
                        .set(ApiException.Metadata.ENTITY_NAME, RecursiveSchedule.class.getSimpleName())
                        .set(ApiException.Metadata.ID, recursiveScheduleId)
                        .set(ApiException.Metadata.VALUE, recursiveSchedulePartBeanParam.getDayOfWeek());

            }

            //check with existing recursive schedule within same start schedule and end schedule
            List<RecursiveSchedule> existingRecursiveScheduleList = recursiveScheduleMapper.getByProfileMsisdnAndServiceId(msisdn, service.getId());

            //exclude current recursive schedule
            existingRecursiveScheduleList.stream()
                    .filter((RecursiveSchedule rs) -> rs.getId() != recursiveScheduleId)
                    .forEach((RecursiveSchedule rs) -> {

                        try {

                            if(DateRangeValidator.isNewDateRangeWithinExistingDateRange(rs.getStartSchedule(), rs.getEndSchedule(), recursiveSchedule.getStartSchedule(), recursiveSchedule.getEndSchedule())){

                                List<RecursiveSchedulePart> overlappingRecursiveSchedulePartList = rs.getRecursiveSchedulePartList().stream()
                                        .filter((RecursiveSchedulePart rsp) -> rsp.getDayOfWeek() == recursiveSchedulePartBeanParam.getDayOfWeek())
                                        .collect(Collectors.toList());

                                if(!overlappingRecursiveSchedulePartList.isEmpty()){

                                    RecursiveSchedulePart overlappingRecursiveSchedulePart = overlappingRecursiveSchedulePartList.get(0);

                                    
                                    if(isTimeRangeOverlapping( 
                                    		overlappingRecursiveSchedulePart.getStartTime(), overlappingRecursiveSchedulePart.getEndTime(),
                                    		recursiveSchedulePartBeanParam.getStartTime(), recursiveSchedulePartBeanParam.getEndTime())){
                                    	throw new TimeRangeOverlappedException()
	                                    	.set(ApiException.Metadata.START_TIME, recursiveSchedulePartBeanParam.getStartTime())
	                                        .set(ApiException.Metadata.END_TIME, recursiveSchedulePartBeanParam.getEndTime());
                                    }
                                }

                            }

                        }
                        catch (Exception e){
                            throw new RuntimeException(e);
                        }

                    });

        }
        
        
        logger.info("Return from method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                response.toString());


        return response;

    }


    private boolean isTimeRangeOverlapping(Time startTime, Time endTime, String startTime2, String endTime2) {
    	boolean isValid = false;
    	
    	try{   		
    		Date startTimeDt = Date.from( startTime.toInstant() );
    		Date endTimeDt = Date.from( endTime.toInstant() );
    		
    		Date startTimeDt2 = this.timeFormat.parse(startTime2);
    		Date endTimeDt2 = this.timeFormat.parse(endTime2);
    		
    		logger.debug("Time range 1: [{} - {}], Time range 2: [{} - {}]", startTimeDt, endTimeDt, startTimeDt2, endTimeDt2);
    		
    		
    		isValid = ( startTimeDt.before( endTimeDt2 ) ) && ( endTimeDt.after( startTimeDt2 ) ) ;
    	}catch(ParseException e){
    		logger.info("{} - {} is not valid time range, as it overlapping with {} - {}", startTime2, endTime2, startTime, endTime);
    		isValid = false;
    	}
    	
		return isValid;
	}

	private boolean isValidTimeRange(String startTime, String endTime) {
    	boolean isValid = false;
    	
    	try{
    		Date startTimeDt = this.timeFormat.parse(startTime);
    		Date endTimeDt = this.timeFormat.parse(endTime);
    		isValid = endTimeDt.after(startTimeDt);
    	}catch(ParseException e){
    		logger.info("{} - {} is not valid time range, expect HH:mm and endTime > startTime", startTime, endTime);
    		isValid = false;
    	}
    	
		return isValid;
	}

	private boolean isValidTime(String time) {
    	boolean isValid = false;
    	
    	try{
    		this.timeFormat.parse(time);
    		isValid = true;
    	}catch(ParseException e){
    		logger.info("{} is not valid time, expect HH:mm", time);
    		isValid = false;
    	}
    	
		return isValid;
	}

	@POST
    @Consumes(MediaType.APPLICATION_FORM_URLENCODED_VALUE)
    @Path("/{recursiveScheduleId}/part")
    @ApiOperation("Create the recursive schedule (day-of-week setting)")
    public ApiResponse<Boolean> insertPartByService(
            @ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.SERVICE_CODE) String serviceCode,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.MSISDN) long msisdn,
            @ApiParam(required = true)
            @PathParam("recursiveScheduleId") long recursiveScheduleId,
            @BeanParam RecursiveSchedulePartBeanParam recursiveSchedulePartBeanParam
    ) throws Exception {

        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        "serviceCode="+serviceCode,
                        "msisdn="+msisdn,
                        "recursiveScheduleId="+recursiveScheduleId,
                        recursiveSchedulePartBeanParam.toString()
                ), ',')
        );

        ApiResponse<Boolean> response = new ApiResponse<>();
        response.setData(this.validateInsertPartByService(referenceId, serviceCode, msisdn, recursiveScheduleId, recursiveSchedulePartBeanParam).getData());

        if(response.getData() == true){

            RecursiveSchedule recursiveSchedule = recursiveScheduleMapper.getByProfileMsisdnAndId(msisdn, recursiveScheduleId);

            RecursiveSchedulePart recursiveSchedulePart = new RecursiveSchedulePart();
            recursiveSchedulePart.setDayOfWeek(recursiveSchedulePartBeanParam.getDayOfWeek());

            if(recursiveSchedulePartBeanParam.getStartTime() != null){
                recursiveSchedulePart.setStartTime( Time.valueOf( recursiveSchedulePartBeanParam.getStartTime() + ":00")); // expect HH:mm:ss
            }

            if(recursiveSchedulePartBeanParam.getEndTime() != null){
                recursiveSchedulePart.setEndTime( Time.valueOf( recursiveSchedulePartBeanParam.getEndTime() + ":00") );
            }

            recursiveSchedule.setRecursiveSchedulePartList(new ArrayList<>(Arrays.asList(recursiveSchedulePart)));

            logger.info("Inserting part: {}, for recursive schedule: {}", recursiveSchedulePart.toString(), recursiveSchedule.toString());

            int inserted = recursiveSchedulePartMapper.insertByRecursiveSchedule(recursiveSchedule);

            response.setData(inserted > 0);

        }

        logger.info("Return from method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                response.toString());

        return response;

    }

    @DELETE
    @Path("/{recursiveScheduleId}")
    @ApiOperation("Delete the recursive schedule setting")
    public ApiResponse<Boolean> deleteByService(
            @ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.SERVICE_CODE) String serviceCode,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.MSISDN) long msisdn,
            @ApiParam(required = true)
            @PathParam("recursiveScheduleId") long recursiveScheduleId
    ) throws Exception {

        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        "serviceCode="+serviceCode,
                        "msisdn="+msisdn,
                        "recursiveScheduleId="+recursiveScheduleId
                ), ',')
        );

        ApiResponse<Boolean> response = new ApiResponse<>();
        response.setData(false);

        Service service = MusicSuiteConstants.SERVICE_MAP.get(serviceCode);

        RecursiveSchedule selected = recursiveScheduleMapper.getByProfileMsisdnAndId(msisdn, recursiveScheduleId);

        if(selected != null && selected.getServiceId() == service.getId()){

            logger.info("Deleting all part of recursive schedule with id: "+selected.getId());

            recursiveSchedulePartMapper.deleteByRecursiveScheduleId(selected.getId());

            logger.info("Deleting recursive schedule with id: "+selected.getId());

            int deleted = recursiveScheduleMapper.deleteByProfileMsisdnAndId(msisdn, recursiveScheduleId);

            response.setData(deleted > 0);

        }
        else {
    		throw new MsisdnDeleteException()
            .set(ApiException.Metadata.ENTITY_NAME, RecursiveSchedule.class.getSimpleName())
            .set(ApiException.Metadata.MSISDN, msisdn)
            .set(ApiException.Metadata.RELATED_ID, recursiveScheduleId);
        }

        logger.info("Return from method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                response.toString());

        return response;

    }

    @DELETE
    @Path("/{recursiveScheduleId}/part/{partId}")
    public ApiResponse<Boolean> deletePartByService(
            @ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.SERVICE_CODE) String serviceCode,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.MSISDN) long msisdn,
            @ApiParam(required = true)
            @PathParam("recursiveScheduleId") long recursiveScheduleId,
            @ApiParam(required = true)
            @PathParam("partId") long partId
    ) throws Exception {

        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        "serviceCode="+serviceCode,
                        "msisdn="+msisdn,
                        "recursiveScheduleId="+recursiveScheduleId,
                        "partId="+partId
                ), ',')
        );

        ApiResponse<Boolean> response = new ApiResponse<>();
        response.setData(false);

        RecursiveSchedule recursiveSchedule = recursiveScheduleMapper.getByProfileMsisdnAndId(msisdn, recursiveScheduleId);

        if(recursiveSchedule != null){

            logger.info("Deleting part with id: "+partId+", of recursive schedule with id: "+recursiveSchedule.getId());

            int deleted = recursiveSchedulePartMapper.deleteById(partId);

            response.setData(deleted > 0);

        }
        else {
    		throw new MsisdnDeleteException()
            .set(ApiException.Metadata.ENTITY_NAME, RecursiveSchedule.class.getSimpleName())
            .set(ApiException.Metadata.MSISDN, msisdn)
            .set(ApiException.Metadata.RELATED_ID, recursiveScheduleId);
        }

        logger.info("Return from method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                response.toString());

        return response;

    }


}
