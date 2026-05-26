package com.project.bit_and_bite.order.controller;

import com.project.bit_and_bite.order.exception.InvalidProductIdDuringCheckoutException;
import com.project.bit_and_bite.order.payload.CheckoutPayload;
import com.project.bit_and_bite.order.service.OrderService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/orders")
public class OrderController {

    private final OrderService orderService;

    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    @PostMapping
    public void checkout(@RequestBody CheckoutPayload payload) throws InvalidProductIdDuringCheckoutException {
        orderService.checkout(payload);
    }
}
