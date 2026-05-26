package com.project.bit_and_bite.product.controller;

import com.project.bit_and_bite.product.payload.ProductPayload;
import com.project.bit_and_bite.product.response.ProductResponse;
import com.project.bit_and_bite.product.service.ProductService;
import java.net.URI;
import java.util.List;
import org.apache.coyote.Response;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/products")
public class ProductController {

    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    @GetMapping
    public List<ProductResponse> getProducts() {
        List<ProductResponse> products = productService.getProducts();

        return products;
    }

    @PostMapping
    public ResponseEntity<Void> createProduct(@RequestBody ProductPayload payload) {
        long productId = productService.createProduct(payload);
        return ResponseEntity.created(URI.create("/products/" + productId)).build();
    }

    @DeleteMapping("/{productId}")
    public ResponseEntity<Void> deleteProduct(@PathVariable Long productId) {
        productService.deleteProduct(productId);
        return ResponseEntity.noContent().build();
    }
}
