package com.joysistvi.printingapp.service;

import com.joysistvi.printingapp.model.Customer;
import java.util.List;

// Service layer: validation and business rules for customers.
public interface CustomerService {

    List<Customer> getAllActiveCustomers();
    List<Customer> getAllArchivedCustomers();
    Customer getCustomerById(int id);
    boolean createCustomer(String name, String contactNumber);
    boolean updateCustomer(int id, String name, String contactNumber);
    boolean archiveCustomer(int id);
    boolean restoreCustomer(int id);
    boolean deleteCustomer(int id);
    List<Customer> searchCustomers(String keyword);
}
