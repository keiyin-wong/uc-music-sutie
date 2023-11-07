
# DownloadedContent

## Properties
Name | Type | Description | Notes
------------ | ------------- | ------------- | -------------
**id** | **Long** |  | 
**gifterMsisdn** | **Long** |  |  [optional]
**transactionId** | **String** |  | 
**content** | [**Content**](Content.md) |  | 
**bundle** | [**Bundle**](Bundle.md) |  |  [optional]
**globalScheduleId** | **Long** |  |  [optional]
**servicePackageId** | **Integer** | If not available, it means this content was not linked to any subscription profile (i.e. ala-carte download |  [optional]
**activationStatus** | [**ActivationStatusEnum**](#ActivationStatusEnum) |  | 
**downloadDate** | [**Date**](Date.md) |  | 
**downloadChannel** | **String** |  | 
**downloadPrice** | [**Price**](Price.md) |  | 
**downloadPriceValue** | **Integer** |  | 
**errorCode** | **Integer** |  | 
**errorDescription** | **String** |  |  [optional]
**renewable** | **Boolean** |  | 
**renewalPrice** | [**Price**](Price.md) |  | 
**dayLifecycle** | **Integer** |  |  [optional]
**reminderDate** | [**Date**](Date.md) |  |  [optional]
**expiryDate** | [**Date**](Date.md) |  | 
**campaignId** | **Integer** |  |  [optional]
**remark1** | **String** |  |  [optional]
**remark2** | **String** |  |  [optional]
**remark3** | **String** |  |  [optional]
**remark4** | **String** |  |  [optional]
**remark5** | **String** |  |  [optional]
**renewalList** | [**List&lt;Renewal&gt;**](Renewal.md) |  | 


<a name="ActivationStatusEnum"></a>
## Enum: ActivationStatusEnum
Name | Value
---- | -----
INACTIVE | &quot;INACTIVE&quot;
ACTIVE | &quot;ACTIVE&quot;
SUSPENDED | &quot;SUSPENDED&quot;



