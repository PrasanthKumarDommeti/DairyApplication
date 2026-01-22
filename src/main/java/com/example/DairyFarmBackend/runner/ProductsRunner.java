package com.example.DairyFarmBackend.runner;

import com.example.DairyFarmBackend.repository.HomeProductsRepository;
import com.example.DairyFarmBackend.repository.ProductsRepository;
import com.example.DairyFarmBackend.service.HomeProductsService;
import com.example.DairyFarmBackend.service.ProductsService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class ProductsRunner implements CommandLineRunner {



    private final ProductsRepository repo;
    private final ProductsService service;

    public ProductsRunner(ProductsRepository repo, ProductsService service) {
        this.repo = repo;
        this.service = service;
    }

    @Override
    public void run(String... args) throws Exception {

        // PRINT THE RESULT FROM SERVICE
        System.out.println("Products in product page:");
        service.getAllProducts().forEach(System.out::println);
    }
}

