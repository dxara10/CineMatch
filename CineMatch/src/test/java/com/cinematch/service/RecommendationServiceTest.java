package com.cinematch.service;

import com.cinematch.dto.MovieDTO;
import com.cinematch.model.Movie;
import com.cinematch.model.UserRating;
import com.cinematch.repository.MovieRepository;
import com.cinematch.repository.UserRatingRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class RecommendationServiceTest {

    @Mock
    private MovieRepository movieRepository;

    @Mock
    private UserRatingRepository userRatingRepository;

    @InjectMocks
    private RecommendationService recommendationService;

    private List<Movie> testMovies;
    private List<UserRating> testRatings;

    @BeforeEach
    void setUp() {
        testMovies = Arrays.asList(
            new Movie(1L, "Matrix", "Ficção Científica", 1999, 4.7, "url1"),
            new Movie(2L, "Inception", "Ficção Científica", 2010, 4.8, "url2"),
            new Movie(3L, "Godfather", "Drama", 1972, 5.0, "url3"),
            new Movie(4L, "Pulp Fiction", "Drama", 1994, 4.9, "url4"),
            new Movie(5L, "Die Hard", "Ação", 1988, 4.3, "url5"),
            new Movie(6L, "Terminator", "Ação", 1984, 4.2, "url6")
        );

        testRatings = Arrays.asList(
            new UserRating(1L, 5), // Matrix - Ficção Científica
            new UserRating(2L, 4), // Inception - Ficção Científica  
            new UserRating(3L, 5), // Godfather - Drama
            new UserRating(4L, 3), // Pulp Fiction - Drama
            new UserRating(5L, 2)  // Die Hard - Ação
        );
    }

    @Test
    void shouldThrowExceptionWhenLessThan5Ratings() {
        when(userRatingRepository.countRatings()).thenReturn(3L);

        IllegalStateException exception = assertThrows(IllegalStateException.class, 
            () -> recommendationService.getRecommendations());
        
        assertEquals("Você precisa avaliar pelo menos 5 filmes para receber recomendações", 
            exception.getMessage());
    }

    @Test
    void shouldCalculateGenreScoresCorrectly() {
        when(userRatingRepository.countRatings()).thenReturn(5L);
        when(userRatingRepository.findAll()).thenReturn(testRatings);
        when(movieRepository.findAll()).thenReturn(testMovies);

        List<MovieDTO> recommendations = recommendationService.getRecommendations();

        assertNotNull(recommendations);
        assertTrue(recommendations.size() <= 5);
        
        // Verifica se o filme não avaliado (Terminator) está nas recomendações
        boolean hasTerminator = recommendations.stream()
            .anyMatch(movie -> movie.getNome().equals("Terminator"));
        assertTrue(hasTerminator);
    }

    @Test
    void shouldLimitGenreToMaximum3Movies() {
        // Criar cenário com muitos filmes do mesmo gênero
        List<Movie> manySciFiMovies = Arrays.asList(
            new Movie(7L, "Blade Runner", "Ficção Científica", 1982, 4.5, "url7"),
            new Movie(8L, "Alien", "Ficção Científica", 1979, 4.6, "url8"),
            new Movie(9L, "Star Wars", "Ficção Científica", 1977, 4.8, "url9"),
            new Movie(10L, "Interstellar", "Ficção Científica", 2014, 4.6, "url10"),
            new Movie(11L, "Avatar", "Ficção Científica", 2009, 4.4, "url11")
        );

        when(userRatingRepository.countRatings()).thenReturn(5L);
        when(userRatingRepository.findAll()).thenReturn(testRatings);
        when(movieRepository.findAll()).thenReturn(manySciFiMovies);

        List<MovieDTO> recommendations = recommendationService.getRecommendations();

        // Contar quantos filmes de Ficção Científica estão nas primeiras 4 posições
        long sciFiCount = recommendations.stream()
            .limit(4)
            .filter(movie -> movie.getGenero().equals("Ficção Científica"))
            .count();

        assertTrue(sciFiCount <= 3, "Não deve haver mais de 3 filmes do mesmo gênero nas primeiras 4 posições");
    }

    @Test
    void shouldReturnBestRatedWhenAllMoviesRated() {
        // Simular cenário onde todos os filmes foram avaliados
        List<UserRating> allRated = Arrays.asList(
            new UserRating(1L, 5),
            new UserRating(2L, 4),
            new UserRating(3L, 5),
            new UserRating(4L, 3),
            new UserRating(5L, 2),
            new UserRating(6L, 4)
        );

        when(userRatingRepository.countRatings()).thenReturn(6L);
        when(userRatingRepository.findAll()).thenReturn(allRated);
        when(movieRepository.findAll()).thenReturn(testMovies);

        List<MovieDTO> recommendations = recommendationService.getRecommendations();

        assertNotNull(recommendations);
        assertEquals(5, recommendations.size());
        
        // Deve retornar os melhores filmes ordenados por nota
        assertEquals("Godfather", recommendations.get(0).getNome());
    }

    @Test
    void shouldHandleEmptyUnratedMovies() {
        when(userRatingRepository.countRatings()).thenReturn(5L);
        when(userRatingRepository.findAll()).thenReturn(testRatings);
        when(movieRepository.findAll()).thenReturn(testMovies.subList(0, 5)); // Apenas filmes avaliados

        List<MovieDTO> recommendations = recommendationService.getRecommendations();

        assertNotNull(recommendations);
        assertTrue(recommendations.size() <= 5);
    }
}