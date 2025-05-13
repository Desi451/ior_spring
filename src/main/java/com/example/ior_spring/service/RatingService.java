package com.example.ior_spring.service;

import com.example.ior_spring.entity.Rating;
import com.example.ior_spring.repository.RatingRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RatingService {

    private final RatingRepository ratingRepository;

    public RatingService(RatingRepository ratingRepository) {
        this.ratingRepository = ratingRepository;
    }

    public List<Rating> findAll() {
        return ratingRepository.findAll();
    }

    public Rating findById(Long id) {
        return ratingRepository.findById(id).orElse(null);
    }

    public void save(Rating rating) {
        ratingRepository.save(rating);
    }

    public void delete(Long id) {
        ratingRepository.deleteById(id);
    }

    public List<Rating> findByBookId(Long bookId) {
        return ratingRepository.findByBookId(bookId);
    }

    public List<Rating> findByReaderId(Long readerId) {
        return ratingRepository.findByReaderId(readerId);
    }
}

