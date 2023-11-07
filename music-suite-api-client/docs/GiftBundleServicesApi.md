# GiftBundleServicesApi

All URIs are relative to *http://localhost/music-suite*

Method | HTTP request | Description
------------- | ------------- | -------------
[**giftBundle**](GiftBundleServicesApi.md#giftBundle) | **POST** /profile/{msisdn}/gift/giftee/{gifteeMsisdn}/bundle/{bundleId} | 
[**validateGiftBundle**](GiftBundleServicesApi.md#validateGiftBundle) | **POST** /profile/{msisdn}/gift/giftee/{gifteeMsisdn}/bundle/{bundleId}/validate | 


<a name="giftBundle"></a>
# **giftBundle**
> ApiResponseBoolean giftBundle(referenceId, msisdn, gifteeMsisdn, bundleId, servicePackageId)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiClient;
//import com.unified.api_client.invoker.ApiException;
//import com.unified.api_client.invoker.Configuration;
//import com.unified.api_client.invoker.auth.*;
//import com.unified.music.api_client.GiftBundleServicesApi;

ApiClient defaultClient = Configuration.getDefaultApiClient();

// Configure API key authorization: bearerToken
ApiKeyAuth bearerToken = (ApiKeyAuth) defaultClient.getAuthentication("bearerToken");
bearerToken.setApiKey("YOUR API KEY");
// Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
//bearerToken.setApiKeyPrefix("Token");

GiftBundleServicesApi apiInstance = new GiftBundleServicesApi();
String referenceId = "referenceId_example"; // String | 
Long msisdn = 789L; // Long | 
Long gifteeMsisdn = 789L; // Long | 
Long bundleId = 789L; // Long | 
Integer servicePackageId = 56; // Integer | Provide only when the download is under a service package, so when the service package is terminated. all linked content will get removed.
try {
    ApiResponseBoolean result = apiInstance.giftBundle(referenceId, msisdn, gifteeMsisdn, bundleId, servicePackageId);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling GiftBundleServicesApi#giftBundle");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **msisdn** | **Long**|  |
 **gifteeMsisdn** | **Long**|  |
 **bundleId** | **Long**|  |
 **servicePackageId** | **Integer**| Provide only when the download is under a service package, so when the service package is terminated. all linked content will get removed. | [optional]

### Return type

[**ApiResponseBoolean**](ApiResponseBoolean.md)

### Authorization

[bearerToken](../README.md#bearerToken)

### HTTP request headers

 - **Content-Type**: application/x-www-form-urlencoded
 - **Accept**: application/json

<a name="validateGiftBundle"></a>
# **validateGiftBundle**
> ApiResponseBoolean validateGiftBundle(referenceId, msisdn, gifteeMsisdn, bundleId)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiClient;
//import com.unified.api_client.invoker.ApiException;
//import com.unified.api_client.invoker.Configuration;
//import com.unified.api_client.invoker.auth.*;
//import com.unified.music.api_client.GiftBundleServicesApi;

ApiClient defaultClient = Configuration.getDefaultApiClient();

// Configure API key authorization: bearerToken
ApiKeyAuth bearerToken = (ApiKeyAuth) defaultClient.getAuthentication("bearerToken");
bearerToken.setApiKey("YOUR API KEY");
// Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
//bearerToken.setApiKeyPrefix("Token");

GiftBundleServicesApi apiInstance = new GiftBundleServicesApi();
String referenceId = "referenceId_example"; // String | 
Long msisdn = 789L; // Long | 
Long gifteeMsisdn = 789L; // Long | 
Long bundleId = 789L; // Long | 
try {
    ApiResponseBoolean result = apiInstance.validateGiftBundle(referenceId, msisdn, gifteeMsisdn, bundleId);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling GiftBundleServicesApi#validateGiftBundle");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **msisdn** | **Long**|  |
 **gifteeMsisdn** | **Long**|  |
 **bundleId** | **Long**|  |

### Return type

[**ApiResponseBoolean**](ApiResponseBoolean.md)

### Authorization

[bearerToken](../README.md#bearerToken)

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

