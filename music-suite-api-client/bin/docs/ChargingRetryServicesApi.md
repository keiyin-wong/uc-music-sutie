# ChargingRetryServicesApi

All URIs are relative to *http://localhost/music-suite*

Method | HTTP request | Description
------------- | ------------- | -------------
[**insert**](ChargingRetryServicesApi.md#insert) | **POST** /profile/{msisdn}/charging/retry | 
[**validate**](ChargingRetryServicesApi.md#validate) | **POST** /profile/{msisdn}/charging/retry/validate | 


<a name="insert"></a>
# **insert**
> ApiResponseBoolean insert(referenceId, msisdn, transactionId)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiException;
//import com.unified.music.api_client.ChargingRetryServicesApi;


ChargingRetryServicesApi apiInstance = new ChargingRetryServicesApi();
String referenceId = "referenceId_example"; // String | 
Long msisdn = 789L; // Long | 
String transactionId = "transactionId_example"; // String | 
try {
    ApiResponseBoolean result = apiInstance.insert(referenceId, msisdn, transactionId);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling ChargingRetryServicesApi#insert");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **msisdn** | **Long**|  |
 **transactionId** | **String**|  | [optional]

### Return type

[**ApiResponseBoolean**](ApiResponseBoolean.md)

### Authorization

No authorization required

### HTTP request headers

 - **Content-Type**: application/x-www-form-urlencoded
 - **Accept**: application/json

<a name="validate"></a>
# **validate**
> ApiResponseBoolean validate(referenceId, msisdn, transactionId)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiException;
//import com.unified.music.api_client.ChargingRetryServicesApi;


ChargingRetryServicesApi apiInstance = new ChargingRetryServicesApi();
String referenceId = "referenceId_example"; // String | 
Long msisdn = 789L; // Long | 
String transactionId = "transactionId_example"; // String | 
try {
    ApiResponseBoolean result = apiInstance.validate(referenceId, msisdn, transactionId);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling ChargingRetryServicesApi#validate");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **msisdn** | **Long**|  |
 **transactionId** | **String**|  | [optional]

### Return type

[**ApiResponseBoolean**](ApiResponseBoolean.md)

### Authorization

No authorization required

### HTTP request headers

 - **Content-Type**: application/x-www-form-urlencoded
 - **Accept**: application/json

