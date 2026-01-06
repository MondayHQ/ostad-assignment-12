package com.example.BookLibraryManagementSystem.repositories;

import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.JpaRepository;

// Local Imports
import com.example.BookLibraryManagementSystem.entities.BookEntity;

public interface BookRepository extends JpaRepository<BookEntity, Long> {

    @Modifying
    @Transactional
    @Query(value = "TRUNCATE TABLE books", nativeQuery = true)
    void truncateTable();

}
