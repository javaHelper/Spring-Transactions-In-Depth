package com.project.bit_and_bite.product.domain;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import java.math.BigDecimal;

@Entity
@Table(name = "Product")
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "category_id")
    private Category category;

    @Column(length = 50, nullable = false)
    private String name;

    @Column(name = "image_url")
    private String imageUrl;

    private BigDecimal price;

    private String size;

    public Product() {
    }

    public Product(Category category, String name, String imageUrl, BigDecimal price, String size) {
        this.category = category;
        this.name = name;
        this.imageUrl = imageUrl;
        this.price = price;
        this.size = size;
    }

    public Long getId() {
        return id;
    }

    public Category getCategory() {
        return category;
    }

    public String getName() {
        return name;
    }

    public String getImageUrl() {
        return imageUrl;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public String getSize() {
        return size;
    }
}
