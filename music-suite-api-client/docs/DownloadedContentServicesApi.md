# DownloadedContentServicesApi

All URIs are relative to *http://localhost/music-suite*

Method | HTTP request | Description
------------- | ------------- | -------------
[**activateByService**](DownloadedContentServicesApi.md#activateByService) | **PUT** /service/{serviceCode}/profile/{msisdn}/downloaded-content/{downloadedContentId}/activate | 
[**callbackByService**](DownloadedContentServicesApi.md#callbackByService) | **PUT** /service/{serviceCode}/profile/{msisdn}/downloaded-content/{downloadedContentId}/callback | 
[**cancelPendingDownload**](DownloadedContentServicesApi.md#cancelPendingDownload) | **POST** /service/{serviceCode}/profile/{msisdn}/downloaded-content/cancel-pending-download | Cancel pending download request by MSISDN and Content ID, audit log and notification as failed download
[**deactivateByService**](DownloadedContentServicesApi.md#deactivateByService) | **PUT** /service/{serviceCode}/profile/{msisdn}/downloaded-content/{downloadedContentId}/deactivate | 
[**deleteByService**](DownloadedContentServicesApi.md#deleteByService) | **DELETE** /service/{serviceCode}/profile/{msisdn}/downloaded-content/{downloadedContentId} | Delete song from collection
[**forceTerminate**](DownloadedContentServicesApi.md#forceTerminate) | **DELETE** /service/{serviceCode}/profile/{msisdn}/downloaded-content/{downloadedContentId}/channel/{channelId}/force-terminate/{reason} | Forced delete of song from collection for a specified reason. Used by music-suite-daemon only
[**getByServiceAll**](DownloadedContentServicesApi.md#getByServiceAll) | **GET** /service/{serviceCode}/profile/{msisdn}/downloaded-content/all | 
[**getByServiceAndId**](DownloadedContentServicesApi.md#getByServiceAndId) | **GET** /service/{serviceCode}/profile/{msisdn}/downloaded-content/{downloadedContentId} | 
[**getFlattenDownloadedContentByServiceAll**](DownloadedContentServicesApi.md#getFlattenDownloadedContentByServiceAll) | **GET** /service/{serviceCode}/profile/{msisdn}/downloaded-content/flat/all | 
[**getGlobalScheduleOnlyByService**](DownloadedContentServicesApi.md#getGlobalScheduleOnlyByService) | **GET** /service/{serviceCode}/profile/{msisdn}/downloaded-content/global-schedule-only | Get list of global schedule content downloaded (i.e. Prayer RBT)
[**insertByService**](DownloadedContentServicesApi.md#insertByService) | **POST** /service/{serviceCode}/profile/{msisdn}/downloaded-content | Download song into collection. Response from this method is acknowledgement, not final result.
[**insertByServiceForCS**](DownloadedContentServicesApi.md#insertByServiceForCS) | **POST** /service/{serviceCode}/profile/{msisdn}/downloaded-content/insert-by-service | Download song into collection. Response from this method is acknowledgement, not final result. (For CS)
[**insertRenewalByService**](DownloadedContentServicesApi.md#insertRenewalByService) | **POST** /service/{serviceCode}/profile/{msisdn}/downloaded-content/{downloadedContentId}/renewal | 
[**postDeleteByService**](DownloadedContentServicesApi.md#postDeleteByService) | **POST** /service/{serviceCode}/profile/{msisdn}/downloaded-content/delete/{downloadedContentId} | Delete song from collection
[**postDeleteByServiceAndContentId**](DownloadedContentServicesApi.md#postDeleteByServiceAndContentId) | **POST** /service/{serviceCode}/profile/{msisdn}/downloaded-content/delete-by-content-id/{contentId} | Delete song from collection, by content ID
[**replaceContentSystem**](DownloadedContentServicesApi.md#replaceContentSystem) | **POST** /service/{serviceCode}/profile/{msisdn}/downloaded-content/replace/{existingContentId}/with/{newContentId}/system | Replace song from collection, system trigger
[**replaceContentUser**](DownloadedContentServicesApi.md#replaceContentUser) | **POST** /service/{serviceCode}/profile/{msisdn}/downloaded-content/replace/{existingContentId}/with/{newContentId}/user | Replace song from collection, user trigger
[**suspendByService**](DownloadedContentServicesApi.md#suspendByService) | **PUT** /service/{serviceCode}/profile/{msisdn}/downloaded-content/{downloadedContentId}/suspend | 
[**triggerUpsReminder**](DownloadedContentServicesApi.md#triggerUpsReminder) | **POST** /service/{serviceCode}/profile/{msisdn}/downloaded-content/{downloadedContentId}/channel/{channelId}/reminder | 
[**updateByService**](DownloadedContentServicesApi.md#updateByService) | **PUT** /service/{serviceCode}/profile/{msisdn}/downloaded-content/{downloadedContentId} | 
[**validateInsertByService**](DownloadedContentServicesApi.md#validateInsertByService) | **POST** /service/{serviceCode}/profile/{msisdn}/downloaded-content/validate | 
[**validateUpdateByService**](DownloadedContentServicesApi.md#validateUpdateByService) | **PUT** /service/{serviceCode}/profile/{msisdn}/downloaded-content/{downloadedContentId}/validate | 


<a name="activateByService"></a>
# **activateByService**
> ApiResponseBoolean activateByService(referenceId, serviceCode, msisdn, downloadedContentId)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiClient;
//import com.unified.api_client.invoker.ApiException;
//import com.unified.api_client.invoker.Configuration;
//import com.unified.api_client.invoker.auth.*;
//import com.unified.music.api_client.DownloadedContentServicesApi;

ApiClient defaultClient = Configuration.getDefaultApiClient();

// Configure API key authorization: bearerToken
ApiKeyAuth bearerToken = (ApiKeyAuth) defaultClient.getAuthentication("bearerToken");
bearerToken.setApiKey("YOUR API KEY");
// Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
//bearerToken.setApiKeyPrefix("Token");

DownloadedContentServicesApi apiInstance = new DownloadedContentServicesApi();
String referenceId = "referenceId_example"; // String | 
String serviceCode = "serviceCode_example"; // String | 
Long msisdn = 789L; // Long | 
Long downloadedContentId = 789L; // Long | 
try {
    ApiResponseBoolean result = apiInstance.activateByService(referenceId, serviceCode, msisdn, downloadedContentId);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling DownloadedContentServicesApi#activateByService");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **serviceCode** | **String**|  |
 **msisdn** | **Long**|  |
 **downloadedContentId** | **Long**|  |

### Return type

[**ApiResponseBoolean**](ApiResponseBoolean.md)

### Authorization

[bearerToken](../README.md#bearerToken)

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a name="callbackByService"></a>
# **callbackByService**
> ApiResponseBoolean callbackByService(referenceId, serviceCode, msisdn, downloadedContentId, transactionId, campaignId, errorCode, errorDescription)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiClient;
//import com.unified.api_client.invoker.ApiException;
//import com.unified.api_client.invoker.Configuration;
//import com.unified.api_client.invoker.auth.*;
//import com.unified.music.api_client.DownloadedContentServicesApi;

ApiClient defaultClient = Configuration.getDefaultApiClient();

// Configure API key authorization: bearerToken
ApiKeyAuth bearerToken = (ApiKeyAuth) defaultClient.getAuthentication("bearerToken");
bearerToken.setApiKey("YOUR API KEY");
// Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
//bearerToken.setApiKeyPrefix("Token");

DownloadedContentServicesApi apiInstance = new DownloadedContentServicesApi();
String referenceId = "referenceId_example"; // String | 
String serviceCode = "serviceCode_example"; // String | 
Long msisdn = 789L; // Long | 
Long downloadedContentId = 789L; // Long | 
String transactionId = "transactionId_example"; // String | 
Long campaignId = -1L; // Long | Campaign ID (for logging purpose only)
Integer errorCode = 56; // Integer | 
String errorDescription = "errorDescription_example"; // String | 
try {
    ApiResponseBoolean result = apiInstance.callbackByService(referenceId, serviceCode, msisdn, downloadedContentId, transactionId, campaignId, errorCode, errorDescription);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling DownloadedContentServicesApi#callbackByService");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **serviceCode** | **String**|  |
 **msisdn** | **Long**|  |
 **downloadedContentId** | **Long**|  |
 **transactionId** | **String**|  |
 **campaignId** | **Long**| Campaign ID (for logging purpose only) | [optional] [default to -1]
 **errorCode** | **Integer**|  | [optional]
 **errorDescription** | **String**|  | [optional]

### Return type

[**ApiResponseBoolean**](ApiResponseBoolean.md)

### Authorization

[bearerToken](../README.md#bearerToken)

### HTTP request headers

 - **Content-Type**: application/x-www-form-urlencoded
 - **Accept**: application/json

<a name="cancelPendingDownload"></a>
# **cancelPendingDownload**
> ApiResponseBoolean cancelPendingDownload(referenceId, serviceCode, msisdn, contentId, errorCode, errorDescription)

Cancel pending download request by MSISDN and Content ID, audit log and notification as failed download



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiClient;
//import com.unified.api_client.invoker.ApiException;
//import com.unified.api_client.invoker.Configuration;
//import com.unified.api_client.invoker.auth.*;
//import com.unified.music.api_client.DownloadedContentServicesApi;

ApiClient defaultClient = Configuration.getDefaultApiClient();

// Configure API key authorization: bearerToken
ApiKeyAuth bearerToken = (ApiKeyAuth) defaultClient.getAuthentication("bearerToken");
bearerToken.setApiKey("YOUR API KEY");
// Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
//bearerToken.setApiKeyPrefix("Token");

DownloadedContentServicesApi apiInstance = new DownloadedContentServicesApi();
String referenceId = "referenceId_example"; // String | 
String serviceCode = "serviceCode_example"; // String | 
Long msisdn = 789L; // Long | 
Long contentId = 789L; // Long | 
Integer errorCode = 56; // Integer | 
String errorDescription = "errorDescription_example"; // String | 
try {
    ApiResponseBoolean result = apiInstance.cancelPendingDownload(referenceId, serviceCode, msisdn, contentId, errorCode, errorDescription);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling DownloadedContentServicesApi#cancelPendingDownload");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **serviceCode** | **String**|  |
 **msisdn** | **Long**|  |
 **contentId** | **Long**|  |
 **errorCode** | **Integer**|  |
 **errorDescription** | **String**|  |

### Return type

[**ApiResponseBoolean**](ApiResponseBoolean.md)

### Authorization

[bearerToken](../README.md#bearerToken)

### HTTP request headers

 - **Content-Type**: application/x-www-form-urlencoded
 - **Accept**: application/json

<a name="deactivateByService"></a>
# **deactivateByService**
> ApiResponseBoolean deactivateByService(referenceId, serviceCode, msisdn, downloadedContentId)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiClient;
//import com.unified.api_client.invoker.ApiException;
//import com.unified.api_client.invoker.Configuration;
//import com.unified.api_client.invoker.auth.*;
//import com.unified.music.api_client.DownloadedContentServicesApi;

ApiClient defaultClient = Configuration.getDefaultApiClient();

// Configure API key authorization: bearerToken
ApiKeyAuth bearerToken = (ApiKeyAuth) defaultClient.getAuthentication("bearerToken");
bearerToken.setApiKey("YOUR API KEY");
// Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
//bearerToken.setApiKeyPrefix("Token");

DownloadedContentServicesApi apiInstance = new DownloadedContentServicesApi();
String referenceId = "referenceId_example"; // String | 
String serviceCode = "serviceCode_example"; // String | 
Long msisdn = 789L; // Long | 
Long downloadedContentId = 789L; // Long | 
try {
    ApiResponseBoolean result = apiInstance.deactivateByService(referenceId, serviceCode, msisdn, downloadedContentId);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling DownloadedContentServicesApi#deactivateByService");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **serviceCode** | **String**|  |
 **msisdn** | **Long**|  |
 **downloadedContentId** | **Long**|  |

### Return type

[**ApiResponseBoolean**](ApiResponseBoolean.md)

### Authorization

[bearerToken](../README.md#bearerToken)

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a name="deleteByService"></a>
# **deleteByService**
> ApiResponseBoolean deleteByService(referenceId, serviceCode, msisdn, downloadedContentId)

Delete song from collection



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiClient;
//import com.unified.api_client.invoker.ApiException;
//import com.unified.api_client.invoker.Configuration;
//import com.unified.api_client.invoker.auth.*;
//import com.unified.music.api_client.DownloadedContentServicesApi;

ApiClient defaultClient = Configuration.getDefaultApiClient();

// Configure API key authorization: bearerToken
ApiKeyAuth bearerToken = (ApiKeyAuth) defaultClient.getAuthentication("bearerToken");
bearerToken.setApiKey("YOUR API KEY");
// Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
//bearerToken.setApiKeyPrefix("Token");

DownloadedContentServicesApi apiInstance = new DownloadedContentServicesApi();
String referenceId = "referenceId_example"; // String | 
String serviceCode = "serviceCode_example"; // String | 
Long msisdn = 789L; // Long | 
Long downloadedContentId = 789L; // Long | 
try {
    ApiResponseBoolean result = apiInstance.deleteByService(referenceId, serviceCode, msisdn, downloadedContentId);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling DownloadedContentServicesApi#deleteByService");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **serviceCode** | **String**|  |
 **msisdn** | **Long**|  |
 **downloadedContentId** | **Long**|  |

### Return type

[**ApiResponseBoolean**](ApiResponseBoolean.md)

### Authorization

[bearerToken](../README.md#bearerToken)

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a name="forceTerminate"></a>
# **forceTerminate**
> ApiResponseBoolean forceTerminate(referenceId, serviceCode, msisdn, downloadedContentId, channelId, reason)

Forced delete of song from collection for a specified reason. Used by music-suite-daemon only



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiClient;
//import com.unified.api_client.invoker.ApiException;
//import com.unified.api_client.invoker.Configuration;
//import com.unified.api_client.invoker.auth.*;
//import com.unified.music.api_client.DownloadedContentServicesApi;

ApiClient defaultClient = Configuration.getDefaultApiClient();

// Configure API key authorization: bearerToken
ApiKeyAuth bearerToken = (ApiKeyAuth) defaultClient.getAuthentication("bearerToken");
bearerToken.setApiKey("YOUR API KEY");
// Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
//bearerToken.setApiKeyPrefix("Token");

DownloadedContentServicesApi apiInstance = new DownloadedContentServicesApi();
String referenceId = "referenceId_example"; // String | 
String serviceCode = "serviceCode_example"; // String | 
Long msisdn = 789L; // Long | 
Long downloadedContentId = 789L; // Long | 
Long channelId = 789L; // Long | 
String reason = "reason_example"; // String | 
try {
    ApiResponseBoolean result = apiInstance.forceTerminate(referenceId, serviceCode, msisdn, downloadedContentId, channelId, reason);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling DownloadedContentServicesApi#forceTerminate");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **serviceCode** | **String**|  |
 **msisdn** | **Long**|  |
 **downloadedContentId** | **Long**|  |
 **channelId** | **Long**|  |
 **reason** | **String**|  |

### Return type

[**ApiResponseBoolean**](ApiResponseBoolean.md)

### Authorization

[bearerToken](../README.md#bearerToken)

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a name="getByServiceAll"></a>
# **getByServiceAll**
> ApiResponseListDownloadedContent getByServiceAll(referenceId, serviceCode, msisdn)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiClient;
//import com.unified.api_client.invoker.ApiException;
//import com.unified.api_client.invoker.Configuration;
//import com.unified.api_client.invoker.auth.*;
//import com.unified.music.api_client.DownloadedContentServicesApi;

ApiClient defaultClient = Configuration.getDefaultApiClient();

// Configure API key authorization: bearerToken
ApiKeyAuth bearerToken = (ApiKeyAuth) defaultClient.getAuthentication("bearerToken");
bearerToken.setApiKey("YOUR API KEY");
// Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
//bearerToken.setApiKeyPrefix("Token");

DownloadedContentServicesApi apiInstance = new DownloadedContentServicesApi();
String referenceId = "referenceId_example"; // String | 
String serviceCode = "serviceCode_example"; // String | 
Long msisdn = 789L; // Long | 
try {
    ApiResponseListDownloadedContent result = apiInstance.getByServiceAll(referenceId, serviceCode, msisdn);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling DownloadedContentServicesApi#getByServiceAll");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **serviceCode** | **String**|  |
 **msisdn** | **Long**|  |

### Return type

[**ApiResponseListDownloadedContent**](ApiResponseListDownloadedContent.md)

### Authorization

[bearerToken](../README.md#bearerToken)

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a name="getByServiceAndId"></a>
# **getByServiceAndId**
> ApiResponseDownloadedContent getByServiceAndId(referenceId, serviceCode, msisdn, downloadedContentId)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiClient;
//import com.unified.api_client.invoker.ApiException;
//import com.unified.api_client.invoker.Configuration;
//import com.unified.api_client.invoker.auth.*;
//import com.unified.music.api_client.DownloadedContentServicesApi;

ApiClient defaultClient = Configuration.getDefaultApiClient();

// Configure API key authorization: bearerToken
ApiKeyAuth bearerToken = (ApiKeyAuth) defaultClient.getAuthentication("bearerToken");
bearerToken.setApiKey("YOUR API KEY");
// Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
//bearerToken.setApiKeyPrefix("Token");

DownloadedContentServicesApi apiInstance = new DownloadedContentServicesApi();
String referenceId = "referenceId_example"; // String | 
String serviceCode = "serviceCode_example"; // String | 
Long msisdn = 789L; // Long | 
Long downloadedContentId = 789L; // Long | 
try {
    ApiResponseDownloadedContent result = apiInstance.getByServiceAndId(referenceId, serviceCode, msisdn, downloadedContentId);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling DownloadedContentServicesApi#getByServiceAndId");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **serviceCode** | **String**|  |
 **msisdn** | **Long**|  |
 **downloadedContentId** | **Long**|  |

### Return type

[**ApiResponseDownloadedContent**](ApiResponseDownloadedContent.md)

### Authorization

[bearerToken](../README.md#bearerToken)

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a name="getFlattenDownloadedContentByServiceAll"></a>
# **getFlattenDownloadedContentByServiceAll**
> ApiResponseListFlatDownloadedContent getFlattenDownloadedContentByServiceAll(referenceId, serviceCode, msisdn, includePrayRbt)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiClient;
//import com.unified.api_client.invoker.ApiException;
//import com.unified.api_client.invoker.Configuration;
//import com.unified.api_client.invoker.auth.*;
//import com.unified.music.api_client.DownloadedContentServicesApi;

ApiClient defaultClient = Configuration.getDefaultApiClient();

// Configure API key authorization: bearerToken
ApiKeyAuth bearerToken = (ApiKeyAuth) defaultClient.getAuthentication("bearerToken");
bearerToken.setApiKey("YOUR API KEY");
// Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
//bearerToken.setApiKeyPrefix("Token");

DownloadedContentServicesApi apiInstance = new DownloadedContentServicesApi();
String referenceId = "referenceId_example"; // String | 
String serviceCode = "serviceCode_example"; // String | 
Long msisdn = 789L; // Long | 
Boolean includePrayRbt = false; // Boolean | If true, it will include Pray RBT.
try {
    ApiResponseListFlatDownloadedContent result = apiInstance.getFlattenDownloadedContentByServiceAll(referenceId, serviceCode, msisdn, includePrayRbt);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling DownloadedContentServicesApi#getFlattenDownloadedContentByServiceAll");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **serviceCode** | **String**|  |
 **msisdn** | **Long**|  |
 **includePrayRbt** | **Boolean**| If true, it will include Pray RBT. | [optional] [default to false]

### Return type

[**ApiResponseListFlatDownloadedContent**](ApiResponseListFlatDownloadedContent.md)

### Authorization

[bearerToken](../README.md#bearerToken)

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a name="getGlobalScheduleOnlyByService"></a>
# **getGlobalScheduleOnlyByService**
> ApiResponseListDownloadedContent getGlobalScheduleOnlyByService(referenceId, serviceCode, msisdn)

Get list of global schedule content downloaded (i.e. Prayer RBT)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiClient;
//import com.unified.api_client.invoker.ApiException;
//import com.unified.api_client.invoker.Configuration;
//import com.unified.api_client.invoker.auth.*;
//import com.unified.music.api_client.DownloadedContentServicesApi;

ApiClient defaultClient = Configuration.getDefaultApiClient();

// Configure API key authorization: bearerToken
ApiKeyAuth bearerToken = (ApiKeyAuth) defaultClient.getAuthentication("bearerToken");
bearerToken.setApiKey("YOUR API KEY");
// Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
//bearerToken.setApiKeyPrefix("Token");

DownloadedContentServicesApi apiInstance = new DownloadedContentServicesApi();
String referenceId = "referenceId_example"; // String | 
String serviceCode = "serviceCode_example"; // String | 
Long msisdn = 789L; // Long | 
try {
    ApiResponseListDownloadedContent result = apiInstance.getGlobalScheduleOnlyByService(referenceId, serviceCode, msisdn);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling DownloadedContentServicesApi#getGlobalScheduleOnlyByService");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **serviceCode** | **String**|  |
 **msisdn** | **Long**|  |

### Return type

[**ApiResponseListDownloadedContent**](ApiResponseListDownloadedContent.md)

### Authorization

[bearerToken](../README.md#bearerToken)

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a name="insertByService"></a>
# **insertByService**
> ApiResponseBoolean insertByService(referenceId, serviceCode, msisdn, contentId, channelId, charged, servicePackageId, renewable, gifterMsisdn, autoSubscribe, campaignId, setAsDefault, copySourceMsisdn, dayLifecycle, expiryDate, errorCode, errorDescription, priceId, extendDuration)

Download song into collection. Response from this method is acknowledgement, not final result.



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiClient;
//import com.unified.api_client.invoker.ApiException;
//import com.unified.api_client.invoker.Configuration;
//import com.unified.api_client.invoker.auth.*;
//import com.unified.music.api_client.DownloadedContentServicesApi;

ApiClient defaultClient = Configuration.getDefaultApiClient();

// Configure API key authorization: bearerToken
ApiKeyAuth bearerToken = (ApiKeyAuth) defaultClient.getAuthentication("bearerToken");
bearerToken.setApiKey("YOUR API KEY");
// Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
//bearerToken.setApiKeyPrefix("Token");

DownloadedContentServicesApi apiInstance = new DownloadedContentServicesApi();
String referenceId = "referenceId_example"; // String | 
String serviceCode = "serviceCode_example"; // String | 
Long msisdn = 789L; // Long | 
Long contentId = 789L; // Long | 
Integer channelId = 56; // Integer | 
Boolean charged = true; // Boolean | 
Integer servicePackageId = 0; // Integer | Provide only when the download is under a service package; so when the service package is terminated. all linked content will get removed.
Boolean renewable = true; // Boolean | 
Long gifterMsisdn = 789L; // Long | 
Boolean autoSubscribe = false; // Boolean | true if this download shall trigger an auto subscription request for non-subscriber
Long campaignId = -1L; // Long | if given; only check against this promotion campaign for eligibility
Boolean setAsDefault = false; // Boolean | if given, set the downloadedContent as default content of the user
Long copySourceMsisdn = 789L; // Long | if given; copy content from this msisdn if valid
Integer dayLifecycle = 56; // Integer | 
String expiryDate = "expiryDate_example"; // String | format: yyyy-MM-dd
Integer errorCode = 56; // Integer | 
String errorDescription = "errorDescription_example"; // String | 
Integer priceId = 56; // Integer | 
Integer extendDuration = 56; // Integer | 
try {
    ApiResponseBoolean result = apiInstance.insertByService(referenceId, serviceCode, msisdn, contentId, channelId, charged, servicePackageId, renewable, gifterMsisdn, autoSubscribe, campaignId, setAsDefault, copySourceMsisdn, dayLifecycle, expiryDate, errorCode, errorDescription, priceId, extendDuration);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling DownloadedContentServicesApi#insertByService");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **serviceCode** | **String**|  |
 **msisdn** | **Long**|  |
 **contentId** | **Long**|  |
 **channelId** | **Integer**|  |
 **charged** | **Boolean**|  | [default to true]
 **servicePackageId** | **Integer**| Provide only when the download is under a service package; so when the service package is terminated. all linked content will get removed. | [default to 0]
 **renewable** | **Boolean**|  | [default to true]
 **gifterMsisdn** | **Long**|  | [optional]
 **autoSubscribe** | **Boolean**| true if this download shall trigger an auto subscription request for non-subscriber | [optional] [default to false]
 **campaignId** | **Long**| if given; only check against this promotion campaign for eligibility | [optional] [default to -1]
 **setAsDefault** | **Boolean**| if given, set the downloadedContent as default content of the user | [optional] [default to false]
 **copySourceMsisdn** | **Long**| if given; copy content from this msisdn if valid | [optional]
 **dayLifecycle** | **Integer**|  | [optional]
 **expiryDate** | **String**| format: yyyy-MM-dd | [optional]
 **errorCode** | **Integer**|  | [optional]
 **errorDescription** | **String**|  | [optional]
 **priceId** | **Integer**|  | [optional]
 **extendDuration** | **Integer**|  | [optional]

### Return type

[**ApiResponseBoolean**](ApiResponseBoolean.md)

### Authorization

[bearerToken](../README.md#bearerToken)

### HTTP request headers

 - **Content-Type**: application/x-www-form-urlencoded
 - **Accept**: application/json

<a name="insertByServiceForCS"></a>
# **insertByServiceForCS**
> ApiResponseBoolean insertByServiceForCS(referenceId, serviceCode, msisdn, contentId, channelId, charged, servicePackageId, renewable, gifterMsisdn, autoSubscribe, campaignId, setAsDefault, copySourceMsisdn, dayLifecycle, expiryDate, errorCode, errorDescription, priceId, extendDuration)

Download song into collection. Response from this method is acknowledgement, not final result. (For CS)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiClient;
//import com.unified.api_client.invoker.ApiException;
//import com.unified.api_client.invoker.Configuration;
//import com.unified.api_client.invoker.auth.*;
//import com.unified.music.api_client.DownloadedContentServicesApi;

ApiClient defaultClient = Configuration.getDefaultApiClient();

// Configure API key authorization: bearerToken
ApiKeyAuth bearerToken = (ApiKeyAuth) defaultClient.getAuthentication("bearerToken");
bearerToken.setApiKey("YOUR API KEY");
// Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
//bearerToken.setApiKeyPrefix("Token");

DownloadedContentServicesApi apiInstance = new DownloadedContentServicesApi();
String referenceId = "referenceId_example"; // String | 
String serviceCode = "serviceCode_example"; // String | 
Long msisdn = 789L; // Long | 
Long contentId = 789L; // Long | 
Integer channelId = 56; // Integer | 
Boolean charged = true; // Boolean | 
Integer servicePackageId = 0; // Integer | Provide only when the download is under a service package; so when the service package is terminated. all linked content will get removed.
Boolean renewable = true; // Boolean | 
Long gifterMsisdn = 789L; // Long | 
Boolean autoSubscribe = false; // Boolean | true if this download shall trigger an auto subscription request for non-subscriber
Long campaignId = -1L; // Long | if given; only check against this promotion campaign for eligibility
Boolean setAsDefault = false; // Boolean | if given, set the downloadedContent as default content of the user
Long copySourceMsisdn = 789L; // Long | if given; copy content from this msisdn if valid
Integer dayLifecycle = 56; // Integer | 
String expiryDate = "expiryDate_example"; // String | format: yyyy-MM-dd
Integer errorCode = 56; // Integer | 
String errorDescription = "errorDescription_example"; // String | 
Integer priceId = 56; // Integer | 
Integer extendDuration = 56; // Integer | 
try {
    ApiResponseBoolean result = apiInstance.insertByServiceForCS(referenceId, serviceCode, msisdn, contentId, channelId, charged, servicePackageId, renewable, gifterMsisdn, autoSubscribe, campaignId, setAsDefault, copySourceMsisdn, dayLifecycle, expiryDate, errorCode, errorDescription, priceId, extendDuration);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling DownloadedContentServicesApi#insertByServiceForCS");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **serviceCode** | **String**|  |
 **msisdn** | **Long**|  |
 **contentId** | **Long**|  |
 **channelId** | **Integer**|  |
 **charged** | **Boolean**|  | [default to true]
 **servicePackageId** | **Integer**| Provide only when the download is under a service package; so when the service package is terminated. all linked content will get removed. | [default to 0]
 **renewable** | **Boolean**|  | [default to true]
 **gifterMsisdn** | **Long**|  | [optional]
 **autoSubscribe** | **Boolean**| true if this download shall trigger an auto subscription request for non-subscriber | [optional] [default to false]
 **campaignId** | **Long**| if given; only check against this promotion campaign for eligibility | [optional] [default to -1]
 **setAsDefault** | **Boolean**| if given, set the downloadedContent as default content of the user | [optional] [default to false]
 **copySourceMsisdn** | **Long**| if given; copy content from this msisdn if valid | [optional]
 **dayLifecycle** | **Integer**|  | [optional]
 **expiryDate** | **String**| format: yyyy-MM-dd | [optional]
 **errorCode** | **Integer**|  | [optional]
 **errorDescription** | **String**|  | [optional]
 **priceId** | **Integer**|  | [optional]
 **extendDuration** | **Integer**|  | [optional]

### Return type

[**ApiResponseBoolean**](ApiResponseBoolean.md)

### Authorization

[bearerToken](../README.md#bearerToken)

### HTTP request headers

 - **Content-Type**: application/x-www-form-urlencoded
 - **Accept**: application/json

<a name="insertRenewalByService"></a>
# **insertRenewalByService**
> ApiResponseBoolean insertRenewalByService(referenceId, serviceCode, msisdn, downloadedContentId, channelId, errorCode, errorDescription, priceId, extendDuration)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiClient;
//import com.unified.api_client.invoker.ApiException;
//import com.unified.api_client.invoker.Configuration;
//import com.unified.api_client.invoker.auth.*;
//import com.unified.music.api_client.DownloadedContentServicesApi;

ApiClient defaultClient = Configuration.getDefaultApiClient();

// Configure API key authorization: bearerToken
ApiKeyAuth bearerToken = (ApiKeyAuth) defaultClient.getAuthentication("bearerToken");
bearerToken.setApiKey("YOUR API KEY");
// Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
//bearerToken.setApiKeyPrefix("Token");

DownloadedContentServicesApi apiInstance = new DownloadedContentServicesApi();
String referenceId = "referenceId_example"; // String | 
String serviceCode = "serviceCode_example"; // String | 
Long msisdn = 789L; // Long | 
Long downloadedContentId = 789L; // Long | 
Integer channelId = 56; // Integer | 
Integer errorCode = 56; // Integer | 
String errorDescription = "errorDescription_example"; // String | 
Integer priceId = 56; // Integer | 
Integer extendDuration = 56; // Integer | 
try {
    ApiResponseBoolean result = apiInstance.insertRenewalByService(referenceId, serviceCode, msisdn, downloadedContentId, channelId, errorCode, errorDescription, priceId, extendDuration);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling DownloadedContentServicesApi#insertRenewalByService");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **serviceCode** | **String**|  |
 **msisdn** | **Long**|  |
 **downloadedContentId** | **Long**|  |
 **channelId** | **Integer**|  | [optional]
 **errorCode** | **Integer**|  | [optional]
 **errorDescription** | **String**|  | [optional]
 **priceId** | **Integer**|  | [optional]
 **extendDuration** | **Integer**|  | [optional]

### Return type

[**ApiResponseBoolean**](ApiResponseBoolean.md)

### Authorization

[bearerToken](../README.md#bearerToken)

### HTTP request headers

 - **Content-Type**: application/x-www-form-urlencoded
 - **Accept**: application/json

<a name="postDeleteByService"></a>
# **postDeleteByService**
> ApiResponseBoolean postDeleteByService(referenceId, serviceCode, msisdn, downloadedContentId)

Delete song from collection



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiClient;
//import com.unified.api_client.invoker.ApiException;
//import com.unified.api_client.invoker.Configuration;
//import com.unified.api_client.invoker.auth.*;
//import com.unified.music.api_client.DownloadedContentServicesApi;

ApiClient defaultClient = Configuration.getDefaultApiClient();

// Configure API key authorization: bearerToken
ApiKeyAuth bearerToken = (ApiKeyAuth) defaultClient.getAuthentication("bearerToken");
bearerToken.setApiKey("YOUR API KEY");
// Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
//bearerToken.setApiKeyPrefix("Token");

DownloadedContentServicesApi apiInstance = new DownloadedContentServicesApi();
String referenceId = "referenceId_example"; // String | 
String serviceCode = "serviceCode_example"; // String | 
Long msisdn = 789L; // Long | 
Long downloadedContentId = 789L; // Long | 
try {
    ApiResponseBoolean result = apiInstance.postDeleteByService(referenceId, serviceCode, msisdn, downloadedContentId);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling DownloadedContentServicesApi#postDeleteByService");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **serviceCode** | **String**|  |
 **msisdn** | **Long**|  |
 **downloadedContentId** | **Long**|  |

### Return type

[**ApiResponseBoolean**](ApiResponseBoolean.md)

### Authorization

[bearerToken](../README.md#bearerToken)

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a name="postDeleteByServiceAndContentId"></a>
# **postDeleteByServiceAndContentId**
> ApiResponseBoolean postDeleteByServiceAndContentId(referenceId, serviceCode, msisdn, contentId)

Delete song from collection, by content ID



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiClient;
//import com.unified.api_client.invoker.ApiException;
//import com.unified.api_client.invoker.Configuration;
//import com.unified.api_client.invoker.auth.*;
//import com.unified.music.api_client.DownloadedContentServicesApi;

ApiClient defaultClient = Configuration.getDefaultApiClient();

// Configure API key authorization: bearerToken
ApiKeyAuth bearerToken = (ApiKeyAuth) defaultClient.getAuthentication("bearerToken");
bearerToken.setApiKey("YOUR API KEY");
// Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
//bearerToken.setApiKeyPrefix("Token");

DownloadedContentServicesApi apiInstance = new DownloadedContentServicesApi();
String referenceId = "referenceId_example"; // String | 
String serviceCode = "serviceCode_example"; // String | 
Long msisdn = 789L; // Long | 
String contentId = "contentId_example"; // String | 
try {
    ApiResponseBoolean result = apiInstance.postDeleteByServiceAndContentId(referenceId, serviceCode, msisdn, contentId);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling DownloadedContentServicesApi#postDeleteByServiceAndContentId");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **serviceCode** | **String**|  |
 **msisdn** | **Long**|  |
 **contentId** | **String**|  |

### Return type

[**ApiResponseBoolean**](ApiResponseBoolean.md)

### Authorization

[bearerToken](../README.md#bearerToken)

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a name="replaceContentSystem"></a>
# **replaceContentSystem**
> ApiResponseBoolean replaceContentSystem(referenceId, serviceCode, msisdn, existingContentId, newContentId)

Replace song from collection, system trigger



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiClient;
//import com.unified.api_client.invoker.ApiException;
//import com.unified.api_client.invoker.Configuration;
//import com.unified.api_client.invoker.auth.*;
//import com.unified.music.api_client.DownloadedContentServicesApi;

ApiClient defaultClient = Configuration.getDefaultApiClient();

// Configure API key authorization: bearerToken
ApiKeyAuth bearerToken = (ApiKeyAuth) defaultClient.getAuthentication("bearerToken");
bearerToken.setApiKey("YOUR API KEY");
// Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
//bearerToken.setApiKeyPrefix("Token");

DownloadedContentServicesApi apiInstance = new DownloadedContentServicesApi();
String referenceId = "referenceId_example"; // String | 
String serviceCode = "serviceCode_example"; // String | 
Long msisdn = 789L; // Long | 
Long existingContentId = 789L; // Long | 
Long newContentId = 789L; // Long | 
try {
    ApiResponseBoolean result = apiInstance.replaceContentSystem(referenceId, serviceCode, msisdn, existingContentId, newContentId);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling DownloadedContentServicesApi#replaceContentSystem");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **serviceCode** | **String**|  |
 **msisdn** | **Long**|  |
 **existingContentId** | **Long**|  |
 **newContentId** | **Long**|  |

### Return type

[**ApiResponseBoolean**](ApiResponseBoolean.md)

### Authorization

[bearerToken](../README.md#bearerToken)

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a name="replaceContentUser"></a>
# **replaceContentUser**
> ApiResponseBoolean replaceContentUser(referenceId, serviceCode, msisdn, existingContentId, newContentId)

Replace song from collection, user trigger



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiClient;
//import com.unified.api_client.invoker.ApiException;
//import com.unified.api_client.invoker.Configuration;
//import com.unified.api_client.invoker.auth.*;
//import com.unified.music.api_client.DownloadedContentServicesApi;

ApiClient defaultClient = Configuration.getDefaultApiClient();

// Configure API key authorization: bearerToken
ApiKeyAuth bearerToken = (ApiKeyAuth) defaultClient.getAuthentication("bearerToken");
bearerToken.setApiKey("YOUR API KEY");
// Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
//bearerToken.setApiKeyPrefix("Token");

DownloadedContentServicesApi apiInstance = new DownloadedContentServicesApi();
String referenceId = "referenceId_example"; // String | 
String serviceCode = "serviceCode_example"; // String | 
Long msisdn = 789L; // Long | 
Long existingContentId = 789L; // Long | 
Long newContentId = 789L; // Long | 
try {
    ApiResponseBoolean result = apiInstance.replaceContentUser(referenceId, serviceCode, msisdn, existingContentId, newContentId);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling DownloadedContentServicesApi#replaceContentUser");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **serviceCode** | **String**|  |
 **msisdn** | **Long**|  |
 **existingContentId** | **Long**|  |
 **newContentId** | **Long**|  |

### Return type

[**ApiResponseBoolean**](ApiResponseBoolean.md)

### Authorization

[bearerToken](../README.md#bearerToken)

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a name="suspendByService"></a>
# **suspendByService**
> ApiResponseBoolean suspendByService(referenceId, serviceCode, msisdn, downloadedContentId)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiClient;
//import com.unified.api_client.invoker.ApiException;
//import com.unified.api_client.invoker.Configuration;
//import com.unified.api_client.invoker.auth.*;
//import com.unified.music.api_client.DownloadedContentServicesApi;

ApiClient defaultClient = Configuration.getDefaultApiClient();

// Configure API key authorization: bearerToken
ApiKeyAuth bearerToken = (ApiKeyAuth) defaultClient.getAuthentication("bearerToken");
bearerToken.setApiKey("YOUR API KEY");
// Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
//bearerToken.setApiKeyPrefix("Token");

DownloadedContentServicesApi apiInstance = new DownloadedContentServicesApi();
String referenceId = "referenceId_example"; // String | 
String serviceCode = "serviceCode_example"; // String | 
Long msisdn = 789L; // Long | 
Long downloadedContentId = 789L; // Long | 
try {
    ApiResponseBoolean result = apiInstance.suspendByService(referenceId, serviceCode, msisdn, downloadedContentId);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling DownloadedContentServicesApi#suspendByService");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **serviceCode** | **String**|  |
 **msisdn** | **Long**|  |
 **downloadedContentId** | **Long**|  |

### Return type

[**ApiResponseBoolean**](ApiResponseBoolean.md)

### Authorization

[bearerToken](../README.md#bearerToken)

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a name="triggerUpsReminder"></a>
# **triggerUpsReminder**
> ApiResponseBoolean triggerUpsReminder(referenceId, serviceCode, msisdn, downloadedContentId, channelId)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiClient;
//import com.unified.api_client.invoker.ApiException;
//import com.unified.api_client.invoker.Configuration;
//import com.unified.api_client.invoker.auth.*;
//import com.unified.music.api_client.DownloadedContentServicesApi;

ApiClient defaultClient = Configuration.getDefaultApiClient();

// Configure API key authorization: bearerToken
ApiKeyAuth bearerToken = (ApiKeyAuth) defaultClient.getAuthentication("bearerToken");
bearerToken.setApiKey("YOUR API KEY");
// Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
//bearerToken.setApiKeyPrefix("Token");

DownloadedContentServicesApi apiInstance = new DownloadedContentServicesApi();
String referenceId = "referenceId_example"; // String | 
String serviceCode = "serviceCode_example"; // String | 
Long msisdn = 789L; // Long | 
Long downloadedContentId = 789L; // Long | 
Long channelId = 789L; // Long | 
try {
    ApiResponseBoolean result = apiInstance.triggerUpsReminder(referenceId, serviceCode, msisdn, downloadedContentId, channelId);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling DownloadedContentServicesApi#triggerUpsReminder");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **serviceCode** | **String**|  |
 **msisdn** | **Long**|  |
 **downloadedContentId** | **Long**|  |
 **channelId** | **Long**|  |

### Return type

[**ApiResponseBoolean**](ApiResponseBoolean.md)

### Authorization

[bearerToken](../README.md#bearerToken)

### HTTP request headers

 - **Content-Type**: application/x-www-form-urlencoded
 - **Accept**: application/json

<a name="updateByService"></a>
# **updateByService**
> ApiResponseBoolean updateByService(referenceId, serviceCode, msisdn, downloadedContentId, renewable, renewalPriceId, dayLifecycle, expiryDate)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiClient;
//import com.unified.api_client.invoker.ApiException;
//import com.unified.api_client.invoker.Configuration;
//import com.unified.api_client.invoker.auth.*;
//import com.unified.music.api_client.DownloadedContentServicesApi;

ApiClient defaultClient = Configuration.getDefaultApiClient();

// Configure API key authorization: bearerToken
ApiKeyAuth bearerToken = (ApiKeyAuth) defaultClient.getAuthentication("bearerToken");
bearerToken.setApiKey("YOUR API KEY");
// Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
//bearerToken.setApiKeyPrefix("Token");

DownloadedContentServicesApi apiInstance = new DownloadedContentServicesApi();
String referenceId = "referenceId_example"; // String | 
String serviceCode = "serviceCode_example"; // String | 
Long msisdn = 789L; // Long | 
Long downloadedContentId = 789L; // Long | 
Boolean renewable = true; // Boolean | 
Long renewalPriceId = 789L; // Long | 
Integer dayLifecycle = 56; // Integer | 
String expiryDate = "expiryDate_example"; // String | format: yyyy-MM-dd
try {
    ApiResponseBoolean result = apiInstance.updateByService(referenceId, serviceCode, msisdn, downloadedContentId, renewable, renewalPriceId, dayLifecycle, expiryDate);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling DownloadedContentServicesApi#updateByService");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **serviceCode** | **String**|  |
 **msisdn** | **Long**|  |
 **downloadedContentId** | **Long**|  |
 **renewable** | **Boolean**|  | [default to true]
 **renewalPriceId** | **Long**|  | [optional]
 **dayLifecycle** | **Integer**|  | [optional]
 **expiryDate** | **String**| format: yyyy-MM-dd | [optional]

### Return type

[**ApiResponseBoolean**](ApiResponseBoolean.md)

### Authorization

[bearerToken](../README.md#bearerToken)

### HTTP request headers

 - **Content-Type**: application/x-www-form-urlencoded
 - **Accept**: application/json

<a name="validateInsertByService"></a>
# **validateInsertByService**
> ApiResponseBoolean validateInsertByService(referenceId, serviceCode, msisdn, contentId, channelId, charged, servicePackageId, renewable, gifterMsisdn, autoSubscribe, campaignId, setAsDefault, copySourceMsisdn, dayLifecycle, expiryDate, errorCode, errorDescription)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiClient;
//import com.unified.api_client.invoker.ApiException;
//import com.unified.api_client.invoker.Configuration;
//import com.unified.api_client.invoker.auth.*;
//import com.unified.music.api_client.DownloadedContentServicesApi;

ApiClient defaultClient = Configuration.getDefaultApiClient();

// Configure API key authorization: bearerToken
ApiKeyAuth bearerToken = (ApiKeyAuth) defaultClient.getAuthentication("bearerToken");
bearerToken.setApiKey("YOUR API KEY");
// Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
//bearerToken.setApiKeyPrefix("Token");

DownloadedContentServicesApi apiInstance = new DownloadedContentServicesApi();
String referenceId = "referenceId_example"; // String | 
String serviceCode = "serviceCode_example"; // String | 
Long msisdn = 789L; // Long | 
Long contentId = 789L; // Long | 
Integer channelId = 56; // Integer | 
Boolean charged = true; // Boolean | 
Integer servicePackageId = 0; // Integer | Provide only when the download is under a service package; so when the service package is terminated. all linked content will get removed.
Boolean renewable = true; // Boolean | 
Long gifterMsisdn = 789L; // Long | 
Boolean autoSubscribe = false; // Boolean | true if this download shall trigger an auto subscription request for non-subscriber
Long campaignId = -1L; // Long | if given; only check against this promotion campaign for eligibility
Boolean setAsDefault = false; // Boolean | if given, set the downloadedContent as default content of the user
Long copySourceMsisdn = 789L; // Long | if given; copy content from this msisdn if valid
Integer dayLifecycle = 56; // Integer | 
String expiryDate = "expiryDate_example"; // String | format: yyyy-MM-dd
Integer errorCode = 56; // Integer | 
String errorDescription = "errorDescription_example"; // String | 
try {
    ApiResponseBoolean result = apiInstance.validateInsertByService(referenceId, serviceCode, msisdn, contentId, channelId, charged, servicePackageId, renewable, gifterMsisdn, autoSubscribe, campaignId, setAsDefault, copySourceMsisdn, dayLifecycle, expiryDate, errorCode, errorDescription);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling DownloadedContentServicesApi#validateInsertByService");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **serviceCode** | **String**|  |
 **msisdn** | **Long**|  |
 **contentId** | **Long**|  |
 **channelId** | **Integer**|  |
 **charged** | **Boolean**|  | [default to true]
 **servicePackageId** | **Integer**| Provide only when the download is under a service package; so when the service package is terminated. all linked content will get removed. | [default to 0]
 **renewable** | **Boolean**|  | [default to true]
 **gifterMsisdn** | **Long**|  | [optional]
 **autoSubscribe** | **Boolean**| true if this download shall trigger an auto subscription request for non-subscriber | [optional] [default to false]
 **campaignId** | **Long**| if given; only check against this promotion campaign for eligibility | [optional] [default to -1]
 **setAsDefault** | **Boolean**| if given, set the downloadedContent as default content of the user | [optional] [default to false]
 **copySourceMsisdn** | **Long**| if given; copy content from this msisdn if valid | [optional]
 **dayLifecycle** | **Integer**|  | [optional]
 **expiryDate** | **String**| format: yyyy-MM-dd | [optional]
 **errorCode** | **Integer**|  | [optional]
 **errorDescription** | **String**|  | [optional]

### Return type

[**ApiResponseBoolean**](ApiResponseBoolean.md)

### Authorization

[bearerToken](../README.md#bearerToken)

### HTTP request headers

 - **Content-Type**: application/x-www-form-urlencoded
 - **Accept**: application/json

<a name="validateUpdateByService"></a>
# **validateUpdateByService**
> ApiResponseBoolean validateUpdateByService(referenceId, serviceCode, msisdn, downloadedContentId, renewable, renewalPriceId, dayLifecycle, expiryDate)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiClient;
//import com.unified.api_client.invoker.ApiException;
//import com.unified.api_client.invoker.Configuration;
//import com.unified.api_client.invoker.auth.*;
//import com.unified.music.api_client.DownloadedContentServicesApi;

ApiClient defaultClient = Configuration.getDefaultApiClient();

// Configure API key authorization: bearerToken
ApiKeyAuth bearerToken = (ApiKeyAuth) defaultClient.getAuthentication("bearerToken");
bearerToken.setApiKey("YOUR API KEY");
// Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
//bearerToken.setApiKeyPrefix("Token");

DownloadedContentServicesApi apiInstance = new DownloadedContentServicesApi();
String referenceId = "referenceId_example"; // String | 
String serviceCode = "serviceCode_example"; // String | 
Long msisdn = 789L; // Long | 
Long downloadedContentId = 789L; // Long | 
Boolean renewable = true; // Boolean | 
Long renewalPriceId = 789L; // Long | 
Integer dayLifecycle = 56; // Integer | 
String expiryDate = "expiryDate_example"; // String | format: yyyy-MM-dd
try {
    ApiResponseBoolean result = apiInstance.validateUpdateByService(referenceId, serviceCode, msisdn, downloadedContentId, renewable, renewalPriceId, dayLifecycle, expiryDate);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling DownloadedContentServicesApi#validateUpdateByService");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **serviceCode** | **String**|  |
 **msisdn** | **Long**|  |
 **downloadedContentId** | **Long**|  |
 **renewable** | **Boolean**|  | [default to true]
 **renewalPriceId** | **Long**|  | [optional]
 **dayLifecycle** | **Integer**|  | [optional]
 **expiryDate** | **String**| format: yyyy-MM-dd | [optional]

### Return type

[**ApiResponseBoolean**](ApiResponseBoolean.md)

### Authorization

[bearerToken](../README.md#bearerToken)

### HTTP request headers

 - **Content-Type**: application/x-www-form-urlencoded
 - **Accept**: application/json

