

# FilterConfig

## Properties

Name | Type | Description | Notes
------------ | ------------- | ------------- | -------------
**id** | **Integer** | The unique identifier for the filter configuration. |  [optional]
**isDefault** | **Boolean** | Indicates if the filter configuration is the default. |  [optional]
**filterConfig** | **String** | The filter configuration. |  [optional]
**filterName** | **String** | The name of the filter. |  [optional]
**configName** | **String** | The name of the configuration. |  [optional]
**configDescription** | **String** | The description of the configuration. |  [optional]
**subfilters** | **String** | The subfilters. |  [optional]
**segmentationConfigSetting** | [**SegmentationConfigSettingEnum**](#SegmentationConfigSettingEnum) | The segmentation configuration setting. |  [optional]
**srx** | **String** | The SRX (Segmentation Rules eXchange) data. |  [optional]
**segmentationConfigName** | **String** | The name of the segmentation configuration. |  [optional]
**domains** | [**List&lt;DomainReference&gt;**](DomainReference.md) | The domains associated with the filter configuration. |  [optional]
**createdAt** | **OffsetDateTime** | The creation timestamp. |  [optional]
**updatedAt** | **OffsetDateTime** | The last update timestamp. |  [optional]
**_default** | **Boolean** | Indicates if the filter configuration is the default. |  [optional]



## Enum: SegmentationConfigSettingEnum

Name | Value
---- | -----
SENTENCE | &quot;SENTENCE&quot;



