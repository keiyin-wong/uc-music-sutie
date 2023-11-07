
# Content

## Properties
Name | Type | Description | Notes
------------ | ------------- | ------------- | -------------
**id** | **Long** |  | 
**name** | **String** |  | 
**version** | **Integer** |  |  [optional]
**approvalStatusValue** | **Integer** |  |  [optional]
**approvalStatus** | [**ApprovalStatusEnum**](#ApprovalStatusEnum) |  | 
**submittedBy** | **String** |  |  [optional]
**approvedDate** | [**Date**](Date.md) |  | 
**rejectedDate** | [**Date**](Date.md) |  | 
**reviewedBy** | **String** |  |  [optional]
**comment** | **String** |  |  [optional]
**releaseDate** | [**Date**](Date.md) |  |  [optional]
**deactivationDate** | [**Date**](Date.md) |  |  [optional]
**displayPosition** | **Integer** |  | 
**show** | **Boolean** |  | 
**isrcCode** | **String** |  |  [optional]
**contentProvider** | [**ContentProvider**](ContentProvider.md) |  | 
**description** | **String** |  | 
**recommended** | **Boolean** |  | 
**recordLabel** | [**RecordLabel**](RecordLabel.md) |  |  [optional]
**recordCreateDate** | [**Date**](Date.md) |  | 
**recordLastUpdate** | [**Date**](Date.md) |  | 
**language** | [**Language**](Language.md) |  | 
**contentPlaybackList** | [**List&lt;ContentPlayback&gt;**](ContentPlayback.md) |  | 
**contentStreamList** | [**List&lt;ContentStream&gt;**](ContentStream.md) |  | 
**contentPreviewList** | [**List&lt;ContentPreview&gt;**](ContentPreview.md) |  | 
**contentServiceList** | [**List&lt;ContentService&gt;**](ContentService.md) |  | 
**translationList** | [**List&lt;Translation&gt;**](Translation.md) |  | 
**approvedBy** | **String** |  |  [optional]
**lastModifiedBy** | **String** |  |  [optional]
**createdBy** | **String** |  |  [optional]
**promptUrl** | **String** |  | 
**approvalStatusDescription** | **String** |  | 
**promptFile** | **String** |  | 
**tagList** | [**List&lt;Tag&gt;**](Tag.md) |  | 
**artistList** | [**List&lt;Artist&gt;**](Artist.md) |  | 
**genreList** | [**List&lt;Genre&gt;**](Genre.md) |  | 
**albumList** | [**List&lt;Album&gt;**](Album.md) |  | 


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



