package com.project.bit_and_bite.order.service.impl;

import com.project.bit_and_bite.customer.domain.Customer;
import com.project.bit_and_bite.customer.repository.CustomerRepository;
import com.project.bit_and_bite.customer.service.CustomerService;
import com.project.bit_and_bite.inventory.service.InventoryService;
import com.project.bit_and_bite.notification.email.service.EmailService;
import com.project.bit_and_bite.notification.websocket.service.WebsocketService;
import com.project.bit_and_bite.order.domain.Order;
import com.project.bit_and_bite.order.event.OrderCreatedEvent;
import com.project.bit_and_bite.order.exception.InvalidProductIdDuringCheckoutException;
import com.project.bit_and_bite.order.payload.CheckoutPayload;
import com.project.bit_and_bite.order.repository.OrderRepository;
import com.project.bit_and_bite.order.service.OrderItemService;
import com.project.bit_and_bite.order.service.OrderService;
import java.math.BigDecimal;
import java.util.UUID;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class OrderServiceImpl implements OrderService {

    private final CustomerRepository customerRepository;
    private final OrderRepository orderRepository;

    private final OrderItemService orderItemService;

    private final InventoryService inventoryService;

    private final ApplicationEventPublisher applicationEventPublisher;

    public OrderServiceImpl(CustomerRepository customerRepository, OrderRepository orderRepository, OrderItemService orderItemService,
        InventoryService inventoryService,
        ApplicationEventPublisher applicationEventPublisher) {
        this.customerRepository = customerRepository;
        this.orderRepository = orderRepository;
        this.orderItemService = orderItemService;
        this.inventoryService = inventoryService;

        this.applicationEventPublisher = applicationEventPublisher;
    }

    @Override
    @Transactional
    public void checkout(CheckoutPayload payload) {
        UUID orderUuid = UUID.randomUUID();

        inventoryService.checkAvailabilityAndReserve(orderUuid, payload.getItems());

        Customer customer = customerRepository.getReferenceById(payload.getCustomerId());

        BigDecimal totalAmount = payload.getItems().stream()
            .map(item -> item.price().multiply(BigDecimal.valueOf(item.quantity())))
            .reduce(BigDecimal.ZERO, BigDecimal::add);

        Order order = new Order(customer, payload.getCurrency(), payload.getOrderDate(), totalAmount);
        orderRepository.save(order);

        orderItemService.createOrderItems(order, payload.getItems());

        applicationEventPublisher.publishEvent(new OrderCreatedEvent(order.getId(), orderUuid, customer.getId(), totalAmount));

//        if(order.getId() > 0) {
//            throw new RuntimeException("Unexpected Exception!!");
//        }

        System.out.println("Reached the end of the method...");
    }
}
