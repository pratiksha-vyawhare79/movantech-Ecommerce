package com.ecommerce.backend.config;

import com.ecommerce.backend.model.Product;
import com.ecommerce.backend.model.User;
import com.ecommerce.backend.repository.ProductRepository;
import com.ecommerce.backend.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataInitializer implements CommandLineRunner {

    @Autowired
    private ProductRepository productRepository;

    @Autowired
    private UserRepository userRepository;

    @Override
    public void run(String... args) throws Exception {
        // Initialize sample products
        if (productRepository.count() == 0) {
            productRepository.save(new Product("Laptop Pro", "High-performance laptop with 16GB RAM and 512GB SSD", 999.99, "https://picsum.photos/seed/laptop1/300/200.jpg", 10));
            productRepository.save(new Product("Wireless Mouse", "Ergonomic wireless mouse with long battery life", 29.99, "https://picsum.photos/seed/mouse1/300/200.jpg", 25));
            productRepository.save(new Product("Mechanical Keyboard", "RGB mechanical keyboard with blue switches", 79.99, "https://picsum.photos/seed/keyboard1/300/200.jpg", 15));
            productRepository.save(new Product("USB-C Hub", "7-in-1 USB-C hub with HDMI and SD card reader", 49.99, "https://picsum.photos/seed/hub1/300/200.jpg", 20));
            productRepository.save(new Product("Webcam HD", "1080p HD webcam with built-in microphone", 59.99, "https://picsum.photos/seed/webcam1/300/200.jpg", 12));
            productRepository.save(new Product("Monitor Stand", "Adjustable monitor stand with storage drawer", 39.99, "https://picsum.photos/seed/stand1/300/200.jpg", 18));
            productRepository.save(new Product("Desk Lamp", "LED desk lamp with adjustable brightness", 34.99, "https://picsum.photos/seed/lamp1/300/200.jpg", 22));
            productRepository.save(new Product("Phone Holder", "Adjustable phone holder for desk", 19.99, "https://picsum.photos/seed/holder1/300/200.jpg", 30));
        }

        // Initialize admin user
        if (userRepository.count() == 0) {
            userRepository.save(new User("admin", "admin123", "admin@movantech.com", "ADMIN"));
        }
    }
}
