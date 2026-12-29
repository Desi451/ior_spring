package com.example.ior_spring.controllers;

import com.example.ior_spring.entity.Rating;
import com.example.ior_spring.service.BookService;
import com.example.ior_spring.service.RatingService;
import com.example.ior_spring.service.ReaderService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/ratings")
public class RatingController {

    private final RatingService ratingService;
    private final BookService bookService;
    private final ReaderService readerService;

    public RatingController(RatingService ratingService, BookService bookService, ReaderService readerService) {
        this.ratingService = ratingService;
        this.bookService = bookService;
        this.readerService = readerService;
    }

    @GetMapping
    public String listRatings(Model model) {
        model.addAttribute("ratings", ratingService.findAll());
        model.addAttribute("rating", new Rating());
        model.addAttribute("books", bookService.findAll());
        model.addAttribute("readers", readerService.findAll());
        return "ratings";
    }

    @PostMapping
    public String saveRating(@ModelAttribute @Valid Rating rating, BindingResult result, Model model) {
        if (result.hasErrors()) {
            model.addAttribute("ratings", ratingService.findAll());
            model.addAttribute("books", bookService.findAll());
            model.addAttribute("readers", readerService.findAll());
            return "ratings";
        }

        ratingService.save(rating);
        return "redirect:/ratings";
    }

    @GetMapping("/delete/{id}")
    public String deleteRating(@PathVariable Long id) {
        ratingService.delete(id);
        return "redirect:/ratings";
    }

    @GetMapping("/edit/{id}")
    public String editRating(@PathVariable Long id, Model model) {
        Rating rating = ratingService.findById(id);
        if (rating == null) {
            return "redirect:/ratings";
        }

        model.addAttribute("rating", rating);
        model.addAttribute("ratings", ratingService.findAll());
        model.addAttribute("books", bookService.findAll());
        model.addAttribute("readers", readerService.findAll());

        return "ratings";
    }
}

