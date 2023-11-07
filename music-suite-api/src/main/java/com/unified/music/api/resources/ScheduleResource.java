package com.unified.music.api.resources;

import com.unified.music.api.beanparam.schedule.ScheduleBeanParam;
import com.unified.music.api.constants.MusicSuiteConstants;
import com.unified.music.api.exception.ApiException;
import com.unified.music.api.exception.fail.*;
import com.unified.music.api.exception.fail.greeting.GreetingNotExistedException;
import com.unified.music.api.model.ApiResponse;
import com.unified.music.api.responsebuilder.schedule.ScheduleResponseBuilder;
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
import com.unified.music.profile.dao.mapper.*;
import com.unified.ups.common.jms.model.JsonRequest;

import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;

import javax.servlet.http.HttpServletRequest;
import javax.ws.rs.*;

import java.sql.Time;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.stream.Collectors;

@Component
@Path("service/{"+MusicSuiteConstants.SERVICE_CODE+"}/profile/{"+MusicSuiteConstants.MSISDN+"}/schedule")
@Api(value = "Schedule Services", produces = MediaType.APPLICATION_JSON_VALUE)
public class ScheduleResource {
	
	@Autowired HttpServletRequest httpServletRequest;

    @Autowired
    ProfileExtensionValidator profileExtensionValidator;

    @Autowired
    CollectionMapper collectionMapper;
    
    @Autowired 
    private ContentMapper contentMapper;

    @Autowired
    PlaylistMapper playlistMapper;

    @Autowired
    KeymapMapper keymapMapper;

    @Autowired
    ScheduleMapper scheduleMapper;

    @Autowired
    RecursiveScheduleMapper recursiveScheduleMapper;
    
    @Autowired
    private GreetingMapper greetingMapper;

    @Autowired
    ScheduleResponseBuilder scheduleResponseBuilder;

    private Logger logger = LoggerFactory.getLogger(this.getClass());

    // TODO temporary disable overlapping schedule validation to simplify edit schedule 
    // TODO roadmap: to support overlapping schedule + edit schedule start end date
    private boolean allowOverlappingSchedule = true;
    
    private SimpleDateFormat timeFormat = new SimpleDateFormat("HH:mm:ss");
    
    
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
    @ApiOperation("List all schedule setting of the given service")
    public ApiResponse<List<Schedule>> getByServiceAll(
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

        ApiResponse<List<Schedule>> response = new ApiResponse<>();

        Service service = MusicSuiteConstants.SERVICE_MAP.get(serviceCode);

        List<Schedule> scheduleList = scheduleMapper.getByProfileMsisdnAndServiceId(msisdn, service.getId());

        response.setData(scheduleList.stream().map((Schedule s) -> {

            try {
                return scheduleResponseBuilder.build(s);
            }
            catch (Exception e){
                throw new RuntimeException(e);
            }

        }).collect(Collectors.toList()));

        return response;

    }

    @GET
    @Path("/{scheduleId}")
    @ApiOperation("Query schedule setting of the given service and scheduleId")
    public ApiResponse<Schedule> getByServiceAndId(
            @ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.SERVICE_CODE) String serviceCode,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.MSISDN) long msisdn,
            @ApiParam(required = true)
            @PathParam("scheduleId") long scheduleId
    ) throws Exception {

        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        "serviceCode="+serviceCode,
                        "msisdn="+msisdn,
                        "scheduleId="+scheduleId
                ), ',')
        );

        ApiResponse<Schedule> response = new ApiResponse<>();

        Service service = MusicSuiteConstants.SERVICE_MAP.get(serviceCode);

        Schedule selected = scheduleMapper.getByProfileMsisdnAndId(msisdn, scheduleId);

        if(selected != null && selected.getServiceId() == service.getId()){
            response.setData(scheduleResponseBuilder.build(selected));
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
            @BeanParam ScheduleBeanParam scheduleBeanParam
    ) throws Exception {

        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        "serviceCode="+serviceCode,
                        "msisdn="+msisdn,
                        scheduleBeanParam.toString()
                ), ',')
        );

        ApiResponse<Boolean> response = new ApiResponse<>();
        response.setData(true);

        Service service = MusicSuiteConstants.SERVICE_MAP.get(serviceCode);

        if(scheduleBeanParam.getName() == null || scheduleBeanParam.getName().isEmpty()){
            throw new NameInvalidException()
                    .set(ApiException.Metadata.VALUE, scheduleBeanParam.getName());
        }

        Date endSchedule = DateConverter.convertStringToDateWithDateFormat(scheduleBeanParam.getEndSchedule());

        if(!DateRangeValidator.isValidDateRange(new Date(), endSchedule)){
            throw new DateAlreadyPassedException()
                    .set(ApiException.Metadata.DATE, endSchedule);
        }

        Date startSchedule = DateConverter.convertStringToDateWithDateFormat(scheduleBeanParam.getStartSchedule());

        if(!DateRangeValidator.isValidDateRange(startSchedule, endSchedule)){
            throw new DateRangeInvalidException()
                    .set(ApiException.Metadata.START_DATE, startSchedule)
                    .set(ApiException.Metadata.END_DATE, endSchedule);
        }

        if(scheduleBeanParam.getCollectionId() != null){

            Collection collection = collectionMapper.getByProfileMsisdnAndId(msisdn, scheduleBeanParam.getCollectionId());

            if(collection == null){
                throw new IdNotExistedException()
                        .set(ApiException.Metadata.ENTITY_NAME, Collection.class.getSimpleName())
                        .set(ApiException.Metadata.ID, scheduleBeanParam.getCollectionId());
            }

            if(collection.getServiceId() != service.getId()){
                throw new UnrelatedServiceException()
                        .set(ApiException.Metadata.ENTITY_NAME, Collection.class.getSimpleName())
                        .set(ApiException.Metadata.ID, scheduleBeanParam.getCollectionId())
                        .set(ApiException.Metadata.CODE, service.getCode());
            }

        }
        
        // 1 = random greeting
        if(scheduleBeanParam.getGreetingId() != null && scheduleBeanParam.getGreetingId().longValue() != 1){
        	Greeting greeting = greetingMapper.getById(scheduleBeanParam.getGreetingId());
        	
        	if(greeting == null || greeting.getProfileMsisdn() != msisdn || greeting.getApprovalStatus() != ApprovalStatus.APPROVED){
        		throw new GreetingNotExistedException()
        		.set(ApiException.Metadata.ENTITY_NAME, "Greeting")
                .set(ApiException.Metadata.ID, scheduleBeanParam.getGreetingId())
                .set(ApiException.Metadata.CODE, service.getCode());
        	}
        }

        if(scheduleBeanParam.getPlaylistId() != null){

            Playlist playlist = playlistMapper.getByProfileMsisdnAndId(msisdn, scheduleBeanParam.getPlaylistId());

            if(playlist == null){
                throw new IdNotExistedException()
                        .set(ApiException.Metadata.ENTITY_NAME, Playlist.class.getSimpleName())
                        .set(ApiException.Metadata.ID, scheduleBeanParam.getPlaylistId());
            }

            if(playlist.getServiceId() != service.getId()){
                throw new UnrelatedServiceException()
                        .set(ApiException.Metadata.ENTITY_NAME, Playlist.class.getSimpleName())
                        .set(ApiException.Metadata.ID, scheduleBeanParam.getPlaylistId())
                        .set(ApiException.Metadata.CODE, service.getCode());
            }

        }

        if(scheduleBeanParam.getKeymapId() != null){

            Keymap keymap = keymapMapper.getByProfileMsisdnAndId(msisdn, scheduleBeanParam.getKeymapId());

            if(keymap == null){
                throw new IdNotExistedException()
                        .set(ApiException.Metadata.ENTITY_NAME, Keymap.class.getSimpleName())
                        .set(ApiException.Metadata.ID, scheduleBeanParam.getKeymapId());
            }

            if(keymap.getServiceId() != service.getId()){
                throw new UnrelatedServiceException()
                        .set(ApiException.Metadata.ENTITY_NAME, Keymap.class.getSimpleName())
                        .set(ApiException.Metadata.ID, scheduleBeanParam.getKeymapId())
                        .set(ApiException.Metadata.CODE, service.getCode());
            }

        }
        
        if(!this.allowOverlappingSchedule){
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

            //check with overlapping recursive schedule
            List<RecursiveSchedule> existingRecursiveScheduleList = recursiveScheduleMapper.getByProfileMsisdnAndServiceId(msisdn, service.getId());

            existingRecursiveScheduleList.stream().forEach((RecursiveSchedule rs) -> {

                try {

                    if(DateRangeValidator.isNewDateRangeWithinExistingDateRange(rs.getStartSchedule(), rs.getEndSchedule(), startSchedule, endSchedule)){
                        throw new ScheduleRangeOverlappedException()
                                .set(ApiException.Metadata.START_DATE, rs.getStartSchedule())
                                .set(ApiException.Metadata.END_DATE, rs.getEndSchedule());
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
    @ApiOperation("Create new schedule setting")
    public ApiResponse<Boolean> insertByService(
            @ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.SERVICE_CODE) String serviceCode,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.MSISDN) long msisdn,
            @BeanParam ScheduleBeanParam scheduleBeanParam
    ) throws Exception {

        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        "serviceCode="+serviceCode,
                        "msisdn="+msisdn,
                        scheduleBeanParam.toString()
                ), ',')
        );
        
        
        UserTransactionAudit audit = UserTransactionAuditHelper.init(msisdn, ActionCode.SET_SCHEDULE, "" + scheduleBeanParam.getCollectionId());
        audit.setActionItemName(ActionCode.SET_SCHEDULE.getDescription());
        audit.setServiceId(MusicSuiteConstants.SERVICE_MAP.get(serviceCode).getId());
        
        httpServletRequest.setAttribute(MusicSuiteConstants.ATTR_AUDIT, audit);
        
        JsonRequest request = JsonRequestHelper.init(referenceId, msisdn, ActionCode.SET_SCHEDULE);
        httpServletRequest.setAttribute(MusicSuiteConstants.ATTR_EVENT, request);
        
        ApiResponse<Boolean> response = new ApiResponse<>();
        response.setData(this.validateInsertByService(referenceId, serviceCode, msisdn, scheduleBeanParam).getData());

        if(response.getData() == true){
        	
            if(! isValidTime(scheduleBeanParam.getStartTime())){
            	throw new TimeInvalidException()
            		.set(ApiException.Metadata.VALUE, scheduleBeanParam.getStartTime());
            }
            
            if(! isValidTime(scheduleBeanParam.getStopTime())){
            	throw new TimeInvalidException()
            		.set(ApiException.Metadata.VALUE, scheduleBeanParam.getStopTime());
            }
            
            if(! isValidTimeRange(scheduleBeanParam.getStartTime(), scheduleBeanParam.getStopTime())){
            	throw new TimeRangeInvalidException()
            		.set(ApiException.Metadata.START_TIME, scheduleBeanParam.getStartTime())
            		.set(ApiException.Metadata.END_TIME, scheduleBeanParam.getStopTime());
            }
        	
            Schedule schedule = new Schedule();
            schedule.setProfileMsisdn(msisdn);
            schedule.setName(scheduleBeanParam.getName());
            schedule.setEnabled(true);
            schedule.setServiceId(MusicSuiteConstants.SERVICE_MAP.get(serviceCode).getId());
            schedule.setStartSchedule(DateConverter.convertStringToDateWithDateFormat(scheduleBeanParam.getStartSchedule()));
            schedule.setEndSchedule(DateConverter.convertStringToDateWithDateFormat(scheduleBeanParam.getEndSchedule()));
            schedule.setScheduleStartTime(Time.valueOf(scheduleBeanParam.getStartTime()));
            schedule.setScheduleEndTime(Time.valueOf(scheduleBeanParam.getStopTime()));


        	String startDate = DateConverter.convertDateToStringWithUpsDateTimeFormat(schedule.getStartSchedule());
        	String endDate = DateConverter.convertDateToStringWithUpsDateTimeFormat(schedule.getEndSchedule());
        	
            request.params().getServiceParams().put("startDate", startDate);
            request.params().getServiceParams().put("endDate", endDate);
            request.params().getServiceParams().put("startTime", schedule.getScheduleStartTime());
            request.params().getServiceParams().put("stopTime", schedule.getScheduleEndTime());
            
            String startEndDate = 
            		DateConverter.convertDateToStringWithDateFormat(schedule.getStartSchedule()) + " - " + 
            				DateConverter.convertDateToStringWithDateFormat(schedule.getEndSchedule());
            audit.setActionItemName(startEndDate);
            
            if(scheduleBeanParam.getGreetingEnabled() != null){
                schedule.setGreetingEnabled(scheduleBeanParam.getGreetingEnabled());
            }
            if(scheduleBeanParam.getGreetingEnabled() != null && scheduleBeanParam.getGreetingEnabled().booleanValue() == true 
            		&& scheduleBeanParam.getGreetingId() > 0){
            	Greeting greeting = new Greeting();
            	greeting.setId(scheduleBeanParam.getGreetingId());            	
            	schedule.setGreeting(greeting);
            	
            	audit.setGreetingId(scheduleBeanParam.getGreetingId());
            	audit.setActionItemId("" + scheduleBeanParam.getGreetingId());
            	
            	if(scheduleBeanParam.getGreetingId().longValue() == 1){
            		audit.setActionItemName(schedule.getName() + " / Random Greeting");            		
            	}else{
            		audit.setActionItemName(schedule.getName() + " / Greeting " +  scheduleBeanParam.getGreetingId());
            	}                 
            }
            
            if(scheduleBeanParam.getCollectionId() != null){
                Collection collection = new Collection();
                collection.setId(scheduleBeanParam.getCollectionId());
                schedule.setCollection(collection);
                
                Collection selectedCollection = collectionMapper.getByProfileMsisdnAndId(
    			 		msisdn, schedule.getCollection().getId());
    			Content selectedContent = contentMapper.getById(selectedCollection.getDownloadedContent().getContentId());

               	audit.setActionItemId("" + msisdn + "/" + selectedContent.getId());        
                audit.setContentId(String.valueOf(selectedContent.getId())); 
                audit.setContentName(String.valueOf(selectedContent.getName()));            
                
                request.params().getServiceParams().put("Msisdn", msisdn);
                request.params().getServiceParams().put("collectionId", selectedContent.getId());            
                request.params().getServiceParams().put("contentId", selectedContent.getId());
                request.params().getServiceParams().put("contentName", selectedContent.getName());
            }

            if(scheduleBeanParam.getPlaylistId() != null){
                Playlist playlist = new Playlist();
                playlist.setId(scheduleBeanParam.getPlaylistId());
                schedule.setPlaylist(playlist);
            }

            if(scheduleBeanParam.getKeymapId() != null){
                Keymap keymap = new Keymap();
                keymap.setId(scheduleBeanParam.getKeymapId());
                schedule.setKeymap(keymap);
            }
  		
            logger.info("Inserting schedule: "+schedule.toString());

            int inserted = scheduleMapper.insert(schedule);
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
///    @Consumes(MediaType.APPLICATION_FORM_URLENCODED_VALUE)
    @Path("/{scheduleId}/validate")    
    public ApiResponse<Boolean> validateUpdateByService(
            @ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.SERVICE_CODE) String serviceCode,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.MSISDN) long msisdn,
            @ApiParam(required = true)
            @PathParam("scheduleId") long scheduleId,
            @BeanParam ScheduleBeanParam scheduleBeanParam
    ) throws Exception {

        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        "serviceCode="+serviceCode,
                        "msisdn="+msisdn,
                        "scheduleId="+scheduleId,
                        scheduleBeanParam.toString()
                ), ',')
        );

        ApiResponse<Boolean> response = new ApiResponse<>();
        response.setData(true);

        Service service = MusicSuiteConstants.SERVICE_MAP.get(serviceCode);

        Schedule schedule = scheduleMapper.getByProfileMsisdnAndId(msisdn, scheduleId);

        if(schedule == null){
            throw new IdNotExistedException()
                    .set(ApiException.Metadata.ENTITY_NAME, Schedule.class.getSimpleName())
                    .set(ApiException.Metadata.ID, scheduleId);
        }

        if(schedule.getServiceId() != service.getId()){
            throw new UnrelatedServiceException()
                    .set(ApiException.Metadata.ENTITY_NAME, Schedule.class.getSimpleName())
                    .set(ApiException.Metadata.ID, scheduleId)
                    .set(ApiException.Metadata.CODE, service.getCode());
        }

        if(scheduleBeanParam.getCollectionId() != null){

            Collection collection = collectionMapper.getByProfileMsisdnAndId(msisdn, scheduleBeanParam.getCollectionId());

            if(collection == null){
                throw new IdNotExistedException()
                        .set(ApiException.Metadata.ENTITY_NAME, Collection.class.getSimpleName())
                        .set(ApiException.Metadata.ID, scheduleBeanParam.getCollectionId());
            }

            if(collection.getServiceId() != service.getId()){
                throw new UnrelatedServiceException()
                        .set(ApiException.Metadata.ENTITY_NAME, Collection.class.getSimpleName())
                        .set(ApiException.Metadata.ID, scheduleBeanParam.getCollectionId())
                        .set(ApiException.Metadata.CODE, service.getCode());
            }

        }
        
        // 1 = random greeting
        if(scheduleBeanParam.getGreetingId() != null && scheduleBeanParam.getGreetingId().longValue() != 1){
        	Greeting greeting = greetingMapper.getById(scheduleBeanParam.getGreetingId());
        	
        	if(greeting == null || greeting.getProfileMsisdn() != msisdn || greeting.getApprovalStatus() != ApprovalStatus.APPROVED){
        		throw new GreetingNotExistedException()
        		.set(ApiException.Metadata.ENTITY_NAME, "Greeting")
                .set(ApiException.Metadata.ID, scheduleBeanParam.getGreetingId())
                .set(ApiException.Metadata.CODE, service.getCode());
        	}
        }

        if(scheduleBeanParam.getPlaylistId() != null){

            Playlist playlist = playlistMapper.getByProfileMsisdnAndId(msisdn, scheduleBeanParam.getPlaylistId());

            if(playlist == null){
                throw new IdNotExistedException()
                        .set(ApiException.Metadata.ENTITY_NAME, Playlist.class.getSimpleName())
                        .set(ApiException.Metadata.ID, scheduleBeanParam.getPlaylistId());
            }

            if(playlist.getServiceId() != service.getId()){
                throw new UnrelatedServiceException()
                        .set(ApiException.Metadata.ENTITY_NAME, Playlist.class.getSimpleName())
                        .set(ApiException.Metadata.ID, scheduleBeanParam.getPlaylistId())
                        .set(ApiException.Metadata.CODE, service.getCode());
            }

        }

        if(scheduleBeanParam.getKeymapId() != null){

            Keymap keymap = keymapMapper.getByProfileMsisdnAndId(msisdn, scheduleBeanParam.getKeymapId());

            if(keymap == null){
                throw new IdNotExistedException()
                        .set(ApiException.Metadata.ENTITY_NAME, Keymap.class.getSimpleName())
                        .set(ApiException.Metadata.ID, scheduleBeanParam.getKeymapId());
            }

            if(keymap.getServiceId() != service.getId()){
                throw new UnrelatedServiceException()
                        .set(ApiException.Metadata.ENTITY_NAME, Keymap.class.getSimpleName())
                        .set(ApiException.Metadata.ID, scheduleBeanParam.getKeymapId())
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
    @Path("/{scheduleId}")
    @ApiOperation("Update existing schedule setting")
    public ApiResponse<Boolean> updateByService(
            @ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.SERVICE_CODE) String serviceCode,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.MSISDN) long msisdn,
            @ApiParam(required = true)
            @PathParam("scheduleId") long scheduleId,
            @BeanParam ScheduleBeanParam scheduleBeanParam
    ) throws Exception {

        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        "serviceCode="+serviceCode,
                        "msisdn="+msisdn,
                        "scheduleId="+scheduleId,
                        scheduleBeanParam.toString()
                ), ',')
        );
        
        UserTransactionAudit audit = UserTransactionAuditHelper.init(msisdn, ActionCode.UPDATE_SCHEDULE, "" + scheduleId);
        audit.setActionItemName(ActionCode.UPDATE_SCHEDULE.getDescription());
        audit.setServiceId(MusicSuiteConstants.SERVICE_MAP.get(serviceCode).getId());
        
        httpServletRequest.setAttribute(MusicSuiteConstants.ATTR_AUDIT, audit);
        
        JsonRequest request = JsonRequestHelper.init(referenceId, msisdn, ActionCode.UPDATE_SCHEDULE);

        httpServletRequest.setAttribute(MusicSuiteConstants.ATTR_EVENT, request);

        ApiResponse<Boolean> response = new ApiResponse<>();
        response.setData(this.validateUpdateByService(referenceId, serviceCode, msisdn, scheduleId, scheduleBeanParam).getData());

        if(response.getData() == true){

            Schedule schedule = scheduleMapper.getByProfileMsisdnAndId(msisdn, scheduleId);

            if(! isValidTime(scheduleBeanParam.getStartTime())){
            	throw new TimeInvalidException()
            		.set(ApiException.Metadata.VALUE, scheduleBeanParam.getStartTime());
            }
            
            if(! isValidTime(scheduleBeanParam.getStopTime())){
            	throw new TimeInvalidException()
            		.set(ApiException.Metadata.VALUE, scheduleBeanParam.getStopTime());
            }
            
            if(! isValidTimeRange(scheduleBeanParam.getStartTime(), scheduleBeanParam.getStopTime())){
            	throw new TimeRangeInvalidException()
            		.set(ApiException.Metadata.START_TIME, scheduleBeanParam.getStartTime())
            		.set(ApiException.Metadata.END_TIME, scheduleBeanParam.getStopTime());
            }
            
        	
            
            if(scheduleBeanParam.getGreetingEnabled() != null){
                schedule.setGreetingEnabled(scheduleBeanParam.getGreetingEnabled());
            }
            
            if(scheduleBeanParam.getGreetingEnabled() != null && scheduleBeanParam.getGreetingEnabled().booleanValue() == true 
            		&& scheduleBeanParam.getGreetingId() > 0){
            	Greeting greeting = new Greeting();
            	greeting.setId(scheduleBeanParam.getGreetingId());            	
            	schedule.setGreeting(greeting);
            	
            	audit.setGreetingId(scheduleBeanParam.getGreetingId());
            	audit.setActionItemId("" + scheduleBeanParam.getGreetingId());
            	
            	if(scheduleBeanParam.getGreetingId().longValue() == 1){
            		audit.setActionItemName(schedule.getName() + " / Random Greeting");            		
            	}else{
            		audit.setActionItemName(schedule.getName() + " / Greeting " +  scheduleBeanParam.getGreetingId());
            	}
                 
            }
            
            if(scheduleBeanParam.getCollectionId() != null){
                Collection collection = new Collection();
                collection.setId(scheduleBeanParam.getCollectionId());
                schedule.setCollection(collection);
                
                Collection selectedCollection = collectionMapper.getByProfileMsisdnAndId(
    			 		msisdn, schedule.getCollection().getId());
    			Content selectedContent = contentMapper.getById(selectedCollection.getDownloadedContent().getContentId());

               	audit.setActionItemId("" + msisdn + "/" + selectedContent.getId());        
                audit.setContentId(String.valueOf(selectedContent.getId())); 
                audit.setContentName(String.valueOf(selectedContent.getName()));            
                
                request.params().getServiceParams().put("Msisdn", msisdn);
                request.params().getServiceParams().put("collectionId", selectedContent.getId());            
                request.params().getServiceParams().put("contentId", selectedContent.getId());
                request.params().getServiceParams().put("contentName", selectedContent.getName());
            }

            if(scheduleBeanParam.getPlaylistId() != null){
                Playlist playlist = new Playlist();
                playlist.setId(scheduleBeanParam.getPlaylistId());
                schedule.setPlaylist(playlist);
            }

            if(scheduleBeanParam.getKeymapId() != null){
                Keymap keymap = new Keymap();
                keymap.setId(scheduleBeanParam.getKeymapId());
                schedule.setKeymap(keymap);
            }
            
            if(scheduleBeanParam.getStartSchedule() != null){
                schedule.setStartSchedule(DateConverter.convertStringToDateWithDateFormat(scheduleBeanParam.getStartSchedule()));
            }
            
            if(scheduleBeanParam.getEndSchedule() != null){
                schedule.setEndSchedule(DateConverter.convertStringToDateWithDateFormat(scheduleBeanParam.getEndSchedule()));
            }
            
            schedule.setScheduleStartTime(Time.valueOf(scheduleBeanParam.getStartTime()));
            schedule.setScheduleEndTime(Time.valueOf(scheduleBeanParam.getStopTime()));

            if(scheduleBeanParam.getName() != null) {
            	schedule.setName(scheduleBeanParam.getName());
            }
            
            String startDate = DateConverter.convertDateToStringWithUpsDateTimeFormat(schedule.getStartSchedule());
        	String endDate = DateConverter.convertDateToStringWithUpsDateTimeFormat(schedule.getEndSchedule());
        	
            request.params().getServiceParams().put("startDate", startDate);
            request.params().getServiceParams().put("endDate", endDate);
            request.params().getServiceParams().put("startTime", schedule.getScheduleStartTime());
            request.params().getServiceParams().put("stopTime", schedule.getScheduleEndTime());
            
            String startEndDate = 
            		DateConverter.convertDateToStringWithDateFormat(schedule.getStartSchedule()) + " - " + 
            				DateConverter.convertDateToStringWithDateFormat(schedule.getEndSchedule());
            audit.setActionItemName(startEndDate);
            

            logger.info("Updating schedule: "+schedule.toString());

            int updated = scheduleMapper.update(schedule);
            response.setData((updated > 0));

        }

        UserTransactionAuditHelper.setResult(audit, response);
        JsonRequestHelper.setResult(request, response);
        
        logger.info("Return from method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                response.toString());

        return response;

    }

    @PUT
    @Path("/{scheduleId}/enable")
    @ApiOperation("Enabled schedule setting")
    public ApiResponse<Boolean> enableByService(
            @ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.SERVICE_CODE) String serviceCode,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.MSISDN) long msisdn,
            @ApiParam(required = true)
            @PathParam("scheduleId") long scheduleId
    ) throws Exception {

        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        "serviceCode="+serviceCode,
                        "msisdn="+msisdn,
                        "scheduleId="+scheduleId
                ), ',')
        );
        
        UserTransactionAudit audit = UserTransactionAuditHelper.init(msisdn, ActionCode.ENABLE_SCHEDULE, "" + scheduleId);
        audit.setActionItemName(ActionCode.ENABLE_SCHEDULE.getDescription());
        audit.setServiceId(MusicSuiteConstants.SERVICE_MAP.get(serviceCode).getId());
        
        httpServletRequest.setAttribute(MusicSuiteConstants.ATTR_AUDIT, audit);
        
        JsonRequest request = JsonRequestHelper.init(referenceId, msisdn, ActionCode.ENABLE_SCHEDULE);

        httpServletRequest.setAttribute(MusicSuiteConstants.ATTR_EVENT, request);

        ApiResponse<Boolean> response = new ApiResponse<>();
        response.setData(false);

        Service service = MusicSuiteConstants.SERVICE_MAP.get(serviceCode);

        Schedule selected = scheduleMapper.getByProfileMsisdnAndId(msisdn, scheduleId);

        if(selected != null && selected.getServiceId() == service.getId()){

            selected.setEnabled(true);
            
        	String startDate = DateConverter.convertDateToStringWithUpsDateTimeFormat(selected.getStartSchedule());
        	String endDate = DateConverter.convertDateToStringWithUpsDateTimeFormat(selected.getEndSchedule());
        	
        	String startEndDate = 
        		DateConverter.convertDateToStringWithDateFormat(selected.getStartSchedule()) + " - " + 
        				DateConverter.convertDateToStringWithDateFormat(selected.getEndSchedule());
        	
			Collection selectedCollection = collectionMapper.getByProfileMsisdnAndId(
			 		msisdn, selected.getCollection().getId());
			Content selectedContent = contentMapper.getById(selectedCollection.getDownloadedContent().getContentId());
			
			audit.setServicePackageId(selectedCollection.getServicePackageId());
        	
        	String contentId = "" + selectedContent.getId(); 
        	String contentName = selectedContent.getName();
        	
        	audit.setActionItemId("" + scheduleId);
            audit.setActionItemName(startEndDate);            
            audit.setContentId(contentId); 
            audit.setContentName(contentName);
            
            request.params().getServiceParams().put("scheduleId", "" + scheduleId);
            request.params().getServiceParams().put("startDate", startDate);
            request.params().getServiceParams().put("endDate", endDate);
            request.params().getServiceParams().put("contentId", contentId);
            request.params().getServiceParams().put("contentName", contentName);

            logger.info("Enabling schedule: "+selected.toString());

            int updated = scheduleMapper.enableOrDisable(selected);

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
    @Path("/{scheduleId}/disable")
    @ApiOperation("Disabled schedule setting")
    public ApiResponse<Boolean> disableByService(
            @ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.SERVICE_CODE) String serviceCode,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.MSISDN) long msisdn,
            @ApiParam(required = true)
            @PathParam("scheduleId") long scheduleId
    ) throws Exception {

        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        "serviceCode="+serviceCode,
                        "msisdn="+msisdn,
                        "scheduleId="+scheduleId
                ), ',')
        );

        UserTransactionAudit audit = UserTransactionAuditHelper.init(msisdn, ActionCode.DISABLE_SCHEDULE, "" + scheduleId);
        audit.setActionItemName(ActionCode.DISABLE_SCHEDULE.getDescription());
        audit.setServiceId(MusicSuiteConstants.SERVICE_MAP.get(serviceCode).getId());
        
        httpServletRequest.setAttribute(MusicSuiteConstants.ATTR_AUDIT, audit);
        
        JsonRequest request = JsonRequestHelper.init(referenceId, msisdn, ActionCode.DISABLE_SCHEDULE);

        httpServletRequest.setAttribute(MusicSuiteConstants.ATTR_EVENT, request);
        
        
        ApiResponse<Boolean> response = new ApiResponse<>();
        response.setData(false);

        Service service = MusicSuiteConstants.SERVICE_MAP.get(serviceCode);

        Schedule selected = scheduleMapper.getByProfileMsisdnAndId(msisdn, scheduleId);

        if(selected != null && selected.getServiceId() == service.getId()){

            selected.setEnabled(false);
            
        	String startDate = DateConverter.convertDateToStringWithUpsDateTimeFormat(selected.getStartSchedule());
        	String endDate = DateConverter.convertDateToStringWithUpsDateTimeFormat(selected.getEndSchedule());
        	
        	String startEndDate = 
        		DateConverter.convertDateToStringWithDateFormat(selected.getStartSchedule()) + " - " + 
        				DateConverter.convertDateToStringWithDateFormat(selected.getEndSchedule());
        	
			Collection selectedCollection = collectionMapper.getByProfileMsisdnAndId(
			 		msisdn, selected.getCollection().getId());
			Content selectedContent = contentMapper.getById(selectedCollection.getDownloadedContent().getContentId());
			
			audit.setServicePackageId(selectedCollection.getServicePackageId());
        	
        	String contentId = "" + selectedContent.getId(); 
        	String contentName = selectedContent.getName();
        	
        	audit.setActionItemId("" + scheduleId);
            audit.setActionItemName(startEndDate);            
            audit.setContentId(contentId); 
            audit.setContentName(contentName);
            
            request.params().getServiceParams().put("scheduleId", "" + scheduleId);
            request.params().getServiceParams().put("startDate", startDate);
            request.params().getServiceParams().put("endDate", endDate);
            request.params().getServiceParams().put("contentId", contentId);
            request.params().getServiceParams().put("contentName", contentName);

            logger.info("Disabling schedule: {}", selected.toString());

            int updated = scheduleMapper.enableOrDisable(selected);

            response.setData(updated > 0);

        }
        
        UserTransactionAuditHelper.setResult(audit, response);
        JsonRequestHelper.setResult(request, response);

        logger.info("Return from method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                response.toString());

        return response;

    }

    @DELETE
    @Path("/{scheduleId}")
    @ApiOperation("Delete schedule setting")
    public ApiResponse<Boolean> deleteByService(
            @ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.SERVICE_CODE) String serviceCode,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.MSISDN) long msisdn,
            @ApiParam(required = true)
            @PathParam("scheduleId") long scheduleId
    ) throws Exception {

        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        "serviceCode="+serviceCode,
                        "msisdn="+msisdn,
                        "scheduleId="+scheduleId
                ), ',')
        );
        
        
        UserTransactionAudit audit = UserTransactionAuditHelper.init(msisdn, ActionCode.DELETE_SCHEDULE, "" + scheduleId);
        audit.setActionItemName(ActionCode.DELETE_SCHEDULE.getDescription());
        audit.setServiceId(MusicSuiteConstants.SERVICE_MAP.get(serviceCode).getId());
        
        httpServletRequest.setAttribute(MusicSuiteConstants.ATTR_AUDIT, audit);
        
        JsonRequest request = JsonRequestHelper.init(referenceId, msisdn, ActionCode.DELETE_SCHEDULE);

        httpServletRequest.setAttribute(MusicSuiteConstants.ATTR_EVENT, request);
            

        ApiResponse<Boolean> response = new ApiResponse<>();
        response.setData(false);

        Service service = MusicSuiteConstants.SERVICE_MAP.get(serviceCode);

        Schedule selected = scheduleMapper.getByProfileMsisdnAndId(msisdn, scheduleId);

        if(selected != null && selected.getServiceId() == service.getId()){
        	
        	String startDate = DateConverter.convertDateToStringWithUpsDateTimeFormat(selected.getStartSchedule());
        	String endDate = DateConverter.convertDateToStringWithUpsDateTimeFormat(selected.getEndSchedule());
        	
        	String startEndDate = 
        		DateConverter.convertDateToStringWithDateFormat(selected.getStartSchedule()) + " - " + 
        				DateConverter.convertDateToStringWithDateFormat(selected.getEndSchedule());
        	
			Collection selectedCollection = collectionMapper.getByProfileMsisdnAndId(
			 		msisdn, selected.getCollection().getId());
			Content selectedContent = contentMapper.getById(selectedCollection.getDownloadedContent().getContentId());
			
			audit.setServicePackageId(selectedCollection.getServicePackageId());
        	
        	String contentId = "" + selectedContent.getId(); 
        	String contentName = selectedContent.getName();
        	
        	audit.setActionItemId("" + scheduleId);
            audit.setActionItemName(startEndDate);            
            audit.setContentId(contentId); 
            audit.setContentName(contentName);
            
            request.params().getServiceParams().put("scheduleId", "" + scheduleId);
            request.params().getServiceParams().put("startDate", startDate);
            request.params().getServiceParams().put("endDate", endDate);
            request.params().getServiceParams().put("contentId", contentId);
            request.params().getServiceParams().put("contentName", contentName);

            logger.info("Deleting schedule with id: {}", scheduleId);

            int deleted = scheduleMapper.deleteByProfileMsisdnAndId(msisdn, scheduleId);

            response.setData(deleted > 0);

        }
        else {
    		throw new MsisdnDeleteException()
            .set(ApiException.Metadata.ENTITY_NAME, ScheduleResource.class.getSimpleName())
            .set(ApiException.Metadata.MSISDN, msisdn)
            .set(ApiException.Metadata.RELATED_ID, scheduleId);
        }
        
        
        UserTransactionAuditHelper.setResult(audit, response);
        JsonRequestHelper.setResult(request, response);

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
    		logger.info("{} - {} is not valid time range, expect HH:mm:ss and endTime > startTime", startTime, endTime);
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
    		logger.info("{} is not valid time, expect HH:mm:ss", time);
    		isValid = false;
    	}
    	
		return isValid;
	}
	
	


}
