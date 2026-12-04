# ApiKeysApi

All URIs are relative to *https://api.lilt.com*

Method | HTTP request | Description
------------- | ------------- | -------------
[**createApiKey**](ApiKeysApi.md#createApiKey) | **POST** /v2/api-keys | Create an API key
[**getApiKey**](ApiKeysApi.md#getApiKey) | **GET** /v2/api-keys/{id} | Get an API key
[**listApiKeys**](ApiKeysApi.md#listApiKeys) | **GET** /v2/api-keys | List API keys
[**permanentlyDeleteApiKey**](ApiKeysApi.md#permanentlyDeleteApiKey) | **DELETE** /v2/api-keys/{id}/permanent | Remove an API key from listings
[**revokeApiKey**](ApiKeysApi.md#revokeApiKey) | **DELETE** /v2/api-keys/{id} | Revoke an API key
[**rotateApiKey**](ApiKeysApi.md#rotateApiKey) | **POST** /v2/api-keys/{id}/rotate | Rotate an API key


<a name="createApiKey"></a>
# **createApiKey**
> ApiKeyWithSecret createApiKey(createApiKeyRequest)

Create an API key

Mint a new &#x60;lilt_*&#x60; API key under the caller&#39;s current organization. Requires the &#x60;apiKey.write&#x60; permission.  The plaintext secret is returned in the &#x60;key&#x60; field of the response and is shown exactly once — store it securely, as it cannot be retrieved again. The optional &#x60;userId&#x60; lets an admin create a key on behalf of another user who already has a grant in the current organization. 

### Example
```java
// Import classes:
import com.lilt.client.ApiClient;
import com.lilt.client.ApiException;
import com.lilt.client.Configuration;
import com.lilt.client.auth.*;
import com.lilt.client.models.*;
import com.lilt.client.api.ApiKeysApi;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = Configuration.getDefaultApiClient();
    defaultClient.setBasePath("https://api.lilt.com");
    
    // Configure HTTP basic authorization: BasicAuth
    // Use your REST API key as both username and password.
    HttpBasicAuth BasicAuth = (HttpBasicAuth) defaultClient.getAuthentication("BasicAuth");
    BasicAuth.setUsername("YOUR API KEY");
    BasicAuth.setPassword("YOUR API KEY");

    ApiKeysApi apiInstance = new ApiKeysApi(defaultClient);
    CreateApiKeyRequest createApiKeyRequest = new CreateApiKeyRequest(); // CreateApiKeyRequest | API key creation parameters.
    try {
      ApiKeyWithSecret result = apiInstance.createApiKey(createApiKeyRequest);
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println("Exception when calling ApiKeysApi#createApiKey");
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
 **createApiKeyRequest** | [**CreateApiKeyRequest**](CreateApiKeyRequest.md)| API key creation parameters. |

### Return type

[**ApiKeyWithSecret**](ApiKeyWithSecret.md)

### Authorization

[ApiKeyAuth](../README.md#ApiKeyAuth), [BasicAuth](../README.md#BasicAuth)

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
**201** | The created API key, including the plaintext secret (shown once only). |  -  |
**400** | Invalid request. Causes include: &#x60;expiresAt&#x60; is not a future ISO-8601 timestamp; the target &#x60;userId&#x60; has no grant in the organization; &#x60;name&#x60; is missing, empty, or longer than 255 characters; an unrecognized field was sent; or the authenticated user has no active organization. |  -  |
**401** | The request is not authenticated. |  -  |
**403** | The caller does not hold &#x60;apiKey.write&#x60; on the current organization. |  -  |
**0** | Unexpected error. |  -  |

<a name="getApiKey"></a>
# **getApiKey**
> ApiKey getApiKey(id)

Get an API key

Retrieve a single API key in the caller&#39;s current organization.  Keys belonging to other organizations return &#x60;404&#x60;. Within the current organization, the caller must own the key or hold the &#x60;apiKey.read&#x60; permission. 

### Example
```java
// Import classes:
import com.lilt.client.ApiClient;
import com.lilt.client.ApiException;
import com.lilt.client.Configuration;
import com.lilt.client.auth.*;
import com.lilt.client.models.*;
import com.lilt.client.api.ApiKeysApi;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = Configuration.getDefaultApiClient();
    defaultClient.setBasePath("https://api.lilt.com");
    
    // Configure HTTP basic authorization: BasicAuth
    // Use your REST API key as both username and password.
    HttpBasicAuth BasicAuth = (HttpBasicAuth) defaultClient.getAuthentication("BasicAuth");
    BasicAuth.setUsername("YOUR API KEY");
    BasicAuth.setPassword("YOUR API KEY");

    ApiKeysApi apiInstance = new ApiKeysApi(defaultClient);
    String id = "id_example"; // String | The API key's unique identifier.
    try {
      ApiKey result = apiInstance.getApiKey(id);
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println("Exception when calling ApiKeysApi#getApiKey");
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
 **id** | **String**| The API key&#39;s unique identifier. |

### Return type

[**ApiKey**](ApiKey.md)

### Authorization

[ApiKeyAuth](../README.md#ApiKeyAuth), [BasicAuth](../README.md#BasicAuth)

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
**200** | The API key. |  -  |
**400** | The authenticated user has no active organization. |  -  |
**401** | The request is not authenticated. |  -  |
**403** | The caller does not own the key and lacks &#x60;apiKey.read&#x60;. |  -  |
**404** | API key not found, or belongs to another organization. |  -  |
**0** | Unexpected error. |  -  |

<a name="listApiKeys"></a>
# **listApiKeys**
> List&lt;ApiKey&gt; listApiKeys()

List API keys

Retrieve all non-deleted API keys scoped to the caller&#39;s current organization.  Callers with the &#x60;apiKey.read&#x60; permission see all keys in the organization; all other callers see only their own keys. The plaintext secret is never returned by this endpoint — only the key prefix is shown. 

### Example
```java
// Import classes:
import com.lilt.client.ApiClient;
import com.lilt.client.ApiException;
import com.lilt.client.Configuration;
import com.lilt.client.auth.*;
import com.lilt.client.models.*;
import com.lilt.client.api.ApiKeysApi;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = Configuration.getDefaultApiClient();
    defaultClient.setBasePath("https://api.lilt.com");
    
    // Configure HTTP basic authorization: BasicAuth
    // Use your REST API key as both username and password.
    HttpBasicAuth BasicAuth = (HttpBasicAuth) defaultClient.getAuthentication("BasicAuth");
    BasicAuth.setUsername("YOUR API KEY");
    BasicAuth.setPassword("YOUR API KEY");

    ApiKeysApi apiInstance = new ApiKeysApi(defaultClient);
    try {
      List<ApiKey> result = apiInstance.listApiKeys();
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println("Exception when calling ApiKeysApi#listApiKeys");
      System.err.println("Status code: " + e.getCode());
      System.err.println("Reason: " + e.getResponseBody());
      System.err.println("Response headers: " + e.getResponseHeaders());
      e.printStackTrace();
    }
  }
}
```

### Parameters
This endpoint does not need any parameter.

### Return type

[**List&lt;ApiKey&gt;**](ApiKey.md)

### Authorization

[ApiKeyAuth](../README.md#ApiKeyAuth), [BasicAuth](../README.md#BasicAuth)

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
**200** | An array of API key objects. |  -  |
**400** | The authenticated user has no active organization. |  -  |
**401** | The request is not authenticated. |  -  |
**0** | Unexpected error. |  -  |

<a name="permanentlyDeleteApiKey"></a>
# **permanentlyDeleteApiKey**
> permanentlyDeleteApiKey(id)

Remove an API key from listings

Remove an already-revoked or expired key from the list-keys response. The record is retained; this call only hides it from listings.  The key must already be revoked or expired — this call does not disable an active key. The caller must own the key or hold &#x60;apiKey.write&#x60; on the current organization. 

### Example
```java
// Import classes:
import com.lilt.client.ApiClient;
import com.lilt.client.ApiException;
import com.lilt.client.Configuration;
import com.lilt.client.auth.*;
import com.lilt.client.models.*;
import com.lilt.client.api.ApiKeysApi;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = Configuration.getDefaultApiClient();
    defaultClient.setBasePath("https://api.lilt.com");
    
    // Configure HTTP basic authorization: BasicAuth
    // Use your REST API key as both username and password.
    HttpBasicAuth BasicAuth = (HttpBasicAuth) defaultClient.getAuthentication("BasicAuth");
    BasicAuth.setUsername("YOUR API KEY");
    BasicAuth.setPassword("YOUR API KEY");

    ApiKeysApi apiInstance = new ApiKeysApi(defaultClient);
    String id = "id_example"; // String | The API key's unique identifier.
    try {
      apiInstance.permanentlyDeleteApiKey(id);
    } catch (ApiException e) {
      System.err.println("Exception when calling ApiKeysApi#permanentlyDeleteApiKey");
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
 **id** | **String**| The API key&#39;s unique identifier. |

### Return type

null (empty response body)

### Authorization

[ApiKeyAuth](../README.md#ApiKeyAuth), [BasicAuth](../README.md#BasicAuth)

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
**204** | API key removed from listings. |  -  |
**400** | The key is still active — revoke it or let it expire first — or the authenticated user has no active organization. |  -  |
**401** | The request is not authenticated. |  -  |
**403** | The caller does not own the key and lacks &#x60;apiKey.write&#x60;. |  -  |
**404** | API key not found, or belongs to another organization. |  -  |
**0** | Unexpected error. |  -  |

<a name="revokeApiKey"></a>
# **revokeApiKey**
> revokeApiKey(id)

Revoke an API key

Revoke an API key, preventing further authentication.  The operation is idempotent — revoking an already-revoked key still returns &#x60;204&#x60;. The caller must own the key or hold &#x60;apiKey.write&#x60; on the current organization. 

### Example
```java
// Import classes:
import com.lilt.client.ApiClient;
import com.lilt.client.ApiException;
import com.lilt.client.Configuration;
import com.lilt.client.auth.*;
import com.lilt.client.models.*;
import com.lilt.client.api.ApiKeysApi;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = Configuration.getDefaultApiClient();
    defaultClient.setBasePath("https://api.lilt.com");
    
    // Configure HTTP basic authorization: BasicAuth
    // Use your REST API key as both username and password.
    HttpBasicAuth BasicAuth = (HttpBasicAuth) defaultClient.getAuthentication("BasicAuth");
    BasicAuth.setUsername("YOUR API KEY");
    BasicAuth.setPassword("YOUR API KEY");

    ApiKeysApi apiInstance = new ApiKeysApi(defaultClient);
    String id = "id_example"; // String | The API key's unique identifier.
    try {
      apiInstance.revokeApiKey(id);
    } catch (ApiException e) {
      System.err.println("Exception when calling ApiKeysApi#revokeApiKey");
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
 **id** | **String**| The API key&#39;s unique identifier. |

### Return type

null (empty response body)

### Authorization

[ApiKeyAuth](../README.md#ApiKeyAuth), [BasicAuth](../README.md#BasicAuth)

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
**204** | API key revoked (or was already revoked). |  -  |
**400** | The authenticated user has no active organization. |  -  |
**401** | The request is not authenticated. |  -  |
**403** | The caller does not own the key and lacks &#x60;apiKey.write&#x60;. |  -  |
**404** | API key not found, or belongs to another organization. |  -  |
**0** | Unexpected error. |  -  |

<a name="rotateApiKey"></a>
# **rotateApiKey**
> ApiKeyWithSecret rotateApiKey(id)

Rotate an API key

Replace the prefix and secret of an existing API key, invalidating the previous secret and returning a new plaintext secret. The key&#39;s name and expiry are preserved.  The new secret is shown exactly once. Revoked keys cannot be rotated. The caller must own the key or hold &#x60;apiKey.write&#x60; on the current organization. The request body must be empty. 

### Example
```java
// Import classes:
import com.lilt.client.ApiClient;
import com.lilt.client.ApiException;
import com.lilt.client.Configuration;
import com.lilt.client.auth.*;
import com.lilt.client.models.*;
import com.lilt.client.api.ApiKeysApi;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = Configuration.getDefaultApiClient();
    defaultClient.setBasePath("https://api.lilt.com");
    
    // Configure HTTP basic authorization: BasicAuth
    // Use your REST API key as both username and password.
    HttpBasicAuth BasicAuth = (HttpBasicAuth) defaultClient.getAuthentication("BasicAuth");
    BasicAuth.setUsername("YOUR API KEY");
    BasicAuth.setPassword("YOUR API KEY");

    ApiKeysApi apiInstance = new ApiKeysApi(defaultClient);
    String id = "id_example"; // String | The API key's unique identifier.
    try {
      ApiKeyWithSecret result = apiInstance.rotateApiKey(id);
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println("Exception when calling ApiKeysApi#rotateApiKey");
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
 **id** | **String**| The API key&#39;s unique identifier. |

### Return type

[**ApiKeyWithSecret**](ApiKeyWithSecret.md)

### Authorization

[ApiKeyAuth](../README.md#ApiKeyAuth), [BasicAuth](../README.md#BasicAuth)

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
**200** | The rotated API key with its new plaintext secret (shown once only). |  -  |
**400** | The key has already been revoked and cannot be rotated, a non-empty request body was sent, or the authenticated user has no active organization. |  -  |
**401** | The request is not authenticated. |  -  |
**403** | The caller does not own the key and lacks &#x60;apiKey.write&#x60;. |  -  |
**404** | API key not found, or belongs to another organization. |  -  |
**0** | Unexpected error. |  -  |

