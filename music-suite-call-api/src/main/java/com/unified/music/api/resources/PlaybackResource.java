package com.unified.music.api.resources;

import java.sql.SQLException;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Collections;
import java.util.Date;
import java.util.List;
import java.util.Random;
import java.util.stream.Collectors;

import javax.ws.rs.GET;
import javax.ws.rs.HeaderParam;
import javax.ws.rs.PUT;
import javax.ws.rs.Path;
import javax.ws.rs.PathParam;

import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;

import com.unified.music.api.constants.MusicSuiteConstants;
import com.unified.music.api.constants.ResponseCodeMapper;
import com.unified.music.api.constants.ResponseCodeMapper.ResponseProperties;
import com.unified.music.api.model.ApiResponse;
import com.unified.music.api.model.playback.ApiPlayback;
import com.unified.music.api.model.playback.ApiPlaybackHeader;
import com.unified.music.core.dao.mapper.AdvertisementMapper;
import com.unified.music.core.dao.mapper.ContentMapper;
import com.unified.music.core.dao.mapper.SystemParameterMapper;
import com.unified.music.entities.Activatable;
import com.unified.music.entities.advertisement.Advertisement;
import com.unified.music.entities.callerblacklist.CallerBlacklist;
import com.unified.music.entities.callerlist.CallerList;
import com.unified.music.entities.callhistory.CallHistory;
import com.unified.music.entities.collection.Collection;
import com.unified.music.entities.collection.CollectionForPlayback;
import com.unified.music.entities.content.Content;
import com.unified.music.entities.downloadedcontent.DownloadedContent;
import com.unified.music.entities.greeting.Greeting;
import com.unified.music.entities.playlist.Playlist;
import com.unified.music.entities.profileextension.ProfileExtension;
import com.unified.music.entities.recursiveschedule.RecursiveSchedule;
import com.unified.music.entities.schedule.Schedule;
import com.unified.music.entities.service.Service;
import com.unified.music.entities.servicefeatureblacklist.ServiceFeatureBlacklist;
import com.unified.music.entities.servicepackage.ServicePackageExtension;
import com.unified.music.entities.systemparameter.SystemParameter;
import com.unified.music.profile.dao.mapper.CallHistoryMapper;
import com.unified.music.profile.dao.mapper.CallerBlacklistMapper;
import com.unified.music.profile.dao.mapper.CallerListMapper;
import com.unified.music.profile.dao.mapper.CollectionMapper;
import com.unified.music.profile.dao.mapper.GlobalScheduleMapper;
import com.unified.music.profile.dao.mapper.GreetingMapper;
import com.unified.music.profile.dao.mapper.ProfileExtensionMapper;
import com.unified.music.profile.dao.mapper.RecursiveScheduleMapper;
import com.unified.music.profile.dao.mapper.ScheduleMapper;
import com.unified.music.profile.dao.mapper.ServiceFeatureBlacklistMapper;
import com.unified.music.profile.dao.mapper.ServicePackageMapper;

import io.swagger.annotations.Api;
import io.swagger.annotations.ApiParam;

@Component
@Path("service/{"+MusicSuiteConstants.SERVICE_CODE+"}/profile/{"+MusicSuiteConstants.MSISDN+"}/playback")
@Api(value = "Playback Services", produces = MediaType.APPLICATION_JSON_VALUE)
public class PlaybackResource {
    
    @Autowired private ProfileExtensionMapper profileExtensionMapper;
    @Autowired private ContentMapper contentMapper;    
    @Autowired private CallerBlacklistMapper callerBlacklistMapper;
    @Autowired private CollectionMapper collectionMapper;
    @Autowired private ServicePackageMapper servicePackageMapper;
    @Autowired private CallerListMapper callerListMapper;
    @Autowired private ScheduleMapper scheduleMapper;
    @Autowired private RecursiveScheduleMapper recursiveScheduleMapper;
    @Autowired private AdvertisementMapper advertisementMapper;
    @Autowired private GreetingMapper greetingMapper;
    @Autowired private SystemParameterMapper systemParameterMapper;
    @Autowired private CallHistoryMapper callHistoryMapper;
    @Autowired private ServiceFeatureBlacklistMapper serviceFeatureBlacklistMapper;
    @Autowired private GlobalScheduleMapper globalScheduleMapper;

    private Logger logger = LoggerFactory.getLogger(this.getClass());
    
    private Random random = new Random();

    private boolean isCollectionValidForPlayback(Collection collection, Date today){

        if(!collection.isEnabled()){
            return false;
        }
        else {

            if(collection.getDownloadedContent() != null){

                DownloadedContent downloadedContent = collection.getDownloadedContent();

                if(downloadedContent.getActivationStatus() != Activatable.ActivationStatus.ACTIVE){
                    return false;
                }
                else {
                	// deactivation date in content refer to off-shelf date, 
                	// user who downloaded the content shall be able to continue playing the content
                	return (downloadedContent.getExpiryDate().after(today));                
                }

            }
            else if(collection.getRecordedContent() != null){
                //NOTE:
                // checking on approval status or service should not be done here
                // if service of recorded content got changed need to delete and reinsert to collection
                // when create recorded content, should only insert to collection after collection got approved
                return true;
            }
            else {
                //data error
                return false;
            }

        }

    }

    private Collection selectCollectionForPlaybackFromList(List<Collection> collectionList, Date today, int currentPosition, boolean isShuffle){

        //filter only enabled collection
        collectionList = collectionList.stream().filter(c -> isCollectionValidForPlayback(c, today)).collect(Collectors.toList());

        int collectionSize = collectionList.size();

        //TODO FIX: hit exception upon empty / expired collection that should be treated as normal condition
        if(isShuffle){
            currentPosition = this.random.nextInt(collectionSize);
        }
        else {

            if(currentPosition >= collectionSize){
                currentPosition = currentPosition % collectionSize;
            }

        }

        return collectionList.get(currentPosition);
    }

    private Collection selectFromCollectionAndPlaylist(Collection collection, Playlist playlist, Date today){

        if(collection != null && this.isCollectionValidForPlayback(collection, today)){
            return collection;
        }
        else {

            if(playlist != null && playlist.isEnabled()){

                int playlistCurrentPosition = playlist.getCurrentPosition();
                boolean isPlaylistShuffle = playlist.isShuffle();

                return this.selectCollectionForPlaybackFromList(playlist.getCollectionList(), today, playlistCurrentPosition, isPlaylistShuffle);

            }
            else {

                return null;
            }

        }

    }



    @GET
    @Path("/caller/{callerMsisdn}/start")
    public ApiResponse<ApiPlayback> startPlaybackForCaller(
            @ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.SERVICE_CODE) String serviceCode,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.MSISDN) long msisdn,
            @ApiParam(required = true)
            @PathParam("callerMsisdn") long callerMsisdn
            ) throws Exception {
    	
    	// check blacklist:
    	// 	 - global caller blacklist 
    	//   - caller blacklisted by B-party
    	// check for global schedule setting
    	//   - Prayer RBT
    	//		- not allowed copy
    	// check available subscriber profile + collection with NULL package (ala-carte download)
    	//   - both not found: END     	
    	// check user setting with valid content available:    	
    	//   - caller list  with schedule with greeting
    	//   - caller group with schedule
    	//   - recursive schedule
    	//   - schedule with time
    	// 	 - greeting as default 
    	//   - default song / default play mode (sequential, random)
    	//
    	// IF playback available, and not greeting
    	//   - check if advertisement available
    	

        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        "serviceCode="+serviceCode,
                        "msisdn="+msisdn,
                        "callerMsisdn="+callerMsisdn
                ), ',')
        );

        boolean continueProcessing = true;
        ApiResponse<ApiPlayback> response = new ApiResponse<>();        

        Service service = MusicSuiteConstants.SERVICE_MAP.get(serviceCode);

        Date today = new Date();

        Calendar calendar = Calendar.getInstance();
        calendar.setTime(today);

        ApiPlayback apiPlayback = new ApiPlayback();
        apiPlayback.setCallerMsisdn(callerMsisdn);
        apiPlayback.setCalleeMsisdn(msisdn);
        apiPlayback.setRepeatLimit(service.getRepeatLimit());
        
        apiPlayback.setFileName(service.getNetworkDefaultFile()); // Default as last resort
        
        
        // Caller blacklist globally
        boolean isGlobalBlacklist = 
        		(this.serviceFeatureBlacklistMapper.getBlacklistCountByMsisdnServiceIdAndFeatureId(callerMsisdn, service.getId(), ServiceFeatureBlacklist.FEATURE_LISTEN_PLAYBACK) > 0);
        if(isGlobalBlacklist){
        	logger.info("Caller found in service_feature_blacklist");
        	logger.info("Set to play network default: {}", service.getNetworkDefaultFile());
        	
        	ResponseProperties playbackCallerBlacklisted = ResponseCodeMapper
        			.retrieveResponsePropertiesByName(ResponseCodeMapper.PLAYBACK_STATUS_CALLER_BLACKLISTED);
        	response.setCode(playbackCallerBlacklisted.getCode());
        	response.setStatus(playbackCallerBlacklisted.getMsg());
        	        	
        	apiPlayback.setFileName(service.getNetworkDefaultFile());
        	continueProcessing = false;	
        }
        
        
        // Caller blacklist (by B-party) checking        
        List<CallerBlacklist> callerBlacklist = 
        		this.callerBlacklistMapper.getByProfileMsisdnCallerMsisdnServiceIdAndEnabled(msisdn, callerMsisdn, service.getId());
        
        if(callerBlacklist != null && !callerBlacklist.isEmpty()){
        	logger.info("Caller found in caller_blacklist: {}", callerBlacklist.get(0));
        	logger.info("Set to play network default: {}", service.getNetworkDefaultFile());
        	
        	ResponseProperties playbackCallerBlacklisted = ResponseCodeMapper
        			.retrieveResponsePropertiesByName(ResponseCodeMapper.PLAYBACK_STATUS_CALLER_BLACKLISTED);
        	response.setCode(playbackCallerBlacklisted.getCode());
        	response.setStatus(playbackCallerBlacklisted.getMsg());
        	        	
        	apiPlayback.setFileName(service.getNetworkDefaultFile());
        	continueProcessing = false;
        }
        
        // Global Schedule Checking (Prayer RBT)
        // this is before collection checking as the decoy content in collection might not be counted as active in future
        List<Long> contentIdList = this.globalScheduleMapper.getActiveOnlyGlobalScheduleContent(msisdn);
        if(contentIdList != null && !contentIdList.isEmpty()){
        	logger.info("Global Schedule found with contentIdList: {}", contentIdList);
        	
        	for (Long contentId : contentIdList) {
        		Content content = this.contentMapper.getApprovedOnlyById(contentId);
            			
	        	if(content != null 
	        			&& content.getContentPlaybackList() != null 
	        			&& content.getContentPlaybackList().get(0) != null 
	        			&& content.getContentPlaybackList().get(0).getFile() != null){
	        		String file = content.getContentPlaybackList().get(0).getFile();
	        		logger.info("Set to play global schedule content, contentId: {}, content file: {}", content.getId(), file);
					
	        		// DO NOT set content ID as this content are not allowed to be copy
		            apiPlayback.setFileName(file);		            
		            
		            continueProcessing = false;
		            break;
	        	}				
			}
        }
        
        
        // Collection checking
        ProfileExtension profileExtension = this.profileExtensionMapper.getByProfileMsisdnAndServiceId(msisdn, service.getId());
        List<CollectionForPlayback> collections = Collections.emptyList();
        CollectionForPlayback selectedCollection = null;
        List<Greeting> greetingList = this.greetingMapper.getActiveOnlyByProfileMsisdnServiceId(msisdn, service.getId());
        
        
        // check user's collection if emtpy
        if(continueProcessing){
        	
        	SystemParameter globalScheduleVisible = 
        			this.systemParameterMapper.getByNameWithCache("GLOBAL_SCHEDULE_CONTENT_VISIBLE");
        	boolean excludeGlobalSchedule = true;
        	if(globalScheduleVisible != null && "true".equalsIgnoreCase(globalScheduleVisible.getValue())){
        		excludeGlobalSchedule = false;
        	}
        	        	
        	if(profileExtension != null){
        		logger.debug("Profile extension found: {}", profileExtension);
        		
        		if(!profileExtension.isUserToggleStatusEnabled()) {
        			logger.info("Disabled Account, exclude all content(s)");
        			collections = Collections.emptyList();        			
        			greetingList = Collections.emptyList();
        		}else{
        			collections = this.collectionMapper.getActiveCollectionOnlyByProfileMsisdnAndServiceId(
            				msisdn, service.getId(), excludeGlobalSchedule);            		
            		
            		if(!profileExtension.isEnabled() ) {
            			logger.info("Suspended Account, exclude content link to this ProfileExtension.");
            			collections = collections.stream()
            					.filter(c -> c.getServicePackageId() != profileExtension.getServicePackageId())
            					.collect(Collectors.toList());
            			
            			greetingList = Collections.emptyList();
            		}
        		}    		
        		
        	}else{
        		// usually shall get empty collection
        		collections = this.collectionMapper.getActiveCollectionOnlyByProfileMsisdnServiceIdAndServicePackageId(
        				msisdn, service.getId(), -1, excludeGlobalSchedule);  // -1, so it wont retrieve collection linked to inactive profile
        	}
        	
        	logger.info("User's collection size: {}, greeting size: {}", collections.size(), greetingList.size());
        	
        	if(collections.isEmpty() && greetingList.isEmpty()){
        		logger.info("User have empty collection, and has no greeting.");
        		
        		if(profileExtension != null && (!profileExtension.isEnabled() || !profileExtension.isUserToggleStatusEnabled())){
        			logger.info("Suspended / Disabled user with empty collection. Play network default.");
        			
        			ResponseProperties playBackNotActive = ResponseCodeMapper
        					.retrieveResponsePropertiesByName(ResponseCodeMapper.PLAYBACK_STATUS_NOT_ACTIVE_SUB);
        			response.setCode(playBackNotActive.getCode());
                	response.setStatus(playBackNotActive.getMsg());
        			
        			apiPlayback.setFileName(service.getNetworkDefaultFile());
        		}else if(profileExtension != null && profileExtension.isEnabled() && profileExtension.isUserToggleStatusEnabled()){
        			ResponseProperties playbackEmptyCollection = ResponseCodeMapper
        					.retrieveResponsePropertiesByName(ResponseCodeMapper.PLAYBACK_STATUS_EMPTY_COLLECTION);
        			response.setCode(playbackEmptyCollection.getCode());
                	response.setStatus(playbackEmptyCollection.getMsg());
        			
        			// support multiple song for empty album default
        			ServicePackageExtension emptyCollectionDefaultAlbum = this.servicePackageMapper.getServicePackageExtensionByServicePackageIdAndProperty(
            				profileExtension.getServicePackageId(), "sub.empty.collection.default.album");
        			
        			logger.info("sub.empty.collection.default.album = {}", emptyCollectionDefaultAlbum);
        			boolean hasDefaultAlbumContent = false;
        			
        			if(emptyCollectionDefaultAlbum != null && emptyCollectionDefaultAlbum.getValue1() != null 
            				&& !emptyCollectionDefaultAlbum.getValue1().isEmpty()){
        				
        				long albumId = Long.parseLong( emptyCollectionDefaultAlbum.getValue1() );        				
        				
        				List<Content> contentList = this.contentMapper.getByAlbumIdForPlayback(
        						true, 		// publishedContentOnly
        						albumId, 
        						9999, 		// limit
        						0); 		// offset
        				
        				logger.info("Empty collection default album contents: {}", contentList);
        				
        				if(contentList != null && !contentList.isEmpty()){
        					Content content = contentList.get(random.nextInt(contentList.size()));
        					
        					logger.info("Set to play empty collection default from album : {}, contentId: {}", albumId, content.getId());
        					
        					apiPlayback.setContentId(content.getId());
                            apiPlayback.setFileName(content.getContentPlaybackList().get(0).getFile());
                            
                            hasDefaultAlbumContent = true;
        				}
        			}

        			if(!hasDefaultAlbumContent){
        				ServicePackageExtension emptyCollectionDefault = this.servicePackageMapper.getServicePackageExtensionByServicePackageIdAndProperty(
                				profileExtension.getServicePackageId(), "sub.empty.collection.default");
            			
            			if(emptyCollectionDefault != null && emptyCollectionDefault.getValue1() != null 
                				&& !emptyCollectionDefault.getValue1().isEmpty()){
                			logger.info("Set to play empty collection default: {}", emptyCollectionDefault.getValue1());
                			
                			apiPlayback.setFileName(emptyCollectionDefault.getValue1());
                		}else{
                			logger.info("Failed to load `sub.empty.collection.default`. Set to play network default: {}", service.getNetworkDefaultFile());
                			
                			apiPlayback.setFileName(service.getNetworkDefaultFile());
                		}
        			}        			
        			
        		}else{
        			logger.info("Set to play network default: {}", service.getNetworkDefaultFile());
        			
        			ResponseProperties playBackNotActive = ResponseCodeMapper
        					.retrieveResponsePropertiesByName(ResponseCodeMapper.PLAYBACK_STATUS_NOT_ACTIVE_SUB);
        			response.setCode(playBackNotActive.getCode());
                	response.setStatus(playBackNotActive.getMsg());
        			
        			apiPlayback.setFileName(service.getNetworkDefaultFile());
        		}     		
        		
            	continueProcessing = false;
        	}
        }
        
        
        boolean isGreetingSet = false;
        
        // Check caller list + Caller Group
        if(continueProcessing){
        	List<CallerList> callerList = this.callerListMapper.getActiveOnlyByProfileMsisdnCallerMsisdnAndServiceId(
        			msisdn, callerMsisdn, service.getId());
        	
        	if(callerList == null  || callerList.isEmpty()){
        		// attempt to retrieve caller group
        		callerList = this.callerListMapper.getCallerGroupActiveOnlyByProfileMsisdnCallerMsisdnAndServiceId(
            			msisdn, callerMsisdn, service.getId());
        		
        		if(callerList != null && !callerList.isEmpty()){
        			logger.debug("Caller Group setting found: {}", callerList);
        		}        		
        	}else{
        		logger.debug("Caller List setting found: {}", callerList);
        	}
        	
        	if(callerList != null && !callerList.isEmpty()){        		
        		
        		if(!isGreetingSet && callerList.get(0).isGreetingEnabled()){
        			if(greetingList != null && !greetingList.isEmpty()){
        				isGreetingSet = this.assignGreeting(apiPlayback, greetingList, callerList.get(0).getGreetingId());
        				logger.info("Is greeting set?: {}", isGreetingSet);
        				
        				continueProcessing = !isGreetingSet;
        			}
        		}else{
        			long collectionId = callerList.get(0).getCollectionId();
            		
            		logger.info("Caller Group / Caller List setting found. Attempt to assign playback.");
            		
            		selectedCollection = this.collectionLookup(collections, collectionId);
            		
            		continueProcessing = this.assignPlayback(apiPlayback, selectedCollection);    
        		}      		   		
        	}
        }
        
        // Recursive Schedule
        if(continueProcessing){
        	List<RecursiveSchedule> scheduleList = this.recursiveScheduleMapper
        			.getActiveOnlyByProfileMsisdnAndServiceId(msisdn, service.getId());
        	
        	if(scheduleList != null && !scheduleList.isEmpty()){
        		if(!isGreetingSet && scheduleList.get(0).isGreetingEnabled()){
        			
        			if(!greetingList.isEmpty()){
        				isGreetingSet = this.assignGreeting(apiPlayback, greetingList, scheduleList.get(0).getGreetingId());
        				
        				logger.info("Is greeting set?: {}", isGreetingSet);
        				
        				continueProcessing = !isGreetingSet;
        			}
        		}else{
        			long collectionId = scheduleList.get(0).getCollectionId();
            		
            		logger.info("Recursive Schedule setting found. Attempt to assign playback.");
            		
            		selectedCollection = this.collectionLookup(collections, collectionId);
            		
            		continueProcessing = this.assignPlayback(apiPlayback, selectedCollection);    
        		}      		   		
        	}
        }
        
        // Schedule
        if(continueProcessing){
        	List<Schedule> scheduleList = this.scheduleMapper.getActiveOnlyByProfileMsisdnAndServiceId(msisdn, service.getId());
        	
        	if(scheduleList != null && !scheduleList.isEmpty()){
        		if(!isGreetingSet && scheduleList.get(0).isGreetingEnabled()){
        			
        			if(greetingList != null && !greetingList.isEmpty()){
        				isGreetingSet = this.assignGreeting(apiPlayback, greetingList, scheduleList.get(0).getGreetingId());
        				
        				logger.info("Is greeting set?: {}", isGreetingSet);
        				
        				continueProcessing = !isGreetingSet;
        			}
        		}else{
        			long collectionId = scheduleList.get(0).getCollectionId();
            		
            		logger.info("Schedule setting found. Attempt to assign playback.");
            		
            		selectedCollection = this.collectionLookup(collections, collectionId);
            		
            		continueProcessing = this.assignPlayback(apiPlayback, selectedCollection);    
        		}      		   		
        	}
        }
        
        // TODO
        // - prefix RBT

        // user default to Greeting
        if(continueProcessing){
        	if(profileExtension != null && profileExtension.isGreetingAsDefault() && greetingList != null){
        		logger.info("Greeting was set as default");
        		
        		isGreetingSet = this.assignGreeting(apiPlayback, greetingList, profileExtension.getDefaultGreetingId());
				
				logger.info("Is greeting set?: {}", isGreetingSet);
				
				continueProcessing = !isGreetingSet;
        	}
        }
        
        // user playmode
        if(continueProcessing){
        	if(collections.isEmpty() && !greetingList.isEmpty()){
        		logger.info("User only have greeting content, Attempt to assign random greeting as playback.");
        		
        		Long greetingPicked = null;
				if(greetingList.size() == 1){
					greetingPicked = greetingList.get( 0 ).getId();
    			}else{
    				greetingPicked = greetingList.get( random.nextInt( greetingList.size() ) ).getId();
    			}
				
				isGreetingSet = this.assignGreeting(apiPlayback, greetingList, greetingPicked);
				
				logger.info("Is greeting set?: {}", isGreetingSet);
				
				continueProcessing = !isGreetingSet;        		
        	}
        }
        	
        // user playmode
        if(continueProcessing){
        	long collectionId = 0;
        	if(profileExtension == null){
        		// random from collection (usually is ala-carte content)
        		collectionId = collections.get( random.nextInt( collections.size() ) ).getId();
        	}else{
        		
        		if(profileExtension.getDefaultCollection() != null){
        			logger.info("Default collection setting found. Attempt to assign playback.");
        			collectionId = profileExtension.getDefaultCollection().getId(); // TODO can further optimise

                	selectedCollection = this.collectionLookup(collections, collectionId);
                	continueProcessing = (selectedCollection == null);
                	
                	if(continueProcessing){
                		logger.warn("Default collection found is invalid, proceed to random/sequential: {}", collectionId);
                	}
        		}
        		
        		if(continueProcessing){

            		if(profileExtension.isGlobalShuffle()){
            			logger.info("Random playback setting found. Attempt to assign playback.");
            			if(collections.size() == 1){
            				collectionId = collections.get( 0 ).getId();
            			}else{
            				collectionId = collections.get( random.nextInt( collections.size() ) ).getId();
            			}
            			
            		}else{
            			logger.info("Sequential playback setting found. Attempt to assign playback.");
            			// sequential
            			int nextPost = ((profileExtension.getGlobalCurrentPosition() + 1) % collections.size());
            			collectionId = collections.get( nextPost ).getId();
            			
            			// counter increment
            			// TODO increment at master, read at slave
            			int counterUpdated = this.profileExtensionMapper.updateGlobalCurrentPosition(msisdn, service.getId(), nextPost);
            			logger.info("Sequential counter updated to: {}, success: {}", nextPost, (counterUpdated > 0));
            		}
        		}
        		        		  
        	}   
        	
        	selectedCollection = this.collectionLookup(collections, collectionId);        		
    		continueProcessing = this.assignPlayback(apiPlayback, selectedCollection);
        }
        
        // prepare advertisement
        // only downloaded content is allowed
        Advertisement randomAds = null;
        if(profileExtension != null && profileExtension.isAdvertisementAllowed() 
        		&& selectedCollection != null 
        		&& (selectedCollection.getContentId() != null && selectedCollection.getContentId() > 0)
        		&& !isGreetingSet){
        	int validCount = this.advertisementMapper.countAllValid();
        	
        	if(validCount <= 0){
        		logger.info("No advertisement to append.");
        	}else{
        		
        		if(validCount == 1){
        			randomAds = this.advertisementMapper.getRandomValidAds( 0 );
        		}else{
        			randomAds = this.advertisementMapper.getRandomValidAds( random.nextInt(validCount -1));
        		}
        		
        		if(randomAds != null){
        			logger.info("Advertisement matched, append to playback: {}", randomAds);
        			
        			ApiPlaybackHeader advertisement = new ApiPlaybackHeader();
                    advertisement.setFileName(randomAds.getFile());
                    apiPlayback.setAdvertisement(advertisement);
        		}
        	}        	
        }
        
        // Insert call history
        boolean logHistory = true;
        SystemParameter systemParaApiCallHistoryLogging = this.systemParameterMapper.getByNameWithCache("API_CALL_HISTORY_LOGGING");
        if(systemParaApiCallHistoryLogging != null && "false".equalsIgnoreCase( systemParaApiCallHistoryLogging.getValue() )){
        	logHistory = false;
        }
        if(logHistory){
        	insertCallHistory(referenceId, msisdn, callerMsisdn, service, today, selectedCollection, randomAds, response.getCode());
        }
		
        
        response.setData(apiPlayback);

        logger.info("Return from method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(), response);

        return response;

    }

	private void insertCallHistory(String referenceId, long msisdn, long callerMsisdn, Service service, Date today,
			CollectionForPlayback selectedCollection, Advertisement randomAds, int resultCode) {
		CallHistory callHistory = new CallHistory();
		callHistory.setReferenceId(referenceId);
		callHistory.setCalleeMsisdn(msisdn);
		callHistory.setCallerMsisdn(callerMsisdn);
		callHistory.setServiceId(service.getId());
		callHistory.setResultCode(resultCode);
		
		if(randomAds != null){
		    callHistory.setAdvertisementId(randomAds.getId());
		}
		
		if(selectedCollection != null){
			Collection c = new Collection();
			c.setId(selectedCollection.getId());
			callHistory.setCollection(c);
			callHistory.setStartPlayDatetime(today);
		}else{
			Collection c = new Collection();
			c.setId(-1L);
			callHistory.setCollection(c);
			callHistory.setStartPlayDatetime(today);
		}
				
		try {
		    callHistoryMapper.insert(callHistory);
		} catch(Exception e){
			logger.warn("Failed to insert call_history: {}", callHistory, e);
		}
	}

    private boolean assignGreeting(ApiPlayback apiPlayback, List<Greeting> greetingList, long greetingId) {
    	boolean assignSuccess = false;
    	
    	if(greetingList != null && !greetingList.isEmpty()){
    		
    		if(greetingId == 1){
    			// random greeting
    			
    			Greeting greeting = greetingList.get(random.nextInt(greetingList.size()));
    			
    			logger.info("Greeting ID is 1, assign random greeting: {}", greeting.getFile());
    			
    			ApiPlaybackHeader greetingPlayback = new ApiPlaybackHeader();
	    		greetingPlayback.setFileName(greeting.getFile());
	    		greetingPlayback.setRepeatLimit(10); 
	    		
	    		apiPlayback.setGreeting(greetingPlayback);
	    		
	    		assignSuccess = true;
    		}else{
    			for (Greeting greeting : greetingList) {
					if(greeting.getId().longValue() == greetingId){
						logger.info("Assign greeting: {}", greeting.getFile());
						
						ApiPlaybackHeader greetingPlayback = new ApiPlaybackHeader();
			    		greetingPlayback.setFileName(greeting.getFile());
			    		greetingPlayback.setRepeatLimit(10); 
			    		
			    		apiPlayback.setGreeting(greetingPlayback);
			    		
			    		assignSuccess = true;
			    		break;
					}
				}
    		}   		
    	}else{
    		logger.warn("GreetingList is empty, skip setting greeting.");
    		
    		assignSuccess = false;
    	}
    	
    	return assignSuccess;		
	}

	private boolean assignPlayback(ApiPlayback apiPlayback, CollectionForPlayback selectedCollection) throws SQLException {
    	boolean continueProcessing = true;
    	
    	if(selectedCollection != null){
    		long contentId = selectedCollection.getContentId();
    		
			logger.info("Matched collection found: collecntionId: {}, contentId: {}", 
					selectedCollection.getId(), contentId);
			        			
			if(selectedCollection.getContentId() != null && selectedCollection.getContentId() > 0){				
								
				Content content = this.contentMapper.getApprovedOnlyById(contentId);
				
				logger.info("Content loaded: Id = {}", contentId);
				
                if(!content.getContentPlaybackList().isEmpty()){                        	
                	apiPlayback.setContentId(content.getId());
                    apiPlayback.setFileName(content.getContentPlaybackList().get(0).getFile());
                    
                    logger.info("File to play: {}", apiPlayback.getFileName());
                    
                    continueProcessing = false;
                }else if(!content.getContentStreamList().isEmpty()){
                    apiPlayback.setUrl(content.getContentStreamList().get(0).getUrl());
                    
                    logger.info("Stream to play: {}", apiPlayback.getUrl());
                    
                    continueProcessing = false;
                }
			}else if(selectedCollection.getRecordedFile() != null && !selectedCollection.getRecordedFile().isEmpty()){
				apiPlayback.setFileName(selectedCollection.getRecordedFile());
				
				logger.info("File to play: {}", apiPlayback.getFileName());
				
				continueProcessing = false;
			}else{
				// something wrong here
				logger.warn("The given collection Id does not have valid content, proceed to next step.");
				
				continueProcessing = true;
			}        			
		}
    	
    	return continueProcessing;
	}


	private CollectionForPlayback collectionLookup(List<CollectionForPlayback> collections, long collectionId) {
		CollectionForPlayback found = null;
    	for (CollectionForPlayback collection : collections) {
			if(collection.getId() == collectionId){
				found = collection;
				break;
			}
		}
    	
    	return found;
	}

	@PUT
    @Path("/caller/{callerMsisdn}/stop")
    public ApiResponse<Boolean> stopPlaybackForCaller(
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

        ApiResponse<Boolean> response = new ApiResponse<>();
        response.setData(true);
        
        boolean logHistory = true;
        SystemParameter systemParaApiCallHistoryLogging = this.systemParameterMapper.getByNameWithCache("API_CALL_HISTORY_LOGGING");
        if(systemParaApiCallHistoryLogging != null && "false".equalsIgnoreCase( systemParaApiCallHistoryLogging.getValue() )){
        	logHistory = false;
        }
        if(logHistory){
        	Service service = MusicSuiteConstants.SERVICE_MAP.get(serviceCode);

            Date today = new Date();

            Calendar calendar = Calendar.getInstance();
            calendar.setTime(today);

            CallHistory callHistory = callHistoryMapper.getLatestByReferenceId(referenceId);

            if(callHistory != null && callHistory.getCallerMsisdn() == callerMsisdn
                    && callHistory.getCalleeMsisdn() == msisdn
                    && callHistory.getServiceId() == service.getId()){

                callHistory.setEndPlayDatetime(today);

                try {
                    callHistoryMapper.update(callHistory);
                } catch(Exception e){
                	logger.warn("Failed to update call history", e);
                }

            }
        }

        

        logger.info("Return from method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(), response);

        return response;
    }

    

    @PUT
    @Path("/callee/{calleeMsisdn}/reverse/stop")
    public ApiResponse<Boolean> stopPlaybackReverseForCallee(
            @ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.SERVICE_CODE) String serviceCode,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.MSISDN) long msisdn,
            @ApiParam(required = true)
            @PathParam("calleeMsisdn") long calleeMsisdn
    ) throws Exception {

        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        "serviceCode="+serviceCode,
                        "msisdn="+msisdn,
                        "calleeMsisdn="+calleeMsisdn
                ), ',')
        );

        ApiResponse<Boolean> response = new ApiResponse<>();
        response.setData(true);

        Service service = MusicSuiteConstants.SERVICE_MAP.get(serviceCode);

        Date today = new Date();

        Calendar calendar = Calendar.getInstance();
        calendar.setTime(today);

        int thisDayOfWeek = calendar.get(Calendar.DAY_OF_WEEK);
        int thisHour = calendar.get(Calendar.HOUR_OF_DAY);
        int thisMinute = calendar.get(Calendar.MINUTE);

        CallHistory callHistory = callHistoryMapper.getLatestByCalleeMsisdnAndServiceId(calleeMsisdn, service.getId());

        if(callHistory != null && callHistory.getCallerMsisdn() == msisdn
                && callHistory.getCalleeMsisdn() == calleeMsisdn
                && callHistory.getServiceId() == service.getId()){

            callHistory.setEndPlayDatetime(today);

            try {
                callHistoryMapper.update(callHistory);
            } catch(Exception e){
            	logger.warn("Failed to update call history", e);
            }

        }

        logger.info("Return from method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(), response);

        return response;

    }
}
