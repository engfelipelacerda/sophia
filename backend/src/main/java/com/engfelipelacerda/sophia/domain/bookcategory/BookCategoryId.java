package com.engfelipelacerda.sophia.domain.bookcategory;

import jakarta.persistence.Embeddable;
import lombok.*;

import java.io.Serializable;
import java.util.UUID;

@Embeddable
@Getter
@Setter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@EqualsAndHashCode
public class BookCategoryId implements Serializable {
    private UUID bookId;
    private UUID categoryId;
}
