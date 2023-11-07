# CallerGroupServicesApi

All URIs are relative to *http://localhost/music-suite*

Method | HTTP request | Description
------------- | ------------- | -------------
[**deleteByService**](CallerGroupServicesApi.md#deleteByService) | **DELETE** /service/{serviceCode}/profile/{msisdn}/caller-group/{callerGroupId} | 
[**disableByService**](CallerGroupServicesApi.md#disableByService) | **PUT** /service/{serviceCode}/profile/{msisdn}/caller-group/{callerGroupId}/disable | 
[**enableByService**](CallerGroupServicesApi.md#enableByService) | **PUT** /service/{serviceCode}/profile/{msisdn}/caller-group/{callerGroupId}/enable | 
[**getByServiceAll**](CallerGroupServicesApi.md#getByServiceAll) | **GET** /service/{serviceCode}/profile/{msisdn}/caller-group/all | 
[**getByServiceAndId**](CallerGroupServicesApi.md#getByServiceAndId) | **GET** /service/{serviceCode}/profile/{msisdn}/caller-group/{callerGroupId} | 
[**getByServiceFiltered**](CallerGroupServicesApi.md#getByServiceFiltered) | **GET** /service/{serviceCode}/profile/{msisdn}/caller-group/filter | Get list of all caller group setting filtered by keyword if provided
[**insertByService**](CallerGroupServicesApi.md#insertByService) | **POST** /service/{serviceCode}/profile/{msisdn}/caller-group | 
[**insertByServiceForCS**](CallerGroupServicesApi.md#insertByServiceForCS) | **POST** /service/{serviceCode}/profile/{msisdn}/caller-group/insert-by-service | Create new caller group setting (For CS)
[**updateByService**](CallerGroupServicesApi.md#updateByService) | **PUT** /service/{serviceCode}/profile/{msisdn}/caller-group/{callerGroupId} | 
[**updateByServiceForCS**](CallerGroupServicesApi.md#updateByServiceForCS) | **PUT** /service/{serviceCode}/profile/{msisdn}/caller-group/update-by-service/{callerGroupId} | Update caller group settings (For CS)
[**validateInsertByService**](CallerGroupServicesApi.md#validateInsertByService) | **POST** /service/{serviceCode}/profile/{msisdn}/caller-group/validate | 
[**validateUpdateByService**](CallerGroupServicesApi.md#validateUpdateByService) | **PUT** /service/{serviceCode}/profile/{msisdn}/caller-group/{callerGroupId}/validate | 


<a name="deleteByService"></a>
# **deleteByService**
> ApiResponseBoolean deleteByService(referenceId, serviceCode, msisdn, callerGroupId)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiClient;
//import com.unified.api_client.invoker.ApiException;
//import com.unified.api_client.invoker.Configuration;
//import com.unified.api_client.invoker.auth.*;
//import com.unified.music.api_client.CallerGroupServicesApi;

ApiClient defaultClient = Configuration.getDefaultApiClient();

// Configure API key authorization: bearerToken
ApiKeyAuth bearerToken = (ApiKeyAuth) defaultClient.getAuthentication("bearerToken");
bearerToken.setApiKey("YOUR API KEY");
// Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
//bearerToken.setApiKeyPrefix("Token");

CallerGroupServicesApi apiInstance = new CallerGroupServicesApi();
String referenceId = "referenceId_example"; // String | 
String serviceCode = "serviceCode_example"; // String | 
Long msisdn = 789L; // Long | 
Long callerGroupId = 789L; // Long | 
try {
    ApiResponseBoolean result = apiInstance.deleteByService(referenceId, serviceCode, msisdn, callerGroupId);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling CallerGroupServicesApi#deleteByService");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **serviceCode** | **String**|  |
 **msisdn** | **Long**|  |
 **callerGroupId** | **Long**|  |

### Return type

[**ApiResponseBoolean**](ApiResponseBoolean.md)

### Authorization

[bearerToken](../README.md#bearerToken)

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a name="disableByService"></a>
# **disableByService**
> ApiResponseBoolean disableByService(referenceId, serviceCode, msisdn, callerGroupId)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiClient;
//import com.unified.api_client.invoker.ApiException;
//import com.unified.api_client.invoker.Configuration;
//import com.unified.api_client.invoker.auth.*;
//import com.unified.music.api_client.CallerGroupServicesApi;

ApiClient defaultClient = Configuration.getDefaultApiClient();

// Configure API key authorization: bearerToken
ApiKeyAuth bearerToken = (ApiKeyAuth) defaultClient.getAuthentication("bearerToken");
bearerToken.setApiKey("YOUR API KEY");
// Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
//bearerToken.setApiKeyPrefix("Token");

CallerGroupServicesApi apiInstance = new CallerGroupServicesApi();
String referenceId = "referenceId_example"; // String | 
String serviceCode = "serviceCode_example"; // String | 
Long msisdn = 789L; // Long | 
Long callerGroupId = 789L; // Long | 
try {
    ApiResponseBoolean result = apiInstance.disableByService(referenceId, serviceCode, msisdn, callerGroupId);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling CallerGroupServicesApi#disableByService");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **serviceCode** | **String**|  |
 **msisdn** | **Long**|  |
 **callerGroupId** | **Long**|  |

### Return type

[**ApiResponseBoolean**](ApiResponseBoolean.md)

### Authorization

[bearerToken](../README.md#bearerToken)

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a name="enableByService"></a>
# **enableByService**
> ApiResponseBoolean enableByService(referenceId, serviceCode, msisdn, callerGroupId)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiClient;
//import com.unified.api_client.invoker.ApiException;
//import com.unified.api_client.invoker.Configuration;
//import com.unified.api_client.invoker.auth.*;
//import com.unified.music.api_client.CallerGroupServicesApi;

ApiClient defaultClient = Configuration.getDefaultApiClient();

// Configure API key authorization: bearerToken
ApiKeyAuth bearerToken = (ApiKeyAuth) defaultClient.getAuthentication("bearerToken");
bearerToken.setApiKey("YOUR API KEY");
// Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
//bearerToken.setApiKeyPrefix("Token");

CallerGroupServicesApi apiInstance = new CallerGroupServicesApi();
String referenceId = "referenceId_example"; // String | 
String serviceCode = "serviceCode_example"; // String | 
Long msisdn = 789L; // Long | 
Long callerGroupId = 789L; // Long | 
try {
    ApiResponseBoolean result = apiInstance.enableByService(referenceId, serviceCode, msisdn, callerGroupId);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling CallerGroupServicesApi#enableByService");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **serviceCode** | **String**|  |
 **msisdn** | **Long**|  |
 **callerGroupId** | **Long**|  |

### Return type

[**ApiResponseBoolean**](ApiResponseBoolean.md)

### Authorization

[bearerToken](../README.md#bearerToken)

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a name="getByServiceAll"></a>
# **getByServiceAll**
> ApiResponseListCallerGroup getByServiceAll(referenceId, serviceCode, msisdn)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiClient;
//import com.unified.api_client.invoker.ApiException;
//import com.unified.api_client.invoker.Configuration;
//import com.unified.api_client.invoker.auth.*;
//import com.unified.music.api_client.CallerGroupServicesApi;

ApiClient defaultClient = Configuration.getDefaultApiClient();

// Configure API key authorization: bearerToken
ApiKeyAuth bearerToken = (ApiKeyAuth) defaultClient.getAuthentication("bearerToken");
bearerToken.setApiKey("YOUR API KEY");
// Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
//bearerToken.setApiKeyPrefix("Token");

CallerGroupServicesApi apiInstance = new CallerGroupServicesApi();
String referenceId = "referenceId_example"; // String | 
String serviceCode = "serviceCode_example"; // String | 
Long msisdn = 789L; // Long | 
try {
    ApiResponseListCallerGroup result = apiInstance.getByServiceAll(referenceId, serviceCode, msisdn);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling CallerGroupServicesApi#getByServiceAll");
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

[**ApiResponseListCallerGroup**](ApiResponseListCallerGroup.md)

### Authorization

[bearerToken](../README.md#bearerToken)

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a name="getByServiceAndId"></a>
# **getByServiceAndId**
> ApiResponseCallerGroup getByServiceAndId(referenceId, serviceCode, msisdn, callerGroupId)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiClient;
//import com.unified.api_client.invoker.ApiException;
//import com.unified.api_client.invoker.Configuration;
//import com.unified.api_client.invoker.auth.*;
//import com.unified.music.api_client.CallerGroupServicesApi;

ApiClient defaultClient = Configuration.getDefaultApiClient();

// Configure API key authorization: bearerToken
ApiKeyAuth bearerToken = (ApiKeyAuth) defaultClient.getAuthentication("bearerToken");
bearerToken.setApiKey("YOUR API KEY");
// Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
//bearerToken.setApiKeyPrefix("Token");

CallerGroupServicesApi apiInstance = new CallerGroupServicesApi();
String referenceId = "referenceId_example"; // String | 
String serviceCode = "serviceCode_example"; // String | 
Long msisdn = 789L; // Long | 
Long callerGroupId = 789L; // Long | 
try {
    ApiResponseCallerGroup result = apiInstance.getByServiceAndId(referenceId, serviceCode, msisdn, callerGroupId);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling CallerGroupServicesApi#getByServiceAndId");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **serviceCode** | **String**|  |
 **msisdn** | **Long**|  |
 **callerGroupId** | **Long**|  |

### Return type

[**ApiResponseCallerGroup**](ApiResponseCallerGroup.md)

### Authorization

[bearerToken](../README.md#bearerToken)

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a name="getByServiceFiltered"></a>
# **getByServiceFiltered**
> ApiResponseApiPaginationCallerGroup getByServiceFiltered(referenceId, serviceCode, msisdn, keyword, pageNumber, pageSize, startDate, endDate)

Get list of all caller group setting filtered by keyword if provided



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiClient;
//import com.unified.api_client.invoker.ApiException;
//import com.unified.api_client.invoker.Configuration;
//import com.unified.api_client.invoker.auth.*;
//import com.unified.music.api_client.CallerGroupServicesApi;

ApiClient defaultClient = Configuration.getDefaultApiClient();

// Configure API key authorization: bearerToken
ApiKeyAuth bearerToken = (ApiKeyAuth) defaultClient.getAuthentication("bearerToken");
bearerToken.setApiKey("YOUR API KEY");
// Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
//bearerToken.setApiKeyPrefix("Token");

CallerGroupServicesApi apiInstance = new CallerGroupServicesApi();
String referenceId = "referenceId_example"; // String | 
String serviceCode = "serviceCode_example"; // String | 
Long msisdn = 789L; // Long | 
String keyword = "keyword_example"; // String | 
Integer pageNumber = 56; // Integer | 
Integer pageSize = 56; // Integer | 
String startDate = "startDate_example"; // String | Starting date to query from (format: yyyy-MM-dd HH:mm:ss)
String endDate = "endDate_example"; // String | Ending date to query to (format: yyyy-MM-dd HH:mm:ss)
try {
    ApiResponseApiPaginationCallerGroup result = apiInstance.getByServiceFiltered(referenceId, serviceCode, msisdn, keyword, pageNumber, pageSize, startDate, endDate);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling CallerGroupServicesApi#getByServiceFiltered");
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

[**ApiResponseApiPaginationCallerGroup**](ApiResponseApiPaginationCallerGroup.md)

### Authorization

[bearerToken](../README.md#bearerToken)

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a name="insertByService"></a>
# **insertByService**
> ApiResponseBoolean insertByService(referenceId, serviceCode, msisdn, name, greetingEnabled, greetingId, collectionId, playlistId, keymapId, scheduleId, callerListIds, callerListMsisdns)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiClient;
//import com.unified.api_client.invoker.ApiException;
//import com.unified.api_client.invoker.Configuration;
//import com.unified.api_client.invoker.auth.*;
//import com.unified.music.api_client.CallerGroupServicesApi;

ApiClient defaultClient = Configuration.getDefaultApiClient();

// Configure API key authorization: bearerToken
ApiKeyAuth bearerToken = (ApiKeyAuth) defaultClient.getAuthentication("bearerToken");
bearerToken.setApiKey("YOUR API KEY");
// Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
//bearerToken.setApiKeyPrefix("Token");

CallerGroupServicesApi apiInstance = new CallerGroupServicesApi();
String referenceId = "referenceId_example"; // String | 
String serviceCode = "serviceCode_example"; // String | 
Long msisdn = 789L; // Long | 
String name = "name_example"; // String | 
Boolean greetingEnabled = true; // Boolean | 
Long greetingId = 789L; // Long | 1 = random. When greetingEnabled = true, greetingId must be give.
Long collectionId = 789L; // Long | 
Long playlistId = 789L; // Long | 
Long keymapId = 789L; // Long | 
Long scheduleId = 789L; // Long | 
String callerListIds = "callerListIds_example"; // String | 
String callerListMsisdns = "callerListMsisdns_example"; // String | 
try {
    ApiResponseBoolean result = apiInstance.insertByService(referenceId, serviceCode, msisdn, name, greetingEnabled, greetingId, collectionId, playlistId, keymapId, scheduleId, callerListIds, callerListMsisdns);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling CallerGroupServicesApi#insertByService");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **serviceCode** | **String**|  |
 **msisdn** | **Long**|  |
 **name** | **String**|  | [optional]
 **greetingEnabled** | **Boolean**|  | [optional]
 **greetingId** | **Long**| 1 &#x3D; random. When greetingEnabled &#x3D; true, greetingId must be give. | [optional]
 **collectionId** | **Long**|  | [optional]
 **playlistId** | **Long**|  | [optional]
 **keymapId** | **Long**|  | [optional]
 **scheduleId** | **Long**|  | [optional]
 **callerListIds** | **String**|  | [optional]
 **callerListMsisdns** | **String**|  | [optional]

### Return type

[**ApiResponseBoolean**](ApiResponseBoolean.md)

### Authorization

[bearerToken](../README.md#bearerToken)

### HTTP request headers

 - **Content-Type**: application/x-www-form-urlencoded
 - **Accept**: application/json

<a name="insertByServiceForCS"></a>
# **insertByServiceForCS**
> ApiResponseBoolean insertByServiceForCS(referenceId, serviceCode, msisdn, overwrite, name, greetingEnabled, greetingId, collectionId, playlistId, keymapId, scheduleId, callerListIds, callerListMsisdns)

Create new caller group setting (For CS)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiClient;
//import com.unified.api_client.invoker.ApiException;
//import com.unified.api_client.invoker.Configuration;
//import com.unified.api_client.invoker.auth.*;
//import com.unified.music.api_client.CallerGroupServicesApi;

ApiClient defaultClient = Configuration.getDefaultApiClient();

// Configure API key authorization: bearerToken
ApiKeyAuth bearerToken = (ApiKeyAuth) defaultClient.getAuthentication("bearerToken");
bearerToken.setApiKey("YOUR API KEY");
// Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
//bearerToken.setApiKeyPrefix("Token");

CallerGroupServicesApi apiInstance = new CallerGroupServicesApi();
String referenceId = "referenceId_example"; // String | 
String serviceCode = "serviceCode_example"; // String | 
Long msisdn = 789L; // Long | 
Boolean overwrite = true; // Boolean | 
String name = "name_example"; // String | 
Boolean greetingEnabled = true; // Boolean | 
Long greetingId = 789L; // Long | 1 = random. When greetingEnabled = true, greetingId must be give.
Long collectionId = 789L; // Long | 
Long playlistId = 789L; // Long | 
Long keymapId = 789L; // Long | 
Long scheduleId = 789L; // Long | 
String callerListIds = "callerListIds_example"; // String | 
String callerListMsisdns = "callerListMsisdns_example"; // String | 
try {
    ApiResponseBoolean result = apiInstance.insertByServiceForCS(referenceId, serviceCode, msisdn, overwrite, name, greetingEnabled, greetingId, collectionId, playlistId, keymapId, scheduleId, callerListIds, callerListMsisdns);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling CallerGroupServicesApi#insertByServiceForCS");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **serviceCode** | **String**|  |
 **msisdn** | **Long**|  |
 **overwrite** | **Boolean**|  | [default to true]
 **name** | **String**|  | [optional]
 **greetingEnabled** | **Boolean**|  | [optional]
 **greetingId** | **Long**| 1 &#x3D; random. When greetingEnabled &#x3D; true, greetingId must be give. | [optional]
 **collectionId** | **Long**|  | [optional]
 **playlistId** | **Long**|  | [optional]
 **keymapId** | **Long**|  | [optional]
 **scheduleId** | **Long**|  | [optional]
 **callerListIds** | **String**|  | [optional]
 **callerListMsisdns** | **String**|  | [optional]

### Return type

[**ApiResponseBoolean**](ApiResponseBoolean.md)

### Authorization

[bearerToken](../README.md#bearerToken)

### HTTP request headers

 - **Content-Type**: application/x-www-form-urlencoded
 - **Accept**: application/json

<a name="updateByService"></a>
# **updateByService**
> ApiResponseBoolean updateByService(referenceId, serviceCode, msisdn, callerGroupId, name, greetingEnabled, greetingId, collectionId, playlistId, keymapId, scheduleId, callerListIds, callerListMsisdns)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiClient;
//import com.unified.api_client.invoker.ApiException;
//import com.unified.api_client.invoker.Configuration;
//import com.unified.api_client.invoker.auth.*;
//import com.unified.music.api_client.CallerGroupServicesApi;

ApiClient defaultClient = Configuration.getDefaultApiClient();

// Configure API key authorization: bearerToken
ApiKeyAuth bearerToken = (ApiKeyAuth) defaultClient.getAuthentication("bearerToken");
bearerToken.setApiKey("YOUR API KEY");
// Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
//bearerToken.setApiKeyPrefix("Token");

CallerGroupServicesApi apiInstance = new CallerGroupServicesApi();
String referenceId = "referenceId_example"; // String | 
String serviceCode = "serviceCode_example"; // String | 
Long msisdn = 789L; // Long | 
Long callerGroupId = 789L; // Long | 
String name = "name_example"; // String | 
Boolean greetingEnabled = true; // Boolean | 
Long greetingId = 789L; // Long | 1 = random. When greetingEnabled = true, greetingId must be give.
Long collectionId = 789L; // Long | 
Long playlistId = 789L; // Long | 
Long keymapId = 789L; // Long | 
Long scheduleId = 789L; // Long | 
String callerListIds = "callerListIds_example"; // String | 
String callerListMsisdns = "callerListMsisdns_example"; // String | 
try {
    ApiResponseBoolean result = apiInstance.updateByService(referenceId, serviceCode, msisdn, callerGroupId, name, greetingEnabled, greetingId, collectionId, playlistId, keymapId, scheduleId, callerListIds, callerListMsisdns);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling CallerGroupServicesApi#updateByService");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **serviceCode** | **String**|  |
 **msisdn** | **Long**|  |
 **callerGroupId** | **Long**|  |
 **name** | **String**|  | [optional]
 **greetingEnabled** | **Boolean**|  | [optional]
 **greetingId** | **Long**| 1 &#x3D; random. When greetingEnabled &#x3D; true, greetingId must be give. | [optional]
 **collectionId** | **Long**|  | [optional]
 **playlistId** | **Long**|  | [optional]
 **keymapId** | **Long**|  | [optional]
 **scheduleId** | **Long**|  | [optional]
 **callerListIds** | **String**|  | [optional]
 **callerListMsisdns** | **String**|  | [optional]

### Return type

[**ApiResponseBoolean**](ApiResponseBoolean.md)

### Authorization

[bearerToken](../README.md#bearerToken)

### HTTP request headers

 - **Content-Type**: application/x-www-form-urlencoded
 - **Accept**: application/json

<a name="updateByServiceForCS"></a>
# **updateByServiceForCS**
> ApiResponseBoolean updateByServiceForCS(referenceId, serviceCode, msisdn, callerGroupId, overwrite, name, greetingEnabled, greetingId, collectionId, playlistId, keymapId, scheduleId, callerListIds, callerListMsisdns)

Update caller group settings (For CS)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiClient;
//import com.unified.api_client.invoker.ApiException;
//import com.unified.api_client.invoker.Configuration;
//import com.unified.api_client.invoker.auth.*;
//import com.unified.music.api_client.CallerGroupServicesApi;

ApiClient defaultClient = Configuration.getDefaultApiClient();

// Configure API key authorization: bearerToken
ApiKeyAuth bearerToken = (ApiKeyAuth) defaultClient.getAuthentication("bearerToken");
bearerToken.setApiKey("YOUR API KEY");
// Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
//bearerToken.setApiKeyPrefix("Token");

CallerGroupServicesApi apiInstance = new CallerGroupServicesApi();
String referenceId = "referenceId_example"; // String | 
String serviceCode = "serviceCode_example"; // String | 
Long msisdn = 789L; // Long | 
Long callerGroupId = 789L; // Long | 
Boolean overwrite = true; // Boolean | 
String name = "name_example"; // String | 
Boolean greetingEnabled = true; // Boolean | 
Long greetingId = 789L; // Long | 1 = random. When greetingEnabled = true, greetingId must be give.
Long collectionId = 789L; // Long | 
Long playlistId = 789L; // Long | 
Long keymapId = 789L; // Long | 
Long scheduleId = 789L; // Long | 
String callerListIds = "callerListIds_example"; // String | 
String callerListMsisdns = "callerListMsisdns_example"; // String | 
try {
    ApiResponseBoolean result = apiInstance.updateByServiceForCS(referenceId, serviceCode, msisdn, callerGroupId, overwrite, name, greetingEnabled, greetingId, collectionId, playlistId, keymapId, scheduleId, callerListIds, callerListMsisdns);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling CallerGroupServicesApi#updateByServiceForCS");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **serviceCode** | **String**|  |
 **msisdn** | **Long**|  |
 **callerGroupId** | **Long**|  |
 **overwrite** | **Boolean**|  | [default to true]
 **name** | **String**|  | [optional]
 **greetingEnabled** | **Boolean**|  | [optional]
 **greetingId** | **Long**| 1 &#x3D; random. When greetingEnabled &#x3D; true, greetingId must be give. | [optional]
 **collectionId** | **Long**|  | [optional]
 **playlistId** | **Long**|  | [optional]
 **keymapId** | **Long**|  | [optional]
 **scheduleId** | **Long**|  | [optional]
 **callerListIds** | **String**|  | [optional]
 **callerListMsisdns** | **String**|  | [optional]

### Return type

[**ApiResponseBoolean**](ApiResponseBoolean.md)

### Authorization

[bearerToken](../README.md#bearerToken)

### HTTP request headers

 - **Content-Type**: application/x-www-form-urlencoded
 - **Accept**: application/json

<a name="validateInsertByService"></a>
# **validateInsertByService**
> ApiResponseBoolean validateInsertByService(referenceId, serviceCode, msisdn, name, greetingEnabled, greetingId, collectionId, playlistId, keymapId, scheduleId, callerListIds, callerListMsisdns)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiClient;
//import com.unified.api_client.invoker.ApiException;
//import com.unified.api_client.invoker.Configuration;
//import com.unified.api_client.invoker.auth.*;
//import com.unified.music.api_client.CallerGroupServicesApi;

ApiClient defaultClient = Configuration.getDefaultApiClient();

// Configure API key authorization: bearerToken
ApiKeyAuth bearerToken = (ApiKeyAuth) defaultClient.getAuthentication("bearerToken");
bearerToken.setApiKey("YOUR API KEY");
// Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
//bearerToken.setApiKeyPrefix("Token");

CallerGroupServicesApi apiInstance = new CallerGroupServicesApi();
String referenceId = "referenceId_example"; // String | 
String serviceCode = "serviceCode_example"; // String | 
Long msisdn = 789L; // Long | 
String name = "name_example"; // String | 
Boolean greetingEnabled = true; // Boolean | 
Long greetingId = 789L; // Long | 1 = random. When greetingEnabled = true, greetingId must be give.
Long collectionId = 789L; // Long | 
Long playlistId = 789L; // Long | 
Long keymapId = 789L; // Long | 
Long scheduleId = 789L; // Long | 
String callerListIds = "callerListIds_example"; // String | 
String callerListMsisdns = "callerListMsisdns_example"; // String | 
try {
    ApiResponseBoolean result = apiInstance.validateInsertByService(referenceId, serviceCode, msisdn, name, greetingEnabled, greetingId, collectionId, playlistId, keymapId, scheduleId, callerListIds, callerListMsisdns);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling CallerGroupServicesApi#validateInsertByService");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **serviceCode** | **String**|  |
 **msisdn** | **Long**|  |
 **name** | **String**|  | [optional]
 **greetingEnabled** | **Boolean**|  | [optional]
 **greetingId** | **Long**| 1 &#x3D; random. When greetingEnabled &#x3D; true, greetingId must be give. | [optional]
 **collectionId** | **Long**|  | [optional]
 **playlistId** | **Long**|  | [optional]
 **keymapId** | **Long**|  | [optional]
 **scheduleId** | **Long**|  | [optional]
 **callerListIds** | **String**|  | [optional]
 **callerListMsisdns** | **String**|  | [optional]

### Return type

[**ApiResponseBoolean**](ApiResponseBoolean.md)

### Authorization

[bearerToken](../README.md#bearerToken)

### HTTP request headers

 - **Content-Type**: application/x-www-form-urlencoded
 - **Accept**: application/json

<a name="validateUpdateByService"></a>
# **validateUpdateByService**
> ApiResponseBoolean validateUpdateByService(referenceId, serviceCode, msisdn, callerGroupId, name, greetingEnabled, greetingId, collectionId, playlistId, keymapId, scheduleId, callerListIds, callerListMsisdns)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiClient;
//import com.unified.api_client.invoker.ApiException;
//import com.unified.api_client.invoker.Configuration;
//import com.unified.api_client.invoker.auth.*;
//import com.unified.music.api_client.CallerGroupServicesApi;

ApiClient defaultClient = Configuration.getDefaultApiClient();

// Configure API key authorization: bearerToken
ApiKeyAuth bearerToken = (ApiKeyAuth) defaultClient.getAuthentication("bearerToken");
bearerToken.setApiKey("YOUR API KEY");
// Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
//bearerToken.setApiKeyPrefix("Token");

CallerGroupServicesApi apiInstance = new CallerGroupServicesApi();
String referenceId = "referenceId_example"; // String | 
String serviceCode = "serviceCode_example"; // String | 
Long msisdn = 789L; // Long | 
Long callerGroupId = 789L; // Long | 
String name = "name_example"; // String | 
Boolean greetingEnabled = true; // Boolean | 
Long greetingId = 789L; // Long | 1 = random. When greetingEnabled = true, greetingId must be give.
Long collectionId = 789L; // Long | 
Long playlistId = 789L; // Long | 
Long keymapId = 789L; // Long | 
Long scheduleId = 789L; // Long | 
String callerListIds = "callerListIds_example"; // String | 
String callerListMsisdns = "callerListMsisdns_example"; // String | 
try {
    ApiResponseBoolean result = apiInstance.validateUpdateByService(referenceId, serviceCode, msisdn, callerGroupId, name, greetingEnabled, greetingId, collectionId, playlistId, keymapId, scheduleId, callerListIds, callerListMsisdns);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling CallerGroupServicesApi#validateUpdateByService");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **serviceCode** | **String**|  |
 **msisdn** | **Long**|  |
 **callerGroupId** | **Long**|  |
 **name** | **String**|  | [optional]
 **greetingEnabled** | **Boolean**|  | [optional]
 **greetingId** | **Long**| 1 &#x3D; random. When greetingEnabled &#x3D; true, greetingId must be give. | [optional]
 **collectionId** | **Long**|  | [optional]
 **playlistId** | **Long**|  | [optional]
 **keymapId** | **Long**|  | [optional]
 **scheduleId** | **Long**|  | [optional]
 **callerListIds** | **String**|  | [optional]
 **callerListMsisdns** | **String**|  | [optional]

### Return type

[**ApiResponseBoolean**](ApiResponseBoolean.md)

### Authorization

[bearerToken](../README.md#bearerToken)

### HTTP request headers

 - **Content-Type**: application/x-www-form-urlencoded
 - **Accept**: application/json

