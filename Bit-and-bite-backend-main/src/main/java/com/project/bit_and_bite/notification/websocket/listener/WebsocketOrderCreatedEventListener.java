package com.project.bit_and_bite.notification.websocket.listener;

import com.project.bit_and_bite.notification.websocket.exception.WebsocketHandledException;
import com.project.bit_and_bite.notification.websocket.service.WebsocketService;
import com.project.bit_and_bite.order.event.OrderCreatedEvent;
import org.springframework.stereotype.Component;
import org.springframework.transaction.event.TransactionPhase;
import org.springframework.transaction.event.TransactionalEventListener;

@Component
public class WebsocketOrderCreatedEventListener {

    private final WebsocketService websocketService;

    public WebsocketOrderCreatedEventListener(WebsocketService websocketService) {
        this.websocketService = websocketService;
    }

    @TransactionalEventListener(phase = TransactionPhase.BEFORE_COMMIT)
    public void handle(OrderCreatedEvent event) throws WebsocketHandledException {
        websocketService.sendOrderCreatedNotification(event.orderId());
    }
}
