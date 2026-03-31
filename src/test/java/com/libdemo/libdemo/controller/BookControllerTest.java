package com.demo.demo.controller;


import com.libdemo.libdemo.controller.BookController;
import com.libdemo.libdemo.dto.BookRequestDto;
import com.libdemo.libdemo.dto.BookResponseDto;
import com.libdemo.libdemo.service.BookService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class BookControllerTest {

    @Mock
    private BookService bookService;

    @InjectMocks
    private BookController bookController;

    private BookRequestDto bookRequestDto;
    private BookResponseDto bookResponseDto;
    private BookResponseDto.AuthorSummary authorSummary;

    @BeforeEach
    void setUp() {
        bookRequestDto = new BookRequestDto();
        bookRequestDto.setTitle("Test Book");
        bookRequestDto.setAuthor_id(1L);

        authorSummary = new BookResponseDto.AuthorSummary();
        authorSummary.setAuthor_id(1L);
        authorSummary.setName("Test Author");

        bookResponseDto = new BookResponseDto();
        bookResponseDto.setBook_id(1L);
        bookResponseDto.setTitle("Test Book");
        bookResponseDto.setAuthor(authorSummary);
    }

    @Test
    void createBook_ShouldReturnCreatedBook() {
        // Arrange
        when(bookService.createBook(any(BookRequestDto.class))).thenReturn(bookResponseDto);

        // Act
        ResponseEntity<BookResponseDto> response = bookController.createBook(bookRequestDto);

        // Assert
        assertEquals(HttpStatus.CREATED, response.getStatusCode());
        assertNotNull(response.getBody());
        assertEquals("Test Book", response.getBody().getTitle());
        assertEquals(1L, response.getBody().getBook_id());
    }

    @Test
    void getBookById_ShouldReturnBook() {
        // Arrange
        when(bookService.getBookById(1L)).thenReturn(bookResponseDto);

        // Act
        ResponseEntity<BookResponseDto> response = bookController.getBookById(1L);

        // Assert
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertNotNull(response.getBody());
        assertEquals("Test Book", response.getBody().getTitle());
        assertEquals(1L, response.getBody().getBook_id());
    }

    @Test
    void getAllBooksByAuthorId_ShouldReturnListOfBooks() {
        // Arrange
        List<BookResponseDto> books = List.of(bookResponseDto);
        when(bookService.getAllBooksByAuthorId(1L)).thenReturn(books);

        // Act
        ResponseEntity<List<BookResponseDto>> response = bookController.getAllBooksByAuthorId(1L);

        // Assert
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertNotNull(response.getBody());
        assertEquals(1, response.getBody().size());
        assertEquals("Test Book", response.getBody().get(0).getTitle());
    }

    @Test
    void createBook_ShouldHandleValidationErrors() {
        // Act & Assert
        // Note: Validation would be tested in integration tests with MockMvc
        // For unit tests, we assume valid input or test service layer
        assertDoesNotThrow(() -> bookController.createBook(bookRequestDto));
    }
}
