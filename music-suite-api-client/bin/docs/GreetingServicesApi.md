# GreetingServicesApi

All URIs are relative to *http://localhost/music-suite*

Method | HTTP request | Description
------------- | ------------- | -------------
[**approveByService**](GreetingServicesApi.md#approveByService) | **PUT** /service/{serviceCode}/profile/{msisdn}/greeting/approve | 
[**deleteByService**](GreetingServicesApi.md#deleteByService) | **DELETE** /service/{serviceCode}/profile/{msisdn}/greeting | 
[**disableByService**](GreetingServicesApi.md#disableByService) | **PUT** /service/{serviceCode}/profile/{msisdn}/greeting/disable | 
[**enableByService**](GreetingServicesApi.md#enableByService) | **PUT** /service/{serviceCode}/profile/{msisdn}/greeting/enable | 
[**getByService**](GreetingServicesApi.md#getByService) | **GET** /service/{serviceCode}/profile/{msisdn}/greeting | 
[**getFileByService**](GreetingServicesApi.md#getFileByService) | **GET** /service/{serviceCode}/profile/{msisdn}/greeting/file | 
[**insertByService**](GreetingServicesApi.md#insertByService) | **POST** /service/{serviceCode}/profile/{msisdn}/greeting | 
[**insertByServiceWithUploadFile**](GreetingServicesApi.md#insertByServiceWithUploadFile) | **POST** /service/{serviceCode}/profile/{msisdn}/greeting/upload | 
[**rejectByService**](GreetingServicesApi.md#rejectByService) | **PUT** /service/{serviceCode}/profile/{msisdn}/greeting/reject | 
[**validateInsertByService**](GreetingServicesApi.md#validateInsertByService) | **POST** /service/{serviceCode}/profile/{msisdn}/greeting/validate | 
[**validateInsertByServiceWithUploadFile**](GreetingServicesApi.md#validateInsertByServiceWithUploadFile) | **POST** /service/{serviceCode}/profile/{msisdn}/greeting/upload/validate | 


<a name="approveByService"></a>
# **approveByService**
> ApiResponseBoolean approveByService(referenceId, serviceCode, msisdn)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiException;
//import com.unified.music.api_client.GreetingServicesApi;


GreetingServicesApi apiInstance = new GreetingServicesApi();
String referenceId = "referenceId_example"; // String | 
String serviceCode = "serviceCode_example"; // String | 
Long msisdn = 789L; // Long | 
try {
    ApiResponseBoolean result = apiInstance.approveByService(referenceId, serviceCode, msisdn);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling GreetingServicesApi#approveByService");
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

<a name="deleteByService"></a>
# **deleteByService**
> ApiResponseBoolean deleteByService(referenceId, serviceCode, msisdn)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiException;
//import com.unified.music.api_client.GreetingServicesApi;


GreetingServicesApi apiInstance = new GreetingServicesApi();
String referenceId = "referenceId_example"; // String | 
String serviceCode = "serviceCode_example"; // String | 
Long msisdn = 789L; // Long | 
try {
    ApiResponseBoolean result = apiInstance.deleteByService(referenceId, serviceCode, msisdn);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling GreetingServicesApi#deleteByService");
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

<a name="disableByService"></a>
# **disableByService**
> ApiResponseBoolean disableByService(referenceId, serviceCode, msisdn)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiException;
//import com.unified.music.api_client.GreetingServicesApi;


GreetingServicesApi apiInstance = new GreetingServicesApi();
String referenceId = "referenceId_example"; // String | 
String serviceCode = "serviceCode_example"; // String | 
Long msisdn = 789L; // Long | 
try {
    ApiResponseBoolean result = apiInstance.disableByService(referenceId, serviceCode, msisdn);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling GreetingServicesApi#disableByService");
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

<a name="enableByService"></a>
# **enableByService**
> ApiResponseBoolean enableByService(referenceId, serviceCode, msisdn)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiException;
//import com.unified.music.api_client.GreetingServicesApi;


GreetingServicesApi apiInstance = new GreetingServicesApi();
String referenceId = "referenceId_example"; // String | 
String serviceCode = "serviceCode_example"; // String | 
Long msisdn = 789L; // Long | 
try {
    ApiResponseBoolean result = apiInstance.enableByService(referenceId, serviceCode, msisdn);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling GreetingServicesApi#enableByService");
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

<a name="getByService"></a>
# **getByService**
> ApiResponseGreeting getByService(referenceId, serviceCode, msisdn)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiException;
//import com.unified.music.api_client.GreetingServicesApi;


GreetingServicesApi apiInstance = new GreetingServicesApi();
String referenceId = "referenceId_example"; // String | 
String serviceCode = "serviceCode_example"; // String | 
Long msisdn = 789L; // Long | 
try {
    ApiResponseGreeting result = apiInstance.getByService(referenceId, serviceCode, msisdn);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling GreetingServicesApi#getByService");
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

[**ApiResponseGreeting**](ApiResponseGreeting.md)

### Authorization

No authorization required

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a name="getFileByService"></a>
# **getFileByService**
> ApiResponseApiRawFileHolder getFileByService(referenceId, serviceCode, msisdn)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiException;
//import com.unified.music.api_client.GreetingServicesApi;


GreetingServicesApi apiInstance = new GreetingServicesApi();
String referenceId = "referenceId_example"; // String | 
String serviceCode = "serviceCode_example"; // String | 
Long msisdn = 789L; // Long | 
try {
    ApiResponseApiRawFileHolder result = apiInstance.getFileByService(referenceId, serviceCode, msisdn);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling GreetingServicesApi#getFileByService");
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

[**ApiResponseApiRawFileHolder**](ApiResponseApiRawFileHolder.md)

### Authorization

No authorization required

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a name="insertByService"></a>
# **insertByService**
> ApiResponseBoolean insertByService(referenceId, serviceCode, msisdn, file)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiException;
//import com.unified.music.api_client.GreetingServicesApi;


GreetingServicesApi apiInstance = new GreetingServicesApi();
String referenceId = "referenceId_example"; // String | 
String serviceCode = "serviceCode_example"; // String | 
Long msisdn = 789L; // Long | 
String file = "file_example"; // String | 
try {
    ApiResponseBoolean result = apiInstance.insertByService(referenceId, serviceCode, msisdn, file);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling GreetingServicesApi#insertByService");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **serviceCode** | **String**|  |
 **msisdn** | **Long**|  |
 **file** | **String**|  | [optional]

### Return type

[**ApiResponseBoolean**](ApiResponseBoolean.md)

### Authorization

No authorization required

### HTTP request headers

 - **Content-Type**: application/x-www-form-urlencoded
 - **Accept**: application/json

<a name="insertByServiceWithUploadFile"></a>
# **insertByServiceWithUploadFile**
> ApiResponseBoolean insertByServiceWithUploadFile(referenceId, serviceCode, msisdn, file)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiException;
//import com.unified.music.api_client.GreetingServicesApi;


GreetingServicesApi apiInstance = new GreetingServicesApi();
String referenceId = "referenceId_example"; // String | 
String serviceCode = "serviceCode_example"; // String | 
Long msisdn = 789L; // Long | 
File file = new File("/path/to/file.txt"); // File | 
try {
    ApiResponseBoolean result = apiInstance.insertByServiceWithUploadFile(referenceId, serviceCode, msisdn, file);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling GreetingServicesApi#insertByServiceWithUploadFile");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **serviceCode** | **String**|  |
 **msisdn** | **Long**|  |
 **file** | **File**|  | [optional]

### Return type

[**ApiResponseBoolean**](ApiResponseBoolean.md)

### Authorization

No authorization required

### HTTP request headers

 - **Content-Type**: multipart/form-data
 - **Accept**: application/json

<a name="rejectByService"></a>
# **rejectByService**
> ApiResponseBoolean rejectByService(referenceId, serviceCode, msisdn)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiException;
//import com.unified.music.api_client.GreetingServicesApi;


GreetingServicesApi apiInstance = new GreetingServicesApi();
String referenceId = "referenceId_example"; // String | 
String serviceCode = "serviceCode_example"; // String | 
Long msisdn = 789L; // Long | 
try {
    ApiResponseBoolean result = apiInstance.rejectByService(referenceId, serviceCode, msisdn);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling GreetingServicesApi#rejectByService");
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

<a name="validateInsertByService"></a>
# **validateInsertByService**
> ApiResponseBoolean validateInsertByService(referenceId, serviceCode, msisdn, file)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiException;
//import com.unified.music.api_client.GreetingServicesApi;


GreetingServicesApi apiInstance = new GreetingServicesApi();
String referenceId = "referenceId_example"; // String | 
String serviceCode = "serviceCode_example"; // String | 
Long msisdn = 789L; // Long | 
String file = "file_example"; // String | 
try {
    ApiResponseBoolean result = apiInstance.validateInsertByService(referenceId, serviceCode, msisdn, file);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling GreetingServicesApi#validateInsertByService");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **serviceCode** | **String**|  |
 **msisdn** | **Long**|  |
 **file** | **String**|  | [optional]

### Return type

[**ApiResponseBoolean**](ApiResponseBoolean.md)

### Authorization

No authorization required

### HTTP request headers

 - **Content-Type**: application/x-www-form-urlencoded
 - **Accept**: application/json

<a name="validateInsertByServiceWithUploadFile"></a>
# **validateInsertByServiceWithUploadFile**
> ApiResponseBoolean validateInsertByServiceWithUploadFile(referenceId, serviceCode, msisdn, file)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiException;
//import com.unified.music.api_client.GreetingServicesApi;


GreetingServicesApi apiInstance = new GreetingServicesApi();
String referenceId = "referenceId_example"; // String | 
String serviceCode = "serviceCode_example"; // String | 
Long msisdn = 789L; // Long | 
File file = new File("/path/to/file.txt"); // File | 
try {
    ApiResponseBoolean result = apiInstance.validateInsertByServiceWithUploadFile(referenceId, serviceCode, msisdn, file);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling GreetingServicesApi#validateInsertByServiceWithUploadFile");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **serviceCode** | **String**|  |
 **msisdn** | **Long**|  |
 **file** | **File**|  | [optional]

### Return type

[**ApiResponseBoolean**](ApiResponseBoolean.md)

### Authorization

No authorization required

### HTTP request headers

 - **Content-Type**: multipart/form-data
 - **Accept**: application/json

