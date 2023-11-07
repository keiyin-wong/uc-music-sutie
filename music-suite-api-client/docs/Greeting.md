
# Greeting

## Properties
Name | Type | Description | Notes
------------ | ------------- | ------------- | -------------
**id** | **Long** |  | 
**profileMsisdn** | **Long** |  |  [optional]
**transactionId** | **String** |  |  [optional]
**file** | **String** |  | 
**url** | **String** |  | 
**approvalStatusValue** | **Integer** |  |  [optional]
**approvalStatus** | [**ApprovalStatusEnum**](#ApprovalStatusEnum) |  | 
**reviewedBy** | **String** |  |  [optional]
**approvedDate** | [**Date**](Date.md) |  | 
**rejectedDate** | [**Date**](Date.md) |  | 
**rejectedReason** | **String** |  |  [optional]
**downloadChannelId** | **Integer** |  |  [optional]
**downloadPrice** | [**Price**](Price.md) |  |  [optional]
**errorCode** | **Integer** |  | 
**errorDescription** | **String** |  |  [optional]
**defaultUponApproval** | **Boolean** |  |  [optional]
**enabled** | **Boolean** |  | 
**activationStatus** | [**ActivationStatusEnum**](#ActivationStatusEnum) |  | 
**renewable** | **Boolean** |  | 
**renewalPrice** | [**Price**](Price.md) |  | 
**dayLifecycle** | **Integer** |  | 
**reminderDate** | [**Date**](Date.md) |  | 
**expiryDate** | [**Date**](Date.md) |  | 
**recordCreateDate** | [**Date**](Date.md) |  |  [optional]
**recordLastUpdate** | [**Date**](Date.md) |  |  [optional]
**renewalList** | [**List&lt;Renewal&gt;**](Renewal.md) |  | 
**approvalStatusDescription** | **String** |  | 


<a name="ApprovalStatusEnum"></a>
## Enum: ApprovalStatusEnum
Name | Value
---- | -----
INCOMPLETE | &quot;INCOMPLETE&quot;
PENDING | &quot;PENDING&quot;
APPROVED | &quot;APPROVED&quot;
REJECTED | &quot;REJECTED&quot;
REJECTED_AND_EDITED | &quot;REJECTED_AND_EDITED&quot;
APPROVED_AND_EDITED | &quot;APPROVED_AND_EDITED&quot;
OUTDATED_DRAFT | &quot;OUTDATED_DRAFT&quot;
REJECTED_AND_ARCHIVED | &quot;REJECTED_AND_ARCHIVED&quot;
APPROVED_AND_ARCHIVED | &quot;APPROVED_AND_ARCHIVED&quot;


<a name="ActivationStatusEnum"></a>
## Enum: ActivationStatusEnum
Name | Value
---- | -----
INACTIVE | &quot;INACTIVE&quot;
ACTIVE | &quot;ACTIVE&quot;
SUSPENDED | &quot;SUSPENDED&quot;



