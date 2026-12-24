# UserBook Entity

## Description

Represents the relationship between a user and a book in their personal library.

Unlike a simple Many-to-Many relationship, this association contains user-specific information, such as reading status and reading progress.

## Attributes

| Attribute | Data Type | Constraints | Description |
|---|---|---|---|
| id | UUID | Primary Key | Unique identifier for the user-book association. |
| user_id | UUID | NOT NULL, Foreign Key | References the user who owns the book in their library. |
| book_id | UUID | NOT NULL, Foreign Key | References the associated book. |
| reading_status | VARCHAR(30) | NOT NULL | Current reading status. Possible values: NOT_STARTED, STARTED, COMPLETED. |
| current_page | INTEGER | NULL | Current reading page. |
| added_at | TIMESTAMP | NOT NULL | Date the book was added to the user's library. |
| started_at | TIMESTAMP | NULL | Date the user started reading the book. |
| finished_at | TIMESTAMP | NULL | Date the user finished reading the book. |

## Relationships

- Each UserBook record belongs to exactly one user.
- Each UserBook record references exactly one book.
- A user can have multiple books in their library.
- A book can belong to multiple users' libraries.

## Business Rules

- A user cannot add the same book to their library more than once.
- Reading status must be one of the following values: NOT_STARTED, STARTED, COMPLETED.
- Current page is optional.
- Started and finished dates are optional.
- Each association must reference an existing user and book.

## Notes

- This entity represents a Many-to-Many relationship between users and books.
- The association is modeled as a separate entity because it contains additional attributes.
- A unique constraint on `(user_id, book_id)` prevents duplicate associations for the same user and book.
