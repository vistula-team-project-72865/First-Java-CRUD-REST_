package com.example.crud.controller;

import com.example.crud.model.Customer;
import com.example.crud.service.CustomerService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

// The REST controller receives HTTP requests and sends back JSON responses.
// @RestController  -> every method returns data (JSON), not an HTML page
// @RequestMapping  -> all URLs in this class start with /api/customers
@RestController
@RequestMapping("/api/customers")
public class CustomerController {

    private final CustomerService customerService;

    // Spring gives us the CustomerService object automatically (dependency injection)
    public CustomerController(CustomerService customerService) {
        this.customerService = customerService;
    }

    // GET /api/customers            -> all customers
    // GET /api/customers?name=John  -> only customers matching "John"
    // Status: 200 OK
    @GetMapping
    public ResponseEntity<List<Customer>> getAll(@RequestParam(required = false) String name) {
        if (name != null) {
            return ResponseEntity.ok(customerService.findByName(name));
        }
        return ResponseEntity.ok(customerService.getAll());
    }

    // GET /api/customers/{id}  -> one customer
    // Status: 200 OK, or 404 Not Found
    @GetMapping("/{id}")
    public ResponseEntity<Customer> getById(@PathVariable Long id) {
        Customer customer = customerService.getById(id);
        if (customer == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        return ResponseEntity.ok(customer);
    }

    // POST /api/customers  -> create a customer from the JSON body
    // Status: 201 Created, or 400 Bad Request if data is invalid
    @PostMapping
    public ResponseEntity<Customer> create(@RequestBody Customer customer) {
        if (!customerService.isValid(customer)) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
        }
        Customer created = customerService.add(customer);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    // PUT /api/customers/{id}  -> update a customer
    // Status: 200 OK, 400 Bad Request, or 404 Not Found
    @PutMapping("/{id}")
    public ResponseEntity<Customer> update(@PathVariable Long id, @RequestBody Customer customer) {
        if (!customerService.isValid(customer)) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
        }
        Customer updated = customerService.update(id, customer);
        if (updated == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        return ResponseEntity.ok(updated);
    }

    // DELETE /api/customers/{id}  -> delete a customer
    // Status: 204 No Content, or 404 Not Found
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        boolean deleted = customerService.delete(id);
        if (!deleted) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }
}
