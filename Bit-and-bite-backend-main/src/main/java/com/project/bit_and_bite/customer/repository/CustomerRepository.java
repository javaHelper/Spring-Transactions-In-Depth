package com.project.bit_and_bite.customer.repository;

import com.project.bit_and_bite.customer.domain.Customer;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CustomerRepository extends JpaRepository<Customer, Long> {
}
