package com.example.ior_spring.service;

import com.example.ior_spring.entity.Reader;
import com.example.ior_spring.repository.RatingRepository;
import com.example.ior_spring.repository.ReaderRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ReaderService {

    private final ReaderRepository readerRepository;
    private final RatingRepository ratingRepository;

    public ReaderService(ReaderRepository readerRepository, RatingRepository ratingRepository) {
        this.readerRepository = readerRepository;
        this.ratingRepository = ratingRepository;
    }

    public List<Reader> findAll() {
        return readerRepository.findAll();
    }

    public Reader findById(Long id) {
        return readerRepository.findById(id).orElse(null);
    }

    public void save(Reader reader) {
        readerRepository.save(reader);
    }

    public boolean delete(Long id) {
        if (ratingRepository.existsByReaderId(id)) {
            return false;
        }
        readerRepository.deleteById(id);
        return true;
    }
}

