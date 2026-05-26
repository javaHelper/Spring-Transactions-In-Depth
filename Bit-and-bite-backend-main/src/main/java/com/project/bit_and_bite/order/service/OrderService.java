package com.project.bit_and_bite.order.service;

import com.project.bit_and_bite.order.exception.InvalidProductIdDuringCheckoutException;
import com.project.bit_and_bite.order.payload.CheckoutPayload;

public interface OrderService {

    void checkout(CheckoutPayload payload) throws InvalidProductIdDuringCheckoutException;
}
