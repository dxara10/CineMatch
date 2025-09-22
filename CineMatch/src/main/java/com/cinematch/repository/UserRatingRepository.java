package com.cinematch.repository;

import com.cinematch.model.UserRating;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface UserRatingRepository extends JpaRepository<UserRating, Long> {
    
    Optional<UserRating> findByMovieId(Long movieId);
    
    @Query("SELECT COUNT(ur) FROM UserRating ur")
    long countRatings();
    
    @Query("SELECT ur.movieId FROM UserRating ur")
    List<Long> findAllRatedMovieIds();
    
    void deleteByMovieId(Long movieId);
}