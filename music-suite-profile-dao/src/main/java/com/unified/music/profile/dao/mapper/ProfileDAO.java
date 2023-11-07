package com.unified.music.profile.dao.mapper;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ProfileDAO {

	@Autowired
	private ActionMappingMapper actionMappingMapper;
	
	@Autowired
	private CallerBlacklistMapper callerBlacklistMapper;
	
	@Autowired
	private CallerGroupMapper callerGroupMapper;
	
	@Autowired
	private CallerListMapper callerListMapper;
	
	@Autowired
	private CallHistoryMapper callHistoryMapper;
	
	@Autowired
	private ChargingQueueMapper chargingQueueMapper;
	
	@Autowired
	private CollectionMapper collectionMapper;
	
	@Autowired
	private DownloadedBundleMapper downloadedBundleMapper;
	
	@Autowired
	private DownloadedBundleRenewalMapper downloadedBundleRenewalMapper;
	
	@Autowired
	private DownloadedContentMapper downloadedContentMapper;
	
	@Autowired
	private DownloadedContentRenewalMapper downloadedContentRenewalMapper;
	
	@Autowired
	private DownloadQueueMapper downloadQueueMapper;
	
	@Autowired
	private GreetingMapper greetingMapper;
	
	@Autowired
	private GreetingRenewalMapper greetingRenewalMapper;

	@Autowired
	private KeymapMapper keymapMapper;
	
	@Autowired
	private KeymapPartMapper keymapPartMapper;
	
	@Autowired
	private PlaylistItemMapper playlistItemMapper;
	
	@Autowired
	private PlaylistMapper playlistMapper;
	
	@Autowired
	private PrefixMapper prefixMapper;
	
	@Autowired
	private ProfileExtensionMapper profileExtensionMapper;
	
	@Autowired
	private ProfileMapper profileMapper;

	@Autowired
	private ProfilePasswordHistoryMapper profilePasswordHistoryMapper;
	
	@Autowired
	private RecordedContentMapper recordedContentMapper;
	
	@Autowired
	private RecordedContentServiceMapper recordedContentServiceMapper;
	
	@Autowired
	private RecursiveScheduleMapper recursiveScheduleMapper;
	
	@Autowired
	private RecursiveSchedulePartMapper recursiveSchedulePartMapper;
	
	@Autowired
	private ScheduleMapper scheduleMapper;
	
	@Autowired
	private ServicePackageMapper servicePackageMapper;

	@Autowired
	private TacTrackingMapper tacTrackingMapper;
	
	@Autowired
	private UserTransactionAuditMapper userTransactionAuditMapper;
	
	@Autowired
	private WishedContentMapper wishedContentMapper;
	
	@Autowired
	private ServiceFeatureBlacklistMapper serviceFeatureBlacklistMapper;
	
	@Autowired 
	private GlobalScheduleMapper globalScheduleMapper;

	@Autowired
	private SystemConstantsMapper systemConstantsMapper;
	
	public ActionMappingMapper getActionMappingMapper() {
		return actionMappingMapper;
	}

	public void setActionMappingMapper(ActionMappingMapper actionMappingMapper) {
		this.actionMappingMapper = actionMappingMapper;
	}

	public CallerBlacklistMapper getCallerBlacklistMapper() {
		return callerBlacklistMapper;
	}

	public void setCallerBlacklistMapper(CallerBlacklistMapper callerBlacklistMapper) {
		this.callerBlacklistMapper = callerBlacklistMapper;
	}

	public CallerGroupMapper getCallerGroupMapper() {
		return callerGroupMapper;
	}

	public void setCallerGroupMapper(CallerGroupMapper callerGroupMapper) {
		this.callerGroupMapper = callerGroupMapper;
	}

	public CallerListMapper getCallerListMapper() {
		return callerListMapper;
	}

	public void setCallerListMapper(CallerListMapper callerListMapper) {
		this.callerListMapper = callerListMapper;
	}

	public CallHistoryMapper getCallHistoryMapper() {
		return callHistoryMapper;
	}

	public void setCallHistoryMapper(CallHistoryMapper callHistoryMapper) {
		this.callHistoryMapper = callHistoryMapper;
	}

	public ChargingQueueMapper getChargingQueueMapper() {
		return chargingQueueMapper;
	}

	public void setChargingQueueMapper(ChargingQueueMapper chargingQueueMapper) {
		this.chargingQueueMapper = chargingQueueMapper;
	}

	public CollectionMapper getCollectionMapper() {
		return collectionMapper;
	}

	public void setCollectionMapper(CollectionMapper collectionMapper) {
		this.collectionMapper = collectionMapper;
	}

	public DownloadedBundleMapper getDownloadedBundleMapper() {
		return downloadedBundleMapper;
	}

	public void setDownloadedBundleMapper(DownloadedBundleMapper downloadedBundleMapper) {
		this.downloadedBundleMapper = downloadedBundleMapper;
	}

	public DownloadedBundleRenewalMapper getDownloadedBundleRenewalMapper() {
		return downloadedBundleRenewalMapper;
	}

	public void setDownloadedBundleRenewalMapper(DownloadedBundleRenewalMapper downloadedBundleRenewalMapper) {
		this.downloadedBundleRenewalMapper = downloadedBundleRenewalMapper;
	}

	public DownloadedContentMapper getDownloadedContentMapper() {
		return downloadedContentMapper;
	}

	public void setDownloadedContentMapper(DownloadedContentMapper downloadedContentMapper) {
		this.downloadedContentMapper = downloadedContentMapper;
	}

	public DownloadedContentRenewalMapper getDownloadedContentRenewalMapper() {
		return downloadedContentRenewalMapper;
	}

	public void setDownloadedContentRenewalMapper(DownloadedContentRenewalMapper downloadedContentRenewalMapper) {
		this.downloadedContentRenewalMapper = downloadedContentRenewalMapper;
	}

	public DownloadQueueMapper getDownloadQueueMapper() {
		return downloadQueueMapper;
	}

	public void setDownloadQueueMapper(DownloadQueueMapper downloadQueueMapper) {
		this.downloadQueueMapper = downloadQueueMapper;
	}

	public GreetingMapper getGreetingMapper() {
		return greetingMapper;
	}

	public void setGreetingMapper(GreetingMapper greetingMapper) {
		this.greetingMapper = greetingMapper;
	}
	
	public GreetingRenewalMapper getGreetingRenewalMapper() {
		return greetingRenewalMapper;
	}

	public void setGreetingRenewalMapper(GreetingRenewalMapper greetingRenewalMapper) {
		this.greetingRenewalMapper = greetingRenewalMapper;
	}


	public KeymapMapper getKeymapMapper() {
		return keymapMapper;
	}

	public void setKeymapMapper(KeymapMapper keymapMapper) {
		this.keymapMapper = keymapMapper;
	}

	public KeymapPartMapper getKeymapPartMapper() {
		return keymapPartMapper;
	}

	public void setKeymapPartMapper(KeymapPartMapper keymapPartMapper) {
		this.keymapPartMapper = keymapPartMapper;
	}

	public PlaylistItemMapper getPlaylistItemMapper() {
		return playlistItemMapper;
	}

	public void setPlaylistItemMapper(PlaylistItemMapper playlistItemMapper) {
		this.playlistItemMapper = playlistItemMapper;
	}

	public PlaylistMapper getPlaylistMapper() {
		return playlistMapper;
	}

	public void setPlaylistMapper(PlaylistMapper playlistMapper) {
		this.playlistMapper = playlistMapper;
	}

	public PrefixMapper getPrefixMapper() {
		return prefixMapper;
	}

	public void setPrefixMapper(PrefixMapper prefixMapper) {
		this.prefixMapper = prefixMapper;
	}

	public ProfileExtensionMapper getProfileExtensionMapper() {
		return profileExtensionMapper;
	}

	public void setProfileExtensionMapper(ProfileExtensionMapper profileExtensionMapper) {
		this.profileExtensionMapper = profileExtensionMapper;
	}

	public ProfileMapper getProfileMapper() {
		return profileMapper;
	}

	public void setProfileMapper(ProfileMapper profileMapper) {
		this.profileMapper = profileMapper;
	}

	public RecordedContentMapper getRecordedContentMapper() {
		return recordedContentMapper;
	}

	public void setRecordedContentMapper(RecordedContentMapper recordedContentMapper) {
		this.recordedContentMapper = recordedContentMapper;
	}

	public RecordedContentServiceMapper getRecordedContentServiceMapper() {
		return recordedContentServiceMapper;
	}

	public void setRecordedContentServiceMapper(RecordedContentServiceMapper recordedContentServiceMapper) {
		this.recordedContentServiceMapper = recordedContentServiceMapper;
	}

	public RecursiveScheduleMapper getRecursiveScheduleMapper() {
		return recursiveScheduleMapper;
	}

	public void setRecursiveScheduleMapper(RecursiveScheduleMapper recursiveScheduleMapper) {
		this.recursiveScheduleMapper = recursiveScheduleMapper;
	}

	public RecursiveSchedulePartMapper getRecursiveSchedulePartMapper() {
		return recursiveSchedulePartMapper;
	}

	public void setRecursiveSchedulePartMapper(RecursiveSchedulePartMapper recursiveSchedulePartMapper) {
		this.recursiveSchedulePartMapper = recursiveSchedulePartMapper;
	}

	public ScheduleMapper getScheduleMapper() {
		return scheduleMapper;
	}

	public void setScheduleMapper(ScheduleMapper scheduleMapper) {
		this.scheduleMapper = scheduleMapper;
	}

	public ServicePackageMapper getServicePackageMapper() {
		return servicePackageMapper;
	}

	public void setServicePackageMapper(ServicePackageMapper servicePackageMapper) {
		this.servicePackageMapper = servicePackageMapper;
	}

	public UserTransactionAuditMapper getUserTransactionAuditMapper() {
		return userTransactionAuditMapper;
	}

	public void setUserTransactionAuditMapper(UserTransactionAuditMapper userTransactionAuditMapper) {
		this.userTransactionAuditMapper = userTransactionAuditMapper;
	}

	public WishedContentMapper getWishedContentMapper() {
		return wishedContentMapper;
	}

	public void setWishedContentMapper(WishedContentMapper wishedContentMapper) {
		this.wishedContentMapper = wishedContentMapper;
	}

	public ServiceFeatureBlacklistMapper getServiceFeatureBlacklistMapper() {
		return serviceFeatureBlacklistMapper;
	}

	public void setServiceFeatureBlacklistMapper(ServiceFeatureBlacklistMapper serviceFeatureBlacklistMapper) {
		this.serviceFeatureBlacklistMapper = serviceFeatureBlacklistMapper;
	}

	public GlobalScheduleMapper getGlobalScheduleMapper() {
		return globalScheduleMapper;
	}

	public void setGlobalScheduleMapper(GlobalScheduleMapper globalScheduleMapper) {
		this.globalScheduleMapper = globalScheduleMapper;
	}

	public SystemConstantsMapper getSystemConstantsMapper() {
		return systemConstantsMapper;
	}

	public void setSystemConstantsMapper(SystemConstantsMapper systemConstantsMapper) {
		this.systemConstantsMapper = systemConstantsMapper;
	}

	public ProfilePasswordHistoryMapper getProfilePasswordHistoryMapper() {
		return profilePasswordHistoryMapper;
	}

	public void setProfilePasswordHistoryMapper(ProfilePasswordHistoryMapper profilePasswordHistoryMapper) {
		this.profilePasswordHistoryMapper = profilePasswordHistoryMapper;
	}

	public TacTrackingMapper getTacTrackingMapper() {
		return tacTrackingMapper;
	}

	public void setTacTrackingMapper(TacTrackingMapper tacTrackingMapper) {
		this.tacTrackingMapper = tacTrackingMapper;
	}
}
