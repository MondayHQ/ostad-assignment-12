package com.example.BookLibraryManagementSystem.services;

import jakarta.validation.constraints.Min;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

// Local Imports
import com.example.BookLibraryManagementSystem.dto.BookDto;

@Service
public interface BookService {

    BookDto addBook(BookDto bookDto);

    List<BookDto> getAllBooks();

    Optional<BookDto> getBookById(@Min(1) Long id);

    Optional<BookDto> updateBookById(Long id, BookDto bookDto);

    void deleteBookById(@Min(1) Long id);

    void deleteAllBooks();
}
