music-suite-marketing-daemon v1.0.0-SNAPSHOT
==============================================
- Initial release with 2 tasks:
	- Profile processing: to process Celcom DSAA profile (or other import file), and generate file for batch download
	- Batch download: to process incoming text file and trigger content download to music-suite-api
	
music-suite-marketing-damon v1.1.0-SNAPSHOT
================================================
- enhance Profile Processing task to produce song name and USSD shortcut into `remark1`, `remark2`
- new task for "Batch Invitation" to read text file and send invitation to `cms-invitation-api`
	- enhance with cooldown checking based on `downloaded_content_archived`
	
music-suite-marketing-daemon v1.1.0-SNAPSHOT b2
================================================
- Profile Processing task to produce language into `remark3`
- Batch Invitation task to read `remark3` and form SMS based on it

music-suite-marketing-daemon v1.1.0-SNAPSHOT b3
================================================
- use serviceId 20 when send invitation to `cms-invitation-api`


music-suite-marketing-daemon v1.1.0-SNAPSHOT b4
================================================
- Profile Processing task to produce URL into `remark4`
- Batch Invitation task to read `remark4` and form SMS based on it

music-suite-marketing-daemon v1.1.1-SNAPSHOT b4
================================================
- upgrade `cms-api-commons` to v1.1.2-SNAPSHOT
- reading invitation template from `scripts/msg_template.txt`
- determine user preferred language by nationality
- support UTF-8 template


music-suite-marketing-daemon v1.2.0-SNAPSHOT
==============================================
- upgrade `uc-spring-batch` to v1.2.0-SNAPSHOT
- add 2 new tasks for Celcom Smart Prov Phase 2 CR:
	- `processTopup.cron`
	- `processValidTopup.cron`
- enhanced Groovy script to determined download channel by `billing_subscriber_id` 
- correction on music-suite-api call to remove `setAsDefault` flag


music-suite-marketing-daemon v1.3.0-SNAPSHOT
==============================================
- CR-Celcom-22-005-R01-CMT-Smart Provisioning Bundle Offering
- add 2 new tasks:
	- `processProfileBundle`
	- `batchDownloadBundle`