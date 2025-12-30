package com.educba.mongodb.demo;

import com.educba.mongodb.demo.model.Movie;
import com.educba.mongodb.demo.repository.MovieRepository;
import org.junit.jupiter.api.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import java.util.List;
import java.util.Map;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * Integration tests for Spring Boot MongoDB Demo Application.
 *
 * These tests use an embedded MongoDB instance for testing.
 * The de.flapdoodle.embed.mongo dependency provides this functionality.
 */
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
class MongoDbDemoApplicationTests {

    @LocalServerPort
    private int port;

    @Autowired
    private TestRestTemplate restTemplate;

    @Autowired
    private MovieRepository movieRepository;

    private String baseUrl;
    private static String savedMovieId;

    @BeforeEach
    void setUp() {
        baseUrl = "http://localhost:" + port + "/movie";
    }

    @Test
    @Order(1)
    void contextLoads() {
        assertThat(movieRepository).isNotNull();
    }

    @Test
    @Order(2)
    void testCreateMovie() {
        // Arrange
        Movie movie = new Movie("Avengers: Endgame", 181.0, "Iron Man");

        // Act
        ResponseEntity<Map> response = restTemplate.postForEntity(
                baseUrl + "/createMovie",
                movie,
                Map.class
        );

        // Assert
        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.CREATED);
        assertThat(response.getBody()).isNotNull();
        assertThat(response.getBody().get("message")).isEqualTo("Movie Creation Done Successfully");

        // Save the movie ID for later tests
        Map<String, Object> savedMovie = (Map<String, Object>) response.getBody().get("movie");
        savedMovieId = (String) savedMovie.get("movieId");
        assertThat(savedMovieId).isNotNull();
    }

    @Test
    @Order(3)
    void testGetMovieById() {
        // Skip if no movie was created
        if (savedMovieId == null) {
            testCreateMovie();
        }

        // Act
        ResponseEntity<Map> response = restTemplate.getForEntity(
                baseUrl + "/movieById?movieId=" + savedMovieId,
                Map.class
        );

        // Assert
        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.OK);
        assertThat(response.getBody()).isNotNull();
        assertThat(response.getBody().get("message")).isEqualTo("Movie Retrieved By ID Successfully");
    }

    @Test
    @Order(4)
    void testGetAllMovies() {
        // Act
        ResponseEntity<Map> response = restTemplate.getForEntity(
                baseUrl + "/readAllMovies",
                Map.class
        );

        // Assert
        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.OK);
        assertThat(response.getBody()).isNotNull();
        assertThat(response.getBody().get("message")).isEqualTo("Movies Fetched Successfully");
        assertThat(response.getBody().get("movies")).isNotNull();
    }

    @Test
    @Order(5)
    void testSearchByName() {
        // Act
        ResponseEntity<Map> response = restTemplate.getForEntity(
                baseUrl + "/searchByName?name=Avengers",
                Map.class
        );

        // Assert
        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.OK);
        assertThat(response.getBody()).isNotNull();
    }

    @Test
    @Order(6)
    void testGetMovieCount() {
        // Act
        ResponseEntity<Map> response = restTemplate.getForEntity(
                baseUrl + "/count",
                Map.class
        );

        // Assert
        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.OK);
        assertThat(response.getBody()).isNotNull();
        assertThat(response.getBody().get("count")).isNotNull();
    }

    @Test
    @Order(7)
    void testRepositoryDirectly() {
        // Create a movie directly through repository
        Movie movie = new Movie("The Dark Knight", 152.0, "Batman");
        Movie savedMovie = movieRepository.save(movie);

        // Assert save worked
        assertThat(savedMovie.getMovieId()).isNotNull();

        // Find the movie
        Optional<Movie> found = movieRepository.findById(savedMovie.getMovieId());
        assertThat(found).isPresent();
        assertThat(found.get().getMovieName()).isEqualTo("The Dark Knight");

        // Test custom query method
        List<Movie> moviesByHero = movieRepository.findByMovieHero("Batman");
        assertThat(moviesByHero).isNotEmpty();

        // Clean up
        movieRepository.delete(savedMovie);
    }

    @Test
    @Order(8)
    void testUpdateMovie() {
        // Create a movie first
        Movie movie = new Movie("Spider-Man", 120.0, "Peter Parker");
        Movie savedMovie = movieRepository.save(movie);

        // Update the movie name
        savedMovie.setMovieName("Spider-Man: Homecoming");
        Movie updatedMovie = movieRepository.save(savedMovie);

        // Assert
        assertThat(updatedMovie.getMovieName()).isEqualTo("Spider-Man: Homecoming");
        assertThat(updatedMovie.getMovieId()).isEqualTo(savedMovie.getMovieId());

        // Clean up
        movieRepository.delete(updatedMovie);
    }

    @Test
    @Order(9)
    void testDeleteMovie() {
        // Create a movie
        Movie movie = new Movie("Test Movie", 90.0, "Test Hero");
        Movie savedMovie = movieRepository.save(movie);

        // Verify it exists
        assertThat(movieRepository.existsById(savedMovie.getMovieId())).isTrue();

        // Delete it
        movieRepository.deleteById(savedMovie.getMovieId());

        // Verify it's gone
        assertThat(movieRepository.existsById(savedMovie.getMovieId())).isFalse();
    }

    @Test
    @Order(10)
    void testFindByDurationRange() {
        // Create movies with different durations
        Movie shortMovie = movieRepository.save(new Movie("Short Film", 30.0, "Actor A"));
        Movie mediumMovie = movieRepository.save(new Movie("Medium Film", 90.0, "Actor B"));
        Movie longMovie = movieRepository.save(new Movie("Long Film", 180.0, "Actor C"));

        // Find movies between 60 and 120 minutes
        List<Movie> mediumMovies = movieRepository.findByMovieDurationBetween(60.0, 120.0);

        // Assert
        assertThat(mediumMovies).isNotEmpty();
        assertThat(mediumMovies).anyMatch(m -> m.getMovieName().equals("Medium Film"));

        // Clean up
        movieRepository.delete(shortMovie);
        movieRepository.delete(mediumMovie);
        movieRepository.delete(longMovie);
    }

    @AfterAll
    static void cleanup(@Autowired MovieRepository repository) {
        // Clean up all test data
        repository.deleteAll();
    }
}
