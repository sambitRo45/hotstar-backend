package com.hotstar.backend.service.impl;

import com.hotstar.backend.dto.MovieDto;
import com.hotstar.backend.entity.Movie;
import com.hotstar.backend.exception.ResourceNotFoundException;
import com.hotstar.backend.repository.MovieRepository;
import com.hotstar.backend.service.MovieService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class MovieServiceImpl implements MovieService {

    private final MovieRepository movieRepository;

    @Override
    public Movie addMovie(MovieDto dto) {

        Movie movie = Movie.builder()
                .title(dto.getTitle())
                .description(dto.getDescription())
                .genre(dto.getGenre())
                .language(dto.getLanguage())
                .releaseDate(dto.getReleaseDate())
                .duration(dto.getDuration())
                .rating(dto.getRating())
                .posterUrl(dto.getPosterUrl())
                .bannerUrl(dto.getBannerUrl())
                .trailerUrl(dto.getTrailerUrl())
                .createdAt(LocalDateTime.now())
                .updatedAt(LocalDateTime.now())
                .build();

        return movieRepository.save(movie);
    }

    @Override
    public Movie updateMovie(Long id, MovieDto dto) {

        Movie movie = getMovieById(id);

        movie.setTitle(dto.getTitle());
        movie.setDescription(dto.getDescription());
        movie.setGenre(dto.getGenre());
        movie.setLanguage(dto.getLanguage());
        movie.setReleaseDate(dto.getReleaseDate());
        movie.setDuration(dto.getDuration());
        movie.setRating(dto.getRating());
        movie.setPosterUrl(dto.getPosterUrl());
        movie.setBannerUrl(dto.getBannerUrl());
        movie.setTrailerUrl(dto.getTrailerUrl());
        movie.setUpdatedAt(LocalDateTime.now());

        return movieRepository.save(movie);
    }

    @Override
    public void deleteMovie(Long id) {

        Movie movie = getMovieById(id);

        movieRepository.delete(movie);
    }

    @Override
    public List<Movie> getAllMovies() {
        return movieRepository.findAll();
    }

    @Override
    public Movie getMovieById(Long id) {

        return movieRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Movie not found"));
    }

    @Override
    public List<Movie> searchMovies(String keyword) {

        return movieRepository
                .findByTitleContainingIgnoreCase(keyword);
    }

    @Override
    public List<Movie> filterMovies(String genre, String language) {

        if (genre != null) {
            return movieRepository.findByGenreIgnoreCase(genre);
        }

        return movieRepository.findByLanguageIgnoreCase(language);
    }
}