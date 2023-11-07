
# DownloadedBundle

## Properties
Name | Type | Description | Notes
------------ | ------------- | ------------- | -------------
**id** | **Long** |  | 
**gifterMsisdn** | **Long** |  |  [optional]
**transactionId** | **String** |  | 
**bundle** | [**Bundle**](Bundle.md) |  | 
**activationStatus** | [**ActivationStatusEnum**](#ActivationStatusEnum) |  | 
**downloadDate** | [**Date**](Date.md) |  | 
**downloadChannel** | **String** |  | 
**downloadPrice** | [**Price**](Price.md) |  | 
**downloadPriceValue** | **Integer** |  | 
**errorCode** | [**ErrorCodeEnum**](#ErrorCodeEnum) |  | 
**errorDescription** | **String** |  |  [optional]
**renewable** | **Boolean** |  | 
**renewalPrice** | [**Price**](Price.md) |  | 
**dayLifecycle** | **Integer** |  |  [optional]
**reminderDate** | [**Date**](Date.md) |  |  [optional]
**expiryDate** | [**Date**](Date.md) |  | 
**renewalList** | [**List&lt;Renewal&gt;**](Renewal.md) |  | 


<a name="ActivationStatusEnum"></a>
## Enum: ActivationStatusEnum
Name | Value
---- | -----
INACTIVE | &quot;INACTIVE&quot;
ACTIVE | &quot;ACTIVE&quot;
SUSPENDED | &quot;SUSPENDED&quot;


<a name="ErrorCodeEnum"></a>
## Enum: ErrorCodeEnum
Name | Value
---- | -----
SUCCESS | &quot;SUCCESS&quot;



