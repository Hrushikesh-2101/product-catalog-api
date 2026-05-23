package com.example.demo.config;

import com.example.demo.entities.Product;
import com.example.demo.repositories.ProductRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class ProductDataLoader implements CommandLineRunner {

    private static final Logger log = LoggerFactory.getLogger(ProductDataLoader.class);

    private final ProductRepository productRepository;

    @Value("${app.seed-data:false}")
    private boolean seedData;

    @Value("${app.seed-data.force:false}")
    private boolean forceSeed;

    public ProductDataLoader(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    @Override
    public void run(String... args) {
        if (!seedData) {
            return;
        }

        long count = productRepository.count();
        if (count > 0 && !forceSeed) {
            log.info("Skipping sample data: {} product(s) already exist (set app.seed-data.force=true to reload)", count);
            return;
        }

        if (count > 0) {
            productRepository.deleteAll();
            log.info("Cleared existing products for reload");
        }

        List<Product> samples = sampleProducts();
        productRepository.saveAll(samples);
        log.info("Loaded {} sample products into the database", samples.size());
    }

    private static List<Product> sampleProducts() {
        return List.of(
                product("Wireless Mouse", "SKU-ELEC-001", "Ergonomic wireless mouse", 29.99, "Electronics"),
                product("Mechanical Keyboard", "SKU-ELEC-002", "RGB mechanical keyboard", 89.99, "Electronics"),
                product("USB-C Hub", "SKU-ELEC-003", "7-in-1 USB-C adapter", 45.50, "Electronics"),
                product("27-inch Monitor", "SKU-ELEC-004", "4K IPS display", 349.99, "Electronics"),
                product("Bluetooth Headphones", "SKU-ELEC-005", "Noise cancelling over-ear", 199.00, "Electronics"),
                product("Laptop Stand", "SKU-ELEC-006", "Aluminum adjustable stand", 39.99, "Electronics"),
                product("Webcam HD", "SKU-ELEC-007", "1080p conference webcam", 59.99, "Electronics"),
                product("External SSD 1TB", "SKU-ELEC-008", "Portable NVMe SSD", 129.99, "Electronics"),
                product("Coffee Maker", "SKU-HOME-001", "12-cup drip coffee maker", 49.99, "Home"),
                product("Air Fryer", "SKU-HOME-002", "5.8 quart digital air fryer", 79.99, "Home"),
                product("Vacuum Cleaner", "SKU-HOME-003", "Cordless stick vacuum", 249.99, "Home"),
                product("Bed Sheet Set", "SKU-HOME-004", "Queen cotton sheet set", 59.99, "Home"),
                product("Desk Lamp", "SKU-HOME-005", "LED dimmable desk lamp", 34.99, "Home"),
                product("Running Shoes", "SKU-SPORT-001", "Lightweight running shoes", 119.99, "Sports"),
                product("Yoga Mat", "SKU-SPORT-002", "Non-slip exercise mat", 24.99, "Sports"),
                product("Dumbbell Set", "SKU-SPORT-003", "Adjustable 20kg set", 149.99, "Sports"),
                product("Tennis Racket", "SKU-SPORT-004", "Graphite tennis racket", 89.99, "Sports"),
                product("Water Bottle", "SKU-SPORT-005", "Insulated 1L bottle", 19.99, "Sports"),
                product("Java Programming", "SKU-BOOK-001", "Core Java fundamentals", 44.99, "Books"),
                product("Spring Boot in Action", "SKU-BOOK-002", "Spring Boot guide", 39.99, "Books"),
                product("Clean Code", "SKU-BOOK-003", "Software craftsmanship", 42.50, "Books"),
                product("Design Patterns", "SKU-BOOK-004", "Gang of Four patterns", 54.99, "Books"),
                product("Men Polo Shirt", "SKU-CLOTH-001", "Cotton polo shirt", 29.99, "Clothing"),
                product("Women Jeans", "SKU-CLOTH-002", "Slim fit denim jeans", 59.99, "Clothing"),
                product("Winter Jacket", "SKU-CLOTH-003", "Waterproof winter jacket", 129.99, "Clothing"),
                product("Running Shorts", "SKU-CLOTH-004", "Breathable athletic shorts", 34.99, "Clothing"),
                product("Leather Belt", "SKU-CLOTH-005", "Genuine leather belt", 24.99, "Clothing"),
                product("Gaming Laptop", "SKU-ELEC-009", "RTX gaming laptop 16GB RAM", 1299.99, "Electronics"),
                product("Smart Watch", "SKU-ELEC-010", "Fitness tracking smartwatch", 249.99, "Electronics"),
                product("Tablet 10 inch", "SKU-ELEC-011", "Android tablet 128GB", 299.99, "Electronics"));
    }

    private static Product product(String name, String sku, String description, double price, String category) {
        Product p = new Product();
        p.setName(name);
        p.setSku(sku);
        p.setDescription(description);
        p.setPrice(price);
        p.setCategory(category);
        return p;
    }
}
