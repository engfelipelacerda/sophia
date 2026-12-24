package com.engfelipelacerda.sophia.domain.bookcategory;

import com.engfelipelacerda.sophia.domain.book.Book;
import com.engfelipelacerda.sophia.domain.categories.Category;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "books_categories")
@Setter
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@AllArgsConstructor
public class BookCategory {
    @EmbeddedId
    private BookCategoryId id;

    @MapsId("bookId")
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "book_id", nullable = false)
    private Book book;

    @MapsId("categoryId")
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "category_id", nullable = false)
    private Category category;
}
