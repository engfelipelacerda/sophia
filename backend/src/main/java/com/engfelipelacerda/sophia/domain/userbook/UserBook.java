package com.engfelipelacerda.sophia.domain.userbook;

import com.engfelipelacerda.sophia.domain.book.Book;
import com.engfelipelacerda.sophia.domain.user.User;
import com.engfelipelacerda.sophia.domain.userbook.enums.ReadingStatus;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "user_books", indexes = {
        @Index(
                name = "uk_user_books_user_id_book_id",
                columnList = "user_id, book_id",
                unique = true
        )
})
@Setter
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@AllArgsConstructor
public class UserBook {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "book_id", nullable = false)
    private Book book;

    @Column(name = "reading_status", length = 30, nullable = false)
    @Enumerated(EnumType.STRING)
    private ReadingStatus readingStatus;

    @Column(name = "current_page")
    private Integer currentPage;

    @Column(name = "added_at", nullable = false)
    @CreationTimestamp
    private LocalDateTime addedAt;

    @Column(name = "started_at")
    private LocalDateTime startedAt;

    @Column(name = "finished_at")
    private LocalDateTime finishedAt;
}
