package com.joysistvi.printingapp.service;

import com.joysistvi.printingapp.model.Customer;
import com.joysistvi.printingapp.repository.CustomerRepository;
import java.util.ArrayList;
import java.util.List;

// Service layer implementation for customers.
public class CustomerServiceImpl implements CustomerService {

    private final CustomerRepository customerRepository;

    public CustomerServiceImpl(CustomerRepository customerRepository) {
        this.customerRepository = customerRepository;
    }

    @Override
    public List<Customer> getAllActiveCustomers() {
        return customerRepository.findAllActive();
    }

    @Override
    public List<Customer> getAllArchivedCustomers() {
        return customerRepository.findAllArchived();
    }

    @Override
    public Customer getCustomerById(int id) {
        if (id <= 0) {
            System.out.println("Validation Error: Customer ID must be greater than 0.");
            return null;
        }
        return customerRepository.findById(id);
    }

    @Override
    public boolean createCustomer(String name, String contactNumber) {
        if (!isValidCustomerInput(name, contactNumber)) {
            return false;
        }
        return customerRepository.save(new Customer(name.trim(), contactNumber.trim()));
    }

    @Override
    public boolean updateCustomer(int id, String name, String contactNumber) {
        if (id <= 0) {
            System.out.println("Validation Error: Customer ID must be greater than 0.");
            return false;
        }
        if (!isValidCustomerInput(name, contactNumber)) {
            return false;
        }
        return customerRepository.update(new Customer(id, name.trim(), contactNumber.trim(), false));
    }

    @Override
    public boolean archiveCustomer(int id) {
        if (id <= 0) {
            System.out.println("Validation Error: Customer ID must be greater than 0.");
            return false;
        }
        return customerRepository.archiveById(id);
    }

    @Override
    public boolean restoreCustomer(int id) {
        if (id <= 0) {
            System.out.println("Validation Error: Customer ID must be greater than 0.");
            return false;
        }
        return customerRepository.restoreById(id);
    }

    @Override
    public boolean deleteCustomer(int id) {
        if (id <= 0) {
            System.out.println("Validation Error: Customer ID must be greater than 0.");
            return false;
        }
        return customerRepository.deleteById(id);
    }

    @Override
    public List<Customer> searchCustomers(String keyword) {
        if (keyword == null || keyword.trim().isEmpty()) {
            System.out.println("Validation Error: Search keyword cannot be blank.");
            return new ArrayList<>();
        }
        return customerRepository.searchByName(keyword.trim());
    }

    private boolean isValidCustomerInput(String name, String contactNumber) {
        if (name == null || name.trim().isEmpty()) {
            System.out.println("Validation Error: Customer name cannot be blank.");
            return false;
        }
        if (contactNumber == null || contactNumber.trim().isEmpty()) {
            System.out.println("Validation Error: Contact number cannot be blank.");
            return false;
        }
        return true;
    }
}
