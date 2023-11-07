# DownloadedContentServicesApi

All URIs are relative to *http://localhost/music-suite*

Method | HTTP request | Description
------------- | ------------- | -------------
[**activateByService**](DownloadedContentServicesApi.md#activateByService) | **PUT** /service/{serviceCode}/profile/{msisdn}/downloaded-content/{downloadedContentId}/activate | 
[**callbackByService**](DownloadedContentServicesApi.md#callbackByService) | **PUT** /service/{serviceCode}/profile/{msisdn}/downloaded-content/{downloadedContentId}/callback | 
[**callbackRenewalByService**](DownloadedContentServicesApi.md#callbackRenewalByService) | **PUT** /service/{serviceCode}/profile/{msisdn}/downloaded-content/{downloadedContentId}/renewal/{renewalId}/callback | 
[**deactivateByService**](DownloadedContentServicesApi.md#deactivateByService) | **PUT** /service/{serviceCode}/profile/{msisdn}/downloaded-content/{downloadedContentId}/deactivate | 
[**deleteByService**](DownloadedContentServicesApi.md#deleteByService) | **DELETE** /service/{serviceCode}/profile/{msisdn}/downloaded-content/{downloadedContentId} | Delete song from collection
[**forceTerminate**](DownloadedContentServicesApi.md#forceTerminate) | **DELETE** /service/{serviceCode}/profile/{msisdn}/downloaded-content/{downloadedContentId}/force-terminate | Forced delete of song from collection if it continues to fail renewal after a specified duration. Used by music-suite-daemon only
[**getByServiceAll**](DownloadedContentServicesApi.md#getByServiceAll) | **GET** /service/{serviceCode}/profile/{msisdn}/downloaded-content/all | 
[**getByServiceAndId**](DownloadedContentServicesApi.md#getByServiceAndId) | **GET** /service/{serviceCode}/profile/{msisdn}/downloaded-content/{downloadedContentId} | 
[**insertByService**](DownloadedContentServicesApi.md#insertByService) | **POST** /service/{serviceCode}/profile/{msisdn}/downloaded-content | Download song into collection. Response from this method is acknowledgement, not final result.
[**insertRenewalByService**](DownloadedContentServicesApi.md#insertRenewalByService) | **POST** /service/{serviceCode}/profile/{msisdn}/downloaded-content/{downloadedContentId}/renewal | 
[**postDeleteByService**](DownloadedContentServicesApi.md#postDeleteByService) | **POST** /service/{serviceCode}/profile/{msisdn}/downloaded-content/delete/{downloadedContentId} | Delete song from collection
[**suspendByService**](DownloadedContentServicesApi.md#suspendByService) | **PUT** /service/{serviceCode}/profile/{msisdn}/downloaded-content/{downloadedContentId}/suspend | 
[**triggerUpsReminder**](DownloadedContentServicesApi.md#triggerUpsReminder) | **POST** /service/{serviceCode}/profile/{msisdn}/downloaded-content/{downloadedContentId}/reminder | 
[**updateByService**](DownloadedContentServicesApi.md#updateByService) | **PUT** /service/{serviceCode}/profile/{msisdn}/downloaded-content/{downloadedContentId} | 
[**validateInsertByService**](DownloadedContentServicesApi.md#validateInsertByService) | **POST** /service/{serviceCode}/profile/{msisdn}/downloaded-content/validate | 
[**validateInsertRenewalByService**](DownloadedContentServicesApi.md#validateInsertRenewalByService) | **POST** /service/{serviceCode}/profile/{msisdn}/downloaded-content/{downloadedContentId}/renewal/validate | 
[**validateUpdateByService**](DownloadedContentServicesApi.md#validateUpdateByService) | **PUT** /service/{serviceCode}/profile/{msisdn}/downloaded-content/{downloadedContentId}/validate | 


<a name="activateByService"></a>
# **activateByService**
> ApiResponseBoolean activateByService(referenceId, serviceCode, msisdn, downloadedContentId)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiException;
//import com.unified.music.api_client.DownloadedContentServicesApi;


DownloadedContentServicesApi apiInstance = new DownloadedContentServicesApi();
String referenceId = "referenceId_example"; // String | 
String serviceCode = "serviceCode_example"; // String | 
Long msisdn = 789L; // Long | 
Long downloadedContentId = 789L; // Long | 
try {
    ApiResponseBoolean result = apiInstance.activateByService(referenceId, serviceCode, msisdn, downloadedContentId);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling DownloadedContentServicesApi#activateByService");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **serviceCode** | **String**|  |
 **msisdn** | **Long**|  |
 **downloadedContentId** | **Long**|  |

### Return type

[**ApiResponseBoolean**](ApiResponseBoolean.md)

### Authorization

No authorization required

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a name="callbackByService"></a>
# **callbackByService**
> ApiResponseBoolean callbackByService(referenceId, serviceCode, msisdn, downloadedContentId, errorCode, errorDescription)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiException;
//import com.unified.music.api_client.DownloadedContentServicesApi;


DownloadedContentServicesApi apiInstance = new DownloadedContentServicesApi();
String referenceId = "referenceId_example"; // String | 
String serviceCode = "serviceCode_example"; // String | 
Long msisdn = 789L; // Long | 
Long downloadedContentId = 789L; // Long | 
Integer errorCode = 56; // Integer | 
String errorDescription = "errorDescription_example"; // String | 
try {
    ApiResponseBoolean result = apiInstance.callbackByService(referenceId, serviceCode, msisdn, downloadedContentId, errorCode, errorDescription);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling DownloadedContentServicesApi#callbackByService");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **serviceCode** | **String**|  |
 **msisdn** | **Long**|  |
 **downloadedContentId** | **Long**|  |
 **errorCode** | **Integer**|  | [optional]
 **errorDescription** | **String**|  | [optional]

### Return type

[**ApiResponseBoolean**](ApiResponseBoolean.md)

### Authorization

No authorization required

### HTTP request headers

 - **Content-Type**: application/x-www-form-urlencoded
 - **Accept**: application/json

<a name="callbackRenewalByService"></a>
# **callbackRenewalByService**
> ApiResponseBoolean callbackRenewalByService(referenceId, serviceCode, msisdn, downloadedContentId, renewalId, errorCode, errorDescription)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiException;
//import com.unified.music.api_client.DownloadedContentServicesApi;


DownloadedContentServicesApi apiInstance = new DownloadedContentServicesApi();
String referenceId = "referenceId_example"; // String | 
String serviceCode = "serviceCode_example"; // String | 
Long msisdn = 789L; // Long | 
Long downloadedContentId = 789L; // Long | 
Long renewalId = 789L; // Long | 
Integer errorCode = 56; // Integer | 
String errorDescription = "errorDescription_example"; // String | 
try {
    ApiResponseBoolean result = apiInstance.callbackRenewalByService(referenceId, serviceCode, msisdn, downloadedContentId, renewalId, errorCode, errorDescription);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling DownloadedContentServicesApi#callbackRenewalByService");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **serviceCode** | **String**|  |
 **msisdn** | **Long**|  |
 **downloadedContentId** | **Long**|  |
 **renewalId** | **Long**|  |
 **errorCode** | **Integer**|  | [optional]
 **errorDescription** | **String**|  | [optional]

### Return type

[**ApiResponseBoolean**](ApiResponseBoolean.md)

### Authorization

No authorization required

### HTTP request headers

 - **Content-Type**: application/x-www-form-urlencoded
 - **Accept**: application/json

<a name="deactivateByService"></a>
# **deactivateByService**
> ApiResponseBoolean deactivateByService(referenceId, serviceCode, msisdn, downloadedContentId)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiException;
//import com.unified.music.api_client.DownloadedContentServicesApi;


DownloadedContentServicesApi apiInstance = new DownloadedContentServicesApi();
String referenceId = "referenceId_example"; // String | 
String serviceCode = "serviceCode_example"; // String | 
Long msisdn = 789L; // Long | 
Long downloadedContentId = 789L; // Long | 
try {
    ApiResponseBoolean result = apiInstance.deactivateByService(referenceId, serviceCode, msisdn, downloadedContentId);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling DownloadedContentServicesApi#deactivateByService");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **serviceCode** | **String**|  |
 **msisdn** | **Long**|  |
 **downloadedContentId** | **Long**|  |

### Return type

[**ApiResponseBoolean**](ApiResponseBoolean.md)

### Authorization

No authorization required

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a name="deleteByService"></a>
# **deleteByService**
> ApiResponseBoolean deleteByService(referenceId, serviceCode, msisdn, downloadedContentId)

Delete song from collection



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiException;
//import com.unified.music.api_client.DownloadedContentServicesApi;


DownloadedContentServicesApi apiInstance = new DownloadedContentServicesApi();
String referenceId = "referenceId_example"; // String | 
String serviceCode = "serviceCode_example"; // String | 
Long msisdn = 789L; // Long | 
Long downloadedContentId = 789L; // Long | 
try {
    ApiResponseBoolean result = apiInstance.deleteByService(referenceId, serviceCode, msisdn, downloadedContentId);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling DownloadedContentServicesApi#deleteByService");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **serviceCode** | **String**|  |
 **msisdn** | **Long**|  |
 **downloadedContentId** | **Long**|  |

### Return type

[**ApiResponseBoolean**](ApiResponseBoolean.md)

### Authorization

No authorization required

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a name="forceTerminate"></a>
# **forceTerminate**
> ApiResponseBoolean forceTerminate(referenceId, serviceCode, msisdn, downloadedContentId, channelId)

Forced delete of song from collection if it continues to fail renewal after a specified duration. Used by music-suite-daemon only



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiException;
//import com.unified.music.api_client.DownloadedContentServicesApi;


DownloadedContentServicesApi apiInstance = new DownloadedContentServicesApi();
String referenceId = "referenceId_example"; // String | 
String serviceCode = "serviceCode_example"; // String | 
Long msisdn = 789L; // Long | 
Long downloadedContentId = 789L; // Long | 
Long channelId = 789L; // Long | 
try {
    ApiResponseBoolean result = apiInstance.forceTerminate(referenceId, serviceCode, msisdn, downloadedContentId, channelId);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling DownloadedContentServicesApi#forceTerminate");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **serviceCode** | **String**|  |
 **msisdn** | **Long**|  |
 **downloadedContentId** | **Long**|  |
 **channelId** | **Long**|  |

### Return type

[**ApiResponseBoolean**](ApiResponseBoolean.md)

### Authorization

No authorization required

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a name="getByServiceAll"></a>
# **getByServiceAll**
> ApiResponseListDownloadedContent getByServiceAll(referenceId, serviceCode, msisdn)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiException;
//import com.unified.music.api_client.DownloadedContentServicesApi;


DownloadedContentServicesApi apiInstance = new DownloadedContentServicesApi();
String referenceId = "referenceId_example"; // String | 
String serviceCode = "serviceCode_example"; // String | 
Long msisdn = 789L; // Long | 
try {
    ApiResponseListDownloadedContent result = apiInstance.getByServiceAll(referenceId, serviceCode, msisdn);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling DownloadedContentServicesApi#getByServiceAll");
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

[**ApiResponseListDownloadedContent**](ApiResponseListDownloadedContent.md)

### Authorization

No authorization required

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a name="getByServiceAndId"></a>
# **getByServiceAndId**
> ApiResponseDownloadedContent getByServiceAndId(referenceId, serviceCode, msisdn, downloadedContentId)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiException;
//import com.unified.music.api_client.DownloadedContentServicesApi;


DownloadedContentServicesApi apiInstance = new DownloadedContentServicesApi();
String referenceId = "referenceId_example"; // String | 
String serviceCode = "serviceCode_example"; // String | 
Long msisdn = 789L; // Long | 
Long downloadedContentId = 789L; // Long | 
try {
    ApiResponseDownloadedContent result = apiInstance.getByServiceAndId(referenceId, serviceCode, msisdn, downloadedContentId);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling DownloadedContentServicesApi#getByServiceAndId");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **serviceCode** | **String**|  |
 **msisdn** | **Long**|  |
 **downloadedContentId** | **Long**|  |

### Return type

[**ApiResponseDownloadedContent**](ApiResponseDownloadedContent.md)

### Authorization

No authorization required

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a name="insertByService"></a>
# **insertByService**
> ApiResponseBoolean insertByService(referenceId, serviceCode, msisdn, contentId, channelId, charged, servicePackageId, renewable, gifterMsisdn, autoSubscribe, dayLifecycle, expiryDate, errorCode, errorDescription)

Download song into collection. Response from this method is acknowledgement, not final result.



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiException;
//import com.unified.music.api_client.DownloadedContentServicesApi;


DownloadedContentServicesApi apiInstance = new DownloadedContentServicesApi();
String referenceId = "referenceId_example"; // String | 
String serviceCode = "serviceCode_example"; // String | 
Long msisdn = 789L; // Long | 
Long contentId = 789L; // Long | 
Integer channelId = 56; // Integer | 
Boolean charged = true; // Boolean | 
Integer servicePackageId = 0; // Integer | Provide only when the download is under a service package, so when the service package is terminated. all linked content will get removed.
Boolean renewable = true; // Boolean | 
Long gifterMsisdn = 789L; // Long | 
Boolean autoSubscribe = false; // Boolean | true if this download shall trigger an auto subscription request for non-subscriber
Integer dayLifecycle = 56; // Integer | 
String expiryDate = "expiryDate_example"; // String | format: yyyy-MM-dd
Integer errorCode = 56; // Integer | 
String errorDescription = "errorDescription_example"; // String | 
try {
    ApiResponseBoolean result = apiInstance.insertByService(referenceId, serviceCode, msisdn, contentId, channelId, charged, servicePackageId, renewable, gifterMsisdn, autoSubscribe, dayLifecycle, expiryDate, errorCode, errorDescription);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling DownloadedContentServicesApi#insertByService");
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
 **channelId** | **Integer**|  |
 **charged** | **Boolean**|  |
 **servicePackageId** | **Integer**| Provide only when the download is under a service package, so when the service package is terminated. all linked content will get removed. | [default to 0]
 **renewable** | **Boolean**|  |
 **gifterMsisdn** | **Long**|  | [optional]
 **autoSubscribe** | **Boolean**| true if this download shall trigger an auto subscription request for non-subscriber | [optional] [default to false]
 **dayLifecycle** | **Integer**|  | [optional]
 **expiryDate** | **String**| format: yyyy-MM-dd | [optional]
 **errorCode** | **Integer**|  | [optional]
 **errorDescription** | **String**|  | [optional]

### Return type

[**ApiResponseBoolean**](ApiResponseBoolean.md)

### Authorization

No authorization required

### HTTP request headers

 - **Content-Type**: application/x-www-form-urlencoded
 - **Accept**: application/json

<a name="insertRenewalByService"></a>
# **insertRenewalByService**
> ApiResponseBoolean insertRenewalByService(referenceId, serviceCode, msisdn, downloadedContentId, channelId, errorCode, errorDescription)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiException;
//import com.unified.music.api_client.DownloadedContentServicesApi;


DownloadedContentServicesApi apiInstance = new DownloadedContentServicesApi();
String referenceId = "referenceId_example"; // String | 
String serviceCode = "serviceCode_example"; // String | 
Long msisdn = 789L; // Long | 
Long downloadedContentId = 789L; // Long | 
Integer channelId = 56; // Integer | 
Integer errorCode = 56; // Integer | 
String errorDescription = "errorDescription_example"; // String | 
try {
    ApiResponseBoolean result = apiInstance.insertRenewalByService(referenceId, serviceCode, msisdn, downloadedContentId, channelId, errorCode, errorDescription);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling DownloadedContentServicesApi#insertRenewalByService");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **serviceCode** | **String**|  |
 **msisdn** | **Long**|  |
 **downloadedContentId** | **Long**|  |
 **channelId** | **Integer**|  | [optional]
 **errorCode** | **Integer**|  | [optional]
 **errorDescription** | **String**|  | [optional]

### Return type

[**ApiResponseBoolean**](ApiResponseBoolean.md)

### Authorization

No authorization required

### HTTP request headers

 - **Content-Type**: application/x-www-form-urlencoded
 - **Accept**: application/json

<a name="postDeleteByService"></a>
# **postDeleteByService**
> ApiResponseBoolean postDeleteByService(referenceId, serviceCode, msisdn, downloadedContentId)

Delete song from collection



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiException;
//import com.unified.music.api_client.DownloadedContentServicesApi;


DownloadedContentServicesApi apiInstance = new DownloadedContentServicesApi();
String referenceId = "referenceId_example"; // String | 
String serviceCode = "serviceCode_example"; // String | 
Long msisdn = 789L; // Long | 
Long downloadedContentId = 789L; // Long | 
try {
    ApiResponseBoolean result = apiInstance.postDeleteByService(referenceId, serviceCode, msisdn, downloadedContentId);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling DownloadedContentServicesApi#postDeleteByService");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **serviceCode** | **String**|  |
 **msisdn** | **Long**|  |
 **downloadedContentId** | **Long**|  |

### Return type

[**ApiResponseBoolean**](ApiResponseBoolean.md)

### Authorization

No authorization required

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a name="suspendByService"></a>
# **suspendByService**
> ApiResponseBoolean suspendByService(referenceId, serviceCode, msisdn, downloadedContentId)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiException;
//import com.unified.music.api_client.DownloadedContentServicesApi;


DownloadedContentServicesApi apiInstance = new DownloadedContentServicesApi();
String referenceId = "referenceId_example"; // String | 
String serviceCode = "serviceCode_example"; // String | 
Long msisdn = 789L; // Long | 
Long downloadedContentId = 789L; // Long | 
try {
    ApiResponseBoolean result = apiInstance.suspendByService(referenceId, serviceCode, msisdn, downloadedContentId);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling DownloadedContentServicesApi#suspendByService");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **serviceCode** | **String**|  |
 **msisdn** | **Long**|  |
 **downloadedContentId** | **Long**|  |

### Return type

[**ApiResponseBoolean**](ApiResponseBoolean.md)

### Authorization

No authorization required

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a name="triggerUpsReminder"></a>
# **triggerUpsReminder**
> ApiResponseBoolean triggerUpsReminder(referenceId, serviceCode, msisdn, downloadedContentId)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiException;
//import com.unified.music.api_client.DownloadedContentServicesApi;


DownloadedContentServicesApi apiInstance = new DownloadedContentServicesApi();
String referenceId = "referenceId_example"; // String | 
String serviceCode = "serviceCode_example"; // String | 
Long msisdn = 789L; // Long | 
Long downloadedContentId = 789L; // Long | 
try {
    ApiResponseBoolean result = apiInstance.triggerUpsReminder(referenceId, serviceCode, msisdn, downloadedContentId);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling DownloadedContentServicesApi#triggerUpsReminder");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **serviceCode** | **String**|  |
 **msisdn** | **Long**|  |
 **downloadedContentId** | **Long**|  |

### Return type

[**ApiResponseBoolean**](ApiResponseBoolean.md)

### Authorization

No authorization required

### HTTP request headers

 - **Content-Type**: application/x-www-form-urlencoded
 - **Accept**: application/json

<a name="updateByService"></a>
# **updateByService**
> ApiResponseBoolean updateByService(referenceId, serviceCode, msisdn, downloadedContentId, renewable, renewalPriceId, dayLifecycle, expiryDate)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiException;
//import com.unified.music.api_client.DownloadedContentServicesApi;


DownloadedContentServicesApi apiInstance = new DownloadedContentServicesApi();
String referenceId = "referenceId_example"; // String | 
String serviceCode = "serviceCode_example"; // String | 
Long msisdn = 789L; // Long | 
Long downloadedContentId = 789L; // Long | 
Boolean renewable = true; // Boolean | 
Long renewalPriceId = 789L; // Long | 
Integer dayLifecycle = 56; // Integer | 
String expiryDate = "expiryDate_example"; // String | format: yyyy-MM-dd
try {
    ApiResponseBoolean result = apiInstance.updateByService(referenceId, serviceCode, msisdn, downloadedContentId, renewable, renewalPriceId, dayLifecycle, expiryDate);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling DownloadedContentServicesApi#updateByService");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **serviceCode** | **String**|  |
 **msisdn** | **Long**|  |
 **downloadedContentId** | **Long**|  |
 **renewable** | **Boolean**|  |
 **renewalPriceId** | **Long**|  | [optional]
 **dayLifecycle** | **Integer**|  | [optional]
 **expiryDate** | **String**| format: yyyy-MM-dd | [optional]

### Return type

[**ApiResponseBoolean**](ApiResponseBoolean.md)

### Authorization

No authorization required

### HTTP request headers

 - **Content-Type**: application/x-www-form-urlencoded
 - **Accept**: application/json

<a name="validateInsertByService"></a>
# **validateInsertByService**
> ApiResponseBoolean validateInsertByService(referenceId, serviceCode, msisdn, renewable, gifterMsisdn, contentId, channelId, charged, servicePackageId, autoSubscribe, dayLifecycle, expiryDate, errorCode, errorDescription)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiException;
//import com.unified.music.api_client.DownloadedContentServicesApi;


DownloadedContentServicesApi apiInstance = new DownloadedContentServicesApi();
String referenceId = "referenceId_example"; // String | 
String serviceCode = "serviceCode_example"; // String | 
Long msisdn = 789L; // Long | 
Boolean renewable = true; // Boolean | 
Long gifterMsisdn = 789L; // Long | 
Long contentId = 789L; // Long | 
Integer channelId = 56; // Integer | 
Boolean charged = true; // Boolean | 
Integer servicePackageId = 56; // Integer | 
Boolean autoSubscribe = true; // Boolean | 
Integer dayLifecycle = 56; // Integer | 
String expiryDate = "expiryDate_example"; // String | format: yyyy-MM-dd
Integer errorCode = 56; // Integer | 
String errorDescription = "errorDescription_example"; // String | 
try {
    ApiResponseBoolean result = apiInstance.validateInsertByService(referenceId, serviceCode, msisdn, renewable, gifterMsisdn, contentId, channelId, charged, servicePackageId, autoSubscribe, dayLifecycle, expiryDate, errorCode, errorDescription);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling DownloadedContentServicesApi#validateInsertByService");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **serviceCode** | **String**|  |
 **msisdn** | **Long**|  |
 **renewable** | **Boolean**|  |
 **gifterMsisdn** | **Long**|  | [optional]
 **contentId** | **Long**|  | [optional]
 **channelId** | **Integer**|  | [optional]
 **charged** | **Boolean**|  | [optional]
 **servicePackageId** | **Integer**|  | [optional]
 **autoSubscribe** | **Boolean**|  | [optional]
 **dayLifecycle** | **Integer**|  | [optional]
 **expiryDate** | **String**| format: yyyy-MM-dd | [optional]
 **errorCode** | **Integer**|  | [optional]
 **errorDescription** | **String**|  | [optional]

### Return type

[**ApiResponseBoolean**](ApiResponseBoolean.md)

### Authorization

No authorization required

### HTTP request headers

 - **Content-Type**: application/x-www-form-urlencoded
 - **Accept**: application/json

<a name="validateInsertRenewalByService"></a>
# **validateInsertRenewalByService**
> ApiResponseBoolean validateInsertRenewalByService(referenceId, serviceCode, msisdn, downloadedContentId, channelId, errorCode, errorDescription)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiException;
//import com.unified.music.api_client.DownloadedContentServicesApi;


DownloadedContentServicesApi apiInstance = new DownloadedContentServicesApi();
String referenceId = "referenceId_example"; // String | 
String serviceCode = "serviceCode_example"; // String | 
Long msisdn = 789L; // Long | 
Long downloadedContentId = 789L; // Long | 
Integer channelId = 56; // Integer | 
Integer errorCode = 56; // Integer | 
String errorDescription = "errorDescription_example"; // String | 
try {
    ApiResponseBoolean result = apiInstance.validateInsertRenewalByService(referenceId, serviceCode, msisdn, downloadedContentId, channelId, errorCode, errorDescription);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling DownloadedContentServicesApi#validateInsertRenewalByService");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **serviceCode** | **String**|  |
 **msisdn** | **Long**|  |
 **downloadedContentId** | **Long**|  |
 **channelId** | **Integer**|  | [optional]
 **errorCode** | **Integer**|  | [optional]
 **errorDescription** | **String**|  | [optional]

### Return type

[**ApiResponseBoolean**](ApiResponseBoolean.md)

### Authorization

No authorization required

### HTTP request headers

 - **Content-Type**: application/x-www-form-urlencoded
 - **Accept**: application/json

<a name="validateUpdateByService"></a>
# **validateUpdateByService**
> ApiResponseBoolean validateUpdateByService(referenceId, serviceCode, msisdn, downloadedContentId, renewable, renewalPriceId, dayLifecycle, expiryDate)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiException;
//import com.unified.music.api_client.DownloadedContentServicesApi;


DownloadedContentServicesApi apiInstance = new DownloadedContentServicesApi();
String referenceId = "referenceId_example"; // String | 
String serviceCode = "serviceCode_example"; // String | 
Long msisdn = 789L; // Long | 
Long downloadedContentId = 789L; // Long | 
Boolean renewable = true; // Boolean | 
Long renewalPriceId = 789L; // Long | 
Integer dayLifecycle = 56; // Integer | 
String expiryDate = "expiryDate_example"; // String | format: yyyy-MM-dd
try {
    ApiResponseBoolean result = apiInstance.validateUpdateByService(referenceId, serviceCode, msisdn, downloadedContentId, renewable, renewalPriceId, dayLifecycle, expiryDate);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling DownloadedContentServicesApi#validateUpdateByService");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **serviceCode** | **String**|  |
 **msisdn** | **Long**|  |
 **downloadedContentId** | **Long**|  |
 **renewable** | **Boolean**|  |
 **renewalPriceId** | **Long**|  | [optional]
 **dayLifecycle** | **Integer**|  | [optional]
 **expiryDate** | **String**| format: yyyy-MM-dd | [optional]

### Return type

[**ApiResponseBoolean**](ApiResponseBoolean.md)

### Authorization

No authorization required

### HTTP request headers

 - **Content-Type**: application/x-www-form-urlencoded
 - **Accept**: application/json

