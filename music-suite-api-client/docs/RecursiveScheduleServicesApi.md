# RecursiveScheduleServicesApi

All URIs are relative to *http://localhost/music-suite*

Method | HTTP request | Description
------------- | ------------- | -------------
[**deleteByService**](RecursiveScheduleServicesApi.md#deleteByService) | **DELETE** /service/{serviceCode}/profile/{msisdn}/recursive-schedule/{recursiveScheduleId} | Delete the recursive schedule setting
[**deletePartByService**](RecursiveScheduleServicesApi.md#deletePartByService) | **DELETE** /service/{serviceCode}/profile/{msisdn}/recursive-schedule/{recursiveScheduleId}/part/{partId} | 
[**disableByService**](RecursiveScheduleServicesApi.md#disableByService) | **PUT** /service/{serviceCode}/profile/{msisdn}/recursive-schedule/{recursiveScheduleId}/disable | 
[**enableByService**](RecursiveScheduleServicesApi.md#enableByService) | **PUT** /service/{serviceCode}/profile/{msisdn}/recursive-schedule/{recursiveScheduleId}/enable | 
[**getByServiceAll**](RecursiveScheduleServicesApi.md#getByServiceAll) | **GET** /service/{serviceCode}/profile/{msisdn}/recursive-schedule/all | List all recursive schedule settings
[**getByServiceAndId**](RecursiveScheduleServicesApi.md#getByServiceAndId) | **GET** /service/{serviceCode}/profile/{msisdn}/recursive-schedule/{recursiveScheduleId} | 
[**insertByService**](RecursiveScheduleServicesApi.md#insertByService) | **POST** /service/{serviceCode}/profile/{msisdn}/recursive-schedule | Create new recursive schedule setting (start end date)
[**insertPartByService**](RecursiveScheduleServicesApi.md#insertPartByService) | **POST** /service/{serviceCode}/profile/{msisdn}/recursive-schedule/{recursiveScheduleId}/part | Create the recursive schedule (day-of-week setting)
[**updateByService**](RecursiveScheduleServicesApi.md#updateByService) | **PUT** /service/{serviceCode}/profile/{msisdn}/recursive-schedule/{recursiveScheduleId} | 
[**validateInsertByService**](RecursiveScheduleServicesApi.md#validateInsertByService) | **POST** /service/{serviceCode}/profile/{msisdn}/recursive-schedule/validate | 
[**validateInsertPartByService**](RecursiveScheduleServicesApi.md#validateInsertPartByService) | **POST** /service/{serviceCode}/profile/{msisdn}/recursive-schedule/{recursiveScheduleId}/part/validate | 
[**validateUpdateByService**](RecursiveScheduleServicesApi.md#validateUpdateByService) | **PUT** /service/{serviceCode}/profile/{msisdn}/recursive-schedule/{recursiveScheduleId}/validate | 


<a name="deleteByService"></a>
# **deleteByService**
> ApiResponseBoolean deleteByService(referenceId, serviceCode, msisdn, recursiveScheduleId)

Delete the recursive schedule setting



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiClient;
//import com.unified.api_client.invoker.ApiException;
//import com.unified.api_client.invoker.Configuration;
//import com.unified.api_client.invoker.auth.*;
//import com.unified.music.api_client.RecursiveScheduleServicesApi;

ApiClient defaultClient = Configuration.getDefaultApiClient();

// Configure API key authorization: bearerToken
ApiKeyAuth bearerToken = (ApiKeyAuth) defaultClient.getAuthentication("bearerToken");
bearerToken.setApiKey("YOUR API KEY");
// Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
//bearerToken.setApiKeyPrefix("Token");

RecursiveScheduleServicesApi apiInstance = new RecursiveScheduleServicesApi();
String referenceId = "referenceId_example"; // String | 
String serviceCode = "serviceCode_example"; // String | 
Long msisdn = 789L; // Long | 
Long recursiveScheduleId = 789L; // Long | 
try {
    ApiResponseBoolean result = apiInstance.deleteByService(referenceId, serviceCode, msisdn, recursiveScheduleId);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling RecursiveScheduleServicesApi#deleteByService");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **serviceCode** | **String**|  |
 **msisdn** | **Long**|  |
 **recursiveScheduleId** | **Long**|  |

### Return type

[**ApiResponseBoolean**](ApiResponseBoolean.md)

### Authorization

[bearerToken](../README.md#bearerToken)

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a name="deletePartByService"></a>
# **deletePartByService**
> ApiResponseBoolean deletePartByService(referenceId, serviceCode, msisdn, recursiveScheduleId, partId)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiClient;
//import com.unified.api_client.invoker.ApiException;
//import com.unified.api_client.invoker.Configuration;
//import com.unified.api_client.invoker.auth.*;
//import com.unified.music.api_client.RecursiveScheduleServicesApi;

ApiClient defaultClient = Configuration.getDefaultApiClient();

// Configure API key authorization: bearerToken
ApiKeyAuth bearerToken = (ApiKeyAuth) defaultClient.getAuthentication("bearerToken");
bearerToken.setApiKey("YOUR API KEY");
// Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
//bearerToken.setApiKeyPrefix("Token");

RecursiveScheduleServicesApi apiInstance = new RecursiveScheduleServicesApi();
String referenceId = "referenceId_example"; // String | 
String serviceCode = "serviceCode_example"; // String | 
Long msisdn = 789L; // Long | 
Long recursiveScheduleId = 789L; // Long | 
Long partId = 789L; // Long | 
try {
    ApiResponseBoolean result = apiInstance.deletePartByService(referenceId, serviceCode, msisdn, recursiveScheduleId, partId);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling RecursiveScheduleServicesApi#deletePartByService");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **serviceCode** | **String**|  |
 **msisdn** | **Long**|  |
 **recursiveScheduleId** | **Long**|  |
 **partId** | **Long**|  |

### Return type

[**ApiResponseBoolean**](ApiResponseBoolean.md)

### Authorization

[bearerToken](../README.md#bearerToken)

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a name="disableByService"></a>
# **disableByService**
> ApiResponseBoolean disableByService(referenceId, serviceCode, msisdn, recursiveScheduleId)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiClient;
//import com.unified.api_client.invoker.ApiException;
//import com.unified.api_client.invoker.Configuration;
//import com.unified.api_client.invoker.auth.*;
//import com.unified.music.api_client.RecursiveScheduleServicesApi;

ApiClient defaultClient = Configuration.getDefaultApiClient();

// Configure API key authorization: bearerToken
ApiKeyAuth bearerToken = (ApiKeyAuth) defaultClient.getAuthentication("bearerToken");
bearerToken.setApiKey("YOUR API KEY");
// Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
//bearerToken.setApiKeyPrefix("Token");

RecursiveScheduleServicesApi apiInstance = new RecursiveScheduleServicesApi();
String referenceId = "referenceId_example"; // String | 
String serviceCode = "serviceCode_example"; // String | 
Long msisdn = 789L; // Long | 
Long recursiveScheduleId = 789L; // Long | 
try {
    ApiResponseBoolean result = apiInstance.disableByService(referenceId, serviceCode, msisdn, recursiveScheduleId);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling RecursiveScheduleServicesApi#disableByService");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **serviceCode** | **String**|  |
 **msisdn** | **Long**|  |
 **recursiveScheduleId** | **Long**|  |

### Return type

[**ApiResponseBoolean**](ApiResponseBoolean.md)

### Authorization

[bearerToken](../README.md#bearerToken)

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a name="enableByService"></a>
# **enableByService**
> ApiResponseBoolean enableByService(referenceId, serviceCode, msisdn, recursiveScheduleId)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiClient;
//import com.unified.api_client.invoker.ApiException;
//import com.unified.api_client.invoker.Configuration;
//import com.unified.api_client.invoker.auth.*;
//import com.unified.music.api_client.RecursiveScheduleServicesApi;

ApiClient defaultClient = Configuration.getDefaultApiClient();

// Configure API key authorization: bearerToken
ApiKeyAuth bearerToken = (ApiKeyAuth) defaultClient.getAuthentication("bearerToken");
bearerToken.setApiKey("YOUR API KEY");
// Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
//bearerToken.setApiKeyPrefix("Token");

RecursiveScheduleServicesApi apiInstance = new RecursiveScheduleServicesApi();
String referenceId = "referenceId_example"; // String | 
String serviceCode = "serviceCode_example"; // String | 
Long msisdn = 789L; // Long | 
Long recursiveScheduleId = 789L; // Long | 
try {
    ApiResponseBoolean result = apiInstance.enableByService(referenceId, serviceCode, msisdn, recursiveScheduleId);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling RecursiveScheduleServicesApi#enableByService");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **serviceCode** | **String**|  |
 **msisdn** | **Long**|  |
 **recursiveScheduleId** | **Long**|  |

### Return type

[**ApiResponseBoolean**](ApiResponseBoolean.md)

### Authorization

[bearerToken](../README.md#bearerToken)

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a name="getByServiceAll"></a>
# **getByServiceAll**
> ApiResponseListRecursiveSchedule getByServiceAll(referenceId, serviceCode, msisdn)

List all recursive schedule settings



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiClient;
//import com.unified.api_client.invoker.ApiException;
//import com.unified.api_client.invoker.Configuration;
//import com.unified.api_client.invoker.auth.*;
//import com.unified.music.api_client.RecursiveScheduleServicesApi;

ApiClient defaultClient = Configuration.getDefaultApiClient();

// Configure API key authorization: bearerToken
ApiKeyAuth bearerToken = (ApiKeyAuth) defaultClient.getAuthentication("bearerToken");
bearerToken.setApiKey("YOUR API KEY");
// Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
//bearerToken.setApiKeyPrefix("Token");

RecursiveScheduleServicesApi apiInstance = new RecursiveScheduleServicesApi();
String referenceId = "referenceId_example"; // String | 
String serviceCode = "serviceCode_example"; // String | 
Long msisdn = 789L; // Long | 
try {
    ApiResponseListRecursiveSchedule result = apiInstance.getByServiceAll(referenceId, serviceCode, msisdn);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling RecursiveScheduleServicesApi#getByServiceAll");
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

[**ApiResponseListRecursiveSchedule**](ApiResponseListRecursiveSchedule.md)

### Authorization

[bearerToken](../README.md#bearerToken)

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a name="getByServiceAndId"></a>
# **getByServiceAndId**
> ApiResponseRecursiveSchedule getByServiceAndId(referenceId, serviceCode, msisdn, recursiveScheduleId)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiClient;
//import com.unified.api_client.invoker.ApiException;
//import com.unified.api_client.invoker.Configuration;
//import com.unified.api_client.invoker.auth.*;
//import com.unified.music.api_client.RecursiveScheduleServicesApi;

ApiClient defaultClient = Configuration.getDefaultApiClient();

// Configure API key authorization: bearerToken
ApiKeyAuth bearerToken = (ApiKeyAuth) defaultClient.getAuthentication("bearerToken");
bearerToken.setApiKey("YOUR API KEY");
// Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
//bearerToken.setApiKeyPrefix("Token");

RecursiveScheduleServicesApi apiInstance = new RecursiveScheduleServicesApi();
String referenceId = "referenceId_example"; // String | 
String serviceCode = "serviceCode_example"; // String | 
Long msisdn = 789L; // Long | 
Long recursiveScheduleId = 789L; // Long | 
try {
    ApiResponseRecursiveSchedule result = apiInstance.getByServiceAndId(referenceId, serviceCode, msisdn, recursiveScheduleId);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling RecursiveScheduleServicesApi#getByServiceAndId");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **serviceCode** | **String**|  |
 **msisdn** | **Long**|  |
 **recursiveScheduleId** | **Long**|  |

### Return type

[**ApiResponseRecursiveSchedule**](ApiResponseRecursiveSchedule.md)

### Authorization

[bearerToken](../README.md#bearerToken)

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a name="insertByService"></a>
# **insertByService**
> ApiResponseBoolean insertByService(referenceId, serviceCode, msisdn, startSchedule, endSchedule, name, greetingEnabled, greetingId, collectionId, playlistId, keymapId)

Create new recursive schedule setting (start end date)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiClient;
//import com.unified.api_client.invoker.ApiException;
//import com.unified.api_client.invoker.Configuration;
//import com.unified.api_client.invoker.auth.*;
//import com.unified.music.api_client.RecursiveScheduleServicesApi;

ApiClient defaultClient = Configuration.getDefaultApiClient();

// Configure API key authorization: bearerToken
ApiKeyAuth bearerToken = (ApiKeyAuth) defaultClient.getAuthentication("bearerToken");
bearerToken.setApiKey("YOUR API KEY");
// Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
//bearerToken.setApiKeyPrefix("Token");

RecursiveScheduleServicesApi apiInstance = new RecursiveScheduleServicesApi();
String referenceId = "referenceId_example"; // String | 
String serviceCode = "serviceCode_example"; // String | 
Long msisdn = 789L; // Long | 
String startSchedule = "startSchedule_example"; // String | format: yyyy-MM-dd
String endSchedule = "endSchedule_example"; // String | format: yyyy-MM-dd
String name = "name_example"; // String | 
Boolean greetingEnabled = true; // Boolean | 
Long greetingId = 789L; // Long | 1 = random. When greetingEnabled = true, greetingId must be give.
Long collectionId = 789L; // Long | 
Long playlistId = 789L; // Long | 
Long keymapId = 789L; // Long | 
try {
    ApiResponseBoolean result = apiInstance.insertByService(referenceId, serviceCode, msisdn, startSchedule, endSchedule, name, greetingEnabled, greetingId, collectionId, playlistId, keymapId);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling RecursiveScheduleServicesApi#insertByService");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **serviceCode** | **String**|  |
 **msisdn** | **Long**|  |
 **startSchedule** | **String**| format: yyyy-MM-dd |
 **endSchedule** | **String**| format: yyyy-MM-dd |
 **name** | **String**|  | [optional]
 **greetingEnabled** | **Boolean**|  | [optional]
 **greetingId** | **Long**| 1 &#x3D; random. When greetingEnabled &#x3D; true, greetingId must be give. | [optional]
 **collectionId** | **Long**|  | [optional]
 **playlistId** | **Long**|  | [optional]
 **keymapId** | **Long**|  | [optional]

### Return type

[**ApiResponseBoolean**](ApiResponseBoolean.md)

### Authorization

[bearerToken](../README.md#bearerToken)

### HTTP request headers

 - **Content-Type**: application/x-www-form-urlencoded
 - **Accept**: application/json

<a name="insertPartByService"></a>
# **insertPartByService**
> ApiResponseBoolean insertPartByService(referenceId, serviceCode, msisdn, recursiveScheduleId, dayOfWeek, startTime, endTime)

Create the recursive schedule (day-of-week setting)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiClient;
//import com.unified.api_client.invoker.ApiException;
//import com.unified.api_client.invoker.Configuration;
//import com.unified.api_client.invoker.auth.*;
//import com.unified.music.api_client.RecursiveScheduleServicesApi;

ApiClient defaultClient = Configuration.getDefaultApiClient();

// Configure API key authorization: bearerToken
ApiKeyAuth bearerToken = (ApiKeyAuth) defaultClient.getAuthentication("bearerToken");
bearerToken.setApiKey("YOUR API KEY");
// Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
//bearerToken.setApiKeyPrefix("Token");

RecursiveScheduleServicesApi apiInstance = new RecursiveScheduleServicesApi();
String referenceId = "referenceId_example"; // String | 
String serviceCode = "serviceCode_example"; // String | 
Long msisdn = 789L; // Long | 
Long recursiveScheduleId = 789L; // Long | 
Integer dayOfWeek = 56; // Integer | 1 - Monday, up to 7 - Sunday
String startTime = "00:00"; // String | Start time in format of hh:mm, ie. '20:30' for 8:30pm
String endTime = "23:59"; // String | End time in format of hh:mm, ie. '20:30' for 8:30pm
try {
    ApiResponseBoolean result = apiInstance.insertPartByService(referenceId, serviceCode, msisdn, recursiveScheduleId, dayOfWeek, startTime, endTime);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling RecursiveScheduleServicesApi#insertPartByService");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **serviceCode** | **String**|  |
 **msisdn** | **Long**|  |
 **recursiveScheduleId** | **Long**|  |
 **dayOfWeek** | **Integer**| 1 - Monday, up to 7 - Sunday |
 **startTime** | **String**| Start time in format of hh:mm, ie. &#39;20:30&#39; for 8:30pm | [optional] [default to 00:00]
 **endTime** | **String**| End time in format of hh:mm, ie. &#39;20:30&#39; for 8:30pm | [optional] [default to 23:59]

### Return type

[**ApiResponseBoolean**](ApiResponseBoolean.md)

### Authorization

[bearerToken](../README.md#bearerToken)

### HTTP request headers

 - **Content-Type**: application/x-www-form-urlencoded
 - **Accept**: application/json

<a name="updateByService"></a>
# **updateByService**
> ApiResponseBoolean updateByService(referenceId, serviceCode, msisdn, recursiveScheduleId, startSchedule, endSchedule, name, greetingEnabled, greetingId, collectionId, playlistId, keymapId)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiClient;
//import com.unified.api_client.invoker.ApiException;
//import com.unified.api_client.invoker.Configuration;
//import com.unified.api_client.invoker.auth.*;
//import com.unified.music.api_client.RecursiveScheduleServicesApi;

ApiClient defaultClient = Configuration.getDefaultApiClient();

// Configure API key authorization: bearerToken
ApiKeyAuth bearerToken = (ApiKeyAuth) defaultClient.getAuthentication("bearerToken");
bearerToken.setApiKey("YOUR API KEY");
// Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
//bearerToken.setApiKeyPrefix("Token");

RecursiveScheduleServicesApi apiInstance = new RecursiveScheduleServicesApi();
String referenceId = "referenceId_example"; // String | 
String serviceCode = "serviceCode_example"; // String | 
Long msisdn = 789L; // Long | 
Long recursiveScheduleId = 789L; // Long | 
String startSchedule = "startSchedule_example"; // String | format: yyyy-MM-dd
String endSchedule = "endSchedule_example"; // String | format: yyyy-MM-dd
String name = "name_example"; // String | 
Boolean greetingEnabled = true; // Boolean | 
Long greetingId = 789L; // Long | 1 = random. When greetingEnabled = true, greetingId must be give.
Long collectionId = 789L; // Long | 
Long playlistId = 789L; // Long | 
Long keymapId = 789L; // Long | 
try {
    ApiResponseBoolean result = apiInstance.updateByService(referenceId, serviceCode, msisdn, recursiveScheduleId, startSchedule, endSchedule, name, greetingEnabled, greetingId, collectionId, playlistId, keymapId);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling RecursiveScheduleServicesApi#updateByService");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **serviceCode** | **String**|  |
 **msisdn** | **Long**|  |
 **recursiveScheduleId** | **Long**|  |
 **startSchedule** | **String**| format: yyyy-MM-dd |
 **endSchedule** | **String**| format: yyyy-MM-dd |
 **name** | **String**|  | [optional]
 **greetingEnabled** | **Boolean**|  | [optional]
 **greetingId** | **Long**| 1 &#x3D; random. When greetingEnabled &#x3D; true, greetingId must be give. | [optional]
 **collectionId** | **Long**|  | [optional]
 **playlistId** | **Long**|  | [optional]
 **keymapId** | **Long**|  | [optional]

### Return type

[**ApiResponseBoolean**](ApiResponseBoolean.md)

### Authorization

[bearerToken](../README.md#bearerToken)

### HTTP request headers

 - **Content-Type**: application/x-www-form-urlencoded
 - **Accept**: application/json

<a name="validateInsertByService"></a>
# **validateInsertByService**
> ApiResponseBoolean validateInsertByService(referenceId, serviceCode, msisdn, startSchedule, endSchedule, name, greetingEnabled, greetingId, collectionId, playlistId, keymapId)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiClient;
//import com.unified.api_client.invoker.ApiException;
//import com.unified.api_client.invoker.Configuration;
//import com.unified.api_client.invoker.auth.*;
//import com.unified.music.api_client.RecursiveScheduleServicesApi;

ApiClient defaultClient = Configuration.getDefaultApiClient();

// Configure API key authorization: bearerToken
ApiKeyAuth bearerToken = (ApiKeyAuth) defaultClient.getAuthentication("bearerToken");
bearerToken.setApiKey("YOUR API KEY");
// Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
//bearerToken.setApiKeyPrefix("Token");

RecursiveScheduleServicesApi apiInstance = new RecursiveScheduleServicesApi();
String referenceId = "referenceId_example"; // String | 
String serviceCode = "serviceCode_example"; // String | 
Long msisdn = 789L; // Long | 
String startSchedule = "startSchedule_example"; // String | format: yyyy-MM-dd
String endSchedule = "endSchedule_example"; // String | format: yyyy-MM-dd
String name = "name_example"; // String | 
Boolean greetingEnabled = true; // Boolean | 
Long greetingId = 789L; // Long | 1 = random. When greetingEnabled = true, greetingId must be give.
Long collectionId = 789L; // Long | 
Long playlistId = 789L; // Long | 
Long keymapId = 789L; // Long | 
try {
    ApiResponseBoolean result = apiInstance.validateInsertByService(referenceId, serviceCode, msisdn, startSchedule, endSchedule, name, greetingEnabled, greetingId, collectionId, playlistId, keymapId);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling RecursiveScheduleServicesApi#validateInsertByService");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **serviceCode** | **String**|  |
 **msisdn** | **Long**|  |
 **startSchedule** | **String**| format: yyyy-MM-dd |
 **endSchedule** | **String**| format: yyyy-MM-dd |
 **name** | **String**|  | [optional]
 **greetingEnabled** | **Boolean**|  | [optional]
 **greetingId** | **Long**| 1 &#x3D; random. When greetingEnabled &#x3D; true, greetingId must be give. | [optional]
 **collectionId** | **Long**|  | [optional]
 **playlistId** | **Long**|  | [optional]
 **keymapId** | **Long**|  | [optional]

### Return type

[**ApiResponseBoolean**](ApiResponseBoolean.md)

### Authorization

[bearerToken](../README.md#bearerToken)

### HTTP request headers

 - **Content-Type**: application/x-www-form-urlencoded
 - **Accept**: application/json

<a name="validateInsertPartByService"></a>
# **validateInsertPartByService**
> ApiResponseBoolean validateInsertPartByService(referenceId, serviceCode, msisdn, recursiveScheduleId, dayOfWeek, startTime, endTime)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiClient;
//import com.unified.api_client.invoker.ApiException;
//import com.unified.api_client.invoker.Configuration;
//import com.unified.api_client.invoker.auth.*;
//import com.unified.music.api_client.RecursiveScheduleServicesApi;

ApiClient defaultClient = Configuration.getDefaultApiClient();

// Configure API key authorization: bearerToken
ApiKeyAuth bearerToken = (ApiKeyAuth) defaultClient.getAuthentication("bearerToken");
bearerToken.setApiKey("YOUR API KEY");
// Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
//bearerToken.setApiKeyPrefix("Token");

RecursiveScheduleServicesApi apiInstance = new RecursiveScheduleServicesApi();
String referenceId = "referenceId_example"; // String | 
String serviceCode = "serviceCode_example"; // String | 
Long msisdn = 789L; // Long | 
Long recursiveScheduleId = 789L; // Long | 
Integer dayOfWeek = 56; // Integer | 1 - Monday, up to 7 - Sunday
String startTime = "00:00"; // String | Start time in format of hh:mm, ie. '20:30' for 8:30pm
String endTime = "23:59"; // String | End time in format of hh:mm, ie. '20:30' for 8:30pm
try {
    ApiResponseBoolean result = apiInstance.validateInsertPartByService(referenceId, serviceCode, msisdn, recursiveScheduleId, dayOfWeek, startTime, endTime);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling RecursiveScheduleServicesApi#validateInsertPartByService");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **serviceCode** | **String**|  |
 **msisdn** | **Long**|  |
 **recursiveScheduleId** | **Long**|  |
 **dayOfWeek** | **Integer**| 1 - Monday, up to 7 - Sunday |
 **startTime** | **String**| Start time in format of hh:mm, ie. &#39;20:30&#39; for 8:30pm | [optional] [default to 00:00]
 **endTime** | **String**| End time in format of hh:mm, ie. &#39;20:30&#39; for 8:30pm | [optional] [default to 23:59]

### Return type

[**ApiResponseBoolean**](ApiResponseBoolean.md)

### Authorization

[bearerToken](../README.md#bearerToken)

### HTTP request headers

 - **Content-Type**: application/x-www-form-urlencoded
 - **Accept**: application/json

<a name="validateUpdateByService"></a>
# **validateUpdateByService**
> ApiResponseBoolean validateUpdateByService(referenceId, serviceCode, msisdn, recursiveScheduleId, startSchedule, endSchedule, name, greetingEnabled, greetingId, collectionId, playlistId, keymapId)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiClient;
//import com.unified.api_client.invoker.ApiException;
//import com.unified.api_client.invoker.Configuration;
//import com.unified.api_client.invoker.auth.*;
//import com.unified.music.api_client.RecursiveScheduleServicesApi;

ApiClient defaultClient = Configuration.getDefaultApiClient();

// Configure API key authorization: bearerToken
ApiKeyAuth bearerToken = (ApiKeyAuth) defaultClient.getAuthentication("bearerToken");
bearerToken.setApiKey("YOUR API KEY");
// Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
//bearerToken.setApiKeyPrefix("Token");

RecursiveScheduleServicesApi apiInstance = new RecursiveScheduleServicesApi();
String referenceId = "referenceId_example"; // String | 
String serviceCode = "serviceCode_example"; // String | 
Long msisdn = 789L; // Long | 
Long recursiveScheduleId = 789L; // Long | 
String startSchedule = "startSchedule_example"; // String | format: yyyy-MM-dd
String endSchedule = "endSchedule_example"; // String | format: yyyy-MM-dd
String name = "name_example"; // String | 
Boolean greetingEnabled = true; // Boolean | 
Long greetingId = 789L; // Long | 1 = random. When greetingEnabled = true, greetingId must be give.
Long collectionId = 789L; // Long | 
Long playlistId = 789L; // Long | 
Long keymapId = 789L; // Long | 
try {
    ApiResponseBoolean result = apiInstance.validateUpdateByService(referenceId, serviceCode, msisdn, recursiveScheduleId, startSchedule, endSchedule, name, greetingEnabled, greetingId, collectionId, playlistId, keymapId);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling RecursiveScheduleServicesApi#validateUpdateByService");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **serviceCode** | **String**|  |
 **msisdn** | **Long**|  |
 **recursiveScheduleId** | **Long**|  |
 **startSchedule** | **String**| format: yyyy-MM-dd |
 **endSchedule** | **String**| format: yyyy-MM-dd |
 **name** | **String**|  | [optional]
 **greetingEnabled** | **Boolean**|  | [optional]
 **greetingId** | **Long**| 1 &#x3D; random. When greetingEnabled &#x3D; true, greetingId must be give. | [optional]
 **collectionId** | **Long**|  | [optional]
 **playlistId** | **Long**|  | [optional]
 **keymapId** | **Long**|  | [optional]

### Return type

[**ApiResponseBoolean**](ApiResponseBoolean.md)

### Authorization

[bearerToken](../README.md#bearerToken)

### HTTP request headers

 - **Content-Type**: application/x-www-form-urlencoded
 - **Accept**: application/json

