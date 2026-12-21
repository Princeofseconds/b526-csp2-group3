package com.joysistvi.printingapp.repository;

import com.joysistvi.printingapp.model.Customer;
import java.util.List;

// Repository layer: database access for customer records.
public interface CustomerRepository {

    List<Customer> findAllActive();
    List<Customer> findAllArchived();
    boolean save(Customer customer);
    boolean update(Customer customer);
    boolean archiveById(int id);
    boolean restoreById(int id);
    boolean deleteById(int id);
    Customer findById(int id);
    List<Customer> searchByName(String keyword);
}
