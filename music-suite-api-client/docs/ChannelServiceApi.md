# ChannelServiceApi

All URIs are relative to *http://localhost/music-suite*

Method | HTTP request | Description
------------- | ------------- | -------------
[**getAll**](ChannelServiceApi.md#getAll) | **GET** /channel/all | 
[**getFiltered**](ChannelServiceApi.md#getFiltered) | **GET** /channel/filter | 


<a name="getAll"></a>
# **getAll**
> ApiResponseApiPaginationChannel getAll(referenceId, pageNumber, pageSize)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiClient;
//import com.unified.api_client.invoker.ApiException;
//import com.unified.api_client.invoker.Configuration;
//import com.unified.api_client.invoker.auth.*;
//import com.unified.music.api_client.ChannelServiceApi;

ApiClient defaultClient = Configuration.getDefaultApiClient();

// Configure API key authorization: bearerToken
ApiKeyAuth bearerToken = (ApiKeyAuth) defaultClient.getAuthentication("bearerToken");
bearerToken.setApiKey("YOUR API KEY");
// Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
//bearerToken.setApiKeyPrefix("Token");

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

[bearerToken](../README.md#bearerToken)

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a name="getFiltered"></a>
# **getFiltered**
> ApiResponseApiPaginationChannel getFiltered(referenceId, show, pageNumber, pageSize)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiClient;
//import com.unified.api_client.invoker.ApiException;
//import com.unified.api_client.invoker.Configuration;
//import com.unified.api_client.invoker.auth.*;
//import com.unified.music.api_client.ChannelServiceApi;

ApiClient defaultClient = Configuration.getDefaultApiClient();

// Configure API key authorization: bearerToken
ApiKeyAuth bearerToken = (ApiKeyAuth) defaultClient.getAuthentication("bearerToken");
bearerToken.setApiKey("YOUR API KEY");
// Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
//bearerToken.setApiKeyPrefix("Token");

ChannelServiceApi apiInstance = new ChannelServiceApi();
String referenceId = "referenceId_example"; // String | 
Boolean show = true; // Boolean | \"true\" = get visible channels, \"false\" = get hidden channels, \"null\" = get all
Integer pageNumber = 56; // Integer | 
Integer pageSize = 56; // Integer | 
try {
    ApiResponseApiPaginationChannel result = apiInstance.getFiltered(referenceId, show, pageNumber, pageSize);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling ChannelServiceApi#getFiltered");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **show** | **Boolean**| \&quot;true\&quot; &#x3D; get visible channels, \&quot;false\&quot; &#x3D; get hidden channels, \&quot;null\&quot; &#x3D; get all | [optional]
 **pageNumber** | **Integer**|  | [optional]
 **pageSize** | **Integer**|  | [optional]

### Return type

[**ApiResponseApiPaginationChannel**](ApiResponseApiPaginationChannel.md)

### Authorization

[bearerToken](../README.md#bearerToken)

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

