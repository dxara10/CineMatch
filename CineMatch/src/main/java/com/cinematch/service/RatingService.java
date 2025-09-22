package com.cinematch.service;

import com.cinematch.model.UserRating;
import com.cinematch.repository.UserRatingRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class RatingService {
    
    @Autowired
    private UserRatingRepository userRatingRepository;
    
    @Transactional
    public void rateMovie(Long movieId, Integer rating) {
        UserRating existingRating = userRatingRepository.findByMovieId(movieId).orElse(null);
        
        if (existingRating != null) {
            existingRating.setRating(rating);
            userRatingRepository.save(existingRating);
        } else {
            UserRating newRating = new UserRating(movieId, rating);
            userRatingRepository.save(newRating);
        }
    }
    
    public long getRatingsCount() {
        return userRatingRepository.countRatings();
    }
    
    @Transactional
    public void clearAllRatings() {
        userRatingRepository.deleteAll();
    }
}