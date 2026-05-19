package com.ex03.controller;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/v1")
public class MovieController {
    @Getter
    @Setter
    @NoArgsConstructor
    @AllArgsConstructor
    static class Movie {
        private String movieId;
        private String title;
        private String genre;
        private double rating;
    }
    private final List<Movie> movies = List.of(
            new Movie("M001", "Inception", "Sci-Fi", 8.8),
            new Movie("M002", "Parasite", "Drama", 8.6),
            new Movie("M003", "Interstellar", "Sci-Fi", 8.7),
            new Movie("M004", "Titanic", "Romance", 7.9)
    );

    @GetMapping("/movies/{movieId}")
    public Movie getMovieById(@PathVariable String movieId) {
        return movies.stream()
                .filter(movie -> movie.getMovieId().equals(movieId))
                .findFirst()
                .orElse(null);
    }


    @GetMapping("/movies")
    public List<Movie> getMoviesByGenre(@RequestParam String genre){
        return movies.stream()
                .filter(movie -> movie.getGenre().equalsIgnoreCase(genre))
                .collect(Collectors.toList());
    }
}
