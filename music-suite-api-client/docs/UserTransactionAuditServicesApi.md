# UserTransactionAuditServicesApi

All URIs are relative to *http://localhost/music-suite*

Method | HTTP request | Description
------------- | ------------- | -------------
[**getCustomerServiceForms**](UserTransactionAuditServicesApi.md#getCustomerServiceForms) | **GET** /user-transaction-audit/form-field | 
[**getFiltered**](UserTransactionAuditServicesApi.md#getFiltered) | **GET** /user-transaction-audit/filter-event-history | Filter UserTransactionAudit by MSISDN, startDate, endDate(optional), paginationBeanParam, sortingOrder(optional, default&#x3D;asc)
[**getFilteredCollection**](UserTransactionAuditServicesApi.md#getFilteredCollection) | **GET** /user-transaction-audit/filter-album-details | List all songs in subscriber&#39;s collections for a given service


<a name="getCustomerServiceForms"></a>
# **getCustomerServiceForms**
> Map&lt;String, Object&gt; getCustomerServiceForms()



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiClient;
//import com.unified.api_client.invoker.ApiException;
//import com.unified.api_client.invoker.Configuration;
//import com.unified.api_client.invoker.auth.*;
//import com.unified.music.api_client.UserTransactionAuditServicesApi;

ApiClient defaultClient = Configuration.getDefaultApiClient();

// Configure API key authorization: bearerToken
ApiKeyAuth bearerToken = (ApiKeyAuth) defaultClient.getAuthentication("bearerToken");
bearerToken.setApiKey("YOUR API KEY");
// Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
//bearerToken.setApiKeyPrefix("Token");

UserTransactionAuditServicesApi apiInstance = new UserTransactionAuditServicesApi();
try {
    Map<String, Object> result = apiInstance.getCustomerServiceForms();
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling UserTransactionAuditServicesApi#getCustomerServiceForms");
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

<a name="getFiltered"></a>
# **getFiltered**
> ApiResponseApiPaginationUserTransactionAudit getFiltered(referenceId, profileMsisdn, startDate, endDate, pageNumber, pageSize, sortByAscOrder, keyword)

Filter UserTransactionAudit by MSISDN, startDate, endDate(optional), paginationBeanParam, sortingOrder(optional, default&#x3D;asc)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiClient;
//import com.unified.api_client.invoker.ApiException;
//import com.unified.api_client.invoker.Configuration;
//import com.unified.api_client.invoker.auth.*;
//import com.unified.music.api_client.UserTransactionAuditServicesApi;

ApiClient defaultClient = Configuration.getDefaultApiClient();

// Configure API key authorization: bearerToken
ApiKeyAuth bearerToken = (ApiKeyAuth) defaultClient.getAuthentication("bearerToken");
bearerToken.setApiKey("YOUR API KEY");
// Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
//bearerToken.setApiKeyPrefix("Token");

UserTransactionAuditServicesApi apiInstance = new UserTransactionAuditServicesApi();
String referenceId = "referenceId_example"; // String | ID for tracing and troubleshooting purposes
String profileMsisdn = " "; // String | Mobile Phone Number
String startDate = "startDate_example"; // String | Starting date to query from (format: yyyy-MM-dd)
String endDate = "endDate_example"; // String | Ending date to query to (format: yyyy-MM-dd)
Integer pageNumber = 56; // Integer | 
Integer pageSize = 56; // Integer | 
Boolean sortByAscOrder = false; // Boolean | Sort the list by Ascending or Descending order by transaction_date
String keyword = "keyword_example"; // String | Find row based on typed keyword
try {
    ApiResponseApiPaginationUserTransactionAudit result = apiInstance.getFiltered(referenceId, profileMsisdn, startDate, endDate, pageNumber, pageSize, sortByAscOrder, keyword);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling UserTransactionAuditServicesApi#getFiltered");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**| ID for tracing and troubleshooting purposes |
 **profileMsisdn** | **String**| Mobile Phone Number | [default to  ]
 **startDate** | **String**| Starting date to query from (format: yyyy-MM-dd) |
 **endDate** | **String**| Ending date to query to (format: yyyy-MM-dd) | [optional]
 **pageNumber** | **Integer**|  | [optional]
 **pageSize** | **Integer**|  | [optional]
 **sortByAscOrder** | **Boolean**| Sort the list by Ascending or Descending order by transaction_date | [optional] [default to false]
 **keyword** | **String**| Find row based on typed keyword | [optional]

### Return type

[**ApiResponseApiPaginationUserTransactionAudit**](ApiResponseApiPaginationUserTransactionAudit.md)

### Authorization

[bearerToken](../README.md#bearerToken)

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a name="getFilteredCollection"></a>
# **getFilteredCollection**
> ApiResponseApiPaginationCollection getFilteredCollection(referenceId, serviceCode, msisdn, keyword, pageNumber, pageSize, sortByAscOrder, startDate, endDate)

List all songs in subscriber&#39;s collections for a given service



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiClient;
//import com.unified.api_client.invoker.ApiException;
//import com.unified.api_client.invoker.Configuration;
//import com.unified.api_client.invoker.auth.*;
//import com.unified.music.api_client.UserTransactionAuditServicesApi;

ApiClient defaultClient = Configuration.getDefaultApiClient();

// Configure API key authorization: bearerToken
ApiKeyAuth bearerToken = (ApiKeyAuth) defaultClient.getAuthentication("bearerToken");
bearerToken.setApiKey("YOUR API KEY");
// Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
//bearerToken.setApiKeyPrefix("Token");

UserTransactionAuditServicesApi apiInstance = new UserTransactionAuditServicesApi();
String referenceId = "referenceId_example"; // String | 
String serviceCode = "serviceCode_example"; // String | 
String msisdn = "msisdn_example"; // String | 
String keyword = "keyword_example"; // String | filter by keyword
Integer pageNumber = 56; // Integer | 
Integer pageSize = 56; // Integer | 
Boolean sortByAscOrder = false; // Boolean | Sort the list by Ascending or Descending order by download_date
String startDate = "startDate_example"; // String | Starting date to query from (format: yyyy-MM-dd HH:mm:ss)
String endDate = "endDate_example"; // String | Ending date to query to (format: yyyy-MM-dd HH:mm:ss)
try {
    ApiResponseApiPaginationCollection result = apiInstance.getFilteredCollection(referenceId, serviceCode, msisdn, keyword, pageNumber, pageSize, sortByAscOrder, startDate, endDate);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling UserTransactionAuditServicesApi#getFilteredCollection");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **serviceCode** | **String**|  |
 **msisdn** | **String**|  |
 **keyword** | **String**| filter by keyword | [optional]
 **pageNumber** | **Integer**|  | [optional]
 **pageSize** | **Integer**|  | [optional]
 **sortByAscOrder** | **Boolean**| Sort the list by Ascending or Descending order by download_date | [optional] [default to false]
 **startDate** | **String**| Starting date to query from (format: yyyy-MM-dd HH:mm:ss) | [optional]
 **endDate** | **String**| Ending date to query to (format: yyyy-MM-dd HH:mm:ss) | [optional]

### Return type

[**ApiResponseApiPaginationCollection**](ApiResponseApiPaginationCollection.md)

### Authorization

[bearerToken](../README.md#bearerToken)

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

