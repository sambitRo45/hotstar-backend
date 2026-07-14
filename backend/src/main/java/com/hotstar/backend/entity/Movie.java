package com.hotstar.backend.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Movie {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;

    @Column(length = 2000)
    private String description;

    private String genre;

    private String language;

    private LocalDate releaseDate;

    private Integer duration;

    private Double rating;

    private String posterUrl;

    private String bannerUrl;

    private String trailerUrl;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;
}