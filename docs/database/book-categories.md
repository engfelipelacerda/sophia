# BookCategory Entity

## Description

Represents the Many-to-Many relationship between books and categories.

This association allows a book to belong to multiple categories and a category to classify multiple books.

## Attributes

| Attribute | Data Type | Constraints | Description |
|---|---|---|---|
| book_id | UUID | Primary Key, Foreign Key | References the associated book. |
| category_id | UUID | Primary Key, Foreign Key | References the associated category. |

## Relationships

- Each record references exactly one book.
- Each record references exactly one category.
- A book can belong to multiple categories.
- A category can be associated with multiple books.

## Business Rules

- A book-category association must reference an existing book and category.
- The same category cannot be associated with the same book more than once.

## Notes

- This table uses a composite primary key consisting of `(book_id, category_id)`.
- No additional UUID identifier is required because the combination of both foreign keys uniquely identifies the association.
- The relationship does not contain additional attributes.