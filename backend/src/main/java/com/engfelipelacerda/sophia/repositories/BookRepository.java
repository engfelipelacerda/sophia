package com.engfelipelacerda.sophia.repositories;

import com.engfelipelacerda.sophia.domain.book.Book;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.UUID;

public interface BookRepository extends JpaRepository<Book, UUID> {

}
