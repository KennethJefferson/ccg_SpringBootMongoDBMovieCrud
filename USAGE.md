# Usage Guide - Spring Boot MongoDB Movie CRUD

## Quick Start

### 1. Start MongoDB
```bash
# Check if MongoDB is running
mongosh

# If not running, start it:
# Windows: MongoDB service starts automatically
# Mac: brew services start mongodb-community
# Linux: sudo systemctl start mongodb
```

### 2. Run the Application
```bash
cd Project_SpringBootMongoDBMovieCrud
mvn spring-boot:run
```

### 3. Test the API
Open a new terminal or use a REST client like Postman.

---

## API Examples

### Create a Movie

**Request:**
```bash
curl -X POST http://localhost:8080/movie/createMovie \
  -H "Content-Type: application/json" \
  -d '{
    "movieName": "Avengers: Endgame",
    "movieDuration": 181.0,
    "movieHero": "Iron Man"
  }'
```

**Response:**
```json
{
  "message": "Movie Creation Done Successfully",
  "movie": {
    "movieId": "6570abc123def456",
    "movieName": "Avengers: Endgame",
    "movieDuration": 181.0,
    "movieHero": "Iron Man"
  }
}
```

---

### Get Movie by ID

**Request:**
```bash
curl http://localhost:8080/movie/movieById?movieId=6570abc123def456
```

**Response:**
```json
{
  "message": "Movie Retrieved By ID Successfully",
  "movie": {
    "movieId": "6570abc123def456",
    "movieName": "Avengers: Endgame",
    "movieDuration": 181.0,
    "movieHero": "Iron Man"
  }
}
```

---

### Get All Movies

**Request:**
```bash
curl http://localhost:8080/movie/readAllMovies
```

**Response:**
```json
{
  "message": "Movies Fetched Successfully",
  "count": 3,
  "movies": [
    {
      "movieId": "6570abc123def456",
      "movieName": "Avengers: Endgame",
      "movieDuration": 181.0,
      "movieHero": "Iron Man"
    },
    {
      "movieId": "6570def789abc012",
      "movieName": "The Dark Knight",
      "movieDuration": 152.0,
      "movieHero": "Batman"
    }
  ]
}
```

---

### Update Movie Name

**Request:**
```bash
curl -X PUT "http://localhost:8080/movie/updateMovie?movieId=6570abc123def456&movieName=Avengers%3A%20Infinity%20War"
```

**Response:**
```json
{
  "message": "Movie Name Updated Successfully",
  "movie": {
    "movieId": "6570abc123def456",
    "movieName": "Avengers: Infinity War",
    "movieDuration": 181.0,
    "movieHero": "Iron Man"
  }
}
```

---

### Update Full Movie

**Request:**
```bash
curl -X PUT "http://localhost:8080/movie/updateMovieFull?movieId=6570abc123def456" \
  -H "Content-Type: application/json" \
  -d '{
    "movieName": "Avengers: Age of Ultron",
    "movieDuration": 141.0,
    "movieHero": "The Avengers Team"
  }'
```

**Response:**
```json
{
  "message": "Movie Updated Successfully",
  "movie": {
    "movieId": "6570abc123def456",
    "movieName": "Avengers: Age of Ultron",
    "movieDuration": 141.0,
    "movieHero": "The Avengers Team"
  }
}
```

---

### Delete a Movie

**Request:**
```bash
curl -X DELETE "http://localhost:8080/movie/deleteMovie?movieId=6570abc123def456"
```

**Response:**
```json
{
  "status": 1,
  "message": "Movie Is Deleted Successfully"
}
```

---

### Search Movies by Name

**Request:**
```bash
curl "http://localhost:8080/movie/searchByName?name=avengers"
```

**Response:**
```json
{
  "message": "Search Results",
  "count": 2,
  "movies": [
    {
      "movieId": "6570abc123def456",
      "movieName": "Avengers: Endgame",
      "movieDuration": 181.0,
      "movieHero": "Iron Man"
    },
    {
      "movieId": "6570xyz789pqr012",
      "movieName": "Avengers: Infinity War",
      "movieDuration": 149.0,
      "movieHero": "Thanos"
    }
  ]
}
```

---

### Search Movies by Hero

**Request:**
```bash
curl "http://localhost:8080/movie/searchByHero?hero=Batman"
```

**Response:**
```json
{
  "message": "Movies by Hero: Batman",
  "count": 2,
  "movies": [
    {
      "movieId": "6570def789abc012",
      "movieName": "The Dark Knight",
      "movieDuration": 152.0,
      "movieHero": "Batman"
    },
    {
      "movieId": "6570ghi456def789",
      "movieName": "Batman Begins",
      "movieDuration": 140.0,
      "movieHero": "Batman"
    }
  ]
}
```

---

### Search Movies by Duration Range

**Request:**
```bash
curl "http://localhost:8080/movie/searchByDuration?minDuration=120&maxDuration=180"
```

**Response:**
```json
{
  "message": "Movies with duration between 120.0 and 180.0 minutes",
  "count": 3,
  "movies": [
    {
      "movieId": "6570def789abc012",
      "movieName": "The Dark Knight",
      "movieDuration": 152.0,
      "movieHero": "Batman"
    }
  ]
}
```

---

### Get Movie Count

**Request:**
```bash
curl http://localhost:8080/movie/count
```

**Response:**
```json
{
  "message": "Total Movies Count",
  "count": 5
}
```

---

### Delete All Movies

**Request:**
```bash
curl -X DELETE http://localhost:8080/movie/deleteAllMovies
```

**Response:**
```json
{
  "status": 1,
  "message": "5 Movies Deleted Successfully"
}
```

---

## Using MongoDB Shell

### Connect to MongoDB
```bash
mongosh
```

### Switch to Database
```javascript
use eduCbaNoSQL
```

### View Collections
```javascript
show collections
```

### View All Movies
```javascript
db.movies.find()
```

### Find Movie by Name
```javascript
db.movies.find({ movieName: "Avengers: Endgame" })
```

### Find Movies by Hero
```javascript
db.movies.find({ movieHero: "Batman" })
```

### Count Movies
```javascript
db.movies.countDocuments()
```

### Insert Movie Directly
```javascript
db.movies.insertOne({
  movieName: "Inception",
  movieDuration: 148.0,
  movieHero: "Dom Cobb"
})
```

---

## Postman Collection

Create a new Postman collection with these requests:

1. **Create Movie**
   - Method: POST
   - URL: `http://localhost:8080/movie/createMovie`
   - Body (JSON): `{ "movieName": "...", "movieDuration": ..., "movieHero": "..." }`

2. **Get Movie by ID**
   - Method: GET
   - URL: `http://localhost:8080/movie/movieById`
   - Params: `movieId`

3. **Get All Movies**
   - Method: GET
   - URL: `http://localhost:8080/movie/readAllMovies`

4. **Update Movie Name**
   - Method: PUT
   - URL: `http://localhost:8080/movie/updateMovie`
   - Params: `movieId`, `movieName`

5. **Delete Movie**
   - Method: DELETE
   - URL: `http://localhost:8080/movie/deleteMovie`
   - Params: `movieId`

---

## Sample Data Script

Add multiple movies at once:

```bash
# Create sample movies
curl -X POST http://localhost:8080/movie/createMovie -H "Content-Type: application/json" -d '{"movieName":"The Shawshank Redemption","movieDuration":142.0,"movieHero":"Andy Dufresne"}'

curl -X POST http://localhost:8080/movie/createMovie -H "Content-Type: application/json" -d '{"movieName":"The Godfather","movieDuration":175.0,"movieHero":"Vito Corleone"}'

curl -X POST http://localhost:8080/movie/createMovie -H "Content-Type: application/json" -d '{"movieName":"Pulp Fiction","movieDuration":154.0,"movieHero":"Vincent Vega"}'

curl -X POST http://localhost:8080/movie/createMovie -H "Content-Type: application/json" -d '{"movieName":"The Matrix","movieDuration":136.0,"movieHero":"Neo"}'

curl -X POST http://localhost:8080/movie/createMovie -H "Content-Type: application/json" -d '{"movieName":"Interstellar","movieDuration":169.0,"movieHero":"Cooper"}'
```

---

## Error Responses

### Movie Not Found
```json
{
  "message": "Movie not found with ID: invalid-id",
  "status": 0
}
```

### Invalid Request
```json
{
  "timestamp": "2024-01-15T10:30:00.000+00:00",
  "status": 400,
  "error": "Bad Request",
  "path": "/movie/createMovie"
}
```

---

## Troubleshooting

### MongoDB Connection Failed
```
Error: MongoDB connection refused
```
**Solution**: Ensure MongoDB is running on port 27017

### Database Not Created
MongoDB creates databases automatically when the first document is inserted.

### Port Already in Use
```properties
# Change port in application.properties
server.port=8081
```

### Clear All Data
```javascript
// In MongoDB shell
use eduCbaNoSQL
db.dropDatabase()
```
