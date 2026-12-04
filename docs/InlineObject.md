

# InlineObject

## Properties

Name | Type | Description | Notes
------------ | ------------- | ------------- | -------------
**webhookName** | **String** | The name of the webhook configuration. |  [optional]
**webhookUrl** | **URI** | The URL to which the webhook notifications will be sent. |  [optional]
**eventType** | [**List&lt;EventTypeEnum&gt;**](#List&lt;EventTypeEnum&gt;) | The list of event types that will trigger the webhook notification. |  [optional]



## Enum: List&lt;EventTypeEnum&gt;

Name | Value
---- | -----
JOB_DELIVER | &quot;JOB_DELIVER&quot;
JOB_UPDATE | &quot;JOB_UPDATE&quot;
PROJECT_DELIVER | &quot;PROJECT_DELIVER&quot;
PROJECT_UPDATE | &quot;PROJECT_UPDATE&quot;
INSTANT_TRANSLATE_COMPLETED | &quot;INSTANT_TRANSLATE_COMPLETED&quot;
INSTANT_TRANSLATE_FAILED | &quot;INSTANT_TRANSLATE_FAILED&quot;



