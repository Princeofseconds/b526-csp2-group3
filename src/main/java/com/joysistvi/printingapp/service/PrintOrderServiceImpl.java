package com.joysistvi.printingapp.service;

import com.joysistvi.printingapp.model.PrintOrder;
import com.joysistvi.printingapp.repository.CustomerRepository;
import com.joysistvi.printingapp.repository.PrintOrderRepository;
import com.joysistvi.printingapp.repository.ServiceItemRepository;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

// Service layer implementation for printing orders.
// Important computations:
// total = unit price × quantity
// balance = total − payment
// estimated profit = (unit price − unit cost) × quantity
public class PrintOrderServiceImpl implements PrintOrderService {

    private final PrintOrderRepository printOrderRepository;
    private final CustomerRepository customerRepository;
    private final ServiceItemRepository serviceItemRepository;

    public PrintOrderServiceImpl(PrintOrderRepository printOrderRepository,
                                 CustomerRepository customerRepository,
                                 ServiceItemRepository serviceItemRepository) {
        this.printOrderRepository = printOrderRepository;
        this.customerRepository = customerRepository;
        this.serviceItemRepository = serviceItemRepository;
    }

    @Override
    public List<PrintOrder> getAllOrders() {
        return printOrderRepository.findAll();
    }

    @Override
    public List<PrintOrder> getOrdersByStatus(String status) {
        if (!isValidStatus(status)) {
            System.out.println("Validation Error: Status must be PENDING, PRINTING, READY, or CLAIMED.");
            return new ArrayList<>();
        }
        return printOrderRepository.findByStatus(status.trim().toUpperCase());
    }

    @Override
    public PrintOrder getOrderById(int id) {
        if (id <= 0) {
            System.out.println("Validation Error: Order ID must be greater than 0.");
            return null;
        }
        return printOrderRepository.findById(id);
    }

    @Override
    public boolean createOrder(int customerId, int serviceItemId, int quantity,
                               BigDecimal unitPrice, BigDecimal unitCost, BigDecimal downPayment) {
        if (!isValidOrderInput(customerId, serviceItemId, quantity, unitPrice, unitCost, downPayment)) {
            return false;
        }

        BigDecimal totalAmount = calculateTotal(unitPrice, quantity);
        BigDecimal balance = calculateBalance(totalAmount, downPayment);
        PrintOrder order = new PrintOrder(customerId, serviceItemId, quantity, unitPrice, unitCost, totalAmount, balance);

        int generatedOrderId = printOrderRepository.save(order);
        if (generatedOrderId <= 0) {
            return false;
        }

        // TODO: If the down payment is greater than zero, also save it in the payments table.
        System.out.println("Programmer Note: Remember to save the down payment as a payment record when JDBC is implemented.");
        return true;
    }

    @Override
    public boolean updateOrderStatus(int orderId, String newStatus) {
        if (orderId <= 0) {
            System.out.println("Validation Error: Order ID must be greater than 0.");
            return false;
        }
        if (!isValidStatus(newStatus)) {
            System.out.println("Validation Error: Status must be PENDING, PRINTING, READY, or CLAIMED.");
            return false;
        }
        return printOrderRepository.updateStatus(orderId, newStatus.trim().toUpperCase());
    }

    @Override
    public List<PrintOrder> searchOrdersByCustomerName(String keyword) {
        if (keyword == null || keyword.trim().isEmpty()) {
            System.out.println("Validation Error: Search keyword cannot be blank.");
            return new ArrayList<>();
        }
        return printOrderRepository.searchByCustomerName(keyword.trim());
    }

    @Override
    public BigDecimal calculateTotal(BigDecimal unitPrice, int quantity) {
        if (unitPrice == null || quantity <= 0) {
            return BigDecimal.ZERO;
        }
        return unitPrice.multiply(BigDecimal.valueOf(quantity));
    }

    @Override
    public BigDecimal calculateBalance(BigDecimal totalAmount, BigDecimal paymentAmount) {
        if (totalAmount == null) {
            return BigDecimal.ZERO;
        }
        if (paymentAmount == null) {
            paymentAmount = BigDecimal.ZERO;
        }
        BigDecimal result = totalAmount.subtract(paymentAmount);
        return result.compareTo(BigDecimal.ZERO) < 0 ? BigDecimal.ZERO : result;
    }

    @Override
    public BigDecimal calculateEstimatedProfit(BigDecimal unitPrice, BigDecimal unitCost, int quantity) {
        if (unitPrice == null || unitCost == null || quantity <= 0) {
            return BigDecimal.ZERO;
        }
        return unitPrice.subtract(unitCost).multiply(BigDecimal.valueOf(quantity));
    }

    @Override
    public boolean isValidStatus(String status) {
        if (status == null) {
            return false;
        }
        String normalizedStatus = status.trim().toUpperCase();
        return normalizedStatus.equals(PrintOrder.STATUS_PENDING)
                || normalizedStatus.equals(PrintOrder.STATUS_PRINTING)
                || normalizedStatus.equals(PrintOrder.STATUS_READY)
                || normalizedStatus.equals(PrintOrder.STATUS_CLAIMED);
    }

    private boolean isValidOrderInput(int customerId, int serviceItemId, int quantity,
                                      BigDecimal unitPrice, BigDecimal unitCost, BigDecimal downPayment) {
        if (customerId <= 0) {
            System.out.println("Validation Error: Customer ID must be greater than 0.");
            return false;
        }
        if (serviceItemId <= 0) {
            System.out.println("Validation Error: Service item ID must be greater than 0.");
            return false;
        }
        if (quantity <= 0) {
            System.out.println("Validation Error: Quantity must be greater than 0.");
            return false;
        }
        if (unitPrice == null || unitPrice.compareTo(BigDecimal.ZERO) <= 0) {
            System.out.println("Validation Error: Unit price must be greater than 0.");
            return false;
        }
        if (unitCost == null || unitCost.compareTo(BigDecimal.ZERO) < 0) {
            System.out.println("Validation Error: Unit cost cannot be negative.");
            return false;
        }
        if (downPayment == null || downPayment.compareTo(BigDecimal.ZERO) < 0) {
            System.out.println("Validation Error: Down payment cannot be negative.");
            return false;
        }

        BigDecimal totalAmount = calculateTotal(unitPrice, quantity);
        if (downPayment.compareTo(totalAmount) > 0) {
            System.out.println("Validation Error: Down payment cannot be greater than the total amount.");
            return false;
        }

        // Programmer note: after JDBC is implemented, also check that the customer and service item exist.
        return true;
    }
}
