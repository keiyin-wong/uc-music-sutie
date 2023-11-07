# ProfileServicesApi

All URIs are relative to *http://localhost/music-suite*

Method | HTTP request | Description
------------- | ------------- | -------------
[**delete**](ProfileServicesApi.md#delete) | **DELETE** /profile/{msisdn} | 
[**get**](ProfileServicesApi.md#get) | **GET** /profile/{msisdn} | 
[**getPasswordHistory**](ProfileServicesApi.md#getPasswordHistory) | **GET** /profile/password-history/{msisdn} | Get password history by msisdn, in descending order by record_last_update
[**insert**](ProfileServicesApi.md#insert) | **POST** /profile | 
[**requestResetProfilePassword**](ProfileServicesApi.md#requestResetProfilePassword) | **PUT** /profile/request-reset-password/{msisdn} | Request for reset profile password, will trigger sending of TAC to user
[**resetProfilePassword**](ProfileServicesApi.md#resetProfilePassword) | **PUT** /profile/reset-password/{msisdn}/{tac} | Reset profile password
[**update**](ProfileServicesApi.md#update) | **PUT** /profile/{msisdn} | 
[**updateProfilePassword**](ProfileServicesApi.md#updateProfilePassword) | **PUT** /profile/password/{msisdn} | Update profile password
[**validateInsert**](ProfileServicesApi.md#validateInsert) | **POST** /profile/validate | 
[**validateUpdate**](ProfileServicesApi.md#validateUpdate) | **PUT** /profile/{msisdn}/validate | 


<a name="delete"></a>
# **delete**
> ApiResponseBoolean delete(referenceId, msisdn)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiClient;
//import com.unified.api_client.invoker.ApiException;
//import com.unified.api_client.invoker.Configuration;
//import com.unified.api_client.invoker.auth.*;
//import com.unified.music.api_client.ProfileServicesApi;

ApiClient defaultClient = Configuration.getDefaultApiClient();

// Configure API key authorization: bearerToken
ApiKeyAuth bearerToken = (ApiKeyAuth) defaultClient.getAuthentication("bearerToken");
bearerToken.setApiKey("YOUR API KEY");
// Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
//bearerToken.setApiKeyPrefix("Token");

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

[bearerToken](../README.md#bearerToken)

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a name="get"></a>
# **get**
> ApiResponseProfile get(referenceId, msisdn)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiClient;
//import com.unified.api_client.invoker.ApiException;
//import com.unified.api_client.invoker.Configuration;
//import com.unified.api_client.invoker.auth.*;
//import com.unified.music.api_client.ProfileServicesApi;

ApiClient defaultClient = Configuration.getDefaultApiClient();

// Configure API key authorization: bearerToken
ApiKeyAuth bearerToken = (ApiKeyAuth) defaultClient.getAuthentication("bearerToken");
bearerToken.setApiKey("YOUR API KEY");
// Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
//bearerToken.setApiKeyPrefix("Token");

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

[bearerToken](../README.md#bearerToken)

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a name="getPasswordHistory"></a>
# **getPasswordHistory**
> ApiResponseListProfilePasswordHistory getPasswordHistory(referenceId, msisdn)

Get password history by msisdn, in descending order by record_last_update



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiClient;
//import com.unified.api_client.invoker.ApiException;
//import com.unified.api_client.invoker.Configuration;
//import com.unified.api_client.invoker.auth.*;
//import com.unified.music.api_client.ProfileServicesApi;

ApiClient defaultClient = Configuration.getDefaultApiClient();

// Configure API key authorization: bearerToken
ApiKeyAuth bearerToken = (ApiKeyAuth) defaultClient.getAuthentication("bearerToken");
bearerToken.setApiKey("YOUR API KEY");
// Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
//bearerToken.setApiKeyPrefix("Token");

ProfileServicesApi apiInstance = new ProfileServicesApi();
String referenceId = "referenceId_example"; // String | 
Long msisdn = 789L; // Long | 
try {
    ApiResponseListProfilePasswordHistory result = apiInstance.getPasswordHistory(referenceId, msisdn);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling ProfileServicesApi#getPasswordHistory");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **msisdn** | **Long**|  |

### Return type

[**ApiResponseListProfilePasswordHistory**](ApiResponseListProfilePasswordHistory.md)

### Authorization

[bearerToken](../README.md#bearerToken)

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a name="insert"></a>
# **insert**
> ApiResponseBoolean insert(referenceId, msisdn, password, languageId, price, subType, newMsisdn)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiClient;
//import com.unified.api_client.invoker.ApiException;
//import com.unified.api_client.invoker.Configuration;
//import com.unified.api_client.invoker.auth.*;
//import com.unified.music.api_client.ProfileServicesApi;

ApiClient defaultClient = Configuration.getDefaultApiClient();

// Configure API key authorization: bearerToken
ApiKeyAuth bearerToken = (ApiKeyAuth) defaultClient.getAuthentication("bearerToken");
bearerToken.setApiKey("YOUR API KEY");
// Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
//bearerToken.setApiKeyPrefix("Token");

ProfileServicesApi apiInstance = new ProfileServicesApi();
String referenceId = "referenceId_example"; // String | 
Long msisdn = 789L; // Long | 
String password = "password_example"; // String | 
Long languageId = 789L; // Long | 
Integer price = 56; // Integer | 
Integer subType = 56; // Integer | 
Long newMsisdn = 789L; // Long | 
try {
    ApiResponseBoolean result = apiInstance.insert(referenceId, msisdn, password, languageId, price, subType, newMsisdn);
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
 **price** | **Integer**|  | [optional]
 **subType** | **Integer**|  | [optional]
 **newMsisdn** | **Long**|  | [optional]

### Return type

[**ApiResponseBoolean**](ApiResponseBoolean.md)

### Authorization

[bearerToken](../README.md#bearerToken)

### HTTP request headers

 - **Content-Type**: application/x-www-form-urlencoded
 - **Accept**: application/json

<a name="requestResetProfilePassword"></a>
# **requestResetProfilePassword**
> ApiResponseBoolean requestResetProfilePassword(referenceId, msisdn)

Request for reset profile password, will trigger sending of TAC to user



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiClient;
//import com.unified.api_client.invoker.ApiException;
//import com.unified.api_client.invoker.Configuration;
//import com.unified.api_client.invoker.auth.*;
//import com.unified.music.api_client.ProfileServicesApi;

ApiClient defaultClient = Configuration.getDefaultApiClient();

// Configure API key authorization: bearerToken
ApiKeyAuth bearerToken = (ApiKeyAuth) defaultClient.getAuthentication("bearerToken");
bearerToken.setApiKey("YOUR API KEY");
// Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
//bearerToken.setApiKeyPrefix("Token");

ProfileServicesApi apiInstance = new ProfileServicesApi();
String referenceId = "referenceId_example"; // String | 
Long msisdn = 789L; // Long | 
try {
    ApiResponseBoolean result = apiInstance.requestResetProfilePassword(referenceId, msisdn);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling ProfileServicesApi#requestResetProfilePassword");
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

[bearerToken](../README.md#bearerToken)

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json

<a name="resetProfilePassword"></a>
# **resetProfilePassword**
> ApiResponseBoolean resetProfilePassword(referenceId, msisdn, tac)

Reset profile password



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiClient;
//import com.unified.api_client.invoker.ApiException;
//import com.unified.api_client.invoker.Configuration;
//import com.unified.api_client.invoker.auth.*;
//import com.unified.music.api_client.ProfileServicesApi;

ApiClient defaultClient = Configuration.getDefaultApiClient();

// Configure API key authorization: bearerToken
ApiKeyAuth bearerToken = (ApiKeyAuth) defaultClient.getAuthentication("bearerToken");
bearerToken.setApiKey("YOUR API KEY");
// Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
//bearerToken.setApiKeyPrefix("Token");

ProfileServicesApi apiInstance = new ProfileServicesApi();
String referenceId = "referenceId_example"; // String | 
Long msisdn = 789L; // Long | 
String tac = "tac_example"; // String | 
try {
    ApiResponseBoolean result = apiInstance.resetProfilePassword(referenceId, msisdn, tac);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling ProfileServicesApi#resetProfilePassword");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **msisdn** | **Long**|  |
 **tac** | **String**|  |

### Return type

[**ApiResponseBoolean**](ApiResponseBoolean.md)

### Authorization

[bearerToken](../README.md#bearerToken)

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json

<a name="update"></a>
# **update**
> ApiResponseBoolean update(referenceId, msisdn, password, languageId, price, subType, newMsisdn)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiClient;
//import com.unified.api_client.invoker.ApiException;
//import com.unified.api_client.invoker.Configuration;
//import com.unified.api_client.invoker.auth.*;
//import com.unified.music.api_client.ProfileServicesApi;

ApiClient defaultClient = Configuration.getDefaultApiClient();

// Configure API key authorization: bearerToken
ApiKeyAuth bearerToken = (ApiKeyAuth) defaultClient.getAuthentication("bearerToken");
bearerToken.setApiKey("YOUR API KEY");
// Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
//bearerToken.setApiKeyPrefix("Token");

ProfileServicesApi apiInstance = new ProfileServicesApi();
String referenceId = "referenceId_example"; // String | 
Long msisdn = 789L; // Long | 
String password = "password_example"; // String | 
Long languageId = 789L; // Long | 
Integer price = 56; // Integer | 
Integer subType = 56; // Integer | 
Long newMsisdn = 789L; // Long | 
try {
    ApiResponseBoolean result = apiInstance.update(referenceId, msisdn, password, languageId, price, subType, newMsisdn);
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
 **price** | **Integer**|  | [optional]
 **subType** | **Integer**|  | [optional]
 **newMsisdn** | **Long**|  | [optional]

### Return type

[**ApiResponseBoolean**](ApiResponseBoolean.md)

### Authorization

[bearerToken](../README.md#bearerToken)

### HTTP request headers

 - **Content-Type**: application/x-www-form-urlencoded
 - **Accept**: application/json

<a name="updateProfilePassword"></a>
# **updateProfilePassword**
> ApiResponseBoolean updateProfilePassword(referenceId, msisdn, body)

Update profile password



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiClient;
//import com.unified.api_client.invoker.ApiException;
//import com.unified.api_client.invoker.Configuration;
//import com.unified.api_client.invoker.auth.*;
//import com.unified.music.api_client.ProfileServicesApi;

ApiClient defaultClient = Configuration.getDefaultApiClient();

// Configure API key authorization: bearerToken
ApiKeyAuth bearerToken = (ApiKeyAuth) defaultClient.getAuthentication("bearerToken");
bearerToken.setApiKey("YOUR API KEY");
// Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
//bearerToken.setApiKeyPrefix("Token");

ProfileServicesApi apiInstance = new ProfileServicesApi();
String referenceId = "referenceId_example"; // String | 
Long msisdn = 789L; // Long | 
ProfilePasswordParam body = new ProfilePasswordParam(); // ProfilePasswordParam | 
try {
    ApiResponseBoolean result = apiInstance.updateProfilePassword(referenceId, msisdn, body);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling ProfileServicesApi#updateProfilePassword");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **msisdn** | **Long**|  |
 **body** | [**ProfilePasswordParam**](ProfilePasswordParam.md)|  | [optional]

### Return type

[**ApiResponseBoolean**](ApiResponseBoolean.md)

### Authorization

[bearerToken](../README.md#bearerToken)

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json

<a name="validateInsert"></a>
# **validateInsert**
> ApiResponseBoolean validateInsert(referenceId, msisdn, password, languageId, price, subType, newMsisdn)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiClient;
//import com.unified.api_client.invoker.ApiException;
//import com.unified.api_client.invoker.Configuration;
//import com.unified.api_client.invoker.auth.*;
//import com.unified.music.api_client.ProfileServicesApi;

ApiClient defaultClient = Configuration.getDefaultApiClient();

// Configure API key authorization: bearerToken
ApiKeyAuth bearerToken = (ApiKeyAuth) defaultClient.getAuthentication("bearerToken");
bearerToken.setApiKey("YOUR API KEY");
// Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
//bearerToken.setApiKeyPrefix("Token");

ProfileServicesApi apiInstance = new ProfileServicesApi();
String referenceId = "referenceId_example"; // String | 
Long msisdn = 789L; // Long | 
String password = "password_example"; // String | 
Long languageId = 789L; // Long | 
Integer price = 56; // Integer | 
Integer subType = 56; // Integer | 
Long newMsisdn = 789L; // Long | 
try {
    ApiResponseBoolean result = apiInstance.validateInsert(referenceId, msisdn, password, languageId, price, subType, newMsisdn);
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
 **price** | **Integer**|  | [optional]
 **subType** | **Integer**|  | [optional]
 **newMsisdn** | **Long**|  | [optional]

### Return type

[**ApiResponseBoolean**](ApiResponseBoolean.md)

### Authorization

[bearerToken](../README.md#bearerToken)

### HTTP request headers

 - **Content-Type**: application/x-www-form-urlencoded
 - **Accept**: application/json

<a name="validateUpdate"></a>
# **validateUpdate**
> ApiResponseBoolean validateUpdate(referenceId, msisdn, password, languageId, price, subType, newMsisdn)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiClient;
//import com.unified.api_client.invoker.ApiException;
//import com.unified.api_client.invoker.Configuration;
//import com.unified.api_client.invoker.auth.*;
//import com.unified.music.api_client.ProfileServicesApi;

ApiClient defaultClient = Configuration.getDefaultApiClient();

// Configure API key authorization: bearerToken
ApiKeyAuth bearerToken = (ApiKeyAuth) defaultClient.getAuthentication("bearerToken");
bearerToken.setApiKey("YOUR API KEY");
// Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
//bearerToken.setApiKeyPrefix("Token");

ProfileServicesApi apiInstance = new ProfileServicesApi();
String referenceId = "referenceId_example"; // String | 
Long msisdn = 789L; // Long | 
String password = "password_example"; // String | 
Long languageId = 789L; // Long | 
Integer price = 56; // Integer | 
Integer subType = 56; // Integer | 
Long newMsisdn = 789L; // Long | 
try {
    ApiResponseBoolean result = apiInstance.validateUpdate(referenceId, msisdn, password, languageId, price, subType, newMsisdn);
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
 **price** | **Integer**|  | [optional]
 **subType** | **Integer**|  | [optional]
 **newMsisdn** | **Long**|  | [optional]

### Return type

[**ApiResponseBoolean**](ApiResponseBoolean.md)

### Authorization

[bearerToken](../README.md#bearerToken)

### HTTP request headers

 - **Content-Type**: application/x-www-form-urlencoded
 - **Accept**: application/json

