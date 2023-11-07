# PriceServicesApi

All URIs are relative to *http://localhost/music-suite*

Method | HTTP request | Description
------------- | ------------- | -------------
[**deleteById**](PriceServicesApi.md#deleteById) | **DELETE** /price/{id} | 
[**disable**](PriceServicesApi.md#disable) | **PUT** /price/{id}/disable | 
[**enable**](PriceServicesApi.md#enable) | **PUT** /price/{id}/enable | 
[**getAll**](PriceServicesApi.md#getAll) | **GET** /price/all | 
[**getById**](PriceServicesApi.md#getById) | **GET** /price/{id} | 
[**insert**](PriceServicesApi.md#insert) | **POST** /price | 
[**update**](PriceServicesApi.md#update) | **PUT** /price/{id} | 
[**validateInsert**](PriceServicesApi.md#validateInsert) | **POST** /price/validate | 
[**validateUpdate**](PriceServicesApi.md#validateUpdate) | **PUT** /price/{id}/validate | 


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
//import com.unified.music.api_client.PriceServicesApi;

ApiClient defaultClient = Configuration.getDefaultApiClient();

// Configure API key authorization: bearerToken
ApiKeyAuth bearerToken = (ApiKeyAuth) defaultClient.getAuthentication("bearerToken");
bearerToken.setApiKey("YOUR API KEY");
// Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
//bearerToken.setApiKeyPrefix("Token");

PriceServicesApi apiInstance = new PriceServicesApi();
String referenceId = "referenceId_example"; // String | 
Integer id = 56; // Integer | 
try {
    ApiResponseBoolean result = apiInstance.deleteById(referenceId, id);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling PriceServicesApi#deleteById");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **id** | **Integer**|  |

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
//import com.unified.music.api_client.PriceServicesApi;

ApiClient defaultClient = Configuration.getDefaultApiClient();

// Configure API key authorization: bearerToken
ApiKeyAuth bearerToken = (ApiKeyAuth) defaultClient.getAuthentication("bearerToken");
bearerToken.setApiKey("YOUR API KEY");
// Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
//bearerToken.setApiKeyPrefix("Token");

PriceServicesApi apiInstance = new PriceServicesApi();
String referenceId = "referenceId_example"; // String | 
Integer id = 56; // Integer | 
try {
    ApiResponseBoolean result = apiInstance.disable(referenceId, id);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling PriceServicesApi#disable");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **id** | **Integer**|  |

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
//import com.unified.music.api_client.PriceServicesApi;

ApiClient defaultClient = Configuration.getDefaultApiClient();

// Configure API key authorization: bearerToken
ApiKeyAuth bearerToken = (ApiKeyAuth) defaultClient.getAuthentication("bearerToken");
bearerToken.setApiKey("YOUR API KEY");
// Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
//bearerToken.setApiKeyPrefix("Token");

PriceServicesApi apiInstance = new PriceServicesApi();
String referenceId = "referenceId_example"; // String | 
Integer id = 56; // Integer | 
try {
    ApiResponseBoolean result = apiInstance.enable(referenceId, id);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling PriceServicesApi#enable");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **id** | **Integer**|  |

### Return type

[**ApiResponseBoolean**](ApiResponseBoolean.md)

### Authorization

[bearerToken](../README.md#bearerToken)

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a name="getAll"></a>
# **getAll**
> ApiResponseApiPaginationPrice getAll(referenceId, pageNumber, pageSize)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiClient;
//import com.unified.api_client.invoker.ApiException;
//import com.unified.api_client.invoker.Configuration;
//import com.unified.api_client.invoker.auth.*;
//import com.unified.music.api_client.PriceServicesApi;

ApiClient defaultClient = Configuration.getDefaultApiClient();

// Configure API key authorization: bearerToken
ApiKeyAuth bearerToken = (ApiKeyAuth) defaultClient.getAuthentication("bearerToken");
bearerToken.setApiKey("YOUR API KEY");
// Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
//bearerToken.setApiKeyPrefix("Token");

PriceServicesApi apiInstance = new PriceServicesApi();
String referenceId = "referenceId_example"; // String | 
Integer pageNumber = 56; // Integer | 
Integer pageSize = 56; // Integer | 
try {
    ApiResponseApiPaginationPrice result = apiInstance.getAll(referenceId, pageNumber, pageSize);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling PriceServicesApi#getAll");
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

[**ApiResponseApiPaginationPrice**](ApiResponseApiPaginationPrice.md)

### Authorization

[bearerToken](../README.md#bearerToken)

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a name="getById"></a>
# **getById**
> ApiResponsePrice getById(referenceId, id)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiClient;
//import com.unified.api_client.invoker.ApiException;
//import com.unified.api_client.invoker.Configuration;
//import com.unified.api_client.invoker.auth.*;
//import com.unified.music.api_client.PriceServicesApi;

ApiClient defaultClient = Configuration.getDefaultApiClient();

// Configure API key authorization: bearerToken
ApiKeyAuth bearerToken = (ApiKeyAuth) defaultClient.getAuthentication("bearerToken");
bearerToken.setApiKey("YOUR API KEY");
// Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
//bearerToken.setApiKeyPrefix("Token");

PriceServicesApi apiInstance = new PriceServicesApi();
String referenceId = "referenceId_example"; // String | 
Integer id = 56; // Integer | 
try {
    ApiResponsePrice result = apiInstance.getById(referenceId, id);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling PriceServicesApi#getById");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **id** | **Integer**|  |

### Return type

[**ApiResponsePrice**](ApiResponsePrice.md)

### Authorization

[bearerToken](../README.md#bearerToken)

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a name="insert"></a>
# **insert**
> ApiResponseBoolean insert(referenceId, name, description, value, externalId)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiClient;
//import com.unified.api_client.invoker.ApiException;
//import com.unified.api_client.invoker.Configuration;
//import com.unified.api_client.invoker.auth.*;
//import com.unified.music.api_client.PriceServicesApi;

ApiClient defaultClient = Configuration.getDefaultApiClient();

// Configure API key authorization: bearerToken
ApiKeyAuth bearerToken = (ApiKeyAuth) defaultClient.getAuthentication("bearerToken");
bearerToken.setApiKey("YOUR API KEY");
// Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
//bearerToken.setApiKeyPrefix("Token");

PriceServicesApi apiInstance = new PriceServicesApi();
String referenceId = "referenceId_example"; // String | 
String name = "name_example"; // String | 
String description = "description_example"; // String | 
Integer value = 56; // Integer | Value in cents
String externalId = "externalId_example"; // String | 
try {
    ApiResponseBoolean result = apiInstance.insert(referenceId, name, description, value, externalId);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling PriceServicesApi#insert");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **name** | **String**|  | [optional]
 **description** | **String**|  | [optional]
 **value** | **Integer**| Value in cents | [optional]
 **externalId** | **String**|  | [optional]

### Return type

[**ApiResponseBoolean**](ApiResponseBoolean.md)

### Authorization

[bearerToken](../README.md#bearerToken)

### HTTP request headers

 - **Content-Type**: application/x-www-form-urlencoded
 - **Accept**: application/json

<a name="update"></a>
# **update**
> ApiResponseBoolean update(referenceId, id, name, description, value, externalId)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiClient;
//import com.unified.api_client.invoker.ApiException;
//import com.unified.api_client.invoker.Configuration;
//import com.unified.api_client.invoker.auth.*;
//import com.unified.music.api_client.PriceServicesApi;

ApiClient defaultClient = Configuration.getDefaultApiClient();

// Configure API key authorization: bearerToken
ApiKeyAuth bearerToken = (ApiKeyAuth) defaultClient.getAuthentication("bearerToken");
bearerToken.setApiKey("YOUR API KEY");
// Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
//bearerToken.setApiKeyPrefix("Token");

PriceServicesApi apiInstance = new PriceServicesApi();
String referenceId = "referenceId_example"; // String | 
Integer id = 56; // Integer | 
String name = "name_example"; // String | 
String description = "description_example"; // String | 
Integer value = 56; // Integer | Value in cents
String externalId = "externalId_example"; // String | 
try {
    ApiResponseBoolean result = apiInstance.update(referenceId, id, name, description, value, externalId);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling PriceServicesApi#update");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **id** | **Integer**|  |
 **name** | **String**|  | [optional]
 **description** | **String**|  | [optional]
 **value** | **Integer**| Value in cents | [optional]
 **externalId** | **String**|  | [optional]

### Return type

[**ApiResponseBoolean**](ApiResponseBoolean.md)

### Authorization

[bearerToken](../README.md#bearerToken)

### HTTP request headers

 - **Content-Type**: application/x-www-form-urlencoded
 - **Accept**: application/json

<a name="validateInsert"></a>
# **validateInsert**
> ApiResponseBoolean validateInsert(referenceId, name, description, value, externalId)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiClient;
//import com.unified.api_client.invoker.ApiException;
//import com.unified.api_client.invoker.Configuration;
//import com.unified.api_client.invoker.auth.*;
//import com.unified.music.api_client.PriceServicesApi;

ApiClient defaultClient = Configuration.getDefaultApiClient();

// Configure API key authorization: bearerToken
ApiKeyAuth bearerToken = (ApiKeyAuth) defaultClient.getAuthentication("bearerToken");
bearerToken.setApiKey("YOUR API KEY");
// Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
//bearerToken.setApiKeyPrefix("Token");

PriceServicesApi apiInstance = new PriceServicesApi();
String referenceId = "referenceId_example"; // String | 
String name = "name_example"; // String | 
String description = "description_example"; // String | 
Integer value = 56; // Integer | Value in cents
String externalId = "externalId_example"; // String | 
try {
    ApiResponseBoolean result = apiInstance.validateInsert(referenceId, name, description, value, externalId);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling PriceServicesApi#validateInsert");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **name** | **String**|  | [optional]
 **description** | **String**|  | [optional]
 **value** | **Integer**| Value in cents | [optional]
 **externalId** | **String**|  | [optional]

### Return type

[**ApiResponseBoolean**](ApiResponseBoolean.md)

### Authorization

[bearerToken](../README.md#bearerToken)

### HTTP request headers

 - **Content-Type**: application/x-www-form-urlencoded
 - **Accept**: application/json

<a name="validateUpdate"></a>
# **validateUpdate**
> ApiResponseBoolean validateUpdate(referenceId, id, name, description, value, externalId)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiClient;
//import com.unified.api_client.invoker.ApiException;
//import com.unified.api_client.invoker.Configuration;
//import com.unified.api_client.invoker.auth.*;
//import com.unified.music.api_client.PriceServicesApi;

ApiClient defaultClient = Configuration.getDefaultApiClient();

// Configure API key authorization: bearerToken
ApiKeyAuth bearerToken = (ApiKeyAuth) defaultClient.getAuthentication("bearerToken");
bearerToken.setApiKey("YOUR API KEY");
// Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
//bearerToken.setApiKeyPrefix("Token");

PriceServicesApi apiInstance = new PriceServicesApi();
String referenceId = "referenceId_example"; // String | 
Long id = 789L; // Long | 
String name = "name_example"; // String | 
String description = "description_example"; // String | 
Integer value = 56; // Integer | Value in cents
String externalId = "externalId_example"; // String | 
try {
    ApiResponseBoolean result = apiInstance.validateUpdate(referenceId, id, name, description, value, externalId);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling PriceServicesApi#validateUpdate");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **id** | **Long**|  |
 **name** | **String**|  | [optional]
 **description** | **String**|  | [optional]
 **value** | **Integer**| Value in cents | [optional]
 **externalId** | **String**|  | [optional]

### Return type

[**ApiResponseBoolean**](ApiResponseBoolean.md)

### Authorization

[bearerToken](../README.md#bearerToken)

### HTTP request headers

 - **Content-Type**: application/x-www-form-urlencoded
 - **Accept**: application/json

