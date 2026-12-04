

# ApiKeyWithSecret

A newly created or rotated API key, including the plaintext secret. The secret is shown exactly once and cannot be retrieved again. Note that `lastUsedAt` and `revokedAt` are not returned by the create and rotate operations.
## Properties

Name | Type | Description | Notes
------------ | ------------- | ------------- | -------------
**id** | **String** | The unique identifier for the API key. | 
**name** | **String** | A human-readable label for the key. | 
**prefix** | **String** | The first 8 characters of the key&#39;s random portion — the part that follows the &#x60;lilt_&#x60; prefix. Safe to display. | 
**key** | **String** | The full plaintext API key (&#x60;lilt_&#x60; followed by 40 hex characters). Shown once only. | 
**createdAt** | **OffsetDateTime** | ISO-8601 timestamp when the key was created. | 
**expiresAt** | **OffsetDateTime** | ISO-8601 timestamp when the key expires, or null if it does not expire. |  [optional]
**ownerEmail** | **String** | Email address of the user who owns the key. Returned when creating a key; omitted when rotating one. |  [optional]
**ownerUserId** | **Integer** | Numeric identifier of the user who owns the key. Returned when creating a key; omitted when rotating one. |  [optional]



