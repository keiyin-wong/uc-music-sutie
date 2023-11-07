# FeaturedArtistServicesApi

All URIs are relative to *http://localhost/music-suite*

Method | HTTP request | Description
------------- | ------------- | -------------
[**getAll**](FeaturedArtistServicesApi.md#getAll) | **GET** /featured/artist/all | 
[**reorderAll**](FeaturedArtistServicesApi.md#reorderAll) | **POST** /featured/artist/all/reorder | 


<a name="getAll"></a>
# **getAll**
> ApiResponseApiPaginationArtist getAll(referenceId, pageNumber, pageSize, orderedOnly, orderByDisplayPosition, publishedOnly)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiClient;
//import com.unified.api_client.invoker.ApiException;
//import com.unified.api_client.invoker.Configuration;
//import com.unified.api_client.invoker.auth.*;
//import com.unified.music.api_client.FeaturedArtistServicesApi;

ApiClient defaultClient = Configuration.getDefaultApiClient();

// Configure API key authorization: bearerToken
ApiKeyAuth bearerToken = (ApiKeyAuth) defaultClient.getAuthentication("bearerToken");
bearerToken.setApiKey("YOUR API KEY");
// Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
//bearerToken.setApiKeyPrefix("Token");

FeaturedArtistServicesApi apiInstance = new FeaturedArtistServicesApi();
String referenceId = "referenceId_example"; // String | 
Integer pageNumber = 56; // Integer | 
Integer pageSize = 56; // Integer | 
Boolean orderedOnly = true; // Boolean | 
Boolean orderByDisplayPosition = true; // Boolean | 
Boolean publishedOnly = true; // Boolean | if the result shall only show published content.
try {
    ApiResponseApiPaginationArtist result = apiInstance.getAll(referenceId, pageNumber, pageSize, orderedOnly, orderByDisplayPosition, publishedOnly);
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
 **publishedOnly** | **Boolean**| if the result shall only show published content. | [optional] [default to true]

### Return type

[**ApiResponseApiPaginationArtist**](ApiResponseApiPaginationArtist.md)

### Authorization

[bearerToken](../README.md#bearerToken)

### HTTP request headers

 - **Content-Type**: Not defined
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
//import com.unified.music.api_client.FeaturedArtistServicesApi;

ApiClient defaultClient = Configuration.getDefaultApiClient();

// Configure API key authorization: bearerToken
ApiKeyAuth bearerToken = (ApiKeyAuth) defaultClient.getAuthentication("bearerToken");
bearerToken.setApiKey("YOUR API KEY");
// Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
//bearerToken.setApiKeyPrefix("Token");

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

[bearerToken](../README.md#bearerToken)

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json

