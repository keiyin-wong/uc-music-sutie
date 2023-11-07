# UserTransactionAuditServicesApi

All URIs are relative to *http://localhost/music-suite*

Method | HTTP request | Description
------------- | ------------- | -------------
[**getFiltered**](UserTransactionAuditServicesApi.md#getFiltered) | **GET** /user-transaction-audit/filter-event-history | Filter UserTransactionAudit by MSISDN, startDate, endDate(optional), paginationBeanParam, sortingOrder(optional, default&#x3D;asc)
[**getFilteredCollection**](UserTransactionAuditServicesApi.md#getFilteredCollection) | **GET** /user-transaction-audit/filter-album-details | List all songs in subscriber&#39;s collections for a given service


<a name="getFiltered"></a>
# **getFiltered**
> ApiResponseApiPaginationUserTransactionAudit getFiltered(referenceId, profileMsisdn, startDate, endDate, pageNumber, pageSize, sortByAscOrder, keyword)

Filter UserTransactionAudit by MSISDN, startDate, endDate(optional), paginationBeanParam, sortingOrder(optional, default&#x3D;asc)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiException;
//import com.unified.music.api_client.UserTransactionAuditServicesApi;


UserTransactionAuditServicesApi apiInstance = new UserTransactionAuditServicesApi();
String referenceId = "referenceId_example"; // String | ID for tracing and troubleshooting purposes
String profileMsisdn = " "; // String | Mobile Phone Number
String startDate = "startDate_example"; // String | Starting date to query from
String endDate = "endDate_example"; // String | Ending date to query to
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
 **startDate** | **String**| Starting date to query from |
 **endDate** | **String**| Ending date to query to | [optional]
 **pageNumber** | **Integer**|  | [optional]
 **pageSize** | **Integer**|  | [optional]
 **sortByAscOrder** | **Boolean**| Sort the list by Ascending or Descending order by transaction_date | [optional] [default to false]
 **keyword** | **String**| Find row based on typed keyword | [optional]

### Return type

[**ApiResponseApiPaginationUserTransactionAudit**](ApiResponseApiPaginationUserTransactionAudit.md)

### Authorization

No authorization required

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a name="getFilteredCollection"></a>
# **getFilteredCollection**
> ApiResponseApiPaginationCollection getFilteredCollection(referenceId, serviceCode, msisdn, pageNumber, pageSize, keyword, sortByAscOrder)

List all songs in subscriber&#39;s collections for a given service



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiException;
//import com.unified.music.api_client.UserTransactionAuditServicesApi;


UserTransactionAuditServicesApi apiInstance = new UserTransactionAuditServicesApi();
String referenceId = "referenceId_example"; // String | 
String serviceCode = "serviceCode_example"; // String | 
String msisdn = "msisdn_example"; // String | 
Integer pageNumber = 56; // Integer | Must specify pageNumber and pageSize due to SQL query's 'LIMIT' clause.
Integer pageSize = 56; // Integer | Must specify pageNumber and pageSize due to SQL query's 'LIMIT' clause.
String keyword = "keyword_example"; // String | filter by keyword
Boolean sortByAscOrder = false; // Boolean | Sort the list by Ascending or Descending order by download_date
try {
    ApiResponseApiPaginationCollection result = apiInstance.getFilteredCollection(referenceId, serviceCode, msisdn, pageNumber, pageSize, keyword, sortByAscOrder);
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
 **pageNumber** | **Integer**| Must specify pageNumber and pageSize due to SQL query&#39;s &#39;LIMIT&#39; clause. |
 **pageSize** | **Integer**| Must specify pageNumber and pageSize due to SQL query&#39;s &#39;LIMIT&#39; clause. |
 **keyword** | **String**| filter by keyword | [optional]
 **sortByAscOrder** | **Boolean**| Sort the list by Ascending or Descending order by download_date | [optional] [default to false]

### Return type

[**ApiResponseApiPaginationCollection**](ApiResponseApiPaginationCollection.md)

### Authorization

No authorization required

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

