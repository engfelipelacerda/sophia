package com.engfelipelacerda.sophia.repositories;

import com.engfelipelacerda.sophia.domain.author.Author;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.UUID;

public interface AuthorRepository extends JpaRepository<Author, UUID> {

}
