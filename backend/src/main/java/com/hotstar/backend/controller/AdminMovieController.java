package com.hotstar.backend.controller;

import com.hotstar.backend.dto.MovieDto;
import com.hotstar.backend.entity.Movie;
import com.hotstar.backend.service.MovieService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/admin/movies")
@CrossOrigin(origins = "http://localhost:3000")
@RequiredArgsConstructor
public class AdminMovieController {

    private final MovieService movieService;

    @PostMapping
    public Movie addMovie(
            @RequestBody MovieDto dto
    ) {

        return movieService.addMovie(dto);
    }

    @PutMapping("/{id}")
    public Movie updateMovie(
            @PathVariable Long id,
            @RequestBody MovieDto dto
    ) {

        return movieService.updateMovie(id, dto);
    }

    @DeleteMapping("/{id}")
    public String deleteMovie(
            @PathVariable Long id
    ) {

        movieService.deleteMovie(id);

        return "Movie Deleted Successfully";
    }
}