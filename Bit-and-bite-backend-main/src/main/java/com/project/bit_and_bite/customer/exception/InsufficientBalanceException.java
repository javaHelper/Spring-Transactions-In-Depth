package com.project.bit_and_bite.customer.exception;

public class InsufficientBalanceException extends RuntimeException {

    public InsufficientBalanceException() {
        super("Account has insufficient balance");
    }
}
