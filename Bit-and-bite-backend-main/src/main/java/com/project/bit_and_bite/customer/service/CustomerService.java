package com.project.bit_and_bite.customer.service;

import java.math.BigDecimal;

public interface CustomerService {

    void deductFromBalance(long customerId, BigDecimal amount);

    void creditBalance(long customerId, BigDecimal amount);
}
