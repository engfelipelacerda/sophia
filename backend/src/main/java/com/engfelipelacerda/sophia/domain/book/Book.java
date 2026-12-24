package com.engfelipelacerda.sophia.domain.book;

import com.engfelipelacerda.sophia.domain.book.enums.MaturityRating;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;
import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "books")
@Setter
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@AllArgsConstructor
public class Book {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(name = "google_books_id", unique = true, length = 100)
    private String googleBooksId;

    @Column(nullable = false)
    private String title;

    @Column
    private String subtitle;

    @Column(columnDefinition = "TEXT")
    private String description;

    @Column(length = 10)
    private String isbn10;

    @Column(length = 13)
    private String isbn13;

    @Column
    private String publisher;

    @Column(name = "published_date", length = 30)
    private String publishedDate;

    @Column(name = "page_count")
    private Integer pageCount;

    @Column(name = "maturity_rating", length = 20)
    @Enumerated(EnumType.STRING)
    private MaturityRating maturityRating;

    @Column(length = 10)
    private String language;

    @Column(name = "thumbnail_url", length = 2048)
    private String thumbnailUrl;

    @Column(name = "small_thumbnail_url", length = 2048)
    private String smallThumbnailUrl;

    @Column(name = "created_at", nullable = false)
    @CreationTimestamp
    private LocalDateTime createdAt;

    @Column(name = "updated_at", nullable = false)
    @UpdateTimestamp
    private LocalDateTime updatedAt;
}
