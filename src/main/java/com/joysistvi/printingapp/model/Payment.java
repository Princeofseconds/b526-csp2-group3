package com.joysistvi.printingapp.model;

import java.math.BigDecimal;
import java.time.LocalDateTime;

// Model layer: represents one payment made for an order.
public class Payment {

    public static final String TYPE_DOWN_PAYMENT = "DOWN_PAYMENT";
    public static final String TYPE_BALANCE_PAYMENT = "BALANCE_PAYMENT";
    public static final String TYPE_FULL_PAYMENT = "FULL_PAYMENT";

    private int id;
    private int orderId;
    private BigDecimal amount;
    private String paymentType;
    private LocalDateTime paymentDate;

    public Payment(int orderId, BigDecimal amount, String paymentType) {
        this.orderId = orderId;
        this.amount = amount;
        this.paymentType = paymentType;
    }

    public Payment(int id, int orderId, BigDecimal amount, String paymentType, LocalDateTime paymentDate) {
        this.id = id;
        this.orderId = orderId;
        this.amount = amount;
        this.paymentType = paymentType;
        this.paymentDate = paymentDate;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getOrderId() {
        return orderId;
    }

    public void setOrderId(int orderId) {
        this.orderId = orderId;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }

    public String getPaymentType() {
        return paymentType;
    }

    public void setPaymentType(String paymentType) {
        this.paymentType = paymentType;
    }

    public LocalDateTime getPaymentDate() {
        return paymentDate;
    }

    public void setPaymentDate(LocalDateTime paymentDate) {
        this.paymentDate = paymentDate;
    }
}
