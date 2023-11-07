package com.unified.music.api.repository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.unified.music.profile.dao.mapper.*;

@Component
public class ProfileRepository {
	
	@Autowired
	public ActionMappingMapper actionMappingMapper;
	
	@Autowired
	public CallerBlacklistMapper callerBlacklistMapper;
	
	@Autowired
	public CallerGroupMapper callerGroupMapper;
	
	@Autowired
	public CallerListMapper callerListMapper;
	
	@Autowired
	public CallHistoryMapper callHistoryMapper;
	
	@Autowired
	public ChargingQueueMapper chargingQueueMapper;
	
	@Autowired
	public CollectionMapper collectionMapper;
	
	@Autowired
	public DownloadedBundleMapper downloadedBundleMapper;
	
	@Autowired
	public DownloadedBundleRenewalMapper downloadedBundleRenewalMapper;
	
	@Autowired
	public DownloadedContentMapper downloadedContentMapper;
	
	@Autowired
	public DownloadedContentRenewalMapper downloadedContentRenewalMapper;
	
	@Autowired
	public DownloadQueueMapper downloadQueueMapper;
	
	@Autowired
	public GreetingMapper greetingMapper;
	
	@Autowired
	public KeymapMapper keymapMapper;
	
	@Autowired
	public KeymapPartMapper keymapPartMapper;
	
	@Autowired
	public PlaylistItemMapper playlistItemMapper;
	
	@Autowired
	public PlaylistMapper playlistMapper;
	
	@Autowired
	public PrefixMapper prefixMapper;
	
	@Autowired
	public ProfileExtensionMapper profileExtensionMapper;
	
	@Autowired
	public ProfileMapper profileMapper;
	
	@Autowired
	public RecordedContentMapper recordedContentMapper;
	
	@Autowired
	public RecordedContentServiceMapper recordedContentServiceMapper;
	
	@Autowired
	public RecursiveScheduleMapper recursiveScheduleMapper;
	
	@Autowired
	public RecursiveSchedulePartMapper recursiveSchedulePartMapper;
	
	@Autowired
	public ScheduleMapper scheduleMapper;
	
	@Autowired
	public ServicePackageMapper servicePackageMapper;
	
	@Autowired
	public UserTransactionAuditMapper userTransactionAuditMapper;
	
	@Autowired
	public WishedContentMapper wishedContentMapper;
}
