# Book Entity

## Description

Represents a book registered on the Sophia platform.

Books can be imported from Google Books or registered manually. Users can add books to their personal libraries and track their reading progress.

## Attributes

| Attribute | Data Type | Constraints | Description |
|---|---|---|---|
| id | UUID | Primary Key | Unique book identifier within Sophia. |
| google_books_id | VARCHAR(100) | NULL, UNIQUE | Identifier of the book in Google Books. |
| title | VARCHAR(255) | NOT NULL | Book title. |
| subtitle | VARCHAR(255) | NULL | Book subtitle. |
| description | TEXT | NULL | Book description or synopsis. |
| isbn10 | VARCHAR(10) | NULL | ISBN-10 identifier. |
| isbn13 | VARCHAR(13) | NULL | ISBN-13 identifier. |
| publisher | VARCHAR(255) | NULL | Book publisher. |
| published_date | VARCHAR(30) | NULL | Original publication date information. |
| page_count | INTEGER | NULL | Total number of pages. |
| maturity_rating | VARCHAR(20) | NULL | Content maturity rating. Possible values: NOT_MATURE, MATURE. |
| language | VARCHAR(10) | NULL | Book language code. |
| thumbnail_url | VARCHAR(2048) | NULL | URL referencing the book cover thumbnail. |
| small_thumbnail_url | VARCHAR(2048) | NULL | URL referencing the smaller book cover thumbnail. |
| created_at | TIMESTAMP | NOT NULL | Record creation date. |
| updated_at | TIMESTAMP | NOT NULL | Last record update date. |

## Relationships

- A book can belong to multiple users' personal libraries through `user_books`.
- A book can have multiple authors through `books_authors`.
- A book can have multiple categories through `books_categories`.

## Business Rules

- Every book must have a title.
- Google Books integration is optional. Books can be registered manually.
- Google Books IDs must be unique when provided.
- ISBN identifiers are optional.
- Publication date is stored as text to accommodate different formats returned by Google Books, such as `2024`, `2024-05`, and `2024-05-20`.
- Maturity rating is optional.

## Notes

- The `id` field is Sophia's internal identifier and is independent of Google Books.
- Cover images are stored externally. PostgreSQL only stores their corresponding URLs.
- The `google_books_id` field allows Sophia to associate a book with its corresponding Google Books record.
