package com.project.bit_and_bite.notification.email.exception;

public class EmailServiceNotAvailableException extends RuntimeException {

    public EmailServiceNotAvailableException() {
        super("Email service is not available.");
    }
}
