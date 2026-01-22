package com.example.DairyFarmBackend.repository;

import com.example.DairyFarmBackend.model.Products;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface ProductsRepository extends MongoRepository<Products, String> {

}
