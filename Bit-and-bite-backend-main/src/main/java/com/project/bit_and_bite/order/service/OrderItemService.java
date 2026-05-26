package com.project.bit_and_bite.order.service;

import com.project.bit_and_bite.order.domain.Order;
import com.project.bit_and_bite.order.payload.CheckoutItemPayload;
import java.util.List;

public interface OrderItemService {

    void createOrderItems(Order order, List<CheckoutItemPayload> items);
}
