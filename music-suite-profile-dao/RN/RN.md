music-suite-profile-dao v1.1.0 build 7
------------------------------------------
- new methods:
	- ChargingQueueMapper.getCountByProfileMsisdnActionCodeAndDownloadedId
	- DownloadContentRenewalMapper.getCountByDownloadedContentIdAndTransactionId
	- DownloadContentRenewalMapper.getCountByDownloadedContentIdAndNullErrorCode
	- DownloadContentRenewalMapper.getLatestByDownloadedContentId
	- DownloadContentRenewalMapper.getLatestByDownloadedContentIdAndId
- change MyBatis mapping for enable lazy loading

music-suite-profile-dao v1.1.1-SNAPSHOT
------------------------------------------
- fix: ensure suspended content will not be selected for playback
- enhance to support schdule and recursive schedule
- enhance `ProfileExtensionMapper` to support new column `userToggleStatusEnabled`
- add `getCallerGroupActiveOnlyByProfileMsisdnCallerMsisdnAndServiceId` into `CallerListMapper`

music-suite-profile-dao v1.1.1-SNAPSHOT b2
------------------------------------------
- enhance performance for playback related query at `CollectionMapper`

music-suite-profile-dao v1.1.1-SNAPSHOT b3
------------------------------------------
- revise GreetingMapper with new columns and new primary key

music-suite-profile-dao v1.1.1-SNAPSHOT b4
------------------------------------------
- add `ServiceFeatureBlacklistMapper`


music-suite-profile-dao v1.2.0-SNAPSHOT 
-----------------------------------------
- change parent to v1.2.0
- add mapper `SystemConstantsMapper`
- add Maven plugin for check API compatible
- add `remark_5` to `remark_10`, `duration_in_day` into `user_transaction_audit`


music-suite-profile-dao v1.2.0-SNAPSHOT b2
-----------------------------------------
- new methods:
	- DownloadContentMapper.getDistinctServiceIdByProfileMsisdnAndBundleId

## music-suite-profile-dao v1.3.1
- change parent to v1.3.1
- add `ProfilePasswordHistoryMapper`

## music-suite-profile-dao v1.3.1 b2
- add `TacTrackingMapper`