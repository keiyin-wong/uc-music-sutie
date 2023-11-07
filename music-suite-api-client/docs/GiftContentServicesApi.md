# GiftContentServicesApi

All URIs are relative to *http://localhost/music-suite*

Method | HTTP request | Description
------------- | ------------- | -------------
[**giftContent**](GiftContentServicesApi.md#giftContent) | **POST** /service/{serviceCode}/profile/{msisdn}/gift/giftee/{gifteeMsisdn} | 
[**validateGiftContentByService**](GiftContentServicesApi.md#validateGiftContentByService) | **POST** /service/{serviceCode}/profile/{msisdn}/gift/giftee/{gifteeMsisdn}/validate | 


<a name="giftContent"></a>
# **giftContent**
> ApiResponseBoolean giftContent(referenceId, serviceCode, msisdn, gifteeMsisdn, contentId, channelId, charged, servicePackageId, renewable, gifterMsisdn, autoSubscribe, campaignId, setAsDefault, copySourceMsisdn, dayLifecycle, expiryDate)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiClient;
//import com.unified.api_client.invoker.ApiException;
//import com.unified.api_client.invoker.Configuration;
//import com.unified.api_client.invoker.auth.*;
//import com.unified.music.api_client.GiftContentServicesApi;

ApiClient defaultClient = Configuration.getDefaultApiClient();

// Configure API key authorization: bearerToken
ApiKeyAuth bearerToken = (ApiKeyAuth) defaultClient.getAuthentication("bearerToken");
bearerToken.setApiKey("YOUR API KEY");
// Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
//bearerToken.setApiKeyPrefix("Token");

GiftContentServicesApi apiInstance = new GiftContentServicesApi();
String referenceId = "referenceId_example"; // String | 
String serviceCode = "serviceCode_example"; // String | 
Long msisdn = 789L; // Long | 
Long gifteeMsisdn = 789L; // Long | 
Long contentId = 789L; // Long | 
Integer channelId = 56; // Integer | 
Boolean charged = true; // Boolean | 
Integer servicePackageId = 0; // Integer | Provide only when the download is under a service package; so when the service package is terminated. all linked content will get removed.
Boolean renewable = true; // Boolean | 
Long gifterMsisdn = 789L; // Long | 
Boolean autoSubscribe = false; // Boolean | true if this download shall trigger an auto subscription request for non-subscriber
Long campaignId = -1L; // Long | if given; only check against this promotion campaign for eligibility
Boolean setAsDefault = false; // Boolean | if given, set the downloadedContent as default content of the user
Long copySourceMsisdn = 789L; // Long | if given; copy content from this msisdn if valid
Integer dayLifecycle = 56; // Integer | 
String expiryDate = "expiryDate_example"; // String | format: yyyy-MM-dd
try {
    ApiResponseBoolean result = apiInstance.giftContent(referenceId, serviceCode, msisdn, gifteeMsisdn, contentId, channelId, charged, servicePackageId, renewable, gifterMsisdn, autoSubscribe, campaignId, setAsDefault, copySourceMsisdn, dayLifecycle, expiryDate);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling GiftContentServicesApi#giftContent");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **serviceCode** | **String**|  |
 **msisdn** | **Long**|  |
 **gifteeMsisdn** | **Long**|  |
 **contentId** | **Long**|  |
 **channelId** | **Integer**|  |
 **charged** | **Boolean**|  | [default to true]
 **servicePackageId** | **Integer**| Provide only when the download is under a service package; so when the service package is terminated. all linked content will get removed. | [default to 0]
 **renewable** | **Boolean**|  | [default to true]
 **gifterMsisdn** | **Long**|  | [optional]
 **autoSubscribe** | **Boolean**| true if this download shall trigger an auto subscription request for non-subscriber | [optional] [default to false]
 **campaignId** | **Long**| if given; only check against this promotion campaign for eligibility | [optional] [default to -1]
 **setAsDefault** | **Boolean**| if given, set the downloadedContent as default content of the user | [optional] [default to false]
 **copySourceMsisdn** | **Long**| if given; copy content from this msisdn if valid | [optional]
 **dayLifecycle** | **Integer**|  | [optional]
 **expiryDate** | **String**| format: yyyy-MM-dd | [optional]

### Return type

[**ApiResponseBoolean**](ApiResponseBoolean.md)

### Authorization

[bearerToken](../README.md#bearerToken)

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a name="validateGiftContentByService"></a>
# **validateGiftContentByService**
> ApiResponseBoolean validateGiftContentByService(referenceId, serviceCode, msisdn, gifteeMsisdn)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiClient;
//import com.unified.api_client.invoker.ApiException;
//import com.unified.api_client.invoker.Configuration;
//import com.unified.api_client.invoker.auth.*;
//import com.unified.music.api_client.GiftContentServicesApi;

ApiClient defaultClient = Configuration.getDefaultApiClient();

// Configure API key authorization: bearerToken
ApiKeyAuth bearerToken = (ApiKeyAuth) defaultClient.getAuthentication("bearerToken");
bearerToken.setApiKey("YOUR API KEY");
// Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
//bearerToken.setApiKeyPrefix("Token");

GiftContentServicesApi apiInstance = new GiftContentServicesApi();
String referenceId = "referenceId_example"; // String | 
String serviceCode = "serviceCode_example"; // String | 
Long msisdn = 789L; // Long | 
Long gifteeMsisdn = 789L; // Long | 
try {
    ApiResponseBoolean result = apiInstance.validateGiftContentByService(referenceId, serviceCode, msisdn, gifteeMsisdn);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling GiftContentServicesApi#validateGiftContentByService");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **serviceCode** | **String**|  |
 **msisdn** | **Long**|  |
 **gifteeMsisdn** | **Long**|  |

### Return type

[**ApiResponseBoolean**](ApiResponseBoolean.md)

### Authorization

[bearerToken](../README.md#bearerToken)

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

