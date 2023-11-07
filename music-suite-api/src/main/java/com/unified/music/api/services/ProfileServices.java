package com.unified.music.api.services;

import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.unified.music.api.beanparam.profile.ProfileBeanParam;
import com.unified.music.api.exception.ApiException;
import com.unified.music.api.exception.fail.IdNotExistedException;
import com.unified.music.api.exception.fail.profile.ProfileAlreadyExistedException;
import com.unified.music.core.dao.mapper.CoreDAO;
import com.unified.music.entities.callergroup.CallerGroup;
import com.unified.music.entities.callerlist.CallerList;
import com.unified.music.entities.chargingqueue.ChargingQueue;
import com.unified.music.entities.collection.Collection;
import com.unified.music.entities.downloadedbundle.DownloadedBundle;
import com.unified.music.entities.downloadedcontent.DownloadedContent;
import com.unified.music.entities.downloadqueue.DownloadQueue;
import com.unified.music.entities.greeting.Greeting;
import com.unified.music.entities.keymap.Keymap;
import com.unified.music.entities.language.Language;
import com.unified.music.entities.playlist.Playlist;
import com.unified.music.entities.prefix.Prefix;
import com.unified.music.entities.profile.Profile;
import com.unified.music.entities.profileextension.ProfileExtension;
import com.unified.music.entities.recordedcontent.RecordedContent;
import com.unified.music.entities.recursiveschedule.RecursiveSchedule;
import com.unified.music.entities.schedule.Schedule;
import com.unified.music.entities.servicefeatureblacklist.ServiceFeatureBlacklist;
import com.unified.music.profile.dao.mapper.ProfileDAO;

@Service
public class ProfileServices {
	
    @Autowired private ProfileDAO profileDao;
    @Autowired private CoreDAO coreDao;
    
    private Logger logger = LoggerFactory.getLogger(this.getClass());
    
    public void updateOtherTablesMsisdnByProfileIdAndNewMsisdn(Long profileId, Long newMsisdn) throws SQLException, ApiException {
    	
    	Long existingMsisdn = Optional.ofNullable(profileDao.getProfileMapper().getById(profileId))
    			.map(Profile::getMsisdn).orElseThrow(() -> new IdNotExistedException()
    					.set(ApiException.Metadata.ENTITY_NAME, Profile.class.getSimpleName())
                        .set(ApiException.Metadata.ID, profileId));
    	
        logger.debug("Updating caller_group table");
        List<CallerGroup> selectedCallerGroupList = profileDao.getCallerGroupMapper().getByProfileMsisdn(existingMsisdn);
        for (CallerGroup callerGroup : selectedCallerGroupList) {
        	callerGroup.setProfileMsisdn(newMsisdn);
    		profileDao.getCallerGroupMapper().update(callerGroup);
    	}
        logger.debug("Updating caller_list table");
        List<CallerList> selectedCallerListList = profileDao.getCallerListMapper().getByProfileMsisdn(existingMsisdn);
        for (CallerList callerList : selectedCallerListList) {
        	callerList.setProfileMsisdn(newMsisdn);
    		profileDao.getCallerListMapper().update(callerList);
    	}
        logger.debug("Updating charging_queue table");
        ChargingQueue chargingQueueObj = new ChargingQueue();
        chargingQueueObj.setProfileMsisdn(existingMsisdn);
        chargingQueueObj.setReserved4(profileId.toString());
        profileDao.getChargingQueueMapper().updateReservedByMsisdn(chargingQueueObj);
        
        logger.debug("Updating collection table");
        List<Collection> selectedCollectionList = profileDao.getCollectionMapper().getByProfileMsisdn(existingMsisdn);
        for (Collection collection : selectedCollectionList) {
        	collection.setProfileMsisdn(newMsisdn);
        	profileDao.getCollectionMapper().updateIfNotNull(collection);	
    	}
        logger.debug("Updating download_queue table");
        DownloadQueue downloadQueueObj = new DownloadQueue();
        downloadQueueObj.setMsisdn(existingMsisdn);
        downloadQueueObj.setReserved4(profileId.toString());
        profileDao.getDownloadQueueMapper().updateReservedByMsisdn(downloadQueueObj);
        
        logger.debug("Updating download_bundle table");
        List<DownloadedBundle> selectedDownloadedBundle = profileDao.getDownloadedBundleMapper().getByProfileMsisdn(existingMsisdn);
        for (DownloadedBundle downloadedBundle : selectedDownloadedBundle) {
    		downloadedBundle.setProfileMsisdn(newMsisdn);
    		profileDao.getDownloadedBundleMapper().update(downloadedBundle);
    	}
        logger.debug("Updating download_content table");
        List<DownloadedContent> selectedDownloadedContent = profileDao.getDownloadedContentMapper().getByProfileMsisdn(existingMsisdn);
        for (DownloadedContent downloadedContent : selectedDownloadedContent) {
    		downloadedContent.setProfileMsisdn(newMsisdn);
    		profileDao.getDownloadedContentMapper().updateIfNotNull(downloadedContent);
    	}
        logger.debug("Updating greeting table");
        List<Greeting> selectedGreeting = profileDao.getGreetingMapper().getAllByProfileMsisdnServiceIdOrApprovalStatus(existingMsisdn, null, null);
        for (Greeting greeting : selectedGreeting) {
			greeting.setProfileMsisdn(newMsisdn);
			profileDao.getGreetingMapper().updateMsisdn(greeting);
		}
        logger.debug("Updating keymap table");
        List<Keymap> selectedKeymap = profileDao.getKeymapMapper().getByProfileMsisdn(existingMsisdn);
        for (Keymap keymap : selectedKeymap) {
			keymap.setProfileMsisdn(existingMsisdn);
			profileDao.getKeymapMapper().update(keymap);
		}
        logger.debug("Updating playlist table");
        List<Playlist> selectedPlaylist = profileDao.getPlaylistMapper().getByProfileMsisdn(existingMsisdn);
        for (Playlist playlist : selectedPlaylist) {
        	playlist.setProfileMsisdn(newMsisdn);
        	profileDao.getPlaylistMapper().update(playlist);
		}
        logger.debug("Updating prefix table");
        List<Prefix> selectedPrefix = profileDao.getPrefixMapper().getByProfileMsisdn(existingMsisdn);
        for (Prefix prefix : selectedPrefix) {
			prefix.setProfileMsisdn(newMsisdn);
			profileDao.getPrefixMapper().update(prefix);
		}
        logger.debug("Updating profile_extension table");
        List<ProfileExtension> selectedProfileExt = profileDao.getProfileExtensionMapper().getByProfileMsisdn(existingMsisdn);
    	Profile profileObj = new Profile();
        for (ProfileExtension profileExt : selectedProfileExt) {
        	profileObj.setNewMsisdn(newMsisdn);
			profileExt.setProfile(profileObj);
			profileExt.setProfileMsisdn(existingMsisdn);
			logger.info("profileExt: {}", profileExt);
			profileDao.getProfileExtensionMapper().update(profileExt);
		}
        logger.debug("Updating recorded_content table");
        List<RecordedContent> selectedRecordedContent = profileDao.getRecordedContentMapper().getByProfileMsisdn(existingMsisdn);
        for (RecordedContent recordedContent : selectedRecordedContent) {
			recordedContent.setProfileMsisdn(newMsisdn);
			profileDao.getRecordedContentMapper().update(recordedContent);
		}
        logger.debug("Updating recursive_schedule table");
        List<RecursiveSchedule> selectedRecursiveSchedule = profileDao.getRecursiveScheduleMapper().getByProfileMsisdn(existingMsisdn);
        for (RecursiveSchedule recursiveSchedule : selectedRecursiveSchedule) {
			recursiveSchedule.setProfileMsisdn(newMsisdn);
			profileDao.getRecursiveScheduleMapper().update(recursiveSchedule);
		}
        logger.debug("Updating schedule table");
        List<Schedule> selectedSchedule = profileDao.getScheduleMapper().getByProfileMsisdn(existingMsisdn);
        for (Schedule schedule : selectedSchedule) {
			schedule.setProfileMsisdn(newMsisdn);
			profileDao.getScheduleMapper().update(schedule);
		}
        logger.debug("Updating service_feature_blacklist table");
        List<ServiceFeatureBlacklist> selectedServiceFeatureBlackList = profileDao.getServiceFeatureBlacklistMapper().getByMsisdn(existingMsisdn);
        for (ServiceFeatureBlacklist serviceFeatureBlacklist : selectedServiceFeatureBlackList) {
        	serviceFeatureBlacklist.setMsisdn(newMsisdn);
        	profileDao.getServiceFeatureBlacklistMapper().update(serviceFeatureBlacklist);
		}
        
        logger.info("Update success for profile_msisdn in all tables");
    }

	public void validateNewMsisdn(long newMsisdn) throws ApiException, SQLException {
    	Profile newProfile = profileDao.getProfileMapper().getByMsisdn(newMsisdn);
    	if(newProfile != null) {
    		throw new ProfileAlreadyExistedException().set(ApiException.Metadata.MSISDN, newMsisdn);	
    	}
	}
	
	public Profile getProfile(long msisdn) throws SQLException {

        Profile profile = this.profileDao.getProfileMapper().getByMsisdn(msisdn);

        if(profile != null){

            Profile profileCopy = new Profile();
            profileCopy.setMsisdn(profile.getMsisdn());
            profileCopy.setPassword(profile.getPassword());

            if(profile.getLanguage().getId() != null){
                Language language = this.coreDao.getLanguageMapper().getById(profile.getLanguage().getId());
                profileCopy.setLanguage(language);
            }

            profileCopy.setRecordCreateDate(profile.getRecordCreateDate());
            profileCopy.setRecordLastUpdate(profile.getRecordLastUpdate());

            return profileCopy;
        } else {
        	return null;
        }


    }
    

}
