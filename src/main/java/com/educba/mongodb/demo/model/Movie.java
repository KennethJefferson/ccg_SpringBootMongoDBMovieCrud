package com.educba.mongodb.demo.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

/**
 * Movie entity class representing a document in MongoDB.
 *
 * In MongoDB, data is stored as documents (JSON-like structures) rather than
 * traditional table rows. The @Document annotation marks this class as a
 * MongoDB document, similar to how @Entity marks a JPA entity.
 *
 * Key differences from traditional JPA entities:
 * - Uses @Document instead of @Entity
 * - Uses @Id from org.springframework.data.annotation (not javax.persistence)
 * - No need for @Table annotation - collection name derived from class name
 * - Supports nested documents and arrays natively
 *
 * MongoDB document structure for a movie:
 * {
 *   "_id": "generated-id-string",
 *   "movieName": "Movie Title",
 *   "movieDuration": 120.5,
 *   "movieHero": "Actor Name"
 * }
 *
 * @author EduCBA
 */
@Document(collection = "movies")
public class Movie {

    /**
     * Unique identifier for the movie document.
     * MongoDB automatically generates a unique ObjectId if not provided.
     */
    @Id
    private String movieId;

    /**
     * Name/title of the movie.
     */
    private String movieName;

    /**
     * Duration of the movie in minutes.
     */
    private Double movieDuration;

    /**
     * Lead actor/hero of the movie.
     */
    private String movieHero;

    // Default constructor required by Spring Data MongoDB
    public Movie() {
    }

    // Parameterized constructor
    public Movie(String movieName, Double movieDuration, String movieHero) {
        this.movieName = movieName;
        this.movieDuration = movieDuration;
        this.movieHero = movieHero;
    }

    // Full constructor with ID
    public Movie(String movieId, String movieName, Double movieDuration, String movieHero) {
        this.movieId = movieId;
        this.movieName = movieName;
        this.movieDuration = movieDuration;
        this.movieHero = movieHero;
    }

    // Getters and Setters
    public String getMovieId() {
        return movieId;
    }

    public void setMovieId(String movieId) {
        this.movieId = movieId;
    }

    public String getMovieName() {
        return movieName;
    }

    public void setMovieName(String movieName) {
        this.movieName = movieName;
    }

    public Double getMovieDuration() {
        return movieDuration;
    }

    public void setMovieDuration(Double movieDuration) {
        this.movieDuration = movieDuration;
    }

    public String getMovieHero() {
        return movieHero;
    }

    public void setMovieHero(String movieHero) {
        this.movieHero = movieHero;
    }

    /**
     * toString method for printing movie details.
     * Useful for debugging and logging.
     */
    @Override
    public String toString() {
        return "Movie{" +
                "movieId='" + movieId + '\'' +
                ", movieName='" + movieName + '\'' +
                ", movieDuration=" + movieDuration +
                ", movieHero='" + movieHero + '\'' +
                '}';
    }
}
