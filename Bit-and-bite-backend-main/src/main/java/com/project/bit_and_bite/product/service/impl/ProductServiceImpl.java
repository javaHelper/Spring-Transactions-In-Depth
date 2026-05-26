package com.project.bit_and_bite.product.service.impl;

import com.project.bit_and_bite.product.domain.Category;
import com.project.bit_and_bite.product.domain.Product;
import com.project.bit_and_bite.product.payload.ProductPayload;
import com.project.bit_and_bite.product.repository.ProductRepository;
import com.project.bit_and_bite.product.response.ProductResponse;
import com.project.bit_and_bite.product.service.CategoryService;
import com.project.bit_and_bite.product.service.ProductService;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class ProductServiceImpl implements ProductService {

    private final ProductRepository productRepository;

    private final CategoryService categoryService;

    public ProductServiceImpl(ProductRepository productRepository, CategoryService categoryService) {
        this.productRepository = productRepository;
        this.categoryService = categoryService;
    }

    @Override
    public List<ProductResponse> getProducts() {
        return productRepository.getProducts();
    }

    @Override
    @Transactional
    public long createProduct(ProductPayload payload) {
        Category category = categoryService.getCategory(payload.categoryId());

        Product product = new Product(category, payload.name(), payload.imageUrl(), payload.price(), payload.size());
        productRepository.save(product);

        return product.getId();
    }

    @Override
    public void deleteProduct(Long productId) {
        Product product = productRepository.getReferenceById(productId);
        productRepository.delete(product);
    }
}
