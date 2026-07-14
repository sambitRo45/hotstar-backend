package com.hotstar.backend.service;

import com.hotstar.backend.dto.MovieDto;
import com.hotstar.backend.entity.Movie;

import java.util.List;

public interface MovieService {

    Movie addMovie(MovieDto dto);

    Movie updateMovie(Long id, MovieDto dto);

    void deleteMovie(Long id);

    List<Movie> getAllMovies();

    Movie getMovieById(Long id);

    List<Movie> searchMovies(String keyword);

    List<Movie> filterMovies(String genre, String language);
}