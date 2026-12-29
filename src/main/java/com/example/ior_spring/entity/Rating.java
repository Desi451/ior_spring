package com.example.ior_spring.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
public class Rating {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull(message = "Ocena jest wymagana")
    @Min(value = 1, message = "Ocena musi być w zakresie 1–5")
    @Max(value = 5, message = "Ocena musi być w zakresie 1–5")
    private Integer value;

    private String comment;

    @NotNull(message = "Wybierz książkę")
    @ManyToOne
    @JoinColumn(name = "book_id")
    private Book book;

    @NotNull(message = "Wybierz czytelnika")
    @ManyToOne
    @JoinColumn(name = "reader_id")
    private Reader reader;

    @PrePersist
    @PreUpdate
    public void setDefaultComment() {
        if (this.comment == null || this.comment.trim().isEmpty()) {
            this.comment = "Brak komentarza";
        }
    }
}
