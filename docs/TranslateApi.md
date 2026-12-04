# TranslateApi

All URIs are relative to *https://api.lilt.com*

Method | HTTP request | Description
------------- | ------------- | -------------
[**batchTranslateFile**](TranslateApi.md#batchTranslateFile) | **POST** /v2/translate/file | Translate a File
[**downloadFile**](TranslateApi.md#downloadFile) | **GET** /v2/translate/files | Download translated file
[**monitorFileTranslation**](TranslateApi.md#monitorFileTranslation) | **GET** /v2/translate/file | Monitor file translation
[**translateSegmentGet**](TranslateApi.md#translateSegmentGet) | **GET** /v2/translate | Translate a segment
[**translateSegmentPost**](TranslateApi.md#translateSegmentPost) | **POST** /v2/translate | Translate a segment


<a name="batchTranslateFile"></a>
# **batchTranslateFile**
> List&lt;TranslationInfo&gt; batchTranslateFile(fileId, memoryId, configId, withTM, modelId)

Translate a File

Start machine translation of one or more Files that have previously been uploaded.  The response will include an &#x60;id&#x60; parameter that can be used to monitor and download the translations in subsequent calls.  Example CURL: &#x60;&#x60;&#x60;bash curl -X POST &#39;https://api.lilt.com/v2/translate/file?key&#x3D;API_KEY&amp;fileId&#x3D;583&amp;memoryId&#x3D;2495&amp;configId&#x3D;123&amp;withTM&#x3D;true&#39; &#x60;&#x60;&#x60;  

### Example
```java
// Import classes:
import com.lilt.client.ApiClient;
import com.lilt.client.ApiException;
import com.lilt.client.Configuration;
import com.lilt.client.auth.*;
import com.lilt.client.models.*;
import com.lilt.client.api.TranslateApi;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = Configuration.getDefaultApiClient();
    defaultClient.setBasePath("https://api.lilt.com");
    
    // Configure HTTP basic authorization: BasicAuth
    // Use your REST API key as both username and password.
    HttpBasicAuth BasicAuth = (HttpBasicAuth) defaultClient.getAuthentication("BasicAuth");
    BasicAuth.setUsername("YOUR API KEY");
    BasicAuth.setPassword("YOUR API KEY");

    TranslateApi apiInstance = new TranslateApi(defaultClient);
    Integer fileId = 56; // Integer | List of File ids to be translated, comma separated.
    Integer memoryId = 56; // Integer | Id of Memory to use in translation.
    Integer configId = 56; // Integer | An optional pararameter to specify an import configuration to be applied when extracting translatable content from this file.
    Boolean withTM = true; // Boolean | An optional boolean parameter to toggle the use of Translation Memory in the translation of the file. If not selected, the default setting is TRUE.
    Integer modelId = 56; // Integer | modelId — An optional parameter to specify a third-party model to use for translation. This allows you to use external MT providers (e.g., Google, DeepL, Amazon) instead of Lilt's built-in MT system. Pass the model's ID here, alongside memoryId.Note: this parameter is named differently across LILT APIs for historical reasons. On this endpoint, use modelId. On Create a Job, the equivalent field is externalModelId. On Create a Project, it's external_model_id. externalModelId is not read by this endpoint and has no effect if passed here.
    try {
      List<TranslationInfo> result = apiInstance.batchTranslateFile(fileId, memoryId, configId, withTM, modelId);
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println("Exception when calling TranslateApi#batchTranslateFile");
      System.err.println("Status code: " + e.getCode());
      System.err.println("Reason: " + e.getResponseBody());
      System.err.println("Response headers: " + e.getResponseHeaders());
      e.printStackTrace();
    }
  }
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **fileId** | **Integer**| List of File ids to be translated, comma separated. |
 **memoryId** | **Integer**| Id of Memory to use in translation. |
 **configId** | **Integer**| An optional pararameter to specify an import configuration to be applied when extracting translatable content from this file. | [optional]
 **withTM** | **Boolean**| An optional boolean parameter to toggle the use of Translation Memory in the translation of the file. If not selected, the default setting is TRUE. | [optional]
 **modelId** | **Integer**| modelId — An optional parameter to specify a third-party model to use for translation. This allows you to use external MT providers (e.g., Google, DeepL, Amazon) instead of Lilt&#39;s built-in MT system. Pass the model&#39;s ID here, alongside memoryId.Note: this parameter is named differently across LILT APIs for historical reasons. On this endpoint, use modelId. On Create a Job, the equivalent field is externalModelId. On Create a Project, it&#39;s external_model_id. externalModelId is not read by this endpoint and has no effect if passed here. | [optional]

### Return type

[**List&lt;TranslationInfo&gt;**](TranslationInfo.md)

### Authorization

[ApiKeyAuth](../README.md#ApiKeyAuth), [BasicAuth](../README.md#BasicAuth)

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json, application/octet-stream, text/plain

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
**200** | Translation Info |  -  |
**401** | Unauthorized |  -  |
**0** | Unexpected error |  -  |

<a name="downloadFile"></a>
# **downloadFile**
> byte[] downloadFile(id, format)

Download translated file

Download a translated File.  Example CURL: &#x60;&#x60;&#x60;bash curl -X GET &#39;https://api.lilt.com/v2/translate/files?key&#x3D;API_KEY&amp;id&#x3D;1&#39; &#x60;&#x60;&#x60;  

### Example
```java
// Import classes:
import com.lilt.client.ApiClient;
import com.lilt.client.ApiException;
import com.lilt.client.Configuration;
import com.lilt.client.auth.*;
import com.lilt.client.models.*;
import com.lilt.client.api.TranslateApi;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = Configuration.getDefaultApiClient();
    defaultClient.setBasePath("https://api.lilt.com");
    
    // Configure HTTP basic authorization: BasicAuth
    // Use your REST API key as both username and password.
    HttpBasicAuth BasicAuth = (HttpBasicAuth) defaultClient.getAuthentication("BasicAuth");
    BasicAuth.setUsername("YOUR API KEY");
    BasicAuth.setPassword("YOUR API KEY");

    TranslateApi apiInstance = new TranslateApi(defaultClient);
    Integer id = 56; // Integer | A translation id.
    String format = "target"; // String | The format to download, either `target`, which downloads the translated target file, or `xliff`, which downloads an XLIFF representation of the translated file that captures segmentation and translation origin.
    try {
      byte[] result = apiInstance.downloadFile(id, format);
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println("Exception when calling TranslateApi#downloadFile");
      System.err.println("Status code: " + e.getCode());
      System.err.println("Reason: " + e.getResponseBody());
      System.err.println("Response headers: " + e.getResponseHeaders());
      e.printStackTrace();
    }
  }
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **id** | **Integer**| A translation id. |
 **format** | **String**| The format to download, either &#x60;target&#x60;, which downloads the translated target file, or &#x60;xliff&#x60;, which downloads an XLIFF representation of the translated file that captures segmentation and translation origin. | [optional] [default to target] [enum: target, xliff]

### Return type

**byte[]**

### Authorization

[ApiKeyAuth](../README.md#ApiKeyAuth), [BasicAuth](../README.md#BasicAuth)

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/octet-stream, text/plain, application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
**200** | A file. |  -  |
**401** | Unauthorized |  -  |
**0** | Unexpected error |  -  |

<a name="monitorFileTranslation"></a>
# **monitorFileTranslation**
> List&lt;TranslationInfo&gt; monitorFileTranslation(translationIds, status, fromTime, toTime)

Monitor file translation

Get information about the one or more Files that are being translated with machine translation. Query filters are optional but at least one must be provided.  Example CURL: &#x60;&#x60;&#x60;bash curl -X GET &#39;https://api.lilt.com/v2/translate/file?key&#x3D;API_KEY&amp;translationIds&#x3D;1,2&amp;fromTime&#x3D;1607966744&amp;toTime&#x3D;1707966744&amp;status&#x3D;InProgress&#39; &#x60;&#x60;&#x60;  

### Example
```java
// Import classes:
import com.lilt.client.ApiClient;
import com.lilt.client.ApiException;
import com.lilt.client.Configuration;
import com.lilt.client.auth.*;
import com.lilt.client.models.*;
import com.lilt.client.api.TranslateApi;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = Configuration.getDefaultApiClient();
    defaultClient.setBasePath("https://api.lilt.com");
    
    // Configure HTTP basic authorization: BasicAuth
    // Use your REST API key as both username and password.
    HttpBasicAuth BasicAuth = (HttpBasicAuth) defaultClient.getAuthentication("BasicAuth");
    BasicAuth.setUsername("YOUR API KEY");
    BasicAuth.setPassword("YOUR API KEY");

    TranslateApi apiInstance = new TranslateApi(defaultClient);
    String translationIds = "translationIds_example"; // String | List of translation ids, comma separated
    String status = "status_example"; // String | One of the translation statuses - `InProgress`, `Completed`, `Failed`, `ReadyForDownload`
    BigDecimal fromTime = new BigDecimal(78); // BigDecimal | Results after this time (inclusive) will be returned, specified as seconds since the Unix epoch.
    BigDecimal toTime = new BigDecimal(78); // BigDecimal | Results before this time (exclusive) will be returned, specified as seconds since the Unix epoch.
    try {
      List<TranslationInfo> result = apiInstance.monitorFileTranslation(translationIds, status, fromTime, toTime);
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println("Exception when calling TranslateApi#monitorFileTranslation");
      System.err.println("Status code: " + e.getCode());
      System.err.println("Reason: " + e.getResponseBody());
      System.err.println("Response headers: " + e.getResponseHeaders());
      e.printStackTrace();
    }
  }
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **translationIds** | **String**| List of translation ids, comma separated | [optional]
 **status** | **String**| One of the translation statuses - &#x60;InProgress&#x60;, &#x60;Completed&#x60;, &#x60;Failed&#x60;, &#x60;ReadyForDownload&#x60; | [optional]
 **fromTime** | **BigDecimal**| Results after this time (inclusive) will be returned, specified as seconds since the Unix epoch. | [optional]
 **toTime** | **BigDecimal**| Results before this time (exclusive) will be returned, specified as seconds since the Unix epoch. | [optional]

### Return type

[**List&lt;TranslationInfo&gt;**](TranslationInfo.md)

### Authorization

[ApiKeyAuth](../README.md#ApiKeyAuth), [BasicAuth](../README.md#BasicAuth)

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json, application/octet-stream, text/plain

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
**200** | Translation Info |  -  |
**401** | Unauthorized |  -  |
**0** | Unexpected error |  -  |

<a name="translateSegmentGet"></a>
# **translateSegmentGet**
> TranslationList translateSegmentGet(memoryId, source, sourceHash, n, prefix, rich, tmMatches, projectTags, containsIcuData)

Translate a segment

Translate a source string.  Functionally identical to &#x60;POST /v2/translate&#x60;, with parameters passed as query string parameters instead of a JSON request body. Useful for simple integrations that prefer a GET request.  Setting the &#x60;rich&#x60; parameter to &#x60;true&#x60; will change the response format to include additional information about each translation including a model score, word alignments,  and formatting information.  By default, this endpoint also returns translation memory (TM) fuzzy matches, along with associated scores. Fuzzy matches always appear ahead of machine translation output in the response.  The maximum source length is 50,000 characters. When a &#x60;prefix&#x60; is supplied (prefix-based translation), the maximum source length is 5,000 characters.  Word-alignment and formatting fields (&#x60;targetWords&#x60;, &#x60;targetDelimiters&#x60;, and &#x60;provenance&#x60;) are returned only for prefix or &#x60;source_hash&#x60; requests. Plain (non-prefixed) translations return &#x60;target&#x60; and &#x60;targetWithTags&#x60; only. The source-side fields &#x60;tokenizedSource&#x60; and &#x60;sourceDelimiters&#x60; are no longer returned.  Usage charges apply to this endpoint for production API keys.  

### Example
```java
// Import classes:
import com.lilt.client.ApiClient;
import com.lilt.client.ApiException;
import com.lilt.client.Configuration;
import com.lilt.client.auth.*;
import com.lilt.client.models.*;
import com.lilt.client.api.TranslateApi;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = Configuration.getDefaultApiClient();
    defaultClient.setBasePath("https://api.lilt.com");
    
    // Configure HTTP basic authorization: BasicAuth
    // Use your REST API key as both username and password.
    HttpBasicAuth BasicAuth = (HttpBasicAuth) defaultClient.getAuthentication("BasicAuth");
    BasicAuth.setUsername("YOUR API KEY");
    BasicAuth.setPassword("YOUR API KEY");

    TranslateApi apiInstance = new TranslateApi(defaultClient);
    Integer memoryId = 56; // Integer | A unique Memory identifier.
    String source = "source_example"; // String | The source string to translate.
    Integer sourceHash = 56; // Integer | A source hash code.
    Integer n = 56; // Integer | Return top n translations (deprecated).
    String prefix = "prefix_example"; // String | A target prefix.
    Boolean rich = false; // Boolean | Returns rich translation information (e.g., with word alignments).
    Boolean tmMatches = true; // Boolean | Include translation memory fuzzy matches.
    Boolean projectTags = false; // Boolean | Project tags. Projects tags in source to target if set to true.
    Boolean containsIcuData = false; // Boolean | Contains ICU data. If true then tags in the source following the ICU standard will be parsed and retained.
    try {
      TranslationList result = apiInstance.translateSegmentGet(memoryId, source, sourceHash, n, prefix, rich, tmMatches, projectTags, containsIcuData);
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println("Exception when calling TranslateApi#translateSegmentGet");
      System.err.println("Status code: " + e.getCode());
      System.err.println("Reason: " + e.getResponseBody());
      System.err.println("Response headers: " + e.getResponseHeaders());
      e.printStackTrace();
    }
  }
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **memoryId** | **Integer**| A unique Memory identifier. |
 **source** | **String**| The source string to translate. | [optional]
 **sourceHash** | **Integer**| A source hash code. | [optional]
 **n** | **Integer**| Return top n translations (deprecated). | [optional]
 **prefix** | **String**| A target prefix. | [optional]
 **rich** | **Boolean**| Returns rich translation information (e.g., with word alignments). | [optional] [default to false]
 **tmMatches** | **Boolean**| Include translation memory fuzzy matches. | [optional] [default to true]
 **projectTags** | **Boolean**| Project tags. Projects tags in source to target if set to true. | [optional] [default to false]
 **containsIcuData** | **Boolean**| Contains ICU data. If true then tags in the source following the ICU standard will be parsed and retained. | [optional] [default to false]

### Return type

[**TranslationList**](TranslationList.md)

### Authorization

[ApiKeyAuth](../README.md#ApiKeyAuth), [BasicAuth](../README.md#BasicAuth)

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json, application/octet-stream, text/plain

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
**200** | A TranslationList object. |  -  |
**401** | Unauthorized |  -  |
**0** | Unexpected error |  -  |

<a name="translateSegmentPost"></a>
# **translateSegmentPost**
> TranslationList translateSegmentPost(body)

Translate a segment

Translate a source string.  Setting the &#x60;rich&#x60; parameter to &#x60;true&#x60; will change the response format to include additional information about each translation including a model score, word alignments,  and formatting information. The rich format can be seen in the example response on this page.  By default, this endpoint also returns translation memory (TM) fuzzy matches, along with associated scores. Fuzzy matches always appear ahead of machine translation output in the response.  The maximum source length is 50,000 characters. When a &#x60;prefix&#x60; is supplied (prefix-based translation), the maximum source length is 5,000 characters.  Word-alignment and formatting fields (&#x60;targetWords&#x60;, &#x60;targetDelimiters&#x60;, and &#x60;provenance&#x60;) are returned only for prefix or &#x60;source_hash&#x60; requests. Plain (non-prefixed) translations return &#x60;target&#x60; and &#x60;targetWithTags&#x60; only. The source-side fields &#x60;tokenizedSource&#x60; and &#x60;sourceDelimiters&#x60; are no longer returned.  Usage charges apply to this endpoint for production API keys.  

### Example
```java
// Import classes:
import com.lilt.client.ApiClient;
import com.lilt.client.ApiException;
import com.lilt.client.Configuration;
import com.lilt.client.auth.*;
import com.lilt.client.models.*;
import com.lilt.client.api.TranslateApi;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = Configuration.getDefaultApiClient();
    defaultClient.setBasePath("https://api.lilt.com");
    
    // Configure HTTP basic authorization: BasicAuth
    // Use your REST API key as both username and password.
    HttpBasicAuth BasicAuth = (HttpBasicAuth) defaultClient.getAuthentication("BasicAuth");
    BasicAuth.setUsername("YOUR API KEY");
    BasicAuth.setPassword("YOUR API KEY");

    TranslateApi apiInstance = new TranslateApi(defaultClient);
    TranslateSegmentBody body = new TranslateSegmentBody(); // TranslateSegmentBody | 
    try {
      TranslationList result = apiInstance.translateSegmentPost(body);
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println("Exception when calling TranslateApi#translateSegmentPost");
      System.err.println("Status code: " + e.getCode());
      System.err.println("Reason: " + e.getResponseBody());
      System.err.println("Response headers: " + e.getResponseHeaders());
      e.printStackTrace();
    }
  }
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **body** | [**TranslateSegmentBody**](TranslateSegmentBody.md)|  | [optional]

### Return type

[**TranslationList**](TranslationList.md)

### Authorization

[ApiKeyAuth](../README.md#ApiKeyAuth), [BasicAuth](../README.md#BasicAuth)

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json, application/octet-stream, text/plain

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
**200** | A TranslationList object. |  -  |
**401** | Unauthorized |  -  |
**0** | Unexpected error |  -  |

