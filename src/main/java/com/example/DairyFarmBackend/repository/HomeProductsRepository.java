package com.example.DairyFarmBackend.repository;

import com.example.DairyFarmBackend.model.HomeProducts;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface HomeProductsRepository extends MongoRepository<HomeProducts, String> {

}
