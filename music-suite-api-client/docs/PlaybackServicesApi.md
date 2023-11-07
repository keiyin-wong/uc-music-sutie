# PlaybackServicesApi

All URIs are relative to *http://localhost/music-suite*

Method | HTTP request | Description
------------- | ------------- | -------------
[**loadKeymapForCaller**](PlaybackServicesApi.md#loadKeymapForCaller) | **GET** /service/{serviceCode}/profile/{msisdn}/playback/caller/{callerMsisdn}/keymap/load | 
[**startPlaybackForCaller**](PlaybackServicesApi.md#startPlaybackForCaller) | **GET** /service/{serviceCode}/profile/{msisdn}/playback/caller/{callerMsisdn}/start | 
[**startPlaybackReverseForCallee**](PlaybackServicesApi.md#startPlaybackReverseForCallee) | **GET** /service/{serviceCode}/profile/{msisdn}/playback/callee/{calleeMsisdn}/reverse/start | 
[**startTriggerKeypadInKeymapForCaller**](PlaybackServicesApi.md#startTriggerKeypadInKeymapForCaller) | **GET** /service/{serviceCode}/profile/{msisdn}/playback/caller/{callerMsisdn}/keymap/{keymapId}/keypad/{keypad}/start | 
[**stopPlaybackForCaller**](PlaybackServicesApi.md#stopPlaybackForCaller) | **PUT** /service/{serviceCode}/profile/{msisdn}/playback/caller/{callerMsisdn}/stop | 
[**stopPlaybackReverseForCallee**](PlaybackServicesApi.md#stopPlaybackReverseForCallee) | **PUT** /service/{serviceCode}/profile/{msisdn}/playback/callee/{calleeMsisdn}/reverse/stop | 


<a name="loadKeymapForCaller"></a>
# **loadKeymapForCaller**
> ApiResponseKeymap loadKeymapForCaller(referenceId, serviceCode, msisdn, callerMsisdn)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiException;
//import com.unified.music.api_client.PlaybackServicesApi;


PlaybackServicesApi apiInstance = new PlaybackServicesApi();
String referenceId = "referenceId_example"; // String | 
String serviceCode = "serviceCode_example"; // String | 
Long msisdn = 789L; // Long | 
Long callerMsisdn = 789L; // Long | 
try {
    ApiResponseKeymap result = apiInstance.loadKeymapForCaller(referenceId, serviceCode, msisdn, callerMsisdn);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling PlaybackServicesApi#loadKeymapForCaller");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **serviceCode** | **String**|  |
 **msisdn** | **Long**|  |
 **callerMsisdn** | **Long**|  |

### Return type

[**ApiResponseKeymap**](ApiResponseKeymap.md)

### Authorization

No authorization required

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a name="startPlaybackForCaller"></a>
# **startPlaybackForCaller**
> ApiResponseApiPlayback startPlaybackForCaller(referenceId, serviceCode, msisdn, callerMsisdn)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiException;
//import com.unified.music.api_client.PlaybackServicesApi;


PlaybackServicesApi apiInstance = new PlaybackServicesApi();
String referenceId = "referenceId_example"; // String | 
String serviceCode = "serviceCode_example"; // String | 
Long msisdn = 789L; // Long | 
Long callerMsisdn = 789L; // Long | 
try {
    ApiResponseApiPlayback result = apiInstance.startPlaybackForCaller(referenceId, serviceCode, msisdn, callerMsisdn);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling PlaybackServicesApi#startPlaybackForCaller");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **serviceCode** | **String**|  |
 **msisdn** | **Long**|  |
 **callerMsisdn** | **Long**|  |

### Return type

[**ApiResponseApiPlayback**](ApiResponseApiPlayback.md)

### Authorization

No authorization required

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a name="startPlaybackReverseForCallee"></a>
# **startPlaybackReverseForCallee**
> ApiResponseApiPlayback startPlaybackReverseForCallee(referenceId, serviceCode, msisdn, calleeMsisdn)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiException;
//import com.unified.music.api_client.PlaybackServicesApi;


PlaybackServicesApi apiInstance = new PlaybackServicesApi();
String referenceId = "referenceId_example"; // String | 
String serviceCode = "serviceCode_example"; // String | 
Long msisdn = 789L; // Long | 
Long calleeMsisdn = 789L; // Long | 
try {
    ApiResponseApiPlayback result = apiInstance.startPlaybackReverseForCallee(referenceId, serviceCode, msisdn, calleeMsisdn);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling PlaybackServicesApi#startPlaybackReverseForCallee");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **serviceCode** | **String**|  |
 **msisdn** | **Long**|  |
 **calleeMsisdn** | **Long**|  |

### Return type

[**ApiResponseApiPlayback**](ApiResponseApiPlayback.md)

### Authorization

No authorization required

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a name="startTriggerKeypadInKeymapForCaller"></a>
# **startTriggerKeypadInKeymapForCaller**
> ApiResponseApiPlayback startTriggerKeypadInKeymapForCaller(referenceId, serviceCode, msisdn, callerMsisdn, keymapId, keypad)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiException;
//import com.unified.music.api_client.PlaybackServicesApi;


PlaybackServicesApi apiInstance = new PlaybackServicesApi();
String referenceId = "referenceId_example"; // String | 
String serviceCode = "serviceCode_example"; // String | 
Long msisdn = 789L; // Long | 
Long callerMsisdn = 789L; // Long | 
Long keymapId = 789L; // Long | 
String keypad = "keypad_example"; // String | 
try {
    ApiResponseApiPlayback result = apiInstance.startTriggerKeypadInKeymapForCaller(referenceId, serviceCode, msisdn, callerMsisdn, keymapId, keypad);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling PlaybackServicesApi#startTriggerKeypadInKeymapForCaller");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **serviceCode** | **String**|  |
 **msisdn** | **Long**|  |
 **callerMsisdn** | **Long**|  |
 **keymapId** | **Long**|  |
 **keypad** | **String**|  |

### Return type

[**ApiResponseApiPlayback**](ApiResponseApiPlayback.md)

### Authorization

No authorization required

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a name="stopPlaybackForCaller"></a>
# **stopPlaybackForCaller**
> ApiResponseBoolean stopPlaybackForCaller(referenceId, serviceCode, msisdn, callerMsisdn)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiException;
//import com.unified.music.api_client.PlaybackServicesApi;


PlaybackServicesApi apiInstance = new PlaybackServicesApi();
String referenceId = "referenceId_example"; // String | 
String serviceCode = "serviceCode_example"; // String | 
Long msisdn = 789L; // Long | 
Long callerMsisdn = 789L; // Long | 
try {
    ApiResponseBoolean result = apiInstance.stopPlaybackForCaller(referenceId, serviceCode, msisdn, callerMsisdn);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling PlaybackServicesApi#stopPlaybackForCaller");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **serviceCode** | **String**|  |
 **msisdn** | **Long**|  |
 **callerMsisdn** | **Long**|  |

### Return type

[**ApiResponseBoolean**](ApiResponseBoolean.md)

### Authorization

No authorization required

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a name="stopPlaybackReverseForCallee"></a>
# **stopPlaybackReverseForCallee**
> ApiResponseBoolean stopPlaybackReverseForCallee(referenceId, serviceCode, msisdn, calleeMsisdn)



### Example
```java
// Import classes:
//import com.unified.api_client.invoker.ApiException;
//import com.unified.music.api_client.PlaybackServicesApi;


PlaybackServicesApi apiInstance = new PlaybackServicesApi();
String referenceId = "referenceId_example"; // String | 
String serviceCode = "serviceCode_example"; // String | 
Long msisdn = 789L; // Long | 
Long calleeMsisdn = 789L; // Long | 
try {
    ApiResponseBoolean result = apiInstance.stopPlaybackReverseForCallee(referenceId, serviceCode, msisdn, calleeMsisdn);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling PlaybackServicesApi#stopPlaybackReverseForCallee");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **referenceId** | **String**|  |
 **serviceCode** | **String**|  |
 **msisdn** | **Long**|  |
 **calleeMsisdn** | **Long**|  |

### Return type

[**ApiResponseBoolean**](ApiResponseBoolean.md)

### Authorization

No authorization required

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

