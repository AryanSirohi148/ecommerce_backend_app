package com.example.ecommerce.loader;

import com.example.ecommerce.model.Product;
import com.example.ecommerce.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataInitializer implements CommandLineRunner {

    @Autowired
    private ProductRepository productRepository;

    @Override
    public void run(String... args) throws Exception {
        if (productRepository.count() == 0) {
            Product p1 = new Product();
            p1.setName("Laptop");
            p1.setDescription("Gaming Laptop");
            p1.setPrice(50000.0);
            p1.setStock(10);
            productRepository.save(p1);

            Product p2 = new Product();
            p2.setName("Mouse");
            p2.setDescription("Wireless Mouse");
            p2.setPrice(1000.0);
            p2.setStock(50);
            productRepository.save(p2);

            Product p3 = new Product();
            p3.setName("Keyboard");
            p3.setDescription("Mechanical Keyboard");
            p3.setPrice(3000.0);
            p3.setStock(30);
            productRepository.save(p3);

            System.out.println("Sample products initialized.");
        }
    }
}
