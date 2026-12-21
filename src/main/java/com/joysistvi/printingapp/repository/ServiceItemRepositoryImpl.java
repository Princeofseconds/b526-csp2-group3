package com.joysistvi.printingapp.repository;

import com.joysistvi.printingapp.config.DbConnection;
import com.joysistvi.printingapp.model.ServiceItem;
import java.util.ArrayList;
import java.util.List;

// JDBC implementation of ServiceItemRepository.
// Programmer note: this is where the owner/admin service-price CRUD queries will be written.
public class ServiceItemRepositoryImpl implements ServiceItemRepository {

    private final DbConnection dbConnection;

    public ServiceItemRepositoryImpl(DbConnection dbConnection) {
        this.dbConnection = dbConnection;
    }

    @Override
    public List<ServiceItem> findAllActive() {
        printTodo("findAllActive");
        return new ArrayList<>();
    }

    @Override
    public List<ServiceItem> findAllArchived() {
        printTodo("findAllArchived");
        return new ArrayList<>();
    }

    @Override
    public boolean save(ServiceItem serviceItem) {
        printTodo("save");
        return false;
    }

    @Override
    public boolean update(ServiceItem serviceItem) {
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
    public ServiceItem findById(int id) {
        printTodo("findById");
        return null;
    }

    @Override
    public List<ServiceItem> searchByItemName(String keyword) {
        printTodo("searchByItemName");
        return new ArrayList<>();
    }

    private void printTodo(String methodName) {
        System.out.println("Programmer Note: ServiceItemRepositoryImpl." + methodName + "() is not implemented yet.");
    }
}
