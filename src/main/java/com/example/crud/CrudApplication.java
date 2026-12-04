package com.example.crud;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

// Starting point of the application.
// @SpringBootApplication tells Spring to scan this package (and sub-packages)
// for classes like @RestController and @Service and create them automatically.
@SpringBootApplication
public class CrudApplication {

    public static void main(String[] args) {
        // Starts the embedded Tomcat web server on port 8080
        SpringApplication.run(CrudApplication.class, args);
    }
}
