# ProfileServicesApi

All URIs are relative to *http://localhost/music-suite*

Method | HTTP request | Description
------------- | ------------- | -------------
[**delete**](ProfileServicesApi.md#delete) | **DELETE** /profile/{msisdn} | 
[**get**](ProfileServicesApi.md#get) | **GET** /profile/{msisdn} | 
[**insert**](ProfileServicesApi.md#insert) | **POST** /profile | 
[**update**](ProfileServicesApi.md#update) | **PUT** /profile/{msisdn} | 
[**validateInsert**](ProfileServicesApi.md#validateInsert) | **POST** /profile/validate | 
[**validateUpdate**](ProfileServicesApi.md#validateUpdate) | **PUT** /profile/{msisdn}/validate | 


<a name="delete"></a>
# **delete**
> ApiResponseBoolean delete(referenceId, msisdn)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiException;
//import com.unified.music.api_client.ProfileServicesApi;


ProfileServicesApi apiInstance = new ProfileServicesApi();
String referenceId = "referenceId_example"; // String | 
Long msisdn = 789L; // Long | 
try {
    ApiResponseBoolean result = apiInstance.delete(referenceId, msisdn);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling ProfileServicesApi#delete");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **msisdn** | **Long**|  |

### Return type

[**ApiResponseBoolean**](ApiResponseBoolean.md)

### Authorization

No authorization required

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a name="get"></a>
# **get**
> ApiResponseProfile get(referenceId, msisdn)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiException;
//import com.unified.music.api_client.ProfileServicesApi;


ProfileServicesApi apiInstance = new ProfileServicesApi();
String referenceId = "referenceId_example"; // String | 
Long msisdn = 789L; // Long | 
try {
    ApiResponseProfile result = apiInstance.get(referenceId, msisdn);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling ProfileServicesApi#get");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **msisdn** | **Long**|  |

### Return type

[**ApiResponseProfile**](ApiResponseProfile.md)

### Authorization

No authorization required

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a name="insert"></a>
# **insert**
> ApiResponseBoolean insert(referenceId, msisdn, password, languageId)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiException;
//import com.unified.music.api_client.ProfileServicesApi;


ProfileServicesApi apiInstance = new ProfileServicesApi();
String referenceId = "referenceId_example"; // String | 
Long msisdn = 789L; // Long | 
String password = "password_example"; // String | 
Long languageId = 789L; // Long | 
try {
    ApiResponseBoolean result = apiInstance.insert(referenceId, msisdn, password, languageId);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling ProfileServicesApi#insert");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **msisdn** | **Long**|  | [optional]
 **password** | **String**|  | [optional]
 **languageId** | **Long**|  | [optional]

### Return type

[**ApiResponseBoolean**](ApiResponseBoolean.md)

### Authorization

No authorization required

### HTTP request headers

 - **Content-Type**: application/x-www-form-urlencoded
 - **Accept**: application/json

<a name="update"></a>
# **update**
> ApiResponseBoolean update(referenceId, msisdn, password, languageId)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiException;
//import com.unified.music.api_client.ProfileServicesApi;


ProfileServicesApi apiInstance = new ProfileServicesApi();
String referenceId = "referenceId_example"; // String | 
Long msisdn = 789L; // Long | 
String password = "password_example"; // String | 
Long languageId = 789L; // Long | 
try {
    ApiResponseBoolean result = apiInstance.update(referenceId, msisdn, password, languageId);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling ProfileServicesApi#update");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **msisdn** | **Long**|  |
 **password** | **String**|  | [optional]
 **languageId** | **Long**|  | [optional]

### Return type

[**ApiResponseBoolean**](ApiResponseBoolean.md)

### Authorization

No authorization required

### HTTP request headers

 - **Content-Type**: application/x-www-form-urlencoded
 - **Accept**: application/json

<a name="validateInsert"></a>
# **validateInsert**
> ApiResponseBoolean validateInsert(referenceId, msisdn, password, languageId)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiException;
//import com.unified.music.api_client.ProfileServicesApi;


ProfileServicesApi apiInstance = new ProfileServicesApi();
String referenceId = "referenceId_example"; // String | 
Long msisdn = 789L; // Long | 
String password = "password_example"; // String | 
Long languageId = 789L; // Long | 
try {
    ApiResponseBoolean result = apiInstance.validateInsert(referenceId, msisdn, password, languageId);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling ProfileServicesApi#validateInsert");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **msisdn** | **Long**|  | [optional]
 **password** | **String**|  | [optional]
 **languageId** | **Long**|  | [optional]

### Return type

[**ApiResponseBoolean**](ApiResponseBoolean.md)

### Authorization

No authorization required

### HTTP request headers

 - **Content-Type**: application/x-www-form-urlencoded
 - **Accept**: application/json

<a name="validateUpdate"></a>
# **validateUpdate**
> ApiResponseBoolean validateUpdate(referenceId, msisdn, password, languageId)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiException;
//import com.unified.music.api_client.ProfileServicesApi;


ProfileServicesApi apiInstance = new ProfileServicesApi();
String referenceId = "referenceId_example"; // String | 
Long msisdn = 789L; // Long | 
String password = "password_example"; // String | 
Long languageId = 789L; // Long | 
try {
    ApiResponseBoolean result = apiInstance.validateUpdate(referenceId, msisdn, password, languageId);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling ProfileServicesApi#validateUpdate");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **msisdn** | **Long**|  |
 **password** | **String**|  | [optional]
 **languageId** | **Long**|  | [optional]

### Return type

[**ApiResponseBoolean**](ApiResponseBoolean.md)

### Authorization

No authorization required

### HTTP request headers

 - **Content-Type**: application/x-www-form-urlencoded
 - **Accept**: application/json

