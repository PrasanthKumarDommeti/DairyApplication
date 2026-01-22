package com.example.DairyFarmBackend.controller;



import com.example.DairyFarmBackend.model.HomeProducts;
import com.example.DairyFarmBackend.model.Products;
import com.example.DairyFarmBackend.service.ProductsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;


@RestController
@RequestMapping("/products")
@CrossOrigin("*")
public class ProductsController {

    @Autowired
    private ProductsService productsService;

    @GetMapping
    public ResponseEntity<List<Products>> getAll() {
        List<Products> products = productsService.getAllProducts();
        return ResponseEntity.ok(products);
    }
}
