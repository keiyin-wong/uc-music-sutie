## Guide to use envZainKuwaitRBT
mvn clean package assembly:single -Denv=zainkuwait

## Customized changes
1. plugin.properties

    - adhocRenewalFile.renewal.immediate.expiry
	
```properties
renewalContentSameDayScheduler.cron=0 0 * ? * * *
renewalBundleSameDayScheduler.cron=0 0 * ? * * *
renewalGreetingSameDayScheduler.cron=0 0 * ? * * *

adhocRenewalFile.renewal.immediate.expiry=true
```