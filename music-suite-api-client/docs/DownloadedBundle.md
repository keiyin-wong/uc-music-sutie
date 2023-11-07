
# DownloadedBundle

## Properties
Name | Type | Description | Notes
------------ | ------------- | ------------- | -------------
**id** | **Long** |  | 
**gifterMsisdn** | **Long** |  |  [optional]
**transactionId** | **String** |  | 
**collectionEntries** | [**List&lt;CollectionEntry&gt;**](CollectionEntry.md) |  |  [optional]
**bundle** | [**Bundle**](Bundle.md) |  | 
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
**renewalPriceValue** | **Integer** |  | 


<a name="ActivationStatusEnum"></a>
## Enum: ActivationStatusEnum
Name | Value
---- | -----
INACTIVE | &quot;INACTIVE&quot;
ACTIVE | &quot;ACTIVE&quot;
SUSPENDED | &quot;SUSPENDED&quot;



