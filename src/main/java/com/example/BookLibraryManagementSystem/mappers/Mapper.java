package com.example.BookLibraryManagementSystem.mappers;

public interface Mapper<A, B> {

    B mapTo(A a);

    A mapFrom(B b);

    void mapToExistingEntity(B b, A a);

}
