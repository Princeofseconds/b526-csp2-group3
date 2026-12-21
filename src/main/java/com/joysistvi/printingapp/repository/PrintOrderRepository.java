package com.joysistvi.printingapp.repository;

import com.joysistvi.printingapp.model.PrintOrder;
import java.math.BigDecimal;
import java.util.List;

// Repository layer: database access for printing orders.
public interface PrintOrderRepository {

    List<PrintOrder> findAll();
    List<PrintOrder> findByStatus(String status);
    PrintOrder findById(int id);
    int save(PrintOrder order);
    boolean updateStatus(int id, String status);
    boolean updateBalance(int id, BigDecimal balance);
    boolean archiveById(int id);
    List<PrintOrder> searchByCustomerName(String keyword);
}
