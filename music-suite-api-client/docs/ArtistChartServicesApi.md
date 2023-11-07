# ArtistChartServicesApi

All URIs are relative to *http://localhost/music-suite*

Method | HTTP request | Description
------------- | ------------- | -------------
[**deleteById**](ArtistChartServicesApi.md#deleteById) | **DELETE** /chart/artist/{id} | 
[**deleteTranslationById**](ArtistChartServicesApi.md#deleteTranslationById) | **DELETE** /chart/artist/{id}/translation/{translationId} | 
[**getAll**](ArtistChartServicesApi.md#getAll) | **GET** /chart/artist/all | 
[**getById**](ArtistChartServicesApi.md#getById) | **GET** /chart/artist/{id} | 
[**insert**](ArtistChartServicesApi.md#insert) | **POST** /chart/artist | 
[**insertTranslation**](ArtistChartServicesApi.md#insertTranslation) | **POST** /chart/artist/{id}/translation | 
[**update**](ArtistChartServicesApi.md#update) | **PUT** /chart/artist/{id} | 
[**validateName**](ArtistChartServicesApi.md#validateName) | **POST** /chart/artist/validate/name | 
[**validatePromptFile**](ArtistChartServicesApi.md#validatePromptFile) | **POST** /chart/artist/validate/promptFile | 
[**validateTranslationLanguageId**](ArtistChartServicesApi.md#validateTranslationLanguageId) | **POST** /chart/artist/{id}/translation/validate/languageId | 
[**validateTranslationName**](ArtistChartServicesApi.md#validateTranslationName) | **POST** /chart/artist/{id}/translation/validate/name | 
[**validateTranslationPromptFile**](ArtistChartServicesApi.md#validateTranslationPromptFile) | **POST** /chart/artist/{id}/translation/validate/promptFile | 


<a name="deleteById"></a>
# **deleteById**
> ApiResponseBoolean deleteById(referenceId, id)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiClient;
//import com.unified.api_client.invoker.ApiException;
//import com.unified.api_client.invoker.Configuration;
//import com.unified.api_client.invoker.auth.*;
//import com.unified.music.api_client.ArtistChartServicesApi;

ApiClient defaultClient = Configuration.getDefaultApiClient();

// Configure API key authorization: bearerToken
ApiKeyAuth bearerToken = (ApiKeyAuth) defaultClient.getAuthentication("bearerToken");
bearerToken.setApiKey("YOUR API KEY");
// Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
//bearerToken.setApiKeyPrefix("Token");

ArtistChartServicesApi apiInstance = new ArtistChartServicesApi();
String referenceId = "referenceId_example"; // String | 
Long id = 789L; // Long | 
try {
    ApiResponseBoolean result = apiInstance.deleteById(referenceId, id);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling ArtistChartServicesApi#deleteById");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **id** | **Long**|  |

### Return type

[**ApiResponseBoolean**](ApiResponseBoolean.md)

### Authorization

[bearerToken](../README.md#bearerToken)

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a name="deleteTranslationById"></a>
# **deleteTranslationById**
> ApiResponseBoolean deleteTranslationById(referenceId, id, translationId)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiClient;
//import com.unified.api_client.invoker.ApiException;
//import com.unified.api_client.invoker.Configuration;
//import com.unified.api_client.invoker.auth.*;
//import com.unified.music.api_client.ArtistChartServicesApi;

ApiClient defaultClient = Configuration.getDefaultApiClient();

// Configure API key authorization: bearerToken
ApiKeyAuth bearerToken = (ApiKeyAuth) defaultClient.getAuthentication("bearerToken");
bearerToken.setApiKey("YOUR API KEY");
// Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
//bearerToken.setApiKeyPrefix("Token");

ArtistChartServicesApi apiInstance = new ArtistChartServicesApi();
String referenceId = "referenceId_example"; // String | 
Long id = 789L; // Long | 
Long translationId = 789L; // Long | 
try {
    ApiResponseBoolean result = apiInstance.deleteTranslationById(referenceId, id, translationId);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling ArtistChartServicesApi#deleteTranslationById");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **id** | **Long**|  |
 **translationId** | **Long**|  |

### Return type

[**ApiResponseBoolean**](ApiResponseBoolean.md)

### Authorization

[bearerToken](../README.md#bearerToken)

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a name="getAll"></a>
# **getAll**
> ApiResponseApiPaginationChartArtist getAll(referenceId, pageNumber, pageSize)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiClient;
//import com.unified.api_client.invoker.ApiException;
//import com.unified.api_client.invoker.Configuration;
//import com.unified.api_client.invoker.auth.*;
//import com.unified.music.api_client.ArtistChartServicesApi;

ApiClient defaultClient = Configuration.getDefaultApiClient();

// Configure API key authorization: bearerToken
ApiKeyAuth bearerToken = (ApiKeyAuth) defaultClient.getAuthentication("bearerToken");
bearerToken.setApiKey("YOUR API KEY");
// Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
//bearerToken.setApiKeyPrefix("Token");

ArtistChartServicesApi apiInstance = new ArtistChartServicesApi();
String referenceId = "referenceId_example"; // String | 
Integer pageNumber = 56; // Integer | 
Integer pageSize = 56; // Integer | 
try {
    ApiResponseApiPaginationChartArtist result = apiInstance.getAll(referenceId, pageNumber, pageSize);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling ArtistChartServicesApi#getAll");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **pageNumber** | **Integer**|  | [optional]
 **pageSize** | **Integer**|  | [optional]

### Return type

[**ApiResponseApiPaginationChartArtist**](ApiResponseApiPaginationChartArtist.md)

### Authorization

[bearerToken](../README.md#bearerToken)

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a name="getById"></a>
# **getById**
> ApiResponseChartArtist getById(referenceId, id)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiClient;
//import com.unified.api_client.invoker.ApiException;
//import com.unified.api_client.invoker.Configuration;
//import com.unified.api_client.invoker.auth.*;
//import com.unified.music.api_client.ArtistChartServicesApi;

ApiClient defaultClient = Configuration.getDefaultApiClient();

// Configure API key authorization: bearerToken
ApiKeyAuth bearerToken = (ApiKeyAuth) defaultClient.getAuthentication("bearerToken");
bearerToken.setApiKey("YOUR API KEY");
// Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
//bearerToken.setApiKeyPrefix("Token");

ArtistChartServicesApi apiInstance = new ArtistChartServicesApi();
String referenceId = "referenceId_example"; // String | 
Long id = 789L; // Long | 
try {
    ApiResponseChartArtist result = apiInstance.getById(referenceId, id);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling ArtistChartServicesApi#getById");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **id** | **Long**|  |

### Return type

[**ApiResponseChartArtist**](ApiResponseChartArtist.md)

### Authorization

[bearerToken](../README.md#bearerToken)

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a name="insert"></a>
# **insert**
> ApiResponseBoolean insert(referenceId, name, promptFile)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiClient;
//import com.unified.api_client.invoker.ApiException;
//import com.unified.api_client.invoker.Configuration;
//import com.unified.api_client.invoker.auth.*;
//import com.unified.music.api_client.ArtistChartServicesApi;

ApiClient defaultClient = Configuration.getDefaultApiClient();

// Configure API key authorization: bearerToken
ApiKeyAuth bearerToken = (ApiKeyAuth) defaultClient.getAuthentication("bearerToken");
bearerToken.setApiKey("YOUR API KEY");
// Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
//bearerToken.setApiKeyPrefix("Token");

ArtistChartServicesApi apiInstance = new ArtistChartServicesApi();
String referenceId = "referenceId_example"; // String | 
String name = "name_example"; // String | 
File promptFile = new File("/path/to/file.txt"); // File | 
try {
    ApiResponseBoolean result = apiInstance.insert(referenceId, name, promptFile);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling ArtistChartServicesApi#insert");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **name** | **String**|  | [optional]
 **promptFile** | **File**|  | [optional]

### Return type

[**ApiResponseBoolean**](ApiResponseBoolean.md)

### Authorization

[bearerToken](../README.md#bearerToken)

### HTTP request headers

 - **Content-Type**: multipart/form-data
 - **Accept**: application/json

<a name="insertTranslation"></a>
# **insertTranslation**
> ApiResponseBoolean insertTranslation(referenceId, id, name, languageId, promptFile)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiClient;
//import com.unified.api_client.invoker.ApiException;
//import com.unified.api_client.invoker.Configuration;
//import com.unified.api_client.invoker.auth.*;
//import com.unified.music.api_client.ArtistChartServicesApi;

ApiClient defaultClient = Configuration.getDefaultApiClient();

// Configure API key authorization: bearerToken
ApiKeyAuth bearerToken = (ApiKeyAuth) defaultClient.getAuthentication("bearerToken");
bearerToken.setApiKey("YOUR API KEY");
// Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
//bearerToken.setApiKeyPrefix("Token");

ArtistChartServicesApi apiInstance = new ArtistChartServicesApi();
String referenceId = "referenceId_example"; // String | 
Long id = 789L; // Long | 
String name = "name_example"; // String | 
Long languageId = 789L; // Long | 
File promptFile = new File("/path/to/file.txt"); // File | 
try {
    ApiResponseBoolean result = apiInstance.insertTranslation(referenceId, id, name, languageId, promptFile);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling ArtistChartServicesApi#insertTranslation");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **id** | **Long**|  |
 **name** | **String**|  | [optional]
 **languageId** | **Long**|  | [optional]
 **promptFile** | **File**|  | [optional]

### Return type

[**ApiResponseBoolean**](ApiResponseBoolean.md)

### Authorization

[bearerToken](../README.md#bearerToken)

### HTTP request headers

 - **Content-Type**: multipart/form-data
 - **Accept**: application/json

<a name="update"></a>
# **update**
> ApiResponseBoolean update(referenceId, id, name, promptFile)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiClient;
//import com.unified.api_client.invoker.ApiException;
//import com.unified.api_client.invoker.Configuration;
//import com.unified.api_client.invoker.auth.*;
//import com.unified.music.api_client.ArtistChartServicesApi;

ApiClient defaultClient = Configuration.getDefaultApiClient();

// Configure API key authorization: bearerToken
ApiKeyAuth bearerToken = (ApiKeyAuth) defaultClient.getAuthentication("bearerToken");
bearerToken.setApiKey("YOUR API KEY");
// Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
//bearerToken.setApiKeyPrefix("Token");

ArtistChartServicesApi apiInstance = new ArtistChartServicesApi();
String referenceId = "referenceId_example"; // String | 
Long id = 789L; // Long | 
String name = "name_example"; // String | 
File promptFile = new File("/path/to/file.txt"); // File | 
try {
    ApiResponseBoolean result = apiInstance.update(referenceId, id, name, promptFile);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling ArtistChartServicesApi#update");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **id** | **Long**|  |
 **name** | **String**|  | [optional]
 **promptFile** | **File**|  | [optional]

### Return type

[**ApiResponseBoolean**](ApiResponseBoolean.md)

### Authorization

[bearerToken](../README.md#bearerToken)

### HTTP request headers

 - **Content-Type**: multipart/form-data
 - **Accept**: application/json

<a name="validateName"></a>
# **validateName**
> ApiResponseBoolean validateName(referenceId, name)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiClient;
//import com.unified.api_client.invoker.ApiException;
//import com.unified.api_client.invoker.Configuration;
//import com.unified.api_client.invoker.auth.*;
//import com.unified.music.api_client.ArtistChartServicesApi;

ApiClient defaultClient = Configuration.getDefaultApiClient();

// Configure API key authorization: bearerToken
ApiKeyAuth bearerToken = (ApiKeyAuth) defaultClient.getAuthentication("bearerToken");
bearerToken.setApiKey("YOUR API KEY");
// Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
//bearerToken.setApiKeyPrefix("Token");

ArtistChartServicesApi apiInstance = new ArtistChartServicesApi();
String referenceId = "referenceId_example"; // String | 
String name = "name_example"; // String | 
try {
    ApiResponseBoolean result = apiInstance.validateName(referenceId, name);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling ArtistChartServicesApi#validateName");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **name** | **String**|  | [optional]

### Return type

[**ApiResponseBoolean**](ApiResponseBoolean.md)

### Authorization

[bearerToken](../README.md#bearerToken)

### HTTP request headers

 - **Content-Type**: application/x-www-form-urlencoded
 - **Accept**: application/json

<a name="validatePromptFile"></a>
# **validatePromptFile**
> ApiResponseBoolean validatePromptFile(referenceId, promptFile)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiClient;
//import com.unified.api_client.invoker.ApiException;
//import com.unified.api_client.invoker.Configuration;
//import com.unified.api_client.invoker.auth.*;
//import com.unified.music.api_client.ArtistChartServicesApi;

ApiClient defaultClient = Configuration.getDefaultApiClient();

// Configure API key authorization: bearerToken
ApiKeyAuth bearerToken = (ApiKeyAuth) defaultClient.getAuthentication("bearerToken");
bearerToken.setApiKey("YOUR API KEY");
// Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
//bearerToken.setApiKeyPrefix("Token");

ArtistChartServicesApi apiInstance = new ArtistChartServicesApi();
String referenceId = "referenceId_example"; // String | 
File promptFile = new File("/path/to/file.txt"); // File | 
try {
    ApiResponseBoolean result = apiInstance.validatePromptFile(referenceId, promptFile);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling ArtistChartServicesApi#validatePromptFile");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **promptFile** | **File**|  | [optional]

### Return type

[**ApiResponseBoolean**](ApiResponseBoolean.md)

### Authorization

[bearerToken](../README.md#bearerToken)

### HTTP request headers

 - **Content-Type**: multipart/form-data
 - **Accept**: application/json

<a name="validateTranslationLanguageId"></a>
# **validateTranslationLanguageId**
> ApiResponseBoolean validateTranslationLanguageId(referenceId, id, languageId)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiClient;
//import com.unified.api_client.invoker.ApiException;
//import com.unified.api_client.invoker.Configuration;
//import com.unified.api_client.invoker.auth.*;
//import com.unified.music.api_client.ArtistChartServicesApi;

ApiClient defaultClient = Configuration.getDefaultApiClient();

// Configure API key authorization: bearerToken
ApiKeyAuth bearerToken = (ApiKeyAuth) defaultClient.getAuthentication("bearerToken");
bearerToken.setApiKey("YOUR API KEY");
// Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
//bearerToken.setApiKeyPrefix("Token");

ArtistChartServicesApi apiInstance = new ArtistChartServicesApi();
String referenceId = "referenceId_example"; // String | 
Long id = 789L; // Long | 
Long languageId = 789L; // Long | 
try {
    ApiResponseBoolean result = apiInstance.validateTranslationLanguageId(referenceId, id, languageId);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling ArtistChartServicesApi#validateTranslationLanguageId");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **id** | **Long**|  |
 **languageId** | **Long**|  | [optional]

### Return type

[**ApiResponseBoolean**](ApiResponseBoolean.md)

### Authorization

[bearerToken](../README.md#bearerToken)

### HTTP request headers

 - **Content-Type**: application/x-www-form-urlencoded
 - **Accept**: application/json

<a name="validateTranslationName"></a>
# **validateTranslationName**
> ApiResponseBoolean validateTranslationName(referenceId, id, name)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiClient;
//import com.unified.api_client.invoker.ApiException;
//import com.unified.api_client.invoker.Configuration;
//import com.unified.api_client.invoker.auth.*;
//import com.unified.music.api_client.ArtistChartServicesApi;

ApiClient defaultClient = Configuration.getDefaultApiClient();

// Configure API key authorization: bearerToken
ApiKeyAuth bearerToken = (ApiKeyAuth) defaultClient.getAuthentication("bearerToken");
bearerToken.setApiKey("YOUR API KEY");
// Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
//bearerToken.setApiKeyPrefix("Token");

ArtistChartServicesApi apiInstance = new ArtistChartServicesApi();
String referenceId = "referenceId_example"; // String | 
Long id = 789L; // Long | 
String name = "name_example"; // String | 
try {
    ApiResponseBoolean result = apiInstance.validateTranslationName(referenceId, id, name);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling ArtistChartServicesApi#validateTranslationName");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **id** | **Long**|  |
 **name** | **String**|  | [optional]

### Return type

[**ApiResponseBoolean**](ApiResponseBoolean.md)

### Authorization

[bearerToken](../README.md#bearerToken)

### HTTP request headers

 - **Content-Type**: application/x-www-form-urlencoded
 - **Accept**: application/json

<a name="validateTranslationPromptFile"></a>
# **validateTranslationPromptFile**
> ApiResponseBoolean validateTranslationPromptFile(referenceId, id, promptFile)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiClient;
//import com.unified.api_client.invoker.ApiException;
//import com.unified.api_client.invoker.Configuration;
//import com.unified.api_client.invoker.auth.*;
//import com.unified.music.api_client.ArtistChartServicesApi;

ApiClient defaultClient = Configuration.getDefaultApiClient();

// Configure API key authorization: bearerToken
ApiKeyAuth bearerToken = (ApiKeyAuth) defaultClient.getAuthentication("bearerToken");
bearerToken.setApiKey("YOUR API KEY");
// Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
//bearerToken.setApiKeyPrefix("Token");

ArtistChartServicesApi apiInstance = new ArtistChartServicesApi();
String referenceId = "referenceId_example"; // String | 
Long id = 789L; // Long | 
File promptFile = new File("/path/to/file.txt"); // File | 
try {
    ApiResponseBoolean result = apiInstance.validateTranslationPromptFile(referenceId, id, promptFile);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling ArtistChartServicesApi#validateTranslationPromptFile");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **id** | **Long**|  |
 **promptFile** | **File**|  | [optional]

### Return type

[**ApiResponseBoolean**](ApiResponseBoolean.md)

### Authorization

[bearerToken](../README.md#bearerToken)

### HTTP request headers

 - **Content-Type**: multipart/form-data
 - **Accept**: application/json

