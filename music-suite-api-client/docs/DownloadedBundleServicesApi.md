# DownloadedBundleServicesApi

All URIs are relative to *http://localhost/music-suite*

Method | HTTP request | Description
------------- | ------------- | -------------
[**activate**](DownloadedBundleServicesApi.md#activate) | **PUT** /profile/{msisdn}/downloaded-bundle/{downloadedBundleId}/activate | 
[**callback**](DownloadedBundleServicesApi.md#callback) | **PUT** /profile/{msisdn}/downloaded-bundle/{downloadedBundleId}/callback | 
[**callbackRenewal**](DownloadedBundleServicesApi.md#callbackRenewal) | **PUT** /profile/{msisdn}/downloaded-bundle/{downloadedBundleId}/renewal/{renewalId}/callback | 
[**cancelPendingDownload**](DownloadedBundleServicesApi.md#cancelPendingDownload) | **POST** /profile/{msisdn}/downloaded-bundle/cancel-pending-download | Cancel pending download request by MSISDN and Bundle ID, audit log and notification as failed download
[**deactivate**](DownloadedBundleServicesApi.md#deactivate) | **PUT** /profile/{msisdn}/downloaded-bundle/{downloadedBundleId}/deactivate | 
[**delete**](DownloadedBundleServicesApi.md#delete) | **DELETE** /profile/{msisdn}/downloaded-bundle/{downloadedBundleId} | Delete songs from collection by downloadedBundleId
[**forceTerminate**](DownloadedBundleServicesApi.md#forceTerminate) | **DELETE** /profile/{msisdn}/downloaded-bundle/{downloadedBundleId}/channel/{channelId}/force-terminate/{reason} | Forced delete of bundle from collection for a specified reason. Used by music-suite-daemon only
[**getAll**](DownloadedBundleServicesApi.md#getAll) | **GET** /profile/{msisdn}/downloaded-bundle/all | 
[**getById**](DownloadedBundleServicesApi.md#getById) | **GET** /profile/{msisdn}/downloaded-bundle/{downloadedBundleId} | 
[**getFiltered**](DownloadedBundleServicesApi.md#getFiltered) | **GET** /profile/{msisdn}/downloaded-bundle/filter | Filter downloaded bundles by multiple columns
[**insert**](DownloadedBundleServicesApi.md#insert) | **POST** /profile/{msisdn}/downloaded-bundle | Download content bundle into collection. Response from this method is acknowledgement, not final result.
[**insertRenewal**](DownloadedBundleServicesApi.md#insertRenewal) | **POST** /profile/{msisdn}/downloaded-bundle/{downloadedBundleId}/renewal | 
[**postDelete**](DownloadedBundleServicesApi.md#postDelete) | **POST** /profile/{msisdn}/downloaded-bundle/delete/{downloadedBundleId} | Delete songs from collection by downloadedBundleId
[**postDeleteByBundleId**](DownloadedBundleServicesApi.md#postDeleteByBundleId) | **POST** /profile/{msisdn}/downloaded-bundle/delete-by-bundle-id/{bundleId} | Delete songs from collection by bundleId
[**replaceContentSystem**](DownloadedBundleServicesApi.md#replaceContentSystem) | **POST** /profile/{msisdn}/downloaded-bundle/replace/{existingContentId}/with/{newContentId}/system | Replace song from bundle, system trigger
[**replaceContentUser**](DownloadedBundleServicesApi.md#replaceContentUser) | **POST** /profile/{msisdn}/downloaded-bundle/replace/{existingContentId}/with/{newContentId}/user | Replace song from bundle, user trigger
[**suspend**](DownloadedBundleServicesApi.md#suspend) | **PUT** /profile/{msisdn}/downloaded-bundle/{downloadedBundleId}/suspend | 
[**swap**](DownloadedBundleServicesApi.md#swap) | **POST** /profile/{msisdn}/downloaded-bundle/{downloadedBundleId}/swap | 
[**triggerUpsReminder**](DownloadedBundleServicesApi.md#triggerUpsReminder) | **POST** /profile/{msisdn}/downloaded-bundle/{downloadedBundleId}/channel/{channelId}/reminder | 
[**update**](DownloadedBundleServicesApi.md#update) | **PUT** /profile/{msisdn}/downloaded-bundle/{downloadedBundleId} | 
[**validateInsert**](DownloadedBundleServicesApi.md#validateInsert) | **POST** /profile/{msisdn}/downloaded-bundle/validate | 
[**validateSwap**](DownloadedBundleServicesApi.md#validateSwap) | **POST** /profile/{msisdn}/downloaded-bundle/{downloadedBundleId}/swap/validate | 
[**validateUpdate**](DownloadedBundleServicesApi.md#validateUpdate) | **PUT** /profile/{msisdn}/downloaded-bundle/{downloadedBundleId}/validate | 


<a name="activate"></a>
# **activate**
> ApiResponseBoolean activate(referenceId, msisdn, downloadedBundleId)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiClient;
//import com.unified.api_client.invoker.ApiException;
//import com.unified.api_client.invoker.Configuration;
//import com.unified.api_client.invoker.auth.*;
//import com.unified.music.api_client.DownloadedBundleServicesApi;

ApiClient defaultClient = Configuration.getDefaultApiClient();

// Configure API key authorization: bearerToken
ApiKeyAuth bearerToken = (ApiKeyAuth) defaultClient.getAuthentication("bearerToken");
bearerToken.setApiKey("YOUR API KEY");
// Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
//bearerToken.setApiKeyPrefix("Token");

DownloadedBundleServicesApi apiInstance = new DownloadedBundleServicesApi();
String referenceId = "referenceId_example"; // String | 
Long msisdn = 789L; // Long | 
Long downloadedBundleId = 789L; // Long | 
try {
    ApiResponseBoolean result = apiInstance.activate(referenceId, msisdn, downloadedBundleId);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling DownloadedBundleServicesApi#activate");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **msisdn** | **Long**|  |
 **downloadedBundleId** | **Long**|  |

### Return type

[**ApiResponseBoolean**](ApiResponseBoolean.md)

### Authorization

[bearerToken](../README.md#bearerToken)

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a name="callback"></a>
# **callback**
> ApiResponseBoolean callback(referenceId, msisdn, downloadedBundleId, transactionId, campaignId, errorCode, errorDescription)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiClient;
//import com.unified.api_client.invoker.ApiException;
//import com.unified.api_client.invoker.Configuration;
//import com.unified.api_client.invoker.auth.*;
//import com.unified.music.api_client.DownloadedBundleServicesApi;

ApiClient defaultClient = Configuration.getDefaultApiClient();

// Configure API key authorization: bearerToken
ApiKeyAuth bearerToken = (ApiKeyAuth) defaultClient.getAuthentication("bearerToken");
bearerToken.setApiKey("YOUR API KEY");
// Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
//bearerToken.setApiKeyPrefix("Token");

DownloadedBundleServicesApi apiInstance = new DownloadedBundleServicesApi();
String referenceId = "referenceId_example"; // String | 
Long msisdn = 789L; // Long | 
Long downloadedBundleId = 789L; // Long | 
String transactionId = "transactionId_example"; // String | 
Long campaignId = -1L; // Long | Campaign ID (for logging purpose only)
Integer errorCode = 56; // Integer | 
String errorDescription = "errorDescription_example"; // String | 
try {
    ApiResponseBoolean result = apiInstance.callback(referenceId, msisdn, downloadedBundleId, transactionId, campaignId, errorCode, errorDescription);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling DownloadedBundleServicesApi#callback");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **msisdn** | **Long**|  |
 **downloadedBundleId** | **Long**|  |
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

<a name="callbackRenewal"></a>
# **callbackRenewal**
> ApiResponseBoolean callbackRenewal(referenceId, msisdn, downloadedBundleId, renewalId, transactionId, errorCode, errorDescription)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiClient;
//import com.unified.api_client.invoker.ApiException;
//import com.unified.api_client.invoker.Configuration;
//import com.unified.api_client.invoker.auth.*;
//import com.unified.music.api_client.DownloadedBundleServicesApi;

ApiClient defaultClient = Configuration.getDefaultApiClient();

// Configure API key authorization: bearerToken
ApiKeyAuth bearerToken = (ApiKeyAuth) defaultClient.getAuthentication("bearerToken");
bearerToken.setApiKey("YOUR API KEY");
// Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
//bearerToken.setApiKeyPrefix("Token");

DownloadedBundleServicesApi apiInstance = new DownloadedBundleServicesApi();
String referenceId = "referenceId_example"; // String | 
Long msisdn = 789L; // Long | 
Long downloadedBundleId = 789L; // Long | 
Long renewalId = 789L; // Long | 
String transactionId = "transactionId_example"; // String | 
Integer errorCode = 56; // Integer | 
String errorDescription = "errorDescription_example"; // String | 
try {
    ApiResponseBoolean result = apiInstance.callbackRenewal(referenceId, msisdn, downloadedBundleId, renewalId, transactionId, errorCode, errorDescription);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling DownloadedBundleServicesApi#callbackRenewal");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **msisdn** | **Long**|  |
 **downloadedBundleId** | **Long**|  |
 **renewalId** | **Long**|  |
 **transactionId** | **String**|  |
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
> ApiResponseBoolean cancelPendingDownload(referenceId, serviceCode, msisdn, bundleId, errorCode, errorDescription)

Cancel pending download request by MSISDN and Bundle ID, audit log and notification as failed download



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiClient;
//import com.unified.api_client.invoker.ApiException;
//import com.unified.api_client.invoker.Configuration;
//import com.unified.api_client.invoker.auth.*;
//import com.unified.music.api_client.DownloadedBundleServicesApi;

ApiClient defaultClient = Configuration.getDefaultApiClient();

// Configure API key authorization: bearerToken
ApiKeyAuth bearerToken = (ApiKeyAuth) defaultClient.getAuthentication("bearerToken");
bearerToken.setApiKey("YOUR API KEY");
// Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
//bearerToken.setApiKeyPrefix("Token");

DownloadedBundleServicesApi apiInstance = new DownloadedBundleServicesApi();
String referenceId = "referenceId_example"; // String | 
String serviceCode = "serviceCode_example"; // String | 
Long msisdn = 789L; // Long | 
Long bundleId = 789L; // Long | 
Integer errorCode = 56; // Integer | 
String errorDescription = "errorDescription_example"; // String | 
try {
    ApiResponseBoolean result = apiInstance.cancelPendingDownload(referenceId, serviceCode, msisdn, bundleId, errorCode, errorDescription);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling DownloadedBundleServicesApi#cancelPendingDownload");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **serviceCode** | **String**|  |
 **msisdn** | **Long**|  |
 **bundleId** | **Long**|  |
 **errorCode** | **Integer**|  |
 **errorDescription** | **String**|  |

### Return type

[**ApiResponseBoolean**](ApiResponseBoolean.md)

### Authorization

[bearerToken](../README.md#bearerToken)

### HTTP request headers

 - **Content-Type**: application/x-www-form-urlencoded
 - **Accept**: application/json

<a name="deactivate"></a>
# **deactivate**
> ApiResponseBoolean deactivate(referenceId, msisdn, downloadedBundleId)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiClient;
//import com.unified.api_client.invoker.ApiException;
//import com.unified.api_client.invoker.Configuration;
//import com.unified.api_client.invoker.auth.*;
//import com.unified.music.api_client.DownloadedBundleServicesApi;

ApiClient defaultClient = Configuration.getDefaultApiClient();

// Configure API key authorization: bearerToken
ApiKeyAuth bearerToken = (ApiKeyAuth) defaultClient.getAuthentication("bearerToken");
bearerToken.setApiKey("YOUR API KEY");
// Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
//bearerToken.setApiKeyPrefix("Token");

DownloadedBundleServicesApi apiInstance = new DownloadedBundleServicesApi();
String referenceId = "referenceId_example"; // String | 
Long msisdn = 789L; // Long | 
Long downloadedBundleId = 789L; // Long | 
try {
    ApiResponseBoolean result = apiInstance.deactivate(referenceId, msisdn, downloadedBundleId);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling DownloadedBundleServicesApi#deactivate");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **msisdn** | **Long**|  |
 **downloadedBundleId** | **Long**|  |

### Return type

[**ApiResponseBoolean**](ApiResponseBoolean.md)

### Authorization

[bearerToken](../README.md#bearerToken)

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a name="delete"></a>
# **delete**
> ApiResponseBoolean delete(referenceId, msisdn, downloadedBundleId)

Delete songs from collection by downloadedBundleId



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiClient;
//import com.unified.api_client.invoker.ApiException;
//import com.unified.api_client.invoker.Configuration;
//import com.unified.api_client.invoker.auth.*;
//import com.unified.music.api_client.DownloadedBundleServicesApi;

ApiClient defaultClient = Configuration.getDefaultApiClient();

// Configure API key authorization: bearerToken
ApiKeyAuth bearerToken = (ApiKeyAuth) defaultClient.getAuthentication("bearerToken");
bearerToken.setApiKey("YOUR API KEY");
// Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
//bearerToken.setApiKeyPrefix("Token");

DownloadedBundleServicesApi apiInstance = new DownloadedBundleServicesApi();
String referenceId = "referenceId_example"; // String | 
Long msisdn = 789L; // Long | 
Long downloadedBundleId = 789L; // Long | 
try {
    ApiResponseBoolean result = apiInstance.delete(referenceId, msisdn, downloadedBundleId);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling DownloadedBundleServicesApi#delete");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **msisdn** | **Long**|  |
 **downloadedBundleId** | **Long**|  |

### Return type

[**ApiResponseBoolean**](ApiResponseBoolean.md)

### Authorization

[bearerToken](../README.md#bearerToken)

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a name="forceTerminate"></a>
# **forceTerminate**
> ApiResponseBoolean forceTerminate(referenceId, msisdn, downloadedBundleId, channelId, reason)

Forced delete of bundle from collection for a specified reason. Used by music-suite-daemon only



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiClient;
//import com.unified.api_client.invoker.ApiException;
//import com.unified.api_client.invoker.Configuration;
//import com.unified.api_client.invoker.auth.*;
//import com.unified.music.api_client.DownloadedBundleServicesApi;

ApiClient defaultClient = Configuration.getDefaultApiClient();

// Configure API key authorization: bearerToken
ApiKeyAuth bearerToken = (ApiKeyAuth) defaultClient.getAuthentication("bearerToken");
bearerToken.setApiKey("YOUR API KEY");
// Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
//bearerToken.setApiKeyPrefix("Token");

DownloadedBundleServicesApi apiInstance = new DownloadedBundleServicesApi();
String referenceId = "referenceId_example"; // String | 
Long msisdn = 789L; // Long | 
Long downloadedBundleId = 789L; // Long | 
Long channelId = 789L; // Long | 
String reason = "reason_example"; // String | 
try {
    ApiResponseBoolean result = apiInstance.forceTerminate(referenceId, msisdn, downloadedBundleId, channelId, reason);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling DownloadedBundleServicesApi#forceTerminate");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **msisdn** | **Long**|  |
 **downloadedBundleId** | **Long**|  |
 **channelId** | **Long**|  |
 **reason** | **String**|  |

### Return type

[**ApiResponseBoolean**](ApiResponseBoolean.md)

### Authorization

[bearerToken](../README.md#bearerToken)

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a name="getAll"></a>
# **getAll**
> ApiResponseListDownloadedBundle getAll(referenceId, msisdn)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiClient;
//import com.unified.api_client.invoker.ApiException;
//import com.unified.api_client.invoker.Configuration;
//import com.unified.api_client.invoker.auth.*;
//import com.unified.music.api_client.DownloadedBundleServicesApi;

ApiClient defaultClient = Configuration.getDefaultApiClient();

// Configure API key authorization: bearerToken
ApiKeyAuth bearerToken = (ApiKeyAuth) defaultClient.getAuthentication("bearerToken");
bearerToken.setApiKey("YOUR API KEY");
// Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
//bearerToken.setApiKeyPrefix("Token");

DownloadedBundleServicesApi apiInstance = new DownloadedBundleServicesApi();
String referenceId = "referenceId_example"; // String | 
Long msisdn = 789L; // Long | 
try {
    ApiResponseListDownloadedBundle result = apiInstance.getAll(referenceId, msisdn);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling DownloadedBundleServicesApi#getAll");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **msisdn** | **Long**|  |

### Return type

[**ApiResponseListDownloadedBundle**](ApiResponseListDownloadedBundle.md)

### Authorization

[bearerToken](../README.md#bearerToken)

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a name="getById"></a>
# **getById**
> ApiResponseDownloadedBundle getById(referenceId, msisdn, downloadedBundleId)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiClient;
//import com.unified.api_client.invoker.ApiException;
//import com.unified.api_client.invoker.Configuration;
//import com.unified.api_client.invoker.auth.*;
//import com.unified.music.api_client.DownloadedBundleServicesApi;

ApiClient defaultClient = Configuration.getDefaultApiClient();

// Configure API key authorization: bearerToken
ApiKeyAuth bearerToken = (ApiKeyAuth) defaultClient.getAuthentication("bearerToken");
bearerToken.setApiKey("YOUR API KEY");
// Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
//bearerToken.setApiKeyPrefix("Token");

DownloadedBundleServicesApi apiInstance = new DownloadedBundleServicesApi();
String referenceId = "referenceId_example"; // String | 
Long msisdn = 789L; // Long | 
Long downloadedBundleId = 789L; // Long | 
try {
    ApiResponseDownloadedBundle result = apiInstance.getById(referenceId, msisdn, downloadedBundleId);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling DownloadedBundleServicesApi#getById");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **msisdn** | **Long**|  |
 **downloadedBundleId** | **Long**|  |

### Return type

[**ApiResponseDownloadedBundle**](ApiResponseDownloadedBundle.md)

### Authorization

[bearerToken](../README.md#bearerToken)

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a name="getFiltered"></a>
# **getFiltered**
> ApiResponseApiPaginationDownloadedBundle getFiltered(referenceId, msisdn, pageNumber, pageSize, sortByAscOrder, keyword, startDate, endDate)

Filter downloaded bundles by multiple columns



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiClient;
//import com.unified.api_client.invoker.ApiException;
//import com.unified.api_client.invoker.Configuration;
//import com.unified.api_client.invoker.auth.*;
//import com.unified.music.api_client.DownloadedBundleServicesApi;

ApiClient defaultClient = Configuration.getDefaultApiClient();

// Configure API key authorization: bearerToken
ApiKeyAuth bearerToken = (ApiKeyAuth) defaultClient.getAuthentication("bearerToken");
bearerToken.setApiKey("YOUR API KEY");
// Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
//bearerToken.setApiKeyPrefix("Token");

DownloadedBundleServicesApi apiInstance = new DownloadedBundleServicesApi();
String referenceId = "referenceId_example"; // String | ID for tracing and troubleshooting purposes
Long msisdn = 789L; // Long | 
Integer pageNumber = 56; // Integer | 
Integer pageSize = 56; // Integer | 
Boolean sortByAscOrder = false; // Boolean | Sort the list by Ascending or Descending order by download_date
String keyword = "keyword_example"; // String | 
String startDate = "startDate_example"; // String | Starting date to query from (format: yyyy-MM-dd HH:mm:ss)
String endDate = "endDate_example"; // String | Ending date to query to (format: yyyy-MM-dd HH:mm:ss)
try {
    ApiResponseApiPaginationDownloadedBundle result = apiInstance.getFiltered(referenceId, msisdn, pageNumber, pageSize, sortByAscOrder, keyword, startDate, endDate);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling DownloadedBundleServicesApi#getFiltered");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**| ID for tracing and troubleshooting purposes |
 **msisdn** | **Long**|  |
 **pageNumber** | **Integer**|  | [optional]
 **pageSize** | **Integer**|  | [optional]
 **sortByAscOrder** | **Boolean**| Sort the list by Ascending or Descending order by download_date | [optional] [default to false]
 **keyword** | **String**|  | [optional]
 **startDate** | **String**| Starting date to query from (format: yyyy-MM-dd HH:mm:ss) | [optional]
 **endDate** | **String**| Ending date to query to (format: yyyy-MM-dd HH:mm:ss) | [optional]

### Return type

[**ApiResponseApiPaginationDownloadedBundle**](ApiResponseApiPaginationDownloadedBundle.md)

### Authorization

[bearerToken](../README.md#bearerToken)

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a name="insert"></a>
# **insert**
> ApiResponseBoolean insert(referenceId, msisdn, bundleId, channelId, charged, servicePackageId, renewable, gifterMsisdn, bundleItemIds, autoSubscribe, campaignId, dayLifecycle, expiryDate, errorCode, errorDescription, priceId, extendDuration)

Download content bundle into collection. Response from this method is acknowledgement, not final result.



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiClient;
//import com.unified.api_client.invoker.ApiException;
//import com.unified.api_client.invoker.Configuration;
//import com.unified.api_client.invoker.auth.*;
//import com.unified.music.api_client.DownloadedBundleServicesApi;

ApiClient defaultClient = Configuration.getDefaultApiClient();

// Configure API key authorization: bearerToken
ApiKeyAuth bearerToken = (ApiKeyAuth) defaultClient.getAuthentication("bearerToken");
bearerToken.setApiKey("YOUR API KEY");
// Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
//bearerToken.setApiKeyPrefix("Token");

DownloadedBundleServicesApi apiInstance = new DownloadedBundleServicesApi();
String referenceId = "referenceId_example"; // String | 
Long msisdn = 789L; // Long | 
Long bundleId = 789L; // Long | 
Integer channelId = 56; // Integer | 
Boolean charged = true; // Boolean | 
Integer servicePackageId = 56; // Integer | When the service package is terminated. all linked content will get removed.
Boolean renewable = true; // Boolean | 
Long gifterMsisdn = 789L; // Long | 
String bundleItemIds = "bundleItemIds_example"; // String | 
Boolean autoSubscribe = false; // Boolean | true if this download shall trigger an auto subscription request for non-subscriber
Long campaignId = -1L; // Long | if given, only check against this promotion campaign for eligibility
Integer dayLifecycle = 56; // Integer | 
String expiryDate = "expiryDate_example"; // String | format: yyyy-MM-dd
Integer errorCode = 56; // Integer | 
String errorDescription = "errorDescription_example"; // String | 
Integer priceId = 56; // Integer | 
Integer extendDuration = 56; // Integer | 
try {
    ApiResponseBoolean result = apiInstance.insert(referenceId, msisdn, bundleId, channelId, charged, servicePackageId, renewable, gifterMsisdn, bundleItemIds, autoSubscribe, campaignId, dayLifecycle, expiryDate, errorCode, errorDescription, priceId, extendDuration);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling DownloadedBundleServicesApi#insert");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **msisdn** | **Long**|  |
 **bundleId** | **Long**|  |
 **channelId** | **Integer**|  |
 **charged** | **Boolean**|  |
 **servicePackageId** | **Integer**| When the service package is terminated. all linked content will get removed. |
 **renewable** | **Boolean**|  | [default to true]
 **gifterMsisdn** | **Long**|  | [optional]
 **bundleItemIds** | **String**|  | [optional]
 **autoSubscribe** | **Boolean**| true if this download shall trigger an auto subscription request for non-subscriber | [optional] [default to false]
 **campaignId** | **Long**| if given, only check against this promotion campaign for eligibility | [optional] [default to -1]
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

<a name="insertRenewal"></a>
# **insertRenewal**
> ApiResponseBoolean insertRenewal(referenceId, msisdn, downloadedBundleId, channelId, errorCode, errorDescription, priceId, extendDuration)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiClient;
//import com.unified.api_client.invoker.ApiException;
//import com.unified.api_client.invoker.Configuration;
//import com.unified.api_client.invoker.auth.*;
//import com.unified.music.api_client.DownloadedBundleServicesApi;

ApiClient defaultClient = Configuration.getDefaultApiClient();

// Configure API key authorization: bearerToken
ApiKeyAuth bearerToken = (ApiKeyAuth) defaultClient.getAuthentication("bearerToken");
bearerToken.setApiKey("YOUR API KEY");
// Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
//bearerToken.setApiKeyPrefix("Token");

DownloadedBundleServicesApi apiInstance = new DownloadedBundleServicesApi();
String referenceId = "referenceId_example"; // String | 
Long msisdn = 789L; // Long | 
Long downloadedBundleId = 789L; // Long | 
Integer channelId = 56; // Integer | 
Integer errorCode = 56; // Integer | 
String errorDescription = "errorDescription_example"; // String | 
Integer priceId = 56; // Integer | 
Integer extendDuration = 56; // Integer | 
try {
    ApiResponseBoolean result = apiInstance.insertRenewal(referenceId, msisdn, downloadedBundleId, channelId, errorCode, errorDescription, priceId, extendDuration);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling DownloadedBundleServicesApi#insertRenewal");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **msisdn** | **Long**|  |
 **downloadedBundleId** | **Long**|  |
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

<a name="postDelete"></a>
# **postDelete**
> ApiResponseBoolean postDelete(referenceId, msisdn, downloadedBundleId)

Delete songs from collection by downloadedBundleId



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiClient;
//import com.unified.api_client.invoker.ApiException;
//import com.unified.api_client.invoker.Configuration;
//import com.unified.api_client.invoker.auth.*;
//import com.unified.music.api_client.DownloadedBundleServicesApi;

ApiClient defaultClient = Configuration.getDefaultApiClient();

// Configure API key authorization: bearerToken
ApiKeyAuth bearerToken = (ApiKeyAuth) defaultClient.getAuthentication("bearerToken");
bearerToken.setApiKey("YOUR API KEY");
// Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
//bearerToken.setApiKeyPrefix("Token");

DownloadedBundleServicesApi apiInstance = new DownloadedBundleServicesApi();
String referenceId = "referenceId_example"; // String | 
Long msisdn = 789L; // Long | 
Long downloadedBundleId = 789L; // Long | 
try {
    ApiResponseBoolean result = apiInstance.postDelete(referenceId, msisdn, downloadedBundleId);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling DownloadedBundleServicesApi#postDelete");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **msisdn** | **Long**|  |
 **downloadedBundleId** | **Long**|  |

### Return type

[**ApiResponseBoolean**](ApiResponseBoolean.md)

### Authorization

[bearerToken](../README.md#bearerToken)

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a name="postDeleteByBundleId"></a>
# **postDeleteByBundleId**
> ApiResponseBoolean postDeleteByBundleId(referenceId, msisdn, bundleId)

Delete songs from collection by bundleId



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiClient;
//import com.unified.api_client.invoker.ApiException;
//import com.unified.api_client.invoker.Configuration;
//import com.unified.api_client.invoker.auth.*;
//import com.unified.music.api_client.DownloadedBundleServicesApi;

ApiClient defaultClient = Configuration.getDefaultApiClient();

// Configure API key authorization: bearerToken
ApiKeyAuth bearerToken = (ApiKeyAuth) defaultClient.getAuthentication("bearerToken");
bearerToken.setApiKey("YOUR API KEY");
// Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
//bearerToken.setApiKeyPrefix("Token");

DownloadedBundleServicesApi apiInstance = new DownloadedBundleServicesApi();
String referenceId = "referenceId_example"; // String | 
Long msisdn = 789L; // Long | 
String bundleId = "bundleId_example"; // String | 
try {
    ApiResponseBoolean result = apiInstance.postDeleteByBundleId(referenceId, msisdn, bundleId);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling DownloadedBundleServicesApi#postDeleteByBundleId");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **msisdn** | **Long**|  |
 **bundleId** | **String**|  |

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

Replace song from bundle, system trigger



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiClient;
//import com.unified.api_client.invoker.ApiException;
//import com.unified.api_client.invoker.Configuration;
//import com.unified.api_client.invoker.auth.*;
//import com.unified.music.api_client.DownloadedBundleServicesApi;

ApiClient defaultClient = Configuration.getDefaultApiClient();

// Configure API key authorization: bearerToken
ApiKeyAuth bearerToken = (ApiKeyAuth) defaultClient.getAuthentication("bearerToken");
bearerToken.setApiKey("YOUR API KEY");
// Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
//bearerToken.setApiKeyPrefix("Token");

DownloadedBundleServicesApi apiInstance = new DownloadedBundleServicesApi();
String referenceId = "referenceId_example"; // String | 
String serviceCode = "serviceCode_example"; // String | 
Long msisdn = 789L; // Long | 
Long existingContentId = 789L; // Long | 
Long newContentId = 789L; // Long | 
try {
    ApiResponseBoolean result = apiInstance.replaceContentSystem(referenceId, serviceCode, msisdn, existingContentId, newContentId);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling DownloadedBundleServicesApi#replaceContentSystem");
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

 - **Content-Type**: application/x-www-form-urlencoded
 - **Accept**: application/json

<a name="replaceContentUser"></a>
# **replaceContentUser**
> ApiResponseBoolean replaceContentUser(referenceId, serviceCode, msisdn, existingContentId, newContentId)

Replace song from bundle, user trigger



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiClient;
//import com.unified.api_client.invoker.ApiException;
//import com.unified.api_client.invoker.Configuration;
//import com.unified.api_client.invoker.auth.*;
//import com.unified.music.api_client.DownloadedBundleServicesApi;

ApiClient defaultClient = Configuration.getDefaultApiClient();

// Configure API key authorization: bearerToken
ApiKeyAuth bearerToken = (ApiKeyAuth) defaultClient.getAuthentication("bearerToken");
bearerToken.setApiKey("YOUR API KEY");
// Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
//bearerToken.setApiKeyPrefix("Token");

DownloadedBundleServicesApi apiInstance = new DownloadedBundleServicesApi();
String referenceId = "referenceId_example"; // String | 
String serviceCode = "serviceCode_example"; // String | 
Long msisdn = 789L; // Long | 
Long existingContentId = 789L; // Long | 
Long newContentId = 789L; // Long | 
try {
    ApiResponseBoolean result = apiInstance.replaceContentUser(referenceId, serviceCode, msisdn, existingContentId, newContentId);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling DownloadedBundleServicesApi#replaceContentUser");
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

 - **Content-Type**: application/x-www-form-urlencoded
 - **Accept**: application/json

<a name="suspend"></a>
# **suspend**
> ApiResponseBoolean suspend(referenceId, msisdn, downloadedBundleId)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiClient;
//import com.unified.api_client.invoker.ApiException;
//import com.unified.api_client.invoker.Configuration;
//import com.unified.api_client.invoker.auth.*;
//import com.unified.music.api_client.DownloadedBundleServicesApi;

ApiClient defaultClient = Configuration.getDefaultApiClient();

// Configure API key authorization: bearerToken
ApiKeyAuth bearerToken = (ApiKeyAuth) defaultClient.getAuthentication("bearerToken");
bearerToken.setApiKey("YOUR API KEY");
// Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
//bearerToken.setApiKeyPrefix("Token");

DownloadedBundleServicesApi apiInstance = new DownloadedBundleServicesApi();
String referenceId = "referenceId_example"; // String | 
Long msisdn = 789L; // Long | 
Long downloadedBundleId = 789L; // Long | 
try {
    ApiResponseBoolean result = apiInstance.suspend(referenceId, msisdn, downloadedBundleId);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling DownloadedBundleServicesApi#suspend");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **msisdn** | **Long**|  |
 **downloadedBundleId** | **Long**|  |

### Return type

[**ApiResponseBoolean**](ApiResponseBoolean.md)

### Authorization

[bearerToken](../README.md#bearerToken)

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a name="swap"></a>
# **swap**
> ApiResponseBoolean swap(referenceId, msisdn, downloadedBundleId, channelId, bundleItemIds)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiClient;
//import com.unified.api_client.invoker.ApiException;
//import com.unified.api_client.invoker.Configuration;
//import com.unified.api_client.invoker.auth.*;
//import com.unified.music.api_client.DownloadedBundleServicesApi;

ApiClient defaultClient = Configuration.getDefaultApiClient();

// Configure API key authorization: bearerToken
ApiKeyAuth bearerToken = (ApiKeyAuth) defaultClient.getAuthentication("bearerToken");
bearerToken.setApiKey("YOUR API KEY");
// Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
//bearerToken.setApiKeyPrefix("Token");

DownloadedBundleServicesApi apiInstance = new DownloadedBundleServicesApi();
String referenceId = "referenceId_example"; // String | 
Long msisdn = 789L; // Long | 
Long downloadedBundleId = 789L; // Long | 
Integer channelId = 56; // Integer | 
String bundleItemIds = "bundleItemIds_example"; // String | 
try {
    ApiResponseBoolean result = apiInstance.swap(referenceId, msisdn, downloadedBundleId, channelId, bundleItemIds);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling DownloadedBundleServicesApi#swap");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **msisdn** | **Long**|  |
 **downloadedBundleId** | **Long**|  |
 **channelId** | **Integer**|  | [optional]
 **bundleItemIds** | **String**|  | [optional]

### Return type

[**ApiResponseBoolean**](ApiResponseBoolean.md)

### Authorization

[bearerToken](../README.md#bearerToken)

### HTTP request headers

 - **Content-Type**: application/x-www-form-urlencoded
 - **Accept**: application/json

<a name="triggerUpsReminder"></a>
# **triggerUpsReminder**
> ApiResponseBoolean triggerUpsReminder(referenceId, msisdn, downloadedBundleId, channelId)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiClient;
//import com.unified.api_client.invoker.ApiException;
//import com.unified.api_client.invoker.Configuration;
//import com.unified.api_client.invoker.auth.*;
//import com.unified.music.api_client.DownloadedBundleServicesApi;

ApiClient defaultClient = Configuration.getDefaultApiClient();

// Configure API key authorization: bearerToken
ApiKeyAuth bearerToken = (ApiKeyAuth) defaultClient.getAuthentication("bearerToken");
bearerToken.setApiKey("YOUR API KEY");
// Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
//bearerToken.setApiKeyPrefix("Token");

DownloadedBundleServicesApi apiInstance = new DownloadedBundleServicesApi();
String referenceId = "referenceId_example"; // String | 
Long msisdn = 789L; // Long | 
Long downloadedBundleId = 789L; // Long | 
Long channelId = 789L; // Long | 
try {
    ApiResponseBoolean result = apiInstance.triggerUpsReminder(referenceId, msisdn, downloadedBundleId, channelId);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling DownloadedBundleServicesApi#triggerUpsReminder");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **msisdn** | **Long**|  |
 **downloadedBundleId** | **Long**|  |
 **channelId** | **Long**|  |

### Return type

[**ApiResponseBoolean**](ApiResponseBoolean.md)

### Authorization

[bearerToken](../README.md#bearerToken)

### HTTP request headers

 - **Content-Type**: application/x-www-form-urlencoded
 - **Accept**: application/json

<a name="update"></a>
# **update**
> ApiResponseBoolean update(referenceId, msisdn, downloadedBundleId, renewable, renewalPriceId, dayLifecycle, expiryDate)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiClient;
//import com.unified.api_client.invoker.ApiException;
//import com.unified.api_client.invoker.Configuration;
//import com.unified.api_client.invoker.auth.*;
//import com.unified.music.api_client.DownloadedBundleServicesApi;

ApiClient defaultClient = Configuration.getDefaultApiClient();

// Configure API key authorization: bearerToken
ApiKeyAuth bearerToken = (ApiKeyAuth) defaultClient.getAuthentication("bearerToken");
bearerToken.setApiKey("YOUR API KEY");
// Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
//bearerToken.setApiKeyPrefix("Token");

DownloadedBundleServicesApi apiInstance = new DownloadedBundleServicesApi();
String referenceId = "referenceId_example"; // String | 
Long msisdn = 789L; // Long | 
Long downloadedBundleId = 789L; // Long | 
Boolean renewable = true; // Boolean | 
Long renewalPriceId = 789L; // Long | 
Integer dayLifecycle = 56; // Integer | 
String expiryDate = "expiryDate_example"; // String | format: yyyy-MM-dd
try {
    ApiResponseBoolean result = apiInstance.update(referenceId, msisdn, downloadedBundleId, renewable, renewalPriceId, dayLifecycle, expiryDate);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling DownloadedBundleServicesApi#update");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **msisdn** | **Long**|  |
 **downloadedBundleId** | **Long**|  |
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

<a name="validateInsert"></a>
# **validateInsert**
> ApiResponseBoolean validateInsert(referenceId, msisdn, bundleId, channelId, charged, servicePackageId, renewable, gifterMsisdn, bundleItemIds, autoSubscribe, campaignId, dayLifecycle, expiryDate, errorCode, errorDescription)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiClient;
//import com.unified.api_client.invoker.ApiException;
//import com.unified.api_client.invoker.Configuration;
//import com.unified.api_client.invoker.auth.*;
//import com.unified.music.api_client.DownloadedBundleServicesApi;

ApiClient defaultClient = Configuration.getDefaultApiClient();

// Configure API key authorization: bearerToken
ApiKeyAuth bearerToken = (ApiKeyAuth) defaultClient.getAuthentication("bearerToken");
bearerToken.setApiKey("YOUR API KEY");
// Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
//bearerToken.setApiKeyPrefix("Token");

DownloadedBundleServicesApi apiInstance = new DownloadedBundleServicesApi();
String referenceId = "referenceId_example"; // String | 
Long msisdn = 789L; // Long | 
Long bundleId = 789L; // Long | 
Integer channelId = 56; // Integer | 
Boolean charged = true; // Boolean | 
Integer servicePackageId = 56; // Integer | When the service package is terminated. all linked content will get removed.
Boolean renewable = true; // Boolean | 
Long gifterMsisdn = 789L; // Long | 
String bundleItemIds = "bundleItemIds_example"; // String | 
Boolean autoSubscribe = false; // Boolean | true if this download shall trigger an auto subscription request for non-subscriber
Long campaignId = -1L; // Long | if given, only check against this promotion campaign for eligibility
Integer dayLifecycle = 56; // Integer | 
String expiryDate = "expiryDate_example"; // String | format: yyyy-MM-dd
Integer errorCode = 56; // Integer | 
String errorDescription = "errorDescription_example"; // String | 
try {
    ApiResponseBoolean result = apiInstance.validateInsert(referenceId, msisdn, bundleId, channelId, charged, servicePackageId, renewable, gifterMsisdn, bundleItemIds, autoSubscribe, campaignId, dayLifecycle, expiryDate, errorCode, errorDescription);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling DownloadedBundleServicesApi#validateInsert");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **msisdn** | **Long**|  |
 **bundleId** | **Long**|  |
 **channelId** | **Integer**|  |
 **charged** | **Boolean**|  |
 **servicePackageId** | **Integer**| When the service package is terminated. all linked content will get removed. |
 **renewable** | **Boolean**|  | [default to true]
 **gifterMsisdn** | **Long**|  | [optional]
 **bundleItemIds** | **String**|  | [optional]
 **autoSubscribe** | **Boolean**| true if this download shall trigger an auto subscription request for non-subscriber | [optional] [default to false]
 **campaignId** | **Long**| if given, only check against this promotion campaign for eligibility | [optional] [default to -1]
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

<a name="validateSwap"></a>
# **validateSwap**
> ApiResponseBoolean validateSwap(referenceId, msisdn, downloadedBundleId, channelId, bundleItemIds)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiClient;
//import com.unified.api_client.invoker.ApiException;
//import com.unified.api_client.invoker.Configuration;
//import com.unified.api_client.invoker.auth.*;
//import com.unified.music.api_client.DownloadedBundleServicesApi;

ApiClient defaultClient = Configuration.getDefaultApiClient();

// Configure API key authorization: bearerToken
ApiKeyAuth bearerToken = (ApiKeyAuth) defaultClient.getAuthentication("bearerToken");
bearerToken.setApiKey("YOUR API KEY");
// Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
//bearerToken.setApiKeyPrefix("Token");

DownloadedBundleServicesApi apiInstance = new DownloadedBundleServicesApi();
String referenceId = "referenceId_example"; // String | 
Long msisdn = 789L; // Long | 
Long downloadedBundleId = 789L; // Long | 
Integer channelId = 56; // Integer | 
String bundleItemIds = "bundleItemIds_example"; // String | 
try {
    ApiResponseBoolean result = apiInstance.validateSwap(referenceId, msisdn, downloadedBundleId, channelId, bundleItemIds);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling DownloadedBundleServicesApi#validateSwap");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **msisdn** | **Long**|  |
 **downloadedBundleId** | **Long**|  |
 **channelId** | **Integer**|  | [optional]
 **bundleItemIds** | **String**|  | [optional]

### Return type

[**ApiResponseBoolean**](ApiResponseBoolean.md)

### Authorization

[bearerToken](../README.md#bearerToken)

### HTTP request headers

 - **Content-Type**: application/x-www-form-urlencoded
 - **Accept**: application/json

<a name="validateUpdate"></a>
# **validateUpdate**
> ApiResponseBoolean validateUpdate(referenceId, msisdn, downloadedBundleId, renewable, renewalPriceId, dayLifecycle, expiryDate)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiClient;
//import com.unified.api_client.invoker.ApiException;
//import com.unified.api_client.invoker.Configuration;
//import com.unified.api_client.invoker.auth.*;
//import com.unified.music.api_client.DownloadedBundleServicesApi;

ApiClient defaultClient = Configuration.getDefaultApiClient();

// Configure API key authorization: bearerToken
ApiKeyAuth bearerToken = (ApiKeyAuth) defaultClient.getAuthentication("bearerToken");
bearerToken.setApiKey("YOUR API KEY");
// Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
//bearerToken.setApiKeyPrefix("Token");

DownloadedBundleServicesApi apiInstance = new DownloadedBundleServicesApi();
String referenceId = "referenceId_example"; // String | 
Long msisdn = 789L; // Long | 
Long downloadedBundleId = 789L; // Long | 
Boolean renewable = true; // Boolean | 
Long renewalPriceId = 789L; // Long | 
Integer dayLifecycle = 56; // Integer | 
String expiryDate = "expiryDate_example"; // String | format: yyyy-MM-dd
try {
    ApiResponseBoolean result = apiInstance.validateUpdate(referenceId, msisdn, downloadedBundleId, renewable, renewalPriceId, dayLifecycle, expiryDate);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling DownloadedBundleServicesApi#validateUpdate");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **msisdn** | **Long**|  |
 **downloadedBundleId** | **Long**|  |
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

