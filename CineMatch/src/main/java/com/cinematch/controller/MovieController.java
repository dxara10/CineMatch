package com.cinematch.controller;

import com.cinematch.dto.MovieDTO;
import com.cinematch.service.MovieService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/movies")
@CrossOrigin(origins = "*")
@Tag(name = "Movies", description = "Operações relacionadas ao catálogo de filmes")
public class MovieController {
    
    @Autowired
    private MovieService movieService;
    
    @GetMapping
    @Operation(
        summary = "Listar todos os filmes", 
        description = "Retorna o catálogo completo de filmes",
        responses = {
            @io.swagger.v3.oas.annotations.responses.ApiResponse(
                responseCode = "200",
                description = "Lista de filmes",
                content = @io.swagger.v3.oas.annotations.media.Content(
                    mediaType = "application/json",
                    schema = @io.swagger.v3.oas.annotations.media.Schema(
                        type = "array",
                        implementation = MovieDTO.class
                    )
                )
            )
        }
    )
    public ResponseEntity<List<MovieDTO>> getAllMovies() {
        List<MovieDTO> movies = movieService.getAllMovies();
        return ResponseEntity.ok(movies);
    }
    
    @GetMapping("/search")
    @Operation(summary = "Buscar filmes", description = "Busca filmes por nome, gênero e/ou ano")
    public ResponseEntity<List<MovieDTO>> searchMovies(
            @RequestParam(required = false) String nome,
            @RequestParam(required = false) String genero,
            @RequestParam(required = false) Integer ano) {
        
        List<MovieDTO> movies = movieService.getMoviesByFilters(nome, genero, ano);
        return ResponseEntity.ok(movies);
    }
    
    @GetMapping("/genres")
    @Operation(summary = "Listar gêneros", description = "Retorna todos os gêneros disponíveis")
    public ResponseEntity<List<String>> getAllGenres() {
        List<String> genres = movieService.getAllGenres();
        return ResponseEntity.ok(genres);
    }
    
    @GetMapping("/years")
    @Operation(summary = "Listar anos", description = "Retorna todos os anos disponíveis")
    public ResponseEntity<List<Integer>> getAllYears() {
        List<Integer> years = movieService.getAllYears();
        return ResponseEntity.ok(years);
    }
}