package com.project.bit_and_bite.customer.service.impl;

import com.project.bit_and_bite.customer.domain.Customer;
import com.project.bit_and_bite.customer.exception.InsufficientBalanceException;
import com.project.bit_and_bite.customer.repository.CustomerRepository;
import com.project.bit_and_bite.customer.service.CustomerService;
import java.math.BigDecimal;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class CustomerServiceImpl implements CustomerService {

    private final CustomerRepository customerRepository;

    public CustomerServiceImpl(CustomerRepository customerRepository) {
        this.customerRepository = customerRepository;
    }

    @Override
    @Transactional
    public void deductFromBalance(long customerId, BigDecimal amount) {
        Customer customer = customerRepository.findById(customerId).orElseThrow();

        if(customer.getBalance().compareTo(amount) < 0) {
            throw new InsufficientBalanceException();
        }

        customer.deduct(amount);
    }

    @Override
    public void creditBalance(long customerId, BigDecimal amount) {
        Customer customer = customerRepository.findById(customerId).orElseThrow();
        customer.credit(amount);
    }
}
