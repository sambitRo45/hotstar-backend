package com.hotstar.backend.dto;

import lombok.Data;

import java.time.LocalDate;

@Data
public class MovieDto {

    private String title;
    private String description;
    private String genre;
    private String language;
    private LocalDate releaseDate;
    private Integer duration;
    private Double rating;
    private String posterUrl;
    private String bannerUrl;
    private String trailerUrl;
}