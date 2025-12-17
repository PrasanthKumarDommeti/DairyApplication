package com.example.DairyFarmBackend.service;

import com.example.DairyFarmBackend.model.HomeProducts;
import com.example.DairyFarmBackend.repository.HomeProductsRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

@RestController
@Service
public class HomeProductsService {

    @Autowired
    private  HomeProductsRepository repository;



    public List<HomeProducts> getAllProducts() {
        return repository.findAll();
    }



}
