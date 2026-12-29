package com.example.ior_spring.controllers;

import com.example.ior_spring.entity.Reader;
import com.example.ior_spring.service.ReaderService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/readers")
public class ReaderController {

    private final ReaderService readerService;

    public ReaderController(ReaderService readerService) {
        this.readerService = readerService;
    }

    @GetMapping
    public String listReaders(Model model) {
        model.addAttribute("readers", readerService.findAll());
        model.addAttribute("reader", new Reader());
        return "readers";
    }

    @PostMapping
    public String saveReader(@ModelAttribute @Valid Reader reader, BindingResult result, Model model) {
        if (result.hasErrors()) {
            model.addAttribute("readers", readerService.findAll());
            return "readers";
        }

        readerService.save(reader);
        return "redirect:/readers";
    }

    @GetMapping("/delete/{id}")
    public String deleteReader(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        if (!readerService.delete(id)) {
            redirectAttributes.addFlashAttribute("error", "Nie można usunąć czytelnika, który wystawił oceny.");
        }
        return "redirect:/readers";
    }

    @GetMapping("/edit/{id}")
    public String editReader(@PathVariable Long id, Model model) {
        Reader reader = readerService.findById(id);
        if (reader == null) {
            return "redirect:/readers";
        }

        model.addAttribute("reader", reader);
        model.addAttribute("readers", readerService.findAll());
        return "readers";
    }
}

