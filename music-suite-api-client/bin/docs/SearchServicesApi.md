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
//import com.unified.api_client.invoker.ApiException;
//import com.unified.music.api_client.SearchServicesApi;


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

No authorization required

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

