# ADR 002: Use PostgreSQL as the Database

- **Status:** Accepted
- **Date:** 2026-12-21

## Context

Sophia requires a relational database to store structured information and maintain relationships between users, books, reading progress, notes, friendships, and other application data.

The database must support relational integrity, transactions, and complex queries as the application evolves.

## Decision

Use PostgreSQL as the primary relational database management system (RDBMS).

## Rationale

- PostgreSQL provides strong relational database capabilities.
- It supports foreign keys, constraints, indexes, and transactions.
- It offers support for UUID identifiers.
- It provides advanced querying capabilities.
- It integrates with Java and Spring Boot through established tools such as Hibernate and Spring Data JPA.
- It is open-source and widely adopted.

## Consequences

### Positive

- Reliable relational data management.
- Strong data integrity through constraints and relationships.
- Good integration with the Spring ecosystem.
- Support for advanced database features as the application grows.

### Negative

- Requires database administration and configuration.
- Deployment requires a PostgreSQL-compatible hosting environment.
- Some PostgreSQL-specific features may reduce portability to other database systems.

