# ChargingCallbackServicesApi

All URIs are relative to *http://localhost/music-suite*

Method | HTTP request | Description
------------- | ------------- | -------------
[**insert**](ChargingCallbackServicesApi.md#insert) | **POST** /profile/{msisdn}/charging/callback | 


<a name="insert"></a>
# **insert**
> ApiResponseBoolean insert(referenceId, msisdn, transactionId, billId, errorCode, errorDescription)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiClient;
//import com.unified.api_client.invoker.ApiException;
//import com.unified.api_client.invoker.Configuration;
//import com.unified.api_client.invoker.auth.*;
//import com.unified.music.api_client.ChargingCallbackServicesApi;

ApiClient defaultClient = Configuration.getDefaultApiClient();

// Configure API key authorization: bearerToken
ApiKeyAuth bearerToken = (ApiKeyAuth) defaultClient.getAuthentication("bearerToken");
bearerToken.setApiKey("YOUR API KEY");
// Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
//bearerToken.setApiKeyPrefix("Token");

ChargingCallbackServicesApi apiInstance = new ChargingCallbackServicesApi();
String referenceId = "referenceId_example"; // String | 
Long msisdn = 789L; // Long | 
String transactionId = "transactionId_example"; // String | 
String billId = "billId_example"; // String | 
Integer errorCode = 56; // Integer | 
String errorDescription = "errorDescription_example"; // String | 
try {
    ApiResponseBoolean result = apiInstance.insert(referenceId, msisdn, transactionId, billId, errorCode, errorDescription);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling ChargingCallbackServicesApi#insert");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **msisdn** | **Long**|  |
 **transactionId** | **String**|  | [optional]
 **billId** | **String**|  | [optional]
 **errorCode** | **Integer**|  | [optional]
 **errorDescription** | **String**|  | [optional]

### Return type

[**ApiResponseBoolean**](ApiResponseBoolean.md)

### Authorization

[bearerToken](../README.md#bearerToken)

### HTTP request headers

 - **Content-Type**: application/x-www-form-urlencoded
 - **Accept**: application/json

