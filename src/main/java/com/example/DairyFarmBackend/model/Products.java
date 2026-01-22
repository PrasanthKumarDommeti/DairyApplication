package com.example.DairyFarmBackend.model;


import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection ="ProductDetails")
@Data
public class Products {

    @Id
    private String id;
    private String name;
    private String netQuantity;
    private String mrp;
    private String price;
    private String discount;
}
