

# CreateApiKeyRequest

Request body for creating a new API key.
## Properties

Name | Type | Description | Notes
------------ | ------------- | ------------- | -------------
**name** | **String** | A human-readable label for the key (1–255 characters). | 
**expiresAt** | **OffsetDateTime** | Optional ISO-8601 expiry timestamp. Must be in the future. Omit for a non-expiring key. |  [optional]
**userId** | **Integer** | Optional. When provided by an admin, mints the key on behalf of this user. The target user must already have a grant in the current organization. Defaults to the authenticated caller. |  [optional]



