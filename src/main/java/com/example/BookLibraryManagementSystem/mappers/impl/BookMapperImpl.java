package com.example.BookLibraryManagementSystem.mappers.impl;

import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Component;

// Local Imports
import com.example.BookLibraryManagementSystem.dto.BookDto;
import com.example.BookLibraryManagementSystem.mappers.Mapper;
import com.example.BookLibraryManagementSystem.entities.BookEntity;

@Component
public class BookMapperImpl implements Mapper<BookEntity, BookDto> {

    private final ModelMapper modelMapper;

    public BookMapperImpl(ModelMapper modelMapper) {
        this.modelMapper = modelMapper;
    }

    @Override
    public BookDto mapTo(BookEntity bookEntity) {
        return modelMapper.map(bookEntity, BookDto.class);
    }

    @Override
    public BookEntity mapFrom(BookDto bookDto) {
        return modelMapper.map(bookDto, BookEntity.class);
    }

    @Override
    public void mapToExistingEntity(BookDto bookDto, BookEntity bookEntity) {
        modelMapper.map(bookDto, bookEntity);
    }

}
