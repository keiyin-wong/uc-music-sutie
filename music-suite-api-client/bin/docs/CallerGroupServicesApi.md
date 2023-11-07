# CallerGroupServicesApi

All URIs are relative to *http://localhost/music-suite*

Method | HTTP request | Description
------------- | ------------- | -------------
[**deleteByService**](CallerGroupServicesApi.md#deleteByService) | **DELETE** /service/{serviceCode}/profile/{msisdn}/caller-group/{callerGroupId} | 
[**disableByService**](CallerGroupServicesApi.md#disableByService) | **PUT** /service/{serviceCode}/profile/{msisdn}/caller-group/{callerGroupId}/disable | 
[**enableByService**](CallerGroupServicesApi.md#enableByService) | **PUT** /service/{serviceCode}/profile/{msisdn}/caller-group/{callerGroupId}/enable | 
[**getByServiceAll**](CallerGroupServicesApi.md#getByServiceAll) | **GET** /service/{serviceCode}/profile/{msisdn}/caller-group/all | 
[**getByServiceAndId**](CallerGroupServicesApi.md#getByServiceAndId) | **GET** /service/{serviceCode}/profile/{msisdn}/caller-group/{callerGroupId} | 
[**insertByService**](CallerGroupServicesApi.md#insertByService) | **POST** /service/{serviceCode}/profile/{msisdn}/caller-group | 
[**updateByService**](CallerGroupServicesApi.md#updateByService) | **PUT** /service/{serviceCode}/profile/{msisdn}/caller-group/{callerGroupId} | 
[**validateInsertByService**](CallerGroupServicesApi.md#validateInsertByService) | **POST** /service/{serviceCode}/profile/{msisdn}/caller-group/validate | 
[**validateUpdateByService**](CallerGroupServicesApi.md#validateUpdateByService) | **PUT** /service/{serviceCode}/profile/{msisdn}/caller-group/{callerGroupId}/validate | 


<a name="deleteByService"></a>
# **deleteByService**
> ApiResponseBoolean deleteByService(referenceId, serviceCode, msisdn, callerGroupId)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiException;
//import com.unified.music.api_client.CallerGroupServicesApi;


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

No authorization required

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a name="disableByService"></a>
# **disableByService**
> ApiResponseBoolean disableByService(referenceId, serviceCode, msisdn, callerGroupId)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiException;
//import com.unified.music.api_client.CallerGroupServicesApi;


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

No authorization required

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a name="enableByService"></a>
# **enableByService**
> ApiResponseBoolean enableByService(referenceId, serviceCode, msisdn, callerGroupId)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiException;
//import com.unified.music.api_client.CallerGroupServicesApi;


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

No authorization required

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a name="getByServiceAll"></a>
# **getByServiceAll**
> ApiResponseListCallerGroup getByServiceAll(referenceId, serviceCode, msisdn)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiException;
//import com.unified.music.api_client.CallerGroupServicesApi;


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

No authorization required

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a name="getByServiceAndId"></a>
# **getByServiceAndId**
> ApiResponseCallerGroup getByServiceAndId(referenceId, serviceCode, msisdn, callerGroupId)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiException;
//import com.unified.music.api_client.CallerGroupServicesApi;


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

No authorization required

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a name="insertByService"></a>
# **insertByService**
> ApiResponseBoolean insertByService(referenceId, serviceCode, msisdn, name, greetingEnabled, collectionId, playlistId, keymapId, scheduleId, callerListIds)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiException;
//import com.unified.music.api_client.CallerGroupServicesApi;


CallerGroupServicesApi apiInstance = new CallerGroupServicesApi();
String referenceId = "referenceId_example"; // String | 
String serviceCode = "serviceCode_example"; // String | 
Long msisdn = 789L; // Long | 
String name = "name_example"; // String | 
Boolean greetingEnabled = true; // Boolean | 
Long collectionId = 789L; // Long | 
Long playlistId = 789L; // Long | 
Long keymapId = 789L; // Long | 
Long scheduleId = 789L; // Long | 
String callerListIds = "callerListIds_example"; // String | 
try {
    ApiResponseBoolean result = apiInstance.insertByService(referenceId, serviceCode, msisdn, name, greetingEnabled, collectionId, playlistId, keymapId, scheduleId, callerListIds);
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
 **collectionId** | **Long**|  | [optional]
 **playlistId** | **Long**|  | [optional]
 **keymapId** | **Long**|  | [optional]
 **scheduleId** | **Long**|  | [optional]
 **callerListIds** | **String**|  | [optional]

### Return type

[**ApiResponseBoolean**](ApiResponseBoolean.md)

### Authorization

No authorization required

### HTTP request headers

 - **Content-Type**: application/x-www-form-urlencoded
 - **Accept**: application/json

<a name="updateByService"></a>
# **updateByService**
> ApiResponseBoolean updateByService(referenceId, serviceCode, msisdn, callerGroupId, name, greetingEnabled, collectionId, playlistId, keymapId, scheduleId, callerListIds)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiException;
//import com.unified.music.api_client.CallerGroupServicesApi;


CallerGroupServicesApi apiInstance = new CallerGroupServicesApi();
String referenceId = "referenceId_example"; // String | 
String serviceCode = "serviceCode_example"; // String | 
Long msisdn = 789L; // Long | 
Long callerGroupId = 789L; // Long | 
String name = "name_example"; // String | 
Boolean greetingEnabled = true; // Boolean | 
Long collectionId = 789L; // Long | 
Long playlistId = 789L; // Long | 
Long keymapId = 789L; // Long | 
Long scheduleId = 789L; // Long | 
String callerListIds = "callerListIds_example"; // String | 
try {
    ApiResponseBoolean result = apiInstance.updateByService(referenceId, serviceCode, msisdn, callerGroupId, name, greetingEnabled, collectionId, playlistId, keymapId, scheduleId, callerListIds);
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
 **collectionId** | **Long**|  | [optional]
 **playlistId** | **Long**|  | [optional]
 **keymapId** | **Long**|  | [optional]
 **scheduleId** | **Long**|  | [optional]
 **callerListIds** | **String**|  | [optional]

### Return type

[**ApiResponseBoolean**](ApiResponseBoolean.md)

### Authorization

No authorization required

### HTTP request headers

 - **Content-Type**: application/x-www-form-urlencoded
 - **Accept**: application/json

<a name="validateInsertByService"></a>
# **validateInsertByService**
> ApiResponseBoolean validateInsertByService(referenceId, serviceCode, msisdn, name, greetingEnabled, collectionId, playlistId, keymapId, scheduleId, callerListIds)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiException;
//import com.unified.music.api_client.CallerGroupServicesApi;


CallerGroupServicesApi apiInstance = new CallerGroupServicesApi();
String referenceId = "referenceId_example"; // String | 
String serviceCode = "serviceCode_example"; // String | 
Long msisdn = 789L; // Long | 
String name = "name_example"; // String | 
Boolean greetingEnabled = true; // Boolean | 
Long collectionId = 789L; // Long | 
Long playlistId = 789L; // Long | 
Long keymapId = 789L; // Long | 
Long scheduleId = 789L; // Long | 
String callerListIds = "callerListIds_example"; // String | 
try {
    ApiResponseBoolean result = apiInstance.validateInsertByService(referenceId, serviceCode, msisdn, name, greetingEnabled, collectionId, playlistId, keymapId, scheduleId, callerListIds);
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
 **collectionId** | **Long**|  | [optional]
 **playlistId** | **Long**|  | [optional]
 **keymapId** | **Long**|  | [optional]
 **scheduleId** | **Long**|  | [optional]
 **callerListIds** | **String**|  | [optional]

### Return type

[**ApiResponseBoolean**](ApiResponseBoolean.md)

### Authorization

No authorization required

### HTTP request headers

 - **Content-Type**: application/x-www-form-urlencoded
 - **Accept**: application/json

<a name="validateUpdateByService"></a>
# **validateUpdateByService**
> ApiResponseBoolean validateUpdateByService(referenceId, serviceCode, msisdn, callerGroupId, name, greetingEnabled, collectionId, playlistId, keymapId, scheduleId, callerListIds)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiException;
//import com.unified.music.api_client.CallerGroupServicesApi;


CallerGroupServicesApi apiInstance = new CallerGroupServicesApi();
String referenceId = "referenceId_example"; // String | 
String serviceCode = "serviceCode_example"; // String | 
Long msisdn = 789L; // Long | 
Long callerGroupId = 789L; // Long | 
String name = "name_example"; // String | 
Boolean greetingEnabled = true; // Boolean | 
Long collectionId = 789L; // Long | 
Long playlistId = 789L; // Long | 
Long keymapId = 789L; // Long | 
Long scheduleId = 789L; // Long | 
String callerListIds = "callerListIds_example"; // String | 
try {
    ApiResponseBoolean result = apiInstance.validateUpdateByService(referenceId, serviceCode, msisdn, callerGroupId, name, greetingEnabled, collectionId, playlistId, keymapId, scheduleId, callerListIds);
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
 **collectionId** | **Long**|  | [optional]
 **playlistId** | **Long**|  | [optional]
 **keymapId** | **Long**|  | [optional]
 **scheduleId** | **Long**|  | [optional]
 **callerListIds** | **String**|  | [optional]

### Return type

[**ApiResponseBoolean**](ApiResponseBoolean.md)

### Authorization

No authorization required

### HTTP request headers

 - **Content-Type**: application/x-www-form-urlencoded
 - **Accept**: application/json

