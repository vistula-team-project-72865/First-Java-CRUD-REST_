package com.example.crud.controller;

import com.example.crud.service.CustomerService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.LinkedHashMap;
import java.util.Map;

// GET /api/customers/statistics -> number of customers + who wrote this endpoint.
// Contributed by student 72865 through a Pull Request.
//
// totalCustomers is NOT hardcoded: it is the current size of the customer list
// in CustomerService, so it changes after every POST or DELETE.
// Spring prefers the exact path "/api/customers/statistics" over "/api/customers/{id}",
// so this does not clash with CustomerController.
@RestController
public class StatisticsController {

    private final CustomerService customerService;

    // Spring gives us the same CustomerService object that CustomerController uses
    public StatisticsController(CustomerService customerService) {
        this.customerService = customerService;
    }

    @GetMapping("/api/customers/statistics")
    public Map<String, Object> statistics() {
        Map<String, Object> stats = new LinkedHashMap<>();
        stats.put("totalCustomers", customerService.getAll().size());
        stats.put("contributorStudentId", "72865");
        return stats;
    }
}
