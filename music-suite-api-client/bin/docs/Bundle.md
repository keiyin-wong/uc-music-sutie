
# Bundle

## Properties
Name | Type | Description | Notes
------------ | ------------- | ------------- | -------------
**id** | **Long** |  | 
**name** | **String** |  | 
**approvalStatus** | [**ApprovalStatusEnum**](#ApprovalStatusEnum) |  | 
**submittedBy** | **String** |  |  [optional]
**approvedDate** | [**Date**](Date.md) |  | 
**rejectedDate** | [**Date**](Date.md) |  | 
**reviewedBy** | **String** |  |  [optional]
**comment** | **String** |  |  [optional]
**contentProvider** | [**ContentProvider**](ContentProvider.md) |  | 
**description** | **String** |  | 
**recommended** | **Boolean** |  | 
**releaseDate** | [**Date**](Date.md) |  | 
**deactivationDate** | [**Date**](Date.md) |  | 
**giftAllowed** | **Boolean** |  | 
**swapAllowed** | **Boolean** |  | 
**charged** | **Boolean** |  | 
**renewable** | **Boolean** |  | 
**downloadPrice** | [**Price**](Price.md) |  | 
**renewalPrice** | [**Price**](Price.md) |  | 
**dayLifecycle** | **Integer** |  | 
**renewalDayLifecycle** | **Integer** |  |  [optional]
**dayLifecycleUnit** | **String** |  |  [optional]
**renewalDayLifecycleUnit** | **String** |  |  [optional]
**displayPosition** | **Integer** |  | 
**show** | **Boolean** |  | 
**recordCreateDate** | [**Date**](Date.md) |  | 
**recordLastUpdate** | [**Date**](Date.md) |  | 
**bundleItemList** | [**List&lt;BundleItem&gt;**](BundleItem.md) |  | 
**translationList** | [**List&lt;Translation&gt;**](Translation.md) |  | 
**promptUrl** | **String** |  | 
**approvalStatusDescription** | **String** |  | 
**promptFile** | **String** |  | 
**defaultBundleItemList** | [**List&lt;BundleItem&gt;**](BundleItem.md) |  | 


<a name="ApprovalStatusEnum"></a>
## Enum: ApprovalStatusEnum
Name | Value
---- | -----
PENDING | &quot;PENDING&quot;
APPROVED | &quot;APPROVED&quot;
REJECTED | &quot;REJECTED&quot;
APPROVED_AND_EDITED | &quot;APPROVED_AND_EDITED&quot;
OUTDATED_DRAFT | &quot;OUTDATED_DRAFT&quot;
REJECTED_AND_ARCHIVED | &quot;REJECTED_AND_ARCHIVED&quot;
APPROVED_AND_ARCHIVED | &quot;APPROVED_AND_ARCHIVED&quot;



