package com.example.ior_spring.controllers;

import com.example.ior_spring.ViewInterface.AuthorView;
import com.example.ior_spring.entity.Author;
import com.example.ior_spring.service.AuthorService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/authors")
public class AuthorController {

    private final AuthorService authorService;

    public AuthorController(AuthorService authorService) {
        this.authorService = authorService;
    }

//    @GetMapping
//    public String listAuthors(Model model) {
//        model.addAttribute("authors", authorService.findAll());
//        model.addAttribute("author", new Author());
//        return "authors";
//    }

    @PostMapping
    public String saveAuthor(@ModelAttribute @Valid Author author, BindingResult result, Model model) {
        if (result.hasErrors()) {
            model.addAttribute("authors", authorService.findAll());
            return "authors";
        }

        authorService.save(author);
        return "redirect:/authors";
    }

    @GetMapping("/delete/{id}")
    public String deleteAuthor(@PathVariable Long id) {
        authorService.delete(id);
        return "redirect:/authors";
    }

    @GetMapping("/edit/{id}")
    public String editAuthor(@PathVariable Long id,
                             @RequestParam(defaultValue = "0") int page,
                             @RequestParam(defaultValue = "5") int size,
                             @RequestParam(defaultValue = "lastName") String sort,
                             @RequestParam(defaultValue = "asc") String dir,
                             Model model) {

        Sort.Direction direction = dir.equalsIgnoreCase("asc") ? Sort.Direction.ASC : Sort.Direction.DESC;
        Pageable pageable = PageRequest.of(page, size, Sort.by(direction, sort));
        Page<AuthorView> authorsPage = authorService.findAllProjected(pageable);

        model.addAttribute("author", authorService.findById(id));
        model.addAttribute("authorsPage", authorsPage);
        model.addAttribute("currentPage", page);
        model.addAttribute("totalPages", authorsPage.getTotalPages());
        model.addAttribute("sort", sort);
        model.addAttribute("dir", dir);

        return "authors";
    }


    @GetMapping
    public String listAuthors(@RequestParam(defaultValue = "0") int page,
                              @RequestParam(defaultValue = "5") int size,
                              @RequestParam(defaultValue = "lastName") String sort,
                              @RequestParam(defaultValue = "asc") String dir,
                              Model model) {

        Sort.Direction direction = dir.equalsIgnoreCase("asc") ? Sort.Direction.ASC : Sort.Direction.DESC;
        Pageable pageable = PageRequest.of(page, size, Sort.by(direction, sort));
        Page<AuthorView> authorsPage = authorService.findAllProjected(pageable);

        model.addAttribute("authorsPage", authorsPage);
        model.addAttribute("currentPage", page);
        model.addAttribute("totalPages", authorsPage.getTotalPages());
        model.addAttribute("sort", sort);
        model.addAttribute("dir", dir);
        model.addAttribute("author", new Author());

        return "authors";
    }
}
