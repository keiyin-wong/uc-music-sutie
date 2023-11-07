# CallerListServicesApi

All URIs are relative to *http://localhost/music-suite*

Method | HTTP request | Description
------------- | ------------- | -------------
[**deleteByService**](CallerListServicesApi.md#deleteByService) | **DELETE** /service/{serviceCode}/profile/{msisdn}/caller-list/{callerListId} | Delete caller list setting
[**deleteByServiceAndCallerMsisdn**](CallerListServicesApi.md#deleteByServiceAndCallerMsisdn) | **DELETE** /service/{serviceCode}/profile/{msisdn}/caller-list/caller/{callerMsisdn} | Delete caller list setting by caller MSISDN
[**disableByService**](CallerListServicesApi.md#disableByService) | **PUT** /service/{serviceCode}/profile/{msisdn}/caller-list/{callerListId}/disable | 
[**enableByService**](CallerListServicesApi.md#enableByService) | **PUT** /service/{serviceCode}/profile/{msisdn}/caller-list/{callerListId}/enable | 
[**getByServiceAll**](CallerListServicesApi.md#getByServiceAll) | **GET** /service/{serviceCode}/profile/{msisdn}/caller-list/all | Get list of all caller list setting
[**getByServiceAndId**](CallerListServicesApi.md#getByServiceAndId) | **GET** /service/{serviceCode}/profile/{msisdn}/caller-list/{callerListId} | 
[**getByServiceFiltered**](CallerListServicesApi.md#getByServiceFiltered) | **GET** /service/{serviceCode}/profile/{msisdn}/caller-list/filter | Get list of all caller list setting filtered by keyword if provided
[**insertByService**](CallerListServicesApi.md#insertByService) | **POST** /service/{serviceCode}/profile/{msisdn}/caller-list | Create new caller list setting
[**insertByServiceForCS**](CallerListServicesApi.md#insertByServiceForCS) | **POST** /service/{serviceCode}/profile/{msisdn}/caller-list/insert-by-service | Create new caller list setting (For CS)
[**updateByService**](CallerListServicesApi.md#updateByService) | **PUT** /service/{serviceCode}/profile/{msisdn}/caller-list/{callerListId} | Deprecated, please use POST for both insert and update
[**validateInsertByService**](CallerListServicesApi.md#validateInsertByService) | **POST** /service/{serviceCode}/profile/{msisdn}/caller-list/validate | 
[**validateUpdateByService**](CallerListServicesApi.md#validateUpdateByService) | **PUT** /service/{serviceCode}/profile/{msisdn}/caller-list/{callerListId}/validate | 


<a name="deleteByService"></a>
# **deleteByService**
> ApiResponseBoolean deleteByService(referenceId, serviceCode, msisdn, callerListId)

Delete caller list setting



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiClient;
//import com.unified.api_client.invoker.ApiException;
//import com.unified.api_client.invoker.Configuration;
//import com.unified.api_client.invoker.auth.*;
//import com.unified.music.api_client.CallerListServicesApi;

ApiClient defaultClient = Configuration.getDefaultApiClient();

// Configure API key authorization: bearerToken
ApiKeyAuth bearerToken = (ApiKeyAuth) defaultClient.getAuthentication("bearerToken");
bearerToken.setApiKey("YOUR API KEY");
// Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
//bearerToken.setApiKeyPrefix("Token");

CallerListServicesApi apiInstance = new CallerListServicesApi();
String referenceId = "referenceId_example"; // String | 
String serviceCode = "serviceCode_example"; // String | 
Long msisdn = 789L; // Long | 
Long callerListId = 789L; // Long | 
try {
    ApiResponseBoolean result = apiInstance.deleteByService(referenceId, serviceCode, msisdn, callerListId);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling CallerListServicesApi#deleteByService");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **serviceCode** | **String**|  |
 **msisdn** | **Long**|  |
 **callerListId** | **Long**|  |

### Return type

[**ApiResponseBoolean**](ApiResponseBoolean.md)

### Authorization

[bearerToken](../README.md#bearerToken)

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a name="deleteByServiceAndCallerMsisdn"></a>
# **deleteByServiceAndCallerMsisdn**
> ApiResponseBoolean deleteByServiceAndCallerMsisdn(referenceId, serviceCode, msisdn, callerMsisdn)

Delete caller list setting by caller MSISDN



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiClient;
//import com.unified.api_client.invoker.ApiException;
//import com.unified.api_client.invoker.Configuration;
//import com.unified.api_client.invoker.auth.*;
//import com.unified.music.api_client.CallerListServicesApi;

ApiClient defaultClient = Configuration.getDefaultApiClient();

// Configure API key authorization: bearerToken
ApiKeyAuth bearerToken = (ApiKeyAuth) defaultClient.getAuthentication("bearerToken");
bearerToken.setApiKey("YOUR API KEY");
// Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
//bearerToken.setApiKeyPrefix("Token");

CallerListServicesApi apiInstance = new CallerListServicesApi();
String referenceId = "referenceId_example"; // String | 
String serviceCode = "serviceCode_example"; // String | 
Long msisdn = 789L; // Long | 
Long callerMsisdn = 789L; // Long | 
try {
    ApiResponseBoolean result = apiInstance.deleteByServiceAndCallerMsisdn(referenceId, serviceCode, msisdn, callerMsisdn);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling CallerListServicesApi#deleteByServiceAndCallerMsisdn");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **serviceCode** | **String**|  |
 **msisdn** | **Long**|  |
 **callerMsisdn** | **Long**|  |

### Return type

[**ApiResponseBoolean**](ApiResponseBoolean.md)

### Authorization

[bearerToken](../README.md#bearerToken)

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a name="disableByService"></a>
# **disableByService**
> ApiResponseBoolean disableByService(referenceId, serviceCode, msisdn, callerListId)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiClient;
//import com.unified.api_client.invoker.ApiException;
//import com.unified.api_client.invoker.Configuration;
//import com.unified.api_client.invoker.auth.*;
//import com.unified.music.api_client.CallerListServicesApi;

ApiClient defaultClient = Configuration.getDefaultApiClient();

// Configure API key authorization: bearerToken
ApiKeyAuth bearerToken = (ApiKeyAuth) defaultClient.getAuthentication("bearerToken");
bearerToken.setApiKey("YOUR API KEY");
// Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
//bearerToken.setApiKeyPrefix("Token");

CallerListServicesApi apiInstance = new CallerListServicesApi();
String referenceId = "referenceId_example"; // String | 
String serviceCode = "serviceCode_example"; // String | 
Long msisdn = 789L; // Long | 
Long callerListId = 789L; // Long | 
try {
    ApiResponseBoolean result = apiInstance.disableByService(referenceId, serviceCode, msisdn, callerListId);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling CallerListServicesApi#disableByService");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **serviceCode** | **String**|  |
 **msisdn** | **Long**|  |
 **callerListId** | **Long**|  |

### Return type

[**ApiResponseBoolean**](ApiResponseBoolean.md)

### Authorization

[bearerToken](../README.md#bearerToken)

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a name="enableByService"></a>
# **enableByService**
> ApiResponseBoolean enableByService(referenceId, serviceCode, msisdn, callerListId)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiClient;
//import com.unified.api_client.invoker.ApiException;
//import com.unified.api_client.invoker.Configuration;
//import com.unified.api_client.invoker.auth.*;
//import com.unified.music.api_client.CallerListServicesApi;

ApiClient defaultClient = Configuration.getDefaultApiClient();

// Configure API key authorization: bearerToken
ApiKeyAuth bearerToken = (ApiKeyAuth) defaultClient.getAuthentication("bearerToken");
bearerToken.setApiKey("YOUR API KEY");
// Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
//bearerToken.setApiKeyPrefix("Token");

CallerListServicesApi apiInstance = new CallerListServicesApi();
String referenceId = "referenceId_example"; // String | 
String serviceCode = "serviceCode_example"; // String | 
Long msisdn = 789L; // Long | 
Long callerListId = 789L; // Long | 
try {
    ApiResponseBoolean result = apiInstance.enableByService(referenceId, serviceCode, msisdn, callerListId);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling CallerListServicesApi#enableByService");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **serviceCode** | **String**|  |
 **msisdn** | **Long**|  |
 **callerListId** | **Long**|  |

### Return type

[**ApiResponseBoolean**](ApiResponseBoolean.md)

### Authorization

[bearerToken](../README.md#bearerToken)

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a name="getByServiceAll"></a>
# **getByServiceAll**
> ApiResponseListCallerList getByServiceAll(referenceId, serviceCode, msisdn)

Get list of all caller list setting



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiClient;
//import com.unified.api_client.invoker.ApiException;
//import com.unified.api_client.invoker.Configuration;
//import com.unified.api_client.invoker.auth.*;
//import com.unified.music.api_client.CallerListServicesApi;

ApiClient defaultClient = Configuration.getDefaultApiClient();

// Configure API key authorization: bearerToken
ApiKeyAuth bearerToken = (ApiKeyAuth) defaultClient.getAuthentication("bearerToken");
bearerToken.setApiKey("YOUR API KEY");
// Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
//bearerToken.setApiKeyPrefix("Token");

CallerListServicesApi apiInstance = new CallerListServicesApi();
String referenceId = "referenceId_example"; // String | 
String serviceCode = "serviceCode_example"; // String | 
Long msisdn = 789L; // Long | 
try {
    ApiResponseListCallerList result = apiInstance.getByServiceAll(referenceId, serviceCode, msisdn);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling CallerListServicesApi#getByServiceAll");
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

[**ApiResponseListCallerList**](ApiResponseListCallerList.md)

### Authorization

[bearerToken](../README.md#bearerToken)

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a name="getByServiceAndId"></a>
# **getByServiceAndId**
> ApiResponseCallerList getByServiceAndId(referenceId, serviceCode, msisdn, callerListId)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiClient;
//import com.unified.api_client.invoker.ApiException;
//import com.unified.api_client.invoker.Configuration;
//import com.unified.api_client.invoker.auth.*;
//import com.unified.music.api_client.CallerListServicesApi;

ApiClient defaultClient = Configuration.getDefaultApiClient();

// Configure API key authorization: bearerToken
ApiKeyAuth bearerToken = (ApiKeyAuth) defaultClient.getAuthentication("bearerToken");
bearerToken.setApiKey("YOUR API KEY");
// Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
//bearerToken.setApiKeyPrefix("Token");

CallerListServicesApi apiInstance = new CallerListServicesApi();
String referenceId = "referenceId_example"; // String | 
String serviceCode = "serviceCode_example"; // String | 
Long msisdn = 789L; // Long | 
Long callerListId = 789L; // Long | 
try {
    ApiResponseCallerList result = apiInstance.getByServiceAndId(referenceId, serviceCode, msisdn, callerListId);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling CallerListServicesApi#getByServiceAndId");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **serviceCode** | **String**|  |
 **msisdn** | **Long**|  |
 **callerListId** | **Long**|  |

### Return type

[**ApiResponseCallerList**](ApiResponseCallerList.md)

### Authorization

[bearerToken](../README.md#bearerToken)

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a name="getByServiceFiltered"></a>
# **getByServiceFiltered**
> ApiResponseApiPaginationCallerList getByServiceFiltered(referenceId, serviceCode, msisdn, keyword, pageNumber, pageSize, startDate, endDate)

Get list of all caller list setting filtered by keyword if provided



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiClient;
//import com.unified.api_client.invoker.ApiException;
//import com.unified.api_client.invoker.Configuration;
//import com.unified.api_client.invoker.auth.*;
//import com.unified.music.api_client.CallerListServicesApi;

ApiClient defaultClient = Configuration.getDefaultApiClient();

// Configure API key authorization: bearerToken
ApiKeyAuth bearerToken = (ApiKeyAuth) defaultClient.getAuthentication("bearerToken");
bearerToken.setApiKey("YOUR API KEY");
// Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
//bearerToken.setApiKeyPrefix("Token");

CallerListServicesApi apiInstance = new CallerListServicesApi();
String referenceId = "referenceId_example"; // String | 
String serviceCode = "serviceCode_example"; // String | 
Long msisdn = 789L; // Long | 
String keyword = "keyword_example"; // String | 
Integer pageNumber = 56; // Integer | 
Integer pageSize = 56; // Integer | 
String startDate = "startDate_example"; // String | Starting date to query from (format: yyyy-MM-dd HH:mm:ss)
String endDate = "endDate_example"; // String | Ending date to query to (format: yyyy-MM-dd HH:mm:ss)
try {
    ApiResponseApiPaginationCallerList result = apiInstance.getByServiceFiltered(referenceId, serviceCode, msisdn, keyword, pageNumber, pageSize, startDate, endDate);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling CallerListServicesApi#getByServiceFiltered");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **serviceCode** | **String**|  |
 **msisdn** | **Long**|  |
 **keyword** | **String**|  | [optional]
 **pageNumber** | **Integer**|  | [optional]
 **pageSize** | **Integer**|  | [optional]
 **startDate** | **String**| Starting date to query from (format: yyyy-MM-dd HH:mm:ss) | [optional]
 **endDate** | **String**| Ending date to query to (format: yyyy-MM-dd HH:mm:ss) | [optional]

### Return type

[**ApiResponseApiPaginationCallerList**](ApiResponseApiPaginationCallerList.md)

### Authorization

[bearerToken](../README.md#bearerToken)

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a name="insertByService"></a>
# **insertByService**
> ApiResponseBoolean insertByService(referenceId, serviceCode, msisdn, callerMsisdn, callerName, greetingEnabled, greetingId, contentId, collectionId, playlistId, keymapId, scheduleId)

Create new caller list setting



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiClient;
//import com.unified.api_client.invoker.ApiException;
//import com.unified.api_client.invoker.Configuration;
//import com.unified.api_client.invoker.auth.*;
//import com.unified.music.api_client.CallerListServicesApi;

ApiClient defaultClient = Configuration.getDefaultApiClient();

// Configure API key authorization: bearerToken
ApiKeyAuth bearerToken = (ApiKeyAuth) defaultClient.getAuthentication("bearerToken");
bearerToken.setApiKey("YOUR API KEY");
// Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
//bearerToken.setApiKeyPrefix("Token");

CallerListServicesApi apiInstance = new CallerListServicesApi();
String referenceId = "referenceId_example"; // String | 
String serviceCode = "serviceCode_example"; // String | 
Long msisdn = 789L; // Long | 
Long callerMsisdn = 789L; // Long | A-party MSISDN
String callerName = "callerName_example"; // String | 
Boolean greetingEnabled = true; // Boolean | 
Long greetingId = 789L; // Long | 1 = random. When greetingEnabled = true, greetingId must be give.
Long contentId = 789L; // Long | Content ID of content to be set for caller, required when set individual content to caller
Long collectionId = 789L; // Long | Collection ID of content to be set for caller, required when set individual content to caller. If given, contentId will be ignored.
Long playlistId = 789L; // Long | 
Long keymapId = 789L; // Long | 
Long scheduleId = 789L; // Long | 
try {
    ApiResponseBoolean result = apiInstance.insertByService(referenceId, serviceCode, msisdn, callerMsisdn, callerName, greetingEnabled, greetingId, contentId, collectionId, playlistId, keymapId, scheduleId);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling CallerListServicesApi#insertByService");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **serviceCode** | **String**|  |
 **msisdn** | **Long**|  |
 **callerMsisdn** | **Long**| A-party MSISDN |
 **callerName** | **String**|  | [optional]
 **greetingEnabled** | **Boolean**|  | [optional]
 **greetingId** | **Long**| 1 &#x3D; random. When greetingEnabled &#x3D; true, greetingId must be give. | [optional]
 **contentId** | **Long**| Content ID of content to be set for caller, required when set individual content to caller | [optional]
 **collectionId** | **Long**| Collection ID of content to be set for caller, required when set individual content to caller. If given, contentId will be ignored. | [optional]
 **playlistId** | **Long**|  | [optional]
 **keymapId** | **Long**|  | [optional]
 **scheduleId** | **Long**|  | [optional]

### Return type

[**ApiResponseBoolean**](ApiResponseBoolean.md)

### Authorization

[bearerToken](../README.md#bearerToken)

### HTTP request headers

 - **Content-Type**: application/x-www-form-urlencoded
 - **Accept**: application/json

<a name="insertByServiceForCS"></a>
# **insertByServiceForCS**
> ApiResponseBoolean insertByServiceForCS(referenceId, serviceCode, msisdn, callerMsisdn, callerName, greetingEnabled, greetingId, contentId, collectionId, playlistId, keymapId, scheduleId)

Create new caller list setting (For CS)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiClient;
//import com.unified.api_client.invoker.ApiException;
//import com.unified.api_client.invoker.Configuration;
//import com.unified.api_client.invoker.auth.*;
//import com.unified.music.api_client.CallerListServicesApi;

ApiClient defaultClient = Configuration.getDefaultApiClient();

// Configure API key authorization: bearerToken
ApiKeyAuth bearerToken = (ApiKeyAuth) defaultClient.getAuthentication("bearerToken");
bearerToken.setApiKey("YOUR API KEY");
// Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
//bearerToken.setApiKeyPrefix("Token");

CallerListServicesApi apiInstance = new CallerListServicesApi();
String referenceId = "referenceId_example"; // String | 
String serviceCode = "serviceCode_example"; // String | 
Long msisdn = 789L; // Long | 
Long callerMsisdn = 789L; // Long | A-party MSISDN
String callerName = "callerName_example"; // String | 
Boolean greetingEnabled = true; // Boolean | 
Long greetingId = 789L; // Long | 1 = random. When greetingEnabled = true, greetingId must be give.
Long contentId = 789L; // Long | Content ID of content to be set for caller, required when set individual content to caller
Long collectionId = 789L; // Long | Collection ID of content to be set for caller, required when set individual content to caller. If given, contentId will be ignored.
Long playlistId = 789L; // Long | 
Long keymapId = 789L; // Long | 
Long scheduleId = 789L; // Long | 
try {
    ApiResponseBoolean result = apiInstance.insertByServiceForCS(referenceId, serviceCode, msisdn, callerMsisdn, callerName, greetingEnabled, greetingId, contentId, collectionId, playlistId, keymapId, scheduleId);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling CallerListServicesApi#insertByServiceForCS");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **serviceCode** | **String**|  |
 **msisdn** | **Long**|  |
 **callerMsisdn** | **Long**| A-party MSISDN |
 **callerName** | **String**|  | [optional]
 **greetingEnabled** | **Boolean**|  | [optional]
 **greetingId** | **Long**| 1 &#x3D; random. When greetingEnabled &#x3D; true, greetingId must be give. | [optional]
 **contentId** | **Long**| Content ID of content to be set for caller, required when set individual content to caller | [optional]
 **collectionId** | **Long**| Collection ID of content to be set for caller, required when set individual content to caller. If given, contentId will be ignored. | [optional]
 **playlistId** | **Long**|  | [optional]
 **keymapId** | **Long**|  | [optional]
 **scheduleId** | **Long**|  | [optional]

### Return type

[**ApiResponseBoolean**](ApiResponseBoolean.md)

### Authorization

[bearerToken](../README.md#bearerToken)

### HTTP request headers

 - **Content-Type**: application/x-www-form-urlencoded
 - **Accept**: application/json

<a name="updateByService"></a>
# **updateByService**
> ApiResponseBoolean updateByService(referenceId, serviceCode, msisdn, callerListId, callerMsisdn, callerName, greetingEnabled, greetingId, contentId, collectionId, playlistId, keymapId, scheduleId)

Deprecated, please use POST for both insert and update



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiClient;
//import com.unified.api_client.invoker.ApiException;
//import com.unified.api_client.invoker.Configuration;
//import com.unified.api_client.invoker.auth.*;
//import com.unified.music.api_client.CallerListServicesApi;

ApiClient defaultClient = Configuration.getDefaultApiClient();

// Configure API key authorization: bearerToken
ApiKeyAuth bearerToken = (ApiKeyAuth) defaultClient.getAuthentication("bearerToken");
bearerToken.setApiKey("YOUR API KEY");
// Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
//bearerToken.setApiKeyPrefix("Token");

CallerListServicesApi apiInstance = new CallerListServicesApi();
String referenceId = "referenceId_example"; // String | 
String serviceCode = "serviceCode_example"; // String | 
Long msisdn = 789L; // Long | 
Long callerListId = 789L; // Long | 
Long callerMsisdn = 789L; // Long | A-party MSISDN
String callerName = "callerName_example"; // String | 
Boolean greetingEnabled = true; // Boolean | 
Long greetingId = 789L; // Long | 1 = random. When greetingEnabled = true, greetingId must be give.
Long contentId = 789L; // Long | Content ID of content to be set for caller, required when set individual content to caller
Long collectionId = 789L; // Long | Collection ID of content to be set for caller, required when set individual content to caller. If given, contentId will be ignored.
Long playlistId = 789L; // Long | 
Long keymapId = 789L; // Long | 
Long scheduleId = 789L; // Long | 
try {
    ApiResponseBoolean result = apiInstance.updateByService(referenceId, serviceCode, msisdn, callerListId, callerMsisdn, callerName, greetingEnabled, greetingId, contentId, collectionId, playlistId, keymapId, scheduleId);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling CallerListServicesApi#updateByService");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **serviceCode** | **String**|  |
 **msisdn** | **Long**|  |
 **callerListId** | **Long**|  |
 **callerMsisdn** | **Long**| A-party MSISDN |
 **callerName** | **String**|  | [optional]
 **greetingEnabled** | **Boolean**|  | [optional]
 **greetingId** | **Long**| 1 &#x3D; random. When greetingEnabled &#x3D; true, greetingId must be give. | [optional]
 **contentId** | **Long**| Content ID of content to be set for caller, required when set individual content to caller | [optional]
 **collectionId** | **Long**| Collection ID of content to be set for caller, required when set individual content to caller. If given, contentId will be ignored. | [optional]
 **playlistId** | **Long**|  | [optional]
 **keymapId** | **Long**|  | [optional]
 **scheduleId** | **Long**|  | [optional]

### Return type

[**ApiResponseBoolean**](ApiResponseBoolean.md)

### Authorization

[bearerToken](../README.md#bearerToken)

### HTTP request headers

 - **Content-Type**: application/x-www-form-urlencoded
 - **Accept**: application/json

<a name="validateInsertByService"></a>
# **validateInsertByService**
> ApiResponseBoolean validateInsertByService(referenceId, serviceCode, msisdn, callerMsisdn, callerName, greetingEnabled, greetingId, contentId, collectionId, playlistId, keymapId, scheduleId)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiClient;
//import com.unified.api_client.invoker.ApiException;
//import com.unified.api_client.invoker.Configuration;
//import com.unified.api_client.invoker.auth.*;
//import com.unified.music.api_client.CallerListServicesApi;

ApiClient defaultClient = Configuration.getDefaultApiClient();

// Configure API key authorization: bearerToken
ApiKeyAuth bearerToken = (ApiKeyAuth) defaultClient.getAuthentication("bearerToken");
bearerToken.setApiKey("YOUR API KEY");
// Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
//bearerToken.setApiKeyPrefix("Token");

CallerListServicesApi apiInstance = new CallerListServicesApi();
String referenceId = "referenceId_example"; // String | 
String serviceCode = "serviceCode_example"; // String | 
Long msisdn = 789L; // Long | 
Long callerMsisdn = 789L; // Long | A-party MSISDN
String callerName = "callerName_example"; // String | 
Boolean greetingEnabled = true; // Boolean | 
Long greetingId = 789L; // Long | 1 = random. When greetingEnabled = true, greetingId must be give.
Long contentId = 789L; // Long | Content ID of content to be set for caller, required when set individual content to caller
Long collectionId = 789L; // Long | Collection ID of content to be set for caller, required when set individual content to caller. If given, contentId will be ignored.
Long playlistId = 789L; // Long | 
Long keymapId = 789L; // Long | 
Long scheduleId = 789L; // Long | 
try {
    ApiResponseBoolean result = apiInstance.validateInsertByService(referenceId, serviceCode, msisdn, callerMsisdn, callerName, greetingEnabled, greetingId, contentId, collectionId, playlistId, keymapId, scheduleId);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling CallerListServicesApi#validateInsertByService");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **serviceCode** | **String**|  |
 **msisdn** | **Long**|  |
 **callerMsisdn** | **Long**| A-party MSISDN |
 **callerName** | **String**|  | [optional]
 **greetingEnabled** | **Boolean**|  | [optional]
 **greetingId** | **Long**| 1 &#x3D; random. When greetingEnabled &#x3D; true, greetingId must be give. | [optional]
 **contentId** | **Long**| Content ID of content to be set for caller, required when set individual content to caller | [optional]
 **collectionId** | **Long**| Collection ID of content to be set for caller, required when set individual content to caller. If given, contentId will be ignored. | [optional]
 **playlistId** | **Long**|  | [optional]
 **keymapId** | **Long**|  | [optional]
 **scheduleId** | **Long**|  | [optional]

### Return type

[**ApiResponseBoolean**](ApiResponseBoolean.md)

### Authorization

[bearerToken](../README.md#bearerToken)

### HTTP request headers

 - **Content-Type**: application/x-www-form-urlencoded
 - **Accept**: application/json

<a name="validateUpdateByService"></a>
# **validateUpdateByService**
> ApiResponseBoolean validateUpdateByService(referenceId, serviceCode, msisdn, callerListId, callerMsisdn, callerName, greetingEnabled, greetingId, contentId, collectionId, playlistId, keymapId, scheduleId)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiClient;
//import com.unified.api_client.invoker.ApiException;
//import com.unified.api_client.invoker.Configuration;
//import com.unified.api_client.invoker.auth.*;
//import com.unified.music.api_client.CallerListServicesApi;

ApiClient defaultClient = Configuration.getDefaultApiClient();

// Configure API key authorization: bearerToken
ApiKeyAuth bearerToken = (ApiKeyAuth) defaultClient.getAuthentication("bearerToken");
bearerToken.setApiKey("YOUR API KEY");
// Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
//bearerToken.setApiKeyPrefix("Token");

CallerListServicesApi apiInstance = new CallerListServicesApi();
String referenceId = "referenceId_example"; // String | 
String serviceCode = "serviceCode_example"; // String | 
Long msisdn = 789L; // Long | 
Long callerListId = 789L; // Long | 
Long callerMsisdn = 789L; // Long | A-party MSISDN
String callerName = "callerName_example"; // String | 
Boolean greetingEnabled = true; // Boolean | 
Long greetingId = 789L; // Long | 1 = random. When greetingEnabled = true, greetingId must be give.
Long contentId = 789L; // Long | Content ID of content to be set for caller, required when set individual content to caller
Long collectionId = 789L; // Long | Collection ID of content to be set for caller, required when set individual content to caller. If given, contentId will be ignored.
Long playlistId = 789L; // Long | 
Long keymapId = 789L; // Long | 
Long scheduleId = 789L; // Long | 
try {
    ApiResponseBoolean result = apiInstance.validateUpdateByService(referenceId, serviceCode, msisdn, callerListId, callerMsisdn, callerName, greetingEnabled, greetingId, contentId, collectionId, playlistId, keymapId, scheduleId);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling CallerListServicesApi#validateUpdateByService");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **serviceCode** | **String**|  |
 **msisdn** | **Long**|  |
 **callerListId** | **Long**|  |
 **callerMsisdn** | **Long**| A-party MSISDN |
 **callerName** | **String**|  | [optional]
 **greetingEnabled** | **Boolean**|  | [optional]
 **greetingId** | **Long**| 1 &#x3D; random. When greetingEnabled &#x3D; true, greetingId must be give. | [optional]
 **contentId** | **Long**| Content ID of content to be set for caller, required when set individual content to caller | [optional]
 **collectionId** | **Long**| Collection ID of content to be set for caller, required when set individual content to caller. If given, contentId will be ignored. | [optional]
 **playlistId** | **Long**|  | [optional]
 **keymapId** | **Long**|  | [optional]
 **scheduleId** | **Long**|  | [optional]

### Return type

[**ApiResponseBoolean**](ApiResponseBoolean.md)

### Authorization

[bearerToken](../README.md#bearerToken)

### HTTP request headers

 - **Content-Type**: application/x-www-form-urlencoded
 - **Accept**: application/json

