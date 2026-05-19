package com.healthcare.it211ss4b3.controller;

import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/v1/movies")
public class MovieController {

    static class Movie {
        private String movieId;
        private String title;
        private String genre;
        private double rating;

        public Movie(String movieId, String title, String genre, double rating) {
            this.movieId = movieId;
            this.title = title;
            this.genre = genre;
            this.rating = rating;
        }

        public String getMovieId() { return movieId; }
        public String getTitle() { return title; }
        public String getGenre() { return genre; }
        public double getRating() { return rating; }
    }

    // Fake database
    private List<Movie> getAllMovies() {
        List<Movie> movies = new ArrayList<>();
        movies.add(new Movie("M001", "Inception", "Sci-Fi", 8.8));
        movies.add(new Movie("M002", "Parasite", "Drama", 8.6));
        movies.add(new Movie("M003", "Interstellar", "Sci-Fi", 8.7));
        return movies;
    }

    // =========================
    // TÌNH HUỐNG A: PathVariable
    // GET /api/v1/movies/M001
    // =========================
    @GetMapping("/{id}")
    public Movie getMovieById(@PathVariable("id") String id) {

        return getAllMovies()
                .stream()
                .filter(m -> m.getMovieId().equals(id))
                .findFirst()
                .orElse(null);
    }

    // =========================
    // TÌNH HUỐNG B: RequestParam
    // GET /api/v1/movies?genre=Sci-Fi
    // =========================
    @GetMapping
    public List<Movie> getMoviesByGenre(@RequestParam(value = "genre", required = false) String genre) {

        if (genre == null) {
            return getAllMovies();
        }

        return getAllMovies()
                .stream()
                .filter(m -> m.getGenre().equalsIgnoreCase(genre))
                .collect(Collectors.toList());
    }
}