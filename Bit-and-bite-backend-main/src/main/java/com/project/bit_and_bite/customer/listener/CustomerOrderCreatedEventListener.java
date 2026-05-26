package com.project.bit_and_bite.customer.listener;

import com.project.bit_and_bite.customer.service.CustomerService;
import com.project.bit_and_bite.order.event.OrderCreatedEvent;
import java.math.BigDecimal;
import org.springframework.context.event.EventListener;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;
import org.springframework.transaction.event.TransactionPhase;
import org.springframework.transaction.event.TransactionalEventListener;

@Component
public class CustomerOrderCreatedEventListener {

    private final CustomerService customerService;

    public CustomerOrderCreatedEventListener(CustomerService customerService) {
        this.customerService = customerService;
    }

    @Order(1)
    @TransactionalEventListener(phase = TransactionPhase.BEFORE_COMMIT, fallbackExecution = true)
    public void handle(OrderCreatedEvent event) {
        customerService.deductFromBalance(event.customerId(), event.totalAmount());
    }

    @Order(2)
    @EventListener(condition = "#event.totalAmount().doubleValue() > 50")
    public void handleLargeOrder(OrderCreatedEvent event) {
        customerService.creditBalance(event.customerId(), event.totalAmount().multiply(BigDecimal.valueOf(0.05)));
    }
}