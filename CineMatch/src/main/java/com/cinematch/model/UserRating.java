package com.cinematch.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;

@Entity
@Table(name = "user_ratings")
public class UserRating {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @NotNull
    @Column(name = "movie_id", nullable = false)
    private Long movieId;
    
    @NotNull
    @Min(1)
    @Max(5)
    private Integer rating;
    
    public UserRating() {}
    
    public UserRating(Long movieId, Integer rating) {
        this.movieId = movieId;
        this.rating = rating;
    }
    
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    
    public Long getMovieId() { return movieId; }
    public void setMovieId(Long movieId) { this.movieId = movieId; }
    
    public Integer getRating() { return rating; }
    public void setRating(Integer rating) { this.rating = rating; }
}