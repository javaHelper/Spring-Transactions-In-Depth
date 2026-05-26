package com.project.bit_and_bite.order.repository;

import com.project.bit_and_bite.order.domain.Order;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderRepository extends JpaRepository<Order, Long> {

}
