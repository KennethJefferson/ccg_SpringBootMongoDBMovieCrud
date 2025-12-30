package com.educba.mongodb.demo.repository;

import com.educba.mongodb.demo.model.Movie;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.mongodb.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * Movie Repository interface extending MongoRepository.
 *
 * MongoRepository provides all the basic CRUD operations out of the box:
 * - save(entity) - Creates or updates a document
 * - findById(id) - Finds a document by its ID
 * - findAll() - Retrieves all documents
 * - delete(entity) - Deletes a document
 * - deleteById(id) - Deletes a document by ID
 * - count() - Returns the number of documents
 * - existsById(id) - Checks if a document exists
 *
 * This is an interface, not a class! Spring Data MongoDB automatically
 * provides the implementation at runtime. We just need to extend
 * MongoRepository<EntityType, IdType>.
 *
 * Key difference from JPA:
 * - Extends MongoRepository instead of JpaRepository
 * - Works with MongoDB documents instead of relational tables
 *
 * @author EduCBA
 */
@Repository
public interface MovieRepository extends MongoRepository<Movie, String> {

    /**
     * Find a movie by its ID.
     * This is a custom query method following Spring Data naming conventions.
     *
     * @param movieId The unique identifier of the movie
     * @return The movie if found, null otherwise
     */
    Movie findMovieByMovieId(String movieId);

    /**
     * Find movies by name (exact match).
     *
     * @param movieName The name of the movie
     * @return List of movies with the given name
     */
    List<Movie> findByMovieName(String movieName);

    /**
     * Find movies by name containing a substring (case-insensitive).
     *
     * @param name Part of the movie name to search
     * @return List of matching movies
     */
    List<Movie> findByMovieNameContainingIgnoreCase(String name);

    /**
     * Find movies by hero name.
     *
     * @param heroName The name of the movie hero
     * @return List of movies featuring the given hero
     */
    List<Movie> findByMovieHero(String heroName);

    /**
     * Find movies with duration greater than specified value.
     *
     * @param duration Minimum duration in minutes
     * @return List of movies longer than the specified duration
     */
    List<Movie> findByMovieDurationGreaterThan(Double duration);

    /**
     * Find movies with duration less than specified value.
     *
     * @param duration Maximum duration in minutes
     * @return List of movies shorter than the specified duration
     */
    List<Movie> findByMovieDurationLessThan(Double duration);

    /**
     * Find movies with duration between two values.
     *
     * @param minDuration Minimum duration
     * @param maxDuration Maximum duration
     * @return List of movies within the duration range
     */
    List<Movie> findByMovieDurationBetween(Double minDuration, Double maxDuration);

    /**
     * Custom MongoDB query using @Query annotation.
     * Find movies by hero name using native MongoDB query syntax.
     *
     * @param hero The hero name to search for
     * @return List of matching movies
     */
    @Query("{ 'movieHero' : ?0 }")
    List<Movie> findMoviesByHero(String hero);

    /**
     * Custom query to find movies by name pattern (regex).
     *
     * @param pattern Regex pattern for movie name
     * @return List of matching movies
     */
    @Query("{ 'movieName' : { $regex: ?0, $options: 'i' } }")
    List<Movie> findMoviesByNamePattern(String pattern);
}
