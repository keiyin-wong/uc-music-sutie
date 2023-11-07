music-suite-entities v1.1.0-SNAPSHOT
----------------------------------------
- upgrade parent to v1.1.0
- change `RecursiveScheduleParts` to startTime, endTime
- add `campaignId`, `remark1`, `remark2`, .., `remark5` to `DownloadedContent` and `DownloadedBundle`	
- add `initialCampaignId` to `UserTransactionAudit`
- add `contentProviderId` to `RecordLabel`

music-suite-entities v1.1.0-SNAPSHOT b2
--------------------------------------------
- add `CollectionForPlayback`

music-suite-entities v1.1.1-SNAPSHOT
--------------------------------------
- add new action codes for greeting and gift
- add columns into Greeting


music-suite-entities v1.1.1-SNAPSHOT b2
-----------------------------------------
- add new field for `setAsDefault` in `UserTransactionAudit` which mapped to `reserved_1` for download audit
 
 
music-suite-entities v1.2.4-SNAPSHOT
-----------------------------------------
- change `isGlobalSchedule`, `isSetAsDefault`, `isOriginalPrice` into bit flags and set into `remark_1`
- for gift related action code, move gifteeMsisdn from `remark_1` to `remark_2`
- for feature blacklist, move feature id from `remark_1` to `remark_2`
- code clean up based on SonarLint warning

 
music-suite-entities v1.2.4-SNAPSHOT b2
-----------------------------------------
- add `duration_in_day`, `remark_6` to `remark_10` into `user_transaction_audit`


music-suite-entities v1.2.4-SNAPSHOT b3
--------------------------------------------
- add additional attribute `recordLabelId` to `Bundle`


## music-suite-entities v1.3.2-SNAPSHOT
- add `ProfilePasswordHistory`
- change parent to v1.3.1

## music-suite-entities v1.3.2-SNAPSHOT b2
- add ActionCode enum:
  - `CHANGE_PASSWORD`: 200
  - `RESET_PASSWORD`: 201

## music-suite-entities v1.3.2-SNAPSHOT b3
- add `TacTracking` entity
- add ActionCode enum:
  - `REQUEST_TAC`: 170