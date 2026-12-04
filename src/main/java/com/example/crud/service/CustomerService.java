package com.example.crud.service;

import com.example.crud.model.Customer;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

// The service holds the application data and the CRUD logic.
// Data is stored in memory, in an ArrayList.
// (When the application stops, the data is lost - there is no database.)
//
// @Service means Spring creates ONE object of this class and shares it
// with every controller. So all endpoints work on the SAME list of customers.
@Service
public class CustomerService {

    private final List<Customer> customers = new ArrayList<>();
    private long nextId = 1;   // used to give each new customer a unique ID

    // Constructor: add some sample customers when the app starts
    public CustomerService() {
        add(new Customer(null, "John", "Smith", "john.smith@mail.com"));
        add(new Customer(null, "Anna", "Kowalska", "anna.kowalska@mail.com"));
        add(new Customer(null, "Peter", "Johnson", "peter.johnson@mail.com"));
    }

    // READ - return all customers
    public List<Customer> getAll() {
        return customers;
    }

    // READ - find one customer by ID. Returns null if not found.
    public Customer getById(Long id) {
        for (Customer c : customers) {
            if (c.getId().equals(id)) {
                return c;
            }
        }
        return null;
    }

    // FILTER - customers whose first OR last name contains the text (ignores upper/lower case)
    public List<Customer> findByName(String name) {
        List<Customer> result = new ArrayList<>();
        String text = name.toLowerCase();
        for (Customer c : customers) {
            if (c.getFirstName().toLowerCase().contains(text)
                    || c.getLastName().toLowerCase().contains(text)) {
                result.add(c);
            }
        }
        return result;
    }

    // CREATE - give the customer a new ID and save it in the list
    public Customer add(Customer customer) {
        customer.setId(nextId);
        nextId++;
        customers.add(customer);
        return customer;
    }

    // UPDATE - change the data of an existing customer. Returns null if not found.
    public Customer update(Long id, Customer newData) {
        Customer existing = getById(id);
        if (existing == null) {
            return null;
        }
        existing.setFirstName(newData.getFirstName());
        existing.setLastName(newData.getLastName());
        existing.setEmail(newData.getEmail());
        return existing;
    }

    // DELETE - remove a customer. Returns true if removed, false if not found.
    public boolean delete(Long id) {
        Customer existing = getById(id);
        if (existing == null) {
            return false;
        }
        customers.remove(existing);
        return true;
    }

    // Simple validation: all fields must be filled and the email must contain "@".
    public boolean isValid(Customer customer) {
        if (customer.getFirstName() == null || customer.getFirstName().isBlank()) {
            return false;
        }
        if (customer.getLastName() == null || customer.getLastName().isBlank()) {
            return false;
        }
        if (customer.getEmail() == null || !customer.getEmail().contains("@")) {
            return false;
        }
        return true;
    }
}
