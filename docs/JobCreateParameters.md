

# JobCreateParameters

## Properties

Name | Type | Description | Notes
------------ | ------------- | ------------- | -------------
**name** | **String** | A name for the Job. | 
**languagePairs** | [**List&lt;LanguagePair&gt;**](LanguagePair.md) | Language pairs is a set of one or more pairs that includes source language, source locale(optional), target language, target locale(optional), and memoryId. | 
**fileIds** | **List&lt;Integer&gt;** | A list of file ids to upload to job creation. | 
**due** | **String** | An ISO string date representing job due date. |  [optional]
**srcLang** | **String** | 2-letter ISO source language code | 
**srcLocale** | **String** | 2-letter source language code | 
**isPlural** | **Boolean** | A boolean value representing if the files have plurals. |  [optional]
**workflowTemplateId** | **Integer** | ID of the workflow template to be used. Use the [workflows templates endpoint](#tag/Workflows/operation/getWorkflowTemplates) to get the list of available workflows. |  [optional]
**domainId** | **Integer** | ID of the domain to be used. Use the [domains endpoint](#tag/Domains/operation/getDomains) to get the list of available domains. |  [optional]
**requireQuotationApproval** | **Boolean** | When set to &#x60;true&#x60;, the Job enters &#x60;AWAITING_QUOTE&#x60; status after creation. Documents are created, but translation does not start and auto-assignment is suppressed until a quote is approved.  A PM creates a manual estimate, and the same user associated with the API key used to create the Job will receive the approval notification email and can approve or reject the quote. Alternatively, anyone in a Customer, Manager, or Admin role can approve or reject the quote.   Job status flow: &#x60;Job created&#x60; → &#x60;Awaiting Quote&#x60; → &#x60;Awaiting Quote Approval&#x60; → &#x60;In Progress&#x60;. |  [optional]



