package com.cinematch.service;

import com.cinematch.dto.MovieDTO;
import com.cinematch.model.Movie;
import com.cinematch.model.UserRating;
import com.cinematch.repository.MovieRepository;
import com.cinematch.repository.UserRatingRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class MovieService {
    
    @Autowired
    private MovieRepository movieRepository;
    
    @Autowired
    private UserRatingRepository userRatingRepository;
    
    public List<MovieDTO> getAllMovies() {
        List<Movie> movies = movieRepository.findAll();
        Map<Long, Integer> userRatings = getUserRatingsMap();
        
        return movies.stream()
                .map(movie -> {
                    MovieDTO dto = convertToDTO(movie);
                    dto.setUserRating(userRatings.get(movie.getId()));
                    return dto;
                })
                .collect(Collectors.toList());
    }
    
    public List<MovieDTO> getMoviesByFilters(String nome, String genero, Integer ano) {
        List<Movie> movies = movieRepository.findByFilters(nome, genero, ano);
        Map<Long, Integer> userRatings = getUserRatingsMap();
        
        return movies.stream()
                .map(movie -> {
                    MovieDTO dto = convertToDTO(movie);
                    dto.setUserRating(userRatings.get(movie.getId()));
                    return dto;
                })
                .collect(Collectors.toList());
    }
    
    public List<String> getAllGenres() {
        return movieRepository.findAllGenres();
    }
    
    public List<Integer> getAllYears() {
        return movieRepository.findAllYears();
    }
    
    private Map<Long, Integer> getUserRatingsMap() {
        return userRatingRepository.findAll().stream()
                .collect(Collectors.toMap(
                    UserRating::getMovieId,
                    UserRating::getRating
                ));
    }
    
    private MovieDTO convertToDTO(Movie movie) {
        return new MovieDTO(
            movie.getId(),
            movie.getNome(),
            movie.getGenero(),
            movie.getAno(),
            movie.getNota(),
            movie.getPosterUrl()
        );
    }
}