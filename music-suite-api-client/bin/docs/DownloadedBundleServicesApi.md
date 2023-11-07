# DownloadedBundleServicesApi

All URIs are relative to *http://localhost/music-suite*

Method | HTTP request | Description
------------- | ------------- | -------------
[**activate**](DownloadedBundleServicesApi.md#activate) | **PUT** /profile/{msisdn}/downloaded-bundle/{downloadedBundleId}/activate | 
[**callback**](DownloadedBundleServicesApi.md#callback) | **PUT** /profile/{msisdn}/downloaded-bundle/{downloadedBundleId}/callback | 
[**callbackRenewal**](DownloadedBundleServicesApi.md#callbackRenewal) | **PUT** /profile/{msisdn}/downloaded-bundle/{downloadedBundleId}/renewal/{renewalId}/callback | 
[**deactivate**](DownloadedBundleServicesApi.md#deactivate) | **PUT** /profile/{msisdn}/downloaded-bundle/{downloadedBundleId}/deactivate | 
[**delete**](DownloadedBundleServicesApi.md#delete) | **DELETE** /profile/{msisdn}/downloaded-bundle/{downloadedBundleId} | Delete songs from collection by downloadedBundleId
[**forceTerminate**](DownloadedBundleServicesApi.md#forceTerminate) | **DELETE** /profile/{msisdn}/downloaded-bundle/{downloadedBundleId}/force-terminate | Forced delete of bundle from collection if it continues to fail renewal after a specified duration. Used by music-suite-daemon only
[**getAll**](DownloadedBundleServicesApi.md#getAll) | **GET** /profile/{msisdn}/downloaded-bundle/all | 
[**getById**](DownloadedBundleServicesApi.md#getById) | **GET** /profile/{msisdn}/downloaded-bundle/{downloadedBundleId} | 
[**getFiltered**](DownloadedBundleServicesApi.md#getFiltered) | **GET** /profile/{msisdn}/downloaded-bundle/filter | Filter downloaded bundles by multiple columns
[**insert**](DownloadedBundleServicesApi.md#insert) | **POST** /profile/{msisdn}/downloaded-bundle | Download content bundle into collection. Response from this method is acknowledgement, not final result.
[**insertRenewal**](DownloadedBundleServicesApi.md#insertRenewal) | **POST** /profile/{msisdn}/downloaded-bundle/{downloadedBundleId}/renewal | 
[**postDelete**](DownloadedBundleServicesApi.md#postDelete) | **POST** /profile/{msisdn}/downloaded-bundle/delete/{downloadedBundleId} | Delete songs from collection by downloadedBundleId
[**suspend**](DownloadedBundleServicesApi.md#suspend) | **PUT** /profile/{msisdn}/downloaded-bundle/{downloadedBundleId}/suspend | 
[**swap**](DownloadedBundleServicesApi.md#swap) | **POST** /profile/{msisdn}/downloaded-bundle/{downloadedBundleId}/swap | 
[**triggerUpsReminder**](DownloadedBundleServicesApi.md#triggerUpsReminder) | **POST** /profile/{msisdn}/downloaded-bundle/{downloadedBundleId}/reminder | 
[**update**](DownloadedBundleServicesApi.md#update) | **PUT** /profile/{msisdn}/downloaded-bundle/{downloadedBundleId} | 
[**validateInsert**](DownloadedBundleServicesApi.md#validateInsert) | **POST** /profile/{msisdn}/downloaded-bundle/validate | 
[**validateInsertRenewal**](DownloadedBundleServicesApi.md#validateInsertRenewal) | **POST** /profile/{msisdn}/downloaded-bundle/{downloadedBundleId}/renewal/validate | 
[**validateSwap**](DownloadedBundleServicesApi.md#validateSwap) | **POST** /profile/{msisdn}/downloaded-bundle/{downloadedBundleId}/swap/validate | 
[**validateUpdate**](DownloadedBundleServicesApi.md#validateUpdate) | **PUT** /profile/{msisdn}/downloaded-bundle/{downloadedBundleId}/validate | 


<a name="activate"></a>
# **activate**
> ApiResponseBoolean activate(referenceId, msisdn, downloadedBundleId)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiException;
//import com.unified.music.api_client.DownloadedBundleServicesApi;


DownloadedBundleServicesApi apiInstance = new DownloadedBundleServicesApi();
String referenceId = "referenceId_example"; // String | 
Long msisdn = 789L; // Long | 
Long downloadedBundleId = 789L; // Long | 
try {
    ApiResponseBoolean result = apiInstance.activate(referenceId, msisdn, downloadedBundleId);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling DownloadedBundleServicesApi#activate");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **msisdn** | **Long**|  |
 **downloadedBundleId** | **Long**|  |

### Return type

[**ApiResponseBoolean**](ApiResponseBoolean.md)

### Authorization

No authorization required

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a name="callback"></a>
# **callback**
> ApiResponseBoolean callback(referenceId, msisdn, downloadedBundleId, errorCode, errorDescription)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiException;
//import com.unified.music.api_client.DownloadedBundleServicesApi;


DownloadedBundleServicesApi apiInstance = new DownloadedBundleServicesApi();
String referenceId = "referenceId_example"; // String | 
Long msisdn = 789L; // Long | 
Long downloadedBundleId = 789L; // Long | 
Integer errorCode = 56; // Integer | 
String errorDescription = "errorDescription_example"; // String | 
try {
    ApiResponseBoolean result = apiInstance.callback(referenceId, msisdn, downloadedBundleId, errorCode, errorDescription);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling DownloadedBundleServicesApi#callback");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **msisdn** | **Long**|  |
 **downloadedBundleId** | **Long**|  |
 **errorCode** | **Integer**|  | [optional]
 **errorDescription** | **String**|  | [optional]

### Return type

[**ApiResponseBoolean**](ApiResponseBoolean.md)

### Authorization

No authorization required

### HTTP request headers

 - **Content-Type**: application/x-www-form-urlencoded
 - **Accept**: application/json

<a name="callbackRenewal"></a>
# **callbackRenewal**
> ApiResponseBoolean callbackRenewal(referenceId, msisdn, downloadedBundleId, renewalId, errorCode, errorDescription)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiException;
//import com.unified.music.api_client.DownloadedBundleServicesApi;


DownloadedBundleServicesApi apiInstance = new DownloadedBundleServicesApi();
String referenceId = "referenceId_example"; // String | 
Long msisdn = 789L; // Long | 
Long downloadedBundleId = 789L; // Long | 
Long renewalId = 789L; // Long | 
Integer errorCode = 56; // Integer | 
String errorDescription = "errorDescription_example"; // String | 
try {
    ApiResponseBoolean result = apiInstance.callbackRenewal(referenceId, msisdn, downloadedBundleId, renewalId, errorCode, errorDescription);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling DownloadedBundleServicesApi#callbackRenewal");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **msisdn** | **Long**|  |
 **downloadedBundleId** | **Long**|  |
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

<a name="deactivate"></a>
# **deactivate**
> ApiResponseBoolean deactivate(referenceId, msisdn, downloadedBundleId)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiException;
//import com.unified.music.api_client.DownloadedBundleServicesApi;


DownloadedBundleServicesApi apiInstance = new DownloadedBundleServicesApi();
String referenceId = "referenceId_example"; // String | 
Long msisdn = 789L; // Long | 
Long downloadedBundleId = 789L; // Long | 
try {
    ApiResponseBoolean result = apiInstance.deactivate(referenceId, msisdn, downloadedBundleId);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling DownloadedBundleServicesApi#deactivate");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **msisdn** | **Long**|  |
 **downloadedBundleId** | **Long**|  |

### Return type

[**ApiResponseBoolean**](ApiResponseBoolean.md)

### Authorization

No authorization required

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a name="delete"></a>
# **delete**
> ApiResponseBoolean delete(referenceId, msisdn, downloadedBundleId)

Delete songs from collection by downloadedBundleId



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiException;
//import com.unified.music.api_client.DownloadedBundleServicesApi;


DownloadedBundleServicesApi apiInstance = new DownloadedBundleServicesApi();
String referenceId = "referenceId_example"; // String | 
Long msisdn = 789L; // Long | 
Long downloadedBundleId = 789L; // Long | 
try {
    ApiResponseBoolean result = apiInstance.delete(referenceId, msisdn, downloadedBundleId);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling DownloadedBundleServicesApi#delete");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **msisdn** | **Long**|  |
 **downloadedBundleId** | **Long**|  |

### Return type

[**ApiResponseBoolean**](ApiResponseBoolean.md)

### Authorization

No authorization required

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a name="forceTerminate"></a>
# **forceTerminate**
> ApiResponseBoolean forceTerminate(referenceId, msisdn, downloadedBundleId, channelId)

Forced delete of bundle from collection if it continues to fail renewal after a specified duration. Used by music-suite-daemon only



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiException;
//import com.unified.music.api_client.DownloadedBundleServicesApi;


DownloadedBundleServicesApi apiInstance = new DownloadedBundleServicesApi();
String referenceId = "referenceId_example"; // String | 
Long msisdn = 789L; // Long | 
Long downloadedBundleId = 789L; // Long | 
Long channelId = 789L; // Long | 
try {
    ApiResponseBoolean result = apiInstance.forceTerminate(referenceId, msisdn, downloadedBundleId, channelId);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling DownloadedBundleServicesApi#forceTerminate");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **msisdn** | **Long**|  |
 **downloadedBundleId** | **Long**|  |
 **channelId** | **Long**|  |

### Return type

[**ApiResponseBoolean**](ApiResponseBoolean.md)

### Authorization

No authorization required

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a name="getAll"></a>
# **getAll**
> ApiResponseListDownloadedBundle getAll(referenceId, msisdn)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiException;
//import com.unified.music.api_client.DownloadedBundleServicesApi;


DownloadedBundleServicesApi apiInstance = new DownloadedBundleServicesApi();
String referenceId = "referenceId_example"; // String | 
Long msisdn = 789L; // Long | 
try {
    ApiResponseListDownloadedBundle result = apiInstance.getAll(referenceId, msisdn);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling DownloadedBundleServicesApi#getAll");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **msisdn** | **Long**|  |

### Return type

[**ApiResponseListDownloadedBundle**](ApiResponseListDownloadedBundle.md)

### Authorization

No authorization required

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a name="getById"></a>
# **getById**
> ApiResponseDownloadedBundle getById(referenceId, msisdn, downloadedBundleId)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiException;
//import com.unified.music.api_client.DownloadedBundleServicesApi;


DownloadedBundleServicesApi apiInstance = new DownloadedBundleServicesApi();
String referenceId = "referenceId_example"; // String | 
Long msisdn = 789L; // Long | 
Long downloadedBundleId = 789L; // Long | 
try {
    ApiResponseDownloadedBundle result = apiInstance.getById(referenceId, msisdn, downloadedBundleId);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling DownloadedBundleServicesApi#getById");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **msisdn** | **Long**|  |
 **downloadedBundleId** | **Long**|  |

### Return type

[**ApiResponseDownloadedBundle**](ApiResponseDownloadedBundle.md)

### Authorization

No authorization required

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a name="getFiltered"></a>
# **getFiltered**
> ApiResponseApiPaginationDownloadedBundle getFiltered(referenceId, msisdn, pageNumber, pageSize, sortByAscOrder, keyword)

Filter downloaded bundles by multiple columns



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiException;
//import com.unified.music.api_client.DownloadedBundleServicesApi;


DownloadedBundleServicesApi apiInstance = new DownloadedBundleServicesApi();
String referenceId = "referenceId_example"; // String | ID for tracing and troubleshooting purposes
Long msisdn = 789L; // Long | 
Integer pageNumber = 56; // Integer | 
Integer pageSize = 56; // Integer | 
Boolean sortByAscOrder = false; // Boolean | Sort the list by Ascending or Descending order by download_date
String keyword = "keyword_example"; // String | 
try {
    ApiResponseApiPaginationDownloadedBundle result = apiInstance.getFiltered(referenceId, msisdn, pageNumber, pageSize, sortByAscOrder, keyword);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling DownloadedBundleServicesApi#getFiltered");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**| ID for tracing and troubleshooting purposes |
 **msisdn** | **Long**|  |
 **pageNumber** | **Integer**|  | [optional]
 **pageSize** | **Integer**|  | [optional]
 **sortByAscOrder** | **Boolean**| Sort the list by Ascending or Descending order by download_date | [optional] [default to false]
 **keyword** | **String**|  | [optional]

### Return type

[**ApiResponseApiPaginationDownloadedBundle**](ApiResponseApiPaginationDownloadedBundle.md)

### Authorization

No authorization required

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a name="insert"></a>
# **insert**
> ApiResponseBoolean insert(referenceId, msisdn, bundleId, channelId, charged, servicePackageId, renewable, gifterMsisdn, bundleItemIds, dayLifecycle, expiryDate, errorCode, errorDescription)

Download content bundle into collection. Response from this method is acknowledgement, not final result.



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiException;
//import com.unified.music.api_client.DownloadedBundleServicesApi;


DownloadedBundleServicesApi apiInstance = new DownloadedBundleServicesApi();
String referenceId = "referenceId_example"; // String | 
Long msisdn = 789L; // Long | 
Long bundleId = 789L; // Long | 
Integer channelId = 56; // Integer | 
Boolean charged = true; // Boolean | 
Integer servicePackageId = 56; // Integer | When the service package is terminated. all linked content will get removed.
Boolean renewable = true; // Boolean | 
Long gifterMsisdn = 789L; // Long | 
String bundleItemIds = "bundleItemIds_example"; // String | 
Integer dayLifecycle = 56; // Integer | 
String expiryDate = "expiryDate_example"; // String | format: yyyy-MM-dd
Integer errorCode = 56; // Integer | 
String errorDescription = "errorDescription_example"; // String | 
try {
    ApiResponseBoolean result = apiInstance.insert(referenceId, msisdn, bundleId, channelId, charged, servicePackageId, renewable, gifterMsisdn, bundleItemIds, dayLifecycle, expiryDate, errorCode, errorDescription);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling DownloadedBundleServicesApi#insert");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **msisdn** | **Long**|  |
 **bundleId** | **Long**|  |
 **channelId** | **Integer**|  |
 **charged** | **Boolean**|  |
 **servicePackageId** | **Integer**| When the service package is terminated. all linked content will get removed. |
 **renewable** | **Boolean**|  |
 **gifterMsisdn** | **Long**|  | [optional]
 **bundleItemIds** | **String**|  | [optional]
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

<a name="insertRenewal"></a>
# **insertRenewal**
> ApiResponseBoolean insertRenewal(referenceId, msisdn, downloadedBundleId, channelId, errorCode, errorDescription)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiException;
//import com.unified.music.api_client.DownloadedBundleServicesApi;


DownloadedBundleServicesApi apiInstance = new DownloadedBundleServicesApi();
String referenceId = "referenceId_example"; // String | 
Long msisdn = 789L; // Long | 
Long downloadedBundleId = 789L; // Long | 
Integer channelId = 56; // Integer | 
Integer errorCode = 56; // Integer | 
String errorDescription = "errorDescription_example"; // String | 
try {
    ApiResponseBoolean result = apiInstance.insertRenewal(referenceId, msisdn, downloadedBundleId, channelId, errorCode, errorDescription);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling DownloadedBundleServicesApi#insertRenewal");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **msisdn** | **Long**|  |
 **downloadedBundleId** | **Long**|  |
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

<a name="postDelete"></a>
# **postDelete**
> ApiResponseBoolean postDelete(referenceId, msisdn, downloadedBundleId)

Delete songs from collection by downloadedBundleId



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiException;
//import com.unified.music.api_client.DownloadedBundleServicesApi;


DownloadedBundleServicesApi apiInstance = new DownloadedBundleServicesApi();
String referenceId = "referenceId_example"; // String | 
Long msisdn = 789L; // Long | 
Long downloadedBundleId = 789L; // Long | 
try {
    ApiResponseBoolean result = apiInstance.postDelete(referenceId, msisdn, downloadedBundleId);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling DownloadedBundleServicesApi#postDelete");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **msisdn** | **Long**|  |
 **downloadedBundleId** | **Long**|  |

### Return type

[**ApiResponseBoolean**](ApiResponseBoolean.md)

### Authorization

No authorization required

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a name="suspend"></a>
# **suspend**
> ApiResponseBoolean suspend(referenceId, msisdn, downloadedBundleId)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiException;
//import com.unified.music.api_client.DownloadedBundleServicesApi;


DownloadedBundleServicesApi apiInstance = new DownloadedBundleServicesApi();
String referenceId = "referenceId_example"; // String | 
Long msisdn = 789L; // Long | 
Long downloadedBundleId = 789L; // Long | 
try {
    ApiResponseBoolean result = apiInstance.suspend(referenceId, msisdn, downloadedBundleId);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling DownloadedBundleServicesApi#suspend");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **msisdn** | **Long**|  |
 **downloadedBundleId** | **Long**|  |

### Return type

[**ApiResponseBoolean**](ApiResponseBoolean.md)

### Authorization

No authorization required

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a name="swap"></a>
# **swap**
> ApiResponseBoolean swap(referenceId, msisdn, downloadedBundleId, channelId, bundleItemIds)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiException;
//import com.unified.music.api_client.DownloadedBundleServicesApi;


DownloadedBundleServicesApi apiInstance = new DownloadedBundleServicesApi();
String referenceId = "referenceId_example"; // String | 
Long msisdn = 789L; // Long | 
Long downloadedBundleId = 789L; // Long | 
Integer channelId = 56; // Integer | 
String bundleItemIds = "bundleItemIds_example"; // String | 
try {
    ApiResponseBoolean result = apiInstance.swap(referenceId, msisdn, downloadedBundleId, channelId, bundleItemIds);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling DownloadedBundleServicesApi#swap");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **msisdn** | **Long**|  |
 **downloadedBundleId** | **Long**|  |
 **channelId** | **Integer**|  | [optional]
 **bundleItemIds** | **String**|  | [optional]

### Return type

[**ApiResponseBoolean**](ApiResponseBoolean.md)

### Authorization

No authorization required

### HTTP request headers

 - **Content-Type**: application/x-www-form-urlencoded
 - **Accept**: application/json

<a name="triggerUpsReminder"></a>
# **triggerUpsReminder**
> ApiResponseBoolean triggerUpsReminder(referenceId, msisdn, downloadedBundleId)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiException;
//import com.unified.music.api_client.DownloadedBundleServicesApi;


DownloadedBundleServicesApi apiInstance = new DownloadedBundleServicesApi();
String referenceId = "referenceId_example"; // String | 
Long msisdn = 789L; // Long | 
Long downloadedBundleId = 789L; // Long | 
try {
    ApiResponseBoolean result = apiInstance.triggerUpsReminder(referenceId, msisdn, downloadedBundleId);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling DownloadedBundleServicesApi#triggerUpsReminder");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **msisdn** | **Long**|  |
 **downloadedBundleId** | **Long**|  |

### Return type

[**ApiResponseBoolean**](ApiResponseBoolean.md)

### Authorization

No authorization required

### HTTP request headers

 - **Content-Type**: application/x-www-form-urlencoded
 - **Accept**: application/json

<a name="update"></a>
# **update**
> ApiResponseBoolean update(referenceId, msisdn, downloadedBundleId, renewable, renewalPriceId, dayLifecycle, expiryDate)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiException;
//import com.unified.music.api_client.DownloadedBundleServicesApi;


DownloadedBundleServicesApi apiInstance = new DownloadedBundleServicesApi();
String referenceId = "referenceId_example"; // String | 
Long msisdn = 789L; // Long | 
Long downloadedBundleId = 789L; // Long | 
Boolean renewable = true; // Boolean | 
Long renewalPriceId = 789L; // Long | 
Integer dayLifecycle = 56; // Integer | 
String expiryDate = "expiryDate_example"; // String | format: yyyy-MM-dd
try {
    ApiResponseBoolean result = apiInstance.update(referenceId, msisdn, downloadedBundleId, renewable, renewalPriceId, dayLifecycle, expiryDate);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling DownloadedBundleServicesApi#update");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **msisdn** | **Long**|  |
 **downloadedBundleId** | **Long**|  |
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

<a name="validateInsert"></a>
# **validateInsert**
> ApiResponseBoolean validateInsert(referenceId, msisdn, renewable, gifterMsisdn, bundleId, channelId, bundleItemIds, charged, dayLifecycle, expiryDate, errorCode, errorDescription)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiException;
//import com.unified.music.api_client.DownloadedBundleServicesApi;


DownloadedBundleServicesApi apiInstance = new DownloadedBundleServicesApi();
String referenceId = "referenceId_example"; // String | 
Long msisdn = 789L; // Long | 
Boolean renewable = true; // Boolean | 
Long gifterMsisdn = 789L; // Long | 
Long bundleId = 789L; // Long | 
Integer channelId = 56; // Integer | 
String bundleItemIds = "bundleItemIds_example"; // String | 
Boolean charged = true; // Boolean | 
Integer dayLifecycle = 56; // Integer | 
String expiryDate = "expiryDate_example"; // String | format: yyyy-MM-dd
Integer errorCode = 56; // Integer | 
String errorDescription = "errorDescription_example"; // String | 
try {
    ApiResponseBoolean result = apiInstance.validateInsert(referenceId, msisdn, renewable, gifterMsisdn, bundleId, channelId, bundleItemIds, charged, dayLifecycle, expiryDate, errorCode, errorDescription);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling DownloadedBundleServicesApi#validateInsert");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **msisdn** | **Long**|  |
 **renewable** | **Boolean**|  |
 **gifterMsisdn** | **Long**|  | [optional]
 **bundleId** | **Long**|  | [optional]
 **channelId** | **Integer**|  | [optional]
 **bundleItemIds** | **String**|  | [optional]
 **charged** | **Boolean**|  | [optional]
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

<a name="validateInsertRenewal"></a>
# **validateInsertRenewal**
> ApiResponseBoolean validateInsertRenewal(referenceId, msisdn, downloadedBundleId, channelId, errorCode, errorDescription)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiException;
//import com.unified.music.api_client.DownloadedBundleServicesApi;


DownloadedBundleServicesApi apiInstance = new DownloadedBundleServicesApi();
String referenceId = "referenceId_example"; // String | 
Long msisdn = 789L; // Long | 
Long downloadedBundleId = 789L; // Long | 
Integer channelId = 56; // Integer | 
Integer errorCode = 56; // Integer | 
String errorDescription = "errorDescription_example"; // String | 
try {
    ApiResponseBoolean result = apiInstance.validateInsertRenewal(referenceId, msisdn, downloadedBundleId, channelId, errorCode, errorDescription);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling DownloadedBundleServicesApi#validateInsertRenewal");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **msisdn** | **Long**|  |
 **downloadedBundleId** | **Long**|  |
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

<a name="validateSwap"></a>
# **validateSwap**
> ApiResponseBoolean validateSwap(referenceId, msisdn, downloadedBundleId, channelId, bundleItemIds)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiException;
//import com.unified.music.api_client.DownloadedBundleServicesApi;


DownloadedBundleServicesApi apiInstance = new DownloadedBundleServicesApi();
String referenceId = "referenceId_example"; // String | 
Long msisdn = 789L; // Long | 
Long downloadedBundleId = 789L; // Long | 
Integer channelId = 56; // Integer | 
String bundleItemIds = "bundleItemIds_example"; // String | 
try {
    ApiResponseBoolean result = apiInstance.validateSwap(referenceId, msisdn, downloadedBundleId, channelId, bundleItemIds);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling DownloadedBundleServicesApi#validateSwap");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **msisdn** | **Long**|  |
 **downloadedBundleId** | **Long**|  |
 **channelId** | **Integer**|  | [optional]
 **bundleItemIds** | **String**|  | [optional]

### Return type

[**ApiResponseBoolean**](ApiResponseBoolean.md)

### Authorization

No authorization required

### HTTP request headers

 - **Content-Type**: application/x-www-form-urlencoded
 - **Accept**: application/json

<a name="validateUpdate"></a>
# **validateUpdate**
> ApiResponseBoolean validateUpdate(referenceId, msisdn, downloadedBundleId, renewable, renewalPriceId, dayLifecycle, expiryDate)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiException;
//import com.unified.music.api_client.DownloadedBundleServicesApi;


DownloadedBundleServicesApi apiInstance = new DownloadedBundleServicesApi();
String referenceId = "referenceId_example"; // String | 
Long msisdn = 789L; // Long | 
Long downloadedBundleId = 789L; // Long | 
Boolean renewable = true; // Boolean | 
Long renewalPriceId = 789L; // Long | 
Integer dayLifecycle = 56; // Integer | 
String expiryDate = "expiryDate_example"; // String | format: yyyy-MM-dd
try {
    ApiResponseBoolean result = apiInstance.validateUpdate(referenceId, msisdn, downloadedBundleId, renewable, renewalPriceId, dayLifecycle, expiryDate);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling DownloadedBundleServicesApi#validateUpdate");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **msisdn** | **Long**|  |
 **downloadedBundleId** | **Long**|  |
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

