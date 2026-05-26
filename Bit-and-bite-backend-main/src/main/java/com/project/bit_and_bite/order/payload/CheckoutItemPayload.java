package com.project.bit_and_bite.order.payload;

import java.math.BigDecimal;

public record CheckoutItemPayload(long productId, BigDecimal price, int quantity) {
}
