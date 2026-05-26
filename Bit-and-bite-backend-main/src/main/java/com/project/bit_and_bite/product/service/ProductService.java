package com.project.bit_and_bite.product.service;

import com.project.bit_and_bite.product.payload.ProductPayload;
import com.project.bit_and_bite.product.response.ProductResponse;
import java.util.List;

public interface ProductService {

    List<ProductResponse> getProducts();

    long createProduct(ProductPayload payload);

    void deleteProduct(Long productId);
}
