package com.joysistvi.printingapp.repository;

import com.joysistvi.printingapp.model.Payment;
import java.math.BigDecimal;
import java.util.List;

// Repository layer: database access for order payments.
public interface PaymentRepository {

    boolean save(Payment payment);
    List<Payment> findByOrderId(int orderId);
    BigDecimal findTotalPaidByOrderId(int orderId);
}
