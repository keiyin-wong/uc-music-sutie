Source Database :
--------------------

IP: 10.168.50.82
Username/Password: unified/unified
Database: music_suite_core, music_suite_profile

IP: 10.168.50.240
Username/Password: root/root
Database: provision



Reference Table:
    `music_suite_core`.`content_artists`
	`music_suite_core`.`artists`
    `music_suite_core`.`content_provider`
    `music_suite_core`.`record_label`
Source Table
    `music_suite_profile`.`user_transaction_audit`
Destination Table: 
    `music_suite_report`.`content_transaction_summary`
    `music_suite_report`.`content_transaction_summary_flat` **NEW**


Reference Table:
Source Table
    `music_suite_profile`.`call_history`
Destination Table: 
    `music_suite_report`.`rbt_call_summary` **NEW: new host_id column**



Reference Table:
    provision.`package_tab`
Source Table
    `provision`.`ups_transaction_tab`
Destination Table: 
    `music_suite_report`.`provisioning_transaction_summary` **NEW: group `ut_reserved1`..`ut_reserved_5` into `remark_1`..`remark5`**
    
    

Reference Table:
    provision.`service_bundle_tab`
    provision.`profile_tab`
Source Table
    provision.`subscription_tab`
Destination Table: 
    `music_suite_report`.`subscriber_snapshot`
	
	
	
Reference Table:
    `music_suite_core`.`content_artists`
	`music_suite_core`.`artists`
    `music_suite_core`.`content_provider`
    `music_suite_core`.`record_label`
Source Table
    `music_suite_profile`.`user_transaction_audit`
Destination Table: 
    `music_suite_report`.`gift_rbt_transaction_summary`
	
	
	
Source Table
    `music_suite_profile`.`user_transaction_audit`
Destination Table: 
    `music_suite_report`.`greeting_transaction_summary`
	
	
	
Reference Table:
    `music_suite_core`.`content_artists`
	`music_suite_core`.`artists`
    `music_suite_core`.`content_provider`
    `music_suite_core`.`record_label`
	`music_suite_core`.`global_schedule`
Source Table
    `music_suite_profile`.`user_transaction_audit`
Destination Table: 
    `music_suite_report`.`pray_rbt_transaction_summary`
	


Source Table
    `music_suite_profile`.`user_transaction_audit`
Destination Table: 
    `music_suite_report`.`pending_approve_pg_snapshot`
	
	
	
   
   
NEW:
-----
- `subscriber_feature_snapshot`: 
	- subscriber with caller list, caller group
	- Pray RBT subscriber
		- active
		- TBC: terminated / deactivated snapshot ?
	- Personal Greeting user
		- active
		- TBC: terminated / suspend / awaiting approval ?
	- **NEW** Subscriber with:
		- only FOC content : TBC if consider DIY / Pray RBT
		- Zain Default : TBC: suggest zain kuwait to drop this 

- **NEW** `blacklisted_user_snapshot`
	- source table: `music_suite_profile`.`service_feature_blacklist`
	- blacklisted unique user count by feature 
	- blacklisted unique user count by ANY feature

- `content_transaction_summary`, `content_transaction_summary_flat`, `gift_rbt_transaction_summary`
	- NEW: duration, is_original_price
		- is_original_price: remark_1 by bit flags: 0b0000010
- `pray_rbt_transaction_summary`
	- query by remark_1 bit flags: 0b00000001
	- NEW : duration, is_original_price
		- is_original_price: remark_1 by bit flags: 0b0000010
- `greeting_transaction_summary`
	- NEW : duration, is_original_price
	- is_original_price: remark_1 by bit flags: 0b0000010

	
- TBC
	- pending SUB callback from Zain Kuwait to UC Soap Service for subscription
	
	
	
	
	
	
	
	
	
	
	
=====================


RBT Subscription Information:
	1. Total Current Subscribers: 
		- `subscriber_snapshot`.`subscriber_count
	2. Active Tones Subscriber:
		- NEW : `downloaded_content`
			- UNIQUE msisdn WITH activation_status 1

	3. Inactive Tones subscriber
		- NEW : exist IN `profile_extension`, `downloaded_content` have zero record activation_status 1

	4. Subscribers With Random playmode Tones
		- NEW: `profile_extension`			
			- `default_greeting_id` IS NULL OR `greeting_as_default` = 0
			- defualt_colelction_id IS NULL
			- global_shuffle = 1

	5. Subscriber with Default Tone enabled
		- NEW: `profile_extension`			
			- `default_greeting_id` IS NULL OR `greeting_as_default` = 0
			- defualt_collection_id IS NOT NULL

	6. Subscribers Using Caller Group Feature
		- `subscriber_feature_snapshot`.`caller_group_user_count`

	7. Pending Subscribers Count,Need To Be Resent From IT
		- TODO: TT to feedback
			- hi Lee, need ur help to check something bout the ups-telco-adapter:

				1) after we send request to telco to subscribe/terminate, how long we wait for their callback ?
				2) any table we can check how much pending request no callback yet ?
				3) any table we can check how many request was being timeout by us ?
					
					1) the one will be check by ups-core for the expiring. 10min is the one discussed last time.
					** 2) the one can be check with the process_cache table with the subaction code = 800. **
	8. Active Subscribers with only Free Tones
		- NEW: UNIQUE msisdn FROM `downloaded_content`.`download_price_id` --> music_suite_core.`price` WHERE VALUE = 0


Count Of Daily Copy Tone
	All column not available
		- NEW : similar to `content_transaction_summary_flat`
			- only include record where remark_1 bit flag with BIT_FLAG_COPY_CONTENT = 0b00001000;
			


Total Count Of Blacklisted MSISDN
	All column not available
		- NEW: similar to content_transaction_summary_flat: 
			- `user_transaction_audit` action_code = 150
			- key column: sub_type, CHANNEL, action_item_id