# BundleServicesApi

All URIs are relative to *http://localhost/music-suite*

Method | HTTP request | Description
------------- | ------------- | -------------
[**approve**](BundleServicesApi.md#approve) | **PUT** /bundle/{id}/approve | 
[**countDistinctApprovalStatus**](BundleServicesApi.md#countDistinctApprovalStatus) | **GET** /bundle/count/distinct/approvalStatus | 
[**deleteById**](BundleServicesApi.md#deleteById) | **DELETE** /bundle/{id} | 
[**deleteItemById**](BundleServicesApi.md#deleteItemById) | **DELETE** /bundle/{id}/item/{itemId} | 
[**deleteTempPrompt**](BundleServicesApi.md#deleteTempPrompt) | **DELETE** /bundle/temp/prompt/{languageId}/{tempFileId} | 
[**deleteTranslationById**](BundleServicesApi.md#deleteTranslationById) | **DELETE** /bundle/{id}/translation/{translationId} | 
[**getAll**](BundleServicesApi.md#getAll) | **GET** /bundle/all | 
[**getAllBundlePackage**](BundleServicesApi.md#getAllBundlePackage) | **GET** /bundle/bundle/bundle-package-list | 
[**getByContentProviderId**](BundleServicesApi.md#getByContentProviderId) | **GET** /bundle/content-provider/{contentProviderId} | 
[**getByCuratedListId**](BundleServicesApi.md#getByCuratedListId) | **GET** /bundle/list/{curatedListId} | List of bundles by curated_list ID
[**getById**](BundleServicesApi.md#getById) | **GET** /bundle/{id} | 
[**getFiltered**](BundleServicesApi.md#getFiltered) | **GET** /bundle/filter | 
[**getFilteredByExcludedIds**](BundleServicesApi.md#getFilteredByExcludedIds) | **POST** /bundle/filter-by-excluded-ids | 
[**getPictureById**](BundleServicesApi.md#getPictureById) | **GET** /bundle/{id}/picture/{pictureId} | 
[**getPromptFileById**](BundleServicesApi.md#getPromptFileById) | **GET** /bundle/{id}/promptFile | 
[**getTempPrompt**](BundleServicesApi.md#getTempPrompt) | **GET** /bundle/temp/prompt/{languageId}/{tempFileId} | 
[**getTranslationPromptFile**](BundleServicesApi.md#getTranslationPromptFile) | **GET** /bundle/{id}/translation/{translationId}/promptFile | 
[**insert**](BundleServicesApi.md#insert) | **POST** /bundle | 
[**insertItem**](BundleServicesApi.md#insertItem) | **POST** /bundle/{id}/item | 
[**insertPicture**](BundleServicesApi.md#insertPicture) | **POST** /bundle/{id}/picture | 
[**insertTempPrompt**](BundleServicesApi.md#insertTempPrompt) | **POST** /bundle/temp/prompt/{languageId} | 
[**insertTranslation**](BundleServicesApi.md#insertTranslation) | **POST** /bundle/{id}/translation | 
[**offShelf**](BundleServicesApi.md#offShelf) | **PUT** /bundle/{id}/off-shelf | Remove a bundle from public download. However subscriber who have these songs in the collection can still use the bundle.
[**reject**](BundleServicesApi.md#reject) | **PUT** /bundle/{id}/reject | 
[**reorderAll**](BundleServicesApi.md#reorderAll) | **POST** /bundle/all/reorder | 
[**reorderContentsInBundle**](BundleServicesApi.md#reorderContentsInBundle) | **PUT** /bundle/all/reorder-contentBundle/{bundleId} | 
[**update**](BundleServicesApi.md#update) | **PUT** /bundle/{target_id} | 
[**updateItem**](BundleServicesApi.md#updateItem) | **PUT** /bundle/{id}/item/{itemId} | 
[**updateTranslation**](BundleServicesApi.md#updateTranslation) | **PUT** /bundle/{id}/translation/{translationId} | 
[**validateContentProviderId**](BundleServicesApi.md#validateContentProviderId) | **POST** /bundle/validate/contentProviderId | 
[**validateDeactivationDate**](BundleServicesApi.md#validateDeactivationDate) | **POST** /bundle/validate/deactivationDate | 
[**validateDownloadPriceId**](BundleServicesApi.md#validateDownloadPriceId) | **POST** /bundle/validate/downloadPriceId | 
[**validateId**](BundleServicesApi.md#validateId) | **POST** /bundle/validate/id | 
[**validateInsertTempPrompt**](BundleServicesApi.md#validateInsertTempPrompt) | **POST** /bundle/temp/prompt/{languageId}/validate | 
[**validateItemContentId**](BundleServicesApi.md#validateItemContentId) | **POST** /bundle/{id}/item/validate/contentId | 
[**validateItemServiceCode**](BundleServicesApi.md#validateItemServiceCode) | **POST** /bundle/{id}/item/validate/serviceCode | 
[**validateName**](BundleServicesApi.md#validateName) | **POST** /bundle/validate/name | 
[**validateReleaseDate**](BundleServicesApi.md#validateReleaseDate) | **POST** /bundle/validate/releaseDate | 
[**validateRenewalPriceId**](BundleServicesApi.md#validateRenewalPriceId) | **POST** /bundle/validate/renewalPriceId | 
[**validateServiceId**](BundleServicesApi.md#validateServiceId) | **POST** /bundle/validate/serviceId | 
[**validateTranslationLanguageId**](BundleServicesApi.md#validateTranslationLanguageId) | **POST** /bundle/{id}/translation/validate/languageId | 
[**validateTranslationName**](BundleServicesApi.md#validateTranslationName) | **POST** /bundle/{id}/translation/validate/name | 
[**validateTranslationNames**](BundleServicesApi.md#validateTranslationNames) | **POST** /bundle/validate/translationNames | 
[**validateTranslationPromptFile**](BundleServicesApi.md#validateTranslationPromptFile) | **POST** /bundle/{id}/translation/validate/promptFile | 


<a name="approve"></a>
# **approve**
> ApiResponseBoolean approve(referenceId, id, reviewedBy, comment)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiClient;
//import com.unified.api_client.invoker.ApiException;
//import com.unified.api_client.invoker.Configuration;
//import com.unified.api_client.invoker.auth.*;
//import com.unified.music.api_client.BundleServicesApi;

ApiClient defaultClient = Configuration.getDefaultApiClient();

// Configure API key authorization: bearerToken
ApiKeyAuth bearerToken = (ApiKeyAuth) defaultClient.getAuthentication("bearerToken");
bearerToken.setApiKey("YOUR API KEY");
// Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
//bearerToken.setApiKeyPrefix("Token");

BundleServicesApi apiInstance = new BundleServicesApi();
String referenceId = "referenceId_example"; // String | 
Long id = 789L; // Long | 
String reviewedBy = "reviewedBy_example"; // String | 
String comment = "comment_example"; // String | 
try {
    ApiResponseBoolean result = apiInstance.approve(referenceId, id, reviewedBy, comment);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling BundleServicesApi#approve");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **id** | **Long**|  |
 **reviewedBy** | **String**|  | [optional]
 **comment** | **String**|  | [optional]

### Return type

[**ApiResponseBoolean**](ApiResponseBoolean.md)

### Authorization

[bearerToken](../README.md#bearerToken)

### HTTP request headers

 - **Content-Type**: application/x-www-form-urlencoded
 - **Accept**: application/json

<a name="countDistinctApprovalStatus"></a>
# **countDistinctApprovalStatus**
> ApiResponseListApiCountWithCriteria countDistinctApprovalStatus(referenceId)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiClient;
//import com.unified.api_client.invoker.ApiException;
//import com.unified.api_client.invoker.Configuration;
//import com.unified.api_client.invoker.auth.*;
//import com.unified.music.api_client.BundleServicesApi;

ApiClient defaultClient = Configuration.getDefaultApiClient();

// Configure API key authorization: bearerToken
ApiKeyAuth bearerToken = (ApiKeyAuth) defaultClient.getAuthentication("bearerToken");
bearerToken.setApiKey("YOUR API KEY");
// Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
//bearerToken.setApiKeyPrefix("Token");

BundleServicesApi apiInstance = new BundleServicesApi();
String referenceId = "referenceId_example"; // String | 
try {
    ApiResponseListApiCountWithCriteria result = apiInstance.countDistinctApprovalStatus(referenceId);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling BundleServicesApi#countDistinctApprovalStatus");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |

### Return type

[**ApiResponseListApiCountWithCriteria**](ApiResponseListApiCountWithCriteria.md)

### Authorization

[bearerToken](../README.md#bearerToken)

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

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
//import com.unified.music.api_client.BundleServicesApi;

ApiClient defaultClient = Configuration.getDefaultApiClient();

// Configure API key authorization: bearerToken
ApiKeyAuth bearerToken = (ApiKeyAuth) defaultClient.getAuthentication("bearerToken");
bearerToken.setApiKey("YOUR API KEY");
// Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
//bearerToken.setApiKeyPrefix("Token");

BundleServicesApi apiInstance = new BundleServicesApi();
String referenceId = "referenceId_example"; // String | 
Long id = 789L; // Long | 
try {
    ApiResponseBoolean result = apiInstance.deleteById(referenceId, id);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling BundleServicesApi#deleteById");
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

<a name="deleteItemById"></a>
# **deleteItemById**
> ApiResponseBoolean deleteItemById(referenceId, id, itemId)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiClient;
//import com.unified.api_client.invoker.ApiException;
//import com.unified.api_client.invoker.Configuration;
//import com.unified.api_client.invoker.auth.*;
//import com.unified.music.api_client.BundleServicesApi;

ApiClient defaultClient = Configuration.getDefaultApiClient();

// Configure API key authorization: bearerToken
ApiKeyAuth bearerToken = (ApiKeyAuth) defaultClient.getAuthentication("bearerToken");
bearerToken.setApiKey("YOUR API KEY");
// Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
//bearerToken.setApiKeyPrefix("Token");

BundleServicesApi apiInstance = new BundleServicesApi();
String referenceId = "referenceId_example"; // String | 
Long id = 789L; // Long | 
Long itemId = 789L; // Long | 
try {
    ApiResponseBoolean result = apiInstance.deleteItemById(referenceId, id, itemId);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling BundleServicesApi#deleteItemById");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **id** | **Long**|  |
 **itemId** | **Long**|  |

### Return type

[**ApiResponseBoolean**](ApiResponseBoolean.md)

### Authorization

[bearerToken](../README.md#bearerToken)

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a name="deleteTempPrompt"></a>
# **deleteTempPrompt**
> ApiResponseBoolean deleteTempPrompt(referenceId, languageId, tempFileId)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiClient;
//import com.unified.api_client.invoker.ApiException;
//import com.unified.api_client.invoker.Configuration;
//import com.unified.api_client.invoker.auth.*;
//import com.unified.music.api_client.BundleServicesApi;

ApiClient defaultClient = Configuration.getDefaultApiClient();

// Configure API key authorization: bearerToken
ApiKeyAuth bearerToken = (ApiKeyAuth) defaultClient.getAuthentication("bearerToken");
bearerToken.setApiKey("YOUR API KEY");
// Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
//bearerToken.setApiKeyPrefix("Token");

BundleServicesApi apiInstance = new BundleServicesApi();
String referenceId = "referenceId_example"; // String | 
Long languageId = 789L; // Long | 
String tempFileId = "tempFileId_example"; // String | 
try {
    ApiResponseBoolean result = apiInstance.deleteTempPrompt(referenceId, languageId, tempFileId);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling BundleServicesApi#deleteTempPrompt");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **languageId** | **Long**|  |
 **tempFileId** | **String**|  |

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
//import com.unified.music.api_client.BundleServicesApi;

ApiClient defaultClient = Configuration.getDefaultApiClient();

// Configure API key authorization: bearerToken
ApiKeyAuth bearerToken = (ApiKeyAuth) defaultClient.getAuthentication("bearerToken");
bearerToken.setApiKey("YOUR API KEY");
// Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
//bearerToken.setApiKeyPrefix("Token");

BundleServicesApi apiInstance = new BundleServicesApi();
String referenceId = "referenceId_example"; // String | 
Long id = 789L; // Long | 
Long translationId = 789L; // Long | 
try {
    ApiResponseBoolean result = apiInstance.deleteTranslationById(referenceId, id, translationId);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling BundleServicesApi#deleteTranslationById");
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
> ApiResponseApiPaginationBundle getAll(referenceId, pageNumber, pageSize)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiClient;
//import com.unified.api_client.invoker.ApiException;
//import com.unified.api_client.invoker.Configuration;
//import com.unified.api_client.invoker.auth.*;
//import com.unified.music.api_client.BundleServicesApi;

ApiClient defaultClient = Configuration.getDefaultApiClient();

// Configure API key authorization: bearerToken
ApiKeyAuth bearerToken = (ApiKeyAuth) defaultClient.getAuthentication("bearerToken");
bearerToken.setApiKey("YOUR API KEY");
// Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
//bearerToken.setApiKeyPrefix("Token");

BundleServicesApi apiInstance = new BundleServicesApi();
String referenceId = "referenceId_example"; // String | 
Integer pageNumber = 56; // Integer | 
Integer pageSize = 56; // Integer | 
try {
    ApiResponseApiPaginationBundle result = apiInstance.getAll(referenceId, pageNumber, pageSize);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling BundleServicesApi#getAll");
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

[**ApiResponseApiPaginationBundle**](ApiResponseApiPaginationBundle.md)

### Authorization

[bearerToken](../README.md#bearerToken)

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a name="getAllBundlePackage"></a>
# **getAllBundlePackage**
> List&lt;BundlePackage&gt; getAllBundlePackage(referenceId)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiClient;
//import com.unified.api_client.invoker.ApiException;
//import com.unified.api_client.invoker.Configuration;
//import com.unified.api_client.invoker.auth.*;
//import com.unified.music.api_client.BundleServicesApi;

ApiClient defaultClient = Configuration.getDefaultApiClient();

// Configure API key authorization: bearerToken
ApiKeyAuth bearerToken = (ApiKeyAuth) defaultClient.getAuthentication("bearerToken");
bearerToken.setApiKey("YOUR API KEY");
// Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
//bearerToken.setApiKeyPrefix("Token");

BundleServicesApi apiInstance = new BundleServicesApi();
String referenceId = "referenceId_example"; // String | 
try {
    List<BundlePackage> result = apiInstance.getAllBundlePackage(referenceId);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling BundleServicesApi#getAllBundlePackage");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |

### Return type

[**List&lt;BundlePackage&gt;**](BundlePackage.md)

### Authorization

[bearerToken](../README.md#bearerToken)

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a name="getByContentProviderId"></a>
# **getByContentProviderId**
> ApiResponseApiPaginationBundle getByContentProviderId(referenceId, contentProviderId, pageNumber, pageSize)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiClient;
//import com.unified.api_client.invoker.ApiException;
//import com.unified.api_client.invoker.Configuration;
//import com.unified.api_client.invoker.auth.*;
//import com.unified.music.api_client.BundleServicesApi;

ApiClient defaultClient = Configuration.getDefaultApiClient();

// Configure API key authorization: bearerToken
ApiKeyAuth bearerToken = (ApiKeyAuth) defaultClient.getAuthentication("bearerToken");
bearerToken.setApiKey("YOUR API KEY");
// Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
//bearerToken.setApiKeyPrefix("Token");

BundleServicesApi apiInstance = new BundleServicesApi();
String referenceId = "referenceId_example"; // String | 
Long contentProviderId = 789L; // Long | 
Integer pageNumber = 56; // Integer | 
Integer pageSize = 56; // Integer | 
try {
    ApiResponseApiPaginationBundle result = apiInstance.getByContentProviderId(referenceId, contentProviderId, pageNumber, pageSize);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling BundleServicesApi#getByContentProviderId");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **contentProviderId** | **Long**|  |
 **pageNumber** | **Integer**|  | [optional]
 **pageSize** | **Integer**|  | [optional]

### Return type

[**ApiResponseApiPaginationBundle**](ApiResponseApiPaginationBundle.md)

### Authorization

[bearerToken](../README.md#bearerToken)

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a name="getByCuratedListId"></a>
# **getByCuratedListId**
> ApiResponseApiPaginationBundle getByCuratedListId(referenceId, curatedListId, pageNumber, pageSize)

List of bundles by curated_list ID



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiClient;
//import com.unified.api_client.invoker.ApiException;
//import com.unified.api_client.invoker.Configuration;
//import com.unified.api_client.invoker.auth.*;
//import com.unified.music.api_client.BundleServicesApi;

ApiClient defaultClient = Configuration.getDefaultApiClient();

// Configure API key authorization: bearerToken
ApiKeyAuth bearerToken = (ApiKeyAuth) defaultClient.getAuthentication("bearerToken");
bearerToken.setApiKey("YOUR API KEY");
// Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
//bearerToken.setApiKeyPrefix("Token");

BundleServicesApi apiInstance = new BundleServicesApi();
String referenceId = "referenceId_example"; // String | 
Long curatedListId = 789L; // Long | 
Integer pageNumber = 56; // Integer | 
Integer pageSize = 56; // Integer | 
try {
    ApiResponseApiPaginationBundle result = apiInstance.getByCuratedListId(referenceId, curatedListId, pageNumber, pageSize);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling BundleServicesApi#getByCuratedListId");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **curatedListId** | **Long**|  |
 **pageNumber** | **Integer**|  | [optional]
 **pageSize** | **Integer**|  | [optional]

### Return type

[**ApiResponseApiPaginationBundle**](ApiResponseApiPaginationBundle.md)

### Authorization

[bearerToken](../README.md#bearerToken)

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a name="getById"></a>
# **getById**
> ApiResponseBundle getById(referenceId, id)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiClient;
//import com.unified.api_client.invoker.ApiException;
//import com.unified.api_client.invoker.Configuration;
//import com.unified.api_client.invoker.auth.*;
//import com.unified.music.api_client.BundleServicesApi;

ApiClient defaultClient = Configuration.getDefaultApiClient();

// Configure API key authorization: bearerToken
ApiKeyAuth bearerToken = (ApiKeyAuth) defaultClient.getAuthentication("bearerToken");
bearerToken.setApiKey("YOUR API KEY");
// Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
//bearerToken.setApiKeyPrefix("Token");

BundleServicesApi apiInstance = new BundleServicesApi();
String referenceId = "referenceId_example"; // String | 
Long id = 789L; // Long | 
try {
    ApiResponseBundle result = apiInstance.getById(referenceId, id);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling BundleServicesApi#getById");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **id** | **Long**|  |

### Return type

[**ApiResponseBundle**](ApiResponseBundle.md)

### Authorization

[bearerToken](../README.md#bearerToken)

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a name="getFiltered"></a>
# **getFiltered**
> ApiResponseApiPaginationBundle getFiltered(referenceId, pageNumber, pageSize, approvalStatus, keyword, publishedOnly, bundleIdsToExclude)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiClient;
//import com.unified.api_client.invoker.ApiException;
//import com.unified.api_client.invoker.Configuration;
//import com.unified.api_client.invoker.auth.*;
//import com.unified.music.api_client.BundleServicesApi;

ApiClient defaultClient = Configuration.getDefaultApiClient();

// Configure API key authorization: bearerToken
ApiKeyAuth bearerToken = (ApiKeyAuth) defaultClient.getAuthentication("bearerToken");
bearerToken.setApiKey("YOUR API KEY");
// Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
//bearerToken.setApiKeyPrefix("Token");

BundleServicesApi apiInstance = new BundleServicesApi();
String referenceId = "referenceId_example"; // String | ID for tracing and troubleshooting purpose
Integer pageNumber = 56; // Integer | 
Integer pageSize = 56; // Integer | 
String approvalStatus = "approvalStatus_example"; // String | Filter by approval status: 0 - Waiting for approval, 1 - Approved, 2 - Rejected , 4 - Approved and edited
String keyword = "keyword_example"; // String | keyword to search id / name
Boolean publishedOnly = false; // Boolean | if true will only show published bundle.
List<Long> bundleIdsToExclude = Arrays.asList(56L); // List<Long> | 
try {
    ApiResponseApiPaginationBundle result = apiInstance.getFiltered(referenceId, pageNumber, pageSize, approvalStatus, keyword, publishedOnly, bundleIdsToExclude);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling BundleServicesApi#getFiltered");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**| ID for tracing and troubleshooting purpose |
 **pageNumber** | **Integer**|  | [optional]
 **pageSize** | **Integer**|  | [optional]
 **approvalStatus** | **String**| Filter by approval status: 0 - Waiting for approval, 1 - Approved, 2 - Rejected , 4 - Approved and edited | [optional]
 **keyword** | **String**| keyword to search id / name | [optional]
 **publishedOnly** | **Boolean**| if true will only show published bundle. | [optional] [default to false]
 **bundleIdsToExclude** | [**List&lt;Long&gt;**](Long.md)|  | [optional]

### Return type

[**ApiResponseApiPaginationBundle**](ApiResponseApiPaginationBundle.md)

### Authorization

[bearerToken](../README.md#bearerToken)

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a name="getFilteredByExcludedIds"></a>
# **getFilteredByExcludedIds**
> ApiResponseApiPaginationBundle getFilteredByExcludedIds(referenceId, pageNumber, pageSize, approvalStatus, keyword, publishedOnly, bundleIdsToExclude)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiClient;
//import com.unified.api_client.invoker.ApiException;
//import com.unified.api_client.invoker.Configuration;
//import com.unified.api_client.invoker.auth.*;
//import com.unified.music.api_client.BundleServicesApi;

ApiClient defaultClient = Configuration.getDefaultApiClient();

// Configure API key authorization: bearerToken
ApiKeyAuth bearerToken = (ApiKeyAuth) defaultClient.getAuthentication("bearerToken");
bearerToken.setApiKey("YOUR API KEY");
// Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
//bearerToken.setApiKeyPrefix("Token");

BundleServicesApi apiInstance = new BundleServicesApi();
String referenceId = "referenceId_example"; // String | ID for tracing and troubleshooting purpose
Integer pageNumber = 56; // Integer | 
Integer pageSize = 56; // Integer | 
String approvalStatus = "approvalStatus_example"; // String | Filter by approval status: 0 - Waiting for approval, 1 - Approved, 2 - Rejected , 4 - Approved and edited
String keyword = "keyword_example"; // String | keyword to search id / name
Boolean publishedOnly = false; // Boolean | if true will only show published bundle.
String bundleIdsToExclude = "bundleIdsToExclude_example"; // String | 
try {
    ApiResponseApiPaginationBundle result = apiInstance.getFilteredByExcludedIds(referenceId, pageNumber, pageSize, approvalStatus, keyword, publishedOnly, bundleIdsToExclude);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling BundleServicesApi#getFilteredByExcludedIds");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**| ID for tracing and troubleshooting purpose |
 **pageNumber** | **Integer**|  | [optional]
 **pageSize** | **Integer**|  | [optional]
 **approvalStatus** | **String**| Filter by approval status: 0 - Waiting for approval, 1 - Approved, 2 - Rejected , 4 - Approved and edited | [optional]
 **keyword** | **String**| keyword to search id / name | [optional]
 **publishedOnly** | **Boolean**| if true will only show published bundle. | [optional] [default to false]
 **bundleIdsToExclude** | **String**|  | [optional]

### Return type

[**ApiResponseApiPaginationBundle**](ApiResponseApiPaginationBundle.md)

### Authorization

[bearerToken](../README.md#bearerToken)

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a name="getPictureById"></a>
# **getPictureById**
> ApiResponseApiRawFileHolder getPictureById(referenceId, id, pictureId)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiClient;
//import com.unified.api_client.invoker.ApiException;
//import com.unified.api_client.invoker.Configuration;
//import com.unified.api_client.invoker.auth.*;
//import com.unified.music.api_client.BundleServicesApi;

ApiClient defaultClient = Configuration.getDefaultApiClient();

// Configure API key authorization: bearerToken
ApiKeyAuth bearerToken = (ApiKeyAuth) defaultClient.getAuthentication("bearerToken");
bearerToken.setApiKey("YOUR API KEY");
// Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
//bearerToken.setApiKeyPrefix("Token");

BundleServicesApi apiInstance = new BundleServicesApi();
String referenceId = "referenceId_example"; // String | 
Long id = 789L; // Long | 
Long pictureId = 789L; // Long | 
try {
    ApiResponseApiRawFileHolder result = apiInstance.getPictureById(referenceId, id, pictureId);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling BundleServicesApi#getPictureById");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **id** | **Long**|  |
 **pictureId** | **Long**|  |

### Return type

[**ApiResponseApiRawFileHolder**](ApiResponseApiRawFileHolder.md)

### Authorization

[bearerToken](../README.md#bearerToken)

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a name="getPromptFileById"></a>
# **getPromptFileById**
> ApiResponseApiRawFileHolder getPromptFileById(referenceId, id)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiClient;
//import com.unified.api_client.invoker.ApiException;
//import com.unified.api_client.invoker.Configuration;
//import com.unified.api_client.invoker.auth.*;
//import com.unified.music.api_client.BundleServicesApi;

ApiClient defaultClient = Configuration.getDefaultApiClient();

// Configure API key authorization: bearerToken
ApiKeyAuth bearerToken = (ApiKeyAuth) defaultClient.getAuthentication("bearerToken");
bearerToken.setApiKey("YOUR API KEY");
// Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
//bearerToken.setApiKeyPrefix("Token");

BundleServicesApi apiInstance = new BundleServicesApi();
String referenceId = "referenceId_example"; // String | 
Long id = 789L; // Long | 
try {
    ApiResponseApiRawFileHolder result = apiInstance.getPromptFileById(referenceId, id);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling BundleServicesApi#getPromptFileById");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **id** | **Long**|  |

### Return type

[**ApiResponseApiRawFileHolder**](ApiResponseApiRawFileHolder.md)

### Authorization

[bearerToken](../README.md#bearerToken)

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a name="getTempPrompt"></a>
# **getTempPrompt**
> ApiResponseApiRawFileHolder getTempPrompt(referenceId, languageId, tempFileId)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiClient;
//import com.unified.api_client.invoker.ApiException;
//import com.unified.api_client.invoker.Configuration;
//import com.unified.api_client.invoker.auth.*;
//import com.unified.music.api_client.BundleServicesApi;

ApiClient defaultClient = Configuration.getDefaultApiClient();

// Configure API key authorization: bearerToken
ApiKeyAuth bearerToken = (ApiKeyAuth) defaultClient.getAuthentication("bearerToken");
bearerToken.setApiKey("YOUR API KEY");
// Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
//bearerToken.setApiKeyPrefix("Token");

BundleServicesApi apiInstance = new BundleServicesApi();
String referenceId = "referenceId_example"; // String | 
Long languageId = 789L; // Long | 
String tempFileId = "tempFileId_example"; // String | 
try {
    ApiResponseApiRawFileHolder result = apiInstance.getTempPrompt(referenceId, languageId, tempFileId);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling BundleServicesApi#getTempPrompt");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **languageId** | **Long**|  |
 **tempFileId** | **String**|  |

### Return type

[**ApiResponseApiRawFileHolder**](ApiResponseApiRawFileHolder.md)

### Authorization

[bearerToken](../README.md#bearerToken)

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a name="getTranslationPromptFile"></a>
# **getTranslationPromptFile**
> ApiResponseApiRawFileHolder getTranslationPromptFile(referenceId, id, translationId)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiClient;
//import com.unified.api_client.invoker.ApiException;
//import com.unified.api_client.invoker.Configuration;
//import com.unified.api_client.invoker.auth.*;
//import com.unified.music.api_client.BundleServicesApi;

ApiClient defaultClient = Configuration.getDefaultApiClient();

// Configure API key authorization: bearerToken
ApiKeyAuth bearerToken = (ApiKeyAuth) defaultClient.getAuthentication("bearerToken");
bearerToken.setApiKey("YOUR API KEY");
// Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
//bearerToken.setApiKeyPrefix("Token");

BundleServicesApi apiInstance = new BundleServicesApi();
String referenceId = "referenceId_example"; // String | 
Long id = 789L; // Long | 
Long translationId = 789L; // Long | 
try {
    ApiResponseApiRawFileHolder result = apiInstance.getTranslationPromptFile(referenceId, id, translationId);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling BundleServicesApi#getTranslationPromptFile");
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

[**ApiResponseApiRawFileHolder**](ApiResponseApiRawFileHolder.md)

### Authorization

[bearerToken](../README.md#bearerToken)

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a name="insert"></a>
# **insert**
> ApiResponseLong insert(referenceId, id, name, description, recommended, contentProviderId, releaseDate, deactivationDate, giftAllowed, swapAllowed, charged, renewable, redemptionPoint, downloadPriceId, renewalPriceId, dayLifecycle, renewalDayLifecycle, dayLifecycleUnit, renewalDayLifecycleUnit, translationNames, promptTempFileIds, approvedBy, lastModifiedBy, createdBy, submittedBy)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiClient;
//import com.unified.api_client.invoker.ApiException;
//import com.unified.api_client.invoker.Configuration;
//import com.unified.api_client.invoker.auth.*;
//import com.unified.music.api_client.BundleServicesApi;

ApiClient defaultClient = Configuration.getDefaultApiClient();

// Configure API key authorization: bearerToken
ApiKeyAuth bearerToken = (ApiKeyAuth) defaultClient.getAuthentication("bearerToken");
bearerToken.setApiKey("YOUR API KEY");
// Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
//bearerToken.setApiKeyPrefix("Token");

BundleServicesApi apiInstance = new BundleServicesApi();
String referenceId = "referenceId_example"; // String | 
Long id = 789L; // Long | 
String name = "name_example"; // String | 
String description = "description_example"; // String | 
Boolean recommended = true; // Boolean | 
Long contentProviderId = 789L; // Long | 
String releaseDate = "releaseDate_example"; // String | format: yyyy-MM-dd
String deactivationDate = "deactivationDate_example"; // String | format: yyyy-MM-dd
Boolean giftAllowed = true; // Boolean | 
Boolean swapAllowed = false; // Boolean | 
Boolean charged = true; // Boolean | 
Boolean renewable = true; // Boolean | 
Integer redemptionPoint = 56; // Integer | 
Long downloadPriceId = 789L; // Long | 
Long renewalPriceId = 789L; // Long | 
Integer dayLifecycle = 56; // Integer | 
Integer renewalDayLifecycle = 56; // Integer | 
String dayLifecycleUnit = "dayLifecycleUnit_example"; // String | 
String renewalDayLifecycleUnit = "renewalDayLifecycleUnit_example"; // String | 
String translationNames = "translationNames_example"; // String | 
String promptTempFileIds = "promptTempFileIds_example"; // String | 
String approvedBy = "approvedBy_example"; // String | 
String lastModifiedBy = "lastModifiedBy_example"; // String | 
String createdBy = "createdBy_example"; // String | 
String submittedBy = "submittedBy_example"; // String | 
try {
    ApiResponseLong result = apiInstance.insert(referenceId, id, name, description, recommended, contentProviderId, releaseDate, deactivationDate, giftAllowed, swapAllowed, charged, renewable, redemptionPoint, downloadPriceId, renewalPriceId, dayLifecycle, renewalDayLifecycle, dayLifecycleUnit, renewalDayLifecycleUnit, translationNames, promptTempFileIds, approvedBy, lastModifiedBy, createdBy, submittedBy);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling BundleServicesApi#insert");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **id** | **Long**|  | [optional]
 **name** | **String**|  | [optional]
 **description** | **String**|  | [optional]
 **recommended** | **Boolean**|  | [optional]
 **contentProviderId** | **Long**|  | [optional]
 **releaseDate** | **String**| format: yyyy-MM-dd | [optional]
 **deactivationDate** | **String**| format: yyyy-MM-dd | [optional]
 **giftAllowed** | **Boolean**|  | [optional] [default to true]
 **swapAllowed** | **Boolean**|  | [optional] [default to false]
 **charged** | **Boolean**|  | [optional] [default to true]
 **renewable** | **Boolean**|  | [optional] [default to true]
 **redemptionPoint** | **Integer**|  | [optional]
 **downloadPriceId** | **Long**|  | [optional]
 **renewalPriceId** | **Long**|  | [optional]
 **dayLifecycle** | **Integer**|  | [optional]
 **renewalDayLifecycle** | **Integer**|  | [optional]
 **dayLifecycleUnit** | **String**|  | [optional]
 **renewalDayLifecycleUnit** | **String**|  | [optional]
 **translationNames** | **String**|  | [optional]
 **promptTempFileIds** | **String**|  | [optional]
 **approvedBy** | **String**|  | [optional]
 **lastModifiedBy** | **String**|  | [optional]
 **createdBy** | **String**|  | [optional]
 **submittedBy** | **String**|  | [optional]

### Return type

[**ApiResponseLong**](ApiResponseLong.md)

### Authorization

[bearerToken](../README.md#bearerToken)

### HTTP request headers

 - **Content-Type**: application/x-www-form-urlencoded
 - **Accept**: application/json

<a name="insertItem"></a>
# **insertItem**
> ApiResponseBoolean insertItem(referenceId, id, contentId, serviceCode, defaultItem)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiClient;
//import com.unified.api_client.invoker.ApiException;
//import com.unified.api_client.invoker.Configuration;
//import com.unified.api_client.invoker.auth.*;
//import com.unified.music.api_client.BundleServicesApi;

ApiClient defaultClient = Configuration.getDefaultApiClient();

// Configure API key authorization: bearerToken
ApiKeyAuth bearerToken = (ApiKeyAuth) defaultClient.getAuthentication("bearerToken");
bearerToken.setApiKey("YOUR API KEY");
// Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
//bearerToken.setApiKeyPrefix("Token");

BundleServicesApi apiInstance = new BundleServicesApi();
String referenceId = "referenceId_example"; // String | 
Long id = 789L; // Long | 
Long contentId = 789L; // Long | 
String serviceCode = "serviceCode_example"; // String | 
Boolean defaultItem = true; // Boolean | 
try {
    ApiResponseBoolean result = apiInstance.insertItem(referenceId, id, contentId, serviceCode, defaultItem);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling BundleServicesApi#insertItem");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **id** | **Long**|  |
 **contentId** | **Long**|  | [optional]
 **serviceCode** | **String**|  | [optional]
 **defaultItem** | **Boolean**|  | [optional]

### Return type

[**ApiResponseBoolean**](ApiResponseBoolean.md)

### Authorization

[bearerToken](../README.md#bearerToken)

### HTTP request headers

 - **Content-Type**: application/x-www-form-urlencoded
 - **Accept**: application/json

<a name="insertPicture"></a>
# **insertPicture**
> ApiResponseBoolean insertPicture(referenceId, id, pictureType, pictureFile, reset)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiClient;
//import com.unified.api_client.invoker.ApiException;
//import com.unified.api_client.invoker.Configuration;
//import com.unified.api_client.invoker.auth.*;
//import com.unified.music.api_client.BundleServicesApi;

ApiClient defaultClient = Configuration.getDefaultApiClient();

// Configure API key authorization: bearerToken
ApiKeyAuth bearerToken = (ApiKeyAuth) defaultClient.getAuthentication("bearerToken");
bearerToken.setApiKey("YOUR API KEY");
// Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
//bearerToken.setApiKeyPrefix("Token");

BundleServicesApi apiInstance = new BundleServicesApi();
String referenceId = "referenceId_example"; // String | 
Long id = 789L; // Long | 
String pictureType = "pictureType_example"; // String | 
File pictureFile = new File("/path/to/file.txt"); // File | 
Boolean reset = true; // Boolean | 
try {
    ApiResponseBoolean result = apiInstance.insertPicture(referenceId, id, pictureType, pictureFile, reset);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling BundleServicesApi#insertPicture");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **id** | **Long**|  |
 **pictureType** | **String**|  | [optional] [enum: COMMON, AVATAR, BANNER_ART]
 **pictureFile** | **File**|  | [optional]
 **reset** | **Boolean**|  | [optional]

### Return type

[**ApiResponseBoolean**](ApiResponseBoolean.md)

### Authorization

[bearerToken](../README.md#bearerToken)

### HTTP request headers

 - **Content-Type**: multipart/form-data
 - **Accept**: application/json

<a name="insertTempPrompt"></a>
# **insertTempPrompt**
> ApiResponseApiTempFileHolder insertTempPrompt(referenceId, languageId, promptFile)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiClient;
//import com.unified.api_client.invoker.ApiException;
//import com.unified.api_client.invoker.Configuration;
//import com.unified.api_client.invoker.auth.*;
//import com.unified.music.api_client.BundleServicesApi;

ApiClient defaultClient = Configuration.getDefaultApiClient();

// Configure API key authorization: bearerToken
ApiKeyAuth bearerToken = (ApiKeyAuth) defaultClient.getAuthentication("bearerToken");
bearerToken.setApiKey("YOUR API KEY");
// Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
//bearerToken.setApiKeyPrefix("Token");

BundleServicesApi apiInstance = new BundleServicesApi();
String referenceId = "referenceId_example"; // String | 
Long languageId = 789L; // Long | 
File promptFile = new File("/path/to/file.txt"); // File | 
try {
    ApiResponseApiTempFileHolder result = apiInstance.insertTempPrompt(referenceId, languageId, promptFile);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling BundleServicesApi#insertTempPrompt");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **languageId** | **Long**|  |
 **promptFile** | **File**|  | [optional]

### Return type

[**ApiResponseApiTempFileHolder**](ApiResponseApiTempFileHolder.md)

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
//import com.unified.music.api_client.BundleServicesApi;

ApiClient defaultClient = Configuration.getDefaultApiClient();

// Configure API key authorization: bearerToken
ApiKeyAuth bearerToken = (ApiKeyAuth) defaultClient.getAuthentication("bearerToken");
bearerToken.setApiKey("YOUR API KEY");
// Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
//bearerToken.setApiKeyPrefix("Token");

BundleServicesApi apiInstance = new BundleServicesApi();
String referenceId = "referenceId_example"; // String | 
Long id = 789L; // Long | 
String name = "name_example"; // String | 
Long languageId = 789L; // Long | 
File promptFile = new File("/path/to/file.txt"); // File | 
try {
    ApiResponseBoolean result = apiInstance.insertTranslation(referenceId, id, name, languageId, promptFile);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling BundleServicesApi#insertTranslation");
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

<a name="offShelf"></a>
# **offShelf**
> ApiResponseBoolean offShelf(referenceId, id)

Remove a bundle from public download. However subscriber who have these songs in the collection can still use the bundle.



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiClient;
//import com.unified.api_client.invoker.ApiException;
//import com.unified.api_client.invoker.Configuration;
//import com.unified.api_client.invoker.auth.*;
//import com.unified.music.api_client.BundleServicesApi;

ApiClient defaultClient = Configuration.getDefaultApiClient();

// Configure API key authorization: bearerToken
ApiKeyAuth bearerToken = (ApiKeyAuth) defaultClient.getAuthentication("bearerToken");
bearerToken.setApiKey("YOUR API KEY");
// Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
//bearerToken.setApiKeyPrefix("Token");

BundleServicesApi apiInstance = new BundleServicesApi();
String referenceId = "referenceId_example"; // String | 
Long id = 789L; // Long | bundle ID to be off-shelf
try {
    ApiResponseBoolean result = apiInstance.offShelf(referenceId, id);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling BundleServicesApi#offShelf");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **id** | **Long**| bundle ID to be off-shelf |

### Return type

[**ApiResponseBoolean**](ApiResponseBoolean.md)

### Authorization

[bearerToken](../README.md#bearerToken)

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a name="reject"></a>
# **reject**
> ApiResponseBoolean reject(referenceId, id, reviewedBy, comment)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiClient;
//import com.unified.api_client.invoker.ApiException;
//import com.unified.api_client.invoker.Configuration;
//import com.unified.api_client.invoker.auth.*;
//import com.unified.music.api_client.BundleServicesApi;

ApiClient defaultClient = Configuration.getDefaultApiClient();

// Configure API key authorization: bearerToken
ApiKeyAuth bearerToken = (ApiKeyAuth) defaultClient.getAuthentication("bearerToken");
bearerToken.setApiKey("YOUR API KEY");
// Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
//bearerToken.setApiKeyPrefix("Token");

BundleServicesApi apiInstance = new BundleServicesApi();
String referenceId = "referenceId_example"; // String | 
Long id = 789L; // Long | 
String reviewedBy = "reviewedBy_example"; // String | 
String comment = "comment_example"; // String | 
try {
    ApiResponseBoolean result = apiInstance.reject(referenceId, id, reviewedBy, comment);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling BundleServicesApi#reject");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **id** | **Long**|  |
 **reviewedBy** | **String**|  | [optional]
 **comment** | **String**|  | [optional]

### Return type

[**ApiResponseBoolean**](ApiResponseBoolean.md)

### Authorization

[bearerToken](../README.md#bearerToken)

### HTTP request headers

 - **Content-Type**: application/x-www-form-urlencoded
 - **Accept**: application/json

<a name="reorderAll"></a>
# **reorderAll**
> ApiResponseBoolean reorderAll(referenceId, body)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiClient;
//import com.unified.api_client.invoker.ApiException;
//import com.unified.api_client.invoker.Configuration;
//import com.unified.api_client.invoker.auth.*;
//import com.unified.music.api_client.BundleServicesApi;

ApiClient defaultClient = Configuration.getDefaultApiClient();

// Configure API key authorization: bearerToken
ApiKeyAuth bearerToken = (ApiKeyAuth) defaultClient.getAuthentication("bearerToken");
bearerToken.setApiKey("YOUR API KEY");
// Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
//bearerToken.setApiKeyPrefix("Token");

BundleServicesApi apiInstance = new BundleServicesApi();
String referenceId = "referenceId_example"; // String | 
List<Bundle> body = Arrays.asList(new Bundle()); // List<Bundle> | 
try {
    ApiResponseBoolean result = apiInstance.reorderAll(referenceId, body);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling BundleServicesApi#reorderAll");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **body** | [**List&lt;Bundle&gt;**](Bundle.md)|  | [optional]

### Return type

[**ApiResponseBoolean**](ApiResponseBoolean.md)

### Authorization

[bearerToken](../README.md#bearerToken)

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json

<a name="reorderContentsInBundle"></a>
# **reorderContentsInBundle**
> ApiResponseBoolean reorderContentsInBundle(referenceId, bundleId, body, serviceIds, orderByDisplayPosition)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiClient;
//import com.unified.api_client.invoker.ApiException;
//import com.unified.api_client.invoker.Configuration;
//import com.unified.api_client.invoker.auth.*;
//import com.unified.music.api_client.BundleServicesApi;

ApiClient defaultClient = Configuration.getDefaultApiClient();

// Configure API key authorization: bearerToken
ApiKeyAuth bearerToken = (ApiKeyAuth) defaultClient.getAuthentication("bearerToken");
bearerToken.setApiKey("YOUR API KEY");
// Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
//bearerToken.setApiKeyPrefix("Token");

BundleServicesApi apiInstance = new BundleServicesApi();
String referenceId = "referenceId_example"; // String | 
Long bundleId = 789L; // Long | 
List<Content> body = Arrays.asList(new Content()); // List<Content> | 
List<Long> serviceIds = Arrays.asList(56L); // List<Long> | 
Boolean orderByDisplayPosition = true; // Boolean | 
try {
    ApiResponseBoolean result = apiInstance.reorderContentsInBundle(referenceId, bundleId, body, serviceIds, orderByDisplayPosition);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling BundleServicesApi#reorderContentsInBundle");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **bundleId** | **Long**|  |
 **body** | [**List&lt;Content&gt;**](Content.md)|  | [optional]
 **serviceIds** | [**List&lt;Long&gt;**](Long.md)|  | [optional]
 **orderByDisplayPosition** | **Boolean**|  | [optional]

### Return type

[**ApiResponseBoolean**](ApiResponseBoolean.md)

### Authorization

[bearerToken](../README.md#bearerToken)

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json

<a name="update"></a>
# **update**
> ApiResponseBoolean update(referenceId, targetId, id, name, description, recommended, contentProviderId, releaseDate, deactivationDate, giftAllowed, swapAllowed, charged, renewable, redemptionPoint, downloadPriceId, renewalPriceId, dayLifecycle, renewalDayLifecycle, dayLifecycleUnit, renewalDayLifecycleUnit, translationNames, promptTempFileIds, approvedBy, lastModifiedBy, createdBy, show)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiClient;
//import com.unified.api_client.invoker.ApiException;
//import com.unified.api_client.invoker.Configuration;
//import com.unified.api_client.invoker.auth.*;
//import com.unified.music.api_client.BundleServicesApi;

ApiClient defaultClient = Configuration.getDefaultApiClient();

// Configure API key authorization: bearerToken
ApiKeyAuth bearerToken = (ApiKeyAuth) defaultClient.getAuthentication("bearerToken");
bearerToken.setApiKey("YOUR API KEY");
// Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
//bearerToken.setApiKeyPrefix("Token");

BundleServicesApi apiInstance = new BundleServicesApi();
String referenceId = "referenceId_example"; // String | 
Long targetId = 789L; // Long | 
Long id = 789L; // Long | 
String name = "name_example"; // String | 
String description = "description_example"; // String | 
Boolean recommended = true; // Boolean | 
Long contentProviderId = 789L; // Long | 
String releaseDate = "releaseDate_example"; // String | format: yyyy-MM-dd
String deactivationDate = "deactivationDate_example"; // String | format: yyyy-MM-dd
Boolean giftAllowed = true; // Boolean | 
Boolean swapAllowed = false; // Boolean | 
Boolean charged = true; // Boolean | 
Boolean renewable = true; // Boolean | 
Integer redemptionPoint = 56; // Integer | 
Long downloadPriceId = 789L; // Long | 
Long renewalPriceId = 789L; // Long | 
Integer dayLifecycle = 56; // Integer | 
Integer renewalDayLifecycle = 56; // Integer | 
String dayLifecycleUnit = "dayLifecycleUnit_example"; // String | 
String renewalDayLifecycleUnit = "renewalDayLifecycleUnit_example"; // String | 
String translationNames = "translationNames_example"; // String | 
String promptTempFileIds = "promptTempFileIds_example"; // String | 
String approvedBy = "approvedBy_example"; // String | 
String lastModifiedBy = "lastModifiedBy_example"; // String | 
String createdBy = "createdBy_example"; // String | 
Boolean show = true; // Boolean | 
try {
    ApiResponseBoolean result = apiInstance.update(referenceId, targetId, id, name, description, recommended, contentProviderId, releaseDate, deactivationDate, giftAllowed, swapAllowed, charged, renewable, redemptionPoint, downloadPriceId, renewalPriceId, dayLifecycle, renewalDayLifecycle, dayLifecycleUnit, renewalDayLifecycleUnit, translationNames, promptTempFileIds, approvedBy, lastModifiedBy, createdBy, show);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling BundleServicesApi#update");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **targetId** | **Long**|  |
 **id** | **Long**|  | [optional]
 **name** | **String**|  | [optional]
 **description** | **String**|  | [optional]
 **recommended** | **Boolean**|  | [optional]
 **contentProviderId** | **Long**|  | [optional]
 **releaseDate** | **String**| format: yyyy-MM-dd | [optional]
 **deactivationDate** | **String**| format: yyyy-MM-dd | [optional]
 **giftAllowed** | **Boolean**|  | [optional] [default to true]
 **swapAllowed** | **Boolean**|  | [optional] [default to false]
 **charged** | **Boolean**|  | [optional] [default to true]
 **renewable** | **Boolean**|  | [optional] [default to true]
 **redemptionPoint** | **Integer**|  | [optional]
 **downloadPriceId** | **Long**|  | [optional]
 **renewalPriceId** | **Long**|  | [optional]
 **dayLifecycle** | **Integer**|  | [optional]
 **renewalDayLifecycle** | **Integer**|  | [optional]
 **dayLifecycleUnit** | **String**|  | [optional]
 **renewalDayLifecycleUnit** | **String**|  | [optional]
 **translationNames** | **String**|  | [optional]
 **promptTempFileIds** | **String**|  | [optional]
 **approvedBy** | **String**|  | [optional]
 **lastModifiedBy** | **String**|  | [optional]
 **createdBy** | **String**|  | [optional]
 **show** | **Boolean**|  | [optional]

### Return type

[**ApiResponseBoolean**](ApiResponseBoolean.md)

### Authorization

[bearerToken](../README.md#bearerToken)

### HTTP request headers

 - **Content-Type**: application/x-www-form-urlencoded
 - **Accept**: application/json

<a name="updateItem"></a>
# **updateItem**
> ApiResponseBoolean updateItem(referenceId, id, itemId, contentId, serviceCode, defaultItem, displayPosition)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiClient;
//import com.unified.api_client.invoker.ApiException;
//import com.unified.api_client.invoker.Configuration;
//import com.unified.api_client.invoker.auth.*;
//import com.unified.music.api_client.BundleServicesApi;

ApiClient defaultClient = Configuration.getDefaultApiClient();

// Configure API key authorization: bearerToken
ApiKeyAuth bearerToken = (ApiKeyAuth) defaultClient.getAuthentication("bearerToken");
bearerToken.setApiKey("YOUR API KEY");
// Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
//bearerToken.setApiKeyPrefix("Token");

BundleServicesApi apiInstance = new BundleServicesApi();
String referenceId = "referenceId_example"; // String | 
Long id = 789L; // Long | 
Long itemId = 789L; // Long | 
Long contentId = 789L; // Long | 
String serviceCode = "serviceCode_example"; // String | 
Boolean defaultItem = true; // Boolean | 
Long displayPosition = 789L; // Long | 
try {
    ApiResponseBoolean result = apiInstance.updateItem(referenceId, id, itemId, contentId, serviceCode, defaultItem, displayPosition);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling BundleServicesApi#updateItem");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **id** | **Long**|  |
 **itemId** | **Long**|  |
 **contentId** | **Long**|  | [optional]
 **serviceCode** | **String**|  | [optional]
 **defaultItem** | **Boolean**|  | [optional]
 **displayPosition** | **Long**|  | [optional]

### Return type

[**ApiResponseBoolean**](ApiResponseBoolean.md)

### Authorization

[bearerToken](../README.md#bearerToken)

### HTTP request headers

 - **Content-Type**: application/x-www-form-urlencoded
 - **Accept**: application/json

<a name="updateTranslation"></a>
# **updateTranslation**
> ApiResponseBoolean updateTranslation(referenceId, id, translationId, name, promptFile)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiClient;
//import com.unified.api_client.invoker.ApiException;
//import com.unified.api_client.invoker.Configuration;
//import com.unified.api_client.invoker.auth.*;
//import com.unified.music.api_client.BundleServicesApi;

ApiClient defaultClient = Configuration.getDefaultApiClient();

// Configure API key authorization: bearerToken
ApiKeyAuth bearerToken = (ApiKeyAuth) defaultClient.getAuthentication("bearerToken");
bearerToken.setApiKey("YOUR API KEY");
// Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
//bearerToken.setApiKeyPrefix("Token");

BundleServicesApi apiInstance = new BundleServicesApi();
String referenceId = "referenceId_example"; // String | 
Long id = 789L; // Long | 
Long translationId = 789L; // Long | 
String name = "name_example"; // String | 
File promptFile = new File("/path/to/file.txt"); // File | 
try {
    ApiResponseBoolean result = apiInstance.updateTranslation(referenceId, id, translationId, name, promptFile);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling BundleServicesApi#updateTranslation");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **id** | **Long**|  |
 **translationId** | **Long**|  |
 **name** | **String**|  | [optional]
 **promptFile** | **File**|  | [optional]

### Return type

[**ApiResponseBoolean**](ApiResponseBoolean.md)

### Authorization

[bearerToken](../README.md#bearerToken)

### HTTP request headers

 - **Content-Type**: multipart/form-data
 - **Accept**: application/json

<a name="validateContentProviderId"></a>
# **validateContentProviderId**
> ApiResponseBoolean validateContentProviderId(referenceId, contentProviderId)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiClient;
//import com.unified.api_client.invoker.ApiException;
//import com.unified.api_client.invoker.Configuration;
//import com.unified.api_client.invoker.auth.*;
//import com.unified.music.api_client.BundleServicesApi;

ApiClient defaultClient = Configuration.getDefaultApiClient();

// Configure API key authorization: bearerToken
ApiKeyAuth bearerToken = (ApiKeyAuth) defaultClient.getAuthentication("bearerToken");
bearerToken.setApiKey("YOUR API KEY");
// Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
//bearerToken.setApiKeyPrefix("Token");

BundleServicesApi apiInstance = new BundleServicesApi();
String referenceId = "referenceId_example"; // String | 
Long contentProviderId = 789L; // Long | 
try {
    ApiResponseBoolean result = apiInstance.validateContentProviderId(referenceId, contentProviderId);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling BundleServicesApi#validateContentProviderId");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **contentProviderId** | **Long**|  | [optional]

### Return type

[**ApiResponseBoolean**](ApiResponseBoolean.md)

### Authorization

[bearerToken](../README.md#bearerToken)

### HTTP request headers

 - **Content-Type**: application/x-www-form-urlencoded
 - **Accept**: application/json

<a name="validateDeactivationDate"></a>
# **validateDeactivationDate**
> ApiResponseBoolean validateDeactivationDate(referenceId, deactivationDate)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiClient;
//import com.unified.api_client.invoker.ApiException;
//import com.unified.api_client.invoker.Configuration;
//import com.unified.api_client.invoker.auth.*;
//import com.unified.music.api_client.BundleServicesApi;

ApiClient defaultClient = Configuration.getDefaultApiClient();

// Configure API key authorization: bearerToken
ApiKeyAuth bearerToken = (ApiKeyAuth) defaultClient.getAuthentication("bearerToken");
bearerToken.setApiKey("YOUR API KEY");
// Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
//bearerToken.setApiKeyPrefix("Token");

BundleServicesApi apiInstance = new BundleServicesApi();
String referenceId = "referenceId_example"; // String | 
String deactivationDate = "deactivationDate_example"; // String | format: yyyy-MM-dd
try {
    ApiResponseBoolean result = apiInstance.validateDeactivationDate(referenceId, deactivationDate);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling BundleServicesApi#validateDeactivationDate");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **deactivationDate** | **String**| format: yyyy-MM-dd | [optional]

### Return type

[**ApiResponseBoolean**](ApiResponseBoolean.md)

### Authorization

[bearerToken](../README.md#bearerToken)

### HTTP request headers

 - **Content-Type**: application/x-www-form-urlencoded
 - **Accept**: application/json

<a name="validateDownloadPriceId"></a>
# **validateDownloadPriceId**
> ApiResponseBoolean validateDownloadPriceId(referenceId, downloadPriceId)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiClient;
//import com.unified.api_client.invoker.ApiException;
//import com.unified.api_client.invoker.Configuration;
//import com.unified.api_client.invoker.auth.*;
//import com.unified.music.api_client.BundleServicesApi;

ApiClient defaultClient = Configuration.getDefaultApiClient();

// Configure API key authorization: bearerToken
ApiKeyAuth bearerToken = (ApiKeyAuth) defaultClient.getAuthentication("bearerToken");
bearerToken.setApiKey("YOUR API KEY");
// Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
//bearerToken.setApiKeyPrefix("Token");

BundleServicesApi apiInstance = new BundleServicesApi();
String referenceId = "referenceId_example"; // String | 
Long downloadPriceId = 789L; // Long | 
try {
    ApiResponseBoolean result = apiInstance.validateDownloadPriceId(referenceId, downloadPriceId);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling BundleServicesApi#validateDownloadPriceId");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **downloadPriceId** | **Long**|  | [optional]

### Return type

[**ApiResponseBoolean**](ApiResponseBoolean.md)

### Authorization

[bearerToken](../README.md#bearerToken)

### HTTP request headers

 - **Content-Type**: application/x-www-form-urlencoded
 - **Accept**: application/json

<a name="validateId"></a>
# **validateId**
> ApiResponseBoolean validateId(referenceId, id)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiClient;
//import com.unified.api_client.invoker.ApiException;
//import com.unified.api_client.invoker.Configuration;
//import com.unified.api_client.invoker.auth.*;
//import com.unified.music.api_client.BundleServicesApi;

ApiClient defaultClient = Configuration.getDefaultApiClient();

// Configure API key authorization: bearerToken
ApiKeyAuth bearerToken = (ApiKeyAuth) defaultClient.getAuthentication("bearerToken");
bearerToken.setApiKey("YOUR API KEY");
// Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
//bearerToken.setApiKeyPrefix("Token");

BundleServicesApi apiInstance = new BundleServicesApi();
String referenceId = "referenceId_example"; // String | 
Long id = 789L; // Long | 
try {
    ApiResponseBoolean result = apiInstance.validateId(referenceId, id);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling BundleServicesApi#validateId");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **id** | **Long**|  | [optional]

### Return type

[**ApiResponseBoolean**](ApiResponseBoolean.md)

### Authorization

[bearerToken](../README.md#bearerToken)

### HTTP request headers

 - **Content-Type**: application/x-www-form-urlencoded
 - **Accept**: application/json

<a name="validateInsertTempPrompt"></a>
# **validateInsertTempPrompt**
> ApiResponseBoolean validateInsertTempPrompt(referenceId, languageId, promptFile)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiClient;
//import com.unified.api_client.invoker.ApiException;
//import com.unified.api_client.invoker.Configuration;
//import com.unified.api_client.invoker.auth.*;
//import com.unified.music.api_client.BundleServicesApi;

ApiClient defaultClient = Configuration.getDefaultApiClient();

// Configure API key authorization: bearerToken
ApiKeyAuth bearerToken = (ApiKeyAuth) defaultClient.getAuthentication("bearerToken");
bearerToken.setApiKey("YOUR API KEY");
// Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
//bearerToken.setApiKeyPrefix("Token");

BundleServicesApi apiInstance = new BundleServicesApi();
String referenceId = "referenceId_example"; // String | 
Long languageId = 789L; // Long | 
File promptFile = new File("/path/to/file.txt"); // File | 
try {
    ApiResponseBoolean result = apiInstance.validateInsertTempPrompt(referenceId, languageId, promptFile);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling BundleServicesApi#validateInsertTempPrompt");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **languageId** | **Long**|  |
 **promptFile** | **File**|  | [optional]

### Return type

[**ApiResponseBoolean**](ApiResponseBoolean.md)

### Authorization

[bearerToken](../README.md#bearerToken)

### HTTP request headers

 - **Content-Type**: multipart/form-data
 - **Accept**: application/json

<a name="validateItemContentId"></a>
# **validateItemContentId**
> ApiResponseBoolean validateItemContentId(referenceId, id, contentId)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiClient;
//import com.unified.api_client.invoker.ApiException;
//import com.unified.api_client.invoker.Configuration;
//import com.unified.api_client.invoker.auth.*;
//import com.unified.music.api_client.BundleServicesApi;

ApiClient defaultClient = Configuration.getDefaultApiClient();

// Configure API key authorization: bearerToken
ApiKeyAuth bearerToken = (ApiKeyAuth) defaultClient.getAuthentication("bearerToken");
bearerToken.setApiKey("YOUR API KEY");
// Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
//bearerToken.setApiKeyPrefix("Token");

BundleServicesApi apiInstance = new BundleServicesApi();
String referenceId = "referenceId_example"; // String | 
Long id = 789L; // Long | 
Long contentId = 789L; // Long | 
try {
    ApiResponseBoolean result = apiInstance.validateItemContentId(referenceId, id, contentId);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling BundleServicesApi#validateItemContentId");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **id** | **Long**|  |
 **contentId** | **Long**|  | [optional]

### Return type

[**ApiResponseBoolean**](ApiResponseBoolean.md)

### Authorization

[bearerToken](../README.md#bearerToken)

### HTTP request headers

 - **Content-Type**: application/x-www-form-urlencoded
 - **Accept**: application/json

<a name="validateItemServiceCode"></a>
# **validateItemServiceCode**
> ApiResponseBoolean validateItemServiceCode(referenceId, id, serviceCode)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiClient;
//import com.unified.api_client.invoker.ApiException;
//import com.unified.api_client.invoker.Configuration;
//import com.unified.api_client.invoker.auth.*;
//import com.unified.music.api_client.BundleServicesApi;

ApiClient defaultClient = Configuration.getDefaultApiClient();

// Configure API key authorization: bearerToken
ApiKeyAuth bearerToken = (ApiKeyAuth) defaultClient.getAuthentication("bearerToken");
bearerToken.setApiKey("YOUR API KEY");
// Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
//bearerToken.setApiKeyPrefix("Token");

BundleServicesApi apiInstance = new BundleServicesApi();
String referenceId = "referenceId_example"; // String | 
Long id = 789L; // Long | 
String serviceCode = "serviceCode_example"; // String | 
try {
    ApiResponseBoolean result = apiInstance.validateItemServiceCode(referenceId, id, serviceCode);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling BundleServicesApi#validateItemServiceCode");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **id** | **Long**|  |
 **serviceCode** | **String**|  | [optional]

### Return type

[**ApiResponseBoolean**](ApiResponseBoolean.md)

### Authorization

[bearerToken](../README.md#bearerToken)

### HTTP request headers

 - **Content-Type**: application/x-www-form-urlencoded
 - **Accept**: application/json

<a name="validateName"></a>
# **validateName**
> ApiResponseBoolean validateName(referenceId, name, excludeId)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiClient;
//import com.unified.api_client.invoker.ApiException;
//import com.unified.api_client.invoker.Configuration;
//import com.unified.api_client.invoker.auth.*;
//import com.unified.music.api_client.BundleServicesApi;

ApiClient defaultClient = Configuration.getDefaultApiClient();

// Configure API key authorization: bearerToken
ApiKeyAuth bearerToken = (ApiKeyAuth) defaultClient.getAuthentication("bearerToken");
bearerToken.setApiKey("YOUR API KEY");
// Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
//bearerToken.setApiKeyPrefix("Token");

BundleServicesApi apiInstance = new BundleServicesApi();
String referenceId = "referenceId_example"; // String | 
String name = "name_example"; // String | 
Long excludeId = 789L; // Long | 
try {
    ApiResponseBoolean result = apiInstance.validateName(referenceId, name, excludeId);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling BundleServicesApi#validateName");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **name** | **String**|  | [optional]
 **excludeId** | **Long**|  | [optional]

### Return type

[**ApiResponseBoolean**](ApiResponseBoolean.md)

### Authorization

[bearerToken](../README.md#bearerToken)

### HTTP request headers

 - **Content-Type**: application/x-www-form-urlencoded
 - **Accept**: application/json

<a name="validateReleaseDate"></a>
# **validateReleaseDate**
> ApiResponseBoolean validateReleaseDate(referenceId, releaseDate)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiClient;
//import com.unified.api_client.invoker.ApiException;
//import com.unified.api_client.invoker.Configuration;
//import com.unified.api_client.invoker.auth.*;
//import com.unified.music.api_client.BundleServicesApi;

ApiClient defaultClient = Configuration.getDefaultApiClient();

// Configure API key authorization: bearerToken
ApiKeyAuth bearerToken = (ApiKeyAuth) defaultClient.getAuthentication("bearerToken");
bearerToken.setApiKey("YOUR API KEY");
// Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
//bearerToken.setApiKeyPrefix("Token");

BundleServicesApi apiInstance = new BundleServicesApi();
String referenceId = "referenceId_example"; // String | 
String releaseDate = "releaseDate_example"; // String | format: yyyy-MM-dd
try {
    ApiResponseBoolean result = apiInstance.validateReleaseDate(referenceId, releaseDate);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling BundleServicesApi#validateReleaseDate");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **releaseDate** | **String**| format: yyyy-MM-dd | [optional]

### Return type

[**ApiResponseBoolean**](ApiResponseBoolean.md)

### Authorization

[bearerToken](../README.md#bearerToken)

### HTTP request headers

 - **Content-Type**: application/x-www-form-urlencoded
 - **Accept**: application/json

<a name="validateRenewalPriceId"></a>
# **validateRenewalPriceId**
> ApiResponseBoolean validateRenewalPriceId(referenceId, renewalPriceId)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiClient;
//import com.unified.api_client.invoker.ApiException;
//import com.unified.api_client.invoker.Configuration;
//import com.unified.api_client.invoker.auth.*;
//import com.unified.music.api_client.BundleServicesApi;

ApiClient defaultClient = Configuration.getDefaultApiClient();

// Configure API key authorization: bearerToken
ApiKeyAuth bearerToken = (ApiKeyAuth) defaultClient.getAuthentication("bearerToken");
bearerToken.setApiKey("YOUR API KEY");
// Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
//bearerToken.setApiKeyPrefix("Token");

BundleServicesApi apiInstance = new BundleServicesApi();
String referenceId = "referenceId_example"; // String | 
Long renewalPriceId = 789L; // Long | 
try {
    ApiResponseBoolean result = apiInstance.validateRenewalPriceId(referenceId, renewalPriceId);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling BundleServicesApi#validateRenewalPriceId");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **renewalPriceId** | **Long**|  | [optional]

### Return type

[**ApiResponseBoolean**](ApiResponseBoolean.md)

### Authorization

[bearerToken](../README.md#bearerToken)

### HTTP request headers

 - **Content-Type**: application/x-www-form-urlencoded
 - **Accept**: application/json

<a name="validateServiceId"></a>
# **validateServiceId**
> ApiResponseBoolean validateServiceId(referenceId, serviceId)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiClient;
//import com.unified.api_client.invoker.ApiException;
//import com.unified.api_client.invoker.Configuration;
//import com.unified.api_client.invoker.auth.*;
//import com.unified.music.api_client.BundleServicesApi;

ApiClient defaultClient = Configuration.getDefaultApiClient();

// Configure API key authorization: bearerToken
ApiKeyAuth bearerToken = (ApiKeyAuth) defaultClient.getAuthentication("bearerToken");
bearerToken.setApiKey("YOUR API KEY");
// Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
//bearerToken.setApiKeyPrefix("Token");

BundleServicesApi apiInstance = new BundleServicesApi();
String referenceId = "referenceId_example"; // String | 
Integer serviceId = 56; // Integer | 
try {
    ApiResponseBoolean result = apiInstance.validateServiceId(referenceId, serviceId);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling BundleServicesApi#validateServiceId");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **serviceId** | **Integer**|  | [optional]

### Return type

[**ApiResponseBoolean**](ApiResponseBoolean.md)

### Authorization

[bearerToken](../README.md#bearerToken)

### HTTP request headers

 - **Content-Type**: application/x-www-form-urlencoded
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
//import com.unified.music.api_client.BundleServicesApi;

ApiClient defaultClient = Configuration.getDefaultApiClient();

// Configure API key authorization: bearerToken
ApiKeyAuth bearerToken = (ApiKeyAuth) defaultClient.getAuthentication("bearerToken");
bearerToken.setApiKey("YOUR API KEY");
// Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
//bearerToken.setApiKeyPrefix("Token");

BundleServicesApi apiInstance = new BundleServicesApi();
String referenceId = "referenceId_example"; // String | 
Long id = 789L; // Long | 
Long languageId = 789L; // Long | 
try {
    ApiResponseBoolean result = apiInstance.validateTranslationLanguageId(referenceId, id, languageId);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling BundleServicesApi#validateTranslationLanguageId");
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
//import com.unified.music.api_client.BundleServicesApi;

ApiClient defaultClient = Configuration.getDefaultApiClient();

// Configure API key authorization: bearerToken
ApiKeyAuth bearerToken = (ApiKeyAuth) defaultClient.getAuthentication("bearerToken");
bearerToken.setApiKey("YOUR API KEY");
// Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
//bearerToken.setApiKeyPrefix("Token");

BundleServicesApi apiInstance = new BundleServicesApi();
String referenceId = "referenceId_example"; // String | 
Long id = 789L; // Long | 
String name = "name_example"; // String | 
try {
    ApiResponseBoolean result = apiInstance.validateTranslationName(referenceId, id, name);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling BundleServicesApi#validateTranslationName");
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

<a name="validateTranslationNames"></a>
# **validateTranslationNames**
> ApiResponseBoolean validateTranslationNames(referenceId, translationNames)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiClient;
//import com.unified.api_client.invoker.ApiException;
//import com.unified.api_client.invoker.Configuration;
//import com.unified.api_client.invoker.auth.*;
//import com.unified.music.api_client.BundleServicesApi;

ApiClient defaultClient = Configuration.getDefaultApiClient();

// Configure API key authorization: bearerToken
ApiKeyAuth bearerToken = (ApiKeyAuth) defaultClient.getAuthentication("bearerToken");
bearerToken.setApiKey("YOUR API KEY");
// Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
//bearerToken.setApiKeyPrefix("Token");

BundleServicesApi apiInstance = new BundleServicesApi();
String referenceId = "referenceId_example"; // String | 
String translationNames = "translationNames_example"; // String | 
try {
    ApiResponseBoolean result = apiInstance.validateTranslationNames(referenceId, translationNames);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling BundleServicesApi#validateTranslationNames");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **translationNames** | **String**|  | [optional]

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
//import com.unified.music.api_client.BundleServicesApi;

ApiClient defaultClient = Configuration.getDefaultApiClient();

// Configure API key authorization: bearerToken
ApiKeyAuth bearerToken = (ApiKeyAuth) defaultClient.getAuthentication("bearerToken");
bearerToken.setApiKey("YOUR API KEY");
// Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
//bearerToken.setApiKeyPrefix("Token");

BundleServicesApi apiInstance = new BundleServicesApi();
String referenceId = "referenceId_example"; // String | 
Long id = 789L; // Long | 
File promptFile = new File("/path/to/file.txt"); // File | 
try {
    ApiResponseBoolean result = apiInstance.validateTranslationPromptFile(referenceId, id, promptFile);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling BundleServicesApi#validateTranslationPromptFile");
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

