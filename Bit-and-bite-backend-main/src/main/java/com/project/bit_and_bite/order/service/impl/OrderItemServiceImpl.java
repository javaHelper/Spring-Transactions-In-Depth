package com.project.bit_and_bite.order.service.impl;

import com.project.bit_and_bite.order.domain.Order;
import com.project.bit_and_bite.order.domain.OrderItem;
import com.project.bit_and_bite.order.exception.InvalidProductIdDuringCheckoutException;
import com.project.bit_and_bite.order.payload.CheckoutItemPayload;
import com.project.bit_and_bite.order.repository.OrderItemRepository;
import com.project.bit_and_bite.order.service.OrderItemService;
import com.project.bit_and_bite.product.domain.Product;
import com.project.bit_and_bite.product.repository.ProductRepository;
import java.math.BigDecimal;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.Function;
import java.util.stream.Collectors;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

@Service
class OrderItemServiceImpl implements OrderItemService {

    private final ProductRepository productRepository;
    private final OrderItemRepository orderItemRepository;

    OrderItemServiceImpl(ProductRepository productRepository, OrderItemRepository orderItemRepository) {
        this.productRepository = productRepository;
        this.orderItemRepository = orderItemRepository;
    }

    @Override
    @Transactional(propagation = Propagation.MANDATORY)
    public void createOrderItems(Order order, List<CheckoutItemPayload> items) {
        Set<Long> productIds = items.stream()
            .map(CheckoutItemPayload::productId)
            .collect(Collectors.toSet());

        List<Product> products = productRepository.findAllById(productIds);

        if (products.size() != productIds.size()) {
            throw new InvalidProductIdDuringCheckoutException();
        }

        Map<Long, Product> productMap = products.stream()
            .collect(Collectors.toMap(Product::getId, Function.identity()));

        List<OrderItem> orderItems = items.stream()
            .map(item -> new OrderItem(order, productMap.get(item.productId()), item.price(), item.quantity(),
                item.price().multiply(BigDecimal.valueOf(item.quantity()))))
            .toList();

        orderItemRepository.saveAll(orderItems);
    }
}
