CREATE TABLE "users" (
  "id" uuid PRIMARY KEY,
  "name" varchar(255) NOT NULL,
  "email" varchar(255) UNIQUE NOT NULL,
  "password" varchar(255) NOT NULL,
  "profile_picture_url" varchar(2048),
  "created_at" timestamp NOT NULL,
  "updated_at" timestamp NOT NULL
);

CREATE TABLE "books" (
  "id" uuid PRIMARY KEY,
  "google_books_id" varchar(100) UNIQUE,
  "title" varchar(255) NOT NULL,
  "subtitle" varchar(255),
  "description" text,
  "isbn10" varchar(10),
  "isbn13" varchar(13),
  "publisher" varchar(255),
  "published_date" varchar(30),
  "page_count" integer,
  "maturity_rating" varchar(20),
  "language" varchar(10),
  "thumbnail_url" varchar(2048),
  "small_thumbnail_url" varchar(2048),
  "created_at" timestamp NOT NULL,
  "updated_at" timestamp NOT NULL
);

CREATE TABLE "user_books" (
  "id" uuid PRIMARY KEY,
  "user_id" uuid NOT NULL,
  "book_id" uuid NOT NULL,
  "reading_status" varchar(30) NOT NULL,
  "current_page" integer,
  "added_at" timestamp NOT NULL,
  "started_at" timestamp,
  "finished_at" timestamp
);

CREATE TABLE "authors" (
  "id" uuid PRIMARY KEY,
  "name" varchar(255) NOT NULL,
  "created_at" timestamp NOT NULL,
  "updated_at" timestamp NOT NULL
);

CREATE TABLE "books_authors" (
  "book_id" uuid,
  "author_id" uuid,
  PRIMARY KEY ("book_id", "author_id")
);

CREATE TABLE "categories" (
  "id" uuid PRIMARY KEY,
  "name" varchar(255) UNIQUE NOT NULL,
  "created_at" timestamp NOT NULL,
  "updated_at" timestamp NOT NULL
);

CREATE TABLE "books_categories" (
  "book_id" uuid,
  "category_id" uuid,
  PRIMARY KEY ("book_id", "category_id")
);

CREATE UNIQUE INDEX "uk_user_books_user_id_book_id" ON "user_books" ("user_id", "book_id");

COMMENT ON COLUMN "books"."maturity_rating" IS 'Possible values: NOT_MATURE, MATURE';

COMMENT ON COLUMN "user_books"."reading_status" IS 'Possible values: NOT_STARTED, STARTED, COMPLETED';

ALTER TABLE "user_books" ADD FOREIGN KEY ("user_id") REFERENCES "users" ("id") DEFERRABLE INITIALLY IMMEDIATE;

ALTER TABLE "user_books" ADD FOREIGN KEY ("book_id") REFERENCES "books" ("id") DEFERRABLE INITIALLY IMMEDIATE;

ALTER TABLE "books_authors" ADD FOREIGN KEY ("book_id") REFERENCES "books" ("id") DEFERRABLE INITIALLY IMMEDIATE;

ALTER TABLE "books_authors" ADD FOREIGN KEY ("author_id") REFERENCES "authors" ("id") DEFERRABLE INITIALLY IMMEDIATE;

ALTER TABLE "books_categories" ADD FOREIGN KEY ("book_id") REFERENCES "books" ("id") DEFERRABLE INITIALLY IMMEDIATE;

ALTER TABLE "books_categories" ADD FOREIGN KEY ("category_id") REFERENCES "categories" ("id") DEFERRABLE INITIALLY IMMEDIATE;
