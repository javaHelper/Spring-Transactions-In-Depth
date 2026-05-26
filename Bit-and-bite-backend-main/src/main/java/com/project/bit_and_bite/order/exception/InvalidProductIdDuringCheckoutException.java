package com.project.bit_and_bite.order.exception;

public class InvalidProductIdDuringCheckoutException extends RuntimeException {

    public InvalidProductIdDuringCheckoutException() {
        super("Invalid product id provided during checkout.");
    }
}
