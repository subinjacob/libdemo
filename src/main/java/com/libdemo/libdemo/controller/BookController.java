package com.libdemo.libdemo.controller;

import com.libdemo.libdemo.dto.BookRequestDto;
import com.libdemo.libdemo.dto.BookResponseDto;
import com.libdemo.libdemo.service.BookService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/books")
public class BookController {
    @Autowired
    private final BookService bookService;

    public BookController(BookService bookService) {
        this.bookService = bookService;
    }

    @PostMapping
    public ResponseEntity<BookResponseDto> createBook(@Valid @RequestBody BookRequestDto bookRequestDto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(bookService.createBook(bookRequestDto));
    }
    @GetMapping("/{id}")
    public ResponseEntity<BookResponseDto> getBookById(@PathVariable Long id) {
        return ResponseEntity.ok(bookService.getBookById(id));
    }

    @GetMapping("/{author_id}/author")
    public ResponseEntity<List<BookResponseDto>> getAllBooksByAuthorId(@PathVariable Long author_id) {

        return ResponseEntity.ok(bookService.getAllBooksByAuthorId(author_id));
    }
}
