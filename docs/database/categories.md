# Category Entity

## Description

Represents a category used to classify books registered on the Sophia platform.

Categories allow books to be organized and filtered by subject or genre.

## Attributes

| Attribute | Data Type | Constraints | Description |
|---|---|---|---|
| id | UUID | Primary Key | Unique category identifier. |
| name | VARCHAR(255) | NOT NULL, UNIQUE | Category name. |
| created_at | TIMESTAMP | NOT NULL | Record creation date. |
| updated_at | TIMESTAMP | NOT NULL | Last record update date. |

## Relationships

- A category can be associated with multiple books through `books_categories`.
- A book can belong to multiple categories.

## Business Rules

- Every category must have a name.
- Category names must be unique.
- A category can be associated with multiple books.
- The same category should not be associated with the same book more than once.

## Notes

- The relationship between books and categories is Many-to-Many.
- The `books_categories` table manages this relationship using a composite primary key.
