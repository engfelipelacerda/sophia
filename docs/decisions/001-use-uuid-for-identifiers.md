
# ADR 001: Use UUID for Entity Identifiers

- **Status:** Accepted
- **Date:** 2026-12-21

## Context

The application needs a consistent strategy for identifying database entities.

Two common approaches are sequential numeric identifiers (such as `BIGINT`) and UUIDs (Universally Unique Identifiers).

Sophia may eventually support multiple users, shared resources, and interactions between different users. A globally unique identifier strategy can help avoid identifier collisions when data is created across different environments or systems.

## Decision

Use UUID (Universally Unique Identifier) as the primary key type for database entities.

## Rationale

- UUIDs provide a practically unique identifier without relying on a centralized sequence.
- They can be generated independently of the database.
- They make it easier to reference entities across different systems.
- They avoid exposing simple sequential identifiers in URLs and API responses.

## Consequences

### Positive

- Identifiers can be generated independently by different application instances.
- Lower risk of identifier collisions when integrating data from different systems.
- Consistent identifier strategy across entities.

### Negative

- UUIDs require more storage than sequential numeric identifiers.
- They are larger and less readable.
- Indexes using UUIDs may have different performance characteristics compared to sequential identifiers.

