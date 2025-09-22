package com.cinematch.controller;

import com.cinematch.dto.MovieDTO;
import com.cinematch.service.RecommendationService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/recommendations")
@CrossOrigin(origins = "*")
@Tag(name = "Recommendations", description = "Operações relacionadas às recomendações de filmes")
public class RecommendationController {
    
    @Autowired
    private RecommendationService recommendationService;
    
    @GetMapping
    @Operation(
        summary = "Obter recomendações", 
        description = "Retorna 5 filmes recomendados baseados nas avaliações do usuário",
        responses = {
            @io.swagger.v3.oas.annotations.responses.ApiResponse(
                responseCode = "200",
                description = "Lista de filmes recomendados",
                content = @io.swagger.v3.oas.annotations.media.Content(
                    mediaType = "application/json",
                    schema = @io.swagger.v3.oas.annotations.media.Schema(
                        type = "array",
                        implementation = MovieDTO.class
                    )
                )
            ),
            @io.swagger.v3.oas.annotations.responses.ApiResponse(
                responseCode = "400",
                description = "Usuário precisa avaliar pelo menos 5 filmes",
                content = @io.swagger.v3.oas.annotations.media.Content(
                    mediaType = "text/plain",
                    examples = @io.swagger.v3.oas.annotations.media.ExampleObject(
                        value = "Você precisa avaliar pelo menos 5 filmes para receber recomendações"
                    )
                )
            )
        }
    )
    public ResponseEntity<?> getRecommendations() {
        try {
            List<MovieDTO> recommendations = recommendationService.getRecommendations();
            return ResponseEntity.ok(recommendations);
        } catch (IllegalStateException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
}