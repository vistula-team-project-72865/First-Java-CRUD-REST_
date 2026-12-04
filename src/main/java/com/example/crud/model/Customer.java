package com.example.crud.model;

// A simple Java class (POJO) that describes one customer.
// Spring automatically converts it to JSON and back:
// { "id": 1, "firstName": "John", "lastName": "Smith", "email": "john@mail.com" }
public class Customer {

    private Long id;
    private String firstName;
    private String lastName;
    private String email;

    // Empty constructor - needed so Spring can create the object from JSON
    public Customer() {
    }

    public Customer(Long id, String firstName, String lastName, String email) {
        this.id = id;
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
    }

    // Getters and setters - Spring uses them to read/write the fields

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }
}
