package com.example.ior_spring.service;

import com.example.ior_spring.entity.Book;
import com.example.ior_spring.repository.BookRepository;
import com.example.ior_spring.repository.RatingRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BookService {
    private final BookRepository bookRepository;
    private final RatingRepository ratingRepository;

    public BookService(BookRepository bookRepository, RatingRepository ratingRepository) {
        this.bookRepository = bookRepository;
        this.ratingRepository = ratingRepository;
    }

    public List<Book> findAll() {
        return bookRepository.findAll();
    }

    public Book findById(Long id) {
        return bookRepository.findById(id).orElse(null);
    }

    public void save(Book book) {
        bookRepository.save(book);
    }

    public boolean delete(Long id) {
        if (ratingRepository.existsByBookId(id)) {
            return false;
        }
        bookRepository.deleteById(id);
        return true;
    }
}