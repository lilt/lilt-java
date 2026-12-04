

# ProjectCreateParameters

## Properties

Name | Type | Description | Notes
------------ | ------------- | ------------- | -------------
**name** | **String** | A name for the Project. | 
**memoryId** | **Integer** | The Memory to associate with this new Project. | 
**jobId** | **Integer** | The Job to associate with this new Project. If a Job ID is not provided then a new Job will be created to contain the Project.  |  [optional]
**dueDate** | **Integer** | The due date. Measured in seconds since the Unix epoch. |  [optional]
**metadata** | **Object** | A JSON object of key/value string pairs. Stores custom project information. |  [optional]
**workflowTemplateId** | **Integer** | The workflow template used to create this project. WorkflowTemplateIds can be retrieved via the /workflows/templates endpoint. If not specified then the organization default workflowTemplateId will be used. |  [optional]
**workflowTemplateName** | **String** | Name of the workflow for the project, if a workflowTemplateId is passed, this field will be ignored. |  [optional]
**llmProvider** | **String** | The LLM provider to use for the project. Defaults to \&quot;neural\&quot;. |  [optional]
**externalModelId** | **Integer** | An optional parameter to specify a third-party model ID to use for translation. This allows you to use external MT providers instead of Lilt&#39;s built-in MT system. Must match the chosen llm_provider. |  [optional]
**isPlural** | **Boolean** | Whether the documents in this project contain ICU plural forms. |  [optional]
**requireBatchQaTranslator** | **Boolean** | Whether to require batch QA from the translator side. |  [optional]
**enablePromptLabeling** | **Boolean** | Whether to enable prompt labeling for the project. |  [optional]
**jobType** | [**JobTypeEnum**](#JobTypeEnum) | (Optional) A specialized job type for advanced features. |  [optional]
**additionalGuidelines** | **String** | (Optional) Additional instructions or guidelines. |  [optional]
**isEnhancedHumanAiOptimized** | **Boolean** | Whether the project is enhanced with AI optimization. |  [optional]
**domainId** | **Integer** | A domain ID to categorize this project under. |  [optional]



## Enum: JobTypeEnum

Name | Value
---- | -----
TRANSLATION | &quot;TRANSLATION&quot;
PROMPT_RESPONSE | &quot;PROMPT_RESPONSE&quot;



