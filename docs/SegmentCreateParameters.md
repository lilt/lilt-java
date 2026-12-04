

# SegmentCreateParameters

## Properties

Name | Type | Description | Notes
------------ | ------------- | ------------- | -------------
**memoryId** | **Integer** | A unique Memory identifier. |  [optional]
**documentId** | **Integer** | A unique Document identifier. |  [optional]
**source** | **String** | The source string. | 
**target** | **String** | The target string. |  [optional]
**shouldApplySegmentation** | **Boolean** | A flag for whether this segment should be broken down into smaller segments. If this is true then the response is an array of segments. |  [optional]
**srcLang** | **String** | A two letter language code for the source language. Required if &#x60;shouldApplySegmentation&#x60; is enabled. |  [optional]



