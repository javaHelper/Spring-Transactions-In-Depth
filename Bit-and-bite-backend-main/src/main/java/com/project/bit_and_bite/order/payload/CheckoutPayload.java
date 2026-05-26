package com.project.bit_and_bite.order.payload;

import java.time.Instant;
import java.util.List;

public class CheckoutPayload {

    private long customerId = 1L;
    private String currency = "EUR";
    private Instant orderDate = Instant.now();

    private List<CheckoutItemPayload> items;

    public long getCustomerId() {
        return customerId;
    }

    public String getCurrency() {
        return currency;
    }

    public Instant getOrderDate() {
        return orderDate;
    }

    public List<CheckoutItemPayload> getItems() {
        return items;
    }
}
