# ServiceApi

All URIs are relative to *http://localhost/music-suite*

Method | HTTP request | Description
------------- | ------------- | -------------
[**getAll**](ServiceApi.md#getAll) | **GET** /services/all | 
[**getByContentId**](ServiceApi.md#getByContentId) | **GET** /services/{contentId} | 


<a name="getAll"></a>
# **getAll**
> ApiResponseApiPaginationService getAll(referenceId, pageNumber, pageSize)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiClient;
//import com.unified.api_client.invoker.ApiException;
//import com.unified.api_client.invoker.Configuration;
//import com.unified.api_client.invoker.auth.*;
//import com.unified.music.api_client.ServiceApi;

ApiClient defaultClient = Configuration.getDefaultApiClient();

// Configure API key authorization: bearerToken
ApiKeyAuth bearerToken = (ApiKeyAuth) defaultClient.getAuthentication("bearerToken");
bearerToken.setApiKey("YOUR API KEY");
// Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
//bearerToken.setApiKeyPrefix("Token");

ServiceApi apiInstance = new ServiceApi();
String referenceId = "referenceId_example"; // String | 
Integer pageNumber = 56; // Integer | 
Integer pageSize = 56; // Integer | 
try {
    ApiResponseApiPaginationService result = apiInstance.getAll(referenceId, pageNumber, pageSize);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling ServiceApi#getAll");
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

[**ApiResponseApiPaginationService**](ApiResponseApiPaginationService.md)

### Authorization

[bearerToken](../README.md#bearerToken)

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a name="getByContentId"></a>
# **getByContentId**
> ApiResponseListService getByContentId(referenceId, contentId)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiClient;
//import com.unified.api_client.invoker.ApiException;
//import com.unified.api_client.invoker.Configuration;
//import com.unified.api_client.invoker.auth.*;
//import com.unified.music.api_client.ServiceApi;

ApiClient defaultClient = Configuration.getDefaultApiClient();

// Configure API key authorization: bearerToken
ApiKeyAuth bearerToken = (ApiKeyAuth) defaultClient.getAuthentication("bearerToken");
bearerToken.setApiKey("YOUR API KEY");
// Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
//bearerToken.setApiKeyPrefix("Token");

ServiceApi apiInstance = new ServiceApi();
String referenceId = "referenceId_example"; // String | 
Long contentId = 789L; // Long | filter by contentId
try {
    ApiResponseListService result = apiInstance.getByContentId(referenceId, contentId);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling ServiceApi#getByContentId");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **contentId** | **Long**| filter by contentId |

### Return type

[**ApiResponseListService**](ApiResponseListService.md)

### Authorization

[bearerToken](../README.md#bearerToken)

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

