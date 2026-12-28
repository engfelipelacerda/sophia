# User Entity

## Description

Represents a user registered on the Sophia platform.

Each user has a personal account and can manage their own library, notes, reading progress, and friendships.

## Attributes

| Attribute | Data Type | Constraints | Description |
|---|---|---|---|
| id | UUID | Primary Key | Unique user identifier. |
| name | VARCHAR(255) | NOT NULL | User's display name. |
| email | VARCHAR(255) | NOT NULL, UNIQUE | User's email address. |
| password | VARCHAR(255) | NOT NULL | Hashed user password. |
| profile_picture_key | VARCHAR(1024) | NULL | Object key referencing the user's profile picture stored in Cloudflare R2. |
| created_at | TIMESTAMP | NOT NULL | Account creation date. |
| updated_at | TIMESTAMP | NOT NULL | Last account update date. |

## Relationships

- A user can have multiple books in their personal library.
- A user can create multiple notes.
- A user can have multiple friendships.
- A user can participate in multiple conversations.

## Business Rules

- Name must not be null.
- Each email address must be unique and not null.
- Passwords must never be stored in plain text.
- A user can only modify their own account information.
- Profile pictures are optional.
- Profile picture files are stored in Cloudflare R2, while their corresponding object key is stored in the database.
- The account creation date must be automatically generated.
- The account update date must automatically receive the date and time of the record's last update.

## Notes

- The password must be stored as a secure hash generated using BCrypt, not as plain text.
- Profile pictures are stored in Cloudflare R2. PostgreSQL only stores the corresponding object key.
- The backend uses the object key to generate a URL for accessing the profile picture.