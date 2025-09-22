package com.cinematch.controller;

import com.cinematch.dto.RatingRequest;
import com.cinematch.service.RatingService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/ratings")
@CrossOrigin(origins = "*")
@Tag(name = "Ratings", description = "Operações relacionadas às avaliações de filmes")
public class RatingController {
    
    @Autowired
    private RatingService ratingService;
    
    @PostMapping
    @Operation(
        summary = "Avaliar filme", 
        description = "Avalia um filme de 1 a 5 estrelas",
        requestBody = @io.swagger.v3.oas.annotations.parameters.RequestBody(
            description = "Dados da avaliação",
            required = true,
            content = @io.swagger.v3.oas.annotations.media.Content(
                mediaType = "application/json",
                schema = @io.swagger.v3.oas.annotations.media.Schema(implementation = RatingRequest.class),
                examples = @io.swagger.v3.oas.annotations.media.ExampleObject(
                    value = "{\"movieId\": 1, \"rating\": 5}"
                )
            )
        ),
        responses = {
            @io.swagger.v3.oas.annotations.responses.ApiResponse(
                responseCode = "200",
                description = "Avaliação registrada com sucesso",
                content = @io.swagger.v3.oas.annotations.media.Content(
                    mediaType = "text/plain",
                    examples = @io.swagger.v3.oas.annotations.media.ExampleObject(
                        value = "Avaliação registrada com sucesso"
                    )
                )
            ),
            @io.swagger.v3.oas.annotations.responses.ApiResponse(
                responseCode = "400",
                description = "Dados inválidos"
            )
        }
    )
    public ResponseEntity<String> rateMovie(@Valid @RequestBody RatingRequest request) {
        ratingService.rateMovie(request.getMovieId(), request.getRating());
        return ResponseEntity.ok("Avaliação registrada com sucesso");
    }
    
    @GetMapping("/count")
    @Operation(summary = "Contar avaliações", description = "Retorna o número total de avaliações do usuário")
    public ResponseEntity<Long> getRatingsCount() {
        long count = ratingService.getRatingsCount();
        return ResponseEntity.ok(count);
    }
    
    @DeleteMapping
    @Operation(summary = "Limpar avaliações", description = "Remove todas as avaliações do usuário")
    public ResponseEntity<String> clearRatings() {
        ratingService.clearAllRatings();
        return ResponseEntity.ok("Todas as avaliações foram removidas");
    }
}