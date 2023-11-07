# ContentServicesApi

All URIs are relative to *http://localhost/music-suite*

Method | HTTP request | Description
------------- | ------------- | -------------
[**approve**](ContentServicesApi.md#approve) | **PUT** /content/{id}/approve | 
[**approvedAfterEdited**](ContentServicesApi.md#approvedAfterEdited) | **PUT** /content/{id}/approvedAfterEdited/{target_version} | 
[**approvedAndEdited**](ContentServicesApi.md#approvedAndEdited) | **PUT** /content/{id}/approvedAndEdited | 
[**archive**](ContentServicesApi.md#archive) | **PUT** /content/{id}/archive | 
[**countContent**](ContentServicesApi.md#countContent) | **GET** /content/{id}/countContent | 
[**countDistinctApprovalStatus**](ContentServicesApi.md#countDistinctApprovalStatus) | **GET** /content/count/distinct/approvalStatus | 
[**deleteById**](ContentServicesApi.md#deleteById) | **DELETE** /content/{id} | 
[**deletePlaybackById**](ContentServicesApi.md#deletePlaybackById) | **DELETE** /content/{id}/playback/{playbackId} | 
[**deletePreviewById**](ContentServicesApi.md#deletePreviewById) | **DELETE** /content/{id}/preview/{previewId} | 
[**deleteService**](ContentServicesApi.md#deleteService) | **DELETE** /content/{id}/service/{serviceCode} | 
[**deleteStreamById**](ContentServicesApi.md#deleteStreamById) | **DELETE** /content/{id}/stream/{streamId} | 
[**deleteTempPrompt**](ContentServicesApi.md#deleteTempPrompt) | **DELETE** /content/temp/prompt/{languageId}/{tempFileId} | 
[**deleteTranslationById**](ContentServicesApi.md#deleteTranslationById) | **DELETE** /content/{id}/translation/{translationId} | 
[**getAll**](ContentServicesApi.md#getAll) | **GET** /content/all | 
[**getAllContentServicePackage**](ContentServicesApi.md#getAllContentServicePackage) | **GET** /content/content-service/content-service-package-list | 
[**getByAlbumId**](ContentServicesApi.md#getByAlbumId) | **GET** /content/album/{albumId} | List album content
[**getByArtistId**](ContentServicesApi.md#getByArtistId) | **GET** /content/artist/{artistId} | List of contents, given the artistId
[**getByContentProviderId**](ContentServicesApi.md#getByContentProviderId) | **GET** /content/content-provider/{contentProviderId} | 
[**getByGenreId**](ContentServicesApi.md#getByGenreId) | **GET** /content/genre/{genreId} | List content within Genre, optionally filter language
[**getById**](ContentServicesApi.md#getById) | **GET** /content/{id} | 
[**getByRecordLabelId**](ContentServicesApi.md#getByRecordLabelId) | **GET** /content/record-label/{recordLabelId} | 
[**getByServiceId**](ContentServicesApi.md#getByServiceId) | **GET** /content/content-service/serviceId | 
[**getByTagId**](ContentServicesApi.md#getByTagId) | **GET** /content/tag/{tagId} | 
[**getFileByHexPath**](ContentServicesApi.md#getFileByHexPath) | **GET** /content/play/{hexPath} | 
[**getFiltered**](ContentServicesApi.md#getFiltered) | **GET** /content/filter | Filter content by multiple criterias (AND condition). Please take note that modification of Approved content wont be reflect in the result.
[**getOrderedByApprovedDate**](ContentServicesApi.md#getOrderedByApprovedDate) | **GET** /content/order/approvedDate | 
[**getPlaybackById**](ContentServicesApi.md#getPlaybackById) | **GET** /content/{id}/playback/{playbackId} | 
[**getPreviewById**](ContentServicesApi.md#getPreviewById) | **GET** /content/{id}/preview/{previewId} | 
[**getPromptFileById**](ContentServicesApi.md#getPromptFileById) | **GET** /content/{id}/promptFile | 
[**getTempFileByHexPath**](ContentServicesApi.md#getTempFileByHexPath) | **GET** /content/play/temp/{hexPath} | 
[**getTempPrompt**](ContentServicesApi.md#getTempPrompt) | **GET** /content/temp/prompt/{languageId}/{tempFileId} | 
[**getTempPromptByChannelId**](ContentServicesApi.md#getTempPromptByChannelId) | **GET** /content/temp/prompt/channel/{channelId}/{tempFileId} | 
[**getTempPromptByPlaybackId**](ContentServicesApi.md#getTempPromptByPlaybackId) | **GET** /content/temp/prompt/playback/{playbackId}/{tempFileId} | 
[**getTranslationPromptFile**](ContentServicesApi.md#getTranslationPromptFile) | **GET** /content/{id}/translation/{translationId}/promptFile | 
[**getVersionForEditedContent**](ContentServicesApi.md#getVersionForEditedContent) | **GET** /content/{id}/version | 
[**insert**](ContentServicesApi.md#insert) | **POST** /content | 
[**insertPlayback**](ContentServicesApi.md#insertPlayback) | **POST** /content/{id}/playback | 
[**insertPreview**](ContentServicesApi.md#insertPreview) | **POST** /content/{id}/preview | 
[**insertService**](ContentServicesApi.md#insertService) | **POST** /content/{id}/service/{serviceCode} | 
[**insertStream**](ContentServicesApi.md#insertStream) | **POST** /content/{id}/stream | 
[**insertTempPrompt**](ContentServicesApi.md#insertTempPrompt) | **POST** /content/temp/prompt/{languageId} | 
[**insertTempPromptByChannelId**](ContentServicesApi.md#insertTempPromptByChannelId) | **POST** /content/temp/prompt/channel/{channelId} | 
[**insertTempPromptByPlaybackId**](ContentServicesApi.md#insertTempPromptByPlaybackId) | **POST** /content/temp/prompt/playback/{playbackId} | 
[**insertTranslation**](ContentServicesApi.md#insertTranslation) | **POST** /content/{id}/translation | 
[**offShelf**](ContentServicesApi.md#offShelf) | **PUT** /content/{id}/off-shelf | Remove a content from public download. However subscriber who have this song in the collection can still use the content.
[**reject**](ContentServicesApi.md#reject) | **PUT** /content/{id}/reject | 
[**reorderAll**](ContentServicesApi.md#reorderAll) | **POST** /content/all/reorder | 
[**reorderContentsInAlbum**](ContentServicesApi.md#reorderContentsInAlbum) | **PUT** /content/all/reorder-contentalbum/{albumId} | 
[**reorderContentsInArtist**](ContentServicesApi.md#reorderContentsInArtist) | **PUT** /content/all/reorder-contentartist/{artistId} | 
[**replaceWith**](ContentServicesApi.md#replaceWith) | **PUT** /content/{id}/replace-with/{newContentId} | Replace a old content with a new one. This replacement will happen in all subscriber&#39;s collection for all services
[**transferMusicLabel**](ContentServicesApi.md#transferMusicLabel) | **PUT** /content/{id}/transfer-record-label/{newRecordLabelId} | Transfer a content to a new record label
[**update**](ContentServicesApi.md#update) | **PUT** /content/{target_id} | 
[**updatePlayback**](ContentServicesApi.md#updatePlayback) | **PUT** /content/{id}/playback/{playbackId} | 
[**updateService**](ContentServicesApi.md#updateService) | **PUT** /content/{id}/service/{serviceCode} | 
[**updateStream**](ContentServicesApi.md#updateStream) | **PUT** /content/{id}/stream/{streamId} | 
[**updateTranslation**](ContentServicesApi.md#updateTranslation) | **PUT** /content/{id}/translation/{translationId} | 
[**validateAlbumIds**](ContentServicesApi.md#validateAlbumIds) | **POST** /content/validate/albumIds | 
[**validateArtistIds**](ContentServicesApi.md#validateArtistIds) | **POST** /content/validate/artistIds | 
[**validateContentProviderId**](ContentServicesApi.md#validateContentProviderId) | **POST** /content/validate/contentProviderId | 
[**validateDeactivationDate**](ContentServicesApi.md#validateDeactivationDate) | **POST** /content/validate/deactivationDate | 
[**validateGenreIds**](ContentServicesApi.md#validateGenreIds) | **POST** /content/validate/genreIds | 
[**validateId**](ContentServicesApi.md#validateId) | **POST** /content/validate/id | 
[**validateInsertTempPrompt**](ContentServicesApi.md#validateInsertTempPrompt) | **POST** /content/temp/prompt/{languageId}/validate | 
[**validateInsertTempPromptByChannelId**](ContentServicesApi.md#validateInsertTempPromptByChannelId) | **POST** /content/temp/prompt/channel/{channelId}/validate | 
[**validateInsertTempPromptByPlaybackId**](ContentServicesApi.md#validateInsertTempPromptByPlaybackId) | **POST** /content/temp/prompt/playback/{playbackId}/validate | 
[**validateIsExistApprovedAndEditedResult**](ContentServicesApi.md#validateIsExistApprovedAndEditedResult) | **POST** /content/validate/{id}/editedContent | 
[**validateIsrcCode**](ContentServicesApi.md#validateIsrcCode) | **POST** /content/validate/isrcCode | 
[**validateLanguageId**](ContentServicesApi.md#validateLanguageId) | **POST** /content/validate/languageId | 
[**validateName**](ContentServicesApi.md#validateName) | **POST** /content/validate/name | 
[**validatePlaybackFile**](ContentServicesApi.md#validatePlaybackFile) | **POST** /content/{id}/playback/validate/file | 
[**validatePreviewChannelId**](ContentServicesApi.md#validatePreviewChannelId) | **POST** /content/{id}/preview/validate/channelId | 
[**validatePreviewFile**](ContentServicesApi.md#validatePreviewFile) | **POST** /content/{id}/preview/validate/file | 
[**validateRecordLabelId**](ContentServicesApi.md#validateRecordLabelId) | **POST** /content/validate/recordLabelId | 
[**validateReleaseDate**](ContentServicesApi.md#validateReleaseDate) | **POST** /content/validate/releaseDate | 
[**validateServiceDownloadPriceId**](ContentServicesApi.md#validateServiceDownloadPriceId) | **POST** /content/{id}/service/{serviceCode}/validate/downloadPriceId | 
[**validateServiceRenewalPriceId**](ContentServicesApi.md#validateServiceRenewalPriceId) | **POST** /content/{id}/service/{serviceCode}/validate/renewalPriceId | 
[**validateStreamUrl**](ContentServicesApi.md#validateStreamUrl) | **POST** /content/{id}/stream/validate/url | 
[**validateTagNames**](ContentServicesApi.md#validateTagNames) | **POST** /content/validate/tagNames | 
[**validateTranslationLanguageId**](ContentServicesApi.md#validateTranslationLanguageId) | **POST** /content/{id}/translation/validate/languageId | 
[**validateTranslationName**](ContentServicesApi.md#validateTranslationName) | **POST** /content/{id}/translation/validate/name | 
[**validateTranslationNames**](ContentServicesApi.md#validateTranslationNames) | **POST** /content/validate/translationNames | 
[**validateTranslationPromptFile**](ContentServicesApi.md#validateTranslationPromptFile) | **POST** /content/{id}/translation/validate/promptFile | 


<a name="approve"></a>
# **approve**
> ApiResponseBoolean approve(referenceId, id, reviewedBy, comment)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiException;
//import com.unified.music.api_client.ContentServicesApi;


ContentServicesApi apiInstance = new ContentServicesApi();
String referenceId = "referenceId_example"; // String | 
Long id = 789L; // Long | 
String reviewedBy = "reviewedBy_example"; // String | 
String comment = "comment_example"; // String | 
try {
    ApiResponseBoolean result = apiInstance.approve(referenceId, id, reviewedBy, comment);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling ContentServicesApi#approve");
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

No authorization required

### HTTP request headers

 - **Content-Type**: application/x-www-form-urlencoded
 - **Accept**: application/json

<a name="approvedAfterEdited"></a>
# **approvedAfterEdited**
> ApiResponseBoolean approvedAfterEdited(referenceId, id, targetVersion)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiException;
//import com.unified.music.api_client.ContentServicesApi;


ContentServicesApi apiInstance = new ContentServicesApi();
String referenceId = "referenceId_example"; // String | 
Long id = 789L; // Long | 
Integer targetVersion = 56; // Integer | 
try {
    ApiResponseBoolean result = apiInstance.approvedAfterEdited(referenceId, id, targetVersion);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling ContentServicesApi#approvedAfterEdited");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **id** | **Long**|  |
 **targetVersion** | **Integer**|  |

### Return type

[**ApiResponseBoolean**](ApiResponseBoolean.md)

### Authorization

No authorization required

### HTTP request headers

 - **Content-Type**: application/x-www-form-urlencoded
 - **Accept**: application/json

<a name="approvedAndEdited"></a>
# **approvedAndEdited**
> ApiResponseBoolean approvedAndEdited(referenceId, id, version)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiException;
//import com.unified.music.api_client.ContentServicesApi;


ContentServicesApi apiInstance = new ContentServicesApi();
String referenceId = "referenceId_example"; // String | 
Long id = 789L; // Long | 
Integer version = 0; // Integer | 
try {
    ApiResponseBoolean result = apiInstance.approvedAndEdited(referenceId, id, version);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling ContentServicesApi#approvedAndEdited");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **id** | **Long**|  |
 **version** | **Integer**|  | [optional] [default to 0]

### Return type

[**ApiResponseBoolean**](ApiResponseBoolean.md)

### Authorization

No authorization required

### HTTP request headers

 - **Content-Type**: application/x-www-form-urlencoded
 - **Accept**: application/json

<a name="archive"></a>
# **archive**
> ApiResponseBoolean archive(referenceId, id, version)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiException;
//import com.unified.music.api_client.ContentServicesApi;


ContentServicesApi apiInstance = new ContentServicesApi();
String referenceId = "referenceId_example"; // String | 
Long id = 789L; // Long | 
Integer version = 0; // Integer | 
try {
    ApiResponseBoolean result = apiInstance.archive(referenceId, id, version);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling ContentServicesApi#archive");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **id** | **Long**|  |
 **version** | **Integer**|  | [optional] [default to 0]

### Return type

[**ApiResponseBoolean**](ApiResponseBoolean.md)

### Authorization

No authorization required

### HTTP request headers

 - **Content-Type**: application/x-www-form-urlencoded
 - **Accept**: application/json

<a name="countContent"></a>
# **countContent**
> Integer countContent(referenceId, id)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiException;
//import com.unified.music.api_client.ContentServicesApi;


ContentServicesApi apiInstance = new ContentServicesApi();
String referenceId = "referenceId_example"; // String | 
Long id = 789L; // Long | check contentId
try {
    Integer result = apiInstance.countContent(referenceId, id);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling ContentServicesApi#countContent");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **id** | **Long**| check contentId |

### Return type

**Integer**

### Authorization

No authorization required

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a name="countDistinctApprovalStatus"></a>
# **countDistinctApprovalStatus**
> ApiResponseListApiCountWithCriteria countDistinctApprovalStatus(referenceId)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiException;
//import com.unified.music.api_client.ContentServicesApi;


ContentServicesApi apiInstance = new ContentServicesApi();
String referenceId = "referenceId_example"; // String | 
try {
    ApiResponseListApiCountWithCriteria result = apiInstance.countDistinctApprovalStatus(referenceId);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling ContentServicesApi#countDistinctApprovalStatus");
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

No authorization required

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a name="deleteById"></a>
# **deleteById**
> ApiResponseBoolean deleteById(referenceId, id)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiException;
//import com.unified.music.api_client.ContentServicesApi;


ContentServicesApi apiInstance = new ContentServicesApi();
String referenceId = "referenceId_example"; // String | 
Long id = 789L; // Long | 
try {
    ApiResponseBoolean result = apiInstance.deleteById(referenceId, id);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling ContentServicesApi#deleteById");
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

No authorization required

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a name="deletePlaybackById"></a>
# **deletePlaybackById**
> ApiResponseBoolean deletePlaybackById(referenceId, id, playbackId)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiException;
//import com.unified.music.api_client.ContentServicesApi;


ContentServicesApi apiInstance = new ContentServicesApi();
String referenceId = "referenceId_example"; // String | 
Long id = 789L; // Long | 
Long playbackId = 789L; // Long | 
try {
    ApiResponseBoolean result = apiInstance.deletePlaybackById(referenceId, id, playbackId);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling ContentServicesApi#deletePlaybackById");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **id** | **Long**|  |
 **playbackId** | **Long**|  |

### Return type

[**ApiResponseBoolean**](ApiResponseBoolean.md)

### Authorization

No authorization required

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a name="deletePreviewById"></a>
# **deletePreviewById**
> ApiResponseBoolean deletePreviewById(referenceId, id, previewId)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiException;
//import com.unified.music.api_client.ContentServicesApi;


ContentServicesApi apiInstance = new ContentServicesApi();
String referenceId = "referenceId_example"; // String | 
Long id = 789L; // Long | 
Long previewId = 789L; // Long | 
try {
    ApiResponseBoolean result = apiInstance.deletePreviewById(referenceId, id, previewId);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling ContentServicesApi#deletePreviewById");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **id** | **Long**|  |
 **previewId** | **Long**|  |

### Return type

[**ApiResponseBoolean**](ApiResponseBoolean.md)

### Authorization

No authorization required

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a name="deleteService"></a>
# **deleteService**
> ApiResponseBoolean deleteService(referenceId, id, serviceCode)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiException;
//import com.unified.music.api_client.ContentServicesApi;


ContentServicesApi apiInstance = new ContentServicesApi();
String referenceId = "referenceId_example"; // String | 
Long id = 789L; // Long | 
String serviceCode = "serviceCode_example"; // String | 
try {
    ApiResponseBoolean result = apiInstance.deleteService(referenceId, id, serviceCode);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling ContentServicesApi#deleteService");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **id** | **Long**|  |
 **serviceCode** | **String**|  |

### Return type

[**ApiResponseBoolean**](ApiResponseBoolean.md)

### Authorization

No authorization required

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a name="deleteStreamById"></a>
# **deleteStreamById**
> ApiResponseBoolean deleteStreamById(referenceId, id, streamId)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiException;
//import com.unified.music.api_client.ContentServicesApi;


ContentServicesApi apiInstance = new ContentServicesApi();
String referenceId = "referenceId_example"; // String | 
Long id = 789L; // Long | 
Long streamId = 789L; // Long | 
try {
    ApiResponseBoolean result = apiInstance.deleteStreamById(referenceId, id, streamId);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling ContentServicesApi#deleteStreamById");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **id** | **Long**|  |
 **streamId** | **Long**|  |

### Return type

[**ApiResponseBoolean**](ApiResponseBoolean.md)

### Authorization

No authorization required

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a name="deleteTempPrompt"></a>
# **deleteTempPrompt**
> ApiResponseBoolean deleteTempPrompt(referenceId, languageId, tempFileId)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiException;
//import com.unified.music.api_client.ContentServicesApi;


ContentServicesApi apiInstance = new ContentServicesApi();
String referenceId = "referenceId_example"; // String | 
Long languageId = 789L; // Long | 
String tempFileId = "tempFileId_example"; // String | 
try {
    ApiResponseBoolean result = apiInstance.deleteTempPrompt(referenceId, languageId, tempFileId);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling ContentServicesApi#deleteTempPrompt");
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

No authorization required

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a name="deleteTranslationById"></a>
# **deleteTranslationById**
> ApiResponseBoolean deleteTranslationById(referenceId, id, translationId)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiException;
//import com.unified.music.api_client.ContentServicesApi;


ContentServicesApi apiInstance = new ContentServicesApi();
String referenceId = "referenceId_example"; // String | 
Long id = 789L; // Long | 
Long translationId = 789L; // Long | 
try {
    ApiResponseBoolean result = apiInstance.deleteTranslationById(referenceId, id, translationId);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling ContentServicesApi#deleteTranslationById");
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

No authorization required

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a name="getAll"></a>
# **getAll**
> ApiResponseApiPaginationContent getAll(referenceId, publishedContentOnly, pageNumber, pageSize)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiException;
//import com.unified.music.api_client.ContentServicesApi;


ContentServicesApi apiInstance = new ContentServicesApi();
String referenceId = "referenceId_example"; // String | 
Boolean publishedContentOnly = false; // Boolean | if the result shall only show published content.
Integer pageNumber = 56; // Integer | 
Integer pageSize = 56; // Integer | 
try {
    ApiResponseApiPaginationContent result = apiInstance.getAll(referenceId, publishedContentOnly, pageNumber, pageSize);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling ContentServicesApi#getAll");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **publishedContentOnly** | **Boolean**| if the result shall only show published content. | [optional] [default to false]
 **pageNumber** | **Integer**|  | [optional]
 **pageSize** | **Integer**|  | [optional]

### Return type

[**ApiResponseApiPaginationContent**](ApiResponseApiPaginationContent.md)

### Authorization

No authorization required

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a name="getAllContentServicePackage"></a>
# **getAllContentServicePackage**
> List&lt;ContentServicePackage&gt; getAllContentServicePackage(referenceId)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiException;
//import com.unified.music.api_client.ContentServicesApi;


ContentServicesApi apiInstance = new ContentServicesApi();
String referenceId = "referenceId_example"; // String | 
try {
    List<ContentServicePackage> result = apiInstance.getAllContentServicePackage(referenceId);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling ContentServicesApi#getAllContentServicePackage");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |

### Return type

[**List&lt;ContentServicePackage&gt;**](ContentServicePackage.md)

### Authorization

No authorization required

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a name="getByAlbumId"></a>
# **getByAlbumId**
> ApiResponseApiPaginationContent getByAlbumId(referenceId, albumId, publishedContentOnly, orderByDisplayPosition, pageNumber, pageSize)

List album content



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiException;
//import com.unified.music.api_client.ContentServicesApi;


ContentServicesApi apiInstance = new ContentServicesApi();
String referenceId = "referenceId_example"; // String | 
Long albumId = 789L; // Long | 
Boolean publishedContentOnly = false; // Boolean | if the result shall only show published content.
Boolean orderByDisplayPosition = true; // Boolean | 
Integer pageNumber = 56; // Integer | 
Integer pageSize = 56; // Integer | 
try {
    ApiResponseApiPaginationContent result = apiInstance.getByAlbumId(referenceId, albumId, publishedContentOnly, orderByDisplayPosition, pageNumber, pageSize);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling ContentServicesApi#getByAlbumId");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **albumId** | **Long**|  |
 **publishedContentOnly** | **Boolean**| if the result shall only show published content. | [optional] [default to false]
 **orderByDisplayPosition** | **Boolean**|  | [optional]
 **pageNumber** | **Integer**|  | [optional]
 **pageSize** | **Integer**|  | [optional]

### Return type

[**ApiResponseApiPaginationContent**](ApiResponseApiPaginationContent.md)

### Authorization

No authorization required

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a name="getByArtistId"></a>
# **getByArtistId**
> ApiResponseApiPaginationContent getByArtistId(referenceId, artistId, publishedContentOnly, orderByDisplayPosition, pageNumber, pageSize)

List of contents, given the artistId



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiException;
//import com.unified.music.api_client.ContentServicesApi;


ContentServicesApi apiInstance = new ContentServicesApi();
String referenceId = "referenceId_example"; // String | 
Long artistId = 789L; // Long | 
Boolean publishedContentOnly = false; // Boolean | if the result shall only show published content.
Boolean orderByDisplayPosition = true; // Boolean | 
Integer pageNumber = 56; // Integer | 
Integer pageSize = 56; // Integer | 
try {
    ApiResponseApiPaginationContent result = apiInstance.getByArtistId(referenceId, artistId, publishedContentOnly, orderByDisplayPosition, pageNumber, pageSize);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling ContentServicesApi#getByArtistId");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **artistId** | **Long**|  |
 **publishedContentOnly** | **Boolean**| if the result shall only show published content. | [optional] [default to false]
 **orderByDisplayPosition** | **Boolean**|  | [optional]
 **pageNumber** | **Integer**|  | [optional]
 **pageSize** | **Integer**|  | [optional]

### Return type

[**ApiResponseApiPaginationContent**](ApiResponseApiPaginationContent.md)

### Authorization

No authorization required

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a name="getByContentProviderId"></a>
# **getByContentProviderId**
> ApiResponseApiPaginationContent getByContentProviderId(referenceId, contentProviderId, pageNumber, pageSize)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiException;
//import com.unified.music.api_client.ContentServicesApi;


ContentServicesApi apiInstance = new ContentServicesApi();
String referenceId = "referenceId_example"; // String | 
Long contentProviderId = 789L; // Long | 
Integer pageNumber = 56; // Integer | 
Integer pageSize = 56; // Integer | 
try {
    ApiResponseApiPaginationContent result = apiInstance.getByContentProviderId(referenceId, contentProviderId, pageNumber, pageSize);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling ContentServicesApi#getByContentProviderId");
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

[**ApiResponseApiPaginationContent**](ApiResponseApiPaginationContent.md)

### Authorization

No authorization required

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a name="getByGenreId"></a>
# **getByGenreId**
> ApiResponseApiPaginationContent getByGenreId(referenceId, genreId, languageId, publishedContentOnly, pageNumber, pageSize)

List content within Genre, optionally filter language



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiException;
//import com.unified.music.api_client.ContentServicesApi;


ContentServicesApi apiInstance = new ContentServicesApi();
String referenceId = "referenceId_example"; // String | 
Long genreId = 789L; // Long | 
Long languageId = 789L; // Long | language ID of language to filter the content
Boolean publishedContentOnly = false; // Boolean | if the result shall only show published content.
Integer pageNumber = 56; // Integer | 
Integer pageSize = 56; // Integer | 
try {
    ApiResponseApiPaginationContent result = apiInstance.getByGenreId(referenceId, genreId, languageId, publishedContentOnly, pageNumber, pageSize);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling ContentServicesApi#getByGenreId");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **genreId** | **Long**|  |
 **languageId** | **Long**| language ID of language to filter the content | [optional]
 **publishedContentOnly** | **Boolean**| if the result shall only show published content. | [optional] [default to false]
 **pageNumber** | **Integer**|  | [optional]
 **pageSize** | **Integer**|  | [optional]

### Return type

[**ApiResponseApiPaginationContent**](ApiResponseApiPaginationContent.md)

### Authorization

No authorization required

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a name="getById"></a>
# **getById**
> ApiResponseContent getById(referenceId, id, version)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiException;
//import com.unified.music.api_client.ContentServicesApi;


ContentServicesApi apiInstance = new ContentServicesApi();
String referenceId = "referenceId_example"; // String | 
Long id = 789L; // Long | 
Integer version = 56; // Integer | 
try {
    ApiResponseContent result = apiInstance.getById(referenceId, id, version);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling ContentServicesApi#getById");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **id** | **Long**|  |
 **version** | **Integer**|  | [optional]

### Return type

[**ApiResponseContent**](ApiResponseContent.md)

### Authorization

No authorization required

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a name="getByRecordLabelId"></a>
# **getByRecordLabelId**
> ApiResponseApiPaginationContent getByRecordLabelId(referenceId, recordLabelId, pageNumber, pageSize)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiException;
//import com.unified.music.api_client.ContentServicesApi;


ContentServicesApi apiInstance = new ContentServicesApi();
String referenceId = "referenceId_example"; // String | 
Long recordLabelId = 789L; // Long | 
Integer pageNumber = 56; // Integer | 
Integer pageSize = 56; // Integer | 
try {
    ApiResponseApiPaginationContent result = apiInstance.getByRecordLabelId(referenceId, recordLabelId, pageNumber, pageSize);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling ContentServicesApi#getByRecordLabelId");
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

[**ApiResponseApiPaginationContent**](ApiResponseApiPaginationContent.md)

### Authorization

No authorization required

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a name="getByServiceId"></a>
# **getByServiceId**
> ApiResponseApiPaginationContent getByServiceId(referenceId, serviceIds, pageNumber, pageSize)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiException;
//import com.unified.music.api_client.ContentServicesApi;


ContentServicesApi apiInstance = new ContentServicesApi();
String referenceId = "referenceId_example"; // String | 
List<Long> serviceIds = Arrays.asList(56L); // List<Long> | 
Integer pageNumber = 56; // Integer | 
Integer pageSize = 56; // Integer | 
try {
    ApiResponseApiPaginationContent result = apiInstance.getByServiceId(referenceId, serviceIds, pageNumber, pageSize);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling ContentServicesApi#getByServiceId");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **serviceIds** | [**List&lt;Long&gt;**](Long.md)|  |
 **pageNumber** | **Integer**|  | [optional]
 **pageSize** | **Integer**|  | [optional]

### Return type

[**ApiResponseApiPaginationContent**](ApiResponseApiPaginationContent.md)

### Authorization

No authorization required

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a name="getByTagId"></a>
# **getByTagId**
> ApiResponseApiPaginationContent getByTagId(referenceId, tagId, pageNumber, pageSize)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiException;
//import com.unified.music.api_client.ContentServicesApi;


ContentServicesApi apiInstance = new ContentServicesApi();
String referenceId = "referenceId_example"; // String | 
Long tagId = 789L; // Long | 
Integer pageNumber = 56; // Integer | 
Integer pageSize = 56; // Integer | 
try {
    ApiResponseApiPaginationContent result = apiInstance.getByTagId(referenceId, tagId, pageNumber, pageSize);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling ContentServicesApi#getByTagId");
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

[**ApiResponseApiPaginationContent**](ApiResponseApiPaginationContent.md)

### Authorization

No authorization required

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a name="getFileByHexPath"></a>
# **getFileByHexPath**
> ApiResponseApiRawFileHolder getFileByHexPath(referenceId, hexPath)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiException;
//import com.unified.music.api_client.ContentServicesApi;


ContentServicesApi apiInstance = new ContentServicesApi();
String referenceId = "referenceId_example"; // String | 
String hexPath = "hexPath_example"; // String | 
try {
    ApiResponseApiRawFileHolder result = apiInstance.getFileByHexPath(referenceId, hexPath);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling ContentServicesApi#getFileByHexPath");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **hexPath** | **String**|  |

### Return type

[**ApiResponseApiRawFileHolder**](ApiResponseApiRawFileHolder.md)

### Authorization

No authorization required

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a name="getFiltered"></a>
# **getFiltered**
> ApiResponseApiPaginationContent getFiltered(referenceId, pageNumber, pageSize, approvalStatus, serviceIds, keyword)

Filter content by multiple criterias (AND condition). Please take note that modification of Approved content wont be reflect in the result.



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiException;
//import com.unified.music.api_client.ContentServicesApi;


ContentServicesApi apiInstance = new ContentServicesApi();
String referenceId = "referenceId_example"; // String | ID for tracing and troubleshooting purpose
Integer pageNumber = 56; // Integer | 
Integer pageSize = 56; // Integer | 
String approvalStatus = "approvalStatus_example"; // String | Filter by approval status: 0 - Waiting for approval, 1 - Approved, 2 - Rejected , 4 - Approved and edited
List<Long> serviceIds = Arrays.asList(56L); // List<Long> | Filter by service ids
String keyword = "keyword_example"; // String | filter by id / name / translation name
try {
    ApiResponseApiPaginationContent result = apiInstance.getFiltered(referenceId, pageNumber, pageSize, approvalStatus, serviceIds, keyword);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling ContentServicesApi#getFiltered");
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
 **serviceIds** | [**List&lt;Long&gt;**](Long.md)| Filter by service ids | [optional]
 **keyword** | **String**| filter by id / name / translation name | [optional]

### Return type

[**ApiResponseApiPaginationContent**](ApiResponseApiPaginationContent.md)

### Authorization

No authorization required

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a name="getOrderedByApprovedDate"></a>
# **getOrderedByApprovedDate**
> ApiResponseApiPaginationContent getOrderedByApprovedDate(referenceId, pageNumber, pageSize)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiException;
//import com.unified.music.api_client.ContentServicesApi;


ContentServicesApi apiInstance = new ContentServicesApi();
String referenceId = "referenceId_example"; // String | 
Integer pageNumber = 56; // Integer | 
Integer pageSize = 56; // Integer | 
try {
    ApiResponseApiPaginationContent result = apiInstance.getOrderedByApprovedDate(referenceId, pageNumber, pageSize);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling ContentServicesApi#getOrderedByApprovedDate");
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

[**ApiResponseApiPaginationContent**](ApiResponseApiPaginationContent.md)

### Authorization

No authorization required

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a name="getPlaybackById"></a>
# **getPlaybackById**
> ApiResponseApiRawFileHolder getPlaybackById(referenceId, id, playbackId)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiException;
//import com.unified.music.api_client.ContentServicesApi;


ContentServicesApi apiInstance = new ContentServicesApi();
String referenceId = "referenceId_example"; // String | 
Long id = 789L; // Long | 
Long playbackId = 789L; // Long | 
try {
    ApiResponseApiRawFileHolder result = apiInstance.getPlaybackById(referenceId, id, playbackId);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling ContentServicesApi#getPlaybackById");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **id** | **Long**|  |
 **playbackId** | **Long**|  |

### Return type

[**ApiResponseApiRawFileHolder**](ApiResponseApiRawFileHolder.md)

### Authorization

No authorization required

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a name="getPreviewById"></a>
# **getPreviewById**
> ApiResponseApiRawFileHolder getPreviewById(referenceId, id, previewId)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiException;
//import com.unified.music.api_client.ContentServicesApi;


ContentServicesApi apiInstance = new ContentServicesApi();
String referenceId = "referenceId_example"; // String | 
Long id = 789L; // Long | 
Long previewId = 789L; // Long | 
try {
    ApiResponseApiRawFileHolder result = apiInstance.getPreviewById(referenceId, id, previewId);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling ContentServicesApi#getPreviewById");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **id** | **Long**|  |
 **previewId** | **Long**|  |

### Return type

[**ApiResponseApiRawFileHolder**](ApiResponseApiRawFileHolder.md)

### Authorization

No authorization required

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a name="getPromptFileById"></a>
# **getPromptFileById**
> ApiResponseApiRawFileHolder getPromptFileById(referenceId, id)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiException;
//import com.unified.music.api_client.ContentServicesApi;


ContentServicesApi apiInstance = new ContentServicesApi();
String referenceId = "referenceId_example"; // String | 
Long id = 789L; // Long | 
try {
    ApiResponseApiRawFileHolder result = apiInstance.getPromptFileById(referenceId, id);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling ContentServicesApi#getPromptFileById");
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

No authorization required

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a name="getTempFileByHexPath"></a>
# **getTempFileByHexPath**
> ApiResponseApiRawFileHolder getTempFileByHexPath(referenceId, hexPath)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiException;
//import com.unified.music.api_client.ContentServicesApi;


ContentServicesApi apiInstance = new ContentServicesApi();
String referenceId = "referenceId_example"; // String | 
String hexPath = "hexPath_example"; // String | 
try {
    ApiResponseApiRawFileHolder result = apiInstance.getTempFileByHexPath(referenceId, hexPath);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling ContentServicesApi#getTempFileByHexPath");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **hexPath** | **String**|  |

### Return type

[**ApiResponseApiRawFileHolder**](ApiResponseApiRawFileHolder.md)

### Authorization

No authorization required

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a name="getTempPrompt"></a>
# **getTempPrompt**
> ApiResponseApiRawFileHolder getTempPrompt(referenceId, languageId, tempFileId)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiException;
//import com.unified.music.api_client.ContentServicesApi;


ContentServicesApi apiInstance = new ContentServicesApi();
String referenceId = "referenceId_example"; // String | 
Long languageId = 789L; // Long | 
String tempFileId = "tempFileId_example"; // String | 
try {
    ApiResponseApiRawFileHolder result = apiInstance.getTempPrompt(referenceId, languageId, tempFileId);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling ContentServicesApi#getTempPrompt");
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

No authorization required

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a name="getTempPromptByChannelId"></a>
# **getTempPromptByChannelId**
> ApiResponseApiRawFileHolder getTempPromptByChannelId(referenceId, channelId, tempFileId)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiException;
//import com.unified.music.api_client.ContentServicesApi;


ContentServicesApi apiInstance = new ContentServicesApi();
String referenceId = "referenceId_example"; // String | 
Long channelId = 789L; // Long | 
String tempFileId = "tempFileId_example"; // String | 
try {
    ApiResponseApiRawFileHolder result = apiInstance.getTempPromptByChannelId(referenceId, channelId, tempFileId);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling ContentServicesApi#getTempPromptByChannelId");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **channelId** | **Long**|  |
 **tempFileId** | **String**|  |

### Return type

[**ApiResponseApiRawFileHolder**](ApiResponseApiRawFileHolder.md)

### Authorization

No authorization required

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a name="getTempPromptByPlaybackId"></a>
# **getTempPromptByPlaybackId**
> ApiResponseApiRawFileHolder getTempPromptByPlaybackId(referenceId, playbackId, tempFileId)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiException;
//import com.unified.music.api_client.ContentServicesApi;


ContentServicesApi apiInstance = new ContentServicesApi();
String referenceId = "referenceId_example"; // String | 
Long playbackId = 789L; // Long | 
String tempFileId = "tempFileId_example"; // String | 
try {
    ApiResponseApiRawFileHolder result = apiInstance.getTempPromptByPlaybackId(referenceId, playbackId, tempFileId);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling ContentServicesApi#getTempPromptByPlaybackId");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **playbackId** | **Long**|  |
 **tempFileId** | **String**|  |

### Return type

[**ApiResponseApiRawFileHolder**](ApiResponseApiRawFileHolder.md)

### Authorization

No authorization required

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a name="getTranslationPromptFile"></a>
# **getTranslationPromptFile**
> ApiResponseApiRawFileHolder getTranslationPromptFile(referenceId, id, translationId)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiException;
//import com.unified.music.api_client.ContentServicesApi;


ContentServicesApi apiInstance = new ContentServicesApi();
String referenceId = "referenceId_example"; // String | 
Long id = 789L; // Long | 
Long translationId = 789L; // Long | 
try {
    ApiResponseApiRawFileHolder result = apiInstance.getTranslationPromptFile(referenceId, id, translationId);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling ContentServicesApi#getTranslationPromptFile");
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

No authorization required

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a name="getVersionForEditedContent"></a>
# **getVersionForEditedContent**
> String getVersionForEditedContent(referenceId, id)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiException;
//import com.unified.music.api_client.ContentServicesApi;


ContentServicesApi apiInstance = new ContentServicesApi();
String referenceId = "referenceId_example"; // String | 
Long id = 789L; // Long | 
try {
    String result = apiInstance.getVersionForEditedContent(referenceId, id);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling ContentServicesApi#getVersionForEditedContent");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **id** | **Long**|  |

### Return type

**String**

### Authorization

No authorization required

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a name="insert"></a>
# **insert**
> ApiResponseLong insert(referenceId, id, name, comment, description, languageId, recommended, contentProviderId, releaseDate, deactivationDate, albumIds, isrcCode, genreIds, tagNames, artistIds, translationNames, channelIds, promptTempFileIds, promptPlaybackFileIds, promptPreviewFileIds, recordLabelId, approvedBy, lastModifiedBy, createdBy, version, editedContent, submittedBy)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiException;
//import com.unified.music.api_client.ContentServicesApi;


ContentServicesApi apiInstance = new ContentServicesApi();
String referenceId = "referenceId_example"; // String | 
Long id = 789L; // Long | 
String name = "name_example"; // String | 
String comment = "comment_example"; // String | 
String description = "description_example"; // String | 
Long languageId = 789L; // Long | (Optional) Language ID to indicate the language of the content
Boolean recommended = true; // Boolean | 
Long contentProviderId = 789L; // Long | 
String releaseDate = "releaseDate_example"; // String | format: yyyy-MM-dd HH:mm:ss
String deactivationDate = "deactivationDate_example"; // String | format: yyyy-MM-dd HH:mm:ss
String albumIds = "albumIds_example"; // String | 
String isrcCode = "isrcCode_example"; // String | 
String genreIds = "genreIds_example"; // String | 
String tagNames = "tagNames_example"; // String | 
String artistIds = "artistIds_example"; // String | 
String translationNames = "translationNames_example"; // String | format is {languageId}:{translatedName},{languageId}:{translatedName},etc
String channelIds = "channelIds_example"; // String | format is {channeId},{channelId}
String promptTempFileIds = "promptTempFileIds_example"; // String | 
String promptPlaybackFileIds = "promptPlaybackFileIds_example"; // String | 
String promptPreviewFileIds = "promptPreviewFileIds_example"; // String | 
Long recordLabelId = 789L; // Long | 
String approvedBy = "approvedBy_example"; // String | 
String lastModifiedBy = "lastModifiedBy_example"; // String | 
String createdBy = "createdBy_example"; // String | 
Integer version = 56; // Integer | 
String editedContent = "editedContent_example"; // String | 
String submittedBy = "submittedBy_example"; // String | 
try {
    ApiResponseLong result = apiInstance.insert(referenceId, id, name, comment, description, languageId, recommended, contentProviderId, releaseDate, deactivationDate, albumIds, isrcCode, genreIds, tagNames, artistIds, translationNames, channelIds, promptTempFileIds, promptPlaybackFileIds, promptPreviewFileIds, recordLabelId, approvedBy, lastModifiedBy, createdBy, version, editedContent, submittedBy);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling ContentServicesApi#insert");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **id** | **Long**|  | [optional]
 **name** | **String**|  | [optional]
 **comment** | **String**|  | [optional]
 **description** | **String**|  | [optional]
 **languageId** | **Long**| (Optional) Language ID to indicate the language of the content | [optional]
 **recommended** | **Boolean**|  | [optional]
 **contentProviderId** | **Long**|  | [optional]
 **releaseDate** | **String**| format: yyyy-MM-dd HH:mm:ss | [optional]
 **deactivationDate** | **String**| format: yyyy-MM-dd HH:mm:ss | [optional]
 **albumIds** | **String**|  | [optional]
 **isrcCode** | **String**|  | [optional]
 **genreIds** | **String**|  | [optional]
 **tagNames** | **String**|  | [optional]
 **artistIds** | **String**|  | [optional]
 **translationNames** | **String**| format is {languageId}:{translatedName},{languageId}:{translatedName},etc | [optional]
 **channelIds** | **String**| format is {channeId},{channelId} | [optional]
 **promptTempFileIds** | **String**|  | [optional]
 **promptPlaybackFileIds** | **String**|  | [optional]
 **promptPreviewFileIds** | **String**|  | [optional]
 **recordLabelId** | **Long**|  | [optional]
 **approvedBy** | **String**|  | [optional]
 **lastModifiedBy** | **String**|  | [optional]
 **createdBy** | **String**|  | [optional]
 **version** | **Integer**|  | [optional]
 **editedContent** | **String**|  | [optional]
 **submittedBy** | **String**|  | [optional]

### Return type

[**ApiResponseLong**](ApiResponseLong.md)

### Authorization

No authorization required

### HTTP request headers

 - **Content-Type**: application/x-www-form-urlencoded
 - **Accept**: application/json

<a name="insertPlayback"></a>
# **insertPlayback**
> ApiResponseBoolean insertPlayback(referenceId, id, file, priorityLevel)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiException;
//import com.unified.music.api_client.ContentServicesApi;


ContentServicesApi apiInstance = new ContentServicesApi();
String referenceId = "referenceId_example"; // String | 
Long id = 789L; // Long | 
File file = new File("/path/to/file.txt"); // File | 
Integer priorityLevel = 56; // Integer | 
try {
    ApiResponseBoolean result = apiInstance.insertPlayback(referenceId, id, file, priorityLevel);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling ContentServicesApi#insertPlayback");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **id** | **Long**|  |
 **file** | **File**|  | [optional]
 **priorityLevel** | **Integer**|  | [optional]

### Return type

[**ApiResponseBoolean**](ApiResponseBoolean.md)

### Authorization

No authorization required

### HTTP request headers

 - **Content-Type**: multipart/form-data
 - **Accept**: application/json

<a name="insertPreview"></a>
# **insertPreview**
> ApiResponseBoolean insertPreview(referenceId, id, file, channelId)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiException;
//import com.unified.music.api_client.ContentServicesApi;


ContentServicesApi apiInstance = new ContentServicesApi();
String referenceId = "referenceId_example"; // String | 
Long id = 789L; // Long | 
File file = new File("/path/to/file.txt"); // File | 
Integer channelId = 56; // Integer | 
try {
    ApiResponseBoolean result = apiInstance.insertPreview(referenceId, id, file, channelId);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling ContentServicesApi#insertPreview");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **id** | **Long**|  |
 **file** | **File**|  | [optional]
 **channelId** | **Integer**|  | [optional]

### Return type

[**ApiResponseBoolean**](ApiResponseBoolean.md)

### Authorization

No authorization required

### HTTP request headers

 - **Content-Type**: multipart/form-data
 - **Accept**: application/json

<a name="insertService"></a>
# **insertService**
> ApiResponseBoolean insertService(referenceId, id, serviceCode, giftAllowed, charged, renewable, redemptionPoint, downloadPriceId, renewalPriceId, dayLifecycle, renewalDayLifecycle, dayLifecycleUnit, renewalDayLifecycleUnit)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiException;
//import com.unified.music.api_client.ContentServicesApi;


ContentServicesApi apiInstance = new ContentServicesApi();
String referenceId = "referenceId_example"; // String | 
Long id = 789L; // Long | 
String serviceCode = "serviceCode_example"; // String | 
Boolean giftAllowed = true; // Boolean | 
Boolean charged = true; // Boolean | 
Boolean renewable = true; // Boolean | 
Integer redemptionPoint = 56; // Integer | 
Long downloadPriceId = 789L; // Long | 
Long renewalPriceId = 789L; // Long | 
Integer dayLifecycle = 56; // Integer | 
Integer renewalDayLifecycle = 56; // Integer | 
String dayLifecycleUnit = "dayLifecycleUnit_example"; // String | 
String renewalDayLifecycleUnit = "renewalDayLifecycleUnit_example"; // String | 
try {
    ApiResponseBoolean result = apiInstance.insertService(referenceId, id, serviceCode, giftAllowed, charged, renewable, redemptionPoint, downloadPriceId, renewalPriceId, dayLifecycle, renewalDayLifecycle, dayLifecycleUnit, renewalDayLifecycleUnit);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling ContentServicesApi#insertService");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **id** | **Long**|  |
 **serviceCode** | **String**|  |
 **giftAllowed** | **Boolean**|  | [optional] [default to true]
 **charged** | **Boolean**|  | [optional] [default to true]
 **renewable** | **Boolean**|  | [optional] [default to true]
 **redemptionPoint** | **Integer**|  | [optional]
 **downloadPriceId** | **Long**|  | [optional]
 **renewalPriceId** | **Long**|  | [optional]
 **dayLifecycle** | **Integer**|  | [optional]
 **renewalDayLifecycle** | **Integer**|  | [optional]
 **dayLifecycleUnit** | **String**|  | [optional]
 **renewalDayLifecycleUnit** | **String**|  | [optional]

### Return type

[**ApiResponseBoolean**](ApiResponseBoolean.md)

### Authorization

No authorization required

### HTTP request headers

 - **Content-Type**: application/x-www-form-urlencoded
 - **Accept**: application/json

<a name="insertStream"></a>
# **insertStream**
> ApiResponseBoolean insertStream(referenceId, id, url, priorityLevel)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiException;
//import com.unified.music.api_client.ContentServicesApi;


ContentServicesApi apiInstance = new ContentServicesApi();
String referenceId = "referenceId_example"; // String | 
Long id = 789L; // Long | 
String url = "url_example"; // String | 
Integer priorityLevel = 56; // Integer | 
try {
    ApiResponseBoolean result = apiInstance.insertStream(referenceId, id, url, priorityLevel);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling ContentServicesApi#insertStream");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **id** | **Long**|  |
 **url** | **String**|  | [optional]
 **priorityLevel** | **Integer**|  | [optional]

### Return type

[**ApiResponseBoolean**](ApiResponseBoolean.md)

### Authorization

No authorization required

### HTTP request headers

 - **Content-Type**: application/x-www-form-urlencoded
 - **Accept**: application/json

<a name="insertTempPrompt"></a>
# **insertTempPrompt**
> ApiResponseApiTempFileHolder insertTempPrompt(referenceId, languageId, promptFile)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiException;
//import com.unified.music.api_client.ContentServicesApi;


ContentServicesApi apiInstance = new ContentServicesApi();
String referenceId = "referenceId_example"; // String | 
Long languageId = 789L; // Long | 
File promptFile = new File("/path/to/file.txt"); // File | 
try {
    ApiResponseApiTempFileHolder result = apiInstance.insertTempPrompt(referenceId, languageId, promptFile);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling ContentServicesApi#insertTempPrompt");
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

No authorization required

### HTTP request headers

 - **Content-Type**: multipart/form-data
 - **Accept**: application/json

<a name="insertTempPromptByChannelId"></a>
# **insertTempPromptByChannelId**
> ApiResponseApiTempFileHolder insertTempPromptByChannelId(referenceId, channelId, promptFile)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiException;
//import com.unified.music.api_client.ContentServicesApi;


ContentServicesApi apiInstance = new ContentServicesApi();
String referenceId = "referenceId_example"; // String | 
Long channelId = 789L; // Long | 
File promptFile = new File("/path/to/file.txt"); // File | 
try {
    ApiResponseApiTempFileHolder result = apiInstance.insertTempPromptByChannelId(referenceId, channelId, promptFile);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling ContentServicesApi#insertTempPromptByChannelId");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **channelId** | **Long**|  |
 **promptFile** | **File**|  | [optional]

### Return type

[**ApiResponseApiTempFileHolder**](ApiResponseApiTempFileHolder.md)

### Authorization

No authorization required

### HTTP request headers

 - **Content-Type**: multipart/form-data
 - **Accept**: application/json

<a name="insertTempPromptByPlaybackId"></a>
# **insertTempPromptByPlaybackId**
> ApiResponseApiTempFileHolder insertTempPromptByPlaybackId(referenceId, playbackId, promptFile)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiException;
//import com.unified.music.api_client.ContentServicesApi;


ContentServicesApi apiInstance = new ContentServicesApi();
String referenceId = "referenceId_example"; // String | 
Long playbackId = 789L; // Long | 
File promptFile = new File("/path/to/file.txt"); // File | 
try {
    ApiResponseApiTempFileHolder result = apiInstance.insertTempPromptByPlaybackId(referenceId, playbackId, promptFile);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling ContentServicesApi#insertTempPromptByPlaybackId");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **playbackId** | **Long**|  |
 **promptFile** | **File**|  | [optional]

### Return type

[**ApiResponseApiTempFileHolder**](ApiResponseApiTempFileHolder.md)

### Authorization

No authorization required

### HTTP request headers

 - **Content-Type**: multipart/form-data
 - **Accept**: application/json

<a name="insertTranslation"></a>
# **insertTranslation**
> ApiResponseBoolean insertTranslation(referenceId, id, name, languageId, promptFile)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiException;
//import com.unified.music.api_client.ContentServicesApi;


ContentServicesApi apiInstance = new ContentServicesApi();
String referenceId = "referenceId_example"; // String | 
Long id = 789L; // Long | 
String name = "name_example"; // String | 
Long languageId = 789L; // Long | 
File promptFile = new File("/path/to/file.txt"); // File | 
try {
    ApiResponseBoolean result = apiInstance.insertTranslation(referenceId, id, name, languageId, promptFile);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling ContentServicesApi#insertTranslation");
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

No authorization required

### HTTP request headers

 - **Content-Type**: multipart/form-data
 - **Accept**: application/json

<a name="offShelf"></a>
# **offShelf**
> ApiResponseBoolean offShelf(referenceId, id)

Remove a content from public download. However subscriber who have this song in the collection can still use the content.



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiException;
//import com.unified.music.api_client.ContentServicesApi;


ContentServicesApi apiInstance = new ContentServicesApi();
String referenceId = "referenceId_example"; // String | 
Long id = 789L; // Long | content ID to be off-shelf
try {
    ApiResponseBoolean result = apiInstance.offShelf(referenceId, id);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling ContentServicesApi#offShelf");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **id** | **Long**| content ID to be off-shelf |

### Return type

[**ApiResponseBoolean**](ApiResponseBoolean.md)

### Authorization

No authorization required

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a name="reject"></a>
# **reject**
> ApiResponseBoolean reject(referenceId, id, reviewedBy, comment)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiException;
//import com.unified.music.api_client.ContentServicesApi;


ContentServicesApi apiInstance = new ContentServicesApi();
String referenceId = "referenceId_example"; // String | 
Long id = 789L; // Long | 
String reviewedBy = "reviewedBy_example"; // String | 
String comment = "comment_example"; // String | 
try {
    ApiResponseBoolean result = apiInstance.reject(referenceId, id, reviewedBy, comment);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling ContentServicesApi#reject");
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

No authorization required

### HTTP request headers

 - **Content-Type**: application/x-www-form-urlencoded
 - **Accept**: application/json

<a name="reorderAll"></a>
# **reorderAll**
> ApiResponseBoolean reorderAll(referenceId, body)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiException;
//import com.unified.music.api_client.ContentServicesApi;


ContentServicesApi apiInstance = new ContentServicesApi();
String referenceId = "referenceId_example"; // String | 
List<Content> body = Arrays.asList(new Content()); // List<Content> | 
try {
    ApiResponseBoolean result = apiInstance.reorderAll(referenceId, body);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling ContentServicesApi#reorderAll");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **body** | [**List&lt;Content&gt;**](Content.md)|  | [optional]

### Return type

[**ApiResponseBoolean**](ApiResponseBoolean.md)

### Authorization

No authorization required

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json

<a name="reorderContentsInAlbum"></a>
# **reorderContentsInAlbum**
> ApiResponseBoolean reorderContentsInAlbum(referenceId, albumId, body, orderByDisplayPosition)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiException;
//import com.unified.music.api_client.ContentServicesApi;


ContentServicesApi apiInstance = new ContentServicesApi();
String referenceId = "referenceId_example"; // String | 
Long albumId = 789L; // Long | 
List<Content> body = Arrays.asList(new Content()); // List<Content> | 
Boolean orderByDisplayPosition = true; // Boolean | 
try {
    ApiResponseBoolean result = apiInstance.reorderContentsInAlbum(referenceId, albumId, body, orderByDisplayPosition);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling ContentServicesApi#reorderContentsInAlbum");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **albumId** | **Long**|  |
 **body** | [**List&lt;Content&gt;**](Content.md)|  | [optional]
 **orderByDisplayPosition** | **Boolean**|  | [optional]

### Return type

[**ApiResponseBoolean**](ApiResponseBoolean.md)

### Authorization

No authorization required

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json

<a name="reorderContentsInArtist"></a>
# **reorderContentsInArtist**
> ApiResponseBoolean reorderContentsInArtist(referenceId, artistId, body, orderByDisplayPosition)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiException;
//import com.unified.music.api_client.ContentServicesApi;


ContentServicesApi apiInstance = new ContentServicesApi();
String referenceId = "referenceId_example"; // String | 
Long artistId = 789L; // Long | 
List<Content> body = Arrays.asList(new Content()); // List<Content> | 
Boolean orderByDisplayPosition = true; // Boolean | 
try {
    ApiResponseBoolean result = apiInstance.reorderContentsInArtist(referenceId, artistId, body, orderByDisplayPosition);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling ContentServicesApi#reorderContentsInArtist");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **artistId** | **Long**|  |
 **body** | [**List&lt;Content&gt;**](Content.md)|  | [optional]
 **orderByDisplayPosition** | **Boolean**|  | [optional]

### Return type

[**ApiResponseBoolean**](ApiResponseBoolean.md)

### Authorization

No authorization required

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json

<a name="replaceWith"></a>
# **replaceWith**
> ApiResponseBoolean replaceWith(referenceId, id, newContentId)

Replace a old content with a new one. This replacement will happen in all subscriber&#39;s collection for all services



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiException;
//import com.unified.music.api_client.ContentServicesApi;


ContentServicesApi apiInstance = new ContentServicesApi();
String referenceId = "referenceId_example"; // String | 
Long id = 789L; // Long | content ID of old content to be replaced
Long newContentId = 789L; // Long | content ID of new content
try {
    ApiResponseBoolean result = apiInstance.replaceWith(referenceId, id, newContentId);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling ContentServicesApi#replaceWith");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **id** | **Long**| content ID of old content to be replaced |
 **newContentId** | **Long**| content ID of new content |

### Return type

[**ApiResponseBoolean**](ApiResponseBoolean.md)

### Authorization

No authorization required

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a name="transferMusicLabel"></a>
# **transferMusicLabel**
> ApiResponseBoolean transferMusicLabel(referenceId, id, newRecordLabelId)

Transfer a content to a new record label



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiException;
//import com.unified.music.api_client.ContentServicesApi;


ContentServicesApi apiInstance = new ContentServicesApi();
String referenceId = "referenceId_example"; // String | 
Long id = 789L; // Long | content ID of content to be transfer ownership
Long newRecordLabelId = 789L; // Long | Music Label ID
try {
    ApiResponseBoolean result = apiInstance.transferMusicLabel(referenceId, id, newRecordLabelId);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling ContentServicesApi#transferMusicLabel");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **id** | **Long**| content ID of content to be transfer ownership |
 **newRecordLabelId** | **Long**| Music Label ID |

### Return type

[**ApiResponseBoolean**](ApiResponseBoolean.md)

### Authorization

No authorization required

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a name="update"></a>
# **update**
> ApiResponseBoolean update(referenceId, targetId, id, name, comment, description, languageId, recommended, contentProviderId, releaseDate, deactivationDate, albumIds, isrcCode, genreIds, tagNames, artistIds, translationNames, channelIds, promptTempFileIds, promptPlaybackFileIds, promptPreviewFileIds, recordLabelId, approvedBy, lastModifiedBy, createdBy, version, editedContent, targetVersion, show)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiException;
//import com.unified.music.api_client.ContentServicesApi;


ContentServicesApi apiInstance = new ContentServicesApi();
String referenceId = "referenceId_example"; // String | 
Long targetId = 789L; // Long | Target ID to be updated
Long id = 789L; // Long | 
String name = "name_example"; // String | 
String comment = "comment_example"; // String | 
String description = "description_example"; // String | 
Long languageId = 789L; // Long | (Optional) Language ID to indicate the language of the content
Boolean recommended = true; // Boolean | 
Long contentProviderId = 789L; // Long | 
String releaseDate = "releaseDate_example"; // String | format: yyyy-MM-dd HH:mm:ss
String deactivationDate = "deactivationDate_example"; // String | format: yyyy-MM-dd HH:mm:ss
String albumIds = "albumIds_example"; // String | 
String isrcCode = "isrcCode_example"; // String | 
String genreIds = "genreIds_example"; // String | 
String tagNames = "tagNames_example"; // String | 
String artistIds = "artistIds_example"; // String | 
String translationNames = "translationNames_example"; // String | format is {languageId}:{translatedName},{languageId}:{translatedName},etc
String channelIds = "channelIds_example"; // String | format is {channeId},{channelId}
String promptTempFileIds = "promptTempFileIds_example"; // String | 
String promptPlaybackFileIds = "promptPlaybackFileIds_example"; // String | 
String promptPreviewFileIds = "promptPreviewFileIds_example"; // String | 
Long recordLabelId = 789L; // Long | 
String approvedBy = "approvedBy_example"; // String | 
String lastModifiedBy = "lastModifiedBy_example"; // String | 
String createdBy = "createdBy_example"; // String | 
Integer version = 56; // Integer | 
String editedContent = "editedContent_example"; // String | 
Integer targetVersion = 56; // Integer | 
Boolean show = true; // Boolean | 
try {
    ApiResponseBoolean result = apiInstance.update(referenceId, targetId, id, name, comment, description, languageId, recommended, contentProviderId, releaseDate, deactivationDate, albumIds, isrcCode, genreIds, tagNames, artistIds, translationNames, channelIds, promptTempFileIds, promptPlaybackFileIds, promptPreviewFileIds, recordLabelId, approvedBy, lastModifiedBy, createdBy, version, editedContent, targetVersion, show);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling ContentServicesApi#update");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **targetId** | **Long**| Target ID to be updated |
 **id** | **Long**|  | [optional]
 **name** | **String**|  | [optional]
 **comment** | **String**|  | [optional]
 **description** | **String**|  | [optional]
 **languageId** | **Long**| (Optional) Language ID to indicate the language of the content | [optional]
 **recommended** | **Boolean**|  | [optional]
 **contentProviderId** | **Long**|  | [optional]
 **releaseDate** | **String**| format: yyyy-MM-dd HH:mm:ss | [optional]
 **deactivationDate** | **String**| format: yyyy-MM-dd HH:mm:ss | [optional]
 **albumIds** | **String**|  | [optional]
 **isrcCode** | **String**|  | [optional]
 **genreIds** | **String**|  | [optional]
 **tagNames** | **String**|  | [optional]
 **artistIds** | **String**|  | [optional]
 **translationNames** | **String**| format is {languageId}:{translatedName},{languageId}:{translatedName},etc | [optional]
 **channelIds** | **String**| format is {channeId},{channelId} | [optional]
 **promptTempFileIds** | **String**|  | [optional]
 **promptPlaybackFileIds** | **String**|  | [optional]
 **promptPreviewFileIds** | **String**|  | [optional]
 **recordLabelId** | **Long**|  | [optional]
 **approvedBy** | **String**|  | [optional]
 **lastModifiedBy** | **String**|  | [optional]
 **createdBy** | **String**|  | [optional]
 **version** | **Integer**|  | [optional]
 **editedContent** | **String**|  | [optional]
 **targetVersion** | **Integer**|  | [optional]
 **show** | **Boolean**|  | [optional]

### Return type

[**ApiResponseBoolean**](ApiResponseBoolean.md)

### Authorization

No authorization required

### HTTP request headers

 - **Content-Type**: application/x-www-form-urlencoded
 - **Accept**: application/json

<a name="updatePlayback"></a>
# **updatePlayback**
> ApiResponseBoolean updatePlayback(referenceId, id, playbackId, priorityLevel)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiException;
//import com.unified.music.api_client.ContentServicesApi;


ContentServicesApi apiInstance = new ContentServicesApi();
String referenceId = "referenceId_example"; // String | 
Long id = 789L; // Long | 
Long playbackId = 789L; // Long | 
Integer priorityLevel = 56; // Integer | 
try {
    ApiResponseBoolean result = apiInstance.updatePlayback(referenceId, id, playbackId, priorityLevel);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling ContentServicesApi#updatePlayback");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **id** | **Long**|  |
 **playbackId** | **Long**|  |
 **priorityLevel** | **Integer**|  | [optional]

### Return type

[**ApiResponseBoolean**](ApiResponseBoolean.md)

### Authorization

No authorization required

### HTTP request headers

 - **Content-Type**: application/x-www-form-urlencoded
 - **Accept**: application/json

<a name="updateService"></a>
# **updateService**
> ApiResponseBoolean updateService(referenceId, id, serviceCode, targetVersion, giftAllowed, charged, renewable, redemptionPoint, downloadPriceId, renewalPriceId, dayLifecycle, renewalDayLifecycle, dayLifecycleUnit, renewalDayLifecycleUnit)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiException;
//import com.unified.music.api_client.ContentServicesApi;


ContentServicesApi apiInstance = new ContentServicesApi();
String referenceId = "referenceId_example"; // String | 
Long id = 789L; // Long | 
String serviceCode = "serviceCode_example"; // String | 
Integer targetVersion = 56; // Integer | 
Boolean giftAllowed = true; // Boolean | 
Boolean charged = true; // Boolean | 
Boolean renewable = true; // Boolean | 
Integer redemptionPoint = 56; // Integer | 
Long downloadPriceId = 789L; // Long | 
Long renewalPriceId = 789L; // Long | 
Integer dayLifecycle = 56; // Integer | 
Integer renewalDayLifecycle = 56; // Integer | 
String dayLifecycleUnit = "dayLifecycleUnit_example"; // String | 
String renewalDayLifecycleUnit = "renewalDayLifecycleUnit_example"; // String | 
try {
    ApiResponseBoolean result = apiInstance.updateService(referenceId, id, serviceCode, targetVersion, giftAllowed, charged, renewable, redemptionPoint, downloadPriceId, renewalPriceId, dayLifecycle, renewalDayLifecycle, dayLifecycleUnit, renewalDayLifecycleUnit);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling ContentServicesApi#updateService");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **id** | **Long**|  |
 **serviceCode** | **String**|  |
 **targetVersion** | **Integer**|  | [optional]
 **giftAllowed** | **Boolean**|  | [optional] [default to true]
 **charged** | **Boolean**|  | [optional] [default to true]
 **renewable** | **Boolean**|  | [optional] [default to true]
 **redemptionPoint** | **Integer**|  | [optional]
 **downloadPriceId** | **Long**|  | [optional]
 **renewalPriceId** | **Long**|  | [optional]
 **dayLifecycle** | **Integer**|  | [optional]
 **renewalDayLifecycle** | **Integer**|  | [optional]
 **dayLifecycleUnit** | **String**|  | [optional]
 **renewalDayLifecycleUnit** | **String**|  | [optional]

### Return type

[**ApiResponseBoolean**](ApiResponseBoolean.md)

### Authorization

No authorization required

### HTTP request headers

 - **Content-Type**: application/x-www-form-urlencoded
 - **Accept**: application/json

<a name="updateStream"></a>
# **updateStream**
> ApiResponseBoolean updateStream(referenceId, id, streamId, priorityLevel)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiException;
//import com.unified.music.api_client.ContentServicesApi;


ContentServicesApi apiInstance = new ContentServicesApi();
String referenceId = "referenceId_example"; // String | 
Long id = 789L; // Long | 
Long streamId = 789L; // Long | 
Integer priorityLevel = 56; // Integer | 
try {
    ApiResponseBoolean result = apiInstance.updateStream(referenceId, id, streamId, priorityLevel);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling ContentServicesApi#updateStream");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **id** | **Long**|  |
 **streamId** | **Long**|  |
 **priorityLevel** | **Integer**|  | [optional]

### Return type

[**ApiResponseBoolean**](ApiResponseBoolean.md)

### Authorization

No authorization required

### HTTP request headers

 - **Content-Type**: application/x-www-form-urlencoded
 - **Accept**: application/json

<a name="updateTranslation"></a>
# **updateTranslation**
> ApiResponseBoolean updateTranslation(referenceId, id, translationId, name, promptFile)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiException;
//import com.unified.music.api_client.ContentServicesApi;


ContentServicesApi apiInstance = new ContentServicesApi();
String referenceId = "referenceId_example"; // String | 
Long id = 789L; // Long | 
Long translationId = 789L; // Long | 
String name = "name_example"; // String | 
File promptFile = new File("/path/to/file.txt"); // File | 
try {
    ApiResponseBoolean result = apiInstance.updateTranslation(referenceId, id, translationId, name, promptFile);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling ContentServicesApi#updateTranslation");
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

No authorization required

### HTTP request headers

 - **Content-Type**: multipart/form-data
 - **Accept**: application/json

<a name="validateAlbumIds"></a>
# **validateAlbumIds**
> ApiResponseBoolean validateAlbumIds(referenceId, albumIds)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiException;
//import com.unified.music.api_client.ContentServicesApi;


ContentServicesApi apiInstance = new ContentServicesApi();
String referenceId = "referenceId_example"; // String | 
String albumIds = "albumIds_example"; // String | 
try {
    ApiResponseBoolean result = apiInstance.validateAlbumIds(referenceId, albumIds);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling ContentServicesApi#validateAlbumIds");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **albumIds** | **String**|  | [optional]

### Return type

[**ApiResponseBoolean**](ApiResponseBoolean.md)

### Authorization

No authorization required

### HTTP request headers

 - **Content-Type**: application/x-www-form-urlencoded
 - **Accept**: application/json

<a name="validateArtistIds"></a>
# **validateArtistIds**
> ApiResponseBoolean validateArtistIds(referenceId, artistIds)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiException;
//import com.unified.music.api_client.ContentServicesApi;


ContentServicesApi apiInstance = new ContentServicesApi();
String referenceId = "referenceId_example"; // String | 
String artistIds = "artistIds_example"; // String | 
try {
    ApiResponseBoolean result = apiInstance.validateArtistIds(referenceId, artistIds);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling ContentServicesApi#validateArtistIds");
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

No authorization required

### HTTP request headers

 - **Content-Type**: application/x-www-form-urlencoded
 - **Accept**: application/json

<a name="validateContentProviderId"></a>
# **validateContentProviderId**
> ApiResponseBoolean validateContentProviderId(referenceId, contentProviderId)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiException;
//import com.unified.music.api_client.ContentServicesApi;


ContentServicesApi apiInstance = new ContentServicesApi();
String referenceId = "referenceId_example"; // String | 
Long contentProviderId = 789L; // Long | 
try {
    ApiResponseBoolean result = apiInstance.validateContentProviderId(referenceId, contentProviderId);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling ContentServicesApi#validateContentProviderId");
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

No authorization required

### HTTP request headers

 - **Content-Type**: application/x-www-form-urlencoded
 - **Accept**: application/json

<a name="validateDeactivationDate"></a>
# **validateDeactivationDate**
> ApiResponseBoolean validateDeactivationDate(referenceId, deactivationDate)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiException;
//import com.unified.music.api_client.ContentServicesApi;


ContentServicesApi apiInstance = new ContentServicesApi();
String referenceId = "referenceId_example"; // String | 
String deactivationDate = "deactivationDate_example"; // String | format: yyyy-MM-dd
try {
    ApiResponseBoolean result = apiInstance.validateDeactivationDate(referenceId, deactivationDate);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling ContentServicesApi#validateDeactivationDate");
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

No authorization required

### HTTP request headers

 - **Content-Type**: application/x-www-form-urlencoded
 - **Accept**: application/json

<a name="validateGenreIds"></a>
# **validateGenreIds**
> ApiResponseBoolean validateGenreIds(referenceId, genreIds)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiException;
//import com.unified.music.api_client.ContentServicesApi;


ContentServicesApi apiInstance = new ContentServicesApi();
String referenceId = "referenceId_example"; // String | 
String genreIds = "genreIds_example"; // String | 
try {
    ApiResponseBoolean result = apiInstance.validateGenreIds(referenceId, genreIds);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling ContentServicesApi#validateGenreIds");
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

No authorization required

### HTTP request headers

 - **Content-Type**: application/x-www-form-urlencoded
 - **Accept**: application/json

<a name="validateId"></a>
# **validateId**
> ApiResponseBoolean validateId(referenceId, id)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiException;
//import com.unified.music.api_client.ContentServicesApi;


ContentServicesApi apiInstance = new ContentServicesApi();
String referenceId = "referenceId_example"; // String | 
Long id = 789L; // Long | 
try {
    ApiResponseBoolean result = apiInstance.validateId(referenceId, id);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling ContentServicesApi#validateId");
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

No authorization required

### HTTP request headers

 - **Content-Type**: application/x-www-form-urlencoded
 - **Accept**: application/json

<a name="validateInsertTempPrompt"></a>
# **validateInsertTempPrompt**
> ApiResponseBoolean validateInsertTempPrompt(referenceId, languageId, promptFile)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiException;
//import com.unified.music.api_client.ContentServicesApi;


ContentServicesApi apiInstance = new ContentServicesApi();
String referenceId = "referenceId_example"; // String | 
Long languageId = 789L; // Long | 
File promptFile = new File("/path/to/file.txt"); // File | 
try {
    ApiResponseBoolean result = apiInstance.validateInsertTempPrompt(referenceId, languageId, promptFile);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling ContentServicesApi#validateInsertTempPrompt");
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

No authorization required

### HTTP request headers

 - **Content-Type**: multipart/form-data
 - **Accept**: application/json

<a name="validateInsertTempPromptByChannelId"></a>
# **validateInsertTempPromptByChannelId**
> ApiResponseBoolean validateInsertTempPromptByChannelId(referenceId, channelId, promptFile)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiException;
//import com.unified.music.api_client.ContentServicesApi;


ContentServicesApi apiInstance = new ContentServicesApi();
String referenceId = "referenceId_example"; // String | 
Long channelId = 789L; // Long | 
File promptFile = new File("/path/to/file.txt"); // File | 
try {
    ApiResponseBoolean result = apiInstance.validateInsertTempPromptByChannelId(referenceId, channelId, promptFile);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling ContentServicesApi#validateInsertTempPromptByChannelId");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **channelId** | **Long**|  |
 **promptFile** | **File**|  | [optional]

### Return type

[**ApiResponseBoolean**](ApiResponseBoolean.md)

### Authorization

No authorization required

### HTTP request headers

 - **Content-Type**: multipart/form-data
 - **Accept**: application/json

<a name="validateInsertTempPromptByPlaybackId"></a>
# **validateInsertTempPromptByPlaybackId**
> ApiResponseBoolean validateInsertTempPromptByPlaybackId(referenceId, playbackId, promptFile)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiException;
//import com.unified.music.api_client.ContentServicesApi;


ContentServicesApi apiInstance = new ContentServicesApi();
String referenceId = "referenceId_example"; // String | 
Long playbackId = 789L; // Long | 
File promptFile = new File("/path/to/file.txt"); // File | 
try {
    ApiResponseBoolean result = apiInstance.validateInsertTempPromptByPlaybackId(referenceId, playbackId, promptFile);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling ContentServicesApi#validateInsertTempPromptByPlaybackId");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **playbackId** | **Long**|  |
 **promptFile** | **File**|  | [optional]

### Return type

[**ApiResponseBoolean**](ApiResponseBoolean.md)

### Authorization

No authorization required

### HTTP request headers

 - **Content-Type**: multipart/form-data
 - **Accept**: application/json

<a name="validateIsExistApprovedAndEditedResult"></a>
# **validateIsExistApprovedAndEditedResult**
> ApiResponseBoolean validateIsExistApprovedAndEditedResult(referenceId, id)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiException;
//import com.unified.music.api_client.ContentServicesApi;


ContentServicesApi apiInstance = new ContentServicesApi();
String referenceId = "referenceId_example"; // String | 
Long id = 789L; // Long | check contentId
try {
    ApiResponseBoolean result = apiInstance.validateIsExistApprovedAndEditedResult(referenceId, id);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling ContentServicesApi#validateIsExistApprovedAndEditedResult");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **id** | **Long**| check contentId |

### Return type

[**ApiResponseBoolean**](ApiResponseBoolean.md)

### Authorization

No authorization required

### HTTP request headers

 - **Content-Type**: application/x-www-form-urlencoded
 - **Accept**: application/json

<a name="validateIsrcCode"></a>
# **validateIsrcCode**
> ApiResponseBoolean validateIsrcCode(referenceId, isrcCode)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiException;
//import com.unified.music.api_client.ContentServicesApi;


ContentServicesApi apiInstance = new ContentServicesApi();
String referenceId = "referenceId_example"; // String | 
String isrcCode = "isrcCode_example"; // String | 
try {
    ApiResponseBoolean result = apiInstance.validateIsrcCode(referenceId, isrcCode);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling ContentServicesApi#validateIsrcCode");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **isrcCode** | **String**|  | [optional]

### Return type

[**ApiResponseBoolean**](ApiResponseBoolean.md)

### Authorization

No authorization required

### HTTP request headers

 - **Content-Type**: application/x-www-form-urlencoded
 - **Accept**: application/json

<a name="validateLanguageId"></a>
# **validateLanguageId**
> ApiResponseBoolean validateLanguageId(referenceId, languageId)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiException;
//import com.unified.music.api_client.ContentServicesApi;


ContentServicesApi apiInstance = new ContentServicesApi();
String referenceId = "referenceId_example"; // String | 
Long languageId = 789L; // Long | 
try {
    ApiResponseBoolean result = apiInstance.validateLanguageId(referenceId, languageId);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling ContentServicesApi#validateLanguageId");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **languageId** | **Long**|  | [optional]

### Return type

[**ApiResponseBoolean**](ApiResponseBoolean.md)

### Authorization

No authorization required

### HTTP request headers

 - **Content-Type**: application/x-www-form-urlencoded
 - **Accept**: application/json

<a name="validateName"></a>
# **validateName**
> ApiResponseBoolean validateName(referenceId, name, excludeId, artistIds)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiException;
//import com.unified.music.api_client.ContentServicesApi;


ContentServicesApi apiInstance = new ContentServicesApi();
String referenceId = "referenceId_example"; // String | 
String name = "name_example"; // String | 
Long excludeId = 789L; // Long | 
String artistIds = "artistIds_example"; // String | 
try {
    ApiResponseBoolean result = apiInstance.validateName(referenceId, name, excludeId, artistIds);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling ContentServicesApi#validateName");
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

No authorization required

### HTTP request headers

 - **Content-Type**: application/x-www-form-urlencoded
 - **Accept**: application/json

<a name="validatePlaybackFile"></a>
# **validatePlaybackFile**
> ApiResponseBoolean validatePlaybackFile(referenceId, id, file)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiException;
//import com.unified.music.api_client.ContentServicesApi;


ContentServicesApi apiInstance = new ContentServicesApi();
String referenceId = "referenceId_example"; // String | 
Long id = 789L; // Long | 
File file = new File("/path/to/file.txt"); // File | 
try {
    ApiResponseBoolean result = apiInstance.validatePlaybackFile(referenceId, id, file);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling ContentServicesApi#validatePlaybackFile");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **id** | **Long**|  |
 **file** | **File**|  | [optional]

### Return type

[**ApiResponseBoolean**](ApiResponseBoolean.md)

### Authorization

No authorization required

### HTTP request headers

 - **Content-Type**: multipart/form-data
 - **Accept**: application/json

<a name="validatePreviewChannelId"></a>
# **validatePreviewChannelId**
> ApiResponseBoolean validatePreviewChannelId(referenceId, id, channelId)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiException;
//import com.unified.music.api_client.ContentServicesApi;


ContentServicesApi apiInstance = new ContentServicesApi();
String referenceId = "referenceId_example"; // String | 
Long id = 789L; // Long | 
Integer channelId = 56; // Integer | 
try {
    ApiResponseBoolean result = apiInstance.validatePreviewChannelId(referenceId, id, channelId);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling ContentServicesApi#validatePreviewChannelId");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **id** | **Long**|  |
 **channelId** | **Integer**|  | [optional]

### Return type

[**ApiResponseBoolean**](ApiResponseBoolean.md)

### Authorization

No authorization required

### HTTP request headers

 - **Content-Type**: application/x-www-form-urlencoded
 - **Accept**: application/json

<a name="validatePreviewFile"></a>
# **validatePreviewFile**
> ApiResponseBoolean validatePreviewFile(referenceId, id, file)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiException;
//import com.unified.music.api_client.ContentServicesApi;


ContentServicesApi apiInstance = new ContentServicesApi();
String referenceId = "referenceId_example"; // String | 
Long id = 789L; // Long | 
File file = new File("/path/to/file.txt"); // File | 
try {
    ApiResponseBoolean result = apiInstance.validatePreviewFile(referenceId, id, file);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling ContentServicesApi#validatePreviewFile");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **id** | **Long**|  |
 **file** | **File**|  | [optional]

### Return type

[**ApiResponseBoolean**](ApiResponseBoolean.md)

### Authorization

No authorization required

### HTTP request headers

 - **Content-Type**: multipart/form-data
 - **Accept**: application/json

<a name="validateRecordLabelId"></a>
# **validateRecordLabelId**
> ApiResponseBoolean validateRecordLabelId(referenceId, recordLabelId)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiException;
//import com.unified.music.api_client.ContentServicesApi;


ContentServicesApi apiInstance = new ContentServicesApi();
String referenceId = "referenceId_example"; // String | 
Long recordLabelId = 789L; // Long | 
try {
    ApiResponseBoolean result = apiInstance.validateRecordLabelId(referenceId, recordLabelId);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling ContentServicesApi#validateRecordLabelId");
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

No authorization required

### HTTP request headers

 - **Content-Type**: application/x-www-form-urlencoded
 - **Accept**: application/json

<a name="validateReleaseDate"></a>
# **validateReleaseDate**
> ApiResponseBoolean validateReleaseDate(referenceId, releaseDate)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiException;
//import com.unified.music.api_client.ContentServicesApi;


ContentServicesApi apiInstance = new ContentServicesApi();
String referenceId = "referenceId_example"; // String | 
String releaseDate = "releaseDate_example"; // String | format: yyyy-MM-dd
try {
    ApiResponseBoolean result = apiInstance.validateReleaseDate(referenceId, releaseDate);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling ContentServicesApi#validateReleaseDate");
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

No authorization required

### HTTP request headers

 - **Content-Type**: application/x-www-form-urlencoded
 - **Accept**: application/json

<a name="validateServiceDownloadPriceId"></a>
# **validateServiceDownloadPriceId**
> ApiResponseBoolean validateServiceDownloadPriceId(referenceId, id, serviceCode, downloadPriceId)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiException;
//import com.unified.music.api_client.ContentServicesApi;


ContentServicesApi apiInstance = new ContentServicesApi();
String referenceId = "referenceId_example"; // String | 
Long id = 789L; // Long | 
String serviceCode = "serviceCode_example"; // String | 
Long downloadPriceId = 789L; // Long | 
try {
    ApiResponseBoolean result = apiInstance.validateServiceDownloadPriceId(referenceId, id, serviceCode, downloadPriceId);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling ContentServicesApi#validateServiceDownloadPriceId");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **id** | **Long**|  |
 **serviceCode** | **String**|  |
 **downloadPriceId** | **Long**|  | [optional]

### Return type

[**ApiResponseBoolean**](ApiResponseBoolean.md)

### Authorization

No authorization required

### HTTP request headers

 - **Content-Type**: application/x-www-form-urlencoded
 - **Accept**: application/json

<a name="validateServiceRenewalPriceId"></a>
# **validateServiceRenewalPriceId**
> ApiResponseBoolean validateServiceRenewalPriceId(referenceId, id, serviceCode, renewalPriceId)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiException;
//import com.unified.music.api_client.ContentServicesApi;


ContentServicesApi apiInstance = new ContentServicesApi();
String referenceId = "referenceId_example"; // String | 
Long id = 789L; // Long | 
String serviceCode = "serviceCode_example"; // String | 
Long renewalPriceId = 789L; // Long | 
try {
    ApiResponseBoolean result = apiInstance.validateServiceRenewalPriceId(referenceId, id, serviceCode, renewalPriceId);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling ContentServicesApi#validateServiceRenewalPriceId");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **id** | **Long**|  |
 **serviceCode** | **String**|  |
 **renewalPriceId** | **Long**|  | [optional]

### Return type

[**ApiResponseBoolean**](ApiResponseBoolean.md)

### Authorization

No authorization required

### HTTP request headers

 - **Content-Type**: application/x-www-form-urlencoded
 - **Accept**: application/json

<a name="validateStreamUrl"></a>
# **validateStreamUrl**
> ApiResponseBoolean validateStreamUrl(referenceId, id, url)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiException;
//import com.unified.music.api_client.ContentServicesApi;


ContentServicesApi apiInstance = new ContentServicesApi();
String referenceId = "referenceId_example"; // String | 
Long id = 789L; // Long | 
String url = "url_example"; // String | 
try {
    ApiResponseBoolean result = apiInstance.validateStreamUrl(referenceId, id, url);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling ContentServicesApi#validateStreamUrl");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **id** | **Long**|  |
 **url** | **String**|  | [optional]

### Return type

[**ApiResponseBoolean**](ApiResponseBoolean.md)

### Authorization

No authorization required

### HTTP request headers

 - **Content-Type**: application/x-www-form-urlencoded
 - **Accept**: application/json

<a name="validateTagNames"></a>
# **validateTagNames**
> ApiResponseBoolean validateTagNames(referenceId, tagNames)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiException;
//import com.unified.music.api_client.ContentServicesApi;


ContentServicesApi apiInstance = new ContentServicesApi();
String referenceId = "referenceId_example"; // String | 
String tagNames = "tagNames_example"; // String | 
try {
    ApiResponseBoolean result = apiInstance.validateTagNames(referenceId, tagNames);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling ContentServicesApi#validateTagNames");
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

No authorization required

### HTTP request headers

 - **Content-Type**: application/x-www-form-urlencoded
 - **Accept**: application/json

<a name="validateTranslationLanguageId"></a>
# **validateTranslationLanguageId**
> ApiResponseBoolean validateTranslationLanguageId(referenceId, id, languageId)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiException;
//import com.unified.music.api_client.ContentServicesApi;


ContentServicesApi apiInstance = new ContentServicesApi();
String referenceId = "referenceId_example"; // String | 
Long id = 789L; // Long | 
Long languageId = 789L; // Long | 
try {
    ApiResponseBoolean result = apiInstance.validateTranslationLanguageId(referenceId, id, languageId);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling ContentServicesApi#validateTranslationLanguageId");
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

No authorization required

### HTTP request headers

 - **Content-Type**: application/x-www-form-urlencoded
 - **Accept**: application/json

<a name="validateTranslationName"></a>
# **validateTranslationName**
> ApiResponseBoolean validateTranslationName(referenceId, id, name)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiException;
//import com.unified.music.api_client.ContentServicesApi;


ContentServicesApi apiInstance = new ContentServicesApi();
String referenceId = "referenceId_example"; // String | 
Long id = 789L; // Long | 
String name = "name_example"; // String | 
try {
    ApiResponseBoolean result = apiInstance.validateTranslationName(referenceId, id, name);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling ContentServicesApi#validateTranslationName");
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

No authorization required

### HTTP request headers

 - **Content-Type**: application/x-www-form-urlencoded
 - **Accept**: application/json

<a name="validateTranslationNames"></a>
# **validateTranslationNames**
> ApiResponseBoolean validateTranslationNames(referenceId, translationNames)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiException;
//import com.unified.music.api_client.ContentServicesApi;


ContentServicesApi apiInstance = new ContentServicesApi();
String referenceId = "referenceId_example"; // String | 
String translationNames = "translationNames_example"; // String | 
try {
    ApiResponseBoolean result = apiInstance.validateTranslationNames(referenceId, translationNames);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling ContentServicesApi#validateTranslationNames");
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

No authorization required

### HTTP request headers

 - **Content-Type**: application/x-www-form-urlencoded
 - **Accept**: application/json

<a name="validateTranslationPromptFile"></a>
# **validateTranslationPromptFile**
> ApiResponseBoolean validateTranslationPromptFile(referenceId, id, promptFile)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiException;
//import com.unified.music.api_client.ContentServicesApi;


ContentServicesApi apiInstance = new ContentServicesApi();
String referenceId = "referenceId_example"; // String | 
Long id = 789L; // Long | 
File promptFile = new File("/path/to/file.txt"); // File | 
try {
    ApiResponseBoolean result = apiInstance.validateTranslationPromptFile(referenceId, id, promptFile);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling ContentServicesApi#validateTranslationPromptFile");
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

No authorization required

### HTTP request headers

 - **Content-Type**: multipart/form-data
 - **Accept**: application/json

