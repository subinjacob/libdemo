package com.libdemo.libdemo.repository;

import com.libdemo.libdemo.model.Author;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AuthorRepository extends JpaRepository<Author, Long> {

}