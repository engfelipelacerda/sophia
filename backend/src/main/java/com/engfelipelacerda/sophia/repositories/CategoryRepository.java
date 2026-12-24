package com.engfelipelacerda.sophia.repositories;

import com.engfelipelacerda.sophia.domain.categories.Category;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.UUID;

public interface CategoryRepository extends JpaRepository<Category, UUID> {
}
