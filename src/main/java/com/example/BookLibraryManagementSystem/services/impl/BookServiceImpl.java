package com.example.BookLibraryManagementSystem.services.impl;

import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

// Local Imports
import com.example.BookLibraryManagementSystem.dto.BookDto;
import com.example.BookLibraryManagementSystem.mappers.Mapper;
import com.example.BookLibraryManagementSystem.entities.BookEntity;
import com.example.BookLibraryManagementSystem.services.BookService;
import com.example.BookLibraryManagementSystem.repositories.BookRepository;

@Component
public class BookServiceImpl implements BookService {

    private final Mapper<BookEntity, BookDto> bookMapper;
    private final BookRepository bookRepository;

    public BookServiceImpl(Mapper<BookEntity, BookDto> mapper, BookRepository bookRepository) {
        this.bookMapper = mapper;
        this.bookRepository = bookRepository;
    }

    @Override
    public BookDto addBook(BookDto bookDto) {
        BookEntity bookEntity = bookMapper.mapFrom(bookDto);
        BookEntity savedBookEntity = bookRepository.save(bookEntity);

        return bookMapper.mapTo(savedBookEntity);
    }

    @Override
    public List<BookDto> getAllBooks() {
        return bookRepository
                .findAll()
                .stream()
                .map(bookMapper::mapTo)
                .toList();
    }

    @Override
    public Optional<BookDto> getBookById(Long id) {
        Optional<BookEntity> bookEntity = bookRepository.findById(id);

        return bookEntity.map(bookMapper::mapTo);
    }

    @Override
    public Optional<BookDto> updateBookById(Long id, BookDto bookDto) {
        bookDto.setId(id);

        Optional<BookEntity> bookEntity = bookRepository.findById(id);

        return bookEntity
                .map(book -> {
                    bookMapper.mapToExistingEntity(bookDto, book);

                    return bookMapper.mapTo(bookRepository.save(book));
                });
    }

    @Override
    public void deleteBookById(Long id) {
        bookRepository.deleteById(id);
    }

    @Override
    public void deleteAllBooks() {
        bookRepository.truncateTable();
    }

}
