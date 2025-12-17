package com.example.DairyFarmBackend.model;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "HomeProducts")
@Data
public class HomeProducts {

    @Id
    private String _id;   // MongoDB ObjectId
    private String id;    // Your custom ID
    private String name;
    private String slogan;
    private String description;
    private String imageUrl;

}
