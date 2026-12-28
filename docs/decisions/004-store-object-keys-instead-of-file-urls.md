# ADR 003: Store Object Keys Instead of File URLs

- **Status:** Accepted
- **Date:** 2026-12-28

## Context

Sophia needs to store user profile pictures using an external object storage service, such as Cloudflare R2.

Initially, the database was planned to store the complete URL of each profile picture.

However, storing complete URLs creates a dependency on the storage provider's URL structure and makes it harder to change providers or storage configurations in the future.

## Decision

The application will store the object key of each file in PostgreSQL instead of its complete URL.

For example:

- **Object key:** `users/{userId}/profile.jpg`
- **Storage provider:** Cloudflare R2

The backend will use the stored object key to generate or retrieve a URL when the frontend needs to access the file.

The `profile_picture_url` column will therefore be replaced with `profile_picture_key`.

## Consequences

### Positive

- Reduces dependency on the storage provider's URL structure.
- Makes it easier to change storage providers or configurations.
- Allows the backend to generate URLs dynamically.
- Supports private files accessed through temporary URLs, such as presigned URLs.

### Negative

- The backend needs additional logic to generate URLs using the stored object key.
- Retrieving profile pictures requires communication with the storage service or its URL-generation mechanism.

## Alternatives Considered

### Store Complete File URLs

Store the complete URL of each file directly in PostgreSQL.

This approach is simpler because the frontend can use the URL directly. However, changing storage providers or URL configurations may require updating stored URLs.

This alternative was rejected in favor of storing object keys.