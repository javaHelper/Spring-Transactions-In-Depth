package com.project.bit_and_bite.notification.email.service;

import com.project.bit_and_bite.order.domain.Order;

public interface EmailService {

    void sendReceipt(Order order);
}
