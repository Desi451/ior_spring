package com.example.ior_spring.controllers;

import com.example.ior_spring.entity.Book;
import com.example.ior_spring.service.BookService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/books")
public class BookController {

    private final BookService bookService;

    public BookController(BookService bookService) {
        this.bookService = bookService;
    }

    @GetMapping
    public String listBooks(Model model) {
        model.addAttribute("books", bookService.findAll());
        model.addAttribute("book", new Book()); // pusty formularz
        return "books";
    }

    @PostMapping
    public String saveBook(@ModelAttribute @Valid Book book, BindingResult result, Model model) {
        if (result.hasErrors()) {
            model.addAttribute("books", bookService.findAll());
            return "books";
        }

        if (book.getIdb() != null) {
            // Edycja istniejącej książki
            Book existingBook = bookService.findById(book.getIdb());
            if (existingBook != null) {
                existingBook.setTitle(book.getTitle());
                existingBook.setYear(book.getYear());
                bookService.save(existingBook);
            }
        } else {
            // Dodawanie nowej książki
            bookService.save(book);
        }
        return "redirect:/books";
    }

    @GetMapping("/delete/{id}")
    public String deleteBook(@PathVariable Long id) {
        System.out.println(id);
        bookService.delete(id);
        return "redirect:/books";
    }

    @PostMapping("/update")
    public String updateBook(@ModelAttribute @Valid Book book, BindingResult result, Model model) {
        if (result.hasErrors()) {
            model.addAttribute("books", bookService.findAll());
            return "books";
        }

        bookService.save(book);
        return "redirect:/books";
    }

    @GetMapping("/edit/{id}")
    public String editBook(@PathVariable Long id, Model model) {
        Book book = bookService.findById(id);
        System.out.println(book);
        System.out.println("XD");
        System.out.println(book.getTitle());
        model.addAttribute("book", book);
        model.addAttribute("books", bookService.findAll());
        return "books";
    }
}
