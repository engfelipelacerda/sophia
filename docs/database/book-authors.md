
# BookAuthor Entity

## Description

Represents the Many-to-Many relationship between books and authors.

This association allows a book to have multiple authors and an author to be associated with multiple books.

## Attributes

| Attribute | Data Type | Constraints | Description |
|---|---|---|---|
| book_id | UUID | Primary Key, Foreign Key | References the associated book. |
| author_id | UUID | Primary Key, Foreign Key | References the associated author. |

## Relationships

- Each record references exactly one book.
- Each record references exactly one author.
- A book can have multiple authors.
- An author can be associated with multiple books.

## Business Rules

- A book-author association must reference an existing book and author.
- The same author cannot be associated with the same book more than once.

## Notes

- This table uses a composite primary key consisting of `(book_id, author_id)`.
- No additional UUID identifier is required because the combination of both foreign keys uniquely identifies the association.
- The relationship does not contain additional attributes.