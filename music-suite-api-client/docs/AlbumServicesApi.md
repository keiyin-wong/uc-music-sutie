# AlbumServicesApi

All URIs are relative to *http://localhost/music-suite*

Method | HTTP request | Description
------------- | ------------- | -------------
[**deleteById**](AlbumServicesApi.md#deleteById) | **DELETE** /album/{id} | 
[**deletePictureById**](AlbumServicesApi.md#deletePictureById) | **DELETE** /album/{id}/picture/{pictureId} | 
[**deleteTempPrompt**](AlbumServicesApi.md#deleteTempPrompt) | **DELETE** /album/temp/prompt/{languageId}/{tempFileId} | 
[**deleteTranslationById**](AlbumServicesApi.md#deleteTranslationById) | **DELETE** /album/{id}/translation/{translationId} | 
[**getAlbumProfileForms**](AlbumServicesApi.md#getAlbumProfileForms) | **GET** /album/form-field | 
[**getAll**](AlbumServicesApi.md#getAll) | **GET** /album/all | 
[**getAllByExcludedIds**](AlbumServicesApi.md#getAllByExcludedIds) | **POST** /album/all-by-excluded-ids | 
[**getByArtistId**](AlbumServicesApi.md#getByArtistId) | **GET** /album/artist/{artistId} | 
[**getByGenreId**](AlbumServicesApi.md#getByGenreId) | **GET** /album/genre/{genreId} | 
[**getById**](AlbumServicesApi.md#getById) | **GET** /album/{id} | 
[**getByRecordLabelId**](AlbumServicesApi.md#getByRecordLabelId) | **GET** /album/record-label/{recordLabelId} | 
[**getByTagId**](AlbumServicesApi.md#getByTagId) | **GET** /album/tag/{tagId} | 
[**getFiltered**](AlbumServicesApi.md#getFiltered) | **GET** /album/filter | 
[**getPictureById**](AlbumServicesApi.md#getPictureById) | **GET** /album/{id}/picture/{pictureId} | 
[**getPromptFileById**](AlbumServicesApi.md#getPromptFileById) | **GET** /album/{id}/promptFile | 
[**getTempPrompt**](AlbumServicesApi.md#getTempPrompt) | **GET** /album/temp/prompt/{languageId}/{tempFileId} | 
[**getTranslationPromptFile**](AlbumServicesApi.md#getTranslationPromptFile) | **GET** /album/{id}/translation/{translationId}/promptFile | 
[**insert**](AlbumServicesApi.md#insert) | **POST** /album | 
[**insertPicture**](AlbumServicesApi.md#insertPicture) | **POST** /album/{id}/picture | 
[**insertTempPrompt**](AlbumServicesApi.md#insertTempPrompt) | **POST** /album/temp/prompt/{languageId} | 
[**insertTranslation**](AlbumServicesApi.md#insertTranslation) | **POST** /album/{id}/translation | 
[**reorderAll**](AlbumServicesApi.md#reorderAll) | **POST** /album/all/reorder | 
[**update**](AlbumServicesApi.md#update) | **PUT** /album/{id} | 
[**updateTranslation**](AlbumServicesApi.md#updateTranslation) | **PUT** /album/{id}/translation/{translationId} | 
[**validateArtistIds**](AlbumServicesApi.md#validateArtistIds) | **POST** /album/validate/artistIds | 
[**validateGenreIds**](AlbumServicesApi.md#validateGenreIds) | **POST** /album/validate/genreIds | 
[**validateInsertPicture**](AlbumServicesApi.md#validateInsertPicture) | **POST** /album/{id}/picture/validate | 
[**validateInsertTempPrompt**](AlbumServicesApi.md#validateInsertTempPrompt) | **POST** /album/temp/prompt/{languageId}/validate | 
[**validateName**](AlbumServicesApi.md#validateName) | **POST** /album/validate/name | 
[**validateRecordLabelId**](AlbumServicesApi.md#validateRecordLabelId) | **POST** /album/validate/recordLabelId | 
[**validateTagNames**](AlbumServicesApi.md#validateTagNames) | **POST** /album/validate/tagNames | 
[**validateTranslationLanguageId**](AlbumServicesApi.md#validateTranslationLanguageId) | **POST** /album/{id}/translation/validate/languageId | 
[**validateTranslationName**](AlbumServicesApi.md#validateTranslationName) | **POST** /album/{id}/translation/validate/name | 
[**validateTranslationNames**](AlbumServicesApi.md#validateTranslationNames) | **POST** /album/validate/translationNames | 
[**validateTranslationPromptFile**](AlbumServicesApi.md#validateTranslationPromptFile) | **POST** /album/{id}/translation/validate/promptFile | 
[**validateUpcCode**](AlbumServicesApi.md#validateUpcCode) | **POST** /album/validate/upcCode | 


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
//import com.unified.music.api_client.AlbumServicesApi;

ApiClient defaultClient = Configuration.getDefaultApiClient();

// Configure API key authorization: bearerToken
ApiKeyAuth bearerToken = (ApiKeyAuth) defaultClient.getAuthentication("bearerToken");
bearerToken.setApiKey("YOUR API KEY");
// Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
//bearerToken.setApiKeyPrefix("Token");

AlbumServicesApi apiInstance = new AlbumServicesApi();
String referenceId = "referenceId_example"; // String | 
Long id = 789L; // Long | 
try {
    ApiResponseBoolean result = apiInstance.deleteById(referenceId, id);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling AlbumServicesApi#deleteById");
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
//import com.unified.music.api_client.AlbumServicesApi;

ApiClient defaultClient = Configuration.getDefaultApiClient();

// Configure API key authorization: bearerToken
ApiKeyAuth bearerToken = (ApiKeyAuth) defaultClient.getAuthentication("bearerToken");
bearerToken.setApiKey("YOUR API KEY");
// Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
//bearerToken.setApiKeyPrefix("Token");

AlbumServicesApi apiInstance = new AlbumServicesApi();
String referenceId = "referenceId_example"; // String | 
Long id = 789L; // Long | 
Long pictureId = 789L; // Long | 
try {
    ApiResponseBoolean result = apiInstance.deletePictureById(referenceId, id, pictureId);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling AlbumServicesApi#deletePictureById");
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
//import com.unified.music.api_client.AlbumServicesApi;

ApiClient defaultClient = Configuration.getDefaultApiClient();

// Configure API key authorization: bearerToken
ApiKeyAuth bearerToken = (ApiKeyAuth) defaultClient.getAuthentication("bearerToken");
bearerToken.setApiKey("YOUR API KEY");
// Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
//bearerToken.setApiKeyPrefix("Token");

AlbumServicesApi apiInstance = new AlbumServicesApi();
String referenceId = "referenceId_example"; // String | 
Long languageId = 789L; // Long | 
String tempFileId = "tempFileId_example"; // String | 
try {
    ApiResponseBoolean result = apiInstance.deleteTempPrompt(referenceId, languageId, tempFileId);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling AlbumServicesApi#deleteTempPrompt");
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
//import com.unified.music.api_client.AlbumServicesApi;

ApiClient defaultClient = Configuration.getDefaultApiClient();

// Configure API key authorization: bearerToken
ApiKeyAuth bearerToken = (ApiKeyAuth) defaultClient.getAuthentication("bearerToken");
bearerToken.setApiKey("YOUR API KEY");
// Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
//bearerToken.setApiKeyPrefix("Token");

AlbumServicesApi apiInstance = new AlbumServicesApi();
String referenceId = "referenceId_example"; // String | 
Long id = 789L; // Long | 
Long translationId = 789L; // Long | 
try {
    ApiResponseBoolean result = apiInstance.deleteTranslationById(referenceId, id, translationId);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling AlbumServicesApi#deleteTranslationById");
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

<a name="getAlbumProfileForms"></a>
# **getAlbumProfileForms**
> Map&lt;String, Object&gt; getAlbumProfileForms()



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiClient;
//import com.unified.api_client.invoker.ApiException;
//import com.unified.api_client.invoker.Configuration;
//import com.unified.api_client.invoker.auth.*;
//import com.unified.music.api_client.AlbumServicesApi;

ApiClient defaultClient = Configuration.getDefaultApiClient();

// Configure API key authorization: bearerToken
ApiKeyAuth bearerToken = (ApiKeyAuth) defaultClient.getAuthentication("bearerToken");
bearerToken.setApiKey("YOUR API KEY");
// Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
//bearerToken.setApiKeyPrefix("Token");

AlbumServicesApi apiInstance = new AlbumServicesApi();
try {
    Map<String, Object> result = apiInstance.getAlbumProfileForms();
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling AlbumServicesApi#getAlbumProfileForms");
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

<a name="getAll"></a>
# **getAll**
> ApiResponseApiPaginationAlbum getAll(referenceId, languageId, filterByDisplayPosition, displayPositionIsNotNull, keyword, publishedContentOnly, albumIdsToExclude, pageNumber, pageSize)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiClient;
//import com.unified.api_client.invoker.ApiException;
//import com.unified.api_client.invoker.Configuration;
//import com.unified.api_client.invoker.auth.*;
//import com.unified.music.api_client.AlbumServicesApi;

ApiClient defaultClient = Configuration.getDefaultApiClient();

// Configure API key authorization: bearerToken
ApiKeyAuth bearerToken = (ApiKeyAuth) defaultClient.getAuthentication("bearerToken");
bearerToken.setApiKey("YOUR API KEY");
// Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
//bearerToken.setApiKeyPrefix("Token");

AlbumServicesApi apiInstance = new AlbumServicesApi();
String referenceId = "referenceId_example"; // String | 
Long languageId = 789L; // Long | language ID of language to filter the artist
Boolean filterByDisplayPosition = false; // Boolean | If the result wants the Album without considering the values of 'display_order', then set to 'false'
Boolean displayPositionIsNotNull = false; // Boolean | If the result only wants translated albums with a value in its display position
String keyword = "keyword_example"; // String | 
Boolean publishedContentOnly = false; // Boolean | if true will only show published content.
List<Long> albumIdsToExclude = Arrays.asList(56L); // List<Long> | 
Integer pageNumber = 56; // Integer | 
Integer pageSize = 56; // Integer | 
try {
    ApiResponseApiPaginationAlbum result = apiInstance.getAll(referenceId, languageId, filterByDisplayPosition, displayPositionIsNotNull, keyword, publishedContentOnly, albumIdsToExclude, pageNumber, pageSize);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling AlbumServicesApi#getAll");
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
 **publishedContentOnly** | **Boolean**| if true will only show published content. | [optional] [default to false]
 **albumIdsToExclude** | [**List&lt;Long&gt;**](Long.md)|  | [optional]
 **pageNumber** | **Integer**|  | [optional]
 **pageSize** | **Integer**|  | [optional]

### Return type

[**ApiResponseApiPaginationAlbum**](ApiResponseApiPaginationAlbum.md)

### Authorization

[bearerToken](../README.md#bearerToken)

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a name="getAllByExcludedIds"></a>
# **getAllByExcludedIds**
> ApiResponseApiPaginationAlbum getAllByExcludedIds(referenceId, languageId, filterByDisplayPosition, displayPositionIsNotNull, keyword, publishedContentOnly, albumIdsToExclude, pageNumber, pageSize)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiClient;
//import com.unified.api_client.invoker.ApiException;
//import com.unified.api_client.invoker.Configuration;
//import com.unified.api_client.invoker.auth.*;
//import com.unified.music.api_client.AlbumServicesApi;

ApiClient defaultClient = Configuration.getDefaultApiClient();

// Configure API key authorization: bearerToken
ApiKeyAuth bearerToken = (ApiKeyAuth) defaultClient.getAuthentication("bearerToken");
bearerToken.setApiKey("YOUR API KEY");
// Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
//bearerToken.setApiKeyPrefix("Token");

AlbumServicesApi apiInstance = new AlbumServicesApi();
String referenceId = "referenceId_example"; // String | 
Long languageId = 789L; // Long | language ID of language to filter the artist
Boolean filterByDisplayPosition = false; // Boolean | If the result wants the Album without considering the values of 'display_order', then set to 'false'
Boolean displayPositionIsNotNull = false; // Boolean | If the result only wants translated albums with a value in its display position
String keyword = "keyword_example"; // String | 
Boolean publishedContentOnly = false; // Boolean | if true will only show published content.
String albumIdsToExclude = "albumIdsToExclude_example"; // String | 
Integer pageNumber = 56; // Integer | 
Integer pageSize = 56; // Integer | 
try {
    ApiResponseApiPaginationAlbum result = apiInstance.getAllByExcludedIds(referenceId, languageId, filterByDisplayPosition, displayPositionIsNotNull, keyword, publishedContentOnly, albumIdsToExclude, pageNumber, pageSize);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling AlbumServicesApi#getAllByExcludedIds");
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
 **publishedContentOnly** | **Boolean**| if true will only show published content. | [optional] [default to false]
 **albumIdsToExclude** | **String**|  | [optional]
 **pageNumber** | **Integer**|  | [optional]
 **pageSize** | **Integer**|  | [optional]

### Return type

[**ApiResponseApiPaginationAlbum**](ApiResponseApiPaginationAlbum.md)

### Authorization

[bearerToken](../README.md#bearerToken)

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a name="getByArtistId"></a>
# **getByArtistId**
> ApiResponseApiPaginationAlbum getByArtistId(referenceId, artistId, publishedContentOnly, pageNumber, pageSize)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiClient;
//import com.unified.api_client.invoker.ApiException;
//import com.unified.api_client.invoker.Configuration;
//import com.unified.api_client.invoker.auth.*;
//import com.unified.music.api_client.AlbumServicesApi;

ApiClient defaultClient = Configuration.getDefaultApiClient();

// Configure API key authorization: bearerToken
ApiKeyAuth bearerToken = (ApiKeyAuth) defaultClient.getAuthentication("bearerToken");
bearerToken.setApiKey("YOUR API KEY");
// Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
//bearerToken.setApiKeyPrefix("Token");

AlbumServicesApi apiInstance = new AlbumServicesApi();
String referenceId = "referenceId_example"; // String | 
Long artistId = 789L; // Long | 
Boolean publishedContentOnly = true; // Boolean | if the result shall only show published album only.
Integer pageNumber = 56; // Integer | 
Integer pageSize = 56; // Integer | 
try {
    ApiResponseApiPaginationAlbum result = apiInstance.getByArtistId(referenceId, artistId, publishedContentOnly, pageNumber, pageSize);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling AlbumServicesApi#getByArtistId");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **artistId** | **Long**|  |
 **publishedContentOnly** | **Boolean**| if the result shall only show published album only. | [optional] [default to true]
 **pageNumber** | **Integer**|  | [optional]
 **pageSize** | **Integer**|  | [optional]

### Return type

[**ApiResponseApiPaginationAlbum**](ApiResponseApiPaginationAlbum.md)

### Authorization

[bearerToken](../README.md#bearerToken)

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a name="getByGenreId"></a>
# **getByGenreId**
> ApiResponseApiPaginationAlbum getByGenreId(referenceId, genreId, pageNumber, pageSize)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiClient;
//import com.unified.api_client.invoker.ApiException;
//import com.unified.api_client.invoker.Configuration;
//import com.unified.api_client.invoker.auth.*;
//import com.unified.music.api_client.AlbumServicesApi;

ApiClient defaultClient = Configuration.getDefaultApiClient();

// Configure API key authorization: bearerToken
ApiKeyAuth bearerToken = (ApiKeyAuth) defaultClient.getAuthentication("bearerToken");
bearerToken.setApiKey("YOUR API KEY");
// Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
//bearerToken.setApiKeyPrefix("Token");

AlbumServicesApi apiInstance = new AlbumServicesApi();
String referenceId = "referenceId_example"; // String | 
Long genreId = 789L; // Long | 
Integer pageNumber = 56; // Integer | 
Integer pageSize = 56; // Integer | 
try {
    ApiResponseApiPaginationAlbum result = apiInstance.getByGenreId(referenceId, genreId, pageNumber, pageSize);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling AlbumServicesApi#getByGenreId");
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

[**ApiResponseApiPaginationAlbum**](ApiResponseApiPaginationAlbum.md)

### Authorization

[bearerToken](../README.md#bearerToken)

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a name="getById"></a>
# **getById**
> ApiResponseAlbum getById(referenceId, id)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiClient;
//import com.unified.api_client.invoker.ApiException;
//import com.unified.api_client.invoker.Configuration;
//import com.unified.api_client.invoker.auth.*;
//import com.unified.music.api_client.AlbumServicesApi;

ApiClient defaultClient = Configuration.getDefaultApiClient();

// Configure API key authorization: bearerToken
ApiKeyAuth bearerToken = (ApiKeyAuth) defaultClient.getAuthentication("bearerToken");
bearerToken.setApiKey("YOUR API KEY");
// Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
//bearerToken.setApiKeyPrefix("Token");

AlbumServicesApi apiInstance = new AlbumServicesApi();
String referenceId = "referenceId_example"; // String | 
Long id = 789L; // Long | 
try {
    ApiResponseAlbum result = apiInstance.getById(referenceId, id);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling AlbumServicesApi#getById");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **id** | **Long**|  |

### Return type

[**ApiResponseAlbum**](ApiResponseAlbum.md)

### Authorization

[bearerToken](../README.md#bearerToken)

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a name="getByRecordLabelId"></a>
# **getByRecordLabelId**
> ApiResponseApiPaginationAlbum getByRecordLabelId(referenceId, recordLabelId, pageNumber, pageSize)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiClient;
//import com.unified.api_client.invoker.ApiException;
//import com.unified.api_client.invoker.Configuration;
//import com.unified.api_client.invoker.auth.*;
//import com.unified.music.api_client.AlbumServicesApi;

ApiClient defaultClient = Configuration.getDefaultApiClient();

// Configure API key authorization: bearerToken
ApiKeyAuth bearerToken = (ApiKeyAuth) defaultClient.getAuthentication("bearerToken");
bearerToken.setApiKey("YOUR API KEY");
// Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
//bearerToken.setApiKeyPrefix("Token");

AlbumServicesApi apiInstance = new AlbumServicesApi();
String referenceId = "referenceId_example"; // String | 
Long recordLabelId = 789L; // Long | 
Integer pageNumber = 56; // Integer | 
Integer pageSize = 56; // Integer | 
try {
    ApiResponseApiPaginationAlbum result = apiInstance.getByRecordLabelId(referenceId, recordLabelId, pageNumber, pageSize);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling AlbumServicesApi#getByRecordLabelId");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **recordLabelId** | **Long**|  |
 **pageNumber** | **Integer**|  | [optional]
 **pageSize** | **Integer**|  | [optional]

### Return type

[**ApiResponseApiPaginationAlbum**](ApiResponseApiPaginationAlbum.md)

### Authorization

[bearerToken](../README.md#bearerToken)

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a name="getByTagId"></a>
# **getByTagId**
> ApiResponseApiPaginationAlbum getByTagId(referenceId, tagId, pageNumber, pageSize)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiClient;
//import com.unified.api_client.invoker.ApiException;
//import com.unified.api_client.invoker.Configuration;
//import com.unified.api_client.invoker.auth.*;
//import com.unified.music.api_client.AlbumServicesApi;

ApiClient defaultClient = Configuration.getDefaultApiClient();

// Configure API key authorization: bearerToken
ApiKeyAuth bearerToken = (ApiKeyAuth) defaultClient.getAuthentication("bearerToken");
bearerToken.setApiKey("YOUR API KEY");
// Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
//bearerToken.setApiKeyPrefix("Token");

AlbumServicesApi apiInstance = new AlbumServicesApi();
String referenceId = "referenceId_example"; // String | 
Long tagId = 789L; // Long | 
Integer pageNumber = 56; // Integer | 
Integer pageSize = 56; // Integer | 
try {
    ApiResponseApiPaginationAlbum result = apiInstance.getByTagId(referenceId, tagId, pageNumber, pageSize);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling AlbumServicesApi#getByTagId");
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

[**ApiResponseApiPaginationAlbum**](ApiResponseApiPaginationAlbum.md)

### Authorization

[bearerToken](../README.md#bearerToken)

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a name="getFiltered"></a>
# **getFiltered**
> ApiResponseApiPaginationAlbum getFiltered(referenceId, pageNumber, pageSize, keyword, publishedContentOnly, orderedOnly, orderByDisplayPosition, realTimeSearch)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiClient;
//import com.unified.api_client.invoker.ApiException;
//import com.unified.api_client.invoker.Configuration;
//import com.unified.api_client.invoker.auth.*;
//import com.unified.music.api_client.AlbumServicesApi;

ApiClient defaultClient = Configuration.getDefaultApiClient();

// Configure API key authorization: bearerToken
ApiKeyAuth bearerToken = (ApiKeyAuth) defaultClient.getAuthentication("bearerToken");
bearerToken.setApiKey("YOUR API KEY");
// Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
//bearerToken.setApiKeyPrefix("Token");

AlbumServicesApi apiInstance = new AlbumServicesApi();
String referenceId = "referenceId_example"; // String | 
Integer pageNumber = 56; // Integer | 
Integer pageSize = 56; // Integer | 
String keyword = "keyword_example"; // String | filter by id, upcCode, name, translation_name, year_released
Boolean publishedContentOnly = false; // Boolean | if true will only show published content.
Boolean orderedOnly = true; // Boolean | 
Boolean orderByDisplayPosition = true; // Boolean | 
Boolean realTimeSearch = false; // Boolean | if true will search latest data, and will response slower.
try {
    ApiResponseApiPaginationAlbum result = apiInstance.getFiltered(referenceId, pageNumber, pageSize, keyword, publishedContentOnly, orderedOnly, orderByDisplayPosition, realTimeSearch);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling AlbumServicesApi#getFiltered");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **pageNumber** | **Integer**|  | [optional]
 **pageSize** | **Integer**|  | [optional]
 **keyword** | **String**| filter by id, upcCode, name, translation_name, year_released | [optional]
 **publishedContentOnly** | **Boolean**| if true will only show published content. | [optional] [default to false]
 **orderedOnly** | **Boolean**|  | [optional]
 **orderByDisplayPosition** | **Boolean**|  | [optional]
 **realTimeSearch** | **Boolean**| if true will search latest data, and will response slower. | [optional] [default to false]

### Return type

[**ApiResponseApiPaginationAlbum**](ApiResponseApiPaginationAlbum.md)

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
//import com.unified.music.api_client.AlbumServicesApi;

ApiClient defaultClient = Configuration.getDefaultApiClient();

// Configure API key authorization: bearerToken
ApiKeyAuth bearerToken = (ApiKeyAuth) defaultClient.getAuthentication("bearerToken");
bearerToken.setApiKey("YOUR API KEY");
// Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
//bearerToken.setApiKeyPrefix("Token");

AlbumServicesApi apiInstance = new AlbumServicesApi();
String referenceId = "referenceId_example"; // String | 
Long id = 789L; // Long | 
Long pictureId = 789L; // Long | 
try {
    ApiResponseApiRawFileHolder result = apiInstance.getPictureById(referenceId, id, pictureId);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling AlbumServicesApi#getPictureById");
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
//import com.unified.music.api_client.AlbumServicesApi;

ApiClient defaultClient = Configuration.getDefaultApiClient();

// Configure API key authorization: bearerToken
ApiKeyAuth bearerToken = (ApiKeyAuth) defaultClient.getAuthentication("bearerToken");
bearerToken.setApiKey("YOUR API KEY");
// Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
//bearerToken.setApiKeyPrefix("Token");

AlbumServicesApi apiInstance = new AlbumServicesApi();
String referenceId = "referenceId_example"; // String | 
Long id = 789L; // Long | 
try {
    ApiResponseApiRawFileHolder result = apiInstance.getPromptFileById(referenceId, id);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling AlbumServicesApi#getPromptFileById");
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
//import com.unified.music.api_client.AlbumServicesApi;

ApiClient defaultClient = Configuration.getDefaultApiClient();

// Configure API key authorization: bearerToken
ApiKeyAuth bearerToken = (ApiKeyAuth) defaultClient.getAuthentication("bearerToken");
bearerToken.setApiKey("YOUR API KEY");
// Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
//bearerToken.setApiKeyPrefix("Token");

AlbumServicesApi apiInstance = new AlbumServicesApi();
String referenceId = "referenceId_example"; // String | 
Long languageId = 789L; // Long | 
String tempFileId = "tempFileId_example"; // String | 
try {
    ApiResponseApiRawFileHolder result = apiInstance.getTempPrompt(referenceId, languageId, tempFileId);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling AlbumServicesApi#getTempPrompt");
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
//import com.unified.music.api_client.AlbumServicesApi;

ApiClient defaultClient = Configuration.getDefaultApiClient();

// Configure API key authorization: bearerToken
ApiKeyAuth bearerToken = (ApiKeyAuth) defaultClient.getAuthentication("bearerToken");
bearerToken.setApiKey("YOUR API KEY");
// Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
//bearerToken.setApiKeyPrefix("Token");

AlbumServicesApi apiInstance = new AlbumServicesApi();
String referenceId = "referenceId_example"; // String | 
Long id = 789L; // Long | 
Long translationId = 789L; // Long | 
try {
    ApiResponseApiRawFileHolder result = apiInstance.getTranslationPromptFile(referenceId, id, translationId);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling AlbumServicesApi#getTranslationPromptFile");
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
> ApiResponseLong insert(referenceId, name, description, upcCode, recommended, yearReleased, recordLabelId, genreIds, tagNames, artistIds, translationNames, promptTempFileIds, lastModifiedBy, createdBy, contentProviderId)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiClient;
//import com.unified.api_client.invoker.ApiException;
//import com.unified.api_client.invoker.Configuration;
//import com.unified.api_client.invoker.auth.*;
//import com.unified.music.api_client.AlbumServicesApi;

ApiClient defaultClient = Configuration.getDefaultApiClient();

// Configure API key authorization: bearerToken
ApiKeyAuth bearerToken = (ApiKeyAuth) defaultClient.getAuthentication("bearerToken");
bearerToken.setApiKey("YOUR API KEY");
// Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
//bearerToken.setApiKeyPrefix("Token");

AlbumServicesApi apiInstance = new AlbumServicesApi();
String referenceId = "referenceId_example"; // String | 
String name = "name_example"; // String | 
String description = "description_example"; // String | 
String upcCode = "upcCode_example"; // String | 
Boolean recommended = true; // Boolean | 
Integer yearReleased = 56; // Integer | 
Long recordLabelId = 789L; // Long | 
String genreIds = "genreIds_example"; // String | 
String tagNames = "tagNames_example"; // String | 
String artistIds = "artistIds_example"; // String | 
String translationNames = "translationNames_example"; // String | 
String promptTempFileIds = "promptTempFileIds_example"; // String | 
String lastModifiedBy = "lastModifiedBy_example"; // String | 
String createdBy = "createdBy_example"; // String | 
Integer contentProviderId = 56; // Integer | 
try {
    ApiResponseLong result = apiInstance.insert(referenceId, name, description, upcCode, recommended, yearReleased, recordLabelId, genreIds, tagNames, artistIds, translationNames, promptTempFileIds, lastModifiedBy, createdBy, contentProviderId);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling AlbumServicesApi#insert");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **name** | **String**|  | [optional]
 **description** | **String**|  | [optional]
 **upcCode** | **String**|  | [optional]
 **recommended** | **Boolean**|  | [optional]
 **yearReleased** | **Integer**|  | [optional]
 **recordLabelId** | **Long**|  | [optional]
 **genreIds** | **String**|  | [optional]
 **tagNames** | **String**|  | [optional]
 **artistIds** | **String**|  | [optional]
 **translationNames** | **String**|  | [optional]
 **promptTempFileIds** | **String**|  | [optional]
 **lastModifiedBy** | **String**|  | [optional]
 **createdBy** | **String**|  | [optional]
 **contentProviderId** | **Integer**|  | [optional]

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
//import com.unified.music.api_client.AlbumServicesApi;

ApiClient defaultClient = Configuration.getDefaultApiClient();

// Configure API key authorization: bearerToken
ApiKeyAuth bearerToken = (ApiKeyAuth) defaultClient.getAuthentication("bearerToken");
bearerToken.setApiKey("YOUR API KEY");
// Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
//bearerToken.setApiKeyPrefix("Token");

AlbumServicesApi apiInstance = new AlbumServicesApi();
String referenceId = "referenceId_example"; // String | 
Long id = 789L; // Long | 
String pictureType = "pictureType_example"; // String | 
File pictureFile = new File("/path/to/file.txt"); // File | 
Boolean reset = true; // Boolean | 
try {
    ApiResponseBoolean result = apiInstance.insertPicture(referenceId, id, pictureType, pictureFile, reset);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling AlbumServicesApi#insertPicture");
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
//import com.unified.music.api_client.AlbumServicesApi;

ApiClient defaultClient = Configuration.getDefaultApiClient();

// Configure API key authorization: bearerToken
ApiKeyAuth bearerToken = (ApiKeyAuth) defaultClient.getAuthentication("bearerToken");
bearerToken.setApiKey("YOUR API KEY");
// Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
//bearerToken.setApiKeyPrefix("Token");

AlbumServicesApi apiInstance = new AlbumServicesApi();
String referenceId = "referenceId_example"; // String | 
Long languageId = 789L; // Long | 
File promptFile = new File("/path/to/file.txt"); // File | 
try {
    ApiResponseApiTempFileHolder result = apiInstance.insertTempPrompt(referenceId, languageId, promptFile);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling AlbumServicesApi#insertTempPrompt");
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
//import com.unified.music.api_client.AlbumServicesApi;

ApiClient defaultClient = Configuration.getDefaultApiClient();

// Configure API key authorization: bearerToken
ApiKeyAuth bearerToken = (ApiKeyAuth) defaultClient.getAuthentication("bearerToken");
bearerToken.setApiKey("YOUR API KEY");
// Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
//bearerToken.setApiKeyPrefix("Token");

AlbumServicesApi apiInstance = new AlbumServicesApi();
String referenceId = "referenceId_example"; // String | 
Long id = 789L; // Long | 
String name = "name_example"; // String | 
Long languageId = 789L; // Long | 
File promptFile = new File("/path/to/file.txt"); // File | 
try {
    ApiResponseBoolean result = apiInstance.insertTranslation(referenceId, id, name, languageId, promptFile);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling AlbumServicesApi#insertTranslation");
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
//import com.unified.music.api_client.AlbumServicesApi;

ApiClient defaultClient = Configuration.getDefaultApiClient();

// Configure API key authorization: bearerToken
ApiKeyAuth bearerToken = (ApiKeyAuth) defaultClient.getAuthentication("bearerToken");
bearerToken.setApiKey("YOUR API KEY");
// Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
//bearerToken.setApiKeyPrefix("Token");

AlbumServicesApi apiInstance = new AlbumServicesApi();
String referenceId = "referenceId_example"; // String | 
Long languageId = 789L; // Long | Language ID of language re-order album
List<Album> body = Arrays.asList(new Album()); // List<Album> | 
try {
    ApiResponseBoolean result = apiInstance.reorderAll(referenceId, languageId, body);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling AlbumServicesApi#reorderAll");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **languageId** | **Long**| Language ID of language re-order album | [optional]
 **body** | [**List&lt;Album&gt;**](Album.md)|  | [optional]

### Return type

[**ApiResponseBoolean**](ApiResponseBoolean.md)

### Authorization

[bearerToken](../README.md#bearerToken)

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json

<a name="update"></a>
# **update**
> ApiResponseBoolean update(referenceId, id, name, description, upcCode, recommended, yearReleased, recordLabelId, genreIds, tagNames, artistIds, translationNames, promptTempFileIds, lastModifiedBy, createdBy, contentProviderId, show, displayPosition)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiClient;
//import com.unified.api_client.invoker.ApiException;
//import com.unified.api_client.invoker.Configuration;
//import com.unified.api_client.invoker.auth.*;
//import com.unified.music.api_client.AlbumServicesApi;

ApiClient defaultClient = Configuration.getDefaultApiClient();

// Configure API key authorization: bearerToken
ApiKeyAuth bearerToken = (ApiKeyAuth) defaultClient.getAuthentication("bearerToken");
bearerToken.setApiKey("YOUR API KEY");
// Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
//bearerToken.setApiKeyPrefix("Token");

AlbumServicesApi apiInstance = new AlbumServicesApi();
String referenceId = "referenceId_example"; // String | 
Long id = 789L; // Long | 
String name = "name_example"; // String | 
String description = "description_example"; // String | 
String upcCode = "upcCode_example"; // String | 
Boolean recommended = true; // Boolean | 
Integer yearReleased = 56; // Integer | 
Long recordLabelId = 789L; // Long | 
String genreIds = "genreIds_example"; // String | 
String tagNames = "tagNames_example"; // String | 
String artistIds = "artistIds_example"; // String | 
String translationNames = "translationNames_example"; // String | 
String promptTempFileIds = "promptTempFileIds_example"; // String | 
String lastModifiedBy = "lastModifiedBy_example"; // String | 
String createdBy = "createdBy_example"; // String | 
Integer contentProviderId = 56; // Integer | 
Boolean show = true; // Boolean | 
Integer displayPosition = 56; // Integer | Empty this field will set data to null
try {
    ApiResponseBoolean result = apiInstance.update(referenceId, id, name, description, upcCode, recommended, yearReleased, recordLabelId, genreIds, tagNames, artistIds, translationNames, promptTempFileIds, lastModifiedBy, createdBy, contentProviderId, show, displayPosition);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling AlbumServicesApi#update");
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
 **upcCode** | **String**|  | [optional]
 **recommended** | **Boolean**|  | [optional]
 **yearReleased** | **Integer**|  | [optional]
 **recordLabelId** | **Long**|  | [optional]
 **genreIds** | **String**|  | [optional]
 **tagNames** | **String**|  | [optional]
 **artistIds** | **String**|  | [optional]
 **translationNames** | **String**|  | [optional]
 **promptTempFileIds** | **String**|  | [optional]
 **lastModifiedBy** | **String**|  | [optional]
 **createdBy** | **String**|  | [optional]
 **contentProviderId** | **Integer**|  | [optional]
 **show** | **Boolean**|  | [optional]
 **displayPosition** | **Integer**| Empty this field will set data to null | [optional]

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
//import com.unified.music.api_client.AlbumServicesApi;

ApiClient defaultClient = Configuration.getDefaultApiClient();

// Configure API key authorization: bearerToken
ApiKeyAuth bearerToken = (ApiKeyAuth) defaultClient.getAuthentication("bearerToken");
bearerToken.setApiKey("YOUR API KEY");
// Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
//bearerToken.setApiKeyPrefix("Token");

AlbumServicesApi apiInstance = new AlbumServicesApi();
String referenceId = "referenceId_example"; // String | 
Long id = 789L; // Long | 
Long translationId = 789L; // Long | 
String name = "name_example"; // String | 
File promptFile = new File("/path/to/file.txt"); // File | 
try {
    ApiResponseBoolean result = apiInstance.updateTranslation(referenceId, id, translationId, name, promptFile);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling AlbumServicesApi#updateTranslation");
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

<a name="validateArtistIds"></a>
# **validateArtistIds**
> ApiResponseBoolean validateArtistIds(referenceId, artistIds)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiClient;
//import com.unified.api_client.invoker.ApiException;
//import com.unified.api_client.invoker.Configuration;
//import com.unified.api_client.invoker.auth.*;
//import com.unified.music.api_client.AlbumServicesApi;

ApiClient defaultClient = Configuration.getDefaultApiClient();

// Configure API key authorization: bearerToken
ApiKeyAuth bearerToken = (ApiKeyAuth) defaultClient.getAuthentication("bearerToken");
bearerToken.setApiKey("YOUR API KEY");
// Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
//bearerToken.setApiKeyPrefix("Token");

AlbumServicesApi apiInstance = new AlbumServicesApi();
String referenceId = "referenceId_example"; // String | 
String artistIds = "artistIds_example"; // String | 
try {
    ApiResponseBoolean result = apiInstance.validateArtistIds(referenceId, artistIds);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling AlbumServicesApi#validateArtistIds");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **artistIds** | **String**|  | [optional]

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
//import com.unified.music.api_client.AlbumServicesApi;

ApiClient defaultClient = Configuration.getDefaultApiClient();

// Configure API key authorization: bearerToken
ApiKeyAuth bearerToken = (ApiKeyAuth) defaultClient.getAuthentication("bearerToken");
bearerToken.setApiKey("YOUR API KEY");
// Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
//bearerToken.setApiKeyPrefix("Token");

AlbumServicesApi apiInstance = new AlbumServicesApi();
String referenceId = "referenceId_example"; // String | 
String genreIds = "genreIds_example"; // String | 
try {
    ApiResponseBoolean result = apiInstance.validateGenreIds(referenceId, genreIds);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling AlbumServicesApi#validateGenreIds");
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
//import com.unified.music.api_client.AlbumServicesApi;

ApiClient defaultClient = Configuration.getDefaultApiClient();

// Configure API key authorization: bearerToken
ApiKeyAuth bearerToken = (ApiKeyAuth) defaultClient.getAuthentication("bearerToken");
bearerToken.setApiKey("YOUR API KEY");
// Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
//bearerToken.setApiKeyPrefix("Token");

AlbumServicesApi apiInstance = new AlbumServicesApi();
String referenceId = "referenceId_example"; // String | 
Long id = 789L; // Long | 
String pictureType = "pictureType_example"; // String | 
File pictureFile = new File("/path/to/file.txt"); // File | 
Boolean reset = true; // Boolean | 
try {
    ApiResponseBoolean result = apiInstance.validateInsertPicture(referenceId, id, pictureType, pictureFile, reset);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling AlbumServicesApi#validateInsertPicture");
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
//import com.unified.music.api_client.AlbumServicesApi;

ApiClient defaultClient = Configuration.getDefaultApiClient();

// Configure API key authorization: bearerToken
ApiKeyAuth bearerToken = (ApiKeyAuth) defaultClient.getAuthentication("bearerToken");
bearerToken.setApiKey("YOUR API KEY");
// Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
//bearerToken.setApiKeyPrefix("Token");

AlbumServicesApi apiInstance = new AlbumServicesApi();
String referenceId = "referenceId_example"; // String | 
Long languageId = 789L; // Long | 
File promptFile = new File("/path/to/file.txt"); // File | 
try {
    ApiResponseBoolean result = apiInstance.validateInsertTempPrompt(referenceId, languageId, promptFile);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling AlbumServicesApi#validateInsertTempPrompt");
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
> ApiResponseBoolean validateName(referenceId, name, excludeId, artistIds)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiClient;
//import com.unified.api_client.invoker.ApiException;
//import com.unified.api_client.invoker.Configuration;
//import com.unified.api_client.invoker.auth.*;
//import com.unified.music.api_client.AlbumServicesApi;

ApiClient defaultClient = Configuration.getDefaultApiClient();

// Configure API key authorization: bearerToken
ApiKeyAuth bearerToken = (ApiKeyAuth) defaultClient.getAuthentication("bearerToken");
bearerToken.setApiKey("YOUR API KEY");
// Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
//bearerToken.setApiKeyPrefix("Token");

AlbumServicesApi apiInstance = new AlbumServicesApi();
String referenceId = "referenceId_example"; // String | 
String name = "name_example"; // String | 
Long excludeId = 789L; // Long | 
String artistIds = "artistIds_example"; // String | 
try {
    ApiResponseBoolean result = apiInstance.validateName(referenceId, name, excludeId, artistIds);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling AlbumServicesApi#validateName");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **name** | **String**|  | [optional]
 **excludeId** | **Long**|  | [optional]
 **artistIds** | **String**|  | [optional]

### Return type

[**ApiResponseBoolean**](ApiResponseBoolean.md)

### Authorization

[bearerToken](../README.md#bearerToken)

### HTTP request headers

 - **Content-Type**: application/x-www-form-urlencoded
 - **Accept**: application/json

<a name="validateRecordLabelId"></a>
# **validateRecordLabelId**
> ApiResponseBoolean validateRecordLabelId(referenceId, recordLabelId)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiClient;
//import com.unified.api_client.invoker.ApiException;
//import com.unified.api_client.invoker.Configuration;
//import com.unified.api_client.invoker.auth.*;
//import com.unified.music.api_client.AlbumServicesApi;

ApiClient defaultClient = Configuration.getDefaultApiClient();

// Configure API key authorization: bearerToken
ApiKeyAuth bearerToken = (ApiKeyAuth) defaultClient.getAuthentication("bearerToken");
bearerToken.setApiKey("YOUR API KEY");
// Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
//bearerToken.setApiKeyPrefix("Token");

AlbumServicesApi apiInstance = new AlbumServicesApi();
String referenceId = "referenceId_example"; // String | 
Long recordLabelId = 789L; // Long | 
try {
    ApiResponseBoolean result = apiInstance.validateRecordLabelId(referenceId, recordLabelId);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling AlbumServicesApi#validateRecordLabelId");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **recordLabelId** | **Long**|  | [optional]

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
//import com.unified.music.api_client.AlbumServicesApi;

ApiClient defaultClient = Configuration.getDefaultApiClient();

// Configure API key authorization: bearerToken
ApiKeyAuth bearerToken = (ApiKeyAuth) defaultClient.getAuthentication("bearerToken");
bearerToken.setApiKey("YOUR API KEY");
// Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
//bearerToken.setApiKeyPrefix("Token");

AlbumServicesApi apiInstance = new AlbumServicesApi();
String referenceId = "referenceId_example"; // String | 
String tagNames = "tagNames_example"; // String | 
try {
    ApiResponseBoolean result = apiInstance.validateTagNames(referenceId, tagNames);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling AlbumServicesApi#validateTagNames");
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
//import com.unified.music.api_client.AlbumServicesApi;

ApiClient defaultClient = Configuration.getDefaultApiClient();

// Configure API key authorization: bearerToken
ApiKeyAuth bearerToken = (ApiKeyAuth) defaultClient.getAuthentication("bearerToken");
bearerToken.setApiKey("YOUR API KEY");
// Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
//bearerToken.setApiKeyPrefix("Token");

AlbumServicesApi apiInstance = new AlbumServicesApi();
String referenceId = "referenceId_example"; // String | 
Long id = 789L; // Long | 
Long languageId = 789L; // Long | 
try {
    ApiResponseBoolean result = apiInstance.validateTranslationLanguageId(referenceId, id, languageId);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling AlbumServicesApi#validateTranslationLanguageId");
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
//import com.unified.music.api_client.AlbumServicesApi;

ApiClient defaultClient = Configuration.getDefaultApiClient();

// Configure API key authorization: bearerToken
ApiKeyAuth bearerToken = (ApiKeyAuth) defaultClient.getAuthentication("bearerToken");
bearerToken.setApiKey("YOUR API KEY");
// Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
//bearerToken.setApiKeyPrefix("Token");

AlbumServicesApi apiInstance = new AlbumServicesApi();
String referenceId = "referenceId_example"; // String | 
Long id = 789L; // Long | 
String name = "name_example"; // String | 
try {
    ApiResponseBoolean result = apiInstance.validateTranslationName(referenceId, id, name);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling AlbumServicesApi#validateTranslationName");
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
//import com.unified.music.api_client.AlbumServicesApi;

ApiClient defaultClient = Configuration.getDefaultApiClient();

// Configure API key authorization: bearerToken
ApiKeyAuth bearerToken = (ApiKeyAuth) defaultClient.getAuthentication("bearerToken");
bearerToken.setApiKey("YOUR API KEY");
// Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
//bearerToken.setApiKeyPrefix("Token");

AlbumServicesApi apiInstance = new AlbumServicesApi();
String referenceId = "referenceId_example"; // String | 
String translationNames = "translationNames_example"; // String | 
try {
    ApiResponseBoolean result = apiInstance.validateTranslationNames(referenceId, translationNames);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling AlbumServicesApi#validateTranslationNames");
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
//import com.unified.music.api_client.AlbumServicesApi;

ApiClient defaultClient = Configuration.getDefaultApiClient();

// Configure API key authorization: bearerToken
ApiKeyAuth bearerToken = (ApiKeyAuth) defaultClient.getAuthentication("bearerToken");
bearerToken.setApiKey("YOUR API KEY");
// Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
//bearerToken.setApiKeyPrefix("Token");

AlbumServicesApi apiInstance = new AlbumServicesApi();
String referenceId = "referenceId_example"; // String | 
Long id = 789L; // Long | 
File promptFile = new File("/path/to/file.txt"); // File | 
try {
    ApiResponseBoolean result = apiInstance.validateTranslationPromptFile(referenceId, id, promptFile);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling AlbumServicesApi#validateTranslationPromptFile");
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

<a name="validateUpcCode"></a>
# **validateUpcCode**
> ApiResponseBoolean validateUpcCode(referenceId, upcCode)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiClient;
//import com.unified.api_client.invoker.ApiException;
//import com.unified.api_client.invoker.Configuration;
//import com.unified.api_client.invoker.auth.*;
//import com.unified.music.api_client.AlbumServicesApi;

ApiClient defaultClient = Configuration.getDefaultApiClient();

// Configure API key authorization: bearerToken
ApiKeyAuth bearerToken = (ApiKeyAuth) defaultClient.getAuthentication("bearerToken");
bearerToken.setApiKey("YOUR API KEY");
// Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
//bearerToken.setApiKeyPrefix("Token");

AlbumServicesApi apiInstance = new AlbumServicesApi();
String referenceId = "referenceId_example"; // String | 
String upcCode = "upcCode_example"; // String | 
try {
    ApiResponseBoolean result = apiInstance.validateUpcCode(referenceId, upcCode);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling AlbumServicesApi#validateUpcCode");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **upcCode** | **String**|  | [optional]

### Return type

[**ApiResponseBoolean**](ApiResponseBoolean.md)

### Authorization

[bearerToken](../README.md#bearerToken)

### HTTP request headers

 - **Content-Type**: application/x-www-form-urlencoded
 - **Accept**: application/json

