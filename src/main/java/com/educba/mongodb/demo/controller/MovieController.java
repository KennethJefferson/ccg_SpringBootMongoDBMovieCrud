package com.educba.mongodb.demo.controller;

import com.educba.mongodb.demo.model.Movie;
import com.educba.mongodb.demo.repository.MovieRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

/**
 * REST Controller for Movie CRUD operations.
 *
 * This controller demonstrates:
 * - Using MongoRepository for database operations
 * - RESTful API design with Spring Boot
 * - CRUD operations: Create, Read, Update, Delete
 *
 * All responses are returned as Map<String, Object> containing:
 * - message: Status/result message
 * - movie/movies: The movie data
 * - status: Numeric status indicator (1 for success)
 *
 * @author EduCBA
 */
@RestController
@RequestMapping("/movie")
public class MovieController {

    /**
     * MovieRepository is auto-wired by Spring.
     * Spring Data MongoDB provides the implementation automatically.
     */
    @Autowired
    private MovieRepository movieRepository;

    /**
     * CREATE - Add a new movie to the database.
     *
     * The save() method from MongoRepository:
     * - Creates a new document if the ID doesn't exist
     * - Updates the document if the ID already exists
     *
     * @param movie Movie object from request body (JSON)
     * @return Map containing success message and saved movie
     *
     * Example request:
     * POST /movie/createMovie
     * {
     *   "movieName": "Avengers",
     *   "movieDuration": 150.5,
     *   "movieHero": "Iron Man"
     * }
     */
    @PostMapping("/createMovie")
    public ResponseEntity<Map<String, Object>> createMovie(@RequestBody Movie movie) {
        // Save the movie - MongoDB generates ID automatically
        Movie savedMovie = movieRepository.save(movie);

        // Prepare response map
        Map<String, Object> movieMap = new HashMap<>();
        movieMap.put("message", "Movie Creation Done Successfully");
        movieMap.put("movie", savedMovie);

        return ResponseEntity.status(HttpStatus.CREATED).body(movieMap);
    }

    /**
     * READ - Get a movie by its ID.
     *
     * Uses findById() from MongoRepository which returns an Optional.
     *
     * @param movieId The unique identifier of the movie
     * @return Map containing the movie if found, error message otherwise
     *
     * Example request:
     * GET /movie/movieById?movieId=abc123
     */
    @GetMapping("/movieById")
    public ResponseEntity<Map<String, Object>> getMovieById(@RequestParam String movieId) {
        Optional<Movie> movieOptional = movieRepository.findById(movieId);

        Map<String, Object> movieMap = new HashMap<>();

        if (movieOptional.isPresent()) {
            Movie movie = movieOptional.get();
            movieMap.put("message", "Movie Retrieved By ID Successfully");
            movieMap.put("movie", movie);
            return ResponseEntity.ok(movieMap);
        } else {
            movieMap.put("message", "Movie not found with ID: " + movieId);
            movieMap.put("status", 0);
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(movieMap);
        }
    }

    /**
     * READ ALL - Get all movies from the database.
     *
     * Uses findAll() from MongoRepository.
     *
     * @return Map containing list of all movies
     *
     * Example request:
     * GET /movie/readAllMovies
     */
    @GetMapping("/readAllMovies")
    public ResponseEntity<Map<String, Object>> readAllMovies() {
        List<Movie> movieList = movieRepository.findAll();

        Map<String, Object> movieMap = new HashMap<>();
        movieMap.put("message", "Movies Fetched Successfully");
        movieMap.put("movies", movieList);
        movieMap.put("count", movieList.size());

        return ResponseEntity.ok(movieMap);
    }

    /**
     * UPDATE - Update an existing movie.
     *
     * The update process:
     * 1. Find the movie by ID
     * 2. Update the desired fields
     * 3. Save the movie (save() updates existing documents)
     *
     * Note: MongoDB doesn't have a separate update method in MongoRepository.
     * We use save() which updates if the ID exists.
     *
     * @param movieId The ID of the movie to update
     * @param movieName The new movie name
     * @return Map containing success message and updated movie
     *
     * Example request:
     * PUT /movie/updateMovie?movieId=abc123&movieName=New%20Name
     */
    @PutMapping("/updateMovie")
    public ResponseEntity<Map<String, Object>> updateMovie(
            @RequestParam String movieId,
            @RequestParam String movieName) {

        Optional<Movie> movieOptional = movieRepository.findById(movieId);
        Map<String, Object> movieMap = new HashMap<>();

        if (movieOptional.isPresent()) {
            Movie movie = movieOptional.get();

            // Update the movie name
            movie.setMovieName(movieName);

            // Save updates the existing document because ID already exists
            Movie updatedMovie = movieRepository.save(movie);

            movieMap.put("message", "Movie Name Updated Successfully");
            movieMap.put("movie", updatedMovie);
            return ResponseEntity.ok(movieMap);
        } else {
            movieMap.put("message", "Movie not found with ID: " + movieId);
            movieMap.put("status", 0);
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(movieMap);
        }
    }

    /**
     * UPDATE (Full) - Update all fields of a movie.
     *
     * @param movieId The ID of the movie to update
     * @param movie The updated movie data
     * @return Map containing success message and updated movie
     *
     * Example request:
     * PUT /movie/updateMovieFull?movieId=abc123
     * {
     *   "movieName": "Updated Title",
     *   "movieDuration": 180.0,
     *   "movieHero": "New Hero"
     * }
     */
    @PutMapping("/updateMovieFull")
    public ResponseEntity<Map<String, Object>> updateMovieFull(
            @RequestParam String movieId,
            @RequestBody Movie movie) {

        Optional<Movie> existingMovie = movieRepository.findById(movieId);
        Map<String, Object> movieMap = new HashMap<>();

        if (existingMovie.isPresent()) {
            // Set the ID to ensure we update the correct document
            movie.setMovieId(movieId);

            Movie updatedMovie = movieRepository.save(movie);

            movieMap.put("message", "Movie Updated Successfully");
            movieMap.put("movie", updatedMovie);
            return ResponseEntity.ok(movieMap);
        } else {
            movieMap.put("message", "Movie not found with ID: " + movieId);
            movieMap.put("status", 0);
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(movieMap);
        }
    }

    /**
     * DELETE - Remove a movie from the database.
     *
     * Uses deleteById() from MongoRepository.
     *
     * @param movieId The ID of the movie to delete
     * @return Map containing success status
     *
     * Example request:
     * DELETE /movie/deleteMovie?movieId=abc123
     */
    @DeleteMapping("/deleteMovie")
    public ResponseEntity<Map<String, Object>> deleteMovie(@RequestParam String movieId) {
        Map<String, Object> movieMap = new HashMap<>();

        if (movieRepository.existsById(movieId)) {
            movieRepository.deleteById(movieId);
            movieMap.put("status", 1);
            movieMap.put("message", "Movie Is Deleted Successfully");
            return ResponseEntity.ok(movieMap);
        } else {
            movieMap.put("status", 0);
            movieMap.put("message", "Movie not found with ID: " + movieId);
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(movieMap);
        }
    }

    /**
     * DELETE ALL - Remove all movies from the database.
     *
     * WARNING: This is a destructive operation!
     *
     * @return Map containing success status
     *
     * Example request:
     * DELETE /movie/deleteAllMovies
     */
    @DeleteMapping("/deleteAllMovies")
    public ResponseEntity<Map<String, Object>> deleteAllMovies() {
        long count = movieRepository.count();
        movieRepository.deleteAll();

        Map<String, Object> movieMap = new HashMap<>();
        movieMap.put("status", 1);
        movieMap.put("message", count + " Movies Deleted Successfully");

        return ResponseEntity.ok(movieMap);
    }

    // ==================== Additional Search Endpoints ====================

    /**
     * Search movies by name (partial match, case-insensitive).
     *
     * @param name Part of the movie name to search
     * @return List of matching movies
     */
    @GetMapping("/searchByName")
    public ResponseEntity<Map<String, Object>> searchByName(@RequestParam String name) {
        List<Movie> movies = movieRepository.findByMovieNameContainingIgnoreCase(name);

        Map<String, Object> response = new HashMap<>();
        response.put("message", "Search Results");
        response.put("movies", movies);
        response.put("count", movies.size());

        return ResponseEntity.ok(response);
    }

    /**
     * Search movies by hero name.
     *
     * @param hero The hero name to search
     * @return List of movies featuring the hero
     */
    @GetMapping("/searchByHero")
    public ResponseEntity<Map<String, Object>> searchByHero(@RequestParam String hero) {
        List<Movie> movies = movieRepository.findByMovieHero(hero);

        Map<String, Object> response = new HashMap<>();
        response.put("message", "Movies by Hero: " + hero);
        response.put("movies", movies);
        response.put("count", movies.size());

        return ResponseEntity.ok(response);
    }

    /**
     * Search movies by duration range.
     *
     * @param minDuration Minimum duration
     * @param maxDuration Maximum duration
     * @return List of movies within the duration range
     */
    @GetMapping("/searchByDuration")
    public ResponseEntity<Map<String, Object>> searchByDuration(
            @RequestParam Double minDuration,
            @RequestParam Double maxDuration) {

        List<Movie> movies = movieRepository.findByMovieDurationBetween(minDuration, maxDuration);

        Map<String, Object> response = new HashMap<>();
        response.put("message", "Movies with duration between " + minDuration + " and " + maxDuration + " minutes");
        response.put("movies", movies);
        response.put("count", movies.size());

        return ResponseEntity.ok(response);
    }

    /**
     * Get count of all movies.
     *
     * @return Total number of movies in the database
     */
    @GetMapping("/count")
    public ResponseEntity<Map<String, Object>> getMovieCount() {
        long count = movieRepository.count();

        Map<String, Object> response = new HashMap<>();
        response.put("message", "Total Movies Count");
        response.put("count", count);

        return ResponseEntity.ok(response);
    }
}
