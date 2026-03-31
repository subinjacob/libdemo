package com.libdemo.libdemo.service;

import com.libdemo.libdemo.dto.BookRequestDto;
import com.libdemo.libdemo.dto.BookResponseDto;

import com.libdemo.libdemo.exception.ResourceNotFoundException;
import com.libdemo.libdemo.model.Author;
import com.libdemo.libdemo.model.Book;
import com.libdemo.libdemo.repository.AuthorRepository;
import com.libdemo.libdemo.repository.BookRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
public class BookService {

    @Autowired
    private BookRepository bookRepository;
    @Autowired
    private AuthorRepository authorRepository;

    public BookService(BookRepository bookRepository, AuthorRepository authorRepository) {
        this.bookRepository = bookRepository;
        this.authorRepository = authorRepository;

    }

    @Transactional
    public BookResponseDto createBook(BookRequestDto bookRequestDto) {

        Author author = authorRepository.findById(bookRequestDto.getAuthor_id()).orElseThrow(() -> new ResourceNotFoundException("Author Record Not Found", bookRequestDto.getAuthor_id()));
        Book book = new Book();
        book.setAuthor(author);
        book.setTitle(bookRequestDto.getTitle());
        Book savedBook = bookRepository.save(book);
        return mapToBookResponseDto(savedBook);
    }


    public BookResponseDto getBookById(Long id) {
        bookRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Book Record", id));
        return mapToBookResponseDto(bookRepository.findById(id).get());
    }

    public List<BookResponseDto> getAllBooksByAuthorId(Long author_id) {

        return bookRepository.findByAuthorId(author_id).stream().map(this::mapToBookResponseDto).collect(Collectors.toList());
    }

    private BookResponseDto mapToBookResponseDto(Book book) {

        BookResponseDto bookResponseDto = new BookResponseDto();
        bookResponseDto.setBook_id(book.getId());
        bookResponseDto.setTitle(book.getTitle());
        BookResponseDto.AuthorSummary authorSummary = new BookResponseDto.AuthorSummary();
        authorSummary.setAuthor_id(book.getAuthor().getAuthor_id());
        authorSummary.setName(book.getAuthor().getName());
        bookResponseDto.setAuthor(authorSummary);
        return bookResponseDto;

    }

}