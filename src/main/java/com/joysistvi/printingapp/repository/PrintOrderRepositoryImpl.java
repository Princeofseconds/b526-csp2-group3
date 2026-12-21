package com.joysistvi.printingapp.repository;

import com.joysistvi.printingapp.config.DbConnection;
import com.joysistvi.printingapp.model.PrintOrder;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

// JDBC implementation of PrintOrderRepository.
// Programmer note: order queries should join customers and service_items
// so the table can display customer names and item names.
public class PrintOrderRepositoryImpl implements PrintOrderRepository {

    private final DbConnection dbConnection;

    public PrintOrderRepositoryImpl(DbConnection dbConnection) {
        this.dbConnection = dbConnection;
    }

    @Override
    public List<PrintOrder> findAll() {
        printTodo("findAll");
        return new ArrayList<>();
    }

    @Override
    public List<PrintOrder> findByStatus(String status) {
        printTodo("findByStatus");
        return new ArrayList<>();
    }

    @Override
    public PrintOrder findById(int id) {
        printTodo("findById");
        return null;
    }

    @Override
    public int save(PrintOrder order) {
        printTodo("save");
        return 0;
    }

    @Override
    public boolean updateStatus(int id, String status) {
        printTodo("updateStatus");
        return false;
    }

    @Override
    public boolean updateBalance(int id, BigDecimal balance) {
        printTodo("updateBalance");
        return false;
    }

    @Override
    public boolean archiveById(int id) {
        printTodo("archiveById");
        return false;
    }

    @Override
    public List<PrintOrder> searchByCustomerName(String keyword) {
        printTodo("searchByCustomerName");
        return new ArrayList<>();
    }

    private void printTodo(String methodName) {
        System.out.println("Programmer Note: PrintOrderRepositoryImpl." + methodName + "() is not implemented yet.");
    }
}
