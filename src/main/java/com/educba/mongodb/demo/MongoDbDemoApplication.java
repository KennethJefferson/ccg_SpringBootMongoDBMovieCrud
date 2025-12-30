package com.educba.mongodb.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Main Spring Boot Application class for MongoDB Demo.
 *
 * This application demonstrates:
 * - Spring Boot integration with MongoDB (NoSQL database)
 * - Using MongoRepository for CRUD operations
 * - REST API endpoints for movie management
 * - Document-based data storage with JSON-like schema
 *
 * MongoDB is a document database that stores data in JSON-like documents,
 * making it ideal for handling large volumes of semi-structured data.
 *
 * @author EduCBA
 */
@SpringBootApplication
public class MongoDbDemoApplication {

    public static void main(String[] args) {
        SpringApplication.run(MongoDbDemoApplication.class, args);
        System.out.println("==============================================");
        System.out.println("  Spring Boot MongoDB Demo Application Started");
        System.out.println("  Database: eduCbaNoSQL");
        System.out.println("  API Base URL: http://localhost:8080/movie");
        System.out.println("==============================================");
    }
}
