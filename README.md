# Spring Boot MongoDB Movie CRUD Application

A complete REST API application demonstrating Spring Boot integration with MongoDB for movie management operations.

## Overview

This project showcases:
- **NoSQL Database Integration**: MongoDB as the document database
- **Spring Data MongoDB**: Using MongoRepository for CRUD operations
- **REST API**: Full CRUD endpoints for movie management
- **Document-based Storage**: JSON-like document storage instead of relational tables

## What is MongoDB?

MongoDB is an open-source **NoSQL document database** that uses JSON-like documents with flexible schemas. Unlike traditional relational databases (RDBMS) that use tables with rows and columns, MongoDB stores data as documents in collections.

### Why NoSQL?

1. **Large volumes of data**: Handles structured, semi-structured, and unstructured data
2. **Rapid schema changes**: Agile development with frequent schema iterations
3. **Object-oriented**: Data is stored as objects, making it easy to work with
4. **Scalability**: Geographically distributed scale-out architecture
5. **Flexibility**: No rigid table structure required

### NoSQL Database Types

| Type | Description | Examples |
|------|-------------|----------|
| Document | Key-value pairs with complex nested structures | MongoDB |
| Graph | Network-based data (social connections) | Neo4j, Giraffe |
| Key-Value | Simple attribute-value pairs | Redis, Berkeley DB |
| Wide Column | Column-based storage for large datasets | Cassandra, HBase |

## Project Structure

```
Project_SpringBootMongoDBMovieCrud/
├── pom.xml                          # Maven dependencies
├── src/
│   ├── main/
│   │   ├── java/com/educba/mongodb/demo/
│   │   │   ├── MongoDbDemoApplication.java    # Main application
│   │   │   ├── model/
│   │   │   │   └── Movie.java                 # Document entity
│   │   │   ├── repository/
│   │   │   │   └── MovieRepository.java       # MongoDB repository
│   │   │   └── controller/
│   │   │       └── MovieController.java       # REST endpoints
│   │   └── resources/
│   │       └── application.properties         # Configuration
│   └── test/
│       └── java/com/educba/mongodb/demo/
│           └── MongoDbDemoApplicationTests.java
├── README.md
├── USAGE.md
└── CHANGELOG.md
```

## Prerequisites

- Java 17 or higher
- Maven 3.6+
- MongoDB 4.4+ (running locally or remotely)

## MongoDB Installation

### Windows
1. Download MongoDB Community Server from [mongodb.com](https://www.mongodb.com/try/download/community)
2. Install using the MSI installer
3. MongoDB runs as a Windows service by default on port 27017

### Mac
```bash
brew tap mongodb/brew
brew install mongodb-community
brew services start mongodb-community
```

### Linux (Ubuntu)
```bash
sudo apt-get install mongodb
sudo systemctl start mongodb
```

### Docker
```bash
docker run -d -p 27017:27017 --name mongodb mongo:latest
```

## Configuration

The application connects to MongoDB using these properties in `application.properties`:

```properties
# Database name
spring.data.mongodb.database=eduCbaNoSQL

# MongoDB host
spring.data.mongodb.host=localhost

# MongoDB port (default: 27017)
spring.data.mongodb.port=27017
```

### Alternative URI Format
```properties
# Use URI instead of host/port
spring.data.mongodb.uri=mongodb://username:password@localhost:27017/eduCbaNoSQL
```

## Running the Application

1. **Start MongoDB**:
   ```bash
   # Verify MongoDB is running
   mongosh
   ```

2. **Build the application**:
   ```bash
   mvn clean install
   ```

3. **Run the application**:
   ```bash
   mvn spring-boot:run
   ```

4. **Access the API**:
   - Base URL: `http://localhost:8080/movie`

## Key Concepts

### @Document Annotation
Unlike JPA's `@Entity`, MongoDB uses `@Document` to mark a class as a MongoDB document:

```java
@Document(collection = "movies")
public class Movie {
    @Id
    private String movieId;
    private String movieName;
    // ...
}
```

### MongoRepository
Spring Data MongoDB provides `MongoRepository` interface with built-in CRUD methods:

```java
public interface MovieRepository extends MongoRepository<Movie, String> {
    // Custom query methods
    Movie findMovieByMovieId(String movieId);
    List<Movie> findByMovieNameContainingIgnoreCase(String name);
}
```

### Built-in Methods
- `save(entity)` - Create or update
- `findById(id)` - Find by ID
- `findAll()` - Get all documents
- `deleteById(id)` - Delete by ID
- `count()` - Count documents

## API Endpoints

| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | `/movie/createMovie` | Create a new movie |
| GET | `/movie/movieById?movieId={id}` | Get movie by ID |
| GET | `/movie/readAllMovies` | Get all movies |
| PUT | `/movie/updateMovie?movieId={id}&movieName={name}` | Update movie name |
| PUT | `/movie/updateMovieFull?movieId={id}` | Update full movie |
| DELETE | `/movie/deleteMovie?movieId={id}` | Delete a movie |
| DELETE | `/movie/deleteAllMovies` | Delete all movies |
| GET | `/movie/searchByName?name={name}` | Search by name |
| GET | `/movie/searchByHero?hero={hero}` | Search by hero |
| GET | `/movie/searchByDuration?min={min}&max={max}` | Search by duration |
| GET | `/movie/count` | Get movie count |

## Dependencies

```xml
<!-- Spring Boot Starter Data MongoDB -->
<dependency>
    <groupId>org.springframework.boot</groupId>
    <artifactId>spring-boot-starter-data-mongodb</artifactId>
</dependency>

<!-- Spring Boot Starter Web -->
<dependency>
    <groupId>org.springframework.boot</groupId>
    <artifactId>spring-boot-starter-web</artifactId>
</dependency>
```

## Differences from JPA/RDBMS

| Aspect | JPA/RDBMS | Spring Data MongoDB |
|--------|-----------|---------------------|
| Annotation | `@Entity` | `@Document` |
| ID Annotation | `javax.persistence.Id` | `org.springframework.data.annotation.Id` |
| Repository | `JpaRepository` | `MongoRepository` |
| Data Structure | Tables/Rows | Documents/Collections |
| Schema | Fixed | Flexible |
| Template | `JdbcTemplate` | `MongoTemplate` |

## Testing

Run tests with embedded MongoDB:

```bash
mvn test
```

## Additional Resources

- [Spring Data MongoDB Documentation](https://docs.spring.io/spring-data/mongodb/docs/current/reference/html/)
- [MongoDB Manual](https://docs.mongodb.com/manual/)
- [Spring Boot Reference](https://docs.spring.io/spring-boot/docs/current/reference/html/)

## License

This project is part of the Java Spring Boot Complete Course Bundle by EduCBA.
