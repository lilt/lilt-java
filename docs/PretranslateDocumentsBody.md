

# PretranslateDocumentsBody

## Properties

Name | Type | Description | Notes
------------ | ------------- | ------------- | -------------
**id** | **Object** | A Document id, or an array of Document ids, to pretranslate. | 
**mode** | [**ModeEnum**](#ModeEnum) | Pretranslation mode. Defaults to &#x60;TM&#x60;. |  [optional]
**autoAccept** | **Boolean** | Auto-accept segments with 100% translation memory matches. Defaults to your organization&#39;s &#x60;Accept and lock exact matches&#x60; setting. |  [optional]
**caseSensitive** | **Boolean** | Use case-sensitive translation memory matching. Defaults to your organization&#39;s &#x60;Use case sensitive translation memory matching&#x60; setting. |  [optional]
**attributeToCreator** | **Boolean** | Attribute translation authorship of exact matches to the author of the document. Defaults to your organization&#39;s &#x60;Translation authorship&#x60; setting. |  [optional]



## Enum: ModeEnum

Name | Value
---- | -----
TM | &quot;TM&quot;
TM_MT | &quot;TM+MT&quot;



