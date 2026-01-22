package com.example.DairyFarmBackend.service;


import com.example.DairyFarmBackend.model.Products;
import com.example.DairyFarmBackend.repository.ProductsRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductsService {

    @Autowired
    private ProductsRepository productsRepository;

    public List<Products> getAllProducts(){
        return productsRepository.findAll();
    }
}
