package com.example.DairyFarmBackend.database;

import com.mongodb.client.MongoClient;
import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class MongoConnectionChecker {

    @Autowired
    private MongoClient mongoClient;

    @PostConstruct
    public void checkConnection() {
        try {
            mongoClient.listDatabaseNames().first();
            System.out.println("✅ MongoDB Connected Successfully!");
        } catch (Exception e) {
            System.out.println("❌ MongoDB Connection Failed: " + e.getMessage());
        }

    }
}
