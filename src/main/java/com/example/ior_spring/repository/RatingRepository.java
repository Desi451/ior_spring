package com.example.ior_spring.repository;

import com.example.ior_spring.entity.Rating;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface RatingRepository extends JpaRepository<Rating, Long> {

    List<Rating> findByBookId(Long bookId);

    List<Rating> findByReaderId(Long readerId);

    boolean existsByBookId(Long bookId);

    boolean existsByReaderId(Long readerId);
}
