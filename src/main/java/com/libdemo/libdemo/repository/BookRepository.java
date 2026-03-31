package com.libdemo.libdemo.repository;

import com.libdemo.libdemo.model.Book;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface BookRepository extends JpaRepository<Book, Long> {
    @Query("SELECT b FROM Book b JOIN FETCH b.author WHERE b.author.author_id = :id")
    public List<Book> findByAuthorId(Long id);
}