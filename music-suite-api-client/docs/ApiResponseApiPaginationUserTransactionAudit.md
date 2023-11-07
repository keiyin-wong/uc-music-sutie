
# ApiResponseApiPaginationUserTransactionAudit

## Properties
Name | Type | Description | Notes
------------ | ------------- | ------------- | -------------
**referenceId** | **String** | A unique reference id for this response. | 
**status** | **String** | Status of the request, possible value is \&quot;success\&quot; - All went well, and (usually) some data was returned., \&quot;fail\&quot; - There was a problem with the data submitted, or some pre-condition of the API call wasn&#39;t satisfied. \&quot;error\&quot; - An error occurred in processing the request, i.e. an exception was thrown. Message property will normally have description for the error. | 
**message** | **String** | A meaningful, end-user-readable or log-worthy message, explaining what went wrong. |  [optional]
**code** | **Integer** | A numeric code corresponding to the error, if applicable |  [optional]
**data** | [**ApiPaginationUserTransactionAudit**](ApiPaginationUserTransactionAudit.md) | Acts as the wrapper for any data returned by the API call. If the call returns no data, data should be set to null. |  [optional]
**underlyingError** | **String** | Underlying error for debugging purpose |  [optional]



