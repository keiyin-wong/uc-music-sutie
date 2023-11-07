# CopyContentServicesApi

All URIs are relative to *http://localhost/music-suite*

Method | HTTP request | Description
------------- | ------------- | -------------
[**copyContent**](CopyContentServicesApi.md#copyContent) | **POST** /service/{serviceCode}/profile/{msisdn}/copy/content/{contentId} | 
[**copyFromCallHistory**](CopyContentServicesApi.md#copyFromCallHistory) | **POST** /service/{serviceCode}/profile/{msisdn}/copy/call-history | 
[**validateCopyContentByService**](CopyContentServicesApi.md#validateCopyContentByService) | **POST** /service/{serviceCode}/profile/{msisdn}/copy/content/{contentId}/validate | 
[**validateCopyFromCallHistory**](CopyContentServicesApi.md#validateCopyFromCallHistory) | **POST** /service/{serviceCode}/profile/{msisdn}/copy/call-history/validate | 


<a name="copyContent"></a>
# **copyContent**
> ApiResponseBoolean copyContent(referenceId, serviceCode, msisdn, contentId)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiException;
//import com.unified.music.api_client.CopyContentServicesApi;


CopyContentServicesApi apiInstance = new CopyContentServicesApi();
String referenceId = "referenceId_example"; // String | 
String serviceCode = "serviceCode_example"; // String | 
Long msisdn = 789L; // Long | 
Long contentId = 789L; // Long | 
try {
    ApiResponseBoolean result = apiInstance.copyContent(referenceId, serviceCode, msisdn, contentId);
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

### Return type

[**ApiResponseBoolean**](ApiResponseBoolean.md)

### Authorization

No authorization required

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a name="copyFromCallHistory"></a>
# **copyFromCallHistory**
> ApiResponseBoolean copyFromCallHistory(referenceId, serviceCode, msisdn)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiException;
//import com.unified.music.api_client.CopyContentServicesApi;


CopyContentServicesApi apiInstance = new CopyContentServicesApi();
String referenceId = "referenceId_example"; // String | 
String serviceCode = "serviceCode_example"; // String | 
Long msisdn = 789L; // Long | 
try {
    ApiResponseBoolean result = apiInstance.copyFromCallHistory(referenceId, serviceCode, msisdn);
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

### Return type

[**ApiResponseBoolean**](ApiResponseBoolean.md)

### Authorization

No authorization required

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a name="validateCopyContentByService"></a>
# **validateCopyContentByService**
> ApiResponseBoolean validateCopyContentByService(referenceId, serviceCode, msisdn, contentId)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiException;
//import com.unified.music.api_client.CopyContentServicesApi;


CopyContentServicesApi apiInstance = new CopyContentServicesApi();
String referenceId = "referenceId_example"; // String | 
String serviceCode = "serviceCode_example"; // String | 
Long msisdn = 789L; // Long | 
Long contentId = 789L; // Long | 
try {
    ApiResponseBoolean result = apiInstance.validateCopyContentByService(referenceId, serviceCode, msisdn, contentId);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling CopyContentServicesApi#validateCopyContentByService");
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

### Return type

[**ApiResponseBoolean**](ApiResponseBoolean.md)

### Authorization

No authorization required

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a name="validateCopyFromCallHistory"></a>
# **validateCopyFromCallHistory**
> ApiResponseBoolean validateCopyFromCallHistory(referenceId, serviceCode, msisdn)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiException;
//import com.unified.music.api_client.CopyContentServicesApi;


CopyContentServicesApi apiInstance = new CopyContentServicesApi();
String referenceId = "referenceId_example"; // String | 
String serviceCode = "serviceCode_example"; // String | 
Long msisdn = 789L; // Long | 
try {
    ApiResponseBoolean result = apiInstance.validateCopyFromCallHistory(referenceId, serviceCode, msisdn);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling CopyContentServicesApi#validateCopyFromCallHistory");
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

[**ApiResponseBoolean**](ApiResponseBoolean.md)

### Authorization

No authorization required

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

