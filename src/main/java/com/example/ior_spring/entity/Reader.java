package com.example.ior_spring.entity;

import com.example.ior_spring.ViewInterface.ReaderEntityListener;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@Entity
@EntityListeners(ReaderEntityListener.class)
public class Reader {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Imię jest wymagane")
    private String firstName;

    @NotBlank(message = "Nazwisko jest wymagane")
    private String lastName;

    @OneToMany(mappedBy = "reader")
    private List<Rating> ratings;

}
