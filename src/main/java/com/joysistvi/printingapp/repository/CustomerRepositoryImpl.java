package com.joysistvi.printingapp.repository;

import com.joysistvi.printingapp.config.DbConnection;
import com.joysistvi.printingapp.model.Customer;
import java.util.ArrayList;
import java.util.List;

// JDBC implementation of CustomerRepository.
// Programmer note: use SELECT, INSERT, UPDATE, and DELETE statements for the customers table.
public class CustomerRepositoryImpl implements CustomerRepository {

    private final DbConnection dbConnection;

    public CustomerRepositoryImpl(DbConnection dbConnection) {
        this.dbConnection = dbConnection;
    }

    @Override
    public List<Customer> findAllActive() {
        printTodo("findAllActive");
        return new ArrayList<>();
    }

    @Override
    public List<Customer> findAllArchived() {
        printTodo("findAllArchived");
        return new ArrayList<>();
    }

    @Override
    public boolean save(Customer customer) {
        printTodo("save");
        return false;
    }

    @Override
    public boolean update(Customer customer) {
        printTodo("update");
        return false;
    }

    @Override
    public boolean archiveById(int id) {
        printTodo("archiveById");
        return false;
    }

    @Override
    public boolean restoreById(int id) {
        printTodo("restoreById");
        return false;
    }

    @Override
    public boolean deleteById(int id) {
        printTodo("deleteById");
        return false;
    }

    @Override
    public Customer findById(int id) {
        printTodo("findById");
        return null;
    }

    @Override
    public List<Customer> searchByName(String keyword) {
        printTodo("searchByName");
        return new ArrayList<>();
    }

    private void printTodo(String methodName) {
        System.out.println("Programmer Note: CustomerRepositoryImpl." + methodName + "() is not implemented yet.");
    }
}
