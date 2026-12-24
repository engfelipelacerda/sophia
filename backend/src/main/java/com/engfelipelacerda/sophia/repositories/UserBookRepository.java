package com.engfelipelacerda.sophia.repositories;

import com.engfelipelacerda.sophia.domain.userbook.UserBook;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.UUID;

public interface UserBookRepository extends JpaRepository<UserBook, UUID> {

}
