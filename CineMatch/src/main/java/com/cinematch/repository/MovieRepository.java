package com.cinematch.repository;

import com.cinematch.model.Movie;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface MovieRepository extends JpaRepository<Movie, Long> {
    
    List<Movie> findByGeneroContainingIgnoreCase(String genero);
    
    List<Movie> findByNomeContainingIgnoreCase(String nome);
    
    List<Movie> findByAno(Integer ano);
    
    @Query("SELECT m FROM Movie m WHERE " +
           "(:nome IS NULL OR LOWER(m.nome) LIKE LOWER(CONCAT('%', :nome, '%'))) AND " +
           "(:genero IS NULL OR LOWER(m.genero) LIKE LOWER(CONCAT('%', :genero, '%'))) AND " +
           "(:ano IS NULL OR m.ano = :ano)")
    List<Movie> findByFilters(@Param("nome") String nome, 
                             @Param("genero") String genero, 
                             @Param("ano") Integer ano);
    
    @Query("SELECT DISTINCT m.genero FROM Movie m ORDER BY m.genero")
    List<String> findAllGenres();
    
    @Query("SELECT DISTINCT m.ano FROM Movie m ORDER BY m.ano DESC")
    List<Integer> findAllYears();
}