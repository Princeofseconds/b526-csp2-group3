package com.joysistvi.printingapp.service;

import java.math.BigDecimal;

// Service layer: validation and business rules for payments.
public interface PaymentService {

    boolean recordPayment(int orderId, BigDecimal amount, String paymentType);
    BigDecimal calculateNewBalance(BigDecimal currentBalance, BigDecimal paymentAmount);
}
