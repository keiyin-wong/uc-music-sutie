# ArtistServicesApi

All URIs are relative to *http://localhost/music-suite*

Method | HTTP request | Description
------------- | ------------- | -------------
[**approve**](ArtistServicesApi.md#approve) | **PUT** /artist/{id}/approve | 
[**countDistinctApprovalStatus**](ArtistServicesApi.md#countDistinctApprovalStatus) | **GET** /artist/count/distinct/approvalStatus | 
[**deleteById**](ArtistServicesApi.md#deleteById) | **DELETE** /artist/{id} | 
[**deletePictureById**](ArtistServicesApi.md#deletePictureById) | **DELETE** /artist/{id}/picture/{pictureId} | 
[**deleteTempPrompt**](ArtistServicesApi.md#deleteTempPrompt) | **DELETE** /artist/temp/prompt/{languageId}/{tempFileId} | 
[**deleteTranslationById**](ArtistServicesApi.md#deleteTranslationById) | **DELETE** /artist/{id}/translation/{translationId} | 
[**getAll**](ArtistServicesApi.md#getAll) | **GET** /artist/all | 
[**getAllByExcludedIds**](ArtistServicesApi.md#getAllByExcludedIds) | **POST** /artist/all-by-excluded-ids | 
[**getAllByExcludedIdsOptionalCpId**](ArtistServicesApi.md#getAllByExcludedIdsOptionalCpId) | **POST** /artist/all-by-excluded-ids-optional-cpid | 
[**getArtistProfileForms**](ArtistServicesApi.md#getArtistProfileForms) | **GET** /artist/form-field | 
[**getByContentProviderId**](ArtistServicesApi.md#getByContentProviderId) | **GET** /artist/content-provider/{contentProviderId} | 
[**getByGenreId**](ArtistServicesApi.md#getByGenreId) | **GET** /artist/genre/{genreId} | 
[**getById**](ArtistServicesApi.md#getById) | **GET** /artist/{id} | 
[**getByName**](ArtistServicesApi.md#getByName) | **GET** /artist/name/{artistName} | 
[**getByNameAndCpId**](ArtistServicesApi.md#getByNameAndCpId) | **GET** /artist/name/{artistName}/content-provider/{contentProviderId} | 
[**getByTagId**](ArtistServicesApi.md#getByTagId) | **GET** /artist/tag/{tagId} | 
[**getFiltered**](ArtistServicesApi.md#getFiltered) | **GET** /artist/filter | 
[**getPictureById**](ArtistServicesApi.md#getPictureById) | **GET** /artist/{id}/picture/{pictureId} | 
[**getPromptFileById**](ArtistServicesApi.md#getPromptFileById) | **GET** /artist/{id}/promptFile | 
[**getTempPrompt**](ArtistServicesApi.md#getTempPrompt) | **GET** /artist/temp/prompt/{languageId}/{tempFileId} | 
[**getTranslationPromptFile**](ArtistServicesApi.md#getTranslationPromptFile) | **GET** /artist/{id}/translation/{translationId}/promptFile | 
[**insert**](ArtistServicesApi.md#insert) | **POST** /artist | 
[**insertPicture**](ArtistServicesApi.md#insertPicture) | **POST** /artist/{id}/picture | 
[**insertTempPrompt**](ArtistServicesApi.md#insertTempPrompt) | **POST** /artist/temp/prompt/{languageId} | 
[**insertTranslation**](ArtistServicesApi.md#insertTranslation) | **POST** /artist/{id}/translation | 
[**reject**](ArtistServicesApi.md#reject) | **PUT** /artist/{id}/reject | 
[**reorderAll**](ArtistServicesApi.md#reorderAll) | **POST** /artist/all/reorder | 
[**update**](ArtistServicesApi.md#update) | **PUT** /artist/{id} | 
[**updateTranslation**](ArtistServicesApi.md#updateTranslation) | **PUT** /artist/{id}/translation/{translationId} | 
[**validateContentProviderId**](ArtistServicesApi.md#validateContentProviderId) | **POST** /artist/validate/contentProviderId | 
[**validateGenreIds**](ArtistServicesApi.md#validateGenreIds) | **POST** /artist/validate/genreIds | 
[**validateInsertPicture**](ArtistServicesApi.md#validateInsertPicture) | **POST** /artist/{id}/picture/validate | 
[**validateInsertTempPrompt**](ArtistServicesApi.md#validateInsertTempPrompt) | **POST** /artist/temp/prompt/{languageId}/validate | 
[**validateName**](ArtistServicesApi.md#validateName) | **POST** /artist/validate/name | 
[**validateTagNames**](ArtistServicesApi.md#validateTagNames) | **POST** /artist/validate/tagNames | 
[**validateTranslationLanguageId**](ArtistServicesApi.md#validateTranslationLanguageId) | **POST** /artist/{id}/translation/validate/languageId | 
[**validateTranslationName**](ArtistServicesApi.md#validateTranslationName) | **POST** /artist/{id}/translation/validate/name | 
[**validateTranslationNames**](ArtistServicesApi.md#validateTranslationNames) | **POST** /artist/validate/translationNames | 
[**validateTranslationPromptFile**](ArtistServicesApi.md#validateTranslationPromptFile) | **POST** /artist/{id}/translation/validate/promptFile | 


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
//import com.unified.music.api_client.ArtistServicesApi;

ApiClient defaultClient = Configuration.getDefaultApiClient();

// Configure API key authorization: bearerToken
ApiKeyAuth bearerToken = (ApiKeyAuth) defaultClient.getAuthentication("bearerToken");
bearerToken.setApiKey("YOUR API KEY");
// Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
//bearerToken.setApiKeyPrefix("Token");

ArtistServicesApi apiInstance = new ArtistServicesApi();
String referenceId = "referenceId_example"; // String | 
Long id = 789L; // Long | 
String reviewedBy = "reviewedBy_example"; // String | 
String comment = "comment_example"; // String | 
try {
    ApiResponseBoolean result = apiInstance.approve(referenceId, id, reviewedBy, comment);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling ArtistServicesApi#approve");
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
//import com.unified.music.api_client.ArtistServicesApi;

ApiClient defaultClient = Configuration.getDefaultApiClient();

// Configure API key authorization: bearerToken
ApiKeyAuth bearerToken = (ApiKeyAuth) defaultClient.getAuthentication("bearerToken");
bearerToken.setApiKey("YOUR API KEY");
// Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
//bearerToken.setApiKeyPrefix("Token");

ArtistServicesApi apiInstance = new ArtistServicesApi();
String referenceId = "referenceId_example"; // String | 
try {
    ApiResponseListApiCountWithCriteria result = apiInstance.countDistinctApprovalStatus(referenceId);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling ArtistServicesApi#countDistinctApprovalStatus");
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
//import com.unified.music.api_client.ArtistServicesApi;

ApiClient defaultClient = Configuration.getDefaultApiClient();

// Configure API key authorization: bearerToken
ApiKeyAuth bearerToken = (ApiKeyAuth) defaultClient.getAuthentication("bearerToken");
bearerToken.setApiKey("YOUR API KEY");
// Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
//bearerToken.setApiKeyPrefix("Token");

ArtistServicesApi apiInstance = new ArtistServicesApi();
String referenceId = "referenceId_example"; // String | 
Long id = 789L; // Long | 
try {
    ApiResponseBoolean result = apiInstance.deleteById(referenceId, id);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling ArtistServicesApi#deleteById");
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

<a name="deletePictureById"></a>
# **deletePictureById**
> ApiResponseBoolean deletePictureById(referenceId, id, pictureId)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiClient;
//import com.unified.api_client.invoker.ApiException;
//import com.unified.api_client.invoker.Configuration;
//import com.unified.api_client.invoker.auth.*;
//import com.unified.music.api_client.ArtistServicesApi;

ApiClient defaultClient = Configuration.getDefaultApiClient();

// Configure API key authorization: bearerToken
ApiKeyAuth bearerToken = (ApiKeyAuth) defaultClient.getAuthentication("bearerToken");
bearerToken.setApiKey("YOUR API KEY");
// Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
//bearerToken.setApiKeyPrefix("Token");

ArtistServicesApi apiInstance = new ArtistServicesApi();
String referenceId = "referenceId_example"; // String | 
Long id = 789L; // Long | 
Long pictureId = 789L; // Long | 
try {
    ApiResponseBoolean result = apiInstance.deletePictureById(referenceId, id, pictureId);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling ArtistServicesApi#deletePictureById");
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
//import com.unified.music.api_client.ArtistServicesApi;

ApiClient defaultClient = Configuration.getDefaultApiClient();

// Configure API key authorization: bearerToken
ApiKeyAuth bearerToken = (ApiKeyAuth) defaultClient.getAuthentication("bearerToken");
bearerToken.setApiKey("YOUR API KEY");
// Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
//bearerToken.setApiKeyPrefix("Token");

ArtistServicesApi apiInstance = new ArtistServicesApi();
String referenceId = "referenceId_example"; // String | 
Long languageId = 789L; // Long | 
String tempFileId = "tempFileId_example"; // String | 
try {
    ApiResponseBoolean result = apiInstance.deleteTempPrompt(referenceId, languageId, tempFileId);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling ArtistServicesApi#deleteTempPrompt");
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
//import com.unified.music.api_client.ArtistServicesApi;

ApiClient defaultClient = Configuration.getDefaultApiClient();

// Configure API key authorization: bearerToken
ApiKeyAuth bearerToken = (ApiKeyAuth) defaultClient.getAuthentication("bearerToken");
bearerToken.setApiKey("YOUR API KEY");
// Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
//bearerToken.setApiKeyPrefix("Token");

ArtistServicesApi apiInstance = new ArtistServicesApi();
String referenceId = "referenceId_example"; // String | 
Long id = 789L; // Long | 
Long translationId = 789L; // Long | 
try {
    ApiResponseBoolean result = apiInstance.deleteTranslationById(referenceId, id, translationId);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling ArtistServicesApi#deleteTranslationById");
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
> ApiResponseApiPaginationArtist getAll(referenceId, languageId, filterByDisplayPosition, displayPositionIsNotNull, keyword, publishedOnly, artistIdsToExclude, pageNumber, pageSize)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiClient;
//import com.unified.api_client.invoker.ApiException;
//import com.unified.api_client.invoker.Configuration;
//import com.unified.api_client.invoker.auth.*;
//import com.unified.music.api_client.ArtistServicesApi;

ApiClient defaultClient = Configuration.getDefaultApiClient();

// Configure API key authorization: bearerToken
ApiKeyAuth bearerToken = (ApiKeyAuth) defaultClient.getAuthentication("bearerToken");
bearerToken.setApiKey("YOUR API KEY");
// Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
//bearerToken.setApiKeyPrefix("Token");

ArtistServicesApi apiInstance = new ArtistServicesApi();
String referenceId = "referenceId_example"; // String | 
Long languageId = 789L; // Long | language ID of language to filter the artist
Boolean filterByDisplayPosition = false; // Boolean | If the result wants the Album without considering the values of 'display_order', then set to 'false'
Boolean displayPositionIsNotNull = false; // Boolean | If the result only wants translated albums with a value in its display position
String keyword = "keyword_example"; // String | 
Boolean publishedOnly = true; // Boolean | if the result shall only show published content.
List<Long> artistIdsToExclude = Arrays.asList(56L); // List<Long> | 
Integer pageNumber = 56; // Integer | 
Integer pageSize = 56; // Integer | 
try {
    ApiResponseApiPaginationArtist result = apiInstance.getAll(referenceId, languageId, filterByDisplayPosition, displayPositionIsNotNull, keyword, publishedOnly, artistIdsToExclude, pageNumber, pageSize);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling ArtistServicesApi#getAll");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **languageId** | **Long**| language ID of language to filter the artist | [optional]
 **filterByDisplayPosition** | **Boolean**| If the result wants the Album without considering the values of &#39;display_order&#39;, then set to &#39;false&#39; | [optional] [default to false]
 **displayPositionIsNotNull** | **Boolean**| If the result only wants translated albums with a value in its display position | [optional] [default to false]
 **keyword** | **String**|  | [optional]
 **publishedOnly** | **Boolean**| if the result shall only show published content. | [optional] [default to true]
 **artistIdsToExclude** | [**List&lt;Long&gt;**](Long.md)|  | [optional]
 **pageNumber** | **Integer**|  | [optional]
 **pageSize** | **Integer**|  | [optional]

### Return type

[**ApiResponseApiPaginationArtist**](ApiResponseApiPaginationArtist.md)

### Authorization

[bearerToken](../README.md#bearerToken)

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a name="getAllByExcludedIds"></a>
# **getAllByExcludedIds**
> ApiResponseApiPaginationArtist getAllByExcludedIds(referenceId, languageId, filterByDisplayPosition, displayPositionIsNotNull, keyword, publishedOnly, artistIdsToExclude, pageNumber, pageSize)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiClient;
//import com.unified.api_client.invoker.ApiException;
//import com.unified.api_client.invoker.Configuration;
//import com.unified.api_client.invoker.auth.*;
//import com.unified.music.api_client.ArtistServicesApi;

ApiClient defaultClient = Configuration.getDefaultApiClient();

// Configure API key authorization: bearerToken
ApiKeyAuth bearerToken = (ApiKeyAuth) defaultClient.getAuthentication("bearerToken");
bearerToken.setApiKey("YOUR API KEY");
// Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
//bearerToken.setApiKeyPrefix("Token");

ArtistServicesApi apiInstance = new ArtistServicesApi();
String referenceId = "referenceId_example"; // String | 
Long languageId = 789L; // Long | language ID of language to filter the artist
Boolean filterByDisplayPosition = false; // Boolean | If the result wants the Album without considering the values of 'display_order', then set to 'false'
Boolean displayPositionIsNotNull = false; // Boolean | If the result only wants translated albums with a value in its display position
String keyword = "keyword_example"; // String | 
Boolean publishedOnly = true; // Boolean | if the result shall only show published content.
String artistIdsToExclude = "artistIdsToExclude_example"; // String | 
Integer pageNumber = 56; // Integer | 
Integer pageSize = 56; // Integer | 
try {
    ApiResponseApiPaginationArtist result = apiInstance.getAllByExcludedIds(referenceId, languageId, filterByDisplayPosition, displayPositionIsNotNull, keyword, publishedOnly, artistIdsToExclude, pageNumber, pageSize);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling ArtistServicesApi#getAllByExcludedIds");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **languageId** | **Long**| language ID of language to filter the artist | [optional]
 **filterByDisplayPosition** | **Boolean**| If the result wants the Album without considering the values of &#39;display_order&#39;, then set to &#39;false&#39; | [optional] [default to false]
 **displayPositionIsNotNull** | **Boolean**| If the result only wants translated albums with a value in its display position | [optional] [default to false]
 **keyword** | **String**|  | [optional]
 **publishedOnly** | **Boolean**| if the result shall only show published content. | [optional] [default to true]
 **artistIdsToExclude** | **String**|  | [optional]
 **pageNumber** | **Integer**|  | [optional]
 **pageSize** | **Integer**|  | [optional]

### Return type

[**ApiResponseApiPaginationArtist**](ApiResponseApiPaginationArtist.md)

### Authorization

[bearerToken](../README.md#bearerToken)

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a name="getAllByExcludedIdsOptionalCpId"></a>
# **getAllByExcludedIdsOptionalCpId**
> ApiResponseApiPaginationArtist getAllByExcludedIdsOptionalCpId(referenceId, languageId, filterByDisplayPosition, displayPositionIsNotNull, keyword, publishedOnly, artistIdsToExclude, pageNumber, pageSize)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiClient;
//import com.unified.api_client.invoker.ApiException;
//import com.unified.api_client.invoker.Configuration;
//import com.unified.api_client.invoker.auth.*;
//import com.unified.music.api_client.ArtistServicesApi;

ApiClient defaultClient = Configuration.getDefaultApiClient();

// Configure API key authorization: bearerToken
ApiKeyAuth bearerToken = (ApiKeyAuth) defaultClient.getAuthentication("bearerToken");
bearerToken.setApiKey("YOUR API KEY");
// Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
//bearerToken.setApiKeyPrefix("Token");

ArtistServicesApi apiInstance = new ArtistServicesApi();
String referenceId = "referenceId_example"; // String | 
Long languageId = 789L; // Long | language ID of language to filter the artist
Boolean filterByDisplayPosition = false; // Boolean | If the result wants the Album without considering the values of 'display_order', then set to 'false'
Boolean displayPositionIsNotNull = false; // Boolean | If the result only wants translated albums with a value in its display position
String keyword = "keyword_example"; // String | 
Boolean publishedOnly = true; // Boolean | If the result shall only show published content.
String artistIdsToExclude = "artistIdsToExclude_example"; // String | 
Integer pageNumber = 56; // Integer | 
Integer pageSize = 56; // Integer | 
try {
    ApiResponseApiPaginationArtist result = apiInstance.getAllByExcludedIdsOptionalCpId(referenceId, languageId, filterByDisplayPosition, displayPositionIsNotNull, keyword, publishedOnly, artistIdsToExclude, pageNumber, pageSize);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling ArtistServicesApi#getAllByExcludedIdsOptionalCpId");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **languageId** | **Long**| language ID of language to filter the artist | [optional]
 **filterByDisplayPosition** | **Boolean**| If the result wants the Album without considering the values of &#39;display_order&#39;, then set to &#39;false&#39; | [optional] [default to false]
 **displayPositionIsNotNull** | **Boolean**| If the result only wants translated albums with a value in its display position | [optional] [default to false]
 **keyword** | **String**|  | [optional]
 **publishedOnly** | **Boolean**| If the result shall only show published content. | [optional] [default to true]
 **artistIdsToExclude** | **String**|  | [optional]
 **pageNumber** | **Integer**|  | [optional]
 **pageSize** | **Integer**|  | [optional]

### Return type

[**ApiResponseApiPaginationArtist**](ApiResponseApiPaginationArtist.md)

### Authorization

[bearerToken](../README.md#bearerToken)

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a name="getArtistProfileForms"></a>
# **getArtistProfileForms**
> Map&lt;String, Object&gt; getArtistProfileForms()



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiClient;
//import com.unified.api_client.invoker.ApiException;
//import com.unified.api_client.invoker.Configuration;
//import com.unified.api_client.invoker.auth.*;
//import com.unified.music.api_client.ArtistServicesApi;

ApiClient defaultClient = Configuration.getDefaultApiClient();

// Configure API key authorization: bearerToken
ApiKeyAuth bearerToken = (ApiKeyAuth) defaultClient.getAuthentication("bearerToken");
bearerToken.setApiKey("YOUR API KEY");
// Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
//bearerToken.setApiKeyPrefix("Token");

ArtistServicesApi apiInstance = new ArtistServicesApi();
try {
    Map<String, Object> result = apiInstance.getArtistProfileForms();
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling ArtistServicesApi#getArtistProfileForms");
    e.printStackTrace();
}
```

### Parameters
This endpoint does not need any parameter.

### Return type

**Map&lt;String, Object&gt;**

### Authorization

[bearerToken](../README.md#bearerToken)

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a name="getByContentProviderId"></a>
# **getByContentProviderId**
> ApiResponseApiPaginationArtist getByContentProviderId(referenceId, contentProviderId, pageNumber, pageSize)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiClient;
//import com.unified.api_client.invoker.ApiException;
//import com.unified.api_client.invoker.Configuration;
//import com.unified.api_client.invoker.auth.*;
//import com.unified.music.api_client.ArtistServicesApi;

ApiClient defaultClient = Configuration.getDefaultApiClient();

// Configure API key authorization: bearerToken
ApiKeyAuth bearerToken = (ApiKeyAuth) defaultClient.getAuthentication("bearerToken");
bearerToken.setApiKey("YOUR API KEY");
// Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
//bearerToken.setApiKeyPrefix("Token");

ArtistServicesApi apiInstance = new ArtistServicesApi();
String referenceId = "referenceId_example"; // String | 
Long contentProviderId = 789L; // Long | 
Integer pageNumber = 56; // Integer | 
Integer pageSize = 56; // Integer | 
try {
    ApiResponseApiPaginationArtist result = apiInstance.getByContentProviderId(referenceId, contentProviderId, pageNumber, pageSize);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling ArtistServicesApi#getByContentProviderId");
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

[**ApiResponseApiPaginationArtist**](ApiResponseApiPaginationArtist.md)

### Authorization

[bearerToken](../README.md#bearerToken)

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a name="getByGenreId"></a>
# **getByGenreId**
> ApiResponseApiPaginationArtist getByGenreId(referenceId, genreId, pageNumber, pageSize)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiClient;
//import com.unified.api_client.invoker.ApiException;
//import com.unified.api_client.invoker.Configuration;
//import com.unified.api_client.invoker.auth.*;
//import com.unified.music.api_client.ArtistServicesApi;

ApiClient defaultClient = Configuration.getDefaultApiClient();

// Configure API key authorization: bearerToken
ApiKeyAuth bearerToken = (ApiKeyAuth) defaultClient.getAuthentication("bearerToken");
bearerToken.setApiKey("YOUR API KEY");
// Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
//bearerToken.setApiKeyPrefix("Token");

ArtistServicesApi apiInstance = new ArtistServicesApi();
String referenceId = "referenceId_example"; // String | 
Long genreId = 789L; // Long | 
Integer pageNumber = 56; // Integer | 
Integer pageSize = 56; // Integer | 
try {
    ApiResponseApiPaginationArtist result = apiInstance.getByGenreId(referenceId, genreId, pageNumber, pageSize);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling ArtistServicesApi#getByGenreId");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **genreId** | **Long**|  |
 **pageNumber** | **Integer**|  | [optional]
 **pageSize** | **Integer**|  | [optional]

### Return type

[**ApiResponseApiPaginationArtist**](ApiResponseApiPaginationArtist.md)

### Authorization

[bearerToken](../README.md#bearerToken)

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a name="getById"></a>
# **getById**
> ApiResponseArtist getById(referenceId, id)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiClient;
//import com.unified.api_client.invoker.ApiException;
//import com.unified.api_client.invoker.Configuration;
//import com.unified.api_client.invoker.auth.*;
//import com.unified.music.api_client.ArtistServicesApi;

ApiClient defaultClient = Configuration.getDefaultApiClient();

// Configure API key authorization: bearerToken
ApiKeyAuth bearerToken = (ApiKeyAuth) defaultClient.getAuthentication("bearerToken");
bearerToken.setApiKey("YOUR API KEY");
// Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
//bearerToken.setApiKeyPrefix("Token");

ArtistServicesApi apiInstance = new ArtistServicesApi();
String referenceId = "referenceId_example"; // String | 
Long id = 789L; // Long | 
try {
    ApiResponseArtist result = apiInstance.getById(referenceId, id);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling ArtistServicesApi#getById");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **id** | **Long**|  |

### Return type

[**ApiResponseArtist**](ApiResponseArtist.md)

### Authorization

[bearerToken](../README.md#bearerToken)

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a name="getByName"></a>
# **getByName**
> ApiResponseApiPaginationArtist getByName(referenceId, artistName, pageNumber, pageSize)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiClient;
//import com.unified.api_client.invoker.ApiException;
//import com.unified.api_client.invoker.Configuration;
//import com.unified.api_client.invoker.auth.*;
//import com.unified.music.api_client.ArtistServicesApi;

ApiClient defaultClient = Configuration.getDefaultApiClient();

// Configure API key authorization: bearerToken
ApiKeyAuth bearerToken = (ApiKeyAuth) defaultClient.getAuthentication("bearerToken");
bearerToken.setApiKey("YOUR API KEY");
// Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
//bearerToken.setApiKeyPrefix("Token");

ArtistServicesApi apiInstance = new ArtistServicesApi();
String referenceId = "referenceId_example"; // String | 
String artistName = "artistName_example"; // String | 
Integer pageNumber = 56; // Integer | 
Integer pageSize = 56; // Integer | 
try {
    ApiResponseApiPaginationArtist result = apiInstance.getByName(referenceId, artistName, pageNumber, pageSize);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling ArtistServicesApi#getByName");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **artistName** | **String**|  |
 **pageNumber** | **Integer**|  | [optional]
 **pageSize** | **Integer**|  | [optional]

### Return type

[**ApiResponseApiPaginationArtist**](ApiResponseApiPaginationArtist.md)

### Authorization

[bearerToken](../README.md#bearerToken)

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a name="getByNameAndCpId"></a>
# **getByNameAndCpId**
> ApiResponseArtist getByNameAndCpId(referenceId, artistName, contentProviderId)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiClient;
//import com.unified.api_client.invoker.ApiException;
//import com.unified.api_client.invoker.Configuration;
//import com.unified.api_client.invoker.auth.*;
//import com.unified.music.api_client.ArtistServicesApi;

ApiClient defaultClient = Configuration.getDefaultApiClient();

// Configure API key authorization: bearerToken
ApiKeyAuth bearerToken = (ApiKeyAuth) defaultClient.getAuthentication("bearerToken");
bearerToken.setApiKey("YOUR API KEY");
// Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
//bearerToken.setApiKeyPrefix("Token");

ArtistServicesApi apiInstance = new ArtistServicesApi();
String referenceId = "referenceId_example"; // String | 
String artistName = "artistName_example"; // String | 
Long contentProviderId = 789L; // Long | 
try {
    ApiResponseArtist result = apiInstance.getByNameAndCpId(referenceId, artistName, contentProviderId);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling ArtistServicesApi#getByNameAndCpId");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **artistName** | **String**|  |
 **contentProviderId** | **Long**|  |

### Return type

[**ApiResponseArtist**](ApiResponseArtist.md)

### Authorization

[bearerToken](../README.md#bearerToken)

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a name="getByTagId"></a>
# **getByTagId**
> ApiResponseApiPaginationArtist getByTagId(referenceId, tagId, pageNumber, pageSize)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiClient;
//import com.unified.api_client.invoker.ApiException;
//import com.unified.api_client.invoker.Configuration;
//import com.unified.api_client.invoker.auth.*;
//import com.unified.music.api_client.ArtistServicesApi;

ApiClient defaultClient = Configuration.getDefaultApiClient();

// Configure API key authorization: bearerToken
ApiKeyAuth bearerToken = (ApiKeyAuth) defaultClient.getAuthentication("bearerToken");
bearerToken.setApiKey("YOUR API KEY");
// Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
//bearerToken.setApiKeyPrefix("Token");

ArtistServicesApi apiInstance = new ArtistServicesApi();
String referenceId = "referenceId_example"; // String | 
Long tagId = 789L; // Long | 
Integer pageNumber = 56; // Integer | 
Integer pageSize = 56; // Integer | 
try {
    ApiResponseApiPaginationArtist result = apiInstance.getByTagId(referenceId, tagId, pageNumber, pageSize);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling ArtistServicesApi#getByTagId");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **tagId** | **Long**|  |
 **pageNumber** | **Integer**|  | [optional]
 **pageSize** | **Integer**|  | [optional]

### Return type

[**ApiResponseApiPaginationArtist**](ApiResponseApiPaginationArtist.md)

### Authorization

[bearerToken](../README.md#bearerToken)

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a name="getFiltered"></a>
# **getFiltered**
> ApiResponseApiPaginationArtist getFiltered(referenceId, pageNumber, pageSize, approvalStatus, keyword, orderedOnly, orderByDisplayPosition, realTimeSearch, publishedOnly)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiClient;
//import com.unified.api_client.invoker.ApiException;
//import com.unified.api_client.invoker.Configuration;
//import com.unified.api_client.invoker.auth.*;
//import com.unified.music.api_client.ArtistServicesApi;

ApiClient defaultClient = Configuration.getDefaultApiClient();

// Configure API key authorization: bearerToken
ApiKeyAuth bearerToken = (ApiKeyAuth) defaultClient.getAuthentication("bearerToken");
bearerToken.setApiKey("YOUR API KEY");
// Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
//bearerToken.setApiKeyPrefix("Token");

ArtistServicesApi apiInstance = new ArtistServicesApi();
String referenceId = "referenceId_example"; // String | 
Integer pageNumber = 56; // Integer | 
Integer pageSize = 56; // Integer | 
String approvalStatus = "approvalStatus_example"; // String | 
String keyword = "keyword_example"; // String | filter by id / name / translation name
Boolean orderedOnly = true; // Boolean | 
Boolean orderByDisplayPosition = true; // Boolean | 
Boolean realTimeSearch = false; // Boolean | if true will search latest data, and will response slower.
Boolean publishedOnly = true; // Boolean | if the result shall only show published content.
try {
    ApiResponseApiPaginationArtist result = apiInstance.getFiltered(referenceId, pageNumber, pageSize, approvalStatus, keyword, orderedOnly, orderByDisplayPosition, realTimeSearch, publishedOnly);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling ArtistServicesApi#getFiltered");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **pageNumber** | **Integer**|  | [optional]
 **pageSize** | **Integer**|  | [optional]
 **approvalStatus** | **String**|  | [optional]
 **keyword** | **String**| filter by id / name / translation name | [optional]
 **orderedOnly** | **Boolean**|  | [optional]
 **orderByDisplayPosition** | **Boolean**|  | [optional]
 **realTimeSearch** | **Boolean**| if true will search latest data, and will response slower. | [optional] [default to false]
 **publishedOnly** | **Boolean**| if the result shall only show published content. | [optional] [default to true]

### Return type

[**ApiResponseApiPaginationArtist**](ApiResponseApiPaginationArtist.md)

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
//import com.unified.music.api_client.ArtistServicesApi;

ApiClient defaultClient = Configuration.getDefaultApiClient();

// Configure API key authorization: bearerToken
ApiKeyAuth bearerToken = (ApiKeyAuth) defaultClient.getAuthentication("bearerToken");
bearerToken.setApiKey("YOUR API KEY");
// Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
//bearerToken.setApiKeyPrefix("Token");

ArtistServicesApi apiInstance = new ArtistServicesApi();
String referenceId = "referenceId_example"; // String | 
Long id = 789L; // Long | 
Long pictureId = 789L; // Long | 
try {
    ApiResponseApiRawFileHolder result = apiInstance.getPictureById(referenceId, id, pictureId);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling ArtistServicesApi#getPictureById");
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
//import com.unified.music.api_client.ArtistServicesApi;

ApiClient defaultClient = Configuration.getDefaultApiClient();

// Configure API key authorization: bearerToken
ApiKeyAuth bearerToken = (ApiKeyAuth) defaultClient.getAuthentication("bearerToken");
bearerToken.setApiKey("YOUR API KEY");
// Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
//bearerToken.setApiKeyPrefix("Token");

ArtistServicesApi apiInstance = new ArtistServicesApi();
String referenceId = "referenceId_example"; // String | 
Long id = 789L; // Long | 
try {
    ApiResponseApiRawFileHolder result = apiInstance.getPromptFileById(referenceId, id);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling ArtistServicesApi#getPromptFileById");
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
//import com.unified.music.api_client.ArtistServicesApi;

ApiClient defaultClient = Configuration.getDefaultApiClient();

// Configure API key authorization: bearerToken
ApiKeyAuth bearerToken = (ApiKeyAuth) defaultClient.getAuthentication("bearerToken");
bearerToken.setApiKey("YOUR API KEY");
// Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
//bearerToken.setApiKeyPrefix("Token");

ArtistServicesApi apiInstance = new ArtistServicesApi();
String referenceId = "referenceId_example"; // String | 
Long languageId = 789L; // Long | 
String tempFileId = "tempFileId_example"; // String | 
try {
    ApiResponseApiRawFileHolder result = apiInstance.getTempPrompt(referenceId, languageId, tempFileId);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling ArtistServicesApi#getTempPrompt");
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
//import com.unified.music.api_client.ArtistServicesApi;

ApiClient defaultClient = Configuration.getDefaultApiClient();

// Configure API key authorization: bearerToken
ApiKeyAuth bearerToken = (ApiKeyAuth) defaultClient.getAuthentication("bearerToken");
bearerToken.setApiKey("YOUR API KEY");
// Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
//bearerToken.setApiKeyPrefix("Token");

ArtistServicesApi apiInstance = new ArtistServicesApi();
String referenceId = "referenceId_example"; // String | 
Long id = 789L; // Long | 
Long translationId = 789L; // Long | 
try {
    ApiResponseApiRawFileHolder result = apiInstance.getTranslationPromptFile(referenceId, id, translationId);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling ArtistServicesApi#getTranslationPromptFile");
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
> ApiResponseLong insert(referenceId, name, description, recommended, genreIds, tagNames, translationNames, promptTempFileIds, approvedBy, lastModifiedBy, createdBy, contentProviderId, submittedBy)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiClient;
//import com.unified.api_client.invoker.ApiException;
//import com.unified.api_client.invoker.Configuration;
//import com.unified.api_client.invoker.auth.*;
//import com.unified.music.api_client.ArtistServicesApi;

ApiClient defaultClient = Configuration.getDefaultApiClient();

// Configure API key authorization: bearerToken
ApiKeyAuth bearerToken = (ApiKeyAuth) defaultClient.getAuthentication("bearerToken");
bearerToken.setApiKey("YOUR API KEY");
// Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
//bearerToken.setApiKeyPrefix("Token");

ArtistServicesApi apiInstance = new ArtistServicesApi();
String referenceId = "referenceId_example"; // String | 
String name = "name_example"; // String | 
String description = "description_example"; // String | 
Boolean recommended = true; // Boolean | 
String genreIds = "genreIds_example"; // String | 
String tagNames = "tagNames_example"; // String | 
String translationNames = "translationNames_example"; // String | 
String promptTempFileIds = "promptTempFileIds_example"; // String | 
String approvedBy = "approvedBy_example"; // String | 
String lastModifiedBy = "lastModifiedBy_example"; // String | 
String createdBy = "createdBy_example"; // String | 
Long contentProviderId = 789L; // Long | 
String submittedBy = "submittedBy_example"; // String | 
try {
    ApiResponseLong result = apiInstance.insert(referenceId, name, description, recommended, genreIds, tagNames, translationNames, promptTempFileIds, approvedBy, lastModifiedBy, createdBy, contentProviderId, submittedBy);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling ArtistServicesApi#insert");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **name** | **String**|  | [optional]
 **description** | **String**|  | [optional]
 **recommended** | **Boolean**|  | [optional]
 **genreIds** | **String**|  | [optional]
 **tagNames** | **String**|  | [optional]
 **translationNames** | **String**|  | [optional]
 **promptTempFileIds** | **String**|  | [optional]
 **approvedBy** | **String**|  | [optional]
 **lastModifiedBy** | **String**|  | [optional]
 **createdBy** | **String**|  | [optional]
 **contentProviderId** | **Long**|  | [optional]
 **submittedBy** | **String**|  | [optional]

### Return type

[**ApiResponseLong**](ApiResponseLong.md)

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
//import com.unified.music.api_client.ArtistServicesApi;

ApiClient defaultClient = Configuration.getDefaultApiClient();

// Configure API key authorization: bearerToken
ApiKeyAuth bearerToken = (ApiKeyAuth) defaultClient.getAuthentication("bearerToken");
bearerToken.setApiKey("YOUR API KEY");
// Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
//bearerToken.setApiKeyPrefix("Token");

ArtistServicesApi apiInstance = new ArtistServicesApi();
String referenceId = "referenceId_example"; // String | 
Long id = 789L; // Long | 
String pictureType = "pictureType_example"; // String | 
File pictureFile = new File("/path/to/file.txt"); // File | 
Boolean reset = true; // Boolean | 
try {
    ApiResponseBoolean result = apiInstance.insertPicture(referenceId, id, pictureType, pictureFile, reset);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling ArtistServicesApi#insertPicture");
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
//import com.unified.music.api_client.ArtistServicesApi;

ApiClient defaultClient = Configuration.getDefaultApiClient();

// Configure API key authorization: bearerToken
ApiKeyAuth bearerToken = (ApiKeyAuth) defaultClient.getAuthentication("bearerToken");
bearerToken.setApiKey("YOUR API KEY");
// Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
//bearerToken.setApiKeyPrefix("Token");

ArtistServicesApi apiInstance = new ArtistServicesApi();
String referenceId = "referenceId_example"; // String | 
Long languageId = 789L; // Long | 
File promptFile = new File("/path/to/file.txt"); // File | 
try {
    ApiResponseApiTempFileHolder result = apiInstance.insertTempPrompt(referenceId, languageId, promptFile);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling ArtistServicesApi#insertTempPrompt");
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
//import com.unified.music.api_client.ArtistServicesApi;

ApiClient defaultClient = Configuration.getDefaultApiClient();

// Configure API key authorization: bearerToken
ApiKeyAuth bearerToken = (ApiKeyAuth) defaultClient.getAuthentication("bearerToken");
bearerToken.setApiKey("YOUR API KEY");
// Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
//bearerToken.setApiKeyPrefix("Token");

ArtistServicesApi apiInstance = new ArtistServicesApi();
String referenceId = "referenceId_example"; // String | 
Long id = 789L; // Long | 
String name = "name_example"; // String | 
Long languageId = 789L; // Long | 
File promptFile = new File("/path/to/file.txt"); // File | 
try {
    ApiResponseBoolean result = apiInstance.insertTranslation(referenceId, id, name, languageId, promptFile);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling ArtistServicesApi#insertTranslation");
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
//import com.unified.music.api_client.ArtistServicesApi;

ApiClient defaultClient = Configuration.getDefaultApiClient();

// Configure API key authorization: bearerToken
ApiKeyAuth bearerToken = (ApiKeyAuth) defaultClient.getAuthentication("bearerToken");
bearerToken.setApiKey("YOUR API KEY");
// Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
//bearerToken.setApiKeyPrefix("Token");

ArtistServicesApi apiInstance = new ArtistServicesApi();
String referenceId = "referenceId_example"; // String | 
Long id = 789L; // Long | 
String reviewedBy = "reviewedBy_example"; // String | 
String comment = "comment_example"; // String | 
try {
    ApiResponseBoolean result = apiInstance.reject(referenceId, id, reviewedBy, comment);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling ArtistServicesApi#reject");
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
> ApiResponseBoolean reorderAll(referenceId, languageId, body)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiClient;
//import com.unified.api_client.invoker.ApiException;
//import com.unified.api_client.invoker.Configuration;
//import com.unified.api_client.invoker.auth.*;
//import com.unified.music.api_client.ArtistServicesApi;

ApiClient defaultClient = Configuration.getDefaultApiClient();

// Configure API key authorization: bearerToken
ApiKeyAuth bearerToken = (ApiKeyAuth) defaultClient.getAuthentication("bearerToken");
bearerToken.setApiKey("YOUR API KEY");
// Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
//bearerToken.setApiKeyPrefix("Token");

ArtistServicesApi apiInstance = new ArtistServicesApi();
String referenceId = "referenceId_example"; // String | 
Long languageId = 789L; // Long | Language ID of language re-order artist
List<Artist> body = Arrays.asList(new Artist()); // List<Artist> | 
try {
    ApiResponseBoolean result = apiInstance.reorderAll(referenceId, languageId, body);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling ArtistServicesApi#reorderAll");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **languageId** | **Long**| Language ID of language re-order artist | [optional]
 **body** | [**List&lt;Artist&gt;**](Artist.md)|  | [optional]

### Return type

[**ApiResponseBoolean**](ApiResponseBoolean.md)

### Authorization

[bearerToken](../README.md#bearerToken)

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json

<a name="update"></a>
# **update**
> ApiResponseBoolean update(referenceId, id, name, description, recommended, genreIds, tagNames, translationNames, promptTempFileIds, approvedBy, lastModifiedBy, createdBy, show)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiClient;
//import com.unified.api_client.invoker.ApiException;
//import com.unified.api_client.invoker.Configuration;
//import com.unified.api_client.invoker.auth.*;
//import com.unified.music.api_client.ArtistServicesApi;

ApiClient defaultClient = Configuration.getDefaultApiClient();

// Configure API key authorization: bearerToken
ApiKeyAuth bearerToken = (ApiKeyAuth) defaultClient.getAuthentication("bearerToken");
bearerToken.setApiKey("YOUR API KEY");
// Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
//bearerToken.setApiKeyPrefix("Token");

ArtistServicesApi apiInstance = new ArtistServicesApi();
String referenceId = "referenceId_example"; // String | 
Long id = 789L; // Long | 
String name = "name_example"; // String | 
String description = "description_example"; // String | 
Boolean recommended = true; // Boolean | 
String genreIds = "genreIds_example"; // String | 
String tagNames = "tagNames_example"; // String | 
String translationNames = "translationNames_example"; // String | 
String promptTempFileIds = "promptTempFileIds_example"; // String | 
String approvedBy = "approvedBy_example"; // String | 
String lastModifiedBy = "lastModifiedBy_example"; // String | 
String createdBy = "createdBy_example"; // String | 
Boolean show = true; // Boolean | 
try {
    ApiResponseBoolean result = apiInstance.update(referenceId, id, name, description, recommended, genreIds, tagNames, translationNames, promptTempFileIds, approvedBy, lastModifiedBy, createdBy, show);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling ArtistServicesApi#update");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **id** | **Long**|  |
 **name** | **String**|  | [optional]
 **description** | **String**|  | [optional]
 **recommended** | **Boolean**|  | [optional]
 **genreIds** | **String**|  | [optional]
 **tagNames** | **String**|  | [optional]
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
//import com.unified.music.api_client.ArtistServicesApi;

ApiClient defaultClient = Configuration.getDefaultApiClient();

// Configure API key authorization: bearerToken
ApiKeyAuth bearerToken = (ApiKeyAuth) defaultClient.getAuthentication("bearerToken");
bearerToken.setApiKey("YOUR API KEY");
// Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
//bearerToken.setApiKeyPrefix("Token");

ArtistServicesApi apiInstance = new ArtistServicesApi();
String referenceId = "referenceId_example"; // String | 
Long id = 789L; // Long | 
Long translationId = 789L; // Long | 
String name = "name_example"; // String | 
File promptFile = new File("/path/to/file.txt"); // File | 
try {
    ApiResponseBoolean result = apiInstance.updateTranslation(referenceId, id, translationId, name, promptFile);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling ArtistServicesApi#updateTranslation");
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
//import com.unified.music.api_client.ArtistServicesApi;

ApiClient defaultClient = Configuration.getDefaultApiClient();

// Configure API key authorization: bearerToken
ApiKeyAuth bearerToken = (ApiKeyAuth) defaultClient.getAuthentication("bearerToken");
bearerToken.setApiKey("YOUR API KEY");
// Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
//bearerToken.setApiKeyPrefix("Token");

ArtistServicesApi apiInstance = new ArtistServicesApi();
String referenceId = "referenceId_example"; // String | 
Long contentProviderId = 789L; // Long | 
try {
    ApiResponseBoolean result = apiInstance.validateContentProviderId(referenceId, contentProviderId);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling ArtistServicesApi#validateContentProviderId");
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

<a name="validateGenreIds"></a>
# **validateGenreIds**
> ApiResponseBoolean validateGenreIds(referenceId, genreIds)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiClient;
//import com.unified.api_client.invoker.ApiException;
//import com.unified.api_client.invoker.Configuration;
//import com.unified.api_client.invoker.auth.*;
//import com.unified.music.api_client.ArtistServicesApi;

ApiClient defaultClient = Configuration.getDefaultApiClient();

// Configure API key authorization: bearerToken
ApiKeyAuth bearerToken = (ApiKeyAuth) defaultClient.getAuthentication("bearerToken");
bearerToken.setApiKey("YOUR API KEY");
// Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
//bearerToken.setApiKeyPrefix("Token");

ArtistServicesApi apiInstance = new ArtistServicesApi();
String referenceId = "referenceId_example"; // String | 
String genreIds = "genreIds_example"; // String | 
try {
    ApiResponseBoolean result = apiInstance.validateGenreIds(referenceId, genreIds);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling ArtistServicesApi#validateGenreIds");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **genreIds** | **String**|  | [optional]

### Return type

[**ApiResponseBoolean**](ApiResponseBoolean.md)

### Authorization

[bearerToken](../README.md#bearerToken)

### HTTP request headers

 - **Content-Type**: application/x-www-form-urlencoded
 - **Accept**: application/json

<a name="validateInsertPicture"></a>
# **validateInsertPicture**
> ApiResponseBoolean validateInsertPicture(referenceId, id, pictureType, pictureFile, reset)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiClient;
//import com.unified.api_client.invoker.ApiException;
//import com.unified.api_client.invoker.Configuration;
//import com.unified.api_client.invoker.auth.*;
//import com.unified.music.api_client.ArtistServicesApi;

ApiClient defaultClient = Configuration.getDefaultApiClient();

// Configure API key authorization: bearerToken
ApiKeyAuth bearerToken = (ApiKeyAuth) defaultClient.getAuthentication("bearerToken");
bearerToken.setApiKey("YOUR API KEY");
// Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
//bearerToken.setApiKeyPrefix("Token");

ArtistServicesApi apiInstance = new ArtistServicesApi();
String referenceId = "referenceId_example"; // String | 
Long id = 789L; // Long | 
String pictureType = "pictureType_example"; // String | 
File pictureFile = new File("/path/to/file.txt"); // File | 
Boolean reset = true; // Boolean | 
try {
    ApiResponseBoolean result = apiInstance.validateInsertPicture(referenceId, id, pictureType, pictureFile, reset);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling ArtistServicesApi#validateInsertPicture");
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
//import com.unified.music.api_client.ArtistServicesApi;

ApiClient defaultClient = Configuration.getDefaultApiClient();

// Configure API key authorization: bearerToken
ApiKeyAuth bearerToken = (ApiKeyAuth) defaultClient.getAuthentication("bearerToken");
bearerToken.setApiKey("YOUR API KEY");
// Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
//bearerToken.setApiKeyPrefix("Token");

ArtistServicesApi apiInstance = new ArtistServicesApi();
String referenceId = "referenceId_example"; // String | 
Long languageId = 789L; // Long | 
File promptFile = new File("/path/to/file.txt"); // File | 
try {
    ApiResponseBoolean result = apiInstance.validateInsertTempPrompt(referenceId, languageId, promptFile);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling ArtistServicesApi#validateInsertTempPrompt");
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

<a name="validateName"></a>
# **validateName**
> ApiResponseBoolean validateName(referenceId, name, contentProviderId, excludeId)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiClient;
//import com.unified.api_client.invoker.ApiException;
//import com.unified.api_client.invoker.Configuration;
//import com.unified.api_client.invoker.auth.*;
//import com.unified.music.api_client.ArtistServicesApi;

ApiClient defaultClient = Configuration.getDefaultApiClient();

// Configure API key authorization: bearerToken
ApiKeyAuth bearerToken = (ApiKeyAuth) defaultClient.getAuthentication("bearerToken");
bearerToken.setApiKey("YOUR API KEY");
// Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
//bearerToken.setApiKeyPrefix("Token");

ArtistServicesApi apiInstance = new ArtistServicesApi();
String referenceId = "referenceId_example"; // String | 
String name = "name_example"; // String | 
Long contentProviderId = 789L; // Long | 
Long excludeId = 789L; // Long | 
try {
    ApiResponseBoolean result = apiInstance.validateName(referenceId, name, contentProviderId, excludeId);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling ArtistServicesApi#validateName");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **name** | **String**|  | [optional]
 **contentProviderId** | **Long**|  | [optional]
 **excludeId** | **Long**|  | [optional]

### Return type

[**ApiResponseBoolean**](ApiResponseBoolean.md)

### Authorization

[bearerToken](../README.md#bearerToken)

### HTTP request headers

 - **Content-Type**: application/x-www-form-urlencoded
 - **Accept**: application/json

<a name="validateTagNames"></a>
# **validateTagNames**
> ApiResponseBoolean validateTagNames(referenceId, tagNames)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiClient;
//import com.unified.api_client.invoker.ApiException;
//import com.unified.api_client.invoker.Configuration;
//import com.unified.api_client.invoker.auth.*;
//import com.unified.music.api_client.ArtistServicesApi;

ApiClient defaultClient = Configuration.getDefaultApiClient();

// Configure API key authorization: bearerToken
ApiKeyAuth bearerToken = (ApiKeyAuth) defaultClient.getAuthentication("bearerToken");
bearerToken.setApiKey("YOUR API KEY");
// Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
//bearerToken.setApiKeyPrefix("Token");

ArtistServicesApi apiInstance = new ArtistServicesApi();
String referenceId = "referenceId_example"; // String | 
String tagNames = "tagNames_example"; // String | 
try {
    ApiResponseBoolean result = apiInstance.validateTagNames(referenceId, tagNames);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling ArtistServicesApi#validateTagNames");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **tagNames** | **String**|  | [optional]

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
//import com.unified.music.api_client.ArtistServicesApi;

ApiClient defaultClient = Configuration.getDefaultApiClient();

// Configure API key authorization: bearerToken
ApiKeyAuth bearerToken = (ApiKeyAuth) defaultClient.getAuthentication("bearerToken");
bearerToken.setApiKey("YOUR API KEY");
// Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
//bearerToken.setApiKeyPrefix("Token");

ArtistServicesApi apiInstance = new ArtistServicesApi();
String referenceId = "referenceId_example"; // String | 
Long id = 789L; // Long | 
Long languageId = 789L; // Long | 
try {
    ApiResponseBoolean result = apiInstance.validateTranslationLanguageId(referenceId, id, languageId);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling ArtistServicesApi#validateTranslationLanguageId");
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
//import com.unified.music.api_client.ArtistServicesApi;

ApiClient defaultClient = Configuration.getDefaultApiClient();

// Configure API key authorization: bearerToken
ApiKeyAuth bearerToken = (ApiKeyAuth) defaultClient.getAuthentication("bearerToken");
bearerToken.setApiKey("YOUR API KEY");
// Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
//bearerToken.setApiKeyPrefix("Token");

ArtistServicesApi apiInstance = new ArtistServicesApi();
String referenceId = "referenceId_example"; // String | 
Long id = 789L; // Long | 
String name = "name_example"; // String | 
try {
    ApiResponseBoolean result = apiInstance.validateTranslationName(referenceId, id, name);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling ArtistServicesApi#validateTranslationName");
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
//import com.unified.music.api_client.ArtistServicesApi;

ApiClient defaultClient = Configuration.getDefaultApiClient();

// Configure API key authorization: bearerToken
ApiKeyAuth bearerToken = (ApiKeyAuth) defaultClient.getAuthentication("bearerToken");
bearerToken.setApiKey("YOUR API KEY");
// Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
//bearerToken.setApiKeyPrefix("Token");

ArtistServicesApi apiInstance = new ArtistServicesApi();
String referenceId = "referenceId_example"; // String | 
String translationNames = "translationNames_example"; // String | 
try {
    ApiResponseBoolean result = apiInstance.validateTranslationNames(referenceId, translationNames);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling ArtistServicesApi#validateTranslationNames");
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
//import com.unified.music.api_client.ArtistServicesApi;

ApiClient defaultClient = Configuration.getDefaultApiClient();

// Configure API key authorization: bearerToken
ApiKeyAuth bearerToken = (ApiKeyAuth) defaultClient.getAuthentication("bearerToken");
bearerToken.setApiKey("YOUR API KEY");
// Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
//bearerToken.setApiKeyPrefix("Token");

ArtistServicesApi apiInstance = new ArtistServicesApi();
String referenceId = "referenceId_example"; // String | 
Long id = 789L; // Long | 
File promptFile = new File("/path/to/file.txt"); // File | 
try {
    ApiResponseBoolean result = apiInstance.validateTranslationPromptFile(referenceId, id, promptFile);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling ArtistServicesApi#validateTranslationPromptFile");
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

