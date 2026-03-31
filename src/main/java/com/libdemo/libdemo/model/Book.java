package com.libdemo.libdemo.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Entity
@Table
@Data
public class Book {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long id;
    String title;
    @ManyToOne
    @JoinColumn(name = "author_id")
    @NotNull(message = "Author is required")
    Author author;

}
