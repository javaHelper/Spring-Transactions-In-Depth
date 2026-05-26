package com.project.bit_and_bite.order.repository;

import com.project.bit_and_bite.order.domain.OrderItem;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderItemRepository extends JpaRepository<OrderItem, Long> {

}
