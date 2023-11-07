
# CuratedListOfBundles

## Properties
Name | Type | Description | Notes
------------ | ------------- | ------------- | -------------
**id** | **Long** |  |  [optional]
**name** | **String** |  |  [optional]
**description** | **String** |  |  [optional]
**show** | **Boolean** |  |  [optional]
**approvalStatusValue** | **Integer** |  |  [optional]
**approvalStatus** | [**ApprovalStatusEnum**](#ApprovalStatusEnum) |  | 
**version** | **Integer** |  |  [optional]
**createdBy** | **String** |  |  [optional]
**lastModifiedBy** | **String** |  |  [optional]
**approvedBy** | **String** |  |  [optional]
**listType** | **Integer** |  |  [optional]
**remark1** | **String** |  |  [optional]
**remark2** | **String** |  |  [optional]
**remark3** | **String** |  |  [optional]
**remark4** | **String** |  |  [optional]
**remark5** | **String** |  |  [optional]
**approvedDate** | [**Date**](Date.md) |  |  [optional]
**recordCreateDate** | [**Date**](Date.md) |  |  [optional]
**recordLastUpdate** | [**Date**](Date.md) |  |  [optional]
**bundleListList** | [**List&lt;BundleList&gt;**](BundleList.md) |  |  [optional]
**bundleList** | [**List&lt;Bundle&gt;**](Bundle.md) |  | 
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



