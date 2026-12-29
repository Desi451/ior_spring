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
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

@Controller
@RequestMapping("/authors")
public class AuthorController {

    private static final List<String> SORT_FIELDS = List.of("id", "firstName", "lastName");
    private static final String DEFAULT_SORT = "lastName";
    private static final int DEFAULT_PAGE_SIZE = 5;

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
            addListAttributes(model, 0, DEFAULT_PAGE_SIZE, DEFAULT_SORT, "asc");
            return "authors";
        }

        authorService.save(author);
        return "redirect:/authors";
    }

    @GetMapping("/delete/{id}")
    public String deleteAuthor(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        if (!authorService.delete(id)) {
            redirectAttributes.addFlashAttribute("error", "Nie można usunąć autora, który ma przypisane książki.");
        }
        return "redirect:/authors";
    }

    @GetMapping("/edit/{id}")
    public String editAuthor(@PathVariable Long id,
                             @RequestParam(defaultValue = "0") int page,
                             @RequestParam(defaultValue = "5") int size,
                             @RequestParam(defaultValue = "lastName") String sort,
                             @RequestParam(defaultValue = "asc") String dir,
                             Model model) {

        Author author = authorService.findById(id);
        if (author == null) {
            return "redirect:/authors";
        }

        model.addAttribute("author", author);
        addListAttributes(model, page, size, sort, dir);

        return "authors";
    }


    @GetMapping
    public String listAuthors(@RequestParam(defaultValue = "0") int page,
                              @RequestParam(defaultValue = "5") int size,
                              @RequestParam(defaultValue = "lastName") String sort,
                              @RequestParam(defaultValue = "asc") String dir,
                              Model model) {

        addListAttributes(model, page, size, sort, dir);
        model.addAttribute("author", new Author());

        return "authors";
    }

    private void addListAttributes(Model model, int page, int size, String sort, String dir) {
        int safePage = Math.max(page, 0);
        int safeSize = size > 0 ? size : DEFAULT_PAGE_SIZE;
        String safeSort = SORT_FIELDS.contains(sort) ? sort : DEFAULT_SORT;
        String safeDir = dir.equalsIgnoreCase("desc") ? "desc" : "asc";

        Pageable pageable = PageRequest.of(safePage, safeSize, Sort.by(Sort.Direction.fromString(safeDir), safeSort));
        Page<AuthorView> authorsPage = authorService.findAllProjected(pageable);

        model.addAttribute("authorsPage", authorsPage);
        model.addAttribute("currentPage", safePage);
        model.addAttribute("totalPages", authorsPage.getTotalPages());
        model.addAttribute("sort", safeSort);
        model.addAttribute("dir", safeDir);
    }
}
