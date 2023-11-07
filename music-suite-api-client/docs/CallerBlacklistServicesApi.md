# CallerBlacklistServicesApi

All URIs are relative to *http://localhost/music-suite*

Method | HTTP request | Description
------------- | ------------- | -------------
[**deleteByService**](CallerBlacklistServicesApi.md#deleteByService) | **DELETE** /service/{serviceCode}/profile/{msisdn}/caller-blacklist/{callerBlacklistId} | 
[**disableByService**](CallerBlacklistServicesApi.md#disableByService) | **PUT** /service/{serviceCode}/profile/{msisdn}/caller-blacklist/{callerBlacklistId}/disable | 
[**enableByService**](CallerBlacklistServicesApi.md#enableByService) | **PUT** /service/{serviceCode}/profile/{msisdn}/caller-blacklist/{callerBlacklistId}/enable | 
[**getByServiceAll**](CallerBlacklistServicesApi.md#getByServiceAll) | **GET** /service/{serviceCode}/profile/{msisdn}/caller-blacklist/all | 
[**getByServiceAndId**](CallerBlacklistServicesApi.md#getByServiceAndId) | **GET** /service/{serviceCode}/profile/{msisdn}/caller-blacklist/{callerBlacklistId} | 
[**insertByService**](CallerBlacklistServicesApi.md#insertByService) | **POST** /service/{serviceCode}/profile/{msisdn}/caller-blacklist | 
[**updateByService**](CallerBlacklistServicesApi.md#updateByService) | **PUT** /service/{serviceCode}/profile/{msisdn}/caller-blacklist/{callerBlacklistId} | 
[**validateInsertByService**](CallerBlacklistServicesApi.md#validateInsertByService) | **POST** /service/{serviceCode}/profile/{msisdn}/caller-blacklist/validate | 
[**validateUpdateByService**](CallerBlacklistServicesApi.md#validateUpdateByService) | **PUT** /service/{serviceCode}/profile/{msisdn}/caller-blacklist/{callerBlacklistId}/validate | 


<a name="deleteByService"></a>
# **deleteByService**
> ApiResponseBoolean deleteByService(referenceId, serviceCode, msisdn, callerBlacklistId)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiClient;
//import com.unified.api_client.invoker.ApiException;
//import com.unified.api_client.invoker.Configuration;
//import com.unified.api_client.invoker.auth.*;
//import com.unified.music.api_client.CallerBlacklistServicesApi;

ApiClient defaultClient = Configuration.getDefaultApiClient();

// Configure API key authorization: bearerToken
ApiKeyAuth bearerToken = (ApiKeyAuth) defaultClient.getAuthentication("bearerToken");
bearerToken.setApiKey("YOUR API KEY");
// Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
//bearerToken.setApiKeyPrefix("Token");

CallerBlacklistServicesApi apiInstance = new CallerBlacklistServicesApi();
String referenceId = "referenceId_example"; // String | 
String serviceCode = "serviceCode_example"; // String | 
Long msisdn = 789L; // Long | 
Long callerBlacklistId = 789L; // Long | 
try {
    ApiResponseBoolean result = apiInstance.deleteByService(referenceId, serviceCode, msisdn, callerBlacklistId);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling CallerBlacklistServicesApi#deleteByService");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **serviceCode** | **String**|  |
 **msisdn** | **Long**|  |
 **callerBlacklistId** | **Long**|  |

### Return type

[**ApiResponseBoolean**](ApiResponseBoolean.md)

### Authorization

[bearerToken](../README.md#bearerToken)

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a name="disableByService"></a>
# **disableByService**
> ApiResponseBoolean disableByService(referenceId, serviceCode, msisdn, callerBlacklistId)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiClient;
//import com.unified.api_client.invoker.ApiException;
//import com.unified.api_client.invoker.Configuration;
//import com.unified.api_client.invoker.auth.*;
//import com.unified.music.api_client.CallerBlacklistServicesApi;

ApiClient defaultClient = Configuration.getDefaultApiClient();

// Configure API key authorization: bearerToken
ApiKeyAuth bearerToken = (ApiKeyAuth) defaultClient.getAuthentication("bearerToken");
bearerToken.setApiKey("YOUR API KEY");
// Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
//bearerToken.setApiKeyPrefix("Token");

CallerBlacklistServicesApi apiInstance = new CallerBlacklistServicesApi();
String referenceId = "referenceId_example"; // String | 
String serviceCode = "serviceCode_example"; // String | 
Long msisdn = 789L; // Long | 
Long callerBlacklistId = 789L; // Long | 
try {
    ApiResponseBoolean result = apiInstance.disableByService(referenceId, serviceCode, msisdn, callerBlacklistId);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling CallerBlacklistServicesApi#disableByService");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **serviceCode** | **String**|  |
 **msisdn** | **Long**|  |
 **callerBlacklistId** | **Long**|  |

### Return type

[**ApiResponseBoolean**](ApiResponseBoolean.md)

### Authorization

[bearerToken](../README.md#bearerToken)

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a name="enableByService"></a>
# **enableByService**
> ApiResponseBoolean enableByService(referenceId, serviceCode, msisdn, callerBlacklistId)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiClient;
//import com.unified.api_client.invoker.ApiException;
//import com.unified.api_client.invoker.Configuration;
//import com.unified.api_client.invoker.auth.*;
//import com.unified.music.api_client.CallerBlacklistServicesApi;

ApiClient defaultClient = Configuration.getDefaultApiClient();

// Configure API key authorization: bearerToken
ApiKeyAuth bearerToken = (ApiKeyAuth) defaultClient.getAuthentication("bearerToken");
bearerToken.setApiKey("YOUR API KEY");
// Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
//bearerToken.setApiKeyPrefix("Token");

CallerBlacklistServicesApi apiInstance = new CallerBlacklistServicesApi();
String referenceId = "referenceId_example"; // String | 
String serviceCode = "serviceCode_example"; // String | 
Long msisdn = 789L; // Long | 
Long callerBlacklistId = 789L; // Long | 
try {
    ApiResponseBoolean result = apiInstance.enableByService(referenceId, serviceCode, msisdn, callerBlacklistId);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling CallerBlacklistServicesApi#enableByService");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **serviceCode** | **String**|  |
 **msisdn** | **Long**|  |
 **callerBlacklistId** | **Long**|  |

### Return type

[**ApiResponseBoolean**](ApiResponseBoolean.md)

### Authorization

[bearerToken](../README.md#bearerToken)

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a name="getByServiceAll"></a>
# **getByServiceAll**
> ApiResponseListCallerBlacklist getByServiceAll(referenceId, serviceCode, msisdn)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiClient;
//import com.unified.api_client.invoker.ApiException;
//import com.unified.api_client.invoker.Configuration;
//import com.unified.api_client.invoker.auth.*;
//import com.unified.music.api_client.CallerBlacklistServicesApi;

ApiClient defaultClient = Configuration.getDefaultApiClient();

// Configure API key authorization: bearerToken
ApiKeyAuth bearerToken = (ApiKeyAuth) defaultClient.getAuthentication("bearerToken");
bearerToken.setApiKey("YOUR API KEY");
// Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
//bearerToken.setApiKeyPrefix("Token");

CallerBlacklistServicesApi apiInstance = new CallerBlacklistServicesApi();
String referenceId = "referenceId_example"; // String | 
String serviceCode = "serviceCode_example"; // String | 
Long msisdn = 789L; // Long | 
try {
    ApiResponseListCallerBlacklist result = apiInstance.getByServiceAll(referenceId, serviceCode, msisdn);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling CallerBlacklistServicesApi#getByServiceAll");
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

[**ApiResponseListCallerBlacklist**](ApiResponseListCallerBlacklist.md)

### Authorization

[bearerToken](../README.md#bearerToken)

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a name="getByServiceAndId"></a>
# **getByServiceAndId**
> ApiResponseCallerBlacklist getByServiceAndId(referenceId, serviceCode, msisdn, callerBlacklistId)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiClient;
//import com.unified.api_client.invoker.ApiException;
//import com.unified.api_client.invoker.Configuration;
//import com.unified.api_client.invoker.auth.*;
//import com.unified.music.api_client.CallerBlacklistServicesApi;

ApiClient defaultClient = Configuration.getDefaultApiClient();

// Configure API key authorization: bearerToken
ApiKeyAuth bearerToken = (ApiKeyAuth) defaultClient.getAuthentication("bearerToken");
bearerToken.setApiKey("YOUR API KEY");
// Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
//bearerToken.setApiKeyPrefix("Token");

CallerBlacklistServicesApi apiInstance = new CallerBlacklistServicesApi();
String referenceId = "referenceId_example"; // String | 
String serviceCode = "serviceCode_example"; // String | 
Long msisdn = 789L; // Long | 
Long callerBlacklistId = 789L; // Long | 
try {
    ApiResponseCallerBlacklist result = apiInstance.getByServiceAndId(referenceId, serviceCode, msisdn, callerBlacklistId);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling CallerBlacklistServicesApi#getByServiceAndId");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **serviceCode** | **String**|  |
 **msisdn** | **Long**|  |
 **callerBlacklistId** | **Long**|  |

### Return type

[**ApiResponseCallerBlacklist**](ApiResponseCallerBlacklist.md)

### Authorization

[bearerToken](../README.md#bearerToken)

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a name="insertByService"></a>
# **insertByService**
> ApiResponseBoolean insertByService(referenceId, serviceCode, msisdn, callerName, callerMsisdn)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiClient;
//import com.unified.api_client.invoker.ApiException;
//import com.unified.api_client.invoker.Configuration;
//import com.unified.api_client.invoker.auth.*;
//import com.unified.music.api_client.CallerBlacklistServicesApi;

ApiClient defaultClient = Configuration.getDefaultApiClient();

// Configure API key authorization: bearerToken
ApiKeyAuth bearerToken = (ApiKeyAuth) defaultClient.getAuthentication("bearerToken");
bearerToken.setApiKey("YOUR API KEY");
// Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
//bearerToken.setApiKeyPrefix("Token");

CallerBlacklistServicesApi apiInstance = new CallerBlacklistServicesApi();
String referenceId = "referenceId_example"; // String | 
String serviceCode = "serviceCode_example"; // String | 
Long msisdn = 789L; // Long | 
String callerName = "callerName_example"; // String | 
Long callerMsisdn = 789L; // Long | 
try {
    ApiResponseBoolean result = apiInstance.insertByService(referenceId, serviceCode, msisdn, callerName, callerMsisdn);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling CallerBlacklistServicesApi#insertByService");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **serviceCode** | **String**|  |
 **msisdn** | **Long**|  |
 **callerName** | **String**|  | [optional]
 **callerMsisdn** | **Long**|  | [optional]

### Return type

[**ApiResponseBoolean**](ApiResponseBoolean.md)

### Authorization

[bearerToken](../README.md#bearerToken)

### HTTP request headers

 - **Content-Type**: application/x-www-form-urlencoded
 - **Accept**: application/json

<a name="updateByService"></a>
# **updateByService**
> ApiResponseBoolean updateByService(referenceId, serviceCode, msisdn, callerBlacklistId, callerName, callerMsisdn)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiClient;
//import com.unified.api_client.invoker.ApiException;
//import com.unified.api_client.invoker.Configuration;
//import com.unified.api_client.invoker.auth.*;
//import com.unified.music.api_client.CallerBlacklistServicesApi;

ApiClient defaultClient = Configuration.getDefaultApiClient();

// Configure API key authorization: bearerToken
ApiKeyAuth bearerToken = (ApiKeyAuth) defaultClient.getAuthentication("bearerToken");
bearerToken.setApiKey("YOUR API KEY");
// Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
//bearerToken.setApiKeyPrefix("Token");

CallerBlacklistServicesApi apiInstance = new CallerBlacklistServicesApi();
String referenceId = "referenceId_example"; // String | 
String serviceCode = "serviceCode_example"; // String | 
Long msisdn = 789L; // Long | 
Long callerBlacklistId = 789L; // Long | 
String callerName = "callerName_example"; // String | 
Long callerMsisdn = 789L; // Long | 
try {
    ApiResponseBoolean result = apiInstance.updateByService(referenceId, serviceCode, msisdn, callerBlacklistId, callerName, callerMsisdn);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling CallerBlacklistServicesApi#updateByService");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **serviceCode** | **String**|  |
 **msisdn** | **Long**|  |
 **callerBlacklistId** | **Long**|  |
 **callerName** | **String**|  | [optional]
 **callerMsisdn** | **Long**|  | [optional]

### Return type

[**ApiResponseBoolean**](ApiResponseBoolean.md)

### Authorization

[bearerToken](../README.md#bearerToken)

### HTTP request headers

 - **Content-Type**: application/x-www-form-urlencoded
 - **Accept**: application/json

<a name="validateInsertByService"></a>
# **validateInsertByService**
> ApiResponseBoolean validateInsertByService(referenceId, serviceCode, msisdn, callerName, callerMsisdn)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiClient;
//import com.unified.api_client.invoker.ApiException;
//import com.unified.api_client.invoker.Configuration;
//import com.unified.api_client.invoker.auth.*;
//import com.unified.music.api_client.CallerBlacklistServicesApi;

ApiClient defaultClient = Configuration.getDefaultApiClient();

// Configure API key authorization: bearerToken
ApiKeyAuth bearerToken = (ApiKeyAuth) defaultClient.getAuthentication("bearerToken");
bearerToken.setApiKey("YOUR API KEY");
// Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
//bearerToken.setApiKeyPrefix("Token");

CallerBlacklistServicesApi apiInstance = new CallerBlacklistServicesApi();
String referenceId = "referenceId_example"; // String | 
String serviceCode = "serviceCode_example"; // String | 
Long msisdn = 789L; // Long | 
String callerName = "callerName_example"; // String | 
Long callerMsisdn = 789L; // Long | 
try {
    ApiResponseBoolean result = apiInstance.validateInsertByService(referenceId, serviceCode, msisdn, callerName, callerMsisdn);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling CallerBlacklistServicesApi#validateInsertByService");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **serviceCode** | **String**|  |
 **msisdn** | **Long**|  |
 **callerName** | **String**|  | [optional]
 **callerMsisdn** | **Long**|  | [optional]

### Return type

[**ApiResponseBoolean**](ApiResponseBoolean.md)

### Authorization

[bearerToken](../README.md#bearerToken)

### HTTP request headers

 - **Content-Type**: application/x-www-form-urlencoded
 - **Accept**: application/json

<a name="validateUpdateByService"></a>
# **validateUpdateByService**
> ApiResponseBoolean validateUpdateByService(referenceId, serviceCode, msisdn, callerBlacklistId, callerName, callerMsisdn)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiClient;
//import com.unified.api_client.invoker.ApiException;
//import com.unified.api_client.invoker.Configuration;
//import com.unified.api_client.invoker.auth.*;
//import com.unified.music.api_client.CallerBlacklistServicesApi;

ApiClient defaultClient = Configuration.getDefaultApiClient();

// Configure API key authorization: bearerToken
ApiKeyAuth bearerToken = (ApiKeyAuth) defaultClient.getAuthentication("bearerToken");
bearerToken.setApiKey("YOUR API KEY");
// Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
//bearerToken.setApiKeyPrefix("Token");

CallerBlacklistServicesApi apiInstance = new CallerBlacklistServicesApi();
String referenceId = "referenceId_example"; // String | 
String serviceCode = "serviceCode_example"; // String | 
Long msisdn = 789L; // Long | 
Long callerBlacklistId = 789L; // Long | 
String callerName = "callerName_example"; // String | 
Long callerMsisdn = 789L; // Long | 
try {
    ApiResponseBoolean result = apiInstance.validateUpdateByService(referenceId, serviceCode, msisdn, callerBlacklistId, callerName, callerMsisdn);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling CallerBlacklistServicesApi#validateUpdateByService");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **serviceCode** | **String**|  |
 **msisdn** | **Long**|  |
 **callerBlacklistId** | **Long**|  |
 **callerName** | **String**|  | [optional]
 **callerMsisdn** | **Long**|  | [optional]

### Return type

[**ApiResponseBoolean**](ApiResponseBoolean.md)

### Authorization

[bearerToken](../README.md#bearerToken)

### HTTP request headers

 - **Content-Type**: application/x-www-form-urlencoded
 - **Accept**: application/json

