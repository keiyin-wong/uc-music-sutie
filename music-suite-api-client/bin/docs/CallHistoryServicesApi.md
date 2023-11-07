# CallHistoryServicesApi

All URIs are relative to *http://localhost/music-suite*

Method | HTTP request | Description
------------- | ------------- | -------------
[**getByServiceAsCallee**](CallHistoryServicesApi.md#getByServiceAsCallee) | **GET** /service/{serviceCode}/profile/{msisdn}/call-history/callee | 
[**getByServiceAsCaller**](CallHistoryServicesApi.md#getByServiceAsCaller) | **GET** /service/{serviceCode}/profile/{msisdn}/call-history/caller | 


<a name="getByServiceAsCallee"></a>
# **getByServiceAsCallee**
> ApiResponseListCallHistory getByServiceAsCallee(referenceId, serviceCode, msisdn)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiException;
//import com.unified.music.api_client.CallHistoryServicesApi;


CallHistoryServicesApi apiInstance = new CallHistoryServicesApi();
String referenceId = "referenceId_example"; // String | 
String serviceCode = "serviceCode_example"; // String | 
Long msisdn = 789L; // Long | 
try {
    ApiResponseListCallHistory result = apiInstance.getByServiceAsCallee(referenceId, serviceCode, msisdn);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling CallHistoryServicesApi#getByServiceAsCallee");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **serviceCode** | **String**|  |
 **msisdn** | **Long**|  |

### Return type

[**ApiResponseListCallHistory**](ApiResponseListCallHistory.md)

### Authorization

No authorization required

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a name="getByServiceAsCaller"></a>
# **getByServiceAsCaller**
> ApiResponseListCallHistory getByServiceAsCaller(referenceId, serviceCode, msisdn)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiException;
//import com.unified.music.api_client.CallHistoryServicesApi;


CallHistoryServicesApi apiInstance = new CallHistoryServicesApi();
String referenceId = "referenceId_example"; // String | 
String serviceCode = "serviceCode_example"; // String | 
Long msisdn = 789L; // Long | 
try {
    ApiResponseListCallHistory result = apiInstance.getByServiceAsCaller(referenceId, serviceCode, msisdn);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling CallHistoryServicesApi#getByServiceAsCaller");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **serviceCode** | **String**|  |
 **msisdn** | **Long**|  |

### Return type

[**ApiResponseListCallHistory**](ApiResponseListCallHistory.md)

### Authorization

No authorization required

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

