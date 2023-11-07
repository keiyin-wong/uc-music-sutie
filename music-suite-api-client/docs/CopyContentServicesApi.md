# CopyContentServicesApi

All URIs are relative to *http://localhost/music-suite*

Method | HTTP request | Description
------------- | ------------- | -------------
[**copyContent**](CopyContentServicesApi.md#copyContent) | **POST** /service/{serviceCode}/profile/{msisdn}/copy/content/{contentId} | 
[**copyFromCallHistory**](CopyContentServicesApi.md#copyFromCallHistory) | **POST** /service/{serviceCode}/profile/{msisdn}/copy/call-history | 


<a name="copyContent"></a>
# **copyContent**
> ApiResponseBoolean copyContent(referenceId, serviceCode, msisdn, contentId, campaignId, copySourceMsisdn)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiClient;
//import com.unified.api_client.invoker.ApiException;
//import com.unified.api_client.invoker.Configuration;
//import com.unified.api_client.invoker.auth.*;
//import com.unified.music.api_client.CopyContentServicesApi;

ApiClient defaultClient = Configuration.getDefaultApiClient();

// Configure API key authorization: bearerToken
ApiKeyAuth bearerToken = (ApiKeyAuth) defaultClient.getAuthentication("bearerToken");
bearerToken.setApiKey("YOUR API KEY");
// Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
//bearerToken.setApiKeyPrefix("Token");

CopyContentServicesApi apiInstance = new CopyContentServicesApi();
String referenceId = "referenceId_example"; // String | 
String serviceCode = "serviceCode_example"; // String | 
Long msisdn = 789L; // Long | 
Long contentId = 789L; // Long | 
Long campaignId = -1L; // Long | if given; only check against this promotion campaign for eligibility
Long copySourceMsisdn = 789L; // Long | if given; copy content from this msisdn if valid
try {
    ApiResponseBoolean result = apiInstance.copyContent(referenceId, serviceCode, msisdn, contentId, campaignId, copySourceMsisdn);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling CopyContentServicesApi#copyContent");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **serviceCode** | **String**|  |
 **msisdn** | **Long**|  |
 **contentId** | **Long**|  |
 **campaignId** | **Long**| if given; only check against this promotion campaign for eligibility | [optional] [default to -1]
 **copySourceMsisdn** | **Long**| if given; copy content from this msisdn if valid | [optional]

### Return type

[**ApiResponseBoolean**](ApiResponseBoolean.md)

### Authorization

[bearerToken](../README.md#bearerToken)

### HTTP request headers

 - **Content-Type**: application/x-www-form-urlencoded
 - **Accept**: application/json

<a name="copyFromCallHistory"></a>
# **copyFromCallHistory**
> ApiResponseBoolean copyFromCallHistory(referenceId, serviceCode, msisdn, campaignId, copySourceMsisdn)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiClient;
//import com.unified.api_client.invoker.ApiException;
//import com.unified.api_client.invoker.Configuration;
//import com.unified.api_client.invoker.auth.*;
//import com.unified.music.api_client.CopyContentServicesApi;

ApiClient defaultClient = Configuration.getDefaultApiClient();

// Configure API key authorization: bearerToken
ApiKeyAuth bearerToken = (ApiKeyAuth) defaultClient.getAuthentication("bearerToken");
bearerToken.setApiKey("YOUR API KEY");
// Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
//bearerToken.setApiKeyPrefix("Token");

CopyContentServicesApi apiInstance = new CopyContentServicesApi();
String referenceId = "referenceId_example"; // String | 
String serviceCode = "serviceCode_example"; // String | 
Long msisdn = 789L; // Long | 
Long campaignId = -1L; // Long | if given; only check against this promotion campaign for eligibility
Long copySourceMsisdn = 789L; // Long | if given; copy content from this msisdn if valid
try {
    ApiResponseBoolean result = apiInstance.copyFromCallHistory(referenceId, serviceCode, msisdn, campaignId, copySourceMsisdn);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling CopyContentServicesApi#copyFromCallHistory");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **serviceCode** | **String**|  |
 **msisdn** | **Long**|  |
 **campaignId** | **Long**| if given; only check against this promotion campaign for eligibility | [optional] [default to -1]
 **copySourceMsisdn** | **Long**| if given; copy content from this msisdn if valid | [optional]

### Return type

[**ApiResponseBoolean**](ApiResponseBoolean.md)

### Authorization

[bearerToken](../README.md#bearerToken)

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

