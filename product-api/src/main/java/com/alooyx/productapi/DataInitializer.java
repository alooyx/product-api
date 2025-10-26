package com.alooyx.productapi; // NOTE: I've updated this line for you!

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

/**
 * DataInitializer runs automatically on application startup to populate our H2 in-memory database.
 */
@Component // 1. Marks this class as a Spring Bean (component) for the framework to manage.
public class DataInitializer implements CommandLineRunner { // 2. Tells Spring to run the code inside the run() method immediately after startup.

    private final ProductRepository productRepository; // 3. Declares the repository dependency.

    // 4. Constructor Injection: Spring automatically finds and provides the ProductRepository instance here.
    public DataInitializer(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    // 5. The run() method is the entry point that executes on application startup.
    @Override
    public void run(String... args) throws Exception {

        System.out.println("Initializing H2 Database with sample product data...");

        // 6. Data Creation: We use the repository to save Product objects to the database.
        productRepository.save(new Product("Ergonomic Keyboard", "Mechanical keyboard with palm rest.", 120.99, 50));
        productRepository.save(new Product("4K Monitor 27\"", "Ultra HD monitor for design work.", 399.99, 15));
        productRepository.save(new Product("Webcam HD 1080p", "High-definition camera for video conferencing.", 45.00, 120));

        System.out.println("Sample Data Loaded. Total Products: " + productRepository.count());
    }
}
