package com.example.DairyFarmBackend.runner;

import com.example.DairyFarmBackend.repository.HomeProductsRepository;
import com.example.DairyFarmBackend.service.HomeProductsService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class HomeProductsRunner implements CommandLineRunner {

    private final HomeProductsRepository repo;
    private final HomeProductsService service;

    public HomeProductsRunner(HomeProductsRepository repo, HomeProductsService service) {
        this.repo = repo;
        this.service = service;
    }

    @Override
    public void run(String... args) throws Exception {
        System.out.println("Total products in MongoDB: " + repo.count());

        // PRINT THE RESULT FROM SERVICE
        System.out.println("Products with Image URLs:");
        service.getAllProducts().forEach(System.out::println);
    }
}

