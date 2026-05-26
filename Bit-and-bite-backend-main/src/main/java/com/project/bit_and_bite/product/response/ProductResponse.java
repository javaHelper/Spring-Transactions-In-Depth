package com.project.bit_and_bite.product.response;

import java.math.BigDecimal;

public record ProductResponse(long id, long categoryId, String categoryName, String name, String imageUrl, BigDecimal price, String size) {
}
