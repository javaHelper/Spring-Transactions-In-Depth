package com.project.bit_and_bite.product.repository;

import com.project.bit_and_bite.product.domain.Product;
import com.project.bit_and_bite.product.response.ProductResponse;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface ProductRepository extends JpaRepository<Product, Long> {

    @Query("""
      select new com.project.bit_and_bite.product.response.ProductResponse(p.id, p.category.id, p.category.name, p.name, p.imageUrl, p.price, p.size)
          from Product p
    """)
    List<ProductResponse> getProducts();
}
