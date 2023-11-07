# ChannelServiceApi

All URIs are relative to *http://localhost/music-suite*

Method | HTTP request | Description
------------- | ------------- | -------------
[**getAll**](ChannelServiceApi.md#getAll) | **GET** /channel/all | 


<a name="getAll"></a>
# **getAll**
> ApiResponseApiPaginationChannel getAll(referenceId, pageNumber, pageSize)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiException;
//import com.unified.music.api_client.ChannelServiceApi;


ChannelServiceApi apiInstance = new ChannelServiceApi();
String referenceId = "referenceId_example"; // String | 
Integer pageNumber = 56; // Integer | 
Integer pageSize = 56; // Integer | 
try {
    ApiResponseApiPaginationChannel result = apiInstance.getAll(referenceId, pageNumber, pageSize);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling ChannelServiceApi#getAll");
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

[**ApiResponseApiPaginationChannel**](ApiResponseApiPaginationChannel.md)

### Authorization

No authorization required

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

