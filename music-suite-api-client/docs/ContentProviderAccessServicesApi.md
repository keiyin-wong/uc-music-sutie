# ContentProviderAccessServicesApi

All URIs are relative to *http://localhost/music-suite*

Method | HTTP request | Description
------------- | ------------- | -------------
[**getByUsername**](ContentProviderAccessServicesApi.md#getByUsername) | **GET** /content-provider-access/{username} | 


<a name="getByUsername"></a>
# **getByUsername**
> ApiResponseContentProviderAccess getByUsername(referenceId, username)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiClient;
//import com.unified.api_client.invoker.ApiException;
//import com.unified.api_client.invoker.Configuration;
//import com.unified.api_client.invoker.auth.*;
//import com.unified.music.api_client.ContentProviderAccessServicesApi;

ApiClient defaultClient = Configuration.getDefaultApiClient();

// Configure API key authorization: bearerToken
ApiKeyAuth bearerToken = (ApiKeyAuth) defaultClient.getAuthentication("bearerToken");
bearerToken.setApiKey("YOUR API KEY");
// Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
//bearerToken.setApiKeyPrefix("Token");

ContentProviderAccessServicesApi apiInstance = new ContentProviderAccessServicesApi();
String referenceId = "referenceId_example"; // String | 
String username = "username_example"; // String | 
try {
    ApiResponseContentProviderAccess result = apiInstance.getByUsername(referenceId, username);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling ContentProviderAccessServicesApi#getByUsername");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **username** | **String**|  |

### Return type

[**ApiResponseContentProviderAccess**](ApiResponseContentProviderAccess.md)

### Authorization

[bearerToken](../README.md#bearerToken)

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

