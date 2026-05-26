package com.project.bit_and_bite.notification.email.service.impl;

import com.project.bit_and_bite.notification.email.exception.EmailServiceNotAvailableException;
import com.project.bit_and_bite.notification.email.service.EmailService;
import com.project.bit_and_bite.order.domain.Order;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

@Service
public class EmailServiceImpl implements EmailService {

    @Async
    @Override
    public void sendReceipt(Order order) {
        this.sendEmail(order.getId(), order.getCustomer().getName());
    }

    private void sendEmail(long orderId, String customerName) {
        // Simulate sending email

        try {
            Thread.sleep(200);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }

        if(orderId > 1) {
            throw new EmailServiceNotAvailableException();
        }

        System.out.println("Sending receipt for order %d to customer %s".formatted(orderId, customerName));
    }
}
