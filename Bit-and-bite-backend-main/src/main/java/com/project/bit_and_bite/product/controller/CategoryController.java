package com.project.bit_and_bite.product.controller;

import com.project.bit_and_bite.product.domain.Category;
import com.project.bit_and_bite.product.payload.CategoryPayload;
import com.project.bit_and_bite.product.service.CategoryService;
import java.net.URI;
import java.util.List;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/categories")
public class CategoryController {

    private final CategoryService categoryService;

    public CategoryController(CategoryService categoryService) {
        this.categoryService = categoryService;
    }

    @GetMapping
    public List<Category> getCategories() {
        List<Category> categories = categoryService.getCategories();
//        this.slowRemoteCall(categories);
        return categories;
    }

    @PostMapping
    public ResponseEntity<Category> createCategory(@RequestBody CategoryPayload payload) {
        long categoryId = categoryService.createCategory(payload);
//        this.slowRemoteCall(List.of());
        return ResponseEntity.created(URI.create("/categories/" + categoryId)).build();
    }

    @PutMapping("/{id}")
    public Category updateCategory(@PathVariable Long id, @RequestBody CategoryPayload payload) {
        Category category = categoryService.updateCategory(id, payload);
        return category;
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCategory(@PathVariable Long id) {
        categoryService.deleteCategory(id);
        return ResponseEntity.noContent().build();
    }

    private void slowRemoteCall(List<Category> categories) {
        // Simulate calling external microservice...
        try {
            Thread.sleep(5000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }
}
