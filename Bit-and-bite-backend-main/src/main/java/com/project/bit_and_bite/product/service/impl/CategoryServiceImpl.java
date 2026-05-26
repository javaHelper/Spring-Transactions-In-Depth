package com.project.bit_and_bite.product.service.impl;

import com.project.bit_and_bite.product.domain.Category;
import com.project.bit_and_bite.product.payload.CategoryPayload;
import com.project.bit_and_bite.product.repository.CategoryRepository;
import com.project.bit_and_bite.product.service.CategoryService;
import jakarta.persistence.EntityNotFoundException;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class CategoryServiceImpl implements CategoryService {

    private final CategoryRepository categoryRepository;

    public CategoryServiceImpl(CategoryRepository categoryRepository) {
        this.categoryRepository = categoryRepository;
    }

    @Override
    public List<Category> getCategories() {
        return categoryRepository.findAll();
    }

    @Override
    @Transactional
    public long createCategory(CategoryPayload payload) {
        Category category = new Category(payload.name());
        categoryRepository.save(category);

        return category.getId();
    }

    @Override
    @Transactional(readOnly = true)
    public Category updateCategory(Long categoryId, CategoryPayload payload) {
        Category category = categoryRepository.findById(categoryId)
            .orElseThrow(() -> new EntityNotFoundException("Category with id %d not found".formatted(categoryId)));

        category.setName(payload.name());

        return category;
    }

    @Override
    @Transactional(readOnly = true)
    public void deleteCategory(Long categoryId) {
        Category category = categoryRepository.findById(categoryId)
            .orElseThrow(() -> new EntityNotFoundException("Category with id %d not found".formatted(categoryId)));

        categoryRepository.delete(category);
    }

    @Override
    public Category getCategory(long categoryId) {
        return categoryRepository.findById(categoryId).orElseThrow(EntityNotFoundException::new);
    }
}
