# Author Entity

## Description

Represents an author associated with one or more books registered on the Sophia platform.

## Attributes

| Attribute | Data Type | Constraints | Description |
|---|---|---|---|
| id | UUID | Primary Key | Unique author identifier. |
| name | VARCHAR(255) | NOT NULL | Author's name. |
| created_at | TIMESTAMP | NOT NULL | Record creation date. |
| updated_at | TIMESTAMP | NOT NULL | Last record update date. |

## Relationships

- An author can be associated with multiple books through `books_authors`.
- A book can have multiple authors.

## Business Rules

- Every author must have a name.
- An author can be associated with multiple books.
- The same author should not be associated with the same book more than once.

## Notes

- The relationship between books and authors is Many-to-Many.
- The `books_authors` table manages this relationship using a composite primary key.
