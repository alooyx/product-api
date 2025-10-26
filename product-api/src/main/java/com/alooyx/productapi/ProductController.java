package com.alooyx.productapi;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController // Marks this class as a handler for web requests, automatically serializing returns to JSON/XML.
@RequestMapping("/api/products") // Sets the base URL for all endpoints in this class to /api/products
public class ProductController {

    @Autowired // This annotation tells Spring to find an instance of ProductRepository and inject it here.
    private ProductRepository productRepository;

    /**
     * Handles HTTP GET requests to /api/products
     * Returns a list of all products in the database.
     */
    @GetMapping // Maps this method to a GET request at the base path (/api/products)
    public List<Product> getAllProducts() {
        System.out.println("--> Received request for GET /api/products"); // Simple logging for confirmation
        // The findAll method is inherited from JpaRepository and fetches all records from the database table.
        return productRepository.findAll();
    }
}