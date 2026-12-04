# UploadsApi

All URIs are relative to *https://api.lilt.com*

Method | HTTP request | Description
------------- | ------------- | -------------
[**cancelMultipartUpload**](UploadsApi.md#cancelMultipartUpload) | **DELETE** /v2/upload/s3/multipart/{uploadId} | Cancel Multipart Upload
[**completeMultipartUpload**](UploadsApi.md#completeMultipartUpload) | **POST** /v2/upload/s3/multipart/{uploadId}/complete | Complete Multipart Upload
[**getPendingUploads**](UploadsApi.md#getPendingUploads) | **GET** /v2/upload | Get All Pending Uploads or specific list of uploads by ids or statuses
[**getS3UploadParams**](UploadsApi.md#getS3UploadParams) | **GET** /v2/upload/s3/params | Get S3 Upload Parameters
[**getUploadById**](UploadsApi.md#getUploadById) | **GET** /v2/upload/{uploadId} | Get Upload by ID
[**initiateMultipartUpload**](UploadsApi.md#initiateMultipartUpload) | **POST** /v2/upload/s3/multipart | Initiate Multipart Upload
[**initiateS3Upload**](UploadsApi.md#initiateS3Upload) | **POST** /v2/upload/s3/params | Initiate File Upload to Cloud Storage
[**signUploadPart**](UploadsApi.md#signUploadPart) | **GET** /v2/upload/s3/multipart/{uploadId}/{partNumber} | Sign Upload Part


<a name="cancelMultipartUpload"></a>
# **cancelMultipartUpload**
> InlineResponse2006 cancelMultipartUpload(uploadId, s3Key)

Cancel Multipart Upload

Cancel/abort a multipart upload and clean up any uploaded parts.  Example CURL command: &#x60;&#x60;&#x60;   curl -X DELETE \&quot;https://lilt.com/v2/upload/s3/multipart/abc123def456?key&#x3D;API_KEY&amp;key&#x3D;uploads/user123/file456.zip\&quot; &#x60;&#x60;&#x60; 

### Example
```java
// Import classes:
import com.lilt.client.ApiClient;
import com.lilt.client.ApiException;
import com.lilt.client.Configuration;
import com.lilt.client.auth.*;
import com.lilt.client.models.*;
import com.lilt.client.api.UploadsApi;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = Configuration.getDefaultApiClient();
    defaultClient.setBasePath("https://api.lilt.com");
    
    // Configure HTTP basic authorization: BasicAuth
    // Use your REST API key as both username and password.
    HttpBasicAuth BasicAuth = (HttpBasicAuth) defaultClient.getAuthentication("BasicAuth");
    BasicAuth.setUsername("YOUR API KEY");
    BasicAuth.setPassword("YOUR API KEY");

    UploadsApi apiInstance = new UploadsApi(defaultClient);
    String uploadId = "uploadId_example"; // String | Multipart upload ID to cancel
    String s3Key = "s3Key_example"; // String | Upload key from initiate response
    try {
      InlineResponse2006 result = apiInstance.cancelMultipartUpload(uploadId, s3Key);
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println("Exception when calling UploadsApi#cancelMultipartUpload");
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
 **uploadId** | **String**| Multipart upload ID to cancel |
 **s3Key** | **String**| Upload key from initiate response |

### Return type

[**InlineResponse2006**](InlineResponse2006.md)

### Authorization

[ApiKeyAuth](../README.md#ApiKeyAuth), [BasicAuth](../README.md#BasicAuth)

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
**200** | Upload cancellation confirmation. |  -  |
**0** | Unexpected error |  -  |

<a name="completeMultipartUpload"></a>
# **completeMultipartUpload**
> InlineResponse2004 completeMultipartUpload(uploadId, s3Key, completeMultipartUploadBody)

Complete Multipart Upload

Complete a multipart upload by providing all uploaded parts information.  Example CURL command: &#x60;&#x60;&#x60;   curl -X POST \&quot;https://lilt.com/v2/upload/s3/multipart/abc123def456/complete?key&#x3D;API_KEY&amp;key&#x3D;uploads/user123/file456.zip\&quot; \\   --header \&quot;Content-Type: application/json\&quot; \\   --data-raw &#39;{     \&quot;parts\&quot;: [       {\&quot;ETag\&quot;: \&quot;etag1\&quot;, \&quot;PartNumber\&quot;: 1},       {\&quot;ETag\&quot;: \&quot;etag2\&quot;, \&quot;PartNumber\&quot;: 2}     ]   }&#39; &#x60;&#x60;&#x60; 

### Example
```java
// Import classes:
import com.lilt.client.ApiClient;
import com.lilt.client.ApiException;
import com.lilt.client.Configuration;
import com.lilt.client.auth.*;
import com.lilt.client.models.*;
import com.lilt.client.api.UploadsApi;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = Configuration.getDefaultApiClient();
    defaultClient.setBasePath("https://api.lilt.com");
    
    // Configure HTTP basic authorization: BasicAuth
    // Use your REST API key as both username and password.
    HttpBasicAuth BasicAuth = (HttpBasicAuth) defaultClient.getAuthentication("BasicAuth");
    BasicAuth.setUsername("YOUR API KEY");
    BasicAuth.setPassword("YOUR API KEY");

    UploadsApi apiInstance = new UploadsApi(defaultClient);
    String uploadId = "uploadId_example"; // String | Multipart upload ID from initiate response
    String s3Key = "s3Key_example"; // String | Upload key from initiate response
    CompleteMultipartUploadBody completeMultipartUploadBody = new CompleteMultipartUploadBody(); // CompleteMultipartUploadBody | 
    try {
      InlineResponse2004 result = apiInstance.completeMultipartUpload(uploadId, s3Key, completeMultipartUploadBody);
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println("Exception when calling UploadsApi#completeMultipartUpload");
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
 **uploadId** | **String**| Multipart upload ID from initiate response |
 **s3Key** | **String**| Upload key from initiate response |
 **completeMultipartUploadBody** | [**CompleteMultipartUploadBody**](CompleteMultipartUploadBody.md)|  |

### Return type

[**InlineResponse2004**](InlineResponse2004.md)

### Authorization

[ApiKeyAuth](../README.md#ApiKeyAuth), [BasicAuth](../README.md#BasicAuth)

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
**200** | Upload completion confirmation. |  -  |
**0** | Unexpected error |  -  |

<a name="getPendingUploads"></a>
# **getPendingUploads**
> List&lt;InlineResponse2001&gt; getPendingUploads(ids, statuses)

Get All Pending Uploads or specific list of uploads by ids or statuses

Retrieve all pending uploads for the current user and organization.  Example CURL command: &#x60;&#x60;&#x60;   curl -X GET https://lilt.com/2/upload?key&#x3D;API_KEY &#x60;&#x60;&#x60; 

### Example
```java
// Import classes:
import com.lilt.client.ApiClient;
import com.lilt.client.ApiException;
import com.lilt.client.Configuration;
import com.lilt.client.auth.*;
import com.lilt.client.models.*;
import com.lilt.client.api.UploadsApi;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = Configuration.getDefaultApiClient();
    defaultClient.setBasePath("https://api.lilt.com");
    
    // Configure HTTP basic authorization: BasicAuth
    // Use your REST API key as both username and password.
    HttpBasicAuth BasicAuth = (HttpBasicAuth) defaultClient.getAuthentication("BasicAuth");
    BasicAuth.setUsername("YOUR API KEY");
    BasicAuth.setPassword("YOUR API KEY");

    UploadsApi apiInstance = new UploadsApi(defaultClient);
    String ids = "ids_example"; // String | Comma-separated list of upload IDs to filter by.
    String statuses = "statuses_example"; // String | Comma-separated list of upload statuses to filter by.
    try {
      List<InlineResponse2001> result = apiInstance.getPendingUploads(ids, statuses);
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println("Exception when calling UploadsApi#getPendingUploads");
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
 **ids** | **String**| Comma-separated list of upload IDs to filter by. | [optional]
 **statuses** | **String**| Comma-separated list of upload statuses to filter by. | [optional]

### Return type

[**List&lt;InlineResponse2001&gt;**](InlineResponse2001.md)

### Authorization

[ApiKeyAuth](../README.md#ApiKeyAuth), [BasicAuth](../README.md#BasicAuth)

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
**200** | List of pending uploads. |  -  |
**0** | Unexpected error |  -  |

<a name="getS3UploadParams"></a>
# **getS3UploadParams**
> InlineResponse2002 getS3UploadParams(filename, type, metadataSize, metadataCategory, metadataUuid, metadataLabels)

Get S3 Upload Parameters

Get S3 upload parameters via query string. This endpoint provides the necessary information to complete the file upload process using GET parameters.  Example CURL command: &#x60;&#x60;&#x60;   curl -X GET \&quot;https://lilt.com/v2/upload/s3/params?key&#x3D;API_KEY&amp;filename&#x3D;example.json&amp;type&#x3D;application/json&amp;metadata.size&#x3D;1024&amp;metadata.labels&#x3D;important,review-needed\&quot; &#x60;&#x60;&#x60; 

### Example
```java
// Import classes:
import com.lilt.client.ApiClient;
import com.lilt.client.ApiException;
import com.lilt.client.Configuration;
import com.lilt.client.auth.*;
import com.lilt.client.models.*;
import com.lilt.client.api.UploadsApi;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = Configuration.getDefaultApiClient();
    defaultClient.setBasePath("https://api.lilt.com");
    
    // Configure HTTP basic authorization: BasicAuth
    // Use your REST API key as both username and password.
    HttpBasicAuth BasicAuth = (HttpBasicAuth) defaultClient.getAuthentication("BasicAuth");
    BasicAuth.setUsername("YOUR API KEY");
    BasicAuth.setPassword("YOUR API KEY");

    UploadsApi apiInstance = new UploadsApi(defaultClient);
    String filename = "document.xliff"; // String | A file name including file extension.
    String type = "video/mp4"; // String | The content-type or mime-type of the file to upload.
    Integer metadataSize = 1024; // Integer | The size of the file to upload in bytes.
    String metadataCategory = "documents"; // String | File category metadata.
    String metadataUuid = "123e4567-e89b-12d3-a456-426614174000"; // String | File UUID metadata.
    String metadataLabels = "important,review-needed"; // String | Comma-separated list of label names to be added to the file after upload completes.
    try {
      InlineResponse2002 result = apiInstance.getS3UploadParams(filename, type, metadataSize, metadataCategory, metadataUuid, metadataLabels);
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println("Exception when calling UploadsApi#getS3UploadParams");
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
 **filename** | **String**| A file name including file extension. |
 **type** | **String**| The content-type or mime-type of the file to upload. |
 **metadataSize** | **Integer**| The size of the file to upload in bytes. | [optional]
 **metadataCategory** | **String**| File category metadata. | [optional]
 **metadataUuid** | **String**| File UUID metadata. | [optional]
 **metadataLabels** | **String**| Comma-separated list of label names to be added to the file after upload completes. | [optional]

### Return type

[**InlineResponse2002**](InlineResponse2002.md)

### Authorization

[ApiKeyAuth](../README.md#ApiKeyAuth), [BasicAuth](../README.md#BasicAuth)

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
**200** | Upload initialization information. |  -  |
**0** | Unexpected error |  -  |

<a name="getUploadById"></a>
# **getUploadById**
> InlineResponse2001 getUploadById(uploadId)

Get Upload by ID

Retrieve a specific upload by its unique identifier.  Example CURL command: &#x60;&#x60;&#x60;   curl -X GET https://lilt.com/2/upload/12345?key&#x3D;API_KEY &#x60;&#x60;&#x60; 

### Example
```java
// Import classes:
import com.lilt.client.ApiClient;
import com.lilt.client.ApiException;
import com.lilt.client.Configuration;
import com.lilt.client.auth.*;
import com.lilt.client.models.*;
import com.lilt.client.api.UploadsApi;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = Configuration.getDefaultApiClient();
    defaultClient.setBasePath("https://api.lilt.com");
    
    // Configure HTTP basic authorization: BasicAuth
    // Use your REST API key as both username and password.
    HttpBasicAuth BasicAuth = (HttpBasicAuth) defaultClient.getAuthentication("BasicAuth");
    BasicAuth.setUsername("YOUR API KEY");
    BasicAuth.setPassword("YOUR API KEY");

    UploadsApi apiInstance = new UploadsApi(defaultClient);
    Integer uploadId = 56; // Integer | Unique upload identifier
    try {
      InlineResponse2001 result = apiInstance.getUploadById(uploadId);
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println("Exception when calling UploadsApi#getUploadById");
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
 **uploadId** | **Integer**| Unique upload identifier |

### Return type

[**InlineResponse2001**](InlineResponse2001.md)

### Authorization

[ApiKeyAuth](../README.md#ApiKeyAuth), [BasicAuth](../README.md#BasicAuth)

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
**200** | Upload details. |  -  |
**0** | Unexpected error |  -  |

<a name="initiateMultipartUpload"></a>
# **initiateMultipartUpload**
> InlineResponse2003 initiateMultipartUpload(initiateMultipartUploadBody)

Initiate Multipart Upload

Initiate a multipart upload for large files. This endpoint provides the necessary information to start a multipart upload process.  Supports both single file and bulk upload requests. For bulk uploads, pass an array of upload objects (maximum 100 items). The response format matches the request format - a single object for single file requests, or an array for bulk requests.  Example CURL command (single file): &#x60;&#x60;&#x60;   curl -X POST https://lilt.com/v2/upload/s3/multipart?key&#x3D;API_KEY \\   --header \&quot;Content-Type: application/json\&quot; \\   --data-raw &#39;{     \&quot;filename\&quot;: \&quot;large-file.zip\&quot;,     \&quot;type\&quot;: \&quot;application/zip\&quot;,     \&quot;metadata\&quot;: {       \&quot;size\&quot;: 104857600     }   }&#39; &#x60;&#x60;&#x60;  Example CURL command (bulk upload): &#x60;&#x60;&#x60;   curl -X POST https://lilt.com/v2/upload/s3/multipart?key&#x3D;API_KEY \\   --header \&quot;Content-Type: application/json\&quot; \\   --data-raw &#39;[     {       \&quot;filename\&quot;: \&quot;large-file1.zip\&quot;,       \&quot;type\&quot;: \&quot;application/zip\&quot;,       \&quot;metadata\&quot;: { \&quot;size\&quot;: 104857600 }     },     {       \&quot;filename\&quot;: \&quot;large-file2.zip\&quot;,       \&quot;type\&quot;: \&quot;application/zip\&quot;,       \&quot;metadata\&quot;: { \&quot;size\&quot;: 209715200 }     }   ]&#39; &#x60;&#x60;&#x60; 

### Example
```java
// Import classes:
import com.lilt.client.ApiClient;
import com.lilt.client.ApiException;
import com.lilt.client.Configuration;
import com.lilt.client.auth.*;
import com.lilt.client.models.*;
import com.lilt.client.api.UploadsApi;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = Configuration.getDefaultApiClient();
    defaultClient.setBasePath("https://api.lilt.com");
    
    // Configure HTTP basic authorization: BasicAuth
    // Use your REST API key as both username and password.
    HttpBasicAuth BasicAuth = (HttpBasicAuth) defaultClient.getAuthentication("BasicAuth");
    BasicAuth.setUsername("YOUR API KEY");
    BasicAuth.setPassword("YOUR API KEY");

    UploadsApi apiInstance = new UploadsApi(defaultClient);
    InitiateMultipartUploadBody initiateMultipartUploadBody = new InitiateMultipartUploadBody(); // InitiateMultipartUploadBody | 
    try {
      InlineResponse2003 result = apiInstance.initiateMultipartUpload(initiateMultipartUploadBody);
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println("Exception when calling UploadsApi#initiateMultipartUpload");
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
 **initiateMultipartUploadBody** | [**InitiateMultipartUploadBody**](InitiateMultipartUploadBody.md)|  |

### Return type

[**InlineResponse2003**](InlineResponse2003.md)

### Authorization

[ApiKeyAuth](../README.md#ApiKeyAuth), [BasicAuth](../README.md#BasicAuth)

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
**200** | Multipart upload initialization information. Returns a single object for single file requests, or an array of objects for bulk requests.  |  -  |
**0** | Unexpected error |  -  |

<a name="initiateS3Upload"></a>
# **initiateS3Upload**
> InlineResponse2002 initiateS3Upload(initiateUploadBody)

Initiate File Upload to Cloud Storage

Initiate the upload of a file to cloud storage. This endpoint provides the necessary information to complete the file upload process.  Supports both single file and bulk upload requests. For bulk uploads, pass an array of upload objects (maximum 100 items). The response format matches the request format - a single object for single file requests, or an array for bulk requests.  Example CURL command (single file): &#x60;&#x60;&#x60;   curl -X POST https://lilt.com/v2/upload/s3/params?key&#x3D;API_KEY \\   --header \&quot;Content-Type: application/json\&quot; \\   --data-raw &#39;{     \&quot;filename\&quot;: \&quot;example.json\&quot;,     \&quot;type\&quot;: \&quot;application/json\&quot;,     \&quot;metadata\&quot;: {       \&quot;size\&quot;: 1024,       \&quot;labels\&quot;: [\&quot;important\&quot;, \&quot;review-needed\&quot;]     }   }&#39; &#x60;&#x60;&#x60;  Example CURL command (bulk upload): &#x60;&#x60;&#x60;   curl -X POST https://lilt.com/v2/upload/s3/params?key&#x3D;API_KEY \\   --header \&quot;Content-Type: application/json\&quot; \\   --data-raw &#39;[     {       \&quot;filename\&quot;: \&quot;file1.json\&quot;,       \&quot;type\&quot;: \&quot;application/json\&quot;,       \&quot;metadata\&quot;: { \&quot;size\&quot;: 1024 }     },     {       \&quot;filename\&quot;: \&quot;file2.txt\&quot;,       \&quot;type\&quot;: \&quot;text/plain\&quot;,       \&quot;metadata\&quot;: { \&quot;size\&quot;: 2048 }     }   ]&#39; &#x60;&#x60;&#x60; 

### Example
```java
// Import classes:
import com.lilt.client.ApiClient;
import com.lilt.client.ApiException;
import com.lilt.client.Configuration;
import com.lilt.client.auth.*;
import com.lilt.client.models.*;
import com.lilt.client.api.UploadsApi;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = Configuration.getDefaultApiClient();
    defaultClient.setBasePath("https://api.lilt.com");
    
    // Configure HTTP basic authorization: BasicAuth
    // Use your REST API key as both username and password.
    HttpBasicAuth BasicAuth = (HttpBasicAuth) defaultClient.getAuthentication("BasicAuth");
    BasicAuth.setUsername("YOUR API KEY");
    BasicAuth.setPassword("YOUR API KEY");

    UploadsApi apiInstance = new UploadsApi(defaultClient);
    InitiateUploadBody initiateUploadBody = new InitiateUploadBody(); // InitiateUploadBody | 
    try {
      InlineResponse2002 result = apiInstance.initiateS3Upload(initiateUploadBody);
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println("Exception when calling UploadsApi#initiateS3Upload");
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
 **initiateUploadBody** | [**InitiateUploadBody**](InitiateUploadBody.md)|  |

### Return type

[**InlineResponse2002**](InlineResponse2002.md)

### Authorization

[ApiKeyAuth](../README.md#ApiKeyAuth), [BasicAuth](../README.md#BasicAuth)

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
**200** | Upload initialization information. Returns a single object for single file requests, or an array of objects for bulk requests.  |  -  |
**0** | Unexpected error |  -  |

<a name="signUploadPart"></a>
# **signUploadPart**
> InlineResponse2005 signUploadPart(uploadId, partNumber, s3Key, size)

Sign Upload Part

Get a signed URL for uploading a specific part of a multipart upload.  Make sure to set the part size to 8MB (8388608 bytes).  Example CURL command: &#x60;&#x60;&#x60;   curl -X GET \&quot;https://lilt.com/v2/upload/s3/multipart/abc123def456/1?key&#x3D;API_KEY&amp;key&#x3D;uploads/user123/file456.zip&amp;size&#x3D;5242880\&quot; &#x60;&#x60;&#x60; 

### Example
```java
// Import classes:
import com.lilt.client.ApiClient;
import com.lilt.client.ApiException;
import com.lilt.client.Configuration;
import com.lilt.client.auth.*;
import com.lilt.client.models.*;
import com.lilt.client.api.UploadsApi;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = Configuration.getDefaultApiClient();
    defaultClient.setBasePath("https://api.lilt.com");
    
    // Configure HTTP basic authorization: BasicAuth
    // Use your REST API key as both username and password.
    HttpBasicAuth BasicAuth = (HttpBasicAuth) defaultClient.getAuthentication("BasicAuth");
    BasicAuth.setUsername("YOUR API KEY");
    BasicAuth.setPassword("YOUR API KEY");

    UploadsApi apiInstance = new UploadsApi(defaultClient);
    String uploadId = "uploadId_example"; // String | Multipart upload ID from initiate response
    Integer partNumber = 56; // Integer | Part number (1-based)
    String s3Key = "s3Key_example"; // String | Upload key from initiate response
    Integer size = 56; // Integer | Size of this part in bytes
    try {
      InlineResponse2005 result = apiInstance.signUploadPart(uploadId, partNumber, s3Key, size);
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println("Exception when calling UploadsApi#signUploadPart");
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
 **uploadId** | **String**| Multipart upload ID from initiate response |
 **partNumber** | **Integer**| Part number (1-based) |
 **s3Key** | **String**| Upload key from initiate response |
 **size** | **Integer**| Size of this part in bytes |

### Return type

[**InlineResponse2005**](InlineResponse2005.md)

### Authorization

[ApiKeyAuth](../README.md#ApiKeyAuth), [BasicAuth](../README.md#BasicAuth)

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
**200** | Signed URL for part upload. |  -  |
**0** | Unexpected error |  -  |

