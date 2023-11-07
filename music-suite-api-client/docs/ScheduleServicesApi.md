# ScheduleServicesApi

All URIs are relative to *http://localhost/music-suite*

Method | HTTP request | Description
------------- | ------------- | -------------
[**deleteByService**](ScheduleServicesApi.md#deleteByService) | **DELETE** /service/{serviceCode}/profile/{msisdn}/schedule/{scheduleId} | Delete schedule setting
[**disableByService**](ScheduleServicesApi.md#disableByService) | **PUT** /service/{serviceCode}/profile/{msisdn}/schedule/{scheduleId}/disable | Disabled schedule setting
[**enableByService**](ScheduleServicesApi.md#enableByService) | **PUT** /service/{serviceCode}/profile/{msisdn}/schedule/{scheduleId}/enable | Enabled schedule setting
[**getByServiceAll**](ScheduleServicesApi.md#getByServiceAll) | **GET** /service/{serviceCode}/profile/{msisdn}/schedule/all | List all schedule setting of the given service
[**getByServiceAndId**](ScheduleServicesApi.md#getByServiceAndId) | **GET** /service/{serviceCode}/profile/{msisdn}/schedule/{scheduleId} | Query schedule setting of the given service and scheduleId
[**insertByService**](ScheduleServicesApi.md#insertByService) | **POST** /service/{serviceCode}/profile/{msisdn}/schedule | Create new schedule setting
[**updateByService**](ScheduleServicesApi.md#updateByService) | **PUT** /service/{serviceCode}/profile/{msisdn}/schedule/{scheduleId} | Update existing schedule setting
[**validateInsertByService**](ScheduleServicesApi.md#validateInsertByService) | **POST** /service/{serviceCode}/profile/{msisdn}/schedule/validate | 
[**validateUpdateByService**](ScheduleServicesApi.md#validateUpdateByService) | **PUT** /service/{serviceCode}/profile/{msisdn}/schedule/{scheduleId}/validate | 


<a name="deleteByService"></a>
# **deleteByService**
> ApiResponseBoolean deleteByService(referenceId, serviceCode, msisdn, scheduleId)

Delete schedule setting



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiClient;
//import com.unified.api_client.invoker.ApiException;
//import com.unified.api_client.invoker.Configuration;
//import com.unified.api_client.invoker.auth.*;
//import com.unified.music.api_client.ScheduleServicesApi;

ApiClient defaultClient = Configuration.getDefaultApiClient();

// Configure API key authorization: bearerToken
ApiKeyAuth bearerToken = (ApiKeyAuth) defaultClient.getAuthentication("bearerToken");
bearerToken.setApiKey("YOUR API KEY");
// Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
//bearerToken.setApiKeyPrefix("Token");

ScheduleServicesApi apiInstance = new ScheduleServicesApi();
String referenceId = "referenceId_example"; // String | 
String serviceCode = "serviceCode_example"; // String | 
Long msisdn = 789L; // Long | 
Long scheduleId = 789L; // Long | 
try {
    ApiResponseBoolean result = apiInstance.deleteByService(referenceId, serviceCode, msisdn, scheduleId);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling ScheduleServicesApi#deleteByService");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **serviceCode** | **String**|  |
 **msisdn** | **Long**|  |
 **scheduleId** | **Long**|  |

### Return type

[**ApiResponseBoolean**](ApiResponseBoolean.md)

### Authorization

[bearerToken](../README.md#bearerToken)

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a name="disableByService"></a>
# **disableByService**
> ApiResponseBoolean disableByService(referenceId, serviceCode, msisdn, scheduleId)

Disabled schedule setting



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiClient;
//import com.unified.api_client.invoker.ApiException;
//import com.unified.api_client.invoker.Configuration;
//import com.unified.api_client.invoker.auth.*;
//import com.unified.music.api_client.ScheduleServicesApi;

ApiClient defaultClient = Configuration.getDefaultApiClient();

// Configure API key authorization: bearerToken
ApiKeyAuth bearerToken = (ApiKeyAuth) defaultClient.getAuthentication("bearerToken");
bearerToken.setApiKey("YOUR API KEY");
// Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
//bearerToken.setApiKeyPrefix("Token");

ScheduleServicesApi apiInstance = new ScheduleServicesApi();
String referenceId = "referenceId_example"; // String | 
String serviceCode = "serviceCode_example"; // String | 
Long msisdn = 789L; // Long | 
Long scheduleId = 789L; // Long | 
try {
    ApiResponseBoolean result = apiInstance.disableByService(referenceId, serviceCode, msisdn, scheduleId);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling ScheduleServicesApi#disableByService");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **serviceCode** | **String**|  |
 **msisdn** | **Long**|  |
 **scheduleId** | **Long**|  |

### Return type

[**ApiResponseBoolean**](ApiResponseBoolean.md)

### Authorization

[bearerToken](../README.md#bearerToken)

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a name="enableByService"></a>
# **enableByService**
> ApiResponseBoolean enableByService(referenceId, serviceCode, msisdn, scheduleId)

Enabled schedule setting



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiClient;
//import com.unified.api_client.invoker.ApiException;
//import com.unified.api_client.invoker.Configuration;
//import com.unified.api_client.invoker.auth.*;
//import com.unified.music.api_client.ScheduleServicesApi;

ApiClient defaultClient = Configuration.getDefaultApiClient();

// Configure API key authorization: bearerToken
ApiKeyAuth bearerToken = (ApiKeyAuth) defaultClient.getAuthentication("bearerToken");
bearerToken.setApiKey("YOUR API KEY");
// Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
//bearerToken.setApiKeyPrefix("Token");

ScheduleServicesApi apiInstance = new ScheduleServicesApi();
String referenceId = "referenceId_example"; // String | 
String serviceCode = "serviceCode_example"; // String | 
Long msisdn = 789L; // Long | 
Long scheduleId = 789L; // Long | 
try {
    ApiResponseBoolean result = apiInstance.enableByService(referenceId, serviceCode, msisdn, scheduleId);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling ScheduleServicesApi#enableByService");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **serviceCode** | **String**|  |
 **msisdn** | **Long**|  |
 **scheduleId** | **Long**|  |

### Return type

[**ApiResponseBoolean**](ApiResponseBoolean.md)

### Authorization

[bearerToken](../README.md#bearerToken)

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a name="getByServiceAll"></a>
# **getByServiceAll**
> ApiResponseListSchedule getByServiceAll(referenceId, serviceCode, msisdn)

List all schedule setting of the given service



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiClient;
//import com.unified.api_client.invoker.ApiException;
//import com.unified.api_client.invoker.Configuration;
//import com.unified.api_client.invoker.auth.*;
//import com.unified.music.api_client.ScheduleServicesApi;

ApiClient defaultClient = Configuration.getDefaultApiClient();

// Configure API key authorization: bearerToken
ApiKeyAuth bearerToken = (ApiKeyAuth) defaultClient.getAuthentication("bearerToken");
bearerToken.setApiKey("YOUR API KEY");
// Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
//bearerToken.setApiKeyPrefix("Token");

ScheduleServicesApi apiInstance = new ScheduleServicesApi();
String referenceId = "referenceId_example"; // String | 
String serviceCode = "serviceCode_example"; // String | 
Long msisdn = 789L; // Long | 
try {
    ApiResponseListSchedule result = apiInstance.getByServiceAll(referenceId, serviceCode, msisdn);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling ScheduleServicesApi#getByServiceAll");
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

[**ApiResponseListSchedule**](ApiResponseListSchedule.md)

### Authorization

[bearerToken](../README.md#bearerToken)

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a name="getByServiceAndId"></a>
# **getByServiceAndId**
> ApiResponseSchedule getByServiceAndId(referenceId, serviceCode, msisdn, scheduleId)

Query schedule setting of the given service and scheduleId



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiClient;
//import com.unified.api_client.invoker.ApiException;
//import com.unified.api_client.invoker.Configuration;
//import com.unified.api_client.invoker.auth.*;
//import com.unified.music.api_client.ScheduleServicesApi;

ApiClient defaultClient = Configuration.getDefaultApiClient();

// Configure API key authorization: bearerToken
ApiKeyAuth bearerToken = (ApiKeyAuth) defaultClient.getAuthentication("bearerToken");
bearerToken.setApiKey("YOUR API KEY");
// Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
//bearerToken.setApiKeyPrefix("Token");

ScheduleServicesApi apiInstance = new ScheduleServicesApi();
String referenceId = "referenceId_example"; // String | 
String serviceCode = "serviceCode_example"; // String | 
Long msisdn = 789L; // Long | 
Long scheduleId = 789L; // Long | 
try {
    ApiResponseSchedule result = apiInstance.getByServiceAndId(referenceId, serviceCode, msisdn, scheduleId);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling ScheduleServicesApi#getByServiceAndId");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **serviceCode** | **String**|  |
 **msisdn** | **Long**|  |
 **scheduleId** | **Long**|  |

### Return type

[**ApiResponseSchedule**](ApiResponseSchedule.md)

### Authorization

[bearerToken](../README.md#bearerToken)

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a name="insertByService"></a>
# **insertByService**
> ApiResponseBoolean insertByService(referenceId, serviceCode, msisdn, startSchedule, endSchedule, name, startTime, stopTime, greetingEnabled, greetingId, collectionId, playlistId, keymapId)

Create new schedule setting



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiClient;
//import com.unified.api_client.invoker.ApiException;
//import com.unified.api_client.invoker.Configuration;
//import com.unified.api_client.invoker.auth.*;
//import com.unified.music.api_client.ScheduleServicesApi;

ApiClient defaultClient = Configuration.getDefaultApiClient();

// Configure API key authorization: bearerToken
ApiKeyAuth bearerToken = (ApiKeyAuth) defaultClient.getAuthentication("bearerToken");
bearerToken.setApiKey("YOUR API KEY");
// Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
//bearerToken.setApiKeyPrefix("Token");

ScheduleServicesApi apiInstance = new ScheduleServicesApi();
String referenceId = "referenceId_example"; // String | 
String serviceCode = "serviceCode_example"; // String | 
Long msisdn = 789L; // Long | 
String startSchedule = "startSchedule_example"; // String | format: yyyy-MM-dd
String endSchedule = "endSchedule_example"; // String | format: yyyy-MM-dd
String name = "name_example"; // String | 
String startTime = "00:00:00"; // String | format: HH:mm:ss, default: 00:00:00
String stopTime = "23:59:59"; // String | format: HH:mm:ss, default: 23:59:59
Boolean greetingEnabled = false; // Boolean | 
Long greetingId = 789L; // Long | 1 = random. When greetingEnabled = true, greetingId must be give.
Long collectionId = 789L; // Long | Collection ID of downloaded song to be set on the schedule
Long playlistId = 789L; // Long | 
Long keymapId = 789L; // Long | 
try {
    ApiResponseBoolean result = apiInstance.insertByService(referenceId, serviceCode, msisdn, startSchedule, endSchedule, name, startTime, stopTime, greetingEnabled, greetingId, collectionId, playlistId, keymapId);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling ScheduleServicesApi#insertByService");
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
 **startTime** | **String**| format: HH:mm:ss, default: 00:00:00 | [optional] [default to 00:00:00]
 **stopTime** | **String**| format: HH:mm:ss, default: 23:59:59 | [optional] [default to 23:59:59]
 **greetingEnabled** | **Boolean**|  | [optional] [default to false]
 **greetingId** | **Long**| 1 &#x3D; random. When greetingEnabled &#x3D; true, greetingId must be give. | [optional]
 **collectionId** | **Long**| Collection ID of downloaded song to be set on the schedule | [optional]
 **playlistId** | **Long**|  | [optional]
 **keymapId** | **Long**|  | [optional]

### Return type

[**ApiResponseBoolean**](ApiResponseBoolean.md)

### Authorization

[bearerToken](../README.md#bearerToken)

### HTTP request headers

 - **Content-Type**: application/x-www-form-urlencoded
 - **Accept**: application/json

<a name="updateByService"></a>
# **updateByService**
> ApiResponseBoolean updateByService(referenceId, serviceCode, msisdn, scheduleId, startSchedule, endSchedule, name, startTime, stopTime, greetingEnabled, greetingId, collectionId, playlistId, keymapId)

Update existing schedule setting



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiClient;
//import com.unified.api_client.invoker.ApiException;
//import com.unified.api_client.invoker.Configuration;
//import com.unified.api_client.invoker.auth.*;
//import com.unified.music.api_client.ScheduleServicesApi;

ApiClient defaultClient = Configuration.getDefaultApiClient();

// Configure API key authorization: bearerToken
ApiKeyAuth bearerToken = (ApiKeyAuth) defaultClient.getAuthentication("bearerToken");
bearerToken.setApiKey("YOUR API KEY");
// Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
//bearerToken.setApiKeyPrefix("Token");

ScheduleServicesApi apiInstance = new ScheduleServicesApi();
String referenceId = "referenceId_example"; // String | 
String serviceCode = "serviceCode_example"; // String | 
Long msisdn = 789L; // Long | 
Long scheduleId = 789L; // Long | 
String startSchedule = "startSchedule_example"; // String | format: yyyy-MM-dd
String endSchedule = "endSchedule_example"; // String | format: yyyy-MM-dd
String name = "name_example"; // String | 
String startTime = "00:00:00"; // String | format: HH:mm:ss, default: 00:00:00
String stopTime = "23:59:59"; // String | format: HH:mm:ss, default: 23:59:59
Boolean greetingEnabled = false; // Boolean | 
Long greetingId = 789L; // Long | 1 = random. When greetingEnabled = true, greetingId must be give.
Long collectionId = 789L; // Long | Collection ID of downloaded song to be set on the schedule
Long playlistId = 789L; // Long | 
Long keymapId = 789L; // Long | 
try {
    ApiResponseBoolean result = apiInstance.updateByService(referenceId, serviceCode, msisdn, scheduleId, startSchedule, endSchedule, name, startTime, stopTime, greetingEnabled, greetingId, collectionId, playlistId, keymapId);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling ScheduleServicesApi#updateByService");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **serviceCode** | **String**|  |
 **msisdn** | **Long**|  |
 **scheduleId** | **Long**|  |
 **startSchedule** | **String**| format: yyyy-MM-dd |
 **endSchedule** | **String**| format: yyyy-MM-dd |
 **name** | **String**|  | [optional]
 **startTime** | **String**| format: HH:mm:ss, default: 00:00:00 | [optional] [default to 00:00:00]
 **stopTime** | **String**| format: HH:mm:ss, default: 23:59:59 | [optional] [default to 23:59:59]
 **greetingEnabled** | **Boolean**|  | [optional] [default to false]
 **greetingId** | **Long**| 1 &#x3D; random. When greetingEnabled &#x3D; true, greetingId must be give. | [optional]
 **collectionId** | **Long**| Collection ID of downloaded song to be set on the schedule | [optional]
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
> ApiResponseBoolean validateInsertByService(referenceId, serviceCode, msisdn, startSchedule, endSchedule, name, startTime, stopTime, greetingEnabled, greetingId, collectionId, playlistId, keymapId)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiClient;
//import com.unified.api_client.invoker.ApiException;
//import com.unified.api_client.invoker.Configuration;
//import com.unified.api_client.invoker.auth.*;
//import com.unified.music.api_client.ScheduleServicesApi;

ApiClient defaultClient = Configuration.getDefaultApiClient();

// Configure API key authorization: bearerToken
ApiKeyAuth bearerToken = (ApiKeyAuth) defaultClient.getAuthentication("bearerToken");
bearerToken.setApiKey("YOUR API KEY");
// Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
//bearerToken.setApiKeyPrefix("Token");

ScheduleServicesApi apiInstance = new ScheduleServicesApi();
String referenceId = "referenceId_example"; // String | 
String serviceCode = "serviceCode_example"; // String | 
Long msisdn = 789L; // Long | 
String startSchedule = "startSchedule_example"; // String | format: yyyy-MM-dd
String endSchedule = "endSchedule_example"; // String | format: yyyy-MM-dd
String name = "name_example"; // String | 
String startTime = "00:00:00"; // String | format: HH:mm:ss, default: 00:00:00
String stopTime = "23:59:59"; // String | format: HH:mm:ss, default: 23:59:59
Boolean greetingEnabled = false; // Boolean | 
Long greetingId = 789L; // Long | 1 = random. When greetingEnabled = true, greetingId must be give.
Long collectionId = 789L; // Long | Collection ID of downloaded song to be set on the schedule
Long playlistId = 789L; // Long | 
Long keymapId = 789L; // Long | 
try {
    ApiResponseBoolean result = apiInstance.validateInsertByService(referenceId, serviceCode, msisdn, startSchedule, endSchedule, name, startTime, stopTime, greetingEnabled, greetingId, collectionId, playlistId, keymapId);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling ScheduleServicesApi#validateInsertByService");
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
 **startTime** | **String**| format: HH:mm:ss, default: 00:00:00 | [optional] [default to 00:00:00]
 **stopTime** | **String**| format: HH:mm:ss, default: 23:59:59 | [optional] [default to 23:59:59]
 **greetingEnabled** | **Boolean**|  | [optional] [default to false]
 **greetingId** | **Long**| 1 &#x3D; random. When greetingEnabled &#x3D; true, greetingId must be give. | [optional]
 **collectionId** | **Long**| Collection ID of downloaded song to be set on the schedule | [optional]
 **playlistId** | **Long**|  | [optional]
 **keymapId** | **Long**|  | [optional]

### Return type

[**ApiResponseBoolean**](ApiResponseBoolean.md)

### Authorization

[bearerToken](../README.md#bearerToken)

### HTTP request headers

 - **Content-Type**: application/x-www-form-urlencoded
 - **Accept**: application/json

<a name="validateUpdateByService"></a>
# **validateUpdateByService**
> ApiResponseBoolean validateUpdateByService(referenceId, serviceCode, msisdn, scheduleId, startSchedule, endSchedule, name, startTime, stopTime, greetingEnabled, greetingId, collectionId, playlistId, keymapId)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiClient;
//import com.unified.api_client.invoker.ApiException;
//import com.unified.api_client.invoker.Configuration;
//import com.unified.api_client.invoker.auth.*;
//import com.unified.music.api_client.ScheduleServicesApi;

ApiClient defaultClient = Configuration.getDefaultApiClient();

// Configure API key authorization: bearerToken
ApiKeyAuth bearerToken = (ApiKeyAuth) defaultClient.getAuthentication("bearerToken");
bearerToken.setApiKey("YOUR API KEY");
// Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
//bearerToken.setApiKeyPrefix("Token");

ScheduleServicesApi apiInstance = new ScheduleServicesApi();
String referenceId = "referenceId_example"; // String | 
String serviceCode = "serviceCode_example"; // String | 
Long msisdn = 789L; // Long | 
Long scheduleId = 789L; // Long | 
String startSchedule = "startSchedule_example"; // String | format: yyyy-MM-dd
String endSchedule = "endSchedule_example"; // String | format: yyyy-MM-dd
String name = "name_example"; // String | 
String startTime = "00:00:00"; // String | format: HH:mm:ss, default: 00:00:00
String stopTime = "23:59:59"; // String | format: HH:mm:ss, default: 23:59:59
Boolean greetingEnabled = false; // Boolean | 
Long greetingId = 789L; // Long | 1 = random. When greetingEnabled = true, greetingId must be give.
Long collectionId = 789L; // Long | Collection ID of downloaded song to be set on the schedule
Long playlistId = 789L; // Long | 
Long keymapId = 789L; // Long | 
try {
    ApiResponseBoolean result = apiInstance.validateUpdateByService(referenceId, serviceCode, msisdn, scheduleId, startSchedule, endSchedule, name, startTime, stopTime, greetingEnabled, greetingId, collectionId, playlistId, keymapId);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling ScheduleServicesApi#validateUpdateByService");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **serviceCode** | **String**|  |
 **msisdn** | **Long**|  |
 **scheduleId** | **Long**|  |
 **startSchedule** | **String**| format: yyyy-MM-dd |
 **endSchedule** | **String**| format: yyyy-MM-dd |
 **name** | **String**|  | [optional]
 **startTime** | **String**| format: HH:mm:ss, default: 00:00:00 | [optional] [default to 00:00:00]
 **stopTime** | **String**| format: HH:mm:ss, default: 23:59:59 | [optional] [default to 23:59:59]
 **greetingEnabled** | **Boolean**|  | [optional] [default to false]
 **greetingId** | **Long**| 1 &#x3D; random. When greetingEnabled &#x3D; true, greetingId must be give. | [optional]
 **collectionId** | **Long**| Collection ID of downloaded song to be set on the schedule | [optional]
 **playlistId** | **Long**|  | [optional]
 **keymapId** | **Long**|  | [optional]

### Return type

[**ApiResponseBoolean**](ApiResponseBoolean.md)

### Authorization

[bearerToken](../README.md#bearerToken)

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

