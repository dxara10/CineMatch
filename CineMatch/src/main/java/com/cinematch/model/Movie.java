package com.cinematch.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;

@Entity
@Table(name = "movies")
public class Movie {
    @Id
    private Long id;
    
    @NotBlank
    @Column(nullable = false)
    private String nome;
    
    @NotBlank
    @Column(nullable = false)
    private String genero;
    
    @NotNull
    @Min(1900)
    @Max(2030)
    private Integer ano;
    
    @NotNull
    @DecimalMin("0.0")
    @DecimalMax("5.0")
    private Double nota;
    
    @Column(name = "poster_url")
    private String posterUrl;
    
    public Movie() {}
    
    public Movie(Long id, String nome, String genero, Integer ano, Double nota, String posterUrl) {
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
}