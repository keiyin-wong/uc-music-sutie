
# Advertisement

## Properties
Name | Type | Description | Notes
------------ | ------------- | ------------- | -------------
**id** | **Long** |  | 
**name** | **String** |  | 
**file** | **String** |  | 
**url** | **String** |  | 
**approvalStatus** | [**ApprovalStatusEnum**](#ApprovalStatusEnum) |  | 
**submittedBy** | **String** |  |  [optional]
**approvedDate** | [**Date**](Date.md) |  | 
**rejectedDate** | [**Date**](Date.md) |  | 
**reviewedBy** | **String** |  |  [optional]
**comment** | **String** |  |  [optional]
**contentProvider** | [**ContentProvider**](ContentProvider.md) |  | 
**enabled** | **Boolean** |  | 
**linkedBundle** | [**Bundle**](Bundle.md) |  |  [optional]
**linkedContent** | [**Content**](Content.md) |  |  [optional]
**targetLanguage** | [**Language**](Language.md) |  |  [optional]
**startSchedule** | [**Date**](Date.md) |  | 
**endSchedule** | [**Date**](Date.md) |  | 
**recordCreateDate** | [**Date**](Date.md) |  | 
**recordLastUpdate** | [**Date**](Date.md) |  | 
**serviceList** | [**List&lt;Service&gt;**](Service.md) |  | 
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



