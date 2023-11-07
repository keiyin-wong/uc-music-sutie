# GreetingServicesApi

All URIs are relative to *http://localhost/music-suite*

Method | HTTP request | Description
------------- | ------------- | -------------
[**activateByService**](GreetingServicesApi.md#activateByService) | **PUT** /service/{serviceCode}/profile/{msisdn}/greeting/{greetingId}/activate | 
[**approveByService**](GreetingServicesApi.md#approveByService) | **PUT** /service/{serviceCode}/profile/{msisdn}/greeting/{greetingId}/approve | Approved the pending greeting of given MSISDN (if any)
[**callbackByService**](GreetingServicesApi.md#callbackByService) | **PUT** /service/{serviceCode}/profile/{msisdn}/greeting/{greetingId}/callback | 
[**callbackRenewalByService**](GreetingServicesApi.md#callbackRenewalByService) | **PUT** /service/{serviceCode}/profile/{msisdn}/greeting/{greetingId}/renewal/{renewalId}/callback | 
[**countDistinctApprovalStatus**](GreetingServicesApi.md#countDistinctApprovalStatus) | **GET** /service/{serviceCode}/profile/greeting/count/distinct/approvalStatus | 
[**deactivateByService**](GreetingServicesApi.md#deactivateByService) | **PUT** /service/{serviceCode}/profile/{msisdn}/greeting/{greetingId}/deactivate | 
[**deleteByService**](GreetingServicesApi.md#deleteByService) | **DELETE** /service/{serviceCode}/profile/{msisdn}/greeting/{greetingId} | Delete a specific greeting
[**disableByService**](GreetingServicesApi.md#disableByService) | **PUT** /service/{serviceCode}/profile/{msisdn}/greeting/{greetingId}/disable | Disable a greeting of given MSISDN that was previous approved
[**enableByService**](GreetingServicesApi.md#enableByService) | **PUT** /service/{serviceCode}/profile/{msisdn}/greeting/{greetingId}/enable | Enabled a greeting of given MSISDN that was previous approved
[**forceTerminate**](GreetingServicesApi.md#forceTerminate) | **DELETE** /service/{serviceCode}/profile/{msisdn}/greeting/{greetingId}/channel/{channelId}/force-terminate/{reason} | Forced delete of greeting for a specified reason. Used by music-suite-daemon only
[**getFiltered**](GreetingServicesApi.md#getFiltered) | **GET** /service/{serviceCode}/profile/greeting/filter | 
[**insertByService**](GreetingServicesApi.md#insertByService) | **POST** /service/{serviceCode}/profile/{msisdn}/greeting | Deposit a new personal greeting, response is acknowledgement only
[**insertByServiceWithUploadFile**](GreetingServicesApi.md#insertByServiceWithUploadFile) | **POST** /service/{serviceCode}/profile/{msisdn}/greeting/upload | 
[**insertRenewalByService**](GreetingServicesApi.md#insertRenewalByService) | **POST** /service/{serviceCode}/profile/{msisdn}/greeting/{greetingId}/renewal | 
[**populateInputFormDataAndValues**](GreetingServicesApi.md#populateInputFormDataAndValues) | **GET** /service/{serviceCode}/profile/greeting/form-field | Get list of system variables to populate form.
[**rejectByService**](GreetingServicesApi.md#rejectByService) | **PUT** /service/{serviceCode}/profile/{msisdn}/greeting/{greetingId}/reject | Reject pending greeting from given MSISDN (if any)
[**setGreetingAsDefault**](GreetingServicesApi.md#setGreetingAsDefault) | **PUT** /service/{serviceCode}/profile/{msisdn}/greeting/{greetingId}/default/set | Set a greeting of given MSISDN that was previous approved as default playback
[**suspendByService**](GreetingServicesApi.md#suspendByService) | **PUT** /service/{serviceCode}/profile/{msisdn}/greeting/{greetingId}/suspend | 
[**triggerUpsReminder**](GreetingServicesApi.md#triggerUpsReminder) | **POST** /service/{serviceCode}/profile/{msisdn}/greeting/{greetingId}/channel/{channelId}/reminder | 
[**unsetGreetingAsDefault**](GreetingServicesApi.md#unsetGreetingAsDefault) | **PUT** /service/{serviceCode}/profile/{msisdn}/greeting/{greetingId}/default/unset | Remove greeting as default playback for given MSISDN


<a name="activateByService"></a>
# **activateByService**
> ApiResponseBoolean activateByService(referenceId, serviceCode, greetingId, msisdn)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiClient;
//import com.unified.api_client.invoker.ApiException;
//import com.unified.api_client.invoker.Configuration;
//import com.unified.api_client.invoker.auth.*;
//import com.unified.music.api_client.GreetingServicesApi;

ApiClient defaultClient = Configuration.getDefaultApiClient();

// Configure API key authorization: bearerToken
ApiKeyAuth bearerToken = (ApiKeyAuth) defaultClient.getAuthentication("bearerToken");
bearerToken.setApiKey("YOUR API KEY");
// Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
//bearerToken.setApiKeyPrefix("Token");

GreetingServicesApi apiInstance = new GreetingServicesApi();
String referenceId = "referenceId_example"; // String | 
String serviceCode = "serviceCode_example"; // String | 
Long greetingId = 789L; // Long | 
Long msisdn = 789L; // Long | 
try {
    ApiResponseBoolean result = apiInstance.activateByService(referenceId, serviceCode, greetingId, msisdn);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling GreetingServicesApi#activateByService");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **serviceCode** | **String**|  |
 **greetingId** | **Long**|  |
 **msisdn** | **Long**|  |

### Return type

[**ApiResponseBoolean**](ApiResponseBoolean.md)

### Authorization

[bearerToken](../README.md#bearerToken)

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a name="approveByService"></a>
# **approveByService**
> ApiResponseBoolean approveByService(referenceId, serviceCode, greetingId, msisdn)

Approved the pending greeting of given MSISDN (if any)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiClient;
//import com.unified.api_client.invoker.ApiException;
//import com.unified.api_client.invoker.Configuration;
//import com.unified.api_client.invoker.auth.*;
//import com.unified.music.api_client.GreetingServicesApi;

ApiClient defaultClient = Configuration.getDefaultApiClient();

// Configure API key authorization: bearerToken
ApiKeyAuth bearerToken = (ApiKeyAuth) defaultClient.getAuthentication("bearerToken");
bearerToken.setApiKey("YOUR API KEY");
// Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
//bearerToken.setApiKeyPrefix("Token");

GreetingServicesApi apiInstance = new GreetingServicesApi();
String referenceId = "referenceId_example"; // String | 
String serviceCode = "serviceCode_example"; // String | 
Long greetingId = 789L; // Long | 
Long msisdn = 789L; // Long | 
try {
    ApiResponseBoolean result = apiInstance.approveByService(referenceId, serviceCode, greetingId, msisdn);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling GreetingServicesApi#approveByService");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **serviceCode** | **String**|  |
 **greetingId** | **Long**|  |
 **msisdn** | **Long**|  |

### Return type

[**ApiResponseBoolean**](ApiResponseBoolean.md)

### Authorization

[bearerToken](../README.md#bearerToken)

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a name="callbackByService"></a>
# **callbackByService**
> ApiResponseBoolean callbackByService(referenceId, serviceCode, greetingId, msisdn, transactionId, errorCode, errorDescription)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiClient;
//import com.unified.api_client.invoker.ApiException;
//import com.unified.api_client.invoker.Configuration;
//import com.unified.api_client.invoker.auth.*;
//import com.unified.music.api_client.GreetingServicesApi;

ApiClient defaultClient = Configuration.getDefaultApiClient();

// Configure API key authorization: bearerToken
ApiKeyAuth bearerToken = (ApiKeyAuth) defaultClient.getAuthentication("bearerToken");
bearerToken.setApiKey("YOUR API KEY");
// Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
//bearerToken.setApiKeyPrefix("Token");

GreetingServicesApi apiInstance = new GreetingServicesApi();
String referenceId = "referenceId_example"; // String | 
String serviceCode = "serviceCode_example"; // String | 
Long greetingId = 789L; // Long | 
Long msisdn = 789L; // Long | 
String transactionId = "transactionId_example"; // String | 
Integer errorCode = 56; // Integer | 
String errorDescription = "errorDescription_example"; // String | 
try {
    ApiResponseBoolean result = apiInstance.callbackByService(referenceId, serviceCode, greetingId, msisdn, transactionId, errorCode, errorDescription);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling GreetingServicesApi#callbackByService");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **serviceCode** | **String**|  |
 **greetingId** | **Long**|  |
 **msisdn** | **Long**|  |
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

<a name="callbackRenewalByService"></a>
# **callbackRenewalByService**
> ApiResponseBoolean callbackRenewalByService(referenceId, serviceCode, greetingId, msisdn, renewalId, transactionId, errorCode, errorDescription)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiClient;
//import com.unified.api_client.invoker.ApiException;
//import com.unified.api_client.invoker.Configuration;
//import com.unified.api_client.invoker.auth.*;
//import com.unified.music.api_client.GreetingServicesApi;

ApiClient defaultClient = Configuration.getDefaultApiClient();

// Configure API key authorization: bearerToken
ApiKeyAuth bearerToken = (ApiKeyAuth) defaultClient.getAuthentication("bearerToken");
bearerToken.setApiKey("YOUR API KEY");
// Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
//bearerToken.setApiKeyPrefix("Token");

GreetingServicesApi apiInstance = new GreetingServicesApi();
String referenceId = "referenceId_example"; // String | 
String serviceCode = "serviceCode_example"; // String | 
Long greetingId = 789L; // Long | 
Long msisdn = 789L; // Long | 
Long renewalId = 789L; // Long | 
String transactionId = "transactionId_example"; // String | 
Integer errorCode = 56; // Integer | 
String errorDescription = "errorDescription_example"; // String | 
try {
    ApiResponseBoolean result = apiInstance.callbackRenewalByService(referenceId, serviceCode, greetingId, msisdn, renewalId, transactionId, errorCode, errorDescription);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling GreetingServicesApi#callbackRenewalByService");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **serviceCode** | **String**|  |
 **greetingId** | **Long**|  |
 **msisdn** | **Long**|  |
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

<a name="countDistinctApprovalStatus"></a>
# **countDistinctApprovalStatus**
> ApiResponseListApiCountWithCriteria countDistinctApprovalStatus(referenceId, serviceCode)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiClient;
//import com.unified.api_client.invoker.ApiException;
//import com.unified.api_client.invoker.Configuration;
//import com.unified.api_client.invoker.auth.*;
//import com.unified.music.api_client.GreetingServicesApi;

ApiClient defaultClient = Configuration.getDefaultApiClient();

// Configure API key authorization: bearerToken
ApiKeyAuth bearerToken = (ApiKeyAuth) defaultClient.getAuthentication("bearerToken");
bearerToken.setApiKey("YOUR API KEY");
// Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
//bearerToken.setApiKeyPrefix("Token");

GreetingServicesApi apiInstance = new GreetingServicesApi();
String referenceId = "referenceId_example"; // String | 
String serviceCode = "serviceCode_example"; // String | 
try {
    ApiResponseListApiCountWithCriteria result = apiInstance.countDistinctApprovalStatus(referenceId, serviceCode);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling GreetingServicesApi#countDistinctApprovalStatus");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **serviceCode** | **String**|  |

### Return type

[**ApiResponseListApiCountWithCriteria**](ApiResponseListApiCountWithCriteria.md)

### Authorization

[bearerToken](../README.md#bearerToken)

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a name="deactivateByService"></a>
# **deactivateByService**
> ApiResponseBoolean deactivateByService(referenceId, serviceCode, greetingId, msisdn)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiClient;
//import com.unified.api_client.invoker.ApiException;
//import com.unified.api_client.invoker.Configuration;
//import com.unified.api_client.invoker.auth.*;
//import com.unified.music.api_client.GreetingServicesApi;

ApiClient defaultClient = Configuration.getDefaultApiClient();

// Configure API key authorization: bearerToken
ApiKeyAuth bearerToken = (ApiKeyAuth) defaultClient.getAuthentication("bearerToken");
bearerToken.setApiKey("YOUR API KEY");
// Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
//bearerToken.setApiKeyPrefix("Token");

GreetingServicesApi apiInstance = new GreetingServicesApi();
String referenceId = "referenceId_example"; // String | 
String serviceCode = "serviceCode_example"; // String | 
Long greetingId = 789L; // Long | 
Long msisdn = 789L; // Long | 
try {
    ApiResponseBoolean result = apiInstance.deactivateByService(referenceId, serviceCode, greetingId, msisdn);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling GreetingServicesApi#deactivateByService");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **serviceCode** | **String**|  |
 **greetingId** | **Long**|  |
 **msisdn** | **Long**|  |

### Return type

[**ApiResponseBoolean**](ApiResponseBoolean.md)

### Authorization

[bearerToken](../README.md#bearerToken)

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a name="deleteByService"></a>
# **deleteByService**
> ApiResponseBoolean deleteByService(referenceId, serviceCode, greetingId, msisdn)

Delete a specific greeting



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiClient;
//import com.unified.api_client.invoker.ApiException;
//import com.unified.api_client.invoker.Configuration;
//import com.unified.api_client.invoker.auth.*;
//import com.unified.music.api_client.GreetingServicesApi;

ApiClient defaultClient = Configuration.getDefaultApiClient();

// Configure API key authorization: bearerToken
ApiKeyAuth bearerToken = (ApiKeyAuth) defaultClient.getAuthentication("bearerToken");
bearerToken.setApiKey("YOUR API KEY");
// Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
//bearerToken.setApiKeyPrefix("Token");

GreetingServicesApi apiInstance = new GreetingServicesApi();
String referenceId = "referenceId_example"; // String | 
String serviceCode = "serviceCode_example"; // String | 
Long greetingId = 789L; // Long | 
Long msisdn = 789L; // Long | 
try {
    ApiResponseBoolean result = apiInstance.deleteByService(referenceId, serviceCode, greetingId, msisdn);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling GreetingServicesApi#deleteByService");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **serviceCode** | **String**|  |
 **greetingId** | **Long**|  |
 **msisdn** | **Long**|  |

### Return type

[**ApiResponseBoolean**](ApiResponseBoolean.md)

### Authorization

[bearerToken](../README.md#bearerToken)

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a name="disableByService"></a>
# **disableByService**
> ApiResponseBoolean disableByService(referenceId, serviceCode, greetingId, msisdn)

Disable a greeting of given MSISDN that was previous approved



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiClient;
//import com.unified.api_client.invoker.ApiException;
//import com.unified.api_client.invoker.Configuration;
//import com.unified.api_client.invoker.auth.*;
//import com.unified.music.api_client.GreetingServicesApi;

ApiClient defaultClient = Configuration.getDefaultApiClient();

// Configure API key authorization: bearerToken
ApiKeyAuth bearerToken = (ApiKeyAuth) defaultClient.getAuthentication("bearerToken");
bearerToken.setApiKey("YOUR API KEY");
// Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
//bearerToken.setApiKeyPrefix("Token");

GreetingServicesApi apiInstance = new GreetingServicesApi();
String referenceId = "referenceId_example"; // String | 
String serviceCode = "serviceCode_example"; // String | 
Long greetingId = 789L; // Long | 
Long msisdn = 789L; // Long | 
try {
    ApiResponseBoolean result = apiInstance.disableByService(referenceId, serviceCode, greetingId, msisdn);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling GreetingServicesApi#disableByService");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **serviceCode** | **String**|  |
 **greetingId** | **Long**|  |
 **msisdn** | **Long**|  |

### Return type

[**ApiResponseBoolean**](ApiResponseBoolean.md)

### Authorization

[bearerToken](../README.md#bearerToken)

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a name="enableByService"></a>
# **enableByService**
> ApiResponseBoolean enableByService(referenceId, serviceCode, greetingId, msisdn)

Enabled a greeting of given MSISDN that was previous approved



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiClient;
//import com.unified.api_client.invoker.ApiException;
//import com.unified.api_client.invoker.Configuration;
//import com.unified.api_client.invoker.auth.*;
//import com.unified.music.api_client.GreetingServicesApi;

ApiClient defaultClient = Configuration.getDefaultApiClient();

// Configure API key authorization: bearerToken
ApiKeyAuth bearerToken = (ApiKeyAuth) defaultClient.getAuthentication("bearerToken");
bearerToken.setApiKey("YOUR API KEY");
// Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
//bearerToken.setApiKeyPrefix("Token");

GreetingServicesApi apiInstance = new GreetingServicesApi();
String referenceId = "referenceId_example"; // String | 
String serviceCode = "serviceCode_example"; // String | 
Long greetingId = 789L; // Long | 
Long msisdn = 789L; // Long | 
try {
    ApiResponseBoolean result = apiInstance.enableByService(referenceId, serviceCode, greetingId, msisdn);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling GreetingServicesApi#enableByService");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **serviceCode** | **String**|  |
 **greetingId** | **Long**|  |
 **msisdn** | **Long**|  |

### Return type

[**ApiResponseBoolean**](ApiResponseBoolean.md)

### Authorization

[bearerToken](../README.md#bearerToken)

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a name="forceTerminate"></a>
# **forceTerminate**
> ApiResponseBoolean forceTerminate(referenceId, serviceCode, greetingId, msisdn, channelId, reason)

Forced delete of greeting for a specified reason. Used by music-suite-daemon only



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiClient;
//import com.unified.api_client.invoker.ApiException;
//import com.unified.api_client.invoker.Configuration;
//import com.unified.api_client.invoker.auth.*;
//import com.unified.music.api_client.GreetingServicesApi;

ApiClient defaultClient = Configuration.getDefaultApiClient();

// Configure API key authorization: bearerToken
ApiKeyAuth bearerToken = (ApiKeyAuth) defaultClient.getAuthentication("bearerToken");
bearerToken.setApiKey("YOUR API KEY");
// Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
//bearerToken.setApiKeyPrefix("Token");

GreetingServicesApi apiInstance = new GreetingServicesApi();
String referenceId = "referenceId_example"; // String | 
String serviceCode = "serviceCode_example"; // String | 
Long greetingId = 789L; // Long | 
Long msisdn = 789L; // Long | 
Long channelId = 789L; // Long | 
String reason = "reason_example"; // String | 
try {
    ApiResponseBoolean result = apiInstance.forceTerminate(referenceId, serviceCode, greetingId, msisdn, channelId, reason);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling GreetingServicesApi#forceTerminate");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **serviceCode** | **String**|  |
 **greetingId** | **Long**|  |
 **msisdn** | **Long**|  |
 **channelId** | **Long**|  |
 **reason** | **String**|  |

### Return type

[**ApiResponseBoolean**](ApiResponseBoolean.md)

### Authorization

[bearerToken](../README.md#bearerToken)

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a name="getFiltered"></a>
# **getFiltered**
> ApiResponseApiPaginationGreeting getFiltered(referenceId, serviceCode, approvalStatus, keyword, msisdn, startDate, endDate, sortByAscOrder, pageNumber, pageSize)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiClient;
//import com.unified.api_client.invoker.ApiException;
//import com.unified.api_client.invoker.Configuration;
//import com.unified.api_client.invoker.auth.*;
//import com.unified.music.api_client.GreetingServicesApi;

ApiClient defaultClient = Configuration.getDefaultApiClient();

// Configure API key authorization: bearerToken
ApiKeyAuth bearerToken = (ApiKeyAuth) defaultClient.getAuthentication("bearerToken");
bearerToken.setApiKey("YOUR API KEY");
// Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
//bearerToken.setApiKeyPrefix("Token");

GreetingServicesApi apiInstance = new GreetingServicesApi();
String referenceId = "referenceId_example"; // String | 
String serviceCode = "serviceCode_example"; // String | 
String approvalStatus = "approvalStatus_example"; // String | 
String keyword = "keyword_example"; // String | 
Long msisdn = 789L; // Long | 
String startDate = "startDate_example"; // String | Starting date to query from (format: yyyy-MM-dd)
String endDate = "endDate_example"; // String | Ending date to query to (format: yyyy-MM-dd)
Boolean sortByAscOrder = false; // Boolean | Sort list by record_create_date
Integer pageNumber = 56; // Integer | 
Integer pageSize = 56; // Integer | 
try {
    ApiResponseApiPaginationGreeting result = apiInstance.getFiltered(referenceId, serviceCode, approvalStatus, keyword, msisdn, startDate, endDate, sortByAscOrder, pageNumber, pageSize);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling GreetingServicesApi#getFiltered");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **serviceCode** | **String**|  |
 **approvalStatus** | **String**|  | [optional]
 **keyword** | **String**|  | [optional]
 **msisdn** | **Long**|  | [optional]
 **startDate** | **String**| Starting date to query from (format: yyyy-MM-dd) | [optional]
 **endDate** | **String**| Ending date to query to (format: yyyy-MM-dd) | [optional]
 **sortByAscOrder** | **Boolean**| Sort list by record_create_date | [optional] [default to false]
 **pageNumber** | **Integer**|  | [optional]
 **pageSize** | **Integer**|  | [optional]

### Return type

[**ApiResponseApiPaginationGreeting**](ApiResponseApiPaginationGreeting.md)

### Authorization

[bearerToken](../README.md#bearerToken)

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a name="insertByService"></a>
# **insertByService**
> ApiResponseBoolean insertByService(referenceId, serviceCode, msisdn, file, channelId, charged, renewable, setAsDefault, dayLifecycle, expiryDate, priceId, extendDuration)

Deposit a new personal greeting, response is acknowledgement only



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiClient;
//import com.unified.api_client.invoker.ApiException;
//import com.unified.api_client.invoker.Configuration;
//import com.unified.api_client.invoker.auth.*;
//import com.unified.music.api_client.GreetingServicesApi;

ApiClient defaultClient = Configuration.getDefaultApiClient();

// Configure API key authorization: bearerToken
ApiKeyAuth bearerToken = (ApiKeyAuth) defaultClient.getAuthentication("bearerToken");
bearerToken.setApiKey("YOUR API KEY");
// Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
//bearerToken.setApiKeyPrefix("Token");

GreetingServicesApi apiInstance = new GreetingServicesApi();
String referenceId = "referenceId_example"; // String | 
String serviceCode = "serviceCode_example"; // String | 
Long msisdn = 789L; // Long | 
String file = "file_example"; // String | Relative path of greeting files
Integer channelId = 56; // Integer | 
Boolean charged = true; // Boolean | 
Boolean renewable = true; // Boolean | 
Boolean setAsDefault = false; // Boolean | if given, set the downloadedContent as default content of the user
Integer dayLifecycle = 56; // Integer | 
String expiryDate = "expiryDate_example"; // String | format: yyyy-MM-dd
Integer priceId = 56; // Integer | 
Integer extendDuration = 56; // Integer | 
try {
    ApiResponseBoolean result = apiInstance.insertByService(referenceId, serviceCode, msisdn, file, channelId, charged, renewable, setAsDefault, dayLifecycle, expiryDate, priceId, extendDuration);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling GreetingServicesApi#insertByService");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **serviceCode** | **String**|  |
 **msisdn** | **Long**|  |
 **file** | **String**| Relative path of greeting files |
 **channelId** | **Integer**|  |
 **charged** | **Boolean**|  | [default to true]
 **renewable** | **Boolean**|  | [default to true]
 **setAsDefault** | **Boolean**| if given, set the downloadedContent as default content of the user | [optional] [default to false]
 **dayLifecycle** | **Integer**|  | [optional]
 **expiryDate** | **String**| format: yyyy-MM-dd | [optional]
 **priceId** | **Integer**|  | [optional]
 **extendDuration** | **Integer**|  | [optional]

### Return type

[**ApiResponseBoolean**](ApiResponseBoolean.md)

### Authorization

[bearerToken](../README.md#bearerToken)

### HTTP request headers

 - **Content-Type**: application/x-www-form-urlencoded
 - **Accept**: application/json

<a name="insertByServiceWithUploadFile"></a>
# **insertByServiceWithUploadFile**
> ApiResponseBoolean insertByServiceWithUploadFile(referenceId, serviceCode, msisdn, channelId, charged, renewable, file, setAsDefault, dayLifecycle, expiryDate)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiClient;
//import com.unified.api_client.invoker.ApiException;
//import com.unified.api_client.invoker.Configuration;
//import com.unified.api_client.invoker.auth.*;
//import com.unified.music.api_client.GreetingServicesApi;

ApiClient defaultClient = Configuration.getDefaultApiClient();

// Configure API key authorization: bearerToken
ApiKeyAuth bearerToken = (ApiKeyAuth) defaultClient.getAuthentication("bearerToken");
bearerToken.setApiKey("YOUR API KEY");
// Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
//bearerToken.setApiKeyPrefix("Token");

GreetingServicesApi apiInstance = new GreetingServicesApi();
String referenceId = "referenceId_example"; // String | 
String serviceCode = "serviceCode_example"; // String | 
Long msisdn = 789L; // Long | 
Integer channelId = 56; // Integer | 
Boolean charged = true; // Boolean | 
Boolean renewable = true; // Boolean | 
File file = new File("/path/to/file.txt"); // File | 
Boolean setAsDefault = false; // Boolean | if given, set the downloadedContent as default content of the user
Integer dayLifecycle = 56; // Integer | 
String expiryDate = "expiryDate_example"; // String | format: yyyy-MM-dd
try {
    ApiResponseBoolean result = apiInstance.insertByServiceWithUploadFile(referenceId, serviceCode, msisdn, channelId, charged, renewable, file, setAsDefault, dayLifecycle, expiryDate);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling GreetingServicesApi#insertByServiceWithUploadFile");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **serviceCode** | **String**|  |
 **msisdn** | **Long**|  |
 **channelId** | **Integer**|  |
 **charged** | **Boolean**|  | [default to true]
 **renewable** | **Boolean**|  | [default to true]
 **file** | **File**|  | [optional]
 **setAsDefault** | **Boolean**| if given, set the downloadedContent as default content of the user | [optional] [default to false]
 **dayLifecycle** | **Integer**|  | [optional]
 **expiryDate** | **String**| format: yyyy-MM-dd | [optional]

### Return type

[**ApiResponseBoolean**](ApiResponseBoolean.md)

### Authorization

[bearerToken](../README.md#bearerToken)

### HTTP request headers

 - **Content-Type**: multipart/form-data
 - **Accept**: application/json

<a name="insertRenewalByService"></a>
# **insertRenewalByService**
> ApiResponseBoolean insertRenewalByService(referenceId, serviceCode, msisdn, greetingId, channelId, errorCode, errorDescription, priceId, extendDuration)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiClient;
//import com.unified.api_client.invoker.ApiException;
//import com.unified.api_client.invoker.Configuration;
//import com.unified.api_client.invoker.auth.*;
//import com.unified.music.api_client.GreetingServicesApi;

ApiClient defaultClient = Configuration.getDefaultApiClient();

// Configure API key authorization: bearerToken
ApiKeyAuth bearerToken = (ApiKeyAuth) defaultClient.getAuthentication("bearerToken");
bearerToken.setApiKey("YOUR API KEY");
// Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
//bearerToken.setApiKeyPrefix("Token");

GreetingServicesApi apiInstance = new GreetingServicesApi();
String referenceId = "referenceId_example"; // String | 
String serviceCode = "serviceCode_example"; // String | 
Long msisdn = 789L; // Long | 
Long greetingId = 789L; // Long | 
Integer channelId = 56; // Integer | 
Integer errorCode = 56; // Integer | 
String errorDescription = "errorDescription_example"; // String | 
Integer priceId = 56; // Integer | 
Integer extendDuration = 56; // Integer | 
try {
    ApiResponseBoolean result = apiInstance.insertRenewalByService(referenceId, serviceCode, msisdn, greetingId, channelId, errorCode, errorDescription, priceId, extendDuration);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling GreetingServicesApi#insertRenewalByService");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **serviceCode** | **String**|  |
 **msisdn** | **Long**|  |
 **greetingId** | **Long**|  |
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

<a name="populateInputFormDataAndValues"></a>
# **populateInputFormDataAndValues**
> Map&lt;String, Object&gt; populateInputFormDataAndValues(serviceCode)

Get list of system variables to populate form.



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiClient;
//import com.unified.api_client.invoker.ApiException;
//import com.unified.api_client.invoker.Configuration;
//import com.unified.api_client.invoker.auth.*;
//import com.unified.music.api_client.GreetingServicesApi;

ApiClient defaultClient = Configuration.getDefaultApiClient();

// Configure API key authorization: bearerToken
ApiKeyAuth bearerToken = (ApiKeyAuth) defaultClient.getAuthentication("bearerToken");
bearerToken.setApiKey("YOUR API KEY");
// Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
//bearerToken.setApiKeyPrefix("Token");

GreetingServicesApi apiInstance = new GreetingServicesApi();
String serviceCode = "serviceCode_example"; // String | 
try {
    Map<String, Object> result = apiInstance.populateInputFormDataAndValues(serviceCode);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling GreetingServicesApi#populateInputFormDataAndValues");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **serviceCode** | **String**|  |

### Return type

**Map&lt;String, Object&gt;**

### Authorization

[bearerToken](../README.md#bearerToken)

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a name="rejectByService"></a>
# **rejectByService**
> ApiResponseBoolean rejectByService(referenceId, serviceCode, greetingId, msisdn, rejectedReason)

Reject pending greeting from given MSISDN (if any)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiClient;
//import com.unified.api_client.invoker.ApiException;
//import com.unified.api_client.invoker.Configuration;
//import com.unified.api_client.invoker.auth.*;
//import com.unified.music.api_client.GreetingServicesApi;

ApiClient defaultClient = Configuration.getDefaultApiClient();

// Configure API key authorization: bearerToken
ApiKeyAuth bearerToken = (ApiKeyAuth) defaultClient.getAuthentication("bearerToken");
bearerToken.setApiKey("YOUR API KEY");
// Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
//bearerToken.setApiKeyPrefix("Token");

GreetingServicesApi apiInstance = new GreetingServicesApi();
String referenceId = "referenceId_example"; // String | 
String serviceCode = "serviceCode_example"; // String | 
Long greetingId = 789L; // Long | 
Long msisdn = 789L; // Long | 
String rejectedReason = "\"{\\\"rejectedReason\\\":{\\\"en\\\":\\\"This is unacceptable\\\",\\\"ar\\\":\\\"هذا غير مقبول\\\",\\\"hi\\\":\\\"यह अस्वीकार्य है\\\"}}\""; // String | Expects a JSON with key \"rejectedReason\" as root node, \"language\":\"reason\" as child node
try {
    ApiResponseBoolean result = apiInstance.rejectByService(referenceId, serviceCode, greetingId, msisdn, rejectedReason);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling GreetingServicesApi#rejectByService");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **serviceCode** | **String**|  |
 **greetingId** | **Long**|  |
 **msisdn** | **Long**|  |
 **rejectedReason** | **String**| Expects a JSON with key \&quot;rejectedReason\&quot; as root node, \&quot;language\&quot;:\&quot;reason\&quot; as child node |

### Return type

[**ApiResponseBoolean**](ApiResponseBoolean.md)

### Authorization

[bearerToken](../README.md#bearerToken)

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a name="setGreetingAsDefault"></a>
# **setGreetingAsDefault**
> ApiResponseBoolean setGreetingAsDefault(referenceId, serviceCode, greetingId, msisdn)

Set a greeting of given MSISDN that was previous approved as default playback



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiClient;
//import com.unified.api_client.invoker.ApiException;
//import com.unified.api_client.invoker.Configuration;
//import com.unified.api_client.invoker.auth.*;
//import com.unified.music.api_client.GreetingServicesApi;

ApiClient defaultClient = Configuration.getDefaultApiClient();

// Configure API key authorization: bearerToken
ApiKeyAuth bearerToken = (ApiKeyAuth) defaultClient.getAuthentication("bearerToken");
bearerToken.setApiKey("YOUR API KEY");
// Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
//bearerToken.setApiKeyPrefix("Token");

GreetingServicesApi apiInstance = new GreetingServicesApi();
String referenceId = "referenceId_example"; // String | 
String serviceCode = "serviceCode_example"; // String | 
Long greetingId = 789L; // Long | 
Long msisdn = 789L; // Long | 
try {
    ApiResponseBoolean result = apiInstance.setGreetingAsDefault(referenceId, serviceCode, greetingId, msisdn);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling GreetingServicesApi#setGreetingAsDefault");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **serviceCode** | **String**|  |
 **greetingId** | **Long**|  |
 **msisdn** | **Long**|  |

### Return type

[**ApiResponseBoolean**](ApiResponseBoolean.md)

### Authorization

[bearerToken](../README.md#bearerToken)

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a name="suspendByService"></a>
# **suspendByService**
> ApiResponseBoolean suspendByService(referenceId, serviceCode, greetingId, msisdn)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiClient;
//import com.unified.api_client.invoker.ApiException;
//import com.unified.api_client.invoker.Configuration;
//import com.unified.api_client.invoker.auth.*;
//import com.unified.music.api_client.GreetingServicesApi;

ApiClient defaultClient = Configuration.getDefaultApiClient();

// Configure API key authorization: bearerToken
ApiKeyAuth bearerToken = (ApiKeyAuth) defaultClient.getAuthentication("bearerToken");
bearerToken.setApiKey("YOUR API KEY");
// Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
//bearerToken.setApiKeyPrefix("Token");

GreetingServicesApi apiInstance = new GreetingServicesApi();
String referenceId = "referenceId_example"; // String | 
String serviceCode = "serviceCode_example"; // String | 
Long greetingId = 789L; // Long | 
Long msisdn = 789L; // Long | 
try {
    ApiResponseBoolean result = apiInstance.suspendByService(referenceId, serviceCode, greetingId, msisdn);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling GreetingServicesApi#suspendByService");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **serviceCode** | **String**|  |
 **greetingId** | **Long**|  |
 **msisdn** | **Long**|  |

### Return type

[**ApiResponseBoolean**](ApiResponseBoolean.md)

### Authorization

[bearerToken](../README.md#bearerToken)

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a name="triggerUpsReminder"></a>
# **triggerUpsReminder**
> ApiResponseBoolean triggerUpsReminder(referenceId, serviceCode, msisdn, greetingId, channelId)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiClient;
//import com.unified.api_client.invoker.ApiException;
//import com.unified.api_client.invoker.Configuration;
//import com.unified.api_client.invoker.auth.*;
//import com.unified.music.api_client.GreetingServicesApi;

ApiClient defaultClient = Configuration.getDefaultApiClient();

// Configure API key authorization: bearerToken
ApiKeyAuth bearerToken = (ApiKeyAuth) defaultClient.getAuthentication("bearerToken");
bearerToken.setApiKey("YOUR API KEY");
// Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
//bearerToken.setApiKeyPrefix("Token");

GreetingServicesApi apiInstance = new GreetingServicesApi();
String referenceId = "referenceId_example"; // String | 
String serviceCode = "serviceCode_example"; // String | 
Long msisdn = 789L; // Long | 
Long greetingId = 789L; // Long | 
Long channelId = 789L; // Long | 
try {
    ApiResponseBoolean result = apiInstance.triggerUpsReminder(referenceId, serviceCode, msisdn, greetingId, channelId);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling GreetingServicesApi#triggerUpsReminder");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **serviceCode** | **String**|  |
 **msisdn** | **Long**|  |
 **greetingId** | **Long**|  |
 **channelId** | **Long**|  |

### Return type

[**ApiResponseBoolean**](ApiResponseBoolean.md)

### Authorization

[bearerToken](../README.md#bearerToken)

### HTTP request headers

 - **Content-Type**: application/x-www-form-urlencoded
 - **Accept**: application/json

<a name="unsetGreetingAsDefault"></a>
# **unsetGreetingAsDefault**
> ApiResponseBoolean unsetGreetingAsDefault(referenceId, serviceCode, greetingId, msisdn)

Remove greeting as default playback for given MSISDN



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiClient;
//import com.unified.api_client.invoker.ApiException;
//import com.unified.api_client.invoker.Configuration;
//import com.unified.api_client.invoker.auth.*;
//import com.unified.music.api_client.GreetingServicesApi;

ApiClient defaultClient = Configuration.getDefaultApiClient();

// Configure API key authorization: bearerToken
ApiKeyAuth bearerToken = (ApiKeyAuth) defaultClient.getAuthentication("bearerToken");
bearerToken.setApiKey("YOUR API KEY");
// Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
//bearerToken.setApiKeyPrefix("Token");

GreetingServicesApi apiInstance = new GreetingServicesApi();
String referenceId = "referenceId_example"; // String | 
String serviceCode = "serviceCode_example"; // String | 
Long greetingId = 789L; // Long | 
Long msisdn = 789L; // Long | 
try {
    ApiResponseBoolean result = apiInstance.unsetGreetingAsDefault(referenceId, serviceCode, greetingId, msisdn);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling GreetingServicesApi#unsetGreetingAsDefault");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **serviceCode** | **String**|  |
 **greetingId** | **Long**|  |
 **msisdn** | **Long**|  |

### Return type

[**ApiResponseBoolean**](ApiResponseBoolean.md)

### Authorization

[bearerToken](../README.md#bearerToken)

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

