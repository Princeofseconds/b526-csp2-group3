package com.joysistvi.printingapp.service;

import com.joysistvi.printingapp.model.PrintOrder;
import java.math.BigDecimal;
import java.util.List;

// Service layer: validation and business rules for printing orders.
public interface PrintOrderService {

    List<PrintOrder> getAllOrders();
    List<PrintOrder> getOrdersByStatus(String status);
    PrintOrder getOrderById(int id);
    boolean createOrder(int customerId, int serviceItemId, int quantity,
                        BigDecimal unitPrice, BigDecimal unitCost, BigDecimal downPayment);
    boolean updateOrderStatus(int orderId, String newStatus);
    List<PrintOrder> searchOrdersByCustomerName(String keyword);
    BigDecimal calculateTotal(BigDecimal unitPrice, int quantity);
    BigDecimal calculateBalance(BigDecimal totalAmount, BigDecimal paymentAmount);
    BigDecimal calculateEstimatedProfit(BigDecimal unitPrice, BigDecimal unitCost, int quantity);
    boolean isValidStatus(String status);
}
