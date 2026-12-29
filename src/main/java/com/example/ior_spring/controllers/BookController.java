package com.example.ior_spring.controllers;

import com.example.ior_spring.entity.Author;
import com.example.ior_spring.entity.Book;
import com.example.ior_spring.service.AuthorService;
import com.example.ior_spring.service.BookService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.time.Year;

@Controller
@RequestMapping("/books")
public class BookController {

    private final BookService bookService;
    private final AuthorService authorService;

    public BookController(BookService bookService, AuthorService authorService) {
        this.bookService = bookService;
        this.authorService = authorService;
    }

    @GetMapping
    public String listBooks(Model model) {
        model.addAttribute("books", bookService.findAll());
        model.addAttribute("authors", authorService.findAll());
        model.addAttribute("book", new Book()); // pusty formularz
        return "books";
    }

    @PostMapping
    public String saveBook(@ModelAttribute @Valid Book book, BindingResult result, Model model) {
        if (book.getYear() != null && book.getYear() > Year.now().getValue()) {
            result.rejectValue("year", "year.future", "Rok nie może być z przyszłości");
        }

        if (result.hasErrors()) {
            model.addAttribute("books", bookService.findAll());
            model.addAttribute("authors", authorService.findAll());
            return "books";
        }

        Author author = authorService.findById(book.getAuthor().getId());

        if (book.getId() != null) {
            // Edycja istniejącej książki
            Book existingBook = bookService.findById(book.getId());
            if (existingBook != null) {
                existingBook.setTitle(book.getTitle());
                existingBook.setYear(book.getYear());
                existingBook.setAuthor(author); // ⬅️ dodaj to
                bookService.save(existingBook);
            }
        } else {
            // Dodawanie nowej książki
            book.setAuthor(author); // ⬅️ dodaj to
            bookService.save(book);
        }

        return "redirect:/books";
    }


    @GetMapping("/delete/{id}")
    public String deleteBook(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        if (!bookService.delete(id)) {
            redirectAttributes.addFlashAttribute("error", "Nie można usunąć książki, która ma oceny.");
        }
        return "redirect:/books";
    }

    @GetMapping("/edit/{id}")
    public String editBook(@PathVariable Long id, Model model) {
        Book book = bookService.findById(id);
        if (book == null) {
            return "redirect:/books";
        }

        model.addAttribute("authors", authorService.findAll());
        model.addAttribute("book", book);
        model.addAttribute("books", bookService.findAll());
        return "books";
    }
}
