package com.project.bit_and_bite.order.event;

import java.math.BigDecimal;
import java.util.UUID;

public record OrderCreatedEvent(long orderId, UUID orderUuid, long customerId, BigDecimal totalAmount) {

}
