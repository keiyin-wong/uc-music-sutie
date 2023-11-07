# FeaturedArtistServicesApi

All URIs are relative to *http://localhost/music-suite*

Method | HTTP request | Description
------------- | ------------- | -------------
[**getAll**](FeaturedArtistServicesApi.md#getAll) | **GET** /featured/artist/all | 
[**reorderAll**](FeaturedArtistServicesApi.md#reorderAll) | **POST** /featured/artist/all/reorder | 


<a name="getAll"></a>
# **getAll**
> ApiResponseApiPaginationArtist getAll(referenceId, pageNumber, pageSize, orderedOnly, orderByDisplayPosition)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiException;
//import com.unified.music.api_client.FeaturedArtistServicesApi;


FeaturedArtistServicesApi apiInstance = new FeaturedArtistServicesApi();
String referenceId = "referenceId_example"; // String | 
Integer pageNumber = 56; // Integer | 
Integer pageSize = 56; // Integer | 
Boolean orderedOnly = true; // Boolean | 
Boolean orderByDisplayPosition = true; // Boolean | 
try {
    ApiResponseApiPaginationArtist result = apiInstance.getAll(referenceId, pageNumber, pageSize, orderedOnly, orderByDisplayPosition);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling FeaturedArtistServicesApi#getAll");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **pageNumber** | **Integer**|  | [optional]
 **pageSize** | **Integer**|  | [optional]
 **orderedOnly** | **Boolean**|  | [optional]
 **orderByDisplayPosition** | **Boolean**|  | [optional]

### Return type

[**ApiResponseApiPaginationArtist**](ApiResponseApiPaginationArtist.md)

### Authorization

No authorization required

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a name="reorderAll"></a>
# **reorderAll**
> ApiResponseBoolean reorderAll(referenceId, languageId, body)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiException;
//import com.unified.music.api_client.FeaturedArtistServicesApi;


FeaturedArtistServicesApi apiInstance = new FeaturedArtistServicesApi();
String referenceId = "referenceId_example"; // String | 
Long languageId = 789L; // Long | Language ID of language re-order artist
List<Artist> body = Arrays.asList(new Artist()); // List<Artist> | 
try {
    ApiResponseBoolean result = apiInstance.reorderAll(referenceId, languageId, body);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling FeaturedArtistServicesApi#reorderAll");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **languageId** | **Long**| Language ID of language re-order artist |
 **body** | [**List&lt;Artist&gt;**](Artist.md)|  | [optional]

### Return type

[**ApiResponseBoolean**](ApiResponseBoolean.md)

### Authorization

No authorization required

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json

