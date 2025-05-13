package com.example.ior_spring.repository;

import com.example.ior_spring.entity.Reader;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ReaderRepository extends JpaRepository<Reader, Long> {
    List<Reader> findByLastNameContainingIgnoreCase(String lastName);
}
