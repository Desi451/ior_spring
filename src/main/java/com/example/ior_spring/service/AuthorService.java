package com.example.ior_spring.service;

import com.example.ior_spring.ViewInterface.AuthorView;
import com.example.ior_spring.entity.Author;
import com.example.ior_spring.repository.AuthorRepository;
import com.example.ior_spring.repository.BookRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AuthorService {

    private final AuthorRepository authorRepository;
    private final BookRepository bookRepository;

    public AuthorService(AuthorRepository authorRepository, BookRepository bookRepository) {
        this.authorRepository = authorRepository;
        this.bookRepository = bookRepository;
    }

    public List<Author> findAll() {
        return authorRepository.findAll();
    }

    public Page<AuthorView> findAllProjected(Pageable pageable) {
        return authorRepository.findAllProjectedBy(pageable);
    }

    public Author findById(Long id) {
        return authorRepository.findById(id).orElse(null);
    }

    public void save(Author author) {
        authorRepository.save(author);
    }

    public boolean delete(Long id) {
        if (bookRepository.existsByAuthorId(id)) {
            return false;
        }
        authorRepository.deleteById(id);
        return true;
    }
}
