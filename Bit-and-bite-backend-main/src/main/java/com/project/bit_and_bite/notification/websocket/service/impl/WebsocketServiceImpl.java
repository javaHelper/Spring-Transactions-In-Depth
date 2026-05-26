package com.project.bit_and_bite.notification.websocket.service.impl;

import com.project.bit_and_bite.notification.websocket.exception.WebsocketHandledException;
import com.project.bit_and_bite.notification.websocket.service.WebsocketService;
import org.springframework.stereotype.Service;

@Service
public class WebsocketServiceImpl implements WebsocketService {

    @Override
    public void sendOrderCreatedNotification(long orderId) throws WebsocketHandledException {
        // Simulate sending notification
        try {
            Thread.sleep(200);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }

        if(orderId > 1) {
            throw new WebsocketHandledException();
        }

        System.out.printf("Websocket sent order created notification for order with id %d\n", orderId);
    }

}
