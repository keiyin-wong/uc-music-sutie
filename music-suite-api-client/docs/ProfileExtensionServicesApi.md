# ProfileExtensionServicesApi

All URIs are relative to *http://localhost/music-suite*

Method | HTTP request | Description
------------- | ------------- | -------------
[**deleteByService**](ProfileExtensionServicesApi.md#deleteByService) | **DELETE** /service/{serviceCode}/profile/{msisdn} | 
[**deleteByServicePackageId**](ProfileExtensionServicesApi.md#deleteByServicePackageId) | **DELETE** /service/{serviceCode}/profile/{msisdn}/{servicePackageId} | 
[**disableByService**](ProfileExtensionServicesApi.md#disableByService) | **PUT** /service/{serviceCode}/profile/{msisdn}/disable | 
[**enableByService**](ProfileExtensionServicesApi.md#enableByService) | **PUT** /service/{serviceCode}/profile/{msisdn}/enable | 
[**forceTerminate**](ProfileExtensionServicesApi.md#forceTerminate) | **DELETE** /service/{serviceCode}/profile/{msisdn}/channel/{channelId}/force-terminate/{reason} | 
[**getByService**](ProfileExtensionServicesApi.md#getByService) | **GET** /service/{serviceCode}/profile/{msisdn} | 
[**insertByServicePackageId**](ProfileExtensionServicesApi.md#insertByServicePackageId) | **POST** /service/{serviceCode}/profile | 
[**updateByService**](ProfileExtensionServicesApi.md#updateByService) | **PUT** /service/{serviceCode}/profile/{msisdn} | Update subscriber setting such as servicePackageId, default content, default play mode, etc
[**userDisableByService**](ProfileExtensionServicesApi.md#userDisableByService) | **PUT** /service/{serviceCode}/profile/{msisdn}/user-disable | 
[**userEnableByService**](ProfileExtensionServicesApi.md#userEnableByService) | **PUT** /service/{serviceCode}/profile/{msisdn}/user-enable | 
[**validateInsertByService**](ProfileExtensionServicesApi.md#validateInsertByService) | **POST** /service/{serviceCode}/profile/validate | 
[**validateUpdateByService**](ProfileExtensionServicesApi.md#validateUpdateByService) | **PUT** /service/{serviceCode}/profile/{msisdn}/validate | 


<a name="deleteByService"></a>
# **deleteByService**
> ApiResponseBoolean deleteByService(referenceId, serviceCode, msisdn, isRecycle)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiClient;
//import com.unified.api_client.invoker.ApiException;
//import com.unified.api_client.invoker.Configuration;
//import com.unified.api_client.invoker.auth.*;
//import com.unified.music.api_client.ProfileExtensionServicesApi;

ApiClient defaultClient = Configuration.getDefaultApiClient();

// Configure API key authorization: bearerToken
ApiKeyAuth bearerToken = (ApiKeyAuth) defaultClient.getAuthentication("bearerToken");
bearerToken.setApiKey("YOUR API KEY");
// Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
//bearerToken.setApiKeyPrefix("Token");

ProfileExtensionServicesApi apiInstance = new ProfileExtensionServicesApi();
String referenceId = "referenceId_example"; // String | 
String serviceCode = "serviceCode_example"; // String | 
Long msisdn = 789L; // Long | 
Boolean isRecycle = false; // Boolean | 
try {
    ApiResponseBoolean result = apiInstance.deleteByService(referenceId, serviceCode, msisdn, isRecycle);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling ProfileExtensionServicesApi#deleteByService");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **serviceCode** | **String**|  |
 **msisdn** | **Long**|  |
 **isRecycle** | **Boolean**|  | [optional] [default to false]

### Return type

[**ApiResponseBoolean**](ApiResponseBoolean.md)

### Authorization

[bearerToken](../README.md#bearerToken)

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a name="deleteByServicePackageId"></a>
# **deleteByServicePackageId**
> ApiResponseBoolean deleteByServicePackageId(referenceId, serviceCode, msisdn, servicePackageId)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiClient;
//import com.unified.api_client.invoker.ApiException;
//import com.unified.api_client.invoker.Configuration;
//import com.unified.api_client.invoker.auth.*;
//import com.unified.music.api_client.ProfileExtensionServicesApi;

ApiClient defaultClient = Configuration.getDefaultApiClient();

// Configure API key authorization: bearerToken
ApiKeyAuth bearerToken = (ApiKeyAuth) defaultClient.getAuthentication("bearerToken");
bearerToken.setApiKey("YOUR API KEY");
// Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
//bearerToken.setApiKeyPrefix("Token");

ProfileExtensionServicesApi apiInstance = new ProfileExtensionServicesApi();
String referenceId = "referenceId_example"; // String | 
String serviceCode = "serviceCode_example"; // String | 
Long msisdn = 789L; // Long | 
Integer servicePackageId = 56; // Integer | 
try {
    ApiResponseBoolean result = apiInstance.deleteByServicePackageId(referenceId, serviceCode, msisdn, servicePackageId);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling ProfileExtensionServicesApi#deleteByServicePackageId");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **serviceCode** | **String**|  |
 **msisdn** | **Long**|  |
 **servicePackageId** | **Integer**|  |

### Return type

[**ApiResponseBoolean**](ApiResponseBoolean.md)

### Authorization

[bearerToken](../README.md#bearerToken)

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a name="disableByService"></a>
# **disableByService**
> ApiResponseBoolean disableByService(referenceId, serviceCode, msisdn)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiClient;
//import com.unified.api_client.invoker.ApiException;
//import com.unified.api_client.invoker.Configuration;
//import com.unified.api_client.invoker.auth.*;
//import com.unified.music.api_client.ProfileExtensionServicesApi;

ApiClient defaultClient = Configuration.getDefaultApiClient();

// Configure API key authorization: bearerToken
ApiKeyAuth bearerToken = (ApiKeyAuth) defaultClient.getAuthentication("bearerToken");
bearerToken.setApiKey("YOUR API KEY");
// Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
//bearerToken.setApiKeyPrefix("Token");

ProfileExtensionServicesApi apiInstance = new ProfileExtensionServicesApi();
String referenceId = "referenceId_example"; // String | 
String serviceCode = "serviceCode_example"; // String | 
Long msisdn = 789L; // Long | 
try {
    ApiResponseBoolean result = apiInstance.disableByService(referenceId, serviceCode, msisdn);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling ProfileExtensionServicesApi#disableByService");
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

[bearerToken](../README.md#bearerToken)

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a name="enableByService"></a>
# **enableByService**
> ApiResponseBoolean enableByService(referenceId, serviceCode, msisdn)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiClient;
//import com.unified.api_client.invoker.ApiException;
//import com.unified.api_client.invoker.Configuration;
//import com.unified.api_client.invoker.auth.*;
//import com.unified.music.api_client.ProfileExtensionServicesApi;

ApiClient defaultClient = Configuration.getDefaultApiClient();

// Configure API key authorization: bearerToken
ApiKeyAuth bearerToken = (ApiKeyAuth) defaultClient.getAuthentication("bearerToken");
bearerToken.setApiKey("YOUR API KEY");
// Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
//bearerToken.setApiKeyPrefix("Token");

ProfileExtensionServicesApi apiInstance = new ProfileExtensionServicesApi();
String referenceId = "referenceId_example"; // String | 
String serviceCode = "serviceCode_example"; // String | 
Long msisdn = 789L; // Long | 
try {
    ApiResponseBoolean result = apiInstance.enableByService(referenceId, serviceCode, msisdn);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling ProfileExtensionServicesApi#enableByService");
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

[bearerToken](../README.md#bearerToken)

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a name="forceTerminate"></a>
# **forceTerminate**
> ApiResponseBoolean forceTerminate(referenceId, serviceCode, msisdn, channelId, reason)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiClient;
//import com.unified.api_client.invoker.ApiException;
//import com.unified.api_client.invoker.Configuration;
//import com.unified.api_client.invoker.auth.*;
//import com.unified.music.api_client.ProfileExtensionServicesApi;

ApiClient defaultClient = Configuration.getDefaultApiClient();

// Configure API key authorization: bearerToken
ApiKeyAuth bearerToken = (ApiKeyAuth) defaultClient.getAuthentication("bearerToken");
bearerToken.setApiKey("YOUR API KEY");
// Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
//bearerToken.setApiKeyPrefix("Token");

ProfileExtensionServicesApi apiInstance = new ProfileExtensionServicesApi();
String referenceId = "referenceId_example"; // String | 
String serviceCode = "serviceCode_example"; // String | 
Long msisdn = 789L; // Long | 
Long channelId = 789L; // Long | 
String reason = "reason_example"; // String | 
try {
    ApiResponseBoolean result = apiInstance.forceTerminate(referenceId, serviceCode, msisdn, channelId, reason);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling ProfileExtensionServicesApi#forceTerminate");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **serviceCode** | **String**|  |
 **msisdn** | **Long**|  |
 **channelId** | **Long**|  |
 **reason** | **String**|  |

### Return type

[**ApiResponseBoolean**](ApiResponseBoolean.md)

### Authorization

[bearerToken](../README.md#bearerToken)

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a name="getByService"></a>
# **getByService**
> ApiResponseProfileExtension getByService(referenceId, serviceCode, msisdn)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiClient;
//import com.unified.api_client.invoker.ApiException;
//import com.unified.api_client.invoker.Configuration;
//import com.unified.api_client.invoker.auth.*;
//import com.unified.music.api_client.ProfileExtensionServicesApi;

ApiClient defaultClient = Configuration.getDefaultApiClient();

// Configure API key authorization: bearerToken
ApiKeyAuth bearerToken = (ApiKeyAuth) defaultClient.getAuthentication("bearerToken");
bearerToken.setApiKey("YOUR API KEY");
// Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
//bearerToken.setApiKeyPrefix("Token");

ProfileExtensionServicesApi apiInstance = new ProfileExtensionServicesApi();
String referenceId = "referenceId_example"; // String | 
String serviceCode = "serviceCode_example"; // String | 
Long msisdn = 789L; // Long | 
try {
    ApiResponseProfileExtension result = apiInstance.getByService(referenceId, serviceCode, msisdn);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling ProfileExtensionServicesApi#getByService");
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

[**ApiResponseProfileExtension**](ApiResponseProfileExtension.md)

### Authorization

[bearerToken](../README.md#bearerToken)

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a name="insertByServicePackageId"></a>
# **insertByServicePackageId**
> ApiResponseBoolean insertByServicePackageId(referenceId, serviceCode, servicePackageId, msisdn, password, languageId, price, subType, newMsisdn)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiClient;
//import com.unified.api_client.invoker.ApiException;
//import com.unified.api_client.invoker.Configuration;
//import com.unified.api_client.invoker.auth.*;
//import com.unified.music.api_client.ProfileExtensionServicesApi;

ApiClient defaultClient = Configuration.getDefaultApiClient();

// Configure API key authorization: bearerToken
ApiKeyAuth bearerToken = (ApiKeyAuth) defaultClient.getAuthentication("bearerToken");
bearerToken.setApiKey("YOUR API KEY");
// Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
//bearerToken.setApiKeyPrefix("Token");

ProfileExtensionServicesApi apiInstance = new ProfileExtensionServicesApi();
String referenceId = "referenceId_example"; // String | 
String serviceCode = "serviceCode_example"; // String | 
Integer servicePackageId = 56; // Integer | 
Long msisdn = 789L; // Long | 
String password = "password_example"; // String | 
Long languageId = 789L; // Long | 
Integer price = 56; // Integer | 
Integer subType = 56; // Integer | 
Long newMsisdn = 789L; // Long | 
try {
    ApiResponseBoolean result = apiInstance.insertByServicePackageId(referenceId, serviceCode, servicePackageId, msisdn, password, languageId, price, subType, newMsisdn);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling ProfileExtensionServicesApi#insertByServicePackageId");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **serviceCode** | **String**|  |
 **servicePackageId** | **Integer**|  |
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

<a name="updateByService"></a>
# **updateByService**
> ApiResponseBoolean updateByService(referenceId, serviceCode, msisdn, password, languageId, price, subType, newMsisdn, servicePackageId, reverseEnabled, advertisementAllowed, defaultCollectionId, defaultPlaylistId, defaultKeymapId, globalShuffle, networkDefaultEnabled, greetingAsDefault, defaultGreetingId)

Update subscriber setting such as servicePackageId, default content, default play mode, etc



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiClient;
//import com.unified.api_client.invoker.ApiException;
//import com.unified.api_client.invoker.Configuration;
//import com.unified.api_client.invoker.auth.*;
//import com.unified.music.api_client.ProfileExtensionServicesApi;

ApiClient defaultClient = Configuration.getDefaultApiClient();

// Configure API key authorization: bearerToken
ApiKeyAuth bearerToken = (ApiKeyAuth) defaultClient.getAuthentication("bearerToken");
bearerToken.setApiKey("YOUR API KEY");
// Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
//bearerToken.setApiKeyPrefix("Token");

ProfileExtensionServicesApi apiInstance = new ProfileExtensionServicesApi();
String referenceId = "referenceId_example"; // String | 
String serviceCode = "serviceCode_example"; // String | 
Long msisdn = 789L; // Long | 
String password = "password_example"; // String | 
Long languageId = 789L; // Long | 
Integer price = 56; // Integer | 
Integer subType = 56; // Integer | 
Long newMsisdn = 789L; // Long | 
Integer servicePackageId = 56; // Integer | 
Boolean reverseEnabled = true; // Boolean | 
Boolean advertisementAllowed = true; // Boolean | 
Long defaultCollectionId = 789L; // Long | Default song
Long defaultPlaylistId = 789L; // Long | 
Long defaultKeymapId = 789L; // Long | 
Boolean globalShuffle = true; // Boolean | 
Boolean networkDefaultEnabled = true; // Boolean | 
Boolean greetingAsDefault = false; // Boolean | 
Long defaultGreetingId = 789L; // Long | 
try {
    ApiResponseBoolean result = apiInstance.updateByService(referenceId, serviceCode, msisdn, password, languageId, price, subType, newMsisdn, servicePackageId, reverseEnabled, advertisementAllowed, defaultCollectionId, defaultPlaylistId, defaultKeymapId, globalShuffle, networkDefaultEnabled, greetingAsDefault, defaultGreetingId);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling ProfileExtensionServicesApi#updateByService");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **serviceCode** | **String**|  |
 **msisdn** | **Long**|  |
 **password** | **String**|  | [optional]
 **languageId** | **Long**|  | [optional]
 **price** | **Integer**|  | [optional]
 **subType** | **Integer**|  | [optional]
 **newMsisdn** | **Long**|  | [optional]
 **servicePackageId** | **Integer**|  | [optional]
 **reverseEnabled** | **Boolean**|  | [optional]
 **advertisementAllowed** | **Boolean**|  | [optional]
 **defaultCollectionId** | **Long**| Default song | [optional]
 **defaultPlaylistId** | **Long**|  | [optional]
 **defaultKeymapId** | **Long**|  | [optional]
 **globalShuffle** | **Boolean**|  | [optional]
 **networkDefaultEnabled** | **Boolean**|  | [optional]
 **greetingAsDefault** | **Boolean**|  | [optional] [default to false]
 **defaultGreetingId** | **Long**|  | [optional]

### Return type

[**ApiResponseBoolean**](ApiResponseBoolean.md)

### Authorization

[bearerToken](../README.md#bearerToken)

### HTTP request headers

 - **Content-Type**: application/x-www-form-urlencoded
 - **Accept**: application/json

<a name="userDisableByService"></a>
# **userDisableByService**
> ApiResponseBoolean userDisableByService(referenceId, serviceCode, msisdn)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiClient;
//import com.unified.api_client.invoker.ApiException;
//import com.unified.api_client.invoker.Configuration;
//import com.unified.api_client.invoker.auth.*;
//import com.unified.music.api_client.ProfileExtensionServicesApi;

ApiClient defaultClient = Configuration.getDefaultApiClient();

// Configure API key authorization: bearerToken
ApiKeyAuth bearerToken = (ApiKeyAuth) defaultClient.getAuthentication("bearerToken");
bearerToken.setApiKey("YOUR API KEY");
// Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
//bearerToken.setApiKeyPrefix("Token");

ProfileExtensionServicesApi apiInstance = new ProfileExtensionServicesApi();
String referenceId = "referenceId_example"; // String | 
String serviceCode = "serviceCode_example"; // String | 
Long msisdn = 789L; // Long | 
try {
    ApiResponseBoolean result = apiInstance.userDisableByService(referenceId, serviceCode, msisdn);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling ProfileExtensionServicesApi#userDisableByService");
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

[bearerToken](../README.md#bearerToken)

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a name="userEnableByService"></a>
# **userEnableByService**
> ApiResponseBoolean userEnableByService(referenceId, serviceCode, msisdn)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiClient;
//import com.unified.api_client.invoker.ApiException;
//import com.unified.api_client.invoker.Configuration;
//import com.unified.api_client.invoker.auth.*;
//import com.unified.music.api_client.ProfileExtensionServicesApi;

ApiClient defaultClient = Configuration.getDefaultApiClient();

// Configure API key authorization: bearerToken
ApiKeyAuth bearerToken = (ApiKeyAuth) defaultClient.getAuthentication("bearerToken");
bearerToken.setApiKey("YOUR API KEY");
// Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
//bearerToken.setApiKeyPrefix("Token");

ProfileExtensionServicesApi apiInstance = new ProfileExtensionServicesApi();
String referenceId = "referenceId_example"; // String | 
String serviceCode = "serviceCode_example"; // String | 
Long msisdn = 789L; // Long | 
try {
    ApiResponseBoolean result = apiInstance.userEnableByService(referenceId, serviceCode, msisdn);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling ProfileExtensionServicesApi#userEnableByService");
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

[bearerToken](../README.md#bearerToken)

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a name="validateInsertByService"></a>
# **validateInsertByService**
> ApiResponseBoolean validateInsertByService(referenceId, serviceCode, msisdn, servicePackageId, password, languageId, price, subType, newMsisdn)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiClient;
//import com.unified.api_client.invoker.ApiException;
//import com.unified.api_client.invoker.Configuration;
//import com.unified.api_client.invoker.auth.*;
//import com.unified.music.api_client.ProfileExtensionServicesApi;

ApiClient defaultClient = Configuration.getDefaultApiClient();

// Configure API key authorization: bearerToken
ApiKeyAuth bearerToken = (ApiKeyAuth) defaultClient.getAuthentication("bearerToken");
bearerToken.setApiKey("YOUR API KEY");
// Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
//bearerToken.setApiKeyPrefix("Token");

ProfileExtensionServicesApi apiInstance = new ProfileExtensionServicesApi();
String referenceId = "referenceId_example"; // String | 
String serviceCode = "serviceCode_example"; // String | 
Long msisdn = 789L; // Long | 
Integer servicePackageId = 56; // Integer | 
String password = "password_example"; // String | 
Long languageId = 789L; // Long | 
Integer price = 56; // Integer | 
Integer subType = 56; // Integer | 
Long newMsisdn = 789L; // Long | 
try {
    ApiResponseBoolean result = apiInstance.validateInsertByService(referenceId, serviceCode, msisdn, servicePackageId, password, languageId, price, subType, newMsisdn);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling ProfileExtensionServicesApi#validateInsertByService");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **serviceCode** | **String**|  |
 **msisdn** | **Long**|  |
 **servicePackageId** | **Integer**|  |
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

<a name="validateUpdateByService"></a>
# **validateUpdateByService**
> ApiResponseBoolean validateUpdateByService(referenceId, serviceCode, msisdn, password, languageId, price, subType, newMsisdn, servicePackageId, reverseEnabled, advertisementAllowed, defaultCollectionId, defaultPlaylistId, defaultKeymapId, globalShuffle, networkDefaultEnabled, greetingAsDefault, defaultGreetingId)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiClient;
//import com.unified.api_client.invoker.ApiException;
//import com.unified.api_client.invoker.Configuration;
//import com.unified.api_client.invoker.auth.*;
//import com.unified.music.api_client.ProfileExtensionServicesApi;

ApiClient defaultClient = Configuration.getDefaultApiClient();

// Configure API key authorization: bearerToken
ApiKeyAuth bearerToken = (ApiKeyAuth) defaultClient.getAuthentication("bearerToken");
bearerToken.setApiKey("YOUR API KEY");
// Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
//bearerToken.setApiKeyPrefix("Token");

ProfileExtensionServicesApi apiInstance = new ProfileExtensionServicesApi();
String referenceId = "referenceId_example"; // String | 
String serviceCode = "serviceCode_example"; // String | 
Long msisdn = 789L; // Long | 
String password = "password_example"; // String | 
Long languageId = 789L; // Long | 
Integer price = 56; // Integer | 
Integer subType = 56; // Integer | 
Long newMsisdn = 789L; // Long | 
Integer servicePackageId = 56; // Integer | 
Boolean reverseEnabled = true; // Boolean | 
Boolean advertisementAllowed = true; // Boolean | 
Long defaultCollectionId = 789L; // Long | Default song
Long defaultPlaylistId = 789L; // Long | 
Long defaultKeymapId = 789L; // Long | 
Boolean globalShuffle = true; // Boolean | 
Boolean networkDefaultEnabled = true; // Boolean | 
Boolean greetingAsDefault = false; // Boolean | 
Long defaultGreetingId = 789L; // Long | 
try {
    ApiResponseBoolean result = apiInstance.validateUpdateByService(referenceId, serviceCode, msisdn, password, languageId, price, subType, newMsisdn, servicePackageId, reverseEnabled, advertisementAllowed, defaultCollectionId, defaultPlaylistId, defaultKeymapId, globalShuffle, networkDefaultEnabled, greetingAsDefault, defaultGreetingId);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling ProfileExtensionServicesApi#validateUpdateByService");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **serviceCode** | **String**|  |
 **msisdn** | **Long**|  |
 **password** | **String**|  | [optional]
 **languageId** | **Long**|  | [optional]
 **price** | **Integer**|  | [optional]
 **subType** | **Integer**|  | [optional]
 **newMsisdn** | **Long**|  | [optional]
 **servicePackageId** | **Integer**|  | [optional]
 **reverseEnabled** | **Boolean**|  | [optional]
 **advertisementAllowed** | **Boolean**|  | [optional]
 **defaultCollectionId** | **Long**| Default song | [optional]
 **defaultPlaylistId** | **Long**|  | [optional]
 **defaultKeymapId** | **Long**|  | [optional]
 **globalShuffle** | **Boolean**|  | [optional]
 **networkDefaultEnabled** | **Boolean**|  | [optional]
 **greetingAsDefault** | **Boolean**|  | [optional] [default to false]
 **defaultGreetingId** | **Long**|  | [optional]

### Return type

[**ApiResponseBoolean**](ApiResponseBoolean.md)

### Authorization

[bearerToken](../README.md#bearerToken)

### HTTP request headers

 - **Content-Type**: application/x-www-form-urlencoded
 - **Accept**: application/json

