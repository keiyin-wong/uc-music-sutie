# RecordedContentServicesApi

All URIs are relative to *http://localhost/music-suite*

Method | HTTP request | Description
------------- | ------------- | -------------
[**approve**](RecordedContentServicesApi.md#approve) | **PUT** /profile/{msisdn}/recorded-content/{recordedContentId}/approve | 
[**delete**](RecordedContentServicesApi.md#delete) | **DELETE** /profile/{msisdn}/recorded-content/{recordedContentId} | 
[**getAll**](RecordedContentServicesApi.md#getAll) | **GET** /profile/{msisdn}/recorded-content/all | 
[**getById**](RecordedContentServicesApi.md#getById) | **GET** /profile/{msisdn}/recorded-content/{recordedContentId} | 
[**getFileById**](RecordedContentServicesApi.md#getFileById) | **GET** /profile/{msisdn}/recorded-content/{recordedContentId}/file | 
[**insert**](RecordedContentServicesApi.md#insert) | **POST** /profile/{msisdn}/recorded-content | 
[**reject**](RecordedContentServicesApi.md#reject) | **PUT** /profile/{msisdn}/recorded-content/{recordedContentId}/reject | 
[**update**](RecordedContentServicesApi.md#update) | **PUT** /profile/{msisdn}/recorded-content/{recordedContentId} | 
[**validateInsert**](RecordedContentServicesApi.md#validateInsert) | **POST** /profile/{msisdn}/recorded-content/validate | 
[**validateUpdate**](RecordedContentServicesApi.md#validateUpdate) | **PUT** /profile/{msisdn}/recorded-content/{recordedContentId}/validate | 


<a name="approve"></a>
# **approve**
> ApiResponseBoolean approve(referenceId, msisdn, recordedContentId)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiClient;
//import com.unified.api_client.invoker.ApiException;
//import com.unified.api_client.invoker.Configuration;
//import com.unified.api_client.invoker.auth.*;
//import com.unified.music.api_client.RecordedContentServicesApi;

ApiClient defaultClient = Configuration.getDefaultApiClient();

// Configure API key authorization: bearerToken
ApiKeyAuth bearerToken = (ApiKeyAuth) defaultClient.getAuthentication("bearerToken");
bearerToken.setApiKey("YOUR API KEY");
// Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
//bearerToken.setApiKeyPrefix("Token");

RecordedContentServicesApi apiInstance = new RecordedContentServicesApi();
String referenceId = "referenceId_example"; // String | 
Long msisdn = 789L; // Long | 
Integer recordedContentId = 56; // Integer | 
try {
    ApiResponseBoolean result = apiInstance.approve(referenceId, msisdn, recordedContentId);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling RecordedContentServicesApi#approve");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **msisdn** | **Long**|  |
 **recordedContentId** | **Integer**|  |

### Return type

[**ApiResponseBoolean**](ApiResponseBoolean.md)

### Authorization

[bearerToken](../README.md#bearerToken)

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a name="delete"></a>
# **delete**
> ApiResponseBoolean delete(referenceId, msisdn, recordedContentId)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiClient;
//import com.unified.api_client.invoker.ApiException;
//import com.unified.api_client.invoker.Configuration;
//import com.unified.api_client.invoker.auth.*;
//import com.unified.music.api_client.RecordedContentServicesApi;

ApiClient defaultClient = Configuration.getDefaultApiClient();

// Configure API key authorization: bearerToken
ApiKeyAuth bearerToken = (ApiKeyAuth) defaultClient.getAuthentication("bearerToken");
bearerToken.setApiKey("YOUR API KEY");
// Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
//bearerToken.setApiKeyPrefix("Token");

RecordedContentServicesApi apiInstance = new RecordedContentServicesApi();
String referenceId = "referenceId_example"; // String | 
Long msisdn = 789L; // Long | 
Integer recordedContentId = 56; // Integer | 
try {
    ApiResponseBoolean result = apiInstance.delete(referenceId, msisdn, recordedContentId);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling RecordedContentServicesApi#delete");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **msisdn** | **Long**|  |
 **recordedContentId** | **Integer**|  |

### Return type

[**ApiResponseBoolean**](ApiResponseBoolean.md)

### Authorization

[bearerToken](../README.md#bearerToken)

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a name="getAll"></a>
# **getAll**
> ApiResponseListRecordedContent getAll(referenceId, msisdn)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiClient;
//import com.unified.api_client.invoker.ApiException;
//import com.unified.api_client.invoker.Configuration;
//import com.unified.api_client.invoker.auth.*;
//import com.unified.music.api_client.RecordedContentServicesApi;

ApiClient defaultClient = Configuration.getDefaultApiClient();

// Configure API key authorization: bearerToken
ApiKeyAuth bearerToken = (ApiKeyAuth) defaultClient.getAuthentication("bearerToken");
bearerToken.setApiKey("YOUR API KEY");
// Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
//bearerToken.setApiKeyPrefix("Token");

RecordedContentServicesApi apiInstance = new RecordedContentServicesApi();
String referenceId = "referenceId_example"; // String | 
Long msisdn = 789L; // Long | 
try {
    ApiResponseListRecordedContent result = apiInstance.getAll(referenceId, msisdn);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling RecordedContentServicesApi#getAll");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **msisdn** | **Long**|  |

### Return type

[**ApiResponseListRecordedContent**](ApiResponseListRecordedContent.md)

### Authorization

[bearerToken](../README.md#bearerToken)

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a name="getById"></a>
# **getById**
> ApiResponseRecordedContent getById(referenceId, msisdn, recordedContentId)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiClient;
//import com.unified.api_client.invoker.ApiException;
//import com.unified.api_client.invoker.Configuration;
//import com.unified.api_client.invoker.auth.*;
//import com.unified.music.api_client.RecordedContentServicesApi;

ApiClient defaultClient = Configuration.getDefaultApiClient();

// Configure API key authorization: bearerToken
ApiKeyAuth bearerToken = (ApiKeyAuth) defaultClient.getAuthentication("bearerToken");
bearerToken.setApiKey("YOUR API KEY");
// Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
//bearerToken.setApiKeyPrefix("Token");

RecordedContentServicesApi apiInstance = new RecordedContentServicesApi();
String referenceId = "referenceId_example"; // String | 
Long msisdn = 789L; // Long | 
Long recordedContentId = 789L; // Long | 
try {
    ApiResponseRecordedContent result = apiInstance.getById(referenceId, msisdn, recordedContentId);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling RecordedContentServicesApi#getById");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **msisdn** | **Long**|  |
 **recordedContentId** | **Long**|  |

### Return type

[**ApiResponseRecordedContent**](ApiResponseRecordedContent.md)

### Authorization

[bearerToken](../README.md#bearerToken)

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a name="getFileById"></a>
# **getFileById**
> ApiResponseApiRawFileHolder getFileById(referenceId, msisdn, recordedContentId)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiClient;
//import com.unified.api_client.invoker.ApiException;
//import com.unified.api_client.invoker.Configuration;
//import com.unified.api_client.invoker.auth.*;
//import com.unified.music.api_client.RecordedContentServicesApi;

ApiClient defaultClient = Configuration.getDefaultApiClient();

// Configure API key authorization: bearerToken
ApiKeyAuth bearerToken = (ApiKeyAuth) defaultClient.getAuthentication("bearerToken");
bearerToken.setApiKey("YOUR API KEY");
// Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
//bearerToken.setApiKeyPrefix("Token");

RecordedContentServicesApi apiInstance = new RecordedContentServicesApi();
String referenceId = "referenceId_example"; // String | 
Long msisdn = 789L; // Long | 
Long recordedContentId = 789L; // Long | 
try {
    ApiResponseApiRawFileHolder result = apiInstance.getFileById(referenceId, msisdn, recordedContentId);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling RecordedContentServicesApi#getFileById");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **msisdn** | **Long**|  |
 **recordedContentId** | **Long**|  |

### Return type

[**ApiResponseApiRawFileHolder**](ApiResponseApiRawFileHolder.md)

### Authorization

[bearerToken](../README.md#bearerToken)

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a name="insert"></a>
# **insert**
> ApiResponseBoolean insert(referenceId, msisdn, name, file, serviceCodes)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiClient;
//import com.unified.api_client.invoker.ApiException;
//import com.unified.api_client.invoker.Configuration;
//import com.unified.api_client.invoker.auth.*;
//import com.unified.music.api_client.RecordedContentServicesApi;

ApiClient defaultClient = Configuration.getDefaultApiClient();

// Configure API key authorization: bearerToken
ApiKeyAuth bearerToken = (ApiKeyAuth) defaultClient.getAuthentication("bearerToken");
bearerToken.setApiKey("YOUR API KEY");
// Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
//bearerToken.setApiKeyPrefix("Token");

RecordedContentServicesApi apiInstance = new RecordedContentServicesApi();
String referenceId = "referenceId_example"; // String | 
Long msisdn = 789L; // Long | 
String name = "name_example"; // String | 
String file = "file_example"; // String | 
String serviceCodes = "serviceCodes_example"; // String | 
try {
    ApiResponseBoolean result = apiInstance.insert(referenceId, msisdn, name, file, serviceCodes);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling RecordedContentServicesApi#insert");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **msisdn** | **Long**|  |
 **name** | **String**|  | [optional]
 **file** | **String**|  | [optional]
 **serviceCodes** | **String**|  | [optional]

### Return type

[**ApiResponseBoolean**](ApiResponseBoolean.md)

### Authorization

[bearerToken](../README.md#bearerToken)

### HTTP request headers

 - **Content-Type**: application/x-www-form-urlencoded
 - **Accept**: application/json

<a name="reject"></a>
# **reject**
> ApiResponseBoolean reject(referenceId, msisdn, recordedContentId)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiClient;
//import com.unified.api_client.invoker.ApiException;
//import com.unified.api_client.invoker.Configuration;
//import com.unified.api_client.invoker.auth.*;
//import com.unified.music.api_client.RecordedContentServicesApi;

ApiClient defaultClient = Configuration.getDefaultApiClient();

// Configure API key authorization: bearerToken
ApiKeyAuth bearerToken = (ApiKeyAuth) defaultClient.getAuthentication("bearerToken");
bearerToken.setApiKey("YOUR API KEY");
// Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
//bearerToken.setApiKeyPrefix("Token");

RecordedContentServicesApi apiInstance = new RecordedContentServicesApi();
String referenceId = "referenceId_example"; // String | 
Long msisdn = 789L; // Long | 
Integer recordedContentId = 56; // Integer | 
try {
    ApiResponseBoolean result = apiInstance.reject(referenceId, msisdn, recordedContentId);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling RecordedContentServicesApi#reject");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **msisdn** | **Long**|  |
 **recordedContentId** | **Integer**|  |

### Return type

[**ApiResponseBoolean**](ApiResponseBoolean.md)

### Authorization

[bearerToken](../README.md#bearerToken)

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a name="update"></a>
# **update**
> ApiResponseBoolean update(referenceId, msisdn, recordedContentId, name, file, serviceCodes)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiClient;
//import com.unified.api_client.invoker.ApiException;
//import com.unified.api_client.invoker.Configuration;
//import com.unified.api_client.invoker.auth.*;
//import com.unified.music.api_client.RecordedContentServicesApi;

ApiClient defaultClient = Configuration.getDefaultApiClient();

// Configure API key authorization: bearerToken
ApiKeyAuth bearerToken = (ApiKeyAuth) defaultClient.getAuthentication("bearerToken");
bearerToken.setApiKey("YOUR API KEY");
// Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
//bearerToken.setApiKeyPrefix("Token");

RecordedContentServicesApi apiInstance = new RecordedContentServicesApi();
String referenceId = "referenceId_example"; // String | 
Long msisdn = 789L; // Long | 
Integer recordedContentId = 56; // Integer | 
String name = "name_example"; // String | 
String file = "file_example"; // String | 
String serviceCodes = "serviceCodes_example"; // String | 
try {
    ApiResponseBoolean result = apiInstance.update(referenceId, msisdn, recordedContentId, name, file, serviceCodes);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling RecordedContentServicesApi#update");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **msisdn** | **Long**|  |
 **recordedContentId** | **Integer**|  |
 **name** | **String**|  | [optional]
 **file** | **String**|  | [optional]
 **serviceCodes** | **String**|  | [optional]

### Return type

[**ApiResponseBoolean**](ApiResponseBoolean.md)

### Authorization

[bearerToken](../README.md#bearerToken)

### HTTP request headers

 - **Content-Type**: application/x-www-form-urlencoded
 - **Accept**: application/json

<a name="validateInsert"></a>
# **validateInsert**
> ApiResponseBoolean validateInsert(referenceId, msisdn, name, file, serviceCodes)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiClient;
//import com.unified.api_client.invoker.ApiException;
//import com.unified.api_client.invoker.Configuration;
//import com.unified.api_client.invoker.auth.*;
//import com.unified.music.api_client.RecordedContentServicesApi;

ApiClient defaultClient = Configuration.getDefaultApiClient();

// Configure API key authorization: bearerToken
ApiKeyAuth bearerToken = (ApiKeyAuth) defaultClient.getAuthentication("bearerToken");
bearerToken.setApiKey("YOUR API KEY");
// Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
//bearerToken.setApiKeyPrefix("Token");

RecordedContentServicesApi apiInstance = new RecordedContentServicesApi();
String referenceId = "referenceId_example"; // String | 
Long msisdn = 789L; // Long | 
String name = "name_example"; // String | 
String file = "file_example"; // String | 
String serviceCodes = "serviceCodes_example"; // String | 
try {
    ApiResponseBoolean result = apiInstance.validateInsert(referenceId, msisdn, name, file, serviceCodes);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling RecordedContentServicesApi#validateInsert");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **msisdn** | **Long**|  |
 **name** | **String**|  | [optional]
 **file** | **String**|  | [optional]
 **serviceCodes** | **String**|  | [optional]

### Return type

[**ApiResponseBoolean**](ApiResponseBoolean.md)

### Authorization

[bearerToken](../README.md#bearerToken)

### HTTP request headers

 - **Content-Type**: application/x-www-form-urlencoded
 - **Accept**: application/json

<a name="validateUpdate"></a>
# **validateUpdate**
> ApiResponseBoolean validateUpdate(referenceId, msisdn, recordedContentId, name, file, serviceCodes)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiClient;
//import com.unified.api_client.invoker.ApiException;
//import com.unified.api_client.invoker.Configuration;
//import com.unified.api_client.invoker.auth.*;
//import com.unified.music.api_client.RecordedContentServicesApi;

ApiClient defaultClient = Configuration.getDefaultApiClient();

// Configure API key authorization: bearerToken
ApiKeyAuth bearerToken = (ApiKeyAuth) defaultClient.getAuthentication("bearerToken");
bearerToken.setApiKey("YOUR API KEY");
// Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
//bearerToken.setApiKeyPrefix("Token");

RecordedContentServicesApi apiInstance = new RecordedContentServicesApi();
String referenceId = "referenceId_example"; // String | 
Long msisdn = 789L; // Long | 
Integer recordedContentId = 56; // Integer | 
String name = "name_example"; // String | 
String file = "file_example"; // String | 
String serviceCodes = "serviceCodes_example"; // String | 
try {
    ApiResponseBoolean result = apiInstance.validateUpdate(referenceId, msisdn, recordedContentId, name, file, serviceCodes);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling RecordedContentServicesApi#validateUpdate");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **msisdn** | **Long**|  |
 **recordedContentId** | **Integer**|  |
 **name** | **String**|  | [optional]
 **file** | **String**|  | [optional]
 **serviceCodes** | **String**|  | [optional]

### Return type

[**ApiResponseBoolean**](ApiResponseBoolean.md)

### Authorization

[bearerToken](../README.md#bearerToken)

### HTTP request headers

 - **Content-Type**: application/x-www-form-urlencoded
 - **Accept**: application/json

