package com.libdemo.libdemo.model;

import jakarta.persistence.*;
import lombok.Data;

import java.util.List;
@Entity
@Table
@Data
public class Author {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long author_id;
    String name;
    @OneToMany(cascade = CascadeType.ALL)
    List<Book> books;
}
