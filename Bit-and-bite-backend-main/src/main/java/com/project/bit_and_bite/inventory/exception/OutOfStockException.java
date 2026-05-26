package com.project.bit_and_bite.inventory.exception;

public class OutOfStockException extends RuntimeException {

    public OutOfStockException() {
        super("Product is out of stock!!");
    }
}
