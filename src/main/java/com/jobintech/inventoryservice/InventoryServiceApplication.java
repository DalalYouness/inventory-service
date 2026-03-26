package com.jobintech.inventoryservice;

import com.jobintech.inventoryservice.entities.Product;
import com.jobintech.inventoryservice.repositories.ProductRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.math.BigDecimal;

@SpringBootApplication
public class InventoryServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(InventoryServiceApplication.class, args);
    }

    @Bean
    public CommandLineRunner init(ProductRepository productRepository) {
        return args -> {
            Product p1 = new Product();
            p1.setName("P1");
            p1.setPrice(BigDecimal.valueOf(100));
            p1.setQuantity(10);
            productRepository.save(p1);
            Product p2 = new Product();
            p2.setName("P2");
            p2.setPrice(BigDecimal.valueOf(500));
            p2.setQuantity(5);
            productRepository.save(p2);
            Product p3 = new Product();
            p3.setName("P3");
            p3.setPrice(BigDecimal.valueOf(1000));
            p3.setQuantity(7);
            productRepository.save(p3);

        };
    }

}
