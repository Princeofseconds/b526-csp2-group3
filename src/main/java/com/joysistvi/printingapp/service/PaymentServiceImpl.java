package com.joysistvi.printingapp.service;

import com.joysistvi.printingapp.model.Payment;
import com.joysistvi.printingapp.model.PrintOrder;
import com.joysistvi.printingapp.repository.PaymentRepository;
import com.joysistvi.printingapp.repository.PrintOrderRepository;
import java.math.BigDecimal;

// Service layer implementation for payments.
public class PaymentServiceImpl implements PaymentService {

    private final PaymentRepository paymentRepository;
    private final PrintOrderRepository printOrderRepository;

    public PaymentServiceImpl(PaymentRepository paymentRepository, PrintOrderRepository printOrderRepository) {
        this.paymentRepository = paymentRepository;
        this.printOrderRepository = printOrderRepository;
    }

    @Override
    public boolean recordPayment(int orderId, BigDecimal amount, String paymentType) {
        if (orderId <= 0) {
            System.out.println("Validation Error: Order ID must be greater than 0.");
            return false;
        }
        if (amount == null || amount.compareTo(BigDecimal.ZERO) <= 0) {
            System.out.println("Validation Error: Payment amount must be greater than 0.");
            return false;
        }
        if (!isValidPaymentType(paymentType)) {
            System.out.println("Validation Error: Payment type must be DOWN_PAYMENT, BALANCE_PAYMENT, or FULL_PAYMENT.");
            return false;
        }

        PrintOrder order = printOrderRepository.findById(orderId);
        if (order == null) {
            System.out.println("Validation Error: Order ID " + orderId + " was not found.");
            return false;
        }
        if (amount.compareTo(order.getBalance()) > 0) {
            System.out.println("Validation Error: Payment cannot be greater than the remaining balance.");
            return false;
        }

        Payment payment = new Payment(orderId, amount, paymentType.trim().toUpperCase());
        boolean paymentSaved = paymentRepository.save(payment);
        if (!paymentSaved) {
            return false;
        }

        BigDecimal newBalance = calculateNewBalance(order.getBalance(), amount);
        return printOrderRepository.updateBalance(orderId, newBalance);
    }

    @Override
    public BigDecimal calculateNewBalance(BigDecimal currentBalance, BigDecimal paymentAmount) {
        if (currentBalance == null) {
            currentBalance = BigDecimal.ZERO;
        }
        if (paymentAmount == null) {
            paymentAmount = BigDecimal.ZERO;
        }
        BigDecimal newBalance = currentBalance.subtract(paymentAmount);
        return newBalance.compareTo(BigDecimal.ZERO) < 0 ? BigDecimal.ZERO : newBalance;
    }

    private boolean isValidPaymentType(String paymentType) {
        if (paymentType == null) {
            return false;
        }
        String normalizedType = paymentType.trim().toUpperCase();
        return normalizedType.equals(Payment.TYPE_DOWN_PAYMENT)
                || normalizedType.equals(Payment.TYPE_BALANCE_PAYMENT)
                || normalizedType.equals(Payment.TYPE_FULL_PAYMENT);
    }
}
