package com.project.bit_and_bite.inventory.listener;

import com.project.bit_and_bite.inventory.service.InventoryService;
import com.project.bit_and_bite.order.event.OrderCreatedEvent;
import org.springframework.stereotype.Component;
import org.springframework.transaction.event.TransactionPhase;
import org.springframework.transaction.event.TransactionalEventListener;

@Component
public class InventoryOrderCreatedEventListener {

    private final InventoryService inventoryService;

    public InventoryOrderCreatedEventListener(InventoryService inventoryService) {
        this.inventoryService = inventoryService;
    }

    @TransactionalEventListener(phase = TransactionPhase.AFTER_ROLLBACK)
    public void handle(OrderCreatedEvent event) {
        inventoryService.releaseProduct(event.orderUuid());
    }

    @TransactionalEventListener(phase = TransactionPhase.AFTER_COMPLETION)
    public void handleAfterCompletion(OrderCreatedEvent event) {
        System.out.println("Order successfully created...");
    }

}
