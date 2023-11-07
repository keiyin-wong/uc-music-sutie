# ServiceFeatureBlacklistApi

All URIs are relative to *http://localhost/music-suite*

Method | HTTP request | Description
------------- | ------------- | -------------
[**deleteByService**](ServiceFeatureBlacklistApi.md#deleteByService) | **DELETE** /service/{serviceCode}/profile/{msisdn}/service-feature-blacklist/delete-by-service | Delete service schedule blacklist setting
[**getByServiceAll**](ServiceFeatureBlacklistApi.md#getByServiceAll) | **GET** /service/{serviceCode}/profile/{msisdn}/service-feature-blacklist/all | List all service feature blacklist of the given service, msisdn, and featureId (optional)
[**insertByService**](ServiceFeatureBlacklistApi.md#insertByService) | **POST** /service/{serviceCode}/profile/{msisdn}/service-feature-blacklist/insert-by-service | Create new service feature blacklist entry, do nothing if entry already exist
[**resetAndReinsertServiceFeatureBlacklist**](ServiceFeatureBlacklistApi.md#resetAndReinsertServiceFeatureBlacklist) | **POST** /service/{serviceCode}/profile/{msisdn}/service-feature-blacklist/reset-reinsert-service-blacklist | Reset(Delete) and reinsert blacklisted service features


<a name="deleteByService"></a>
# **deleteByService**
> ApiResponseBoolean deleteByService(referenceId, serviceCode, msisdn, featureId)

Delete service schedule blacklist setting



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiClient;
//import com.unified.api_client.invoker.ApiException;
//import com.unified.api_client.invoker.Configuration;
//import com.unified.api_client.invoker.auth.*;
//import com.unified.music.api_client.ServiceFeatureBlacklistApi;

ApiClient defaultClient = Configuration.getDefaultApiClient();

// Configure API key authorization: bearerToken
ApiKeyAuth bearerToken = (ApiKeyAuth) defaultClient.getAuthentication("bearerToken");
bearerToken.setApiKey("YOUR API KEY");
// Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
//bearerToken.setApiKeyPrefix("Token");

ServiceFeatureBlacklistApi apiInstance = new ServiceFeatureBlacklistApi();
String referenceId = "referenceId_example"; // String | 
String serviceCode = "serviceCode_example"; // String | 
Long msisdn = 789L; // Long | 
Integer featureId = 56; // Integer | -1 : all features, 1 : listen playback, 2 : download & gift, 3 : deposit greeting
try {
    ApiResponseBoolean result = apiInstance.deleteByService(referenceId, serviceCode, msisdn, featureId);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling ServiceFeatureBlacklistApi#deleteByService");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **serviceCode** | **String**|  |
 **msisdn** | **Long**|  |
 **featureId** | **Integer**| -1 : all features, 1 : listen playback, 2 : download &amp; gift, 3 : deposit greeting | [optional]

### Return type

[**ApiResponseBoolean**](ApiResponseBoolean.md)

### Authorization

[bearerToken](../README.md#bearerToken)

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a name="getByServiceAll"></a>
# **getByServiceAll**
> ApiResponseListServiceFeatureBlacklist getByServiceAll(referenceId, serviceCode, msisdn, featureId)

List all service feature blacklist of the given service, msisdn, and featureId (optional)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiClient;
//import com.unified.api_client.invoker.ApiException;
//import com.unified.api_client.invoker.Configuration;
//import com.unified.api_client.invoker.auth.*;
//import com.unified.music.api_client.ServiceFeatureBlacklistApi;

ApiClient defaultClient = Configuration.getDefaultApiClient();

// Configure API key authorization: bearerToken
ApiKeyAuth bearerToken = (ApiKeyAuth) defaultClient.getAuthentication("bearerToken");
bearerToken.setApiKey("YOUR API KEY");
// Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
//bearerToken.setApiKeyPrefix("Token");

ServiceFeatureBlacklistApi apiInstance = new ServiceFeatureBlacklistApi();
String referenceId = "referenceId_example"; // String | 
String serviceCode = "serviceCode_example"; // String | 
Long msisdn = 789L; // Long | 
Integer featureId = 56; // Integer | -1 : all features, 1 : listen playback, 2 : download & gift, 3 : deposit greeting
try {
    ApiResponseListServiceFeatureBlacklist result = apiInstance.getByServiceAll(referenceId, serviceCode, msisdn, featureId);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling ServiceFeatureBlacklistApi#getByServiceAll");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **serviceCode** | **String**|  |
 **msisdn** | **Long**|  |
 **featureId** | **Integer**| -1 : all features, 1 : listen playback, 2 : download &amp; gift, 3 : deposit greeting | [optional]

### Return type

[**ApiResponseListServiceFeatureBlacklist**](ApiResponseListServiceFeatureBlacklist.md)

### Authorization

[bearerToken](../README.md#bearerToken)

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a name="insertByService"></a>
# **insertByService**
> ApiResponseBoolean insertByService(referenceId, serviceCode, msisdn, channelId, featureId)

Create new service feature blacklist entry, do nothing if entry already exist



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiClient;
//import com.unified.api_client.invoker.ApiException;
//import com.unified.api_client.invoker.Configuration;
//import com.unified.api_client.invoker.auth.*;
//import com.unified.music.api_client.ServiceFeatureBlacklistApi;

ApiClient defaultClient = Configuration.getDefaultApiClient();

// Configure API key authorization: bearerToken
ApiKeyAuth bearerToken = (ApiKeyAuth) defaultClient.getAuthentication("bearerToken");
bearerToken.setApiKey("YOUR API KEY");
// Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
//bearerToken.setApiKeyPrefix("Token");

ServiceFeatureBlacklistApi apiInstance = new ServiceFeatureBlacklistApi();
String referenceId = "referenceId_example"; // String | 
String serviceCode = "serviceCode_example"; // String | 
Long msisdn = 789L; // Long | 
Integer channelId = 56; // Integer | 
Integer featureId = 56; // Integer | -1 : all features,  1 : listen playback, 2 : download & gift, 3 : deposit greeting
try {
    ApiResponseBoolean result = apiInstance.insertByService(referenceId, serviceCode, msisdn, channelId, featureId);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling ServiceFeatureBlacklistApi#insertByService");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **serviceCode** | **String**|  |
 **msisdn** | **Long**|  |
 **channelId** | **Integer**|  |
 **featureId** | **Integer**| -1 : all features,  1 : listen playback, 2 : download &amp; gift, 3 : deposit greeting |

### Return type

[**ApiResponseBoolean**](ApiResponseBoolean.md)

### Authorization

[bearerToken](../README.md#bearerToken)

### HTTP request headers

 - **Content-Type**: application/x-www-form-urlencoded
 - **Accept**: application/json

<a name="resetAndReinsertServiceFeatureBlacklist"></a>
# **resetAndReinsertServiceFeatureBlacklist**
> ApiResponseBoolean resetAndReinsertServiceFeatureBlacklist(referenceId, serviceCode, msisdn, serviceFeatureIds)

Reset(Delete) and reinsert blacklisted service features



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiClient;
//import com.unified.api_client.invoker.ApiException;
//import com.unified.api_client.invoker.Configuration;
//import com.unified.api_client.invoker.auth.*;
//import com.unified.music.api_client.ServiceFeatureBlacklistApi;

ApiClient defaultClient = Configuration.getDefaultApiClient();

// Configure API key authorization: bearerToken
ApiKeyAuth bearerToken = (ApiKeyAuth) defaultClient.getAuthentication("bearerToken");
bearerToken.setApiKey("YOUR API KEY");
// Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
//bearerToken.setApiKeyPrefix("Token");

ServiceFeatureBlacklistApi apiInstance = new ServiceFeatureBlacklistApi();
String referenceId = "referenceId_example"; // String | 
String serviceCode = "serviceCode_example"; // String | 
Long msisdn = 789L; // Long | 
String serviceFeatureIds = "serviceFeatureIds_example"; // String | 
try {
    ApiResponseBoolean result = apiInstance.resetAndReinsertServiceFeatureBlacklist(referenceId, serviceCode, msisdn, serviceFeatureIds);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling ServiceFeatureBlacklistApi#resetAndReinsertServiceFeatureBlacklist");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **serviceCode** | **String**|  |
 **msisdn** | **Long**|  |
 **serviceFeatureIds** | **String**|  | [optional]

### Return type

[**ApiResponseBoolean**](ApiResponseBoolean.md)

### Authorization

[bearerToken](../README.md#bearerToken)

### HTTP request headers

 - **Content-Type**: application/x-www-form-urlencoded
 - **Accept**: application/json

