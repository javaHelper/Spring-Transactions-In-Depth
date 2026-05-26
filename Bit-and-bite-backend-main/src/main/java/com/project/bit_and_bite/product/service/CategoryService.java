package com.project.bit_and_bite.product.service;

import com.project.bit_and_bite.product.domain.Category;
import com.project.bit_and_bite.product.payload.CategoryPayload;
import java.util.List;

public interface CategoryService {

    List<Category> getCategories();

    long createCategory(CategoryPayload payload);

    Category updateCategory(Long categoryId, CategoryPayload payload);

    void deleteCategory(Long categoryId);

    Category getCategory(long categoryId);
}
