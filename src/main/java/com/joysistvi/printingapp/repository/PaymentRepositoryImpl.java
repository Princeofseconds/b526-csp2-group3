package com.joysistvi.printingapp.repository;

import com.joysistvi.printingapp.config.DbConnection;
import com.joysistvi.printingapp.model.Payment;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

// JDBC implementation of PaymentRepository.
// Programmer note: after saving a payment, also update the related order balance.
public class PaymentRepositoryImpl implements PaymentRepository {

    private final DbConnection dbConnection;

    public PaymentRepositoryImpl(DbConnection dbConnection) {
        this.dbConnection = dbConnection;
    }

    @Override
    public boolean save(Payment payment) {
        printTodo("save");
        return false;
    }

    @Override
    public List<Payment> findByOrderId(int orderId) {
        printTodo("findByOrderId");
        return new ArrayList<>();
    }

    @Override
    public BigDecimal findTotalPaidByOrderId(int orderId) {
        printTodo("findTotalPaidByOrderId");
        return BigDecimal.ZERO;
    }

    private void printTodo(String methodName) {
        System.out.println("Programmer Note: PaymentRepositoryImpl." + methodName + "() is not implemented yet.");
    }
}
