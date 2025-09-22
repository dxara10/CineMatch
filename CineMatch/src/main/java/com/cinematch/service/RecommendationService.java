package com.cinematch.service;

import com.cinematch.dto.MovieDTO;
import com.cinematch.model.Movie;
import com.cinematch.model.UserRating;
import com.cinematch.repository.MovieRepository;
import com.cinematch.repository.UserRatingRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.stream.Collectors;

@Service
public class RecommendationService {
    
    @Autowired
    private MovieRepository movieRepository;
    
    @Autowired
    private UserRatingRepository userRatingRepository;
    
    public List<MovieDTO> getRecommendations() {
        long ratingsCount = userRatingRepository.countRatings();
        if (ratingsCount < 5) {
            throw new IllegalStateException("Você precisa avaliar pelo menos 5 filmes para receber recomendações");
        }
        
        List<UserRating> userRatings = userRatingRepository.findAll();
        List<Long> ratedMovieIds = userRatings.stream()
                .map(UserRating::getMovieId)
                .collect(Collectors.toList());
        
        List<Movie> allMovies = movieRepository.findAll();
        List<Movie> unratedMovies = allMovies.stream()
                .filter(movie -> !ratedMovieIds.contains(movie.getId()))
                .collect(Collectors.toList());
        
        if (unratedMovies.isEmpty()) {
            return getBestRatedMoviesRecommendation(userRatings, allMovies);
        }
        
        Map<String, Double> genreScores = calculateGenreScores(userRatings, allMovies);
        List<MovieWithScore> moviesWithScores = calculateMovieScores(unratedMovies, genreScores);
        
        return selectTop5Movies(moviesWithScores);
    }
    
    private Map<String, Double> calculateGenreScores(List<UserRating> userRatings, List<Movie> allMovies) {
        Map<Long, Movie> movieMap = allMovies.stream()
                .collect(Collectors.toMap(Movie::getId, movie -> movie));
        
        Map<String, List<Integer>> genreRatings = new HashMap<>();
        
        for (UserRating rating : userRatings) {
            Movie movie = movieMap.get(rating.getMovieId());
            if (movie != null) {
                genreRatings.computeIfAbsent(movie.getGenero(), k -> new ArrayList<>())
                           .add(rating.getRating());
            }
        }
        
        Map<String, Double> genreScores = new HashMap<>();
        for (Map.Entry<String, List<Integer>> entry : genreRatings.entrySet()) {
            double average = entry.getValue().stream()
                    .mapToInt(Integer::intValue)
                    .average()
                    .orElse(0.0);
            genreScores.put(entry.getKey(), average);
        }
        
        return genreScores;
    }
    
    private List<MovieWithScore> calculateMovieScores(List<Movie> movies, Map<String, Double> genreScores) {
        return movies.stream()
                .map(movie -> {
                    double genreScore = genreScores.getOrDefault(movie.getGenero(), 2.5);
                    double finalScore = (genreScore * 0.7) + (movie.getNota() * 0.3);
                    return new MovieWithScore(movie, finalScore);
                })
                .sorted((a, b) -> {
                    int scoreComparison = Double.compare(b.score, a.score);
                    if (scoreComparison != 0) return scoreComparison;
                    
                    int globalRatingComparison = Double.compare(b.movie.getNota(), a.movie.getNota());
                    if (globalRatingComparison != 0) return globalRatingComparison;
                    
                    return Long.compare(a.movie.getId(), b.movie.getId());
                })
                .collect(Collectors.toList());
    }
    
    private List<MovieDTO> selectTop5Movies(List<MovieWithScore> sortedMovies) {
        List<MovieDTO> recommendations = new ArrayList<>();
        Map<String, Integer> genreCount = new HashMap<>();
        
        // Primeira passada: adicionar filmes respeitando o limite de gênero
        for (MovieWithScore movieWithScore : sortedMovies) {
            if (recommendations.size() >= 5) break;
            
            String genre = movieWithScore.movie.getGenero();
            int currentCount = genreCount.getOrDefault(genre, 0);
            
            // Nas primeiras 4 posições, limitar a 3 filmes do mesmo gênero
            if (recommendations.size() < 4) {
                if (currentCount < 3) {
                    recommendations.add(convertToDTO(movieWithScore.movie));
                    genreCount.put(genre, currentCount + 1);
                }
            } else {
                // Na 5ª posição, pode adicionar qualquer filme
                recommendations.add(convertToDTO(movieWithScore.movie));
                break;
            }
        }
        
        // Se não conseguiu 5 filmes, completar com os restantes
        if (recommendations.size() < 5) {
            for (MovieWithScore movieWithScore : sortedMovies) {
                if (recommendations.size() >= 5) break;
                
                MovieDTO dto = convertToDTO(movieWithScore.movie);
                if (!recommendations.stream().anyMatch(r -> r.getId().equals(dto.getId()))) {
                    recommendations.add(dto);
                }
            }
        }
        
        return recommendations;
    }
    
    private List<MovieDTO> getBestRatedMoviesRecommendation(List<UserRating> userRatings, List<Movie> allMovies) {
        return allMovies.stream()
                .sorted((a, b) -> {
                    int noteComparison = Double.compare(b.getNota(), a.getNota());
                    return noteComparison != 0 ? noteComparison : Long.compare(a.getId(), b.getId());
                })
                .limit(5)
                .map(this::convertToDTO)
                .collect(Collectors.toList());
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
    
    private static class MovieWithScore {
        final Movie movie;
        final double score;
        
        MovieWithScore(Movie movie, double score) {
            this.movie = movie;
            this.score = score;
        }
    }
}