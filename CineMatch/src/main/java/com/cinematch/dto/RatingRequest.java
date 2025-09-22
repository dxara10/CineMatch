package com.cinematch.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

@Schema(description = "Requisição para avaliar um filme")
public class RatingRequest {
    @Schema(description = "ID do filme", example = "1", required = true)
    @NotNull
    private Long movieId;
    
    @Schema(description = "Nota de 1 a 5 estrelas", example = "5", minimum = "1", maximum = "5", required = true)
    @NotNull
    @Min(1)
    @Max(5)
    private Integer rating;
    
    public RatingRequest() {}
    
    public RatingRequest(Long movieId, Integer rating) {
        this.movieId = movieId;
        this.rating = rating;
    }
    
    public Long getMovieId() { return movieId; }
    public void setMovieId(Long movieId) { this.movieId = movieId; }
    
    public Integer getRating() { return rating; }
    public void setRating(Integer rating) { this.rating = rating; }
}