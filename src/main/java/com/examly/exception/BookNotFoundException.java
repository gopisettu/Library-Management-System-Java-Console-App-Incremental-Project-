package com.examly.exception;

// Day 9: Custom exception for book not found scenario
public class BookNotFoundException extends RuntimeException {

    public BookNotFoundException(String message) {
        super(message);
    }
}
