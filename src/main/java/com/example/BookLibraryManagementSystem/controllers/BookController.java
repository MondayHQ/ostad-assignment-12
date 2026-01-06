package com.example.BookLibraryManagementSystem.controllers;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

// Local Imports
import com.example.BookLibraryManagementSystem.dto.BookDto;
import com.example.BookLibraryManagementSystem.services.BookService;


@RestController
@RequestMapping(path = "/api/books")
public class BookController {

    private final BookService bookService;

    public BookController(BookService bookService) {
        this.bookService = bookService;
    }

    @PostMapping
    public ResponseEntity<BookDto> addBook(@Valid @RequestBody BookDto bookDto) {
        return new ResponseEntity<>(
                bookService.addBook(bookDto),
                HttpStatus.CREATED
        );
    }

    @GetMapping
    public ResponseEntity<List<BookDto>> getAllBooks() {
        return new ResponseEntity<>(bookService.getAllBooks(), HttpStatus.OK);
    }

    @GetMapping(path = "{id}")
    public ResponseEntity<BookDto> getBookById(@PathVariable Long id) {
        Optional<BookDto> bookDto = bookService.getBookById(id);

        return bookDto
                .map(book -> new ResponseEntity<>(book, HttpStatus.OK))
                .orElse(new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }

    @PutMapping(path = "{id}")
    public ResponseEntity<BookDto> updateBookById(@PathVariable Long id, @Valid @RequestBody BookDto bookDto) {
        Optional<BookDto> result = bookService.updateBookById(id, bookDto);

        return result
                .map(book -> new ResponseEntity<>(book, HttpStatus.OK))
                .orElse(new ResponseEntity<>(HttpStatus.OK));
    }

    @DeleteMapping(path = "{id}")
    public ResponseEntity<Void> deleteById(@PathVariable Long id) {
        bookService.deleteBookById(id);

        return ResponseEntity.noContent().build();
    }

    @DeleteMapping
    public ResponseEntity<Void> deleteAllBooks() {
        bookService.deleteAllBooks();

        return ResponseEntity.noContent().build();
    }

}
