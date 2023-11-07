# PlaylistServicesApi

All URIs are relative to *http://localhost/music-suite*

Method | HTTP request | Description
------------- | ------------- | -------------
[**deleteByService**](PlaylistServicesApi.md#deleteByService) | **DELETE** /service/{serviceCode}/profile/{msisdn}/playlist/{playlistId} | 
[**deleteItemByService**](PlaylistServicesApi.md#deleteItemByService) | **DELETE** /service/{serviceCode}/profile/{msisdn}/playlist/{playlistId}/item/{itemId} | 
[**disableByService**](PlaylistServicesApi.md#disableByService) | **PUT** /service/{serviceCode}/profile/{msisdn}/playlist/{playlistId}/disable | 
[**enableByService**](PlaylistServicesApi.md#enableByService) | **PUT** /service/{serviceCode}/profile/{msisdn}/playlist/{playlistId}/enable | 
[**getByServiceAll**](PlaylistServicesApi.md#getByServiceAll) | **GET** /service/{serviceCode}/profile/{msisdn}/playlist/all | 
[**getByServiceAndId**](PlaylistServicesApi.md#getByServiceAndId) | **GET** /service/{serviceCode}/profile/{msisdn}/playlist/{playlistId} | 
[**insertByService**](PlaylistServicesApi.md#insertByService) | **POST** /service/{serviceCode}/profile/{msisdn}/playlist | 
[**insertItemByService**](PlaylistServicesApi.md#insertItemByService) | **POST** /service/{serviceCode}/profile/{msisdn}/playlist/{playlistId}/item | 
[**updateByService**](PlaylistServicesApi.md#updateByService) | **PUT** /service/{serviceCode}/profile/{msisdn}/playlist/{playlistId} | 
[**validateInsertByService**](PlaylistServicesApi.md#validateInsertByService) | **POST** /service/{serviceCode}/profile/{msisdn}/playlist/validate | 
[**validateInsertItemByService**](PlaylistServicesApi.md#validateInsertItemByService) | **POST** /service/{serviceCode}/profile/{msisdn}/playlist/{playlistId}/item/validate | 
[**validateUpdateByService**](PlaylistServicesApi.md#validateUpdateByService) | **PUT** /service/{serviceCode}/profile/{msisdn}/playlist/{playlistId}/validate | 


<a name="deleteByService"></a>
# **deleteByService**
> ApiResponseBoolean deleteByService(referenceId, serviceCode, msisdn, playlistId)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiClient;
//import com.unified.api_client.invoker.ApiException;
//import com.unified.api_client.invoker.Configuration;
//import com.unified.api_client.invoker.auth.*;
//import com.unified.music.api_client.PlaylistServicesApi;

ApiClient defaultClient = Configuration.getDefaultApiClient();

// Configure API key authorization: bearerToken
ApiKeyAuth bearerToken = (ApiKeyAuth) defaultClient.getAuthentication("bearerToken");
bearerToken.setApiKey("YOUR API KEY");
// Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
//bearerToken.setApiKeyPrefix("Token");

PlaylistServicesApi apiInstance = new PlaylistServicesApi();
String referenceId = "referenceId_example"; // String | 
String serviceCode = "serviceCode_example"; // String | 
Long msisdn = 789L; // Long | 
Long playlistId = 789L; // Long | 
try {
    ApiResponseBoolean result = apiInstance.deleteByService(referenceId, serviceCode, msisdn, playlistId);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling PlaylistServicesApi#deleteByService");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **serviceCode** | **String**|  |
 **msisdn** | **Long**|  |
 **playlistId** | **Long**|  |

### Return type

[**ApiResponseBoolean**](ApiResponseBoolean.md)

### Authorization

[bearerToken](../README.md#bearerToken)

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a name="deleteItemByService"></a>
# **deleteItemByService**
> ApiResponseBoolean deleteItemByService(referenceId, serviceCode, msisdn, playlistId, itemId)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiClient;
//import com.unified.api_client.invoker.ApiException;
//import com.unified.api_client.invoker.Configuration;
//import com.unified.api_client.invoker.auth.*;
//import com.unified.music.api_client.PlaylistServicesApi;

ApiClient defaultClient = Configuration.getDefaultApiClient();

// Configure API key authorization: bearerToken
ApiKeyAuth bearerToken = (ApiKeyAuth) defaultClient.getAuthentication("bearerToken");
bearerToken.setApiKey("YOUR API KEY");
// Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
//bearerToken.setApiKeyPrefix("Token");

PlaylistServicesApi apiInstance = new PlaylistServicesApi();
String referenceId = "referenceId_example"; // String | 
String serviceCode = "serviceCode_example"; // String | 
Long msisdn = 789L; // Long | 
Long playlistId = 789L; // Long | 
Long itemId = 789L; // Long | 
try {
    ApiResponseBoolean result = apiInstance.deleteItemByService(referenceId, serviceCode, msisdn, playlistId, itemId);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling PlaylistServicesApi#deleteItemByService");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **serviceCode** | **String**|  |
 **msisdn** | **Long**|  |
 **playlistId** | **Long**|  |
 **itemId** | **Long**|  |

### Return type

[**ApiResponseBoolean**](ApiResponseBoolean.md)

### Authorization

[bearerToken](../README.md#bearerToken)

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a name="disableByService"></a>
# **disableByService**
> ApiResponseBoolean disableByService(referenceId, serviceCode, msisdn, playlistId)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiClient;
//import com.unified.api_client.invoker.ApiException;
//import com.unified.api_client.invoker.Configuration;
//import com.unified.api_client.invoker.auth.*;
//import com.unified.music.api_client.PlaylistServicesApi;

ApiClient defaultClient = Configuration.getDefaultApiClient();

// Configure API key authorization: bearerToken
ApiKeyAuth bearerToken = (ApiKeyAuth) defaultClient.getAuthentication("bearerToken");
bearerToken.setApiKey("YOUR API KEY");
// Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
//bearerToken.setApiKeyPrefix("Token");

PlaylistServicesApi apiInstance = new PlaylistServicesApi();
String referenceId = "referenceId_example"; // String | 
String serviceCode = "serviceCode_example"; // String | 
Long msisdn = 789L; // Long | 
Long playlistId = 789L; // Long | 
try {
    ApiResponseBoolean result = apiInstance.disableByService(referenceId, serviceCode, msisdn, playlistId);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling PlaylistServicesApi#disableByService");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **serviceCode** | **String**|  |
 **msisdn** | **Long**|  |
 **playlistId** | **Long**|  |

### Return type

[**ApiResponseBoolean**](ApiResponseBoolean.md)

### Authorization

[bearerToken](../README.md#bearerToken)

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a name="enableByService"></a>
# **enableByService**
> ApiResponseBoolean enableByService(referenceId, serviceCode, msisdn, playlistId)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiClient;
//import com.unified.api_client.invoker.ApiException;
//import com.unified.api_client.invoker.Configuration;
//import com.unified.api_client.invoker.auth.*;
//import com.unified.music.api_client.PlaylistServicesApi;

ApiClient defaultClient = Configuration.getDefaultApiClient();

// Configure API key authorization: bearerToken
ApiKeyAuth bearerToken = (ApiKeyAuth) defaultClient.getAuthentication("bearerToken");
bearerToken.setApiKey("YOUR API KEY");
// Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
//bearerToken.setApiKeyPrefix("Token");

PlaylistServicesApi apiInstance = new PlaylistServicesApi();
String referenceId = "referenceId_example"; // String | 
String serviceCode = "serviceCode_example"; // String | 
Long msisdn = 789L; // Long | 
Long playlistId = 789L; // Long | 
try {
    ApiResponseBoolean result = apiInstance.enableByService(referenceId, serviceCode, msisdn, playlistId);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling PlaylistServicesApi#enableByService");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **serviceCode** | **String**|  |
 **msisdn** | **Long**|  |
 **playlistId** | **Long**|  |

### Return type

[**ApiResponseBoolean**](ApiResponseBoolean.md)

### Authorization

[bearerToken](../README.md#bearerToken)

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a name="getByServiceAll"></a>
# **getByServiceAll**
> ApiResponseListPlaylist getByServiceAll(referenceId, serviceCode, msisdn)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiClient;
//import com.unified.api_client.invoker.ApiException;
//import com.unified.api_client.invoker.Configuration;
//import com.unified.api_client.invoker.auth.*;
//import com.unified.music.api_client.PlaylistServicesApi;

ApiClient defaultClient = Configuration.getDefaultApiClient();

// Configure API key authorization: bearerToken
ApiKeyAuth bearerToken = (ApiKeyAuth) defaultClient.getAuthentication("bearerToken");
bearerToken.setApiKey("YOUR API KEY");
// Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
//bearerToken.setApiKeyPrefix("Token");

PlaylistServicesApi apiInstance = new PlaylistServicesApi();
String referenceId = "referenceId_example"; // String | 
String serviceCode = "serviceCode_example"; // String | 
Long msisdn = 789L; // Long | 
try {
    ApiResponseListPlaylist result = apiInstance.getByServiceAll(referenceId, serviceCode, msisdn);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling PlaylistServicesApi#getByServiceAll");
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

[**ApiResponseListPlaylist**](ApiResponseListPlaylist.md)

### Authorization

[bearerToken](../README.md#bearerToken)

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a name="getByServiceAndId"></a>
# **getByServiceAndId**
> ApiResponsePlaylist getByServiceAndId(referenceId, serviceCode, msisdn, playlistId)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiClient;
//import com.unified.api_client.invoker.ApiException;
//import com.unified.api_client.invoker.Configuration;
//import com.unified.api_client.invoker.auth.*;
//import com.unified.music.api_client.PlaylistServicesApi;

ApiClient defaultClient = Configuration.getDefaultApiClient();

// Configure API key authorization: bearerToken
ApiKeyAuth bearerToken = (ApiKeyAuth) defaultClient.getAuthentication("bearerToken");
bearerToken.setApiKey("YOUR API KEY");
// Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
//bearerToken.setApiKeyPrefix("Token");

PlaylistServicesApi apiInstance = new PlaylistServicesApi();
String referenceId = "referenceId_example"; // String | 
String serviceCode = "serviceCode_example"; // String | 
Long msisdn = 789L; // Long | 
Long playlistId = 789L; // Long | 
try {
    ApiResponsePlaylist result = apiInstance.getByServiceAndId(referenceId, serviceCode, msisdn, playlistId);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling PlaylistServicesApi#getByServiceAndId");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **serviceCode** | **String**|  |
 **msisdn** | **Long**|  |
 **playlistId** | **Long**|  |

### Return type

[**ApiResponsePlaylist**](ApiResponsePlaylist.md)

### Authorization

[bearerToken](../README.md#bearerToken)

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a name="insertByService"></a>
# **insertByService**
> ApiResponseBoolean insertByService(referenceId, serviceCode, msisdn, name, currentPosition, shuffle)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiClient;
//import com.unified.api_client.invoker.ApiException;
//import com.unified.api_client.invoker.Configuration;
//import com.unified.api_client.invoker.auth.*;
//import com.unified.music.api_client.PlaylistServicesApi;

ApiClient defaultClient = Configuration.getDefaultApiClient();

// Configure API key authorization: bearerToken
ApiKeyAuth bearerToken = (ApiKeyAuth) defaultClient.getAuthentication("bearerToken");
bearerToken.setApiKey("YOUR API KEY");
// Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
//bearerToken.setApiKeyPrefix("Token");

PlaylistServicesApi apiInstance = new PlaylistServicesApi();
String referenceId = "referenceId_example"; // String | 
String serviceCode = "serviceCode_example"; // String | 
Long msisdn = 789L; // Long | 
String name = "name_example"; // String | 
Integer currentPosition = 56; // Integer | 
Boolean shuffle = true; // Boolean | 
try {
    ApiResponseBoolean result = apiInstance.insertByService(referenceId, serviceCode, msisdn, name, currentPosition, shuffle);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling PlaylistServicesApi#insertByService");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **serviceCode** | **String**|  |
 **msisdn** | **Long**|  |
 **name** | **String**|  | [optional]
 **currentPosition** | **Integer**|  | [optional]
 **shuffle** | **Boolean**|  | [optional]

### Return type

[**ApiResponseBoolean**](ApiResponseBoolean.md)

### Authorization

[bearerToken](../README.md#bearerToken)

### HTTP request headers

 - **Content-Type**: application/x-www-form-urlencoded
 - **Accept**: application/json

<a name="insertItemByService"></a>
# **insertItemByService**
> ApiResponseBoolean insertItemByService(referenceId, serviceCode, msisdn, playlistId, collectionId)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiClient;
//import com.unified.api_client.invoker.ApiException;
//import com.unified.api_client.invoker.Configuration;
//import com.unified.api_client.invoker.auth.*;
//import com.unified.music.api_client.PlaylistServicesApi;

ApiClient defaultClient = Configuration.getDefaultApiClient();

// Configure API key authorization: bearerToken
ApiKeyAuth bearerToken = (ApiKeyAuth) defaultClient.getAuthentication("bearerToken");
bearerToken.setApiKey("YOUR API KEY");
// Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
//bearerToken.setApiKeyPrefix("Token");

PlaylistServicesApi apiInstance = new PlaylistServicesApi();
String referenceId = "referenceId_example"; // String | 
String serviceCode = "serviceCode_example"; // String | 
Long msisdn = 789L; // Long | 
Long playlistId = 789L; // Long | 
Long collectionId = 789L; // Long | 
try {
    ApiResponseBoolean result = apiInstance.insertItemByService(referenceId, serviceCode, msisdn, playlistId, collectionId);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling PlaylistServicesApi#insertItemByService");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **serviceCode** | **String**|  |
 **msisdn** | **Long**|  |
 **playlistId** | **Long**|  |
 **collectionId** | **Long**|  | [optional]

### Return type

[**ApiResponseBoolean**](ApiResponseBoolean.md)

### Authorization

[bearerToken](../README.md#bearerToken)

### HTTP request headers

 - **Content-Type**: application/x-www-form-urlencoded
 - **Accept**: application/json

<a name="updateByService"></a>
# **updateByService**
> ApiResponseBoolean updateByService(referenceId, serviceCode, msisdn, playlistId, name, currentPosition, shuffle)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiClient;
//import com.unified.api_client.invoker.ApiException;
//import com.unified.api_client.invoker.Configuration;
//import com.unified.api_client.invoker.auth.*;
//import com.unified.music.api_client.PlaylistServicesApi;

ApiClient defaultClient = Configuration.getDefaultApiClient();

// Configure API key authorization: bearerToken
ApiKeyAuth bearerToken = (ApiKeyAuth) defaultClient.getAuthentication("bearerToken");
bearerToken.setApiKey("YOUR API KEY");
// Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
//bearerToken.setApiKeyPrefix("Token");

PlaylistServicesApi apiInstance = new PlaylistServicesApi();
String referenceId = "referenceId_example"; // String | 
String serviceCode = "serviceCode_example"; // String | 
Long msisdn = 789L; // Long | 
Long playlistId = 789L; // Long | 
String name = "name_example"; // String | 
Integer currentPosition = 56; // Integer | 
Boolean shuffle = true; // Boolean | 
try {
    ApiResponseBoolean result = apiInstance.updateByService(referenceId, serviceCode, msisdn, playlistId, name, currentPosition, shuffle);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling PlaylistServicesApi#updateByService");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **serviceCode** | **String**|  |
 **msisdn** | **Long**|  |
 **playlistId** | **Long**|  |
 **name** | **String**|  | [optional]
 **currentPosition** | **Integer**|  | [optional]
 **shuffle** | **Boolean**|  | [optional]

### Return type

[**ApiResponseBoolean**](ApiResponseBoolean.md)

### Authorization

[bearerToken](../README.md#bearerToken)

### HTTP request headers

 - **Content-Type**: application/x-www-form-urlencoded
 - **Accept**: application/json

<a name="validateInsertByService"></a>
# **validateInsertByService**
> ApiResponseBoolean validateInsertByService(referenceId, serviceCode, msisdn, name, currentPosition, shuffle)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiClient;
//import com.unified.api_client.invoker.ApiException;
//import com.unified.api_client.invoker.Configuration;
//import com.unified.api_client.invoker.auth.*;
//import com.unified.music.api_client.PlaylistServicesApi;

ApiClient defaultClient = Configuration.getDefaultApiClient();

// Configure API key authorization: bearerToken
ApiKeyAuth bearerToken = (ApiKeyAuth) defaultClient.getAuthentication("bearerToken");
bearerToken.setApiKey("YOUR API KEY");
// Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
//bearerToken.setApiKeyPrefix("Token");

PlaylistServicesApi apiInstance = new PlaylistServicesApi();
String referenceId = "referenceId_example"; // String | 
String serviceCode = "serviceCode_example"; // String | 
Long msisdn = 789L; // Long | 
String name = "name_example"; // String | 
Integer currentPosition = 56; // Integer | 
Boolean shuffle = true; // Boolean | 
try {
    ApiResponseBoolean result = apiInstance.validateInsertByService(referenceId, serviceCode, msisdn, name, currentPosition, shuffle);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling PlaylistServicesApi#validateInsertByService");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **serviceCode** | **String**|  |
 **msisdn** | **Long**|  |
 **name** | **String**|  | [optional]
 **currentPosition** | **Integer**|  | [optional]
 **shuffle** | **Boolean**|  | [optional]

### Return type

[**ApiResponseBoolean**](ApiResponseBoolean.md)

### Authorization

[bearerToken](../README.md#bearerToken)

### HTTP request headers

 - **Content-Type**: application/x-www-form-urlencoded
 - **Accept**: application/json

<a name="validateInsertItemByService"></a>
# **validateInsertItemByService**
> ApiResponseBoolean validateInsertItemByService(referenceId, serviceCode, msisdn, playlistId, collectionId)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiClient;
//import com.unified.api_client.invoker.ApiException;
//import com.unified.api_client.invoker.Configuration;
//import com.unified.api_client.invoker.auth.*;
//import com.unified.music.api_client.PlaylistServicesApi;

ApiClient defaultClient = Configuration.getDefaultApiClient();

// Configure API key authorization: bearerToken
ApiKeyAuth bearerToken = (ApiKeyAuth) defaultClient.getAuthentication("bearerToken");
bearerToken.setApiKey("YOUR API KEY");
// Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
//bearerToken.setApiKeyPrefix("Token");

PlaylistServicesApi apiInstance = new PlaylistServicesApi();
String referenceId = "referenceId_example"; // String | 
String serviceCode = "serviceCode_example"; // String | 
Long msisdn = 789L; // Long | 
Long playlistId = 789L; // Long | 
Long collectionId = 789L; // Long | 
try {
    ApiResponseBoolean result = apiInstance.validateInsertItemByService(referenceId, serviceCode, msisdn, playlistId, collectionId);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling PlaylistServicesApi#validateInsertItemByService");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **serviceCode** | **String**|  |
 **msisdn** | **Long**|  |
 **playlistId** | **Long**|  |
 **collectionId** | **Long**|  | [optional]

### Return type

[**ApiResponseBoolean**](ApiResponseBoolean.md)

### Authorization

[bearerToken](../README.md#bearerToken)

### HTTP request headers

 - **Content-Type**: application/x-www-form-urlencoded
 - **Accept**: application/json

<a name="validateUpdateByService"></a>
# **validateUpdateByService**
> ApiResponseBoolean validateUpdateByService(referenceId, serviceCode, msisdn, playlistId, name, currentPosition, shuffle)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiClient;
//import com.unified.api_client.invoker.ApiException;
//import com.unified.api_client.invoker.Configuration;
//import com.unified.api_client.invoker.auth.*;
//import com.unified.music.api_client.PlaylistServicesApi;

ApiClient defaultClient = Configuration.getDefaultApiClient();

// Configure API key authorization: bearerToken
ApiKeyAuth bearerToken = (ApiKeyAuth) defaultClient.getAuthentication("bearerToken");
bearerToken.setApiKey("YOUR API KEY");
// Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
//bearerToken.setApiKeyPrefix("Token");

PlaylistServicesApi apiInstance = new PlaylistServicesApi();
String referenceId = "referenceId_example"; // String | 
String serviceCode = "serviceCode_example"; // String | 
Long msisdn = 789L; // Long | 
Long playlistId = 789L; // Long | 
String name = "name_example"; // String | 
Integer currentPosition = 56; // Integer | 
Boolean shuffle = true; // Boolean | 
try {
    ApiResponseBoolean result = apiInstance.validateUpdateByService(referenceId, serviceCode, msisdn, playlistId, name, currentPosition, shuffle);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling PlaylistServicesApi#validateUpdateByService");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **serviceCode** | **String**|  |
 **msisdn** | **Long**|  |
 **playlistId** | **Long**|  |
 **name** | **String**|  | [optional]
 **currentPosition** | **Integer**|  | [optional]
 **shuffle** | **Boolean**|  | [optional]

### Return type

[**ApiResponseBoolean**](ApiResponseBoolean.md)

### Authorization

[bearerToken](../README.md#bearerToken)

### HTTP request headers

 - **Content-Type**: application/x-www-form-urlencoded
 - **Accept**: application/json

