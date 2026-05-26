package com.project.bit_and_bite.product.repository;

import com.project.bit_and_bite.product.domain.Category;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoryRepository extends JpaRepository<Category, Long> {
}
