

# ApiKey

A user API key. The plaintext secret is never returned after creation; only the prefix is stored for display purposes.
## Properties

Name | Type | Description | Notes
------------ | ------------- | ------------- | -------------
**id** | **String** | The unique identifier for the API key. | 
**name** | **String** | A human-readable label for the key. | 
**prefix** | **String** | The first 8 characters of the key&#39;s random portion — the part that follows the &#x60;lilt_&#x60; prefix. Safe to display. | 
**createdAt** | **OffsetDateTime** | ISO-8601 timestamp when the key was created. | 
**expiresAt** | **OffsetDateTime** | ISO-8601 timestamp when the key expires, or null if it does not expire. |  [optional]
**lastUsedAt** | **OffsetDateTime** | ISO-8601 timestamp of the last successful authentication, or null. |  [optional]
**revokedAt** | **OffsetDateTime** | ISO-8601 timestamp when the key was revoked, or null if still active. |  [optional]
**ownerEmail** | **String** | Email address of the user who owns the key. Returned by the list endpoint; omitted by &#x60;GET /v2/api-keys/{id}&#x60;. |  [optional]
**ownerUserId** | **Integer** | Numeric identifier of the user who owns the key. Returned by the list endpoint; omitted by &#x60;GET /v2/api-keys/{id}&#x60;. |  [optional]



