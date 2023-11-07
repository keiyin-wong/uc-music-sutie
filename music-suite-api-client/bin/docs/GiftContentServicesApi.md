# GiftContentServicesApi

All URIs are relative to *http://localhost/music-suite*

Method | HTTP request | Description
------------- | ------------- | -------------
[**giftContent**](GiftContentServicesApi.md#giftContent) | **POST** /service/{serviceCode}/profile/{msisdn}/gift/giftee/{gifteeMsisdn}/content/{contentId} | 
[**validateGiftContentByService**](GiftContentServicesApi.md#validateGiftContentByService) | **POST** /service/{serviceCode}/profile/{msisdn}/gift/giftee/{gifteeMsisdn}/content/{contentId}/validate | 


<a name="giftContent"></a>
# **giftContent**
> ApiResponseBoolean giftContent(referenceId, serviceCode, msisdn, gifteeMsisdn, contentId)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiException;
//import com.unified.music.api_client.GiftContentServicesApi;


GiftContentServicesApi apiInstance = new GiftContentServicesApi();
String referenceId = "referenceId_example"; // String | 
String serviceCode = "serviceCode_example"; // String | 
Long msisdn = 789L; // Long | 
Long gifteeMsisdn = 789L; // Long | 
Long contentId = 789L; // Long | 
try {
    ApiResponseBoolean result = apiInstance.giftContent(referenceId, serviceCode, msisdn, gifteeMsisdn, contentId);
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

### Return type

[**ApiResponseBoolean**](ApiResponseBoolean.md)

### Authorization

No authorization required

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a name="validateGiftContentByService"></a>
# **validateGiftContentByService**
> ApiResponseBoolean validateGiftContentByService(referenceId, serviceCode, msisdn, gifteeMsisdn, contentId)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiException;
//import com.unified.music.api_client.GiftContentServicesApi;


GiftContentServicesApi apiInstance = new GiftContentServicesApi();
String referenceId = "referenceId_example"; // String | 
String serviceCode = "serviceCode_example"; // String | 
Long msisdn = 789L; // Long | 
Long gifteeMsisdn = 789L; // Long | 
Long contentId = 789L; // Long | 
try {
    ApiResponseBoolean result = apiInstance.validateGiftContentByService(referenceId, serviceCode, msisdn, gifteeMsisdn, contentId);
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
 **contentId** | **Long**|  |

### Return type

[**ApiResponseBoolean**](ApiResponseBoolean.md)

### Authorization

No authorization required

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

