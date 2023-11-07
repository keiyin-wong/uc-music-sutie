## Guide to use envCelcomRBT
mvn clean package assembly:single -Denv=celcom

## Customized changes
1a. dao/renewalReminder.xml (getIdAndMsisdnFromDownloadedContentForRenewalReminder)

    - Added custom logic: Only remind ala carte users (not legacy)
	
```xml (getIdAndMsisdnFromDownloadedContentForRenewalReminder)
		
		AND 
			renewal_price_id = 2
```
1b. dao/renewalReminder.xml (getIdAndMsisdnFromDownloadedBundleForRenewalReminder)

```xml (getIdAndMsisdnFromDownloadedBundleForRenewalReminder)
		AND 
			renewal_price_id = 9
```

2. Celcom not using system paras & greeting yet
	
	- TERMINATE_PROFILE_DELAY_DURATION_MONTHS
	- TERMINATE_PROFILE_DELAY_DURATION_DAYS

``` plugin.properties
force.terminate.profile.delay.using.system_para=false
```
