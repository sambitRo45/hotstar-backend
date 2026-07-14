package com.hotstar.backend.controller;

import com.hotstar.backend.entity.Movie;
import com.hotstar.backend.service.MovieService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/movies")
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:3000")
public class MovieController {

    private final MovieService movieService;

    @GetMapping
    public List<Movie> getAllMovies() {
        return movieService.getAllMovies();
    }

    @GetMapping("/{id}")
    public Movie getMovieById(@PathVariable Long id) {
        return movieService.getMovieById(id);
    }

    @GetMapping("/search")
    public List<Movie> searchMovies(
            @RequestParam String keyword
    ) {

        return movieService.searchMovies(keyword);
    }

    @GetMapping("/filter")
    public List<Movie> filterMovies(
            @RequestParam(required = false) String genre,
            @RequestParam(required = false) String language
    ) {

        return movieService.filterMovies(genre, language);
    }
}