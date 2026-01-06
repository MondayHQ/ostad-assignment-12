package com.example.BookLibraryManagementSystem.dto;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.NotBlank;
import org.hibernate.validator.constraints.Length;

// Local Imports
import com.example.BookLibraryManagementSystem.validations.MaxCurrentYear;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class BookDto {

    private Long id;

    @NotBlank
    @Length(min = 1, max = 64)
    private String title;

    @NotBlank
    @Length(min = 3, max = 64)
    private String author;

    @NotBlank
    @Length(min = 5, max = 64)
    private String publication;

    @NotNull
    @MaxCurrentYear
    private Integer publicationYear;

    @NotNull
    @Min(0)
    private Integer availableCopies;

}
