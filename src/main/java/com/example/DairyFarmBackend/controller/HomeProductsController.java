package com.example.DairyFarmBackend.controller;

import com.example.DairyFarmBackend.model.HomeProducts;
import com.example.DairyFarmBackend.service.HomeProductsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/products")
@CrossOrigin("*")
public class HomeProductsController {

    @Autowired
    private HomeProductsService service;

    @GetMapping
    public ResponseEntity<List<HomeProducts>> getAll() {
        List<HomeProducts> products = service.getAllProducts();
        return ResponseEntity.ok(products);
    }
}
