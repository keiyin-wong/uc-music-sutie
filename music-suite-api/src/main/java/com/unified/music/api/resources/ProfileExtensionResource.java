package com.unified.music.api.resources;

import java.sql.SQLException;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.*;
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
import javax.ws.rs.core.Response;

import at.favre.lib.crypto.bcrypt.BCrypt;
import com.unified.music.entities.artist.Artist;
import com.unified.music.entities.recordedcontent.RecordedContentService;
import org.apache.commons.lang3.RandomStringUtils;
import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;

import com.unified.music.api.beanparam.profile.ProfileBeanParam;
import com.unified.music.api.beanparam.profileextension.ProfileExtensionBeanParam;
import com.unified.music.api.constants.MusicSuiteConstants;
import com.unified.music.api.constants.ResponseCodeMapper;
import com.unified.music.api.exception.ApiException;
import com.unified.music.api.exception.fail.IdDisabledException;
import com.unified.music.api.exception.fail.IdNotExistedException;
import com.unified.music.api.exception.fail.MsisdnDeleteException;
import com.unified.music.api.exception.fail.UnrelatedServiceException;
import com.unified.music.api.exception.fail.greeting.GreetingNotExistedException;
import com.unified.music.api.exception.fail.profile.ProfileAlreadyExistedException;
import com.unified.music.api.exception.fail.profile.ProfileNotFoundException;
import com.unified.music.api.model.ApiResponse;
import com.unified.music.api.model.ApiResponseStatus;
import com.unified.music.api.responsebuilder.collection.CollectionResponseBuilder;
import com.unified.music.api.responsebuilder.keymap.KeymapResponseBuilder;
import com.unified.music.api.responsebuilder.playlist.PlaylistResponseBuilder;
import com.unified.music.api.services.CommonServices;
import com.unified.music.api.services.ProfileServices;
import com.unified.music.api.services.UpsServices;
import com.unified.music.api.utils.DownloadedContentBuilder;
import com.unified.music.api.utils.helper.JsonRequestHelper;
import com.unified.music.api.utils.helper.UpsMappingHelper;
import com.unified.music.api.utils.helper.UserTransactionAuditHelper;
import com.unified.music.api.validator.MsisdnValidator;
import com.unified.music.core.dao.mapper.ChannelMapper;
import com.unified.music.core.dao.mapper.ContentAlbumMapper;
import com.unified.music.core.dao.mapper.ContentMapper;
import com.unified.music.core.dao.mapper.ContentServiceMapper;
import com.unified.music.entities.ActionCode;
import com.unified.music.entities.Activatable.ActivationStatus;
import com.unified.music.entities.Approvable.ApprovalStatus;
import com.unified.music.entities.Translation;
import com.unified.music.entities.channel.Channel;
import com.unified.music.entities.collection.Collection;
import com.unified.music.entities.content.Content;
import com.unified.music.entities.content.ContentAlbum;
import com.unified.music.entities.content.ContentService;
import com.unified.music.entities.downloadedbundle.DownloadedBundle;
import com.unified.music.entities.downloadedcontent.DownloadedContent;
import com.unified.music.entities.greeting.Greeting;
import com.unified.music.entities.keymap.Keymap;
import com.unified.music.entities.playlist.Playlist;
import com.unified.music.entities.profile.Profile;
import com.unified.music.entities.profileextension.ProfileExtension;
import com.unified.music.entities.recordedcontent.RecordedContent;
import com.unified.music.entities.recursiveschedule.RecursiveSchedule;
import com.unified.music.entities.service.Service;
import com.unified.music.entities.servicepackage.ServicePackage;
import com.unified.music.entities.servicepackage.ServicePackageExtension;
import com.unified.music.entities.usertransactionaudit.UserTransactionAudit;
import com.unified.music.profile.dao.mapper.CallerBlacklistMapper;
import com.unified.music.profile.dao.mapper.CallerGroupMapper;
import com.unified.music.profile.dao.mapper.CallerListMapper;
import com.unified.music.profile.dao.mapper.CollectionMapper;
import com.unified.music.profile.dao.mapper.DownloadedBundleMapper;
import com.unified.music.profile.dao.mapper.DownloadedContentMapper;
import com.unified.music.profile.dao.mapper.DownloadedContentRenewalMapper;
import com.unified.music.profile.dao.mapper.GreetingMapper;
import com.unified.music.profile.dao.mapper.KeymapMapper;
import com.unified.music.profile.dao.mapper.KeymapPartMapper;
import com.unified.music.profile.dao.mapper.PlaylistItemMapper;
import com.unified.music.profile.dao.mapper.PlaylistMapper;
import com.unified.music.profile.dao.mapper.PrefixMapper;
import com.unified.music.profile.dao.mapper.ProfileExtensionMapper;
import com.unified.music.profile.dao.mapper.RecursiveScheduleMapper;
import com.unified.music.profile.dao.mapper.RecursiveSchedulePartMapper;
import com.unified.music.profile.dao.mapper.ScheduleMapper;
import com.unified.music.profile.dao.mapper.ServicePackageMapper;
import com.unified.ups.common.jms.model.JsonRequest;
import com.unified.ups.rest.spec.model.TerminateRequest;
import com.unified.ups.rest.spec.model.TerminateResponse;

import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;

@Component
@Path("service/{"+MusicSuiteConstants.SERVICE_CODE+"}/profile")
@Api(value = "Profile Extension Services", produces = MediaType.APPLICATION_JSON_VALUE)
public class ProfileExtensionResource {
	
	@Autowired HttpServletRequest httpServletRequest;
	
	@Autowired
	CommonServices commonServices;
	
	@Autowired
	UpsServices upsServices;

    @Autowired
    CollectionResponseBuilder collectionResponseBuilder;

    @Autowired
    KeymapResponseBuilder keymapResponseBuilder;

    @Autowired
    PlaylistResponseBuilder playlistResponseBuilder;

    @Autowired
    CollectionMapper collectionMapper;

    @Autowired
    ProfileExtensionMapper profileExtensionMapper;

    @Autowired
    PlaylistMapper playlistMapper;

    @Autowired
    PlaylistItemMapper playlistItemMapper;

    @Autowired
    KeymapMapper keymapMapper;

    @Autowired
    KeymapPartMapper keymapPartMapper;

    @Autowired
    CallerBlacklistMapper callerBlacklistMapper;

    @Autowired
    CallerGroupMapper callerGroupMapper;

    @Autowired
    CallerListMapper callerListMapper;

    @Autowired
    DownloadedContentMapper downloadedContentMapper;
    
    @Autowired
    DownloadedBundleMapper downloadedBundleMapper;

    @Autowired
    DownloadedContentRenewalMapper downloadedContentRenewalMapper;

    @Autowired
    GreetingMapper greetingMapper;

    @Autowired
    PrefixMapper prefixMapper;

    @Autowired
    RecursiveScheduleMapper recursiveScheduleMapper;

    @Autowired
    RecursiveSchedulePartMapper recursiveSchedulePartMapper;

    @Autowired
    ScheduleMapper scheduleMapper;   
    
   

    @Autowired
    private ServicePackageMapper servicePackageMapper;
    
    @Autowired
    private ContentAlbumMapper contentAlbumMapper;
    
    @Autowired
    private ContentMapper contentMapper;
    
    @Autowired
    private ContentServiceMapper contentServiceMapper;
    
    @Autowired
    private ChannelMapper channelMapper;

    @Autowired
    private ProfileResource profileResource;
    
    @Autowired
    private ProfileServices profileServices;

    private final Logger logger = LoggerFactory.getLogger(this.getClass());
    private final Logger collectionMonitoringLogger = LoggerFactory.getLogger("COLLECTION-MONITOR");

	private final long freeSongExpiryInYear = 20;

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
    @Path("/{"+MusicSuiteConstants.MSISDN+"}")
    public ApiResponse<ProfileExtension> getByService(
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

        ApiResponse<ProfileExtension> response = new ApiResponse<>();

        Service service = MusicSuiteConstants.SERVICE_MAP.get(serviceCode);

        /*
         * Note:
         * check music_suite_profile first for profile
         * if somehow have record in music_suite_service_rbt but no profile music_suite_profile
         * should be treated as invalid profile => return null
         * */
        Profile profile = profileServices.getProfile(msisdn);;

        ProfileExtension profileExtension = profileExtensionMapper.getByProfileMsisdnAndServiceId(msisdn, service.getId());

        profileExtension.setProfile(profile);
        profileExtension.setService(service);
        profileExtension.setEnabled(profileExtension.isEnabled());
        profileExtension.setReverseEnabled(profileExtension.isReverseEnabled());
        profileExtension.setAdvertisementAllowed(profileExtension.isAdvertisementAllowed());

        if(profileExtension.getDefaultCollection() != null){
            profileExtension.setDefaultCollection(collectionResponseBuilder.build(profileExtension.getDefaultCollection()));
        }

        if(profileExtension.getDefaultPlaylist() != null){
            profileExtension.setDefaultPlaylist(playlistResponseBuilder.build(profileExtension.getDefaultPlaylist()));
        }

        if(profileExtension.getDefaultKeymap() != null){
            profileExtension.setDefaultKeymap(keymapResponseBuilder.build(profileExtension.getDefaultKeymap()));
        }

        profileExtension.setGlobalCurrentPosition(profileExtension.getGlobalCurrentPosition());
        profileExtension.setGlobalShuffle(profileExtension.isGlobalShuffle());
        profileExtension.setNetworkDefaultEnabled(profileExtension.isNetworkDefaultEnabled());

        response.setData(profileExtension);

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
            @FormParam(MusicSuiteConstants.MSISDN) Long msisdn,
            @ApiParam(required = true)
            @FormParam("servicePackageId") Integer servicePackageId,
            @BeanParam ProfileBeanParam profileBeanParam
            ) throws Exception {

        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        "serviceCode="+serviceCode,
                        "msisdn="+msisdn,
                        "servicePackageId=" + servicePackageId,
                        profileBeanParam.toString()
                ), ',')
        );

        ApiResponse<Boolean> response = new ApiResponse<>();
        response.setData(true);

        Service service = MusicSuiteConstants.SERVICE_MAP.get(serviceCode);

        MsisdnValidator.validateMsisdn(msisdn);

        // allow upgrade, only same servicePackageId will be rejected
        ProfileExtension profileExtension = profileExtensionMapper.getByProfileMsisdnAndServiceId(msisdn, service.getId());
        if(profileExtension != null && profileExtension.getServicePackageId() == servicePackageId){
            throw new ProfileAlreadyExistedException()
                    .set(ApiException.Metadata.MSISDN, msisdn);
        }

        Profile profile = profileServices.getProfile(msisdn);;

        if(profile == null){
            response.setData(profileResource.validateInsert(referenceId, msisdn, profileBeanParam).getData());
        }
        else {

            ProfileBeanParam profileUpdateBeanParam = new ProfileBeanParam();
            profileUpdateBeanParam.setPassword(profileBeanParam.getPassword());
            profileUpdateBeanParam.setLanguageId(profileBeanParam.getLanguageId());

            response.setData(profileResource.validateUpdate(referenceId, msisdn, profileUpdateBeanParam).getData());
        }

        logger.info("Return from method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                response.toString());

        return response;
    }

    @POST
    @Consumes(MediaType.APPLICATION_FORM_URLENCODED_VALUE)
    public ApiResponse<Boolean> insertByServicePackageId(
            @ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.SERVICE_CODE) String serviceCode,
            @ApiParam(required = false)
            @FormParam(MusicSuiteConstants.MSISDN) Long msisdn,
            @ApiParam(required = true)
            @FormParam("servicePackageId") Integer servicePackageId,
            @BeanParam ProfileBeanParam profileBeanParam
            ) throws Exception {

        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        "serviceCode="+serviceCode,
                        "msisdn="+msisdn,
                        "servicePackageId="+servicePackageId,
                        profileBeanParam.toString()
                ), ',')
        );
        
        UserTransactionAudit audit = UserTransactionAuditHelper.init(msisdn, ActionCode.SUBSCRIBE, String.valueOf(servicePackageId));
        audit.setServiceId(MusicSuiteConstants.SERVICE_MAP.get(serviceCode).getId());
        if(profileBeanParam.getPrice() != null){
        	audit.setPriceAmount(profileBeanParam.getPrice());
        }
        if(profileBeanParam.getSubType() != null){
        	audit.setSubType(profileBeanParam.getSubType());
        }
        
        
        httpServletRequest.setAttribute(MusicSuiteConstants.ATTR_AUDIT, audit);
        
        JsonRequest request = JsonRequestHelper.init(referenceId, msisdn, ActionCode.SUBSCRIBE);
        httpServletRequest.setAttribute(MusicSuiteConstants.ATTR_EVENT, request);

        ApiResponse<Boolean> response = new ApiResponse<>();
        response.setData(this.validateInsertByService(referenceId, serviceCode, msisdn, servicePackageId, profileBeanParam).getData());
        
        if(response.getData() == true){
        	
        	ServicePackage auditServicePackage = servicePackageMapper.getServicePackageById(servicePackageId);
        	
        	audit.setActionItemId("" + servicePackageId);
        	audit.setActionItemName(auditServicePackage.getName());
    		audit.setCpId(-1);
    		audit.setMusicLabelId(-1);
        	audit.setServicePackageId(servicePackageId);

            Profile profile = profileServices.getProfile(msisdn);

            if(profile == null){
                String password = profileBeanParam.getPassword();
                if(password == null || password.isEmpty()){
                    password = RandomStringUtils.randomAlphanumeric(8);
                }
                request.params().setExtraParams(new HashMap<>());
                request.params().getExtraParams().put("initialPassword", password);

                // DO NOT encrypt password here, it shall be encrypted at profileResource.insert
                profileBeanParam.setPassword(password);

                response.setData(profileResource.insert(referenceId, msisdn, profileBeanParam).getData());
            }
            else {

                ProfileBeanParam profileUpdateBeanParam = new ProfileBeanParam();
                profileUpdateBeanParam.setLanguageId(profileBeanParam.getLanguageId());
                profileUpdateBeanParam.setSubType(profileBeanParam.getSubType());

                // IMPORTANT reset password, even for existing profile
                String password = (profileBeanParam.getPassword() != null && !profileBeanParam.getPassword().isEmpty()) ?
                        profileBeanParam.getPassword() : RandomStringUtils.randomAlphanumeric(8);
                request.params().setExtraParams(new HashMap<>());
                request.params().getExtraParams().put("initialPassword", password);

                String bHashString = BCrypt.withDefaults().hashToString(10, password.toCharArray());
                profileBeanParam.setPassword(bHashString);
                profileUpdateBeanParam.setPassword(bHashString);
                
                UserTransactionAuditHelper.setResult(audit, response);
                JsonRequestHelper.setResult(request, response);
                
                response.setData(profileResource.update(referenceId, msisdn, profileUpdateBeanParam).getData());
            }

            Service service = MusicSuiteConstants.SERVICE_MAP.get(serviceCode);
            
            ProfileExtension profileExtension = profileExtensionMapper.getByProfileMsisdnAndServiceId(msisdn, service.getId());

            int inserted = 0;
            if(profileExtension == null){
            	profileExtension = new ProfileExtension();
                profileExtension.setProfileMsisdn(msisdn);
                profileExtension.setServiceId(service.getId());
                profileExtension.setServicePackageId(servicePackageId);
                profileExtension.setReverseEnabled(service.isReverseEnabled());
                profileExtension.setAdvertisementAllowed(service.isAdvertisementAllowed());
                profileExtension.setNetworkDefaultEnabled(service.isNetworkDefaultEnabled());
                profileExtension.setGreetingAsDefault(false);
                
                ServicePackageExtension randomEnabled = 
            			this.servicePackageMapper.getServicePackageExtensionByServicePackageIdAndProperty(
            			servicePackageId, MusicSuiteConstants.SERVICE_PACKAGE_PROPERTY_RBT_DEFAULT_RANDOM_PLAYMODE_ENABLED);
                if(randomEnabled == null){
                	logger.info("Property \"{}\" not found, default to false", MusicSuiteConstants.SERVICE_PACKAGE_PROPERTY_RBT_DEFAULT_RANDOM_PLAYMODE_ENABLED);
                	profileExtension.setGlobalShuffle(false);
                }else{
                	String randomEnabledValue = randomEnabled.getValue1();
                	logger.info("Property \"{}\" value: {}", MusicSuiteConstants.SERVICE_PACKAGE_PROPERTY_RBT_DEFAULT_RANDOM_PLAYMODE_ENABLED, randomEnabledValue);

                    profileExtension.setGlobalShuffle(randomEnabledValue != null && randomEnabledValue.equalsIgnoreCase("true"));
                }

                logger.info("Inserting profile extension: "+profileExtension.toString());

                inserted = profileExtensionMapper.insert(profileExtension);
            }else{
            	int subServicePackageId = profileExtension.getServicePackageId();
            	ServicePackageExtension superPackage = 
            			servicePackageMapper.getServicePackageExtensionByServicePackageIdAndProperty(
            					subServicePackageId, MusicSuiteConstants.SERVICE_PACKAGE_PROPERTY_IS_SUPER_SERVICE_PACKAGE);
            	
            	logger.info("subServicePackageId = {}, superPacakge setting: {}", subServicePackageId, superPackage);
            	
            	if(superPackage != null && "true".equalsIgnoreCase(superPackage.getValue1())){
            		logger.info("Is super package, skip servicePackage switch.");
                	
                	inserted = 1;
            	}else{
            		logger.info("Update servicePackageId to {}", servicePackageId);
            		
            		profileExtension.setServicePackageId(servicePackageId);                	
                	inserted = profileExtensionMapper.update(profileExtension);
            	}           	
            }
            
            if(inserted > 0){
            	// give free song
            	ServicePackageExtension freeSongSetting = 
            			this.servicePackageMapper.getServicePackageExtensionByServicePackageIdAndProperty(
            			servicePackageId, MusicSuiteConstants.SERVICE_PACKAGE_PROPERTY_RBT_DEFAULT_ALBUM);
            	
            	if (freeSongSetting != null && freeSongSetting.getValue1() != null) {
            		long freeAlbumId = Long.parseLong( freeSongSetting.getValue1() );
            		
            		logger.info("Free album for the service package to be provision, album ID: {}", freeAlbumId);
            		
            		List<ContentAlbum> freeContents = this.contentAlbumMapper.getByAlbumId(freeAlbumId);
            		
            		if(freeContents != null && !freeContents.isEmpty()){
            			for (ContentAlbum contentAlbum : freeContents) {
							long contentId = contentAlbum.getContentId();
							
							this.insertFreeContentByService(msisdn, service, contentId, servicePackageId);
						}
            		}
            	}
            }

            // regardless free song insertion success, result based on subscription
            response.setData(inserted > 0);
        }
        
        UserTransactionAuditHelper.setResult(audit, response);
        JsonRequestHelper.setResult(request, response);
        
        logger.info("Return from method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                response.toString());

        return response;
    }

	private void insertFreeContentByService(Long msisdn, Service service, long contentId, int servicePackageId) throws SQLException {
		logger.info("Adding free song, content ID: {}", contentId);
		boolean contentInserted = false;
		
		DownloadedContent existingContent = this.downloadedContentMapper.getByProfileMsisdnContentIdServiceId(msisdn, contentId, service.getId());
		if(existingContent != null){
			logger.info("Content ID {} already in user album, skip insert free content.", contentId);
			contentInserted = true;
		}else{
			Content content = this.contentMapper.getById(contentId);
			
			String channelStr = httpServletRequest.getHeader("_channel");
			Channel channel = channelMapper.getByCode(channelStr);
			
			ContentService contentService = 
					this.contentServiceMapper.getByContentId(contentId).stream()
					.filter(cs -> cs.getService().getId() == service.getId())
					.findFirst()
					.orElse(null);
			
			if(contentService == null){
				logger.info("This content is not meant for given service. Content Id: {}, Service: {}", contentId, service.getCode());
			}else{
				contentService.setCharged(false); // free song is always FOC for download
				contentService.setRenewable(false); // TODO: TBC: free song shall not be renew ?
				
				// TODO expiry, free song always free ?
				LocalDate expiryDate = LocalDate.now().plusYears(this.freeSongExpiryInYear );
				Date expiry = java.util.Date.from(expiryDate.atStartOfDay()
					      .atZone(ZoneId.systemDefault())
					      .toInstant());
				
				Date reminder = null;
				ServicePackageExtension servicePackageExtension = 
        				this.servicePackageMapper.getServicePackageExtensionByServicePackageIdAndProperty(
        						servicePackageId, "rbt.reminder.offset.day");
				if (servicePackageExtension != null) {
					LocalDate reminderDate = expiryDate.minusDays(Integer.parseInt(servicePackageExtension.getValue1()));	
					reminder = java.util.Date.from(reminderDate.atStartOfDay()
						      .atZone(ZoneId.systemDefault())
						      .toInstant());
				}
				
				DownloadedContent downloadedContent = new DownloadedContentBuilder.Builder(msisdn, content)
						.withGifterMsisdn(-1L)
						.withContentService(contentService)
						.withChannel(channel)
						.withReminderDate(reminder)
						.withExpiryDate(expiry)
						.build();
//				DownloadedContent downloadedContent = DownloadedContentBuilder.build(
//						msisdn, -1L, content, contentService, channel, reminder, expiry);
				
				downloadedContent.setServicePackageId(servicePackageId);
				downloadedContent.setActivationStatus(ActivationStatus.ACTIVE);
				
				if(downloadedContentMapper.insert(downloadedContent) > 0){

				    Collection collection = new Collection();
				    collection.setProfileMsisdn(msisdn);
				    collection.setDownloadedContent(downloadedContent);
				    collection.setServiceId(service.getId());
				    collection.setServicePackageId(servicePackageId);
				    collection.setEnabled(true);
				    collection.setCopyAllowed(service.isCopyAllowed());

				    logger.info("Inserting collection: {}", collection);

				    int collectionInserted = collectionMapper.insert(collection);  
				    
				    contentInserted = (collectionInserted > 0);  
				    // additional audit for Data mining
                    if(contentInserted){
                    	this.collectionMonitoringLogger.info("FREE-CONTENT, {}, {}, {}", msisdn, contentId, servicePackageId);
                    }

				}
				
				logger.info("Free content inserted? contentId: {}, inserted: {}", contentId, contentInserted);
			}
		}	
	}

    @PUT
    @Consumes(MediaType.APPLICATION_FORM_URLENCODED_VALUE)
    @Path("/{"+MusicSuiteConstants.MSISDN+"}/validate")
    public ApiResponse<Boolean> validateUpdateByService(
            @ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.SERVICE_CODE) String serviceCode,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.MSISDN) long msisdn,
            @BeanParam ProfileBeanParam profileBeanParam,
            @BeanParam ProfileExtensionBeanParam profileExtensionBeanParam
            ) throws Exception {

        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        "serviceCode="+serviceCode,
                        "msisdn="+msisdn,
                        profileBeanParam.toString(),
                        profileExtensionBeanParam.toString()
                ), ',')
        );

        ApiResponse<Boolean> response = new ApiResponse<>();
        response.setData(true);

        Service service = MusicSuiteConstants.SERVICE_MAP.get(serviceCode);

        response.setData(profileResource.validateUpdate(referenceId, msisdn, profileBeanParam).getData());
        
        ProfileExtension profileExtension = profileExtensionMapper.getByProfileMsisdnAndServiceId(msisdn, service.getId());
        if(profileExtension == null ){
            throw new ProfileNotFoundException().set(ApiException.Metadata.MSISDN, msisdn);
        }

        if(profileExtensionBeanParam.getDefaultCollectionId() != null){

            Collection collection = collectionMapper.getByProfileMsisdnAndId(msisdn, profileExtensionBeanParam.getDefaultCollectionId());

            if(collection == null || collection.getServiceId() != service.getId()){
                throw new IdNotExistedException()
                        .set(ApiException.Metadata.ENTITY_NAME, Collection.class.getSimpleName())
                        .set(ApiException.Metadata.ID, profileExtensionBeanParam.getDefaultCollectionId());
            }

            if(!collection.isEnabled()){
                throw new IdDisabledException()
                        .set(ApiException.Metadata.ENTITY_NAME, Collection.class.getSimpleName())
                        .set(ApiException.Metadata.ID, collection.getId());
            }

            if(collection.getDownloadedContent() != null){

                DownloadedContent downloadedContent = collection.getDownloadedContent();

                if(downloadedContent.getServiceId() != service.getId()){
                    throw new UnrelatedServiceException()
                            .set(ApiException.Metadata.ENTITY_NAME, Collection.class.getSimpleName())
                            .set(ApiException.Metadata.ID, collection.getId())
                            .set(ApiException.Metadata.CODE, service.getCode());
                }
            }

            if(collection.getRecordedContent() != null){

                RecordedContent recordedContent = collection.getRecordedContent();

                if(!recordedContent.getRecordedContentServiceList().stream().map(RecordedContentService::getServiceId)
                        .collect(Collectors.toList()).contains(service.getId())){
                    throw new UnrelatedServiceException()
                            .set(ApiException.Metadata.ENTITY_NAME, Collection.class.getSimpleName())
                            .set(ApiException.Metadata.ID, collection.getId())
                            .set(ApiException.Metadata.CODE, service.getCode());
                }

            }

        }
        
        // 1 = random greeting
        if(profileExtensionBeanParam.getDefaultGreetingId() != null && profileExtensionBeanParam.getDefaultGreetingId() != 1){
        	Greeting greeting = greetingMapper.getById(profileExtensionBeanParam.getDefaultGreetingId());
        	
        	if(greeting == null || greeting.getProfileMsisdn() != msisdn || greeting.getApprovalStatus() != ApprovalStatus.APPROVED){
        		throw new GreetingNotExistedException()
        		.set(ApiException.Metadata.MSISDN, msisdn)
                .set(ApiException.Metadata.ID, profileExtensionBeanParam.getDefaultGreetingId());
        	}
        }

        if(profileExtensionBeanParam.getDefaultPlaylistId() != null){

            Playlist playlist = playlistMapper.getByProfileMsisdnAndId(msisdn, profileExtensionBeanParam.getDefaultPlaylistId());

            if(playlist == null){
                throw new IdNotExistedException()
                        .set(ApiException.Metadata.ENTITY_NAME, Playlist.class.getSimpleName())
                        .set(ApiException.Metadata.ID, profileExtensionBeanParam.getDefaultPlaylistId());
            }

            if(playlist.getServiceId() != service.getId()){
                throw new UnrelatedServiceException()
                        .set(ApiException.Metadata.ENTITY_NAME, Playlist.class.getSimpleName())
                        .set(ApiException.Metadata.ID, playlist.getId())
                        .set(ApiException.Metadata.CODE, service.getCode());
            }

            if(!playlist.isEnabled()){
                throw new IdDisabledException()
                        .set(ApiException.Metadata.ENTITY_NAME, Playlist.class.getSimpleName())
                        .set(ApiException.Metadata.ID, playlist.getId());
            }

        }

        if(profileExtensionBeanParam.getDefaultKeymapId() != null){

            Keymap keymap = keymapMapper.getByProfileMsisdnAndId(msisdn, profileExtensionBeanParam.getDefaultKeymapId());

            if(keymap == null){
                throw new IdNotExistedException()
                        .set(ApiException.Metadata.ENTITY_NAME, Keymap.class.getSimpleName())
                        .set(ApiException.Metadata.ID, profileExtensionBeanParam.getDefaultKeymapId());
            }

            if(keymap.getServiceId() != service.getId()){
                throw new UnrelatedServiceException()
                        .set(ApiException.Metadata.ENTITY_NAME, Keymap.class.getSimpleName())
                        .set(ApiException.Metadata.ID, keymap.getId())
                        .set(ApiException.Metadata.CODE, service.getCode());
            }

            if(!keymap.isEnabled()){
                throw new IdDisabledException()
                        .set(ApiException.Metadata.ENTITY_NAME, Keymap.class.getSimpleName())
                        .set(ApiException.Metadata.ID, keymap.getId());
            }

        }

        logger.info("Return from method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                response.toString());

        return response;

    }

    @PUT
    @Consumes(MediaType.APPLICATION_FORM_URLENCODED_VALUE)
    @Path("/{"+MusicSuiteConstants.MSISDN+"}")
    @ApiOperation("Update subscriber setting such as servicePackageId, default content, default play mode, etc")
    public ApiResponse<Boolean> updateByService(
            @ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.SERVICE_CODE) String serviceCode,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.MSISDN) long msisdn,
            @BeanParam ProfileBeanParam profileBeanParam,
            @BeanParam ProfileExtensionBeanParam profileExtensionBeanParam
    ) throws Exception {

        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        "serviceCode="+serviceCode,
                        "msisdn="+msisdn,
                        profileBeanParam.toString(),
                        profileExtensionBeanParam.toString()
                ), ',')
        );
        
        UserTransactionAudit audit = null;
        JsonRequest request = null;
        if(profileExtensionBeanParam.getDefaultCollectionId() != null){
        	// User audit object into request attribute, to be process by Filter
            audit = UserTransactionAuditHelper.init(msisdn, ActionCode.SET_DEFAULT_PLAYMODE, String.valueOf(profileExtensionBeanParam.getDefaultCollectionId()));
            audit.setServiceId(MusicSuiteConstants.SERVICE_MAP.get(serviceCode).getId());
            audit.setCollectionId(profileExtensionBeanParam.getDefaultCollectionId());

            httpServletRequest.setAttribute(MusicSuiteConstants.ATTR_AUDIT, audit);
            
            // JsonRequest object as notification added into request attribute, to be process by Filter
            request = JsonRequestHelper.init(referenceId, msisdn, ActionCode.SET_DEFAULT_PLAYMODE);
            request.params().getServiceParams().put("collectionId", String.valueOf(profileExtensionBeanParam.getDefaultCollectionId()));
            
            httpServletRequest.setAttribute(MusicSuiteConstants.ATTR_EVENT, request);
        }else if (profileExtensionBeanParam.getGlobalShuffle() != null){
            audit = UserTransactionAuditHelper.init(msisdn, ActionCode.SET_DEFAULT_PLAYMODE, "-1");
            audit.setServiceId(MusicSuiteConstants.SERVICE_MAP.get(serviceCode).getId());
            audit.setCollectionId(-1);
            httpServletRequest.setAttribute(MusicSuiteConstants.ATTR_AUDIT, audit);
            
            // JsonRequest object as notification added into request attribute, to be process by Filter
            request = JsonRequestHelper.init(referenceId, msisdn, ActionCode.SET_DEFAULT_PLAYMODE);
            httpServletRequest.setAttribute(MusicSuiteConstants.ATTR_EVENT, request);
            
            if(profileExtensionBeanParam.getGlobalShuffle().booleanValue() == true){
            	audit.setActionItemName("Random playmode");
            	request.params().getServiceParams().put("playmode", "random");
            }else{
            	audit.setActionItemName("Sequential playmode");
            	request.params().getServiceParams().put("playmode", "sequential");
            }
        }else if (profileExtensionBeanParam.getDefaultGreetingId() != null) {
        	audit = UserTransactionAuditHelper.init(msisdn, ActionCode.SET_DEFAULT_PLAYMODE, String.valueOf(profileExtensionBeanParam.getDefaultGreetingId()));
            audit.setServiceId(MusicSuiteConstants.SERVICE_MAP.get(serviceCode).getId());
            audit.setCollectionId(-1);
            audit.setActionItemName("Default Greeting");
        	httpServletRequest.setAttribute(MusicSuiteConstants.ATTR_AUDIT, audit);
            
            request = JsonRequestHelper.init(referenceId, msisdn, ActionCode.SET_DEFAULT_PLAYMODE);
            request.params().getServiceParams().put("greetingId", String.valueOf(profileExtensionBeanParam.getDefaultGreetingId()));
            httpServletRequest.setAttribute(MusicSuiteConstants.ATTR_EVENT, request);
        }
        

        ApiResponse<Boolean> response = new ApiResponse<>();
        response.setData(this.validateUpdateByService(referenceId, serviceCode, msisdn, profileBeanParam, profileExtensionBeanParam).getData());

        if(response.getData() == true){

            response.setData(profileResource.update(referenceId, msisdn, profileBeanParam).getData());
            
            Service service = MusicSuiteConstants.SERVICE_MAP.get(serviceCode);
            
            if(profileBeanParam.getNewMsisdn() != null) {
            	msisdn = profileBeanParam.getNewMsisdn();	
            }
            ProfileExtension selected = profileExtensionMapper.getByProfileMsisdnAndServiceId(msisdn, service.getId());

            if(profileExtensionBeanParam.getServicePackageId() != null){
            	selected.setServicePackageId(profileExtensionBeanParam.getServicePackageId());
            }
            
            if(profileExtensionBeanParam.getReverseEnabled() != null){
                selected.setReverseEnabled(profileExtensionBeanParam.getReverseEnabled());
            }

            if(profileExtensionBeanParam.getAdvertisementAllowed() != null){
                selected.setAdvertisementAllowed(profileExtensionBeanParam.getAdvertisementAllowed());
            }

            if(profileExtensionBeanParam.getDefaultCollectionId() != null){

            	// put content id and content name into audit and notification
            	if(profileExtensionBeanParam.getDefaultCollectionId() != null && profileExtensionBeanParam.getDefaultCollectionId().longValue() != 0){
            		Collection selectedCollection = collectionMapper.getByProfileMsisdnAndId(
                    		msisdn, profileExtensionBeanParam.getDefaultCollectionId());
                    Content selectedContent = contentMapper.getById(selectedCollection.getDownloadedContent().getContentId());
                    
                    audit.setCollectionId(selectedCollection.getId());
                    audit.setContentId(String.valueOf(selectedContent.getId()));
                    audit.setServicePackageId(selectedCollection.getServicePackageId()); 
                	audit.setActionItemId(String.valueOf(selectedContent.getId()));
                    audit.setActionItemName(selectedContent.getName());
            		audit.setCpId(-1);
            		audit.setMusicLabelId(-1);
            		audit.setArtistName(selectedContent.getArtistList().stream().map(Artist::getName).collect(Collectors.joining(",")));
            		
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
                
                Collection collection = new Collection();
                collection.setId(profileExtensionBeanParam.getDefaultCollectionId());
                selected.setDefaultCollection(collection);
            }

            if(profileExtensionBeanParam.getDefaultPlaylistId() != null){
                Playlist playlist = new Playlist();
                playlist.setId(profileExtensionBeanParam.getDefaultPlaylistId());
                selected.setDefaultPlaylist(playlist);
            }

            if(profileExtensionBeanParam.getDefaultKeymapId() != null){
                Keymap keymap = new Keymap();
                keymap.setId(profileExtensionBeanParam.getDefaultKeymapId());
                selected.setDefaultKeymap(keymap);
            }

            if(profileExtensionBeanParam.getGlobalShuffle() != null){
                selected.setGlobalShuffle(profileExtensionBeanParam.getGlobalShuffle());

                // both random and sequential playmode shall reset default collection and greetingAsDefault
                logger.info("Global shuffle is {}, overwrite defaultCollection & greetingAsDefault setting",
                        profileExtensionBeanParam.getGlobalShuffle());
                selected.setDefaultCollection(null);
                selected.setGreetingAsDefault(false);
            }

            if(profileExtensionBeanParam.getNetworkDefaultEnabled() != null){
                selected.setNetworkDefaultEnabled(profileExtensionBeanParam.getNetworkDefaultEnabled());
            }
            
            if(profileExtensionBeanParam.getGreetingAsDefault() != null){
                selected.setGreetingAsDefault(profileExtensionBeanParam.getGreetingAsDefault());
            }
            
            if(profileExtensionBeanParam.getDefaultGreetingId() != null){
            	Greeting greeting = new Greeting();
            	greeting.setId(profileExtensionBeanParam.getDefaultGreetingId());
                selected.setDefaultGreeting(greeting);
            }

            logger.info("Updating profile extension: {}", selected.toString());

            int updated = profileExtensionMapper.update(selected);
            
            if(updated > 0 && profileExtensionBeanParam.getServicePackageId() != null){
            	// switch package, might provision free song if found
            	// give free song
            	ServicePackageExtension freeSongSetting = 
            			this.servicePackageMapper.getServicePackageExtensionByServicePackageIdAndProperty(
            					profileExtensionBeanParam.getServicePackageId(), 
            					MusicSuiteConstants.SERVICE_PACKAGE_PROPERTY_RBT_DEFAULT_ALBUM);
            	
            	if(freeSongSetting != null && freeSongSetting.getValue1() != null){
            		long freeAlbumId = Long.parseLong( freeSongSetting.getValue1() );
            		
            		logger.info("Free album for the service package to be provision, album ID: {}", freeAlbumId);
            		
            		List<ContentAlbum> freeContents = this.contentAlbumMapper.getByAlbumId(freeAlbumId);
            		
            		if(freeContents != null && !freeContents.isEmpty()){
            			List<Long> alreadyDownloaded = 
            					this.downloadedContentMapper.getByProfileMsisdnAndServiceId(msisdn, service.getId())
            					.stream()
            					.map(DownloadedContent::getContentId)
            					.collect(Collectors.toList());
            			
            			for (ContentAlbum contentAlbum : freeContents) {
							long contentId = contentAlbum.getContentId();
							
							if(alreadyDownloaded.contains(contentId)){
								logger.info("User already have the content, skip giving free content. MSISDN: {}, contentId: {}", msisdn, contentId);
							}else{
								this.insertFreeContentByService(msisdn, service, contentId, profileExtensionBeanParam.getServicePackageId());
							}						
						}
            		}
            	}
            }

            response.setData((updated > 0));

        }
        
        if(audit != null && request != null) {
        	UserTransactionAuditHelper.setResult(audit, response);
        	JsonRequestHelper.setResult(request, response);
        }

        logger.info("Return from method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                response.toString());

        return response;

    }

    @PUT
    @Path("/{"+MusicSuiteConstants.MSISDN+"}/enable")
    public ApiResponse<Boolean> enableByService(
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
        
        UserTransactionAudit audit = UserTransactionAuditHelper.init(msisdn, ActionCode.UNSUSPEND,"" + -1);
        audit.setServiceId(MusicSuiteConstants.SERVICE_MAP.get(serviceCode).getId());
        
        httpServletRequest.setAttribute(MusicSuiteConstants.ATTR_AUDIT, audit);

        ApiResponse<Boolean> response = new ApiResponse<>();
        response.setData(false);

        Service service = MusicSuiteConstants.SERVICE_MAP.get(serviceCode);

        ProfileExtension selected = profileExtensionMapper.getByProfileMsisdnAndServiceId(msisdn, service.getId());

        selected.setEnabled(true);

        logger.info("Enabling profile extension: "+selected.toString());
        
        if(selected.getServicePackageId() != 0){
        	audit.setActionItemId(String.valueOf(selected.getServicePackageId()));
        	audit.setServicePackageId(selected.getServicePackageId());        	
        	
        	ServicePackage servicePackage = this.servicePackageMapper.getServicePackageById(selected.getServicePackageId());
            if(servicePackage != null){
            	audit.setActionItemName(servicePackage.getName());
            }            
        }        

        int updated = profileExtensionMapper.enableOrDisable(selected);

        response.setData(updated > 0);
        
        UserTransactionAuditHelper.setResult(audit, response);
        logger.info("Return from method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                response.toString());

        return response;

    }

    @PUT
    @Path("/{"+MusicSuiteConstants.MSISDN+"}/disable")
    public ApiResponse<Boolean> disableByService(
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

    	UserTransactionAudit audit = UserTransactionAuditHelper.init(msisdn, ActionCode.SUSPEND,"" + -1);
        audit.setServiceId(MusicSuiteConstants.SERVICE_MAP.get(serviceCode).getId());
        httpServletRequest.setAttribute(MusicSuiteConstants.ATTR_AUDIT, audit);

        ApiResponse<Boolean> response = new ApiResponse<>();
        response.setData(false);

        Service service = MusicSuiteConstants.SERVICE_MAP.get(serviceCode);
        ProfileExtension selected = profileExtensionMapper.getByProfileMsisdnAndServiceId(msisdn, service.getId());
        selected.setEnabled(false);
        logger.info("Disabling profile extension: "+selected.toString());
        
        if(selected.getServicePackageId() != 0){
        	audit.setActionItemId(String.valueOf(selected.getServicePackageId()));
        	audit.setServicePackageId(selected.getServicePackageId());
        	
        	
        	ServicePackage servicePackage = this.servicePackageMapper.getServicePackageById(selected.getServicePackageId());
            if(servicePackage != null){
            	audit.setActionItemName(servicePackage.getName());
            }            
        }

        int updated = profileExtensionMapper.enableOrDisable(selected);
        response.setData(updated > 0);
        
        UserTransactionAuditHelper.setResult(audit, response);

        logger.info("Return from method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                response.toString());

        return response;

    }
    
    @PUT
    @Path("/{"+MusicSuiteConstants.MSISDN+"}/user-enable")
    public ApiResponse<Boolean> userEnableByService(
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
        
        UserTransactionAudit audit = UserTransactionAuditHelper.init(msisdn, ActionCode.USER_ENABLE,"-1");
        audit.setServiceId(MusicSuiteConstants.SERVICE_MAP.get(serviceCode).getId());
        
        httpServletRequest.setAttribute(MusicSuiteConstants.ATTR_AUDIT, audit);

        ApiResponse<Boolean> response = new ApiResponse<>();
        response.setData(false);

        Service service = MusicSuiteConstants.SERVICE_MAP.get(serviceCode);

        ProfileExtension selected = profileExtensionMapper.getByProfileMsisdnAndServiceId(msisdn, service.getId());

        selected.setUserToggleStatusEnabled(true);

        logger.info("Enabling profile extension user status: {}", selected.toString());
        
        if(selected.getServicePackageId() != 0){
        	audit.setActionItemId(String.valueOf(selected.getServicePackageId()));
        	audit.setServicePackageId(selected.getServicePackageId());
        	
        	ServicePackage servicePackage = this.servicePackageMapper.getServicePackageById(selected.getServicePackageId());
            if(servicePackage != null){
            	audit.setActionItemName(servicePackage.getName());
            }            
        }        

        int updated = profileExtensionMapper.userEnableOrDisable(selected);

        response.setData(updated > 0);
        
        UserTransactionAuditHelper.setResult(audit, response);
        logger.info("Return from method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                response.toString());

        return response;

    }
    
    @PUT
    @Path("/{"+MusicSuiteConstants.MSISDN+"}/user-disable")
    public ApiResponse<Boolean> userDisableByService(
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

    	UserTransactionAudit audit = UserTransactionAuditHelper.init(msisdn, ActionCode.USER_DISABLE,"-1");
        audit.setServiceId(MusicSuiteConstants.SERVICE_MAP.get(serviceCode).getId());
        httpServletRequest.setAttribute(MusicSuiteConstants.ATTR_AUDIT, audit);

        ApiResponse<Boolean> response = new ApiResponse<>();
        response.setData(false);

        Service service = MusicSuiteConstants.SERVICE_MAP.get(serviceCode);
        ProfileExtension selected = profileExtensionMapper.getByProfileMsisdnAndServiceId(msisdn, service.getId());
        selected.setUserToggleStatusEnabled(false);
        logger.info("Disabling profile extension user status: {}", selected.toString());
        
        if(selected.getServicePackageId() != 0){
        	audit.setActionItemId(String.valueOf(selected.getServicePackageId()));
        	audit.setServicePackageId(selected.getServicePackageId());
        	        	
        	ServicePackage servicePackage = this.servicePackageMapper.getServicePackageById(selected.getServicePackageId());
            if(servicePackage != null){
            	audit.setActionItemName(servicePackage.getName());
            }            
        }

        int updated = profileExtensionMapper.userEnableOrDisable(selected);
        response.setData(updated > 0);
        
        UserTransactionAuditHelper.setResult(audit, response);

        logger.info("Return from method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                response.toString());

        return response;

    }
    
    
    @DELETE
    @Path("/{"+MusicSuiteConstants.MSISDN+"}/{servicePackageId}")
    public ApiResponse<Boolean> deleteByServicePackageId(
            @ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.SERVICE_CODE) String serviceCode,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.MSISDN) long msisdn,
            @ApiParam(required = true)
            @PathParam("servicePackageId") int servicePackageId
    ) throws Exception {
    	logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        "serviceCode="+serviceCode,
                        "msisdn="+msisdn, 
                        "servicePackageId="+servicePackageId                        
                ), ',')
        );
    	
    	UserTransactionAudit audit = UserTransactionAuditHelper.init(msisdn, ActionCode.TERMINATE,String.valueOf(servicePackageId));
        audit.setServiceId(MusicSuiteConstants.SERVICE_MAP.get(serviceCode).getId());
        
        httpServletRequest.setAttribute(MusicSuiteConstants.ATTR_AUDIT, audit);
        
        JsonRequest request = JsonRequestHelper.init(referenceId, msisdn, ActionCode.TERMINATE); 
        
        httpServletRequest.setAttribute(MusicSuiteConstants.ATTR_EVENT, request);

    	ApiResponse<Boolean> response = new ApiResponse<>();
        response.setData(false);

        Service service = MusicSuiteConstants.SERVICE_MAP.get(serviceCode);
        
        ProfileExtension selected = 
        		profileExtensionMapper.getByProfileMsisdnServiceIdAndServicePackageId(msisdn, service.getId(), servicePackageId);
        
        if(selected != null){
        	
        	ServicePackage auditServicePackage = servicePackageMapper.getServicePackageById(servicePackageId);
        	
        	audit.setActionItemId(String.valueOf(servicePackageId));
        	audit.setActionItemName(auditServicePackage.getName());
    		audit.setCpId(-1);
    		audit.setMusicLabelId(-1);
               	
        	// list song and drop all relevant setting one by one 
        	List<Long> bundleToBeDelete = new ArrayList<>();        	
        	List<Collection> userCollection = this.collectionMapper.getByProfileMsisdnServiceIdAndServicePackageId(msisdn, service.getId(), servicePackageId);
        	
        	List<Collection> userCollectionByService = this.collectionMapper.getByProfileMsisdnAndServiceId(msisdn, service.getId());
        	
        	if(userCollection.size() < userCollectionByService.size()){
        		logger.info("Has more content from other service package id, unassign all setting");
        		for (Collection collection : userCollection) {
            		logger.info("Deleting playlist item with collection id: {}", collection.getId());

                    playlistItemMapper.deleteByCollectionId(collection.getId());

                    logger.info("Deleting keymap part with collection id: {}", collection.getId());

                    keymapPartMapper.deleteByCollectionId(collection.getId());

                    recursiveScheduleMapper.unassignCollection(collection);
                    scheduleMapper.unassignCollection(collection);

                    callerGroupMapper.unassignCollection(collection);
                    callerListMapper.unassignCollection(collection);
                    prefixMapper.unassignCollection(collection);

                    profileExtensionMapper.unassignDefaultCollection(collection);
                    
                    logger.info("Deleting collection with id: {}", collection.getId());

                    collectionMapper.deleteByProfileMsisdnAndId(msisdn, collection.getId());
                    
                    DownloadedContent downloadedContent = collection.getDownloadedContent();
                    long downloadedContentId = downloadedContent.getId();
                    if(downloadedContent.getBundle() != null && downloadedContent.getBundle().getId() != null){
                    	bundleToBeDelete.add(downloadedContent.getBundle().getId());
                    }
                    
                    logger.info("Deleting all renewal of downloaded content with id: {}" , downloadedContentId);
                    downloadedContentRenewalMapper.deleteByDownloadedContentId(downloadedContentId);

                    int deleted = downloadedContentMapper.archive(downloadedContent);
                    
                    if(deleted > 0){
                        logger.info("Deleting downloaded content with id: {}", downloadedContentId);

                        downloadedContentMapper.deleteByProfileMsisdnAndId(msisdn, downloadedContentId);
                    }
    			}
        		
                logger.info("Deleting greeting with msisdn: {}, and service code: {}", msisdn, serviceCode);
                
                // TODO Archive before delete
                greetingMapper.deleteByProfileMsisdnAndServiceId(msisdn, service.getId());

        		
        		for (Long bundleId : bundleToBeDelete) {
            		DownloadedBundle downloadedBundle = downloadedBundleMapper.getByProfileMsisdnAndBundleId(msisdn, bundleId);
            		if(downloadedBundle != null){        			
        				int archived = downloadedBundleMapper.archive(downloadedBundle);
        				
        				if(archived > 0){
        					logger.info("Deleting downloaded bundle with id: {}", downloadedBundle.getId());
        					
        					downloadedBundleMapper.deleteByProfileMsisdnAndId(msisdn, downloadedBundle.getId());
        				}        			
            		}
    			}

        	}else{
        		logger.info("No more content from other service package id, delete all setting");
        		boolean isRecycle = false;
        		deleteUserSettings(msisdn, isRecycle, service);     
        		
        		logger.info("Deleting greeting with msisdn: {}, and service code: {}", msisdn, serviceCode);
                greetingMapper.deleteByProfileMsisdnAndServiceId(msisdn, service.getId());
        		
        		clearDownloadedBundle(msisdn, isRecycle);
        	}
        	
        	
        	int newServicePackageId = -1;
        	
        	List<Collection> remainingCollection = 
            		collectionMapper.getByProfileMsisdnAndServiceId(msisdn, service.getId());
        	
        	boolean emptyAlbum = (remainingCollection == null || remainingCollection.isEmpty()); 
        	
        	if(!emptyAlbum){
        		newServicePackageId = remainingCollection.get(0).getServicePackageId();
        	}
        	
        	int updated = -1;
        	if(newServicePackageId == -1){            	
            	// remove profile extension if newServicePackageId = -1
        		logger.info("No more remaining collection, archive and delete profile_extension record");
        		profileExtensionMapper.archive(selected);
        		int update = profileExtensionMapper.deleteByProfileMsisdnAndServiceId(selected.getProfileMsisdn(), selected.getServiceId());
        		
        	}else{
        		logger.info("Update profile extension with msisdn: {}, and service code: {} to new service package id: {}", msisdn, serviceCode, newServicePackageId);

            	selected.setServicePackageId(newServicePackageId);
            	updated = profileExtensionMapper.update(selected);
        	}
        	
            
        	response.setData(updated > 0);

        } else {
        	logger.info("Profile extension of service package id {} does not exist, process END.", servicePackageId);
        	
    		throw new MsisdnDeleteException()
            .set(ApiException.Metadata.ENTITY_NAME, ProfileExtension.class.getSimpleName())
            .set(ApiException.Metadata.MSISDN, msisdn)
            .set(ApiException.Metadata.RELATED_ID, servicePackageId);
        }
        
        UserTransactionAuditHelper.setResult(audit, response); 
        JsonRequestHelper.setResult(request, response);

        logger.info("Return from method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                response.toString());

        return response;
    }
    
	private void triggerUpsTermination(String referenceId, long msisdn, int bundleId, int upsChannelId) {
		TerminateRequest termRequest = new TerminateRequest();            	
		termRequest.setReferenceId(referenceId);
		termRequest.setChannel(upsChannelId);  
		termRequest.setBundleId(bundleId);
		termRequest.setMsisdn(String.valueOf(msisdn));
		
		logger.info("Sending termination request to UPS: msisdn: {}, channelId: {}, bundleId: {}", msisdn, upsChannelId, bundleId);

        try (Response upsResponse = this.upsServices.terminate(termRequest)) {

            if (upsResponse.hasEntity()) {
                upsResponse.bufferEntity();
                TerminateResponse termResponse = upsResponse.readEntity(TerminateResponse.class);
                String resultCode = termResponse.getResultCode();
                logger.info("UPS termination response: statusInfo = {}, resultCode = {}", upsResponse.getStatusInfo(), resultCode);

                if (resultCode.equals("0")) {
                    // success
                    logger.info("Termination triggered to UPS and accepted.");
                } else {
                    logger.warn("Failed to trigger Termination to UPS. resultCode = {}, resultDesc = {}", resultCode, termResponse.getResultDesc());
                }
            }
        }

    }



    @PUT
    @Path("/{"+MusicSuiteConstants.MSISDN+"}/renewal/{servicePackageId}")
    public ApiResponse<Boolean> renewalByServicePackageId(
            @ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.SERVICE_CODE) String serviceCode,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.MSISDN) long msisdn,
            @ApiParam(required = true)
            @PathParam("servicePackageId") int servicePackageId ){

        // TODO log audit and perform notification
        // TODO perform additional acction such as: reset DIY counter

        return null;

    }

    @DELETE
    @Path("/{"+MusicSuiteConstants.MSISDN+"}/channel/{channelId}/force-terminate/{reason}")
    public ApiResponse<Boolean> forceTerminate(
            @ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.SERVICE_CODE) String serviceCode,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.MSISDN) long msisdn,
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
                        "channelId="+channelId,
                        "reason="+reason
                ), ',')
        );
        
        UserTransactionAudit audit = UserTransactionAuditHelper.init(msisdn, ActionCode.FORCE_TERMINATE_PROFILE_EXTENSION,String.valueOf(serviceCode));
        audit.setServiceId(MusicSuiteConstants.SERVICE_MAP.get(serviceCode).getId());
        httpServletRequest.setAttribute(MusicSuiteConstants.ATTR_AUDIT, audit);
        
        JsonRequest request = JsonRequestHelper.init(referenceId, msisdn, ActionCode.FORCE_TERMINATE_PROFILE_EXTENSION);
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

            ProfileExtension selected = profileExtensionMapper.getByProfileMsisdnAndServiceId(msisdn, service.getId());

            if(selected != null ){
            	
            	audit.setActionItemId(String.valueOf(service.getId()));
            	audit.setActionItemName(service.getName());
            	audit.setChannel(MusicSuiteConstants.CHANNEL_ID_TO_CODE_MAP.get((long)channelId));
            	audit.setServicePackageId(selected.getServicePackageId());
            	
            	int mappedUpsChannelId = UpsMappingHelper.getByChannelId((int)channelId);
            	request.params().setChannel(mappedUpsChannelId);
                request.params().setServiceParam(reason != null ? reason : "");

                logger.info("Deleting all caller blacklist with msisdn: "+msisdn+", and service code: "+serviceCode);

                callerBlacklistMapper.deleteByProfileMsisdnAndServiceId(msisdn, service.getId());

                List<RecursiveSchedule> recursiveScheduleList = recursiveScheduleMapper.getByProfileMsisdnAndServiceId(msisdn, service.getId());

                recursiveScheduleList.forEach(rs -> {

                    try {
                        recursiveSchedulePartMapper.deleteByRecursiveScheduleId(rs.getId());
                    } catch(Exception e){
                        throw new RuntimeException(e);
                    }

                });

                logger.info("Deleting all recursive schedule with msisdn: "+msisdn+", and service code: "+serviceCode);

                recursiveScheduleMapper.deleteByProfileMsisdnAndServiceId(msisdn, service.getId());

                logger.info("Deleting all schedule with msisdn: "+msisdn+", and service code: "+serviceCode);

                scheduleMapper.deleteByProfileMsisdnAndServiceId(msisdn, service.getId());

                logger.info("Deleting all prefix with msisdn: "+msisdn+", and service code: "+serviceCode);

                prefixMapper.deleteByProfileMsisdnAndServiceId(msisdn, service.getId());

                logger.info("Deleting all caller list with msisdn: "+msisdn+", and service code: "+serviceCode);

                callerListMapper.deleteByProfileMsisdnAndServiceId(msisdn, service.getId());

                logger.info("Deleting all caller group with msisdn: "+msisdn+", and service code: "+serviceCode);

                callerGroupMapper.deleteByProfileMsisdnAndServiceId(msisdn, service.getId());

                List<Keymap> keymapList = keymapMapper.getByProfileMsisdnAndServiceId(msisdn, service.getId());

                keymapList.forEach(k -> {

                    try {
                        keymapPartMapper.deleteByKeymapId(k.getId());
                    } catch(Exception e){
                        throw new RuntimeException(e);
                    }

                });

                logger.info("Deleting all keymap with msisdn: "+msisdn+", and service code: "+serviceCode);

                keymapMapper.deleteByProfileMsisdnAndServiceId(msisdn, service.getId());

                List<Playlist> playlistList = playlistMapper.getByProfileMsisdnAndServiceId(msisdn, service.getId());

                playlistList.forEach(p -> {

                    try {
                        playlistItemMapper.deleteByPlaylistId(p.getId());
                    } catch(Exception e){
                        throw new RuntimeException(e);
                    }

                });

                logger.info("Deleting all playlist with msisdn: "+msisdn+", and service code: "+serviceCode);

                playlistMapper.deleteByProfileMsisdnAndServiceId(msisdn, service.getId());

                logger.info("Deleting all collection with msisdn: "+msisdn+", and service code: "+serviceCode);

                collectionMapper.deleteByProfileMsisdnAndServiceId(msisdn, service.getId());

                List<DownloadedContent> downloadedContentList = downloadedContentMapper.getByProfileMsisdnAndServiceId(msisdn, service.getId());

                downloadedContentList.forEach(dc -> {

                    try {

                        logger.info("Deleting all renewal of downloaded content with id: "+dc.getId());

                        downloadedContentRenewalMapper.deleteByDownloadedContentId(dc.getId());

                        downloadedContentMapper.archive(dc);

                        logger.info("Deleting downloaded content with id: "+dc.getId());

                        downloadedContentMapper.deleteByProfileMsisdnAndId(msisdn, dc.getId());

                    } catch(Exception e){
                        throw new RuntimeException(e);
                    }

                });
                
            	clearDownloadedBundle(msisdn, false);
            	
            	logger.info("Sending termination to UPS-REST to terminate service bundle 5");
            	triggerUpsTermination(referenceId, msisdn, 5, mappedUpsChannelId);

                logger.info("Deleting greeting with msisdn: "+msisdn+", and service code: "+serviceCode);

                greetingMapper.deleteByProfileMsisdnAndServiceId(msisdn, service.getId());

                int deleted =  profileExtensionMapper.archive(selected);
    			

                if(deleted > 0){

                    logger.info("Deleting profile extension with msisdn: "+msisdn+", and service code: "+serviceCode);

                    deleted = profileExtensionMapper.deleteByProfileMsisdnAndServiceId(msisdn, service.getId());
                }

                response.setData(deleted > 0);

            }
            else {
        		throw new MsisdnDeleteException()
                .set(ApiException.Metadata.ENTITY_NAME, ProfileExtension.class.getSimpleName())
                .set(ApiException.Metadata.MSISDN, msisdn)
                .set(ApiException.Metadata.RELATED_ID, service.getId());
            }
        }

        
        UserTransactionAuditHelper.setResult(audit, response);
        JsonRequestHelper.setResult(request, response);

        logger.info("Return from method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                response.toString());

        return response;

    }


    @DELETE
    @Path("/{"+MusicSuiteConstants.MSISDN+"}")
    public ApiResponse<Boolean> deleteByService(
            @ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.SERVICE_CODE) String serviceCode,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.MSISDN) long msisdn,
            @ApiParam(required = false, defaultValue="false")
            @QueryParam("isRecycle") Boolean isRecycle
    ) throws Exception {

        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        "serviceCode="+serviceCode,
                        "msisdn="+msisdn,
                        "isRecycle="+isRecycle
                ), ',')
        );
        
        UserTransactionAudit audit = null;
        if(isRecycle){
        	audit = UserTransactionAuditHelper.init(msisdn, ActionCode.RECYCLE_MSISDN,String.valueOf(serviceCode));
        }else{
        	audit = UserTransactionAuditHelper.init(msisdn, ActionCode.TERMINATE_ALL,String.valueOf(serviceCode));
        }
        audit.setServiceId(MusicSuiteConstants.SERVICE_MAP.get(serviceCode).getId());        
        httpServletRequest.setAttribute(MusicSuiteConstants.ATTR_AUDIT, audit);
        
        JsonRequest request = null;
        if(isRecycle){
        	request = JsonRequestHelper.init(referenceId, msisdn, ActionCode.RECYCLE_MSISDN);
        }else{
        	request = JsonRequestHelper.init(referenceId, msisdn, ActionCode.TERMINATE_ALL);
        }        
        httpServletRequest.setAttribute(MusicSuiteConstants.ATTR_EVENT, request);

        ApiResponse<Boolean> response = new ApiResponse<>();
        response.setData(false);

        Service service = MusicSuiteConstants.SERVICE_MAP.get(serviceCode);

        ProfileExtension selected = profileExtensionMapper.getByProfileMsisdnAndServiceId(msisdn, service.getId());

        if(selected != null ){
        	
        	audit.setActionItemId(String.valueOf(service.getId()));
        	audit.setActionItemName(service.getName());
    		audit.setCpId(-1);
    		audit.setMusicLabelId(-1);

            deleteUserSettings(msisdn, isRecycle, service);
            
        	clearDownloadedBundle(msisdn, isRecycle);
        	
        	// remove archive downloaded content and bundle
        	if(isRecycle){
        		int deletedArchive = downloadedContentMapper.deleteArchiveByProfileMsisdn(msisdn);
            	int deletedArchiveBundle = downloadedBundleMapper.deleteArchiveByProfileMsisdn(msisdn);
            	
            	logger.info("Archive deleted. content = {}, bundle = {}", deletedArchive, deletedArchiveBundle);            	
        	}
        	

            logger.info("Deleting greeting with msisdn: "+msisdn+", and service code: "+serviceCode);

            greetingMapper.deleteByProfileMsisdnAndServiceId(msisdn, service.getId());

            int deleted =  profileExtensionMapper.archive(selected);
			

            if(deleted > 0){

                logger.info("Deleting profile extension with msisdn: "+msisdn+", and service code: "+serviceCode);

                deleted = profileExtensionMapper.deleteByProfileMsisdnAndServiceId(msisdn, service.getId());
            }

            response.setData(deleted > 0);

        }
        else {
    		throw new MsisdnDeleteException()
            .set(ApiException.Metadata.ENTITY_NAME, ProfileExtension.class.getSimpleName())
            .set(ApiException.Metadata.MSISDN, msisdn)
            .set(ApiException.Metadata.RELATED_ID, service.getId());
        }
        
        UserTransactionAuditHelper.setResult(audit, response);
        JsonRequestHelper.setResult(request, response);
        
        logger.info("Return from method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                response.toString());

        return response;

    }

	private void deleteUserSettings(long msisdn, Boolean isRecycle, Service service)
			throws SQLException {
		logger.info("Deleting all caller blacklist with msisdn: "+msisdn+", and service code: "+service.getCode());

		callerBlacklistMapper.deleteByProfileMsisdnAndServiceId(msisdn, service.getId());

		List<RecursiveSchedule> recursiveScheduleList = recursiveScheduleMapper.getByProfileMsisdnAndServiceId(msisdn, service.getId());

		recursiveScheduleList.forEach(rs -> {

		    try {
		        recursiveSchedulePartMapper.deleteByRecursiveScheduleId(rs.getId());
		    } catch(Exception e){
		        throw new RuntimeException(e);
		    }

		});

		logger.info("Deleting all recursive schedule with msisdn: "+msisdn+", and service code: "+service.getCode());

		recursiveScheduleMapper.deleteByProfileMsisdnAndServiceId(msisdn, service.getId());

		logger.info("Deleting all schedule with msisdn: "+msisdn+", and service code: "+service.getCode());

		scheduleMapper.deleteByProfileMsisdnAndServiceId(msisdn, service.getId());

		logger.info("Deleting all prefix with msisdn: "+msisdn+", and service code: "+service.getCode());

		prefixMapper.deleteByProfileMsisdnAndServiceId(msisdn, service.getId());

		logger.info("Deleting all caller list with msisdn: "+msisdn+", and service code: "+service.getCode());

		callerListMapper.deleteByProfileMsisdnAndServiceId(msisdn, service.getId());

		logger.info("Deleting all caller group with msisdn: "+msisdn+", and service code: "+service.getCode());

		callerGroupMapper.deleteByProfileMsisdnAndServiceId(msisdn, service.getId());

		List<Keymap> keymapList = keymapMapper.getByProfileMsisdnAndServiceId(msisdn, service.getId());

		keymapList.forEach(k -> {

		    try {
		        keymapPartMapper.deleteByKeymapId(k.getId());
		    } catch(Exception e){
		        throw new RuntimeException(e);
		    }

		});

		logger.info("Deleting all keymap with msisdn: "+msisdn+", and service code: "+service.getCode());

		keymapMapper.deleteByProfileMsisdnAndServiceId(msisdn, service.getId());

		List<Playlist> playlistList = playlistMapper.getByProfileMsisdnAndServiceId(msisdn, service.getId());

		playlistList.forEach(p -> {

		    try {
		        playlistItemMapper.deleteByPlaylistId(p.getId());
		    } catch(Exception e){
		        throw new RuntimeException(e);
		    }

		});

		logger.info("Deleting all playlist with msisdn: "+msisdn+", and service code: "+service.getCode());

		playlistMapper.deleteByProfileMsisdnAndServiceId(msisdn, service.getId());

		logger.info("Deleting all collection with msisdn: {}, and service code: {}", msisdn, service.getCode());

		collectionMapper.deleteByProfileMsisdnAndServiceId(msisdn, service.getId());

		List<DownloadedContent> downloadedContentList = downloadedContentMapper.getByProfileMsisdnAndServiceIdOnly(msisdn, service.getId());

		downloadedContentList.forEach(dc -> {

		    try {

		        logger.info("Deleting all renewal of downloaded content with id: {}", dc.getId());

		        downloadedContentRenewalMapper.deleteByDownloadedContentId(dc.getId());

		        if(! isRecycle){
		        	downloadedContentMapper.archive(dc);
		        }

		        logger.info("Deleting downloaded content with id: {}", dc.getId());

		        downloadedContentMapper.deleteByProfileMsisdnAndId(msisdn, dc.getId());


		    } catch(Exception e){
		        throw new RuntimeException(e);
		    }

		});
	}

	private void clearDownloadedBundle(long msisdn, boolean isRecycle) throws SQLException {
		if(!isRecycle){
			List<DownloadedBundle> downloadedBundles = downloadedBundleMapper.getByProfileMsisdn(msisdn);
			
			if(downloadedBundles != null){
				for (DownloadedBundle downloadedBundle : downloadedBundles) {
					if(! isRecycle){
						int archived = downloadedBundleMapper.archive(downloadedBundle);
						if(archived > 0){
							logger.info("Downloaded Bundle archived: {}", downloadedBundle);
						}
					}
				}
			}		
		}
		
		int deleted = downloadedBundleMapper.deleteByProfileMsisdn(msisdn);
		
		logger.info("Downloaded bundle deleted: {}", deleted);	
		
	}
	
	
	 

}
