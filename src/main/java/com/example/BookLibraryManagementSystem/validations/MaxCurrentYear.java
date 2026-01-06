package com.example.BookLibraryManagementSystem.validations;

import jakarta.validation.Payload;
import jakarta.validation.Constraint;

import java.lang.annotation.Target;
import java.lang.annotation.Retention;
import java.lang.annotation.ElementType;
import java.lang.annotation.RetentionPolicy;

@Target({ElementType.FIELD})
@Retention(RetentionPolicy.RUNTIME)
@Constraint(validatedBy = MaxCurrentYearValidator.class)
public @interface MaxCurrentYear {

    String message() default "Year can not be in the future.";

    Class<?>[] groups() default {};

    Class<? extends Payload>[] payload() default {};

}
