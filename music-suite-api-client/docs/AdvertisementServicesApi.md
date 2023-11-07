# AdvertisementServicesApi

All URIs are relative to *http://localhost/music-suite*

Method | HTTP request | Description
------------- | ------------- | -------------
[**approve**](AdvertisementServicesApi.md#approve) | **PUT** /advertisement/{id}/approve | 
[**deleteById**](AdvertisementServicesApi.md#deleteById) | **DELETE** /advertisement/{id} | 
[**disable**](AdvertisementServicesApi.md#disable) | **PUT** /advertisement/{id}/disable | 
[**enable**](AdvertisementServicesApi.md#enable) | **PUT** /advertisement/{id}/enable | 
[**getAll**](AdvertisementServicesApi.md#getAll) | **GET** /advertisement/all | 
[**getByContentProviderId**](AdvertisementServicesApi.md#getByContentProviderId) | **GET** /advertisement/content-provider/{contentProviderId} | 
[**getById**](AdvertisementServicesApi.md#getById) | **GET** /advertisement/{id} | 
[**getByLinkedBundleId**](AdvertisementServicesApi.md#getByLinkedBundleId) | **GET** /advertisement/linked-bundle/{linkedBundleId} | 
[**getByLinkedContentId**](AdvertisementServicesApi.md#getByLinkedContentId) | **GET** /advertisement/linked-content/{linkedContentId} | 
[**getByTargetLanguageId**](AdvertisementServicesApi.md#getByTargetLanguageId) | **GET** /advertisement/target-language/{targetLanguageId} | 
[**getFileById**](AdvertisementServicesApi.md#getFileById) | **GET** /advertisement/{id}/file | 
[**insert**](AdvertisementServicesApi.md#insert) | **POST** /advertisement | 
[**reject**](AdvertisementServicesApi.md#reject) | **PUT** /advertisement/{id}/reject | 
[**validateContentProviderId**](AdvertisementServicesApi.md#validateContentProviderId) | **POST** /advertisement/validate/contentProviderId | 
[**validateEndSchedule**](AdvertisementServicesApi.md#validateEndSchedule) | **POST** /advertisement/validate/endSchedule | 
[**validateFile**](AdvertisementServicesApi.md#validateFile) | **POST** /advertisement/validate/file | 
[**validateLinkedBundleId**](AdvertisementServicesApi.md#validateLinkedBundleId) | **POST** /advertisement/validate/linkedBundleId | 
[**validateLinkedContentId**](AdvertisementServicesApi.md#validateLinkedContentId) | **POST** /advertisement/validate/linkedContentId | 
[**validateName**](AdvertisementServicesApi.md#validateName) | **POST** /advertisement/validate/name | 
[**validateServiceCodes**](AdvertisementServicesApi.md#validateServiceCodes) | **POST** /advertisement/validate/serviceCodes | 
[**validateStartSchedule**](AdvertisementServicesApi.md#validateStartSchedule) | **POST** /advertisement/validate/startSchedule | 
[**validateTargetLanguageId**](AdvertisementServicesApi.md#validateTargetLanguageId) | **POST** /advertisement/validate/targetLanguageId | 


<a name="approve"></a>
# **approve**
> ApiResponseBoolean approve(referenceId, id, reviewedBy, comment)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiClient;
//import com.unified.api_client.invoker.ApiException;
//import com.unified.api_client.invoker.Configuration;
//import com.unified.api_client.invoker.auth.*;
//import com.unified.music.api_client.AdvertisementServicesApi;

ApiClient defaultClient = Configuration.getDefaultApiClient();

// Configure API key authorization: bearerToken
ApiKeyAuth bearerToken = (ApiKeyAuth) defaultClient.getAuthentication("bearerToken");
bearerToken.setApiKey("YOUR API KEY");
// Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
//bearerToken.setApiKeyPrefix("Token");

AdvertisementServicesApi apiInstance = new AdvertisementServicesApi();
String referenceId = "referenceId_example"; // String | 
Long id = 789L; // Long | 
String reviewedBy = "reviewedBy_example"; // String | 
String comment = "comment_example"; // String | 
try {
    ApiResponseBoolean result = apiInstance.approve(referenceId, id, reviewedBy, comment);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling AdvertisementServicesApi#approve");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **id** | **Long**|  |
 **reviewedBy** | **String**|  | [optional]
 **comment** | **String**|  | [optional]

### Return type

[**ApiResponseBoolean**](ApiResponseBoolean.md)

### Authorization

[bearerToken](../README.md#bearerToken)

### HTTP request headers

 - **Content-Type**: application/x-www-form-urlencoded
 - **Accept**: application/json

<a name="deleteById"></a>
# **deleteById**
> ApiResponseBoolean deleteById(referenceId, id)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiClient;
//import com.unified.api_client.invoker.ApiException;
//import com.unified.api_client.invoker.Configuration;
//import com.unified.api_client.invoker.auth.*;
//import com.unified.music.api_client.AdvertisementServicesApi;

ApiClient defaultClient = Configuration.getDefaultApiClient();

// Configure API key authorization: bearerToken
ApiKeyAuth bearerToken = (ApiKeyAuth) defaultClient.getAuthentication("bearerToken");
bearerToken.setApiKey("YOUR API KEY");
// Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
//bearerToken.setApiKeyPrefix("Token");

AdvertisementServicesApi apiInstance = new AdvertisementServicesApi();
String referenceId = "referenceId_example"; // String | 
Long id = 789L; // Long | 
try {
    ApiResponseBoolean result = apiInstance.deleteById(referenceId, id);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling AdvertisementServicesApi#deleteById");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **id** | **Long**|  |

### Return type

[**ApiResponseBoolean**](ApiResponseBoolean.md)

### Authorization

[bearerToken](../README.md#bearerToken)

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a name="disable"></a>
# **disable**
> ApiResponseBoolean disable(referenceId, id)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiClient;
//import com.unified.api_client.invoker.ApiException;
//import com.unified.api_client.invoker.Configuration;
//import com.unified.api_client.invoker.auth.*;
//import com.unified.music.api_client.AdvertisementServicesApi;

ApiClient defaultClient = Configuration.getDefaultApiClient();

// Configure API key authorization: bearerToken
ApiKeyAuth bearerToken = (ApiKeyAuth) defaultClient.getAuthentication("bearerToken");
bearerToken.setApiKey("YOUR API KEY");
// Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
//bearerToken.setApiKeyPrefix("Token");

AdvertisementServicesApi apiInstance = new AdvertisementServicesApi();
String referenceId = "referenceId_example"; // String | 
Long id = 789L; // Long | 
try {
    ApiResponseBoolean result = apiInstance.disable(referenceId, id);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling AdvertisementServicesApi#disable");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **id** | **Long**|  |

### Return type

[**ApiResponseBoolean**](ApiResponseBoolean.md)

### Authorization

[bearerToken](../README.md#bearerToken)

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a name="enable"></a>
# **enable**
> ApiResponseBoolean enable(referenceId, id)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiClient;
//import com.unified.api_client.invoker.ApiException;
//import com.unified.api_client.invoker.Configuration;
//import com.unified.api_client.invoker.auth.*;
//import com.unified.music.api_client.AdvertisementServicesApi;

ApiClient defaultClient = Configuration.getDefaultApiClient();

// Configure API key authorization: bearerToken
ApiKeyAuth bearerToken = (ApiKeyAuth) defaultClient.getAuthentication("bearerToken");
bearerToken.setApiKey("YOUR API KEY");
// Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
//bearerToken.setApiKeyPrefix("Token");

AdvertisementServicesApi apiInstance = new AdvertisementServicesApi();
String referenceId = "referenceId_example"; // String | 
Long id = 789L; // Long | 
try {
    ApiResponseBoolean result = apiInstance.enable(referenceId, id);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling AdvertisementServicesApi#enable");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **id** | **Long**|  |

### Return type

[**ApiResponseBoolean**](ApiResponseBoolean.md)

### Authorization

[bearerToken](../README.md#bearerToken)

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a name="getAll"></a>
# **getAll**
> ApiResponseApiPaginationAdvertisement getAll(referenceId, pageNumber, pageSize)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiClient;
//import com.unified.api_client.invoker.ApiException;
//import com.unified.api_client.invoker.Configuration;
//import com.unified.api_client.invoker.auth.*;
//import com.unified.music.api_client.AdvertisementServicesApi;

ApiClient defaultClient = Configuration.getDefaultApiClient();

// Configure API key authorization: bearerToken
ApiKeyAuth bearerToken = (ApiKeyAuth) defaultClient.getAuthentication("bearerToken");
bearerToken.setApiKey("YOUR API KEY");
// Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
//bearerToken.setApiKeyPrefix("Token");

AdvertisementServicesApi apiInstance = new AdvertisementServicesApi();
String referenceId = "referenceId_example"; // String | 
Integer pageNumber = 56; // Integer | 
Integer pageSize = 56; // Integer | 
try {
    ApiResponseApiPaginationAdvertisement result = apiInstance.getAll(referenceId, pageNumber, pageSize);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling AdvertisementServicesApi#getAll");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **pageNumber** | **Integer**|  | [optional]
 **pageSize** | **Integer**|  | [optional]

### Return type

[**ApiResponseApiPaginationAdvertisement**](ApiResponseApiPaginationAdvertisement.md)

### Authorization

[bearerToken](../README.md#bearerToken)

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a name="getByContentProviderId"></a>
# **getByContentProviderId**
> ApiResponseApiPaginationAdvertisement getByContentProviderId(referenceId, contentProviderId, pageNumber, pageSize)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiClient;
//import com.unified.api_client.invoker.ApiException;
//import com.unified.api_client.invoker.Configuration;
//import com.unified.api_client.invoker.auth.*;
//import com.unified.music.api_client.AdvertisementServicesApi;

ApiClient defaultClient = Configuration.getDefaultApiClient();

// Configure API key authorization: bearerToken
ApiKeyAuth bearerToken = (ApiKeyAuth) defaultClient.getAuthentication("bearerToken");
bearerToken.setApiKey("YOUR API KEY");
// Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
//bearerToken.setApiKeyPrefix("Token");

AdvertisementServicesApi apiInstance = new AdvertisementServicesApi();
String referenceId = "referenceId_example"; // String | 
Long contentProviderId = 789L; // Long | 
Integer pageNumber = 56; // Integer | 
Integer pageSize = 56; // Integer | 
try {
    ApiResponseApiPaginationAdvertisement result = apiInstance.getByContentProviderId(referenceId, contentProviderId, pageNumber, pageSize);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling AdvertisementServicesApi#getByContentProviderId");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **contentProviderId** | **Long**|  |
 **pageNumber** | **Integer**|  | [optional]
 **pageSize** | **Integer**|  | [optional]

### Return type

[**ApiResponseApiPaginationAdvertisement**](ApiResponseApiPaginationAdvertisement.md)

### Authorization

[bearerToken](../README.md#bearerToken)

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a name="getById"></a>
# **getById**
> ApiResponseAdvertisement getById(referenceId, id)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiClient;
//import com.unified.api_client.invoker.ApiException;
//import com.unified.api_client.invoker.Configuration;
//import com.unified.api_client.invoker.auth.*;
//import com.unified.music.api_client.AdvertisementServicesApi;

ApiClient defaultClient = Configuration.getDefaultApiClient();

// Configure API key authorization: bearerToken
ApiKeyAuth bearerToken = (ApiKeyAuth) defaultClient.getAuthentication("bearerToken");
bearerToken.setApiKey("YOUR API KEY");
// Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
//bearerToken.setApiKeyPrefix("Token");

AdvertisementServicesApi apiInstance = new AdvertisementServicesApi();
String referenceId = "referenceId_example"; // String | 
Long id = 789L; // Long | 
try {
    ApiResponseAdvertisement result = apiInstance.getById(referenceId, id);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling AdvertisementServicesApi#getById");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **id** | **Long**|  |

### Return type

[**ApiResponseAdvertisement**](ApiResponseAdvertisement.md)

### Authorization

[bearerToken](../README.md#bearerToken)

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a name="getByLinkedBundleId"></a>
# **getByLinkedBundleId**
> ApiResponseApiPaginationAdvertisement getByLinkedBundleId(referenceId, linkedBundleId, pageNumber, pageSize)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiClient;
//import com.unified.api_client.invoker.ApiException;
//import com.unified.api_client.invoker.Configuration;
//import com.unified.api_client.invoker.auth.*;
//import com.unified.music.api_client.AdvertisementServicesApi;

ApiClient defaultClient = Configuration.getDefaultApiClient();

// Configure API key authorization: bearerToken
ApiKeyAuth bearerToken = (ApiKeyAuth) defaultClient.getAuthentication("bearerToken");
bearerToken.setApiKey("YOUR API KEY");
// Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
//bearerToken.setApiKeyPrefix("Token");

AdvertisementServicesApi apiInstance = new AdvertisementServicesApi();
String referenceId = "referenceId_example"; // String | 
Long linkedBundleId = 789L; // Long | 
Integer pageNumber = 56; // Integer | 
Integer pageSize = 56; // Integer | 
try {
    ApiResponseApiPaginationAdvertisement result = apiInstance.getByLinkedBundleId(referenceId, linkedBundleId, pageNumber, pageSize);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling AdvertisementServicesApi#getByLinkedBundleId");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **linkedBundleId** | **Long**|  |
 **pageNumber** | **Integer**|  | [optional]
 **pageSize** | **Integer**|  | [optional]

### Return type

[**ApiResponseApiPaginationAdvertisement**](ApiResponseApiPaginationAdvertisement.md)

### Authorization

[bearerToken](../README.md#bearerToken)

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a name="getByLinkedContentId"></a>
# **getByLinkedContentId**
> ApiResponseApiPaginationAdvertisement getByLinkedContentId(referenceId, linkedContentId, pageNumber, pageSize)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiClient;
//import com.unified.api_client.invoker.ApiException;
//import com.unified.api_client.invoker.Configuration;
//import com.unified.api_client.invoker.auth.*;
//import com.unified.music.api_client.AdvertisementServicesApi;

ApiClient defaultClient = Configuration.getDefaultApiClient();

// Configure API key authorization: bearerToken
ApiKeyAuth bearerToken = (ApiKeyAuth) defaultClient.getAuthentication("bearerToken");
bearerToken.setApiKey("YOUR API KEY");
// Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
//bearerToken.setApiKeyPrefix("Token");

AdvertisementServicesApi apiInstance = new AdvertisementServicesApi();
String referenceId = "referenceId_example"; // String | 
Long linkedContentId = 789L; // Long | 
Integer pageNumber = 56; // Integer | 
Integer pageSize = 56; // Integer | 
try {
    ApiResponseApiPaginationAdvertisement result = apiInstance.getByLinkedContentId(referenceId, linkedContentId, pageNumber, pageSize);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling AdvertisementServicesApi#getByLinkedContentId");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **linkedContentId** | **Long**|  |
 **pageNumber** | **Integer**|  | [optional]
 **pageSize** | **Integer**|  | [optional]

### Return type

[**ApiResponseApiPaginationAdvertisement**](ApiResponseApiPaginationAdvertisement.md)

### Authorization

[bearerToken](../README.md#bearerToken)

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a name="getByTargetLanguageId"></a>
# **getByTargetLanguageId**
> ApiResponseApiPaginationAdvertisement getByTargetLanguageId(referenceId, targetLanguageId, pageNumber, pageSize)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiClient;
//import com.unified.api_client.invoker.ApiException;
//import com.unified.api_client.invoker.Configuration;
//import com.unified.api_client.invoker.auth.*;
//import com.unified.music.api_client.AdvertisementServicesApi;

ApiClient defaultClient = Configuration.getDefaultApiClient();

// Configure API key authorization: bearerToken
ApiKeyAuth bearerToken = (ApiKeyAuth) defaultClient.getAuthentication("bearerToken");
bearerToken.setApiKey("YOUR API KEY");
// Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
//bearerToken.setApiKeyPrefix("Token");

AdvertisementServicesApi apiInstance = new AdvertisementServicesApi();
String referenceId = "referenceId_example"; // String | 
Integer targetLanguageId = 56; // Integer | 
Integer pageNumber = 56; // Integer | 
Integer pageSize = 56; // Integer | 
try {
    ApiResponseApiPaginationAdvertisement result = apiInstance.getByTargetLanguageId(referenceId, targetLanguageId, pageNumber, pageSize);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling AdvertisementServicesApi#getByTargetLanguageId");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **targetLanguageId** | **Integer**|  |
 **pageNumber** | **Integer**|  | [optional]
 **pageSize** | **Integer**|  | [optional]

### Return type

[**ApiResponseApiPaginationAdvertisement**](ApiResponseApiPaginationAdvertisement.md)

### Authorization

[bearerToken](../README.md#bearerToken)

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a name="getFileById"></a>
# **getFileById**
> ApiResponseApiRawFileHolder getFileById(referenceId, id)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiClient;
//import com.unified.api_client.invoker.ApiException;
//import com.unified.api_client.invoker.Configuration;
//import com.unified.api_client.invoker.auth.*;
//import com.unified.music.api_client.AdvertisementServicesApi;

ApiClient defaultClient = Configuration.getDefaultApiClient();

// Configure API key authorization: bearerToken
ApiKeyAuth bearerToken = (ApiKeyAuth) defaultClient.getAuthentication("bearerToken");
bearerToken.setApiKey("YOUR API KEY");
// Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
//bearerToken.setApiKeyPrefix("Token");

AdvertisementServicesApi apiInstance = new AdvertisementServicesApi();
String referenceId = "referenceId_example"; // String | 
Long id = 789L; // Long | 
try {
    ApiResponseApiRawFileHolder result = apiInstance.getFileById(referenceId, id);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling AdvertisementServicesApi#getFileById");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **id** | **Long**|  |

### Return type

[**ApiResponseApiRawFileHolder**](ApiResponseApiRawFileHolder.md)

### Authorization

[bearerToken](../README.md#bearerToken)

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a name="insert"></a>
# **insert**
> ApiResponseBoolean insert(referenceId, name, contentProviderId, linkedBundleId, linkedContentId, targetLanguageId, serviceCodes, file, startSchedule, endSchedule, submittedBy)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiClient;
//import com.unified.api_client.invoker.ApiException;
//import com.unified.api_client.invoker.Configuration;
//import com.unified.api_client.invoker.auth.*;
//import com.unified.music.api_client.AdvertisementServicesApi;

ApiClient defaultClient = Configuration.getDefaultApiClient();

// Configure API key authorization: bearerToken
ApiKeyAuth bearerToken = (ApiKeyAuth) defaultClient.getAuthentication("bearerToken");
bearerToken.setApiKey("YOUR API KEY");
// Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
//bearerToken.setApiKeyPrefix("Token");

AdvertisementServicesApi apiInstance = new AdvertisementServicesApi();
String referenceId = "referenceId_example"; // String | 
String name = "name_example"; // String | 
Long contentProviderId = 789L; // Long | 
Long linkedBundleId = 789L; // Long | 
Long linkedContentId = 789L; // Long | 
Long targetLanguageId = 789L; // Long | 
String serviceCodes = "serviceCodes_example"; // String | 
File file = new File("/path/to/file.txt"); // File | 
String startSchedule = "startSchedule_example"; // String | format: yyyy-MM-dd
String endSchedule = "endSchedule_example"; // String | format: yyyy-MM-dd
String submittedBy = "submittedBy_example"; // String | 
try {
    ApiResponseBoolean result = apiInstance.insert(referenceId, name, contentProviderId, linkedBundleId, linkedContentId, targetLanguageId, serviceCodes, file, startSchedule, endSchedule, submittedBy);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling AdvertisementServicesApi#insert");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **name** | **String**|  | [optional]
 **contentProviderId** | **Long**|  | [optional]
 **linkedBundleId** | **Long**|  | [optional]
 **linkedContentId** | **Long**|  | [optional]
 **targetLanguageId** | **Long**|  | [optional]
 **serviceCodes** | **String**|  | [optional]
 **file** | **File**|  | [optional]
 **startSchedule** | **String**| format: yyyy-MM-dd | [optional]
 **endSchedule** | **String**| format: yyyy-MM-dd | [optional]
 **submittedBy** | **String**|  | [optional]

### Return type

[**ApiResponseBoolean**](ApiResponseBoolean.md)

### Authorization

[bearerToken](../README.md#bearerToken)

### HTTP request headers

 - **Content-Type**: multipart/form-data
 - **Accept**: application/json

<a name="reject"></a>
# **reject**
> ApiResponseBoolean reject(referenceId, id, reviewedBy, comment)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiClient;
//import com.unified.api_client.invoker.ApiException;
//import com.unified.api_client.invoker.Configuration;
//import com.unified.api_client.invoker.auth.*;
//import com.unified.music.api_client.AdvertisementServicesApi;

ApiClient defaultClient = Configuration.getDefaultApiClient();

// Configure API key authorization: bearerToken
ApiKeyAuth bearerToken = (ApiKeyAuth) defaultClient.getAuthentication("bearerToken");
bearerToken.setApiKey("YOUR API KEY");
// Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
//bearerToken.setApiKeyPrefix("Token");

AdvertisementServicesApi apiInstance = new AdvertisementServicesApi();
String referenceId = "referenceId_example"; // String | 
Long id = 789L; // Long | 
String reviewedBy = "reviewedBy_example"; // String | 
String comment = "comment_example"; // String | 
try {
    ApiResponseBoolean result = apiInstance.reject(referenceId, id, reviewedBy, comment);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling AdvertisementServicesApi#reject");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **id** | **Long**|  |
 **reviewedBy** | **String**|  | [optional]
 **comment** | **String**|  | [optional]

### Return type

[**ApiResponseBoolean**](ApiResponseBoolean.md)

### Authorization

[bearerToken](../README.md#bearerToken)

### HTTP request headers

 - **Content-Type**: application/x-www-form-urlencoded
 - **Accept**: application/json

<a name="validateContentProviderId"></a>
# **validateContentProviderId**
> ApiResponseBoolean validateContentProviderId(referenceId, contentProviderId)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiClient;
//import com.unified.api_client.invoker.ApiException;
//import com.unified.api_client.invoker.Configuration;
//import com.unified.api_client.invoker.auth.*;
//import com.unified.music.api_client.AdvertisementServicesApi;

ApiClient defaultClient = Configuration.getDefaultApiClient();

// Configure API key authorization: bearerToken
ApiKeyAuth bearerToken = (ApiKeyAuth) defaultClient.getAuthentication("bearerToken");
bearerToken.setApiKey("YOUR API KEY");
// Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
//bearerToken.setApiKeyPrefix("Token");

AdvertisementServicesApi apiInstance = new AdvertisementServicesApi();
String referenceId = "referenceId_example"; // String | 
Long contentProviderId = 789L; // Long | 
try {
    ApiResponseBoolean result = apiInstance.validateContentProviderId(referenceId, contentProviderId);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling AdvertisementServicesApi#validateContentProviderId");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **contentProviderId** | **Long**|  | [optional]

### Return type

[**ApiResponseBoolean**](ApiResponseBoolean.md)

### Authorization

[bearerToken](../README.md#bearerToken)

### HTTP request headers

 - **Content-Type**: application/x-www-form-urlencoded
 - **Accept**: application/json

<a name="validateEndSchedule"></a>
# **validateEndSchedule**
> ApiResponseBoolean validateEndSchedule(referenceId, endSchedule)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiClient;
//import com.unified.api_client.invoker.ApiException;
//import com.unified.api_client.invoker.Configuration;
//import com.unified.api_client.invoker.auth.*;
//import com.unified.music.api_client.AdvertisementServicesApi;

ApiClient defaultClient = Configuration.getDefaultApiClient();

// Configure API key authorization: bearerToken
ApiKeyAuth bearerToken = (ApiKeyAuth) defaultClient.getAuthentication("bearerToken");
bearerToken.setApiKey("YOUR API KEY");
// Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
//bearerToken.setApiKeyPrefix("Token");

AdvertisementServicesApi apiInstance = new AdvertisementServicesApi();
String referenceId = "referenceId_example"; // String | 
String endSchedule = "endSchedule_example"; // String | format: yyyy-MM-dd
try {
    ApiResponseBoolean result = apiInstance.validateEndSchedule(referenceId, endSchedule);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling AdvertisementServicesApi#validateEndSchedule");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **endSchedule** | **String**| format: yyyy-MM-dd | [optional]

### Return type

[**ApiResponseBoolean**](ApiResponseBoolean.md)

### Authorization

[bearerToken](../README.md#bearerToken)

### HTTP request headers

 - **Content-Type**: application/x-www-form-urlencoded
 - **Accept**: application/json

<a name="validateFile"></a>
# **validateFile**
> ApiResponseBoolean validateFile(referenceId, file)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiClient;
//import com.unified.api_client.invoker.ApiException;
//import com.unified.api_client.invoker.Configuration;
//import com.unified.api_client.invoker.auth.*;
//import com.unified.music.api_client.AdvertisementServicesApi;

ApiClient defaultClient = Configuration.getDefaultApiClient();

// Configure API key authorization: bearerToken
ApiKeyAuth bearerToken = (ApiKeyAuth) defaultClient.getAuthentication("bearerToken");
bearerToken.setApiKey("YOUR API KEY");
// Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
//bearerToken.setApiKeyPrefix("Token");

AdvertisementServicesApi apiInstance = new AdvertisementServicesApi();
String referenceId = "referenceId_example"; // String | 
File file = new File("/path/to/file.txt"); // File | 
try {
    ApiResponseBoolean result = apiInstance.validateFile(referenceId, file);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling AdvertisementServicesApi#validateFile");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **file** | **File**|  | [optional]

### Return type

[**ApiResponseBoolean**](ApiResponseBoolean.md)

### Authorization

[bearerToken](../README.md#bearerToken)

### HTTP request headers

 - **Content-Type**: multipart/form-data
 - **Accept**: application/json

<a name="validateLinkedBundleId"></a>
# **validateLinkedBundleId**
> ApiResponseBoolean validateLinkedBundleId(referenceId, linkedBundleId)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiClient;
//import com.unified.api_client.invoker.ApiException;
//import com.unified.api_client.invoker.Configuration;
//import com.unified.api_client.invoker.auth.*;
//import com.unified.music.api_client.AdvertisementServicesApi;

ApiClient defaultClient = Configuration.getDefaultApiClient();

// Configure API key authorization: bearerToken
ApiKeyAuth bearerToken = (ApiKeyAuth) defaultClient.getAuthentication("bearerToken");
bearerToken.setApiKey("YOUR API KEY");
// Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
//bearerToken.setApiKeyPrefix("Token");

AdvertisementServicesApi apiInstance = new AdvertisementServicesApi();
String referenceId = "referenceId_example"; // String | 
Long linkedBundleId = 789L; // Long | 
try {
    ApiResponseBoolean result = apiInstance.validateLinkedBundleId(referenceId, linkedBundleId);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling AdvertisementServicesApi#validateLinkedBundleId");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **linkedBundleId** | **Long**|  | [optional]

### Return type

[**ApiResponseBoolean**](ApiResponseBoolean.md)

### Authorization

[bearerToken](../README.md#bearerToken)

### HTTP request headers

 - **Content-Type**: application/x-www-form-urlencoded
 - **Accept**: application/json

<a name="validateLinkedContentId"></a>
# **validateLinkedContentId**
> ApiResponseBoolean validateLinkedContentId(referenceId, linkedContentId)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiClient;
//import com.unified.api_client.invoker.ApiException;
//import com.unified.api_client.invoker.Configuration;
//import com.unified.api_client.invoker.auth.*;
//import com.unified.music.api_client.AdvertisementServicesApi;

ApiClient defaultClient = Configuration.getDefaultApiClient();

// Configure API key authorization: bearerToken
ApiKeyAuth bearerToken = (ApiKeyAuth) defaultClient.getAuthentication("bearerToken");
bearerToken.setApiKey("YOUR API KEY");
// Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
//bearerToken.setApiKeyPrefix("Token");

AdvertisementServicesApi apiInstance = new AdvertisementServicesApi();
String referenceId = "referenceId_example"; // String | 
Long linkedContentId = 789L; // Long | 
try {
    ApiResponseBoolean result = apiInstance.validateLinkedContentId(referenceId, linkedContentId);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling AdvertisementServicesApi#validateLinkedContentId");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **linkedContentId** | **Long**|  | [optional]

### Return type

[**ApiResponseBoolean**](ApiResponseBoolean.md)

### Authorization

[bearerToken](../README.md#bearerToken)

### HTTP request headers

 - **Content-Type**: application/x-www-form-urlencoded
 - **Accept**: application/json

<a name="validateName"></a>
# **validateName**
> ApiResponseBoolean validateName(referenceId, name)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiClient;
//import com.unified.api_client.invoker.ApiException;
//import com.unified.api_client.invoker.Configuration;
//import com.unified.api_client.invoker.auth.*;
//import com.unified.music.api_client.AdvertisementServicesApi;

ApiClient defaultClient = Configuration.getDefaultApiClient();

// Configure API key authorization: bearerToken
ApiKeyAuth bearerToken = (ApiKeyAuth) defaultClient.getAuthentication("bearerToken");
bearerToken.setApiKey("YOUR API KEY");
// Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
//bearerToken.setApiKeyPrefix("Token");

AdvertisementServicesApi apiInstance = new AdvertisementServicesApi();
String referenceId = "referenceId_example"; // String | 
String name = "name_example"; // String | 
try {
    ApiResponseBoolean result = apiInstance.validateName(referenceId, name);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling AdvertisementServicesApi#validateName");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **name** | **String**|  | [optional]

### Return type

[**ApiResponseBoolean**](ApiResponseBoolean.md)

### Authorization

[bearerToken](../README.md#bearerToken)

### HTTP request headers

 - **Content-Type**: application/x-www-form-urlencoded
 - **Accept**: application/json

<a name="validateServiceCodes"></a>
# **validateServiceCodes**
> ApiResponseBoolean validateServiceCodes(referenceId, serviceCodes)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiClient;
//import com.unified.api_client.invoker.ApiException;
//import com.unified.api_client.invoker.Configuration;
//import com.unified.api_client.invoker.auth.*;
//import com.unified.music.api_client.AdvertisementServicesApi;

ApiClient defaultClient = Configuration.getDefaultApiClient();

// Configure API key authorization: bearerToken
ApiKeyAuth bearerToken = (ApiKeyAuth) defaultClient.getAuthentication("bearerToken");
bearerToken.setApiKey("YOUR API KEY");
// Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
//bearerToken.setApiKeyPrefix("Token");

AdvertisementServicesApi apiInstance = new AdvertisementServicesApi();
String referenceId = "referenceId_example"; // String | 
String serviceCodes = "serviceCodes_example"; // String | 
try {
    ApiResponseBoolean result = apiInstance.validateServiceCodes(referenceId, serviceCodes);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling AdvertisementServicesApi#validateServiceCodes");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **serviceCodes** | **String**|  | [optional]

### Return type

[**ApiResponseBoolean**](ApiResponseBoolean.md)

### Authorization

[bearerToken](../README.md#bearerToken)

### HTTP request headers

 - **Content-Type**: application/x-www-form-urlencoded
 - **Accept**: application/json

<a name="validateStartSchedule"></a>
# **validateStartSchedule**
> ApiResponseBoolean validateStartSchedule(referenceId, startSchedule)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiClient;
//import com.unified.api_client.invoker.ApiException;
//import com.unified.api_client.invoker.Configuration;
//import com.unified.api_client.invoker.auth.*;
//import com.unified.music.api_client.AdvertisementServicesApi;

ApiClient defaultClient = Configuration.getDefaultApiClient();

// Configure API key authorization: bearerToken
ApiKeyAuth bearerToken = (ApiKeyAuth) defaultClient.getAuthentication("bearerToken");
bearerToken.setApiKey("YOUR API KEY");
// Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
//bearerToken.setApiKeyPrefix("Token");

AdvertisementServicesApi apiInstance = new AdvertisementServicesApi();
String referenceId = "referenceId_example"; // String | 
String startSchedule = "startSchedule_example"; // String | format: yyyy-MM-dd
try {
    ApiResponseBoolean result = apiInstance.validateStartSchedule(referenceId, startSchedule);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling AdvertisementServicesApi#validateStartSchedule");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **startSchedule** | **String**| format: yyyy-MM-dd | [optional]

### Return type

[**ApiResponseBoolean**](ApiResponseBoolean.md)

### Authorization

[bearerToken](../README.md#bearerToken)

### HTTP request headers

 - **Content-Type**: application/x-www-form-urlencoded
 - **Accept**: application/json

<a name="validateTargetLanguageId"></a>
# **validateTargetLanguageId**
> ApiResponseBoolean validateTargetLanguageId(referenceId, targetLanguageId)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiClient;
//import com.unified.api_client.invoker.ApiException;
//import com.unified.api_client.invoker.Configuration;
//import com.unified.api_client.invoker.auth.*;
//import com.unified.music.api_client.AdvertisementServicesApi;

ApiClient defaultClient = Configuration.getDefaultApiClient();

// Configure API key authorization: bearerToken
ApiKeyAuth bearerToken = (ApiKeyAuth) defaultClient.getAuthentication("bearerToken");
bearerToken.setApiKey("YOUR API KEY");
// Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
//bearerToken.setApiKeyPrefix("Token");

AdvertisementServicesApi apiInstance = new AdvertisementServicesApi();
String referenceId = "referenceId_example"; // String | 
Long targetLanguageId = 789L; // Long | 
try {
    ApiResponseBoolean result = apiInstance.validateTargetLanguageId(referenceId, targetLanguageId);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling AdvertisementServicesApi#validateTargetLanguageId");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **targetLanguageId** | **Long**|  | [optional]

### Return type

[**ApiResponseBoolean**](ApiResponseBoolean.md)

### Authorization

[bearerToken](../README.md#bearerToken)

### HTTP request headers

 - **Content-Type**: application/x-www-form-urlencoded
 - **Accept**: application/json

