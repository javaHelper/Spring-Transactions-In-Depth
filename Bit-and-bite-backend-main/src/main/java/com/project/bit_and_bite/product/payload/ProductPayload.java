package com.project.bit_and_bite.product.payload;

import java.math.BigDecimal;

public record ProductPayload(long categoryId, String name, String imageUrl, BigDecimal price, String size) {

}
