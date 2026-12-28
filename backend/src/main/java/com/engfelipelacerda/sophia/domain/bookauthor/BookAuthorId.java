package com.engfelipelacerda.sophia.domain.bookauthor;

import jakarta.persistence.Embeddable;
import lombok.*;
import java.io.Serializable;
import java.util.UUID;

@Embeddable
@Getter
@Setter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@EqualsAndHashCode
public class BookAuthorId implements Serializable {
    private UUID bookId;
    private UUID authorId;
}
