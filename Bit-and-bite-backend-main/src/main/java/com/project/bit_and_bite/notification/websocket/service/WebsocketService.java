package com.project.bit_and_bite.notification.websocket.service;

import com.project.bit_and_bite.notification.websocket.exception.WebsocketHandledException;

public interface WebsocketService {

    void sendOrderCreatedNotification(long orderId) throws WebsocketHandledException;
}
