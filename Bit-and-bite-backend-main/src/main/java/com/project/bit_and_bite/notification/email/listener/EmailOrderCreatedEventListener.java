package com.project.bit_and_bite.notification.email.listener;

import com.project.bit_and_bite.notification.email.service.EmailService;
import com.project.bit_and_bite.order.domain.Order;
import com.project.bit_and_bite.order.event.OrderCreatedEvent;
import com.project.bit_and_bite.order.repository.OrderRepository;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;
import org.springframework.transaction.event.TransactionalEventListener;

@Component
public class EmailOrderCreatedEventListener {

    private final OrderRepository orderRepository;
    private final EmailService emailService;

    public EmailOrderCreatedEventListener(OrderRepository orderRepository, EmailService emailService) {
        this.orderRepository = orderRepository;
        this.emailService = emailService;
    }

    @TransactionalEventListener
    public void handle(OrderCreatedEvent event) {
        Order order = orderRepository.findById(event.orderId()).orElseThrow();
        emailService.sendReceipt(order);
    }
}
