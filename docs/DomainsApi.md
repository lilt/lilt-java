# DomainsApi

All URIs are relative to *https://api.lilt.com*

Method | HTTP request | Description
------------- | ------------- | -------------
[**getDomains**](DomainsApi.md#getDomains) | **GET** /v3/domains | Retrieve Domains


<a name="getDomains"></a>
# **getDomains**
> DomainList getDomains(key)

Retrieve Domains

Retrieve a list of Domains associated with the Organization&#39;s API key.  Each Domain contains potentially 4 Arrays related to the Domain these are as follows: - models - the list of models associated with the Domain - filterConfigs - the list of filterConfigs associated with the Domain - domainMetadata - the list of Domain specific options that have been configured for this domain. 

### Example
```java
// Import classes:
import com.lilt.client.ApiClient;
import com.lilt.client.ApiException;
import com.lilt.client.Configuration;
import com.lilt.client.auth.*;
import com.lilt.client.models.*;
import com.lilt.client.api.DomainsApi;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = Configuration.getDefaultApiClient();
    defaultClient.setBasePath("https://api.lilt.com");
    
    // Configure HTTP basic authorization: BasicAuth
    // Use your REST API key as both username and password.
    HttpBasicAuth BasicAuth = (HttpBasicAuth) defaultClient.getAuthentication("BasicAuth");
    BasicAuth.setUsername("YOUR API KEY");
    BasicAuth.setPassword("YOUR API KEY");

    DomainsApi apiInstance = new DomainsApi(defaultClient);
    String key = "key_example"; // String | the ApiKey used to authenticate with LILT, used to look up the Organization's domain information.
    try {
      DomainList result = apiInstance.getDomains(key);
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println("Exception when calling DomainsApi#getDomains");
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
 **key** | **String**| the ApiKey used to authenticate with LILT, used to look up the Organization&#39;s domain information. |

### Return type

[**DomainList**](DomainList.md)

### Authorization

[ApiKeyAuth](../README.md#ApiKeyAuth), [BasicAuth](../README.md#BasicAuth)

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
**200** | OK |  -  |
**404** | Not Found |  -  |

