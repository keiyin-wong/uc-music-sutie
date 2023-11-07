
# Artist

## Properties
Name | Type | Description | Notes
------------ | ------------- | ------------- | -------------
**id** | **Long** |  | 
**name** | **String** |  | 
**approvalStatusValue** | **Integer** |  |  [optional]
**approvalStatus** | [**ApprovalStatusEnum**](#ApprovalStatusEnum) |  | 
**submittedBy** | **String** |  |  [optional]
**approvedDate** | [**Date**](Date.md) |  | 
**rejectedDate** | [**Date**](Date.md) |  | 
**reviewedBy** | **String** |  |  [optional]
**comment** | **String** |  |  [optional]
**contentProvider** | [**ContentProvider**](ContentProvider.md) |  | 
**description** | **String** |  | 
**recommended** | **Boolean** |  | 
**displayPosition** | **Integer** |  |  [optional]
**show** | **Boolean** |  | 
**recordCreateDate** | [**Date**](Date.md) |  | 
**recordLastUpdate** | [**Date**](Date.md) |  | 
**translationList** | [**List&lt;Translation&gt;**](Translation.md) |  | 
**pictureList** | [**List&lt;Picture&gt;**](Picture.md) |  | 
**approvedBy** | **String** |  |  [optional]
**lastModifiedBy** | **String** |  |  [optional]
**createdBy** | **String** |  |  [optional]
**tagList** | [**List&lt;Tag&gt;**](Tag.md) |  | 
**genreList** | [**List&lt;Genre&gt;**](Genre.md) |  | 
**promptFile** | **String** |  | 
**promptUrl** | **String** |  | 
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



