package com.cinematch.dto;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "Dados de um filme")
public class MovieDTO {
    @Schema(description = "ID único do filme", example = "1")
    private Long id;
    
    @Schema(description = "Nome do filme", example = "A Origem")
    private String nome;
    
    @Schema(description = "Gênero do filme", example = "Ficção Científica")
    private String genero;
    
    @Schema(description = "Ano de lançamento", example = "2010")
    private Integer ano;
    
    @Schema(description = "Nota global do filme (0-5)", example = "4.8")
    private Double nota;
    
    @Schema(description = "URL do poster do filme", example = "https://image.tmdb.org/t/p/w300/9gk7adHYeDvHkCSEqAvQNLV5Uge.jpg")
    private String posterUrl;
    
    @Schema(description = "Avaliação do usuário (1-5), null se não avaliado", example = "5")
    private Integer userRating;
    
    public MovieDTO() {}
    
    public MovieDTO(Long id, String nome, String genero, Integer ano, Double nota, String posterUrl) {
        this.id = id;
        this.nome = nome;
        this.genero = genero;
        this.ano = ano;
        this.nota = nota;
        this.posterUrl = posterUrl;
    }
    
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    
    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }
    
    public String getGenero() { return genero; }
    public void setGenero(String genero) { this.genero = genero; }
    
    public Integer getAno() { return ano; }
    public void setAno(Integer ano) { this.ano = ano; }
    
    public Double getNota() { return nota; }
    public void setNota(Double nota) { this.nota = nota; }
    
    public String getPosterUrl() { return posterUrl; }
    public void setPosterUrl(String posterUrl) { this.posterUrl = posterUrl; }
    
    public Integer getUserRating() { return userRating; }
    public void setUserRating(Integer userRating) { this.userRating = userRating; }
}