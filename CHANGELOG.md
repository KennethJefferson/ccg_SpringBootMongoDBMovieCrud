# Changelog

All notable changes to this project will be documented in this file.

## [1.0.0] - 2024-12-29

### Added
- Initial project setup with Spring Boot 3.2.0
- MongoDB integration using Spring Data MongoDB
- Movie document entity with @Document annotation
- MovieRepository interface extending MongoRepository
- Full CRUD REST API endpoints:
  - POST `/movie/createMovie` - Create new movie
  - GET `/movie/movieById` - Get movie by ID
  - GET `/movie/readAllMovies` - Get all movies
  - PUT `/movie/updateMovie` - Update movie name
  - PUT `/movie/updateMovieFull` - Update full movie
  - DELETE `/movie/deleteMovie` - Delete movie
  - DELETE `/movie/deleteAllMovies` - Delete all movies
- Search endpoints:
  - GET `/movie/searchByName` - Search by movie name
  - GET `/movie/searchByHero` - Search by hero name
  - GET `/movie/searchByDuration` - Search by duration range
  - GET `/movie/count` - Get total movie count
- Custom repository query methods:
  - findMovieByMovieId()
  - findByMovieName()
  - findByMovieNameContainingIgnoreCase()
  - findByMovieHero()
  - findByMovieDurationGreaterThan()
  - findByMovieDurationLessThan()
  - findByMovieDurationBetween()
- Native MongoDB query using @Query annotation
- Integration tests with embedded MongoDB
- Comprehensive documentation (README.md, USAGE.md)
- Application properties configuration for MongoDB connection

### Technical Details
- Java 17
- Spring Boot 3.2.0
- Spring Data MongoDB
- Maven build system
- Embedded MongoDB for testing (de.flapdoodle.embed.mongo)

### Course Reference
- Java Spring Boot Advanced Course
- Lectures 57-62: NoSQL and MongoDB Integration
