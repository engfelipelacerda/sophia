package com.engfelipelacerda.sophia.domain.bookauthor;

import com.engfelipelacerda.sophia.domain.author.Author;
import com.engfelipelacerda.sophia.domain.book.Book;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "books_authors")
@Setter
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@AllArgsConstructor
public class BookAuthor {
    @EmbeddedId
    private BookAuthorId id;

    @MapsId("bookId")
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "book_id", nullable = false)
    private Book book;

    @MapsId("authorId")
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "author_id", nullable = false)
    private Author author;
}
