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
[**insertByService**](CallerListServicesApi.md#insertByService) | **POST** /service/{serviceCode}/profile/{msisdn}/caller-list | Create new caller list setting
[**updateByService**](CallerListServicesApi.md#updateByService) | **PUT** /service/{serviceCode}/profile/{msisdn}/caller-list/{callerListId} | 
[**validateInsertByService**](CallerListServicesApi.md#validateInsertByService) | **POST** /service/{serviceCode}/profile/{msisdn}/caller-list/validate | 
[**validateUpdateByService**](CallerListServicesApi.md#validateUpdateByService) | **PUT** /service/{serviceCode}/profile/{msisdn}/caller-list/{callerListId}/validate | 


<a name="deleteByService"></a>
# **deleteByService**
> ApiResponseBoolean deleteByService(referenceId, serviceCode, msisdn, callerListId)

Delete caller list setting



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiException;
//import com.unified.music.api_client.CallerListServicesApi;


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

No authorization required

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
//import com.unified.api_client.invoker.ApiException;
//import com.unified.music.api_client.CallerListServicesApi;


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

No authorization required

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a name="disableByService"></a>
# **disableByService**
> ApiResponseBoolean disableByService(referenceId, serviceCode, msisdn, callerListId)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiException;
//import com.unified.music.api_client.CallerListServicesApi;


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

No authorization required

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a name="enableByService"></a>
# **enableByService**
> ApiResponseBoolean enableByService(referenceId, serviceCode, msisdn, callerListId)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiException;
//import com.unified.music.api_client.CallerListServicesApi;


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

No authorization required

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
//import com.unified.api_client.invoker.ApiException;
//import com.unified.music.api_client.CallerListServicesApi;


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

No authorization required

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a name="getByServiceAndId"></a>
# **getByServiceAndId**
> ApiResponseCallerList getByServiceAndId(referenceId, serviceCode, msisdn, callerListId)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiException;
//import com.unified.music.api_client.CallerListServicesApi;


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

No authorization required

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a name="insertByService"></a>
# **insertByService**
> ApiResponseBoolean insertByService(referenceId, serviceCode, msisdn, callerMsisdn, callerName, greetingEnabled, collectionId, playlistId, keymapId, scheduleId)

Create new caller list setting



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiException;
//import com.unified.music.api_client.CallerListServicesApi;


CallerListServicesApi apiInstance = new CallerListServicesApi();
String referenceId = "referenceId_example"; // String | 
String serviceCode = "serviceCode_example"; // String | 
Long msisdn = 789L; // Long | 
Long callerMsisdn = 789L; // Long | A-party MSISDN
String callerName = "callerName_example"; // String | 
Boolean greetingEnabled = true; // Boolean | 
Long collectionId = 789L; // Long | Collection ID of content to be set for caller, required when set individual content to caller
Long playlistId = 789L; // Long | 
Long keymapId = 789L; // Long | 
Long scheduleId = 789L; // Long | 
try {
    ApiResponseBoolean result = apiInstance.insertByService(referenceId, serviceCode, msisdn, callerMsisdn, callerName, greetingEnabled, collectionId, playlistId, keymapId, scheduleId);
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
 **collectionId** | **Long**| Collection ID of content to be set for caller, required when set individual content to caller | [optional]
 **playlistId** | **Long**|  | [optional]
 **keymapId** | **Long**|  | [optional]
 **scheduleId** | **Long**|  | [optional]

### Return type

[**ApiResponseBoolean**](ApiResponseBoolean.md)

### Authorization

No authorization required

### HTTP request headers

 - **Content-Type**: application/x-www-form-urlencoded
 - **Accept**: application/json

<a name="updateByService"></a>
# **updateByService**
> ApiResponseBoolean updateByService(referenceId, serviceCode, msisdn, callerListId, callerMsisdn, callerName, greetingEnabled, collectionId, playlistId, keymapId, scheduleId)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiException;
//import com.unified.music.api_client.CallerListServicesApi;


CallerListServicesApi apiInstance = new CallerListServicesApi();
String referenceId = "referenceId_example"; // String | 
String serviceCode = "serviceCode_example"; // String | 
Long msisdn = 789L; // Long | 
Long callerListId = 789L; // Long | 
Long callerMsisdn = 789L; // Long | A-party MSISDN
String callerName = "callerName_example"; // String | 
Boolean greetingEnabled = true; // Boolean | 
Long collectionId = 789L; // Long | Collection ID of content to be set for caller, required when set individual content to caller
Long playlistId = 789L; // Long | 
Long keymapId = 789L; // Long | 
Long scheduleId = 789L; // Long | 
try {
    ApiResponseBoolean result = apiInstance.updateByService(referenceId, serviceCode, msisdn, callerListId, callerMsisdn, callerName, greetingEnabled, collectionId, playlistId, keymapId, scheduleId);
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
 **collectionId** | **Long**| Collection ID of content to be set for caller, required when set individual content to caller | [optional]
 **playlistId** | **Long**|  | [optional]
 **keymapId** | **Long**|  | [optional]
 **scheduleId** | **Long**|  | [optional]

### Return type

[**ApiResponseBoolean**](ApiResponseBoolean.md)

### Authorization

No authorization required

### HTTP request headers

 - **Content-Type**: application/x-www-form-urlencoded
 - **Accept**: application/json

<a name="validateInsertByService"></a>
# **validateInsertByService**
> ApiResponseBoolean validateInsertByService(referenceId, serviceCode, msisdn, callerMsisdn, callerName, greetingEnabled, collectionId, playlistId, keymapId, scheduleId)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiException;
//import com.unified.music.api_client.CallerListServicesApi;


CallerListServicesApi apiInstance = new CallerListServicesApi();
String referenceId = "referenceId_example"; // String | 
String serviceCode = "serviceCode_example"; // String | 
Long msisdn = 789L; // Long | 
Long callerMsisdn = 789L; // Long | A-party MSISDN
String callerName = "callerName_example"; // String | 
Boolean greetingEnabled = true; // Boolean | 
Long collectionId = 789L; // Long | Collection ID of content to be set for caller, required when set individual content to caller
Long playlistId = 789L; // Long | 
Long keymapId = 789L; // Long | 
Long scheduleId = 789L; // Long | 
try {
    ApiResponseBoolean result = apiInstance.validateInsertByService(referenceId, serviceCode, msisdn, callerMsisdn, callerName, greetingEnabled, collectionId, playlistId, keymapId, scheduleId);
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
 **collectionId** | **Long**| Collection ID of content to be set for caller, required when set individual content to caller | [optional]
 **playlistId** | **Long**|  | [optional]
 **keymapId** | **Long**|  | [optional]
 **scheduleId** | **Long**|  | [optional]

### Return type

[**ApiResponseBoolean**](ApiResponseBoolean.md)

### Authorization

No authorization required

### HTTP request headers

 - **Content-Type**: application/x-www-form-urlencoded
 - **Accept**: application/json

<a name="validateUpdateByService"></a>
# **validateUpdateByService**
> ApiResponseBoolean validateUpdateByService(referenceId, serviceCode, msisdn, callerListId, callerMsisdn, callerName, greetingEnabled, collectionId, playlistId, keymapId, scheduleId)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiException;
//import com.unified.music.api_client.CallerListServicesApi;


CallerListServicesApi apiInstance = new CallerListServicesApi();
String referenceId = "referenceId_example"; // String | 
String serviceCode = "serviceCode_example"; // String | 
Long msisdn = 789L; // Long | 
Long callerListId = 789L; // Long | 
Long callerMsisdn = 789L; // Long | A-party MSISDN
String callerName = "callerName_example"; // String | 
Boolean greetingEnabled = true; // Boolean | 
Long collectionId = 789L; // Long | Collection ID of content to be set for caller, required when set individual content to caller
Long playlistId = 789L; // Long | 
Long keymapId = 789L; // Long | 
Long scheduleId = 789L; // Long | 
try {
    ApiResponseBoolean result = apiInstance.validateUpdateByService(referenceId, serviceCode, msisdn, callerListId, callerMsisdn, callerName, greetingEnabled, collectionId, playlistId, keymapId, scheduleId);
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
 **collectionId** | **Long**| Collection ID of content to be set for caller, required when set individual content to caller | [optional]
 **playlistId** | **Long**|  | [optional]
 **keymapId** | **Long**|  | [optional]
 **scheduleId** | **Long**|  | [optional]

### Return type

[**ApiResponseBoolean**](ApiResponseBoolean.md)

### Authorization

No authorization required

### HTTP request headers

 - **Content-Type**: application/x-www-form-urlencoded
 - **Accept**: application/json

