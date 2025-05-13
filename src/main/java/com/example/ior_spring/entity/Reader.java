package com.example.ior_spring.entity;

import com.example.ior_spring.ViewInterface.ReaderEntityListener;
import jakarta.persistence.*;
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

    private String firstName;
    private String lastName;

    @OneToMany(mappedBy = "reader")
    private List<Rating> ratings;

}
