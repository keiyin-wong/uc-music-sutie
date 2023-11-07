# SearchServicesApi

All URIs are relative to *http://localhost/music-suite*

Method | HTTP request | Description
------------- | ------------- | -------------
[**getByKeyword**](SearchServicesApi.md#getByKeyword) | **GET** /search/keyword | 


<a name="getByKeyword"></a>
# **getByKeyword**
> ApiResponseSearchLists getByKeyword(referenceId, pageNumber, pageSize, keyword, languageId, publishedContentOnly)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiClient;
//import com.unified.api_client.invoker.ApiException;
//import com.unified.api_client.invoker.Configuration;
//import com.unified.api_client.invoker.auth.*;
//import com.unified.music.api_client.SearchServicesApi;

ApiClient defaultClient = Configuration.getDefaultApiClient();

// Configure API key authorization: bearerToken
ApiKeyAuth bearerToken = (ApiKeyAuth) defaultClient.getAuthentication("bearerToken");
bearerToken.setApiKey("YOUR API KEY");
// Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
//bearerToken.setApiKeyPrefix("Token");

SearchServicesApi apiInstance = new SearchServicesApi();
String referenceId = "referenceId_example"; // String | 
Integer pageNumber = 56; // Integer | 
Integer pageSize = 56; // Integer | 
String keyword = "keyword_example"; // String | Search content, album, artist based on keyword
Long languageId = 789L; // Long | 
Boolean publishedContentOnly = false; // Boolean | if the result shall only show published content.
try {
    ApiResponseSearchLists result = apiInstance.getByKeyword(referenceId, pageNumber, pageSize, keyword, languageId, publishedContentOnly);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling SearchServicesApi#getByKeyword");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **pageNumber** | **Integer**|  | [optional]
 **pageSize** | **Integer**|  | [optional]
 **keyword** | **String**| Search content, album, artist based on keyword | [optional]
 **languageId** | **Long**|  | [optional]
 **publishedContentOnly** | **Boolean**| if the result shall only show published content. | [optional] [default to false]

### Return type

[**ApiResponseSearchLists**](ApiResponseSearchLists.md)

### Authorization

[bearerToken](../README.md#bearerToken)

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

