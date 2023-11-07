# CuratedListBundleServicesApi

All URIs are relative to *http://localhost/music-suite*

Method | HTTP request | Description
------------- | ------------- | -------------
[**getById**](CuratedListBundleServicesApi.md#getById) | **GET** /curated-list-bundle/{id} | 
[**getFiltered**](CuratedListBundleServicesApi.md#getFiltered) | **GET** /curated-list-bundle/filter | 
[**insert**](CuratedListBundleServicesApi.md#insert) | **POST** /curated-list-bundle | 
[**reorderBundles**](CuratedListBundleServicesApi.md#reorderBundles) | **POST** /curated-list-bundle/reorder-bundles | 
[**toggleOnOffShelf**](CuratedListBundleServicesApi.md#toggleOnOffShelf) | **PUT** /curated-list-bundle/off-shelf | 


<a name="getById"></a>
# **getById**
> ApiResponseCuratedListOfBundles getById(referenceId, id)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiClient;
//import com.unified.api_client.invoker.ApiException;
//import com.unified.api_client.invoker.Configuration;
//import com.unified.api_client.invoker.auth.*;
//import com.unified.music.api_client.CuratedListBundleServicesApi;

ApiClient defaultClient = Configuration.getDefaultApiClient();

// Configure API key authorization: bearerToken
ApiKeyAuth bearerToken = (ApiKeyAuth) defaultClient.getAuthentication("bearerToken");
bearerToken.setApiKey("YOUR API KEY");
// Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
//bearerToken.setApiKeyPrefix("Token");

CuratedListBundleServicesApi apiInstance = new CuratedListBundleServicesApi();
String referenceId = "referenceId_example"; // String | 
Long id = 789L; // Long | 
try {
    ApiResponseCuratedListOfBundles result = apiInstance.getById(referenceId, id);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling CuratedListBundleServicesApi#getById");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **id** | **Long**|  |

### Return type

[**ApiResponseCuratedListOfBundles**](ApiResponseCuratedListOfBundles.md)

### Authorization

[bearerToken](../README.md#bearerToken)

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a name="getFiltered"></a>
# **getFiltered**
> ApiResponseApiPaginationCuratedListOfBundles getFiltered(referenceId, show, keyword, pageNumber, pageSize)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiClient;
//import com.unified.api_client.invoker.ApiException;
//import com.unified.api_client.invoker.Configuration;
//import com.unified.api_client.invoker.auth.*;
//import com.unified.music.api_client.CuratedListBundleServicesApi;

ApiClient defaultClient = Configuration.getDefaultApiClient();

// Configure API key authorization: bearerToken
ApiKeyAuth bearerToken = (ApiKeyAuth) defaultClient.getAuthentication("bearerToken");
bearerToken.setApiKey("YOUR API KEY");
// Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
//bearerToken.setApiKeyPrefix("Token");

CuratedListBundleServicesApi apiInstance = new CuratedListBundleServicesApi();
String referenceId = "referenceId_example"; // String | 
Boolean show = true; // Boolean | 
String keyword = "keyword_example"; // String | 
Integer pageNumber = 56; // Integer | 
Integer pageSize = 56; // Integer | 
try {
    ApiResponseApiPaginationCuratedListOfBundles result = apiInstance.getFiltered(referenceId, show, keyword, pageNumber, pageSize);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling CuratedListBundleServicesApi#getFiltered");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **show** | **Boolean**|  | [optional]
 **keyword** | **String**|  | [optional]
 **pageNumber** | **Integer**|  | [optional]
 **pageSize** | **Integer**|  | [optional]

### Return type

[**ApiResponseApiPaginationCuratedListOfBundles**](ApiResponseApiPaginationCuratedListOfBundles.md)

### Authorization

[bearerToken](../README.md#bearerToken)

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a name="insert"></a>
# **insert**
> ApiResponseLong insert(referenceId, name, description, show, lastModifiedBy, createdBy, approvedBy, remark1, remark2, remark3, remark4, remark5)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiClient;
//import com.unified.api_client.invoker.ApiException;
//import com.unified.api_client.invoker.Configuration;
//import com.unified.api_client.invoker.auth.*;
//import com.unified.music.api_client.CuratedListBundleServicesApi;

ApiClient defaultClient = Configuration.getDefaultApiClient();

// Configure API key authorization: bearerToken
ApiKeyAuth bearerToken = (ApiKeyAuth) defaultClient.getAuthentication("bearerToken");
bearerToken.setApiKey("YOUR API KEY");
// Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
//bearerToken.setApiKeyPrefix("Token");

CuratedListBundleServicesApi apiInstance = new CuratedListBundleServicesApi();
String referenceId = "referenceId_example"; // String | 
String name = "name_example"; // String | 
String description = "description_example"; // String | 
Boolean show = true; // Boolean | 
String lastModifiedBy = "lastModifiedBy_example"; // String | 
String createdBy = "createdBy_example"; // String | 
String approvedBy = "approvedBy_example"; // String | 
String remark1 = "remark1_example"; // String | 
String remark2 = "remark2_example"; // String | 
String remark3 = "remark3_example"; // String | 
String remark4 = "remark4_example"; // String | 
String remark5 = "remark5_example"; // String | 
try {
    ApiResponseLong result = apiInstance.insert(referenceId, name, description, show, lastModifiedBy, createdBy, approvedBy, remark1, remark2, remark3, remark4, remark5);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling CuratedListBundleServicesApi#insert");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **name** | **String**|  |
 **description** | **String**|  | [optional]
 **show** | **Boolean**|  | [optional]
 **lastModifiedBy** | **String**|  | [optional]
 **createdBy** | **String**|  | [optional]
 **approvedBy** | **String**|  | [optional]
 **remark1** | **String**|  | [optional]
 **remark2** | **String**|  | [optional]
 **remark3** | **String**|  | [optional]
 **remark4** | **String**|  | [optional]
 **remark5** | **String**|  | [optional]

### Return type

[**ApiResponseLong**](ApiResponseLong.md)

### Authorization

[bearerToken](../README.md#bearerToken)

### HTTP request headers

 - **Content-Type**: application/x-www-form-urlencoded
 - **Accept**: application/json

<a name="reorderBundles"></a>
# **reorderBundles**
> ApiResponseBoolean reorderBundles(referenceId, curatedListofBundlesId, listOfBundleIds)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiClient;
//import com.unified.api_client.invoker.ApiException;
//import com.unified.api_client.invoker.Configuration;
//import com.unified.api_client.invoker.auth.*;
//import com.unified.music.api_client.CuratedListBundleServicesApi;

ApiClient defaultClient = Configuration.getDefaultApiClient();

// Configure API key authorization: bearerToken
ApiKeyAuth bearerToken = (ApiKeyAuth) defaultClient.getAuthentication("bearerToken");
bearerToken.setApiKey("YOUR API KEY");
// Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
//bearerToken.setApiKeyPrefix("Token");

CuratedListBundleServicesApi apiInstance = new CuratedListBundleServicesApi();
String referenceId = "referenceId_example"; // String | 
Long curatedListofBundlesId = 789L; // Long | 
String listOfBundleIds = "listOfBundleIds_example"; // String | 
try {
    ApiResponseBoolean result = apiInstance.reorderBundles(referenceId, curatedListofBundlesId, listOfBundleIds);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling CuratedListBundleServicesApi#reorderBundles");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **curatedListofBundlesId** | **Long**|  |
 **listOfBundleIds** | **String**|  |

### Return type

[**ApiResponseBoolean**](ApiResponseBoolean.md)

### Authorization

[bearerToken](../README.md#bearerToken)

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json

<a name="toggleOnOffShelf"></a>
# **toggleOnOffShelf**
> ApiResponseBoolean toggleOnOffShelf(id, show, referenceId)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiClient;
//import com.unified.api_client.invoker.ApiException;
//import com.unified.api_client.invoker.Configuration;
//import com.unified.api_client.invoker.auth.*;
//import com.unified.music.api_client.CuratedListBundleServicesApi;

ApiClient defaultClient = Configuration.getDefaultApiClient();

// Configure API key authorization: bearerToken
ApiKeyAuth bearerToken = (ApiKeyAuth) defaultClient.getAuthentication("bearerToken");
bearerToken.setApiKey("YOUR API KEY");
// Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
//bearerToken.setApiKeyPrefix("Token");

CuratedListBundleServicesApi apiInstance = new CuratedListBundleServicesApi();
Long id = 789L; // Long | 
Boolean show = true; // Boolean | 
String referenceId = "referenceId_example"; // String | 
try {
    ApiResponseBoolean result = apiInstance.toggleOnOffShelf(id, show, referenceId);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling CuratedListBundleServicesApi#toggleOnOffShelf");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **id** | **Long**|  |
 **show** | **Boolean**|  |
 **referenceId** | **String**|  | [optional]

### Return type

[**ApiResponseBoolean**](ApiResponseBoolean.md)

### Authorization

[bearerToken](../README.md#bearerToken)

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

