package com.examly.service;

import com.examly.exception.BookNotFoundException;
import com.examly.model.Book;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

// Day 6: Implementation of LibraryService
public class LibraryServiceImpl implements LibraryService {

    private List<Book> bookList = new ArrayList<>();

    // Day 6: Add a book to the in-memory list
    @Override
    public void addBook(Book book) {
        bookList.add(book);
        System.out.println("Book added successfully: " + book.getLibraryName());
    }

    // Day 6: Get all books
    @Override
    public List<Book> getAllBooks() {
        return bookList;
    }

    // Day 8 & 9: Get book by title; throws BookNotFoundException if not found
    @Override
    public Book getBookByTitle(String title) {
        for (Book book : bookList) {
            if (book.getBookTitles() != null) {
                for (String t : book.getBookTitles()) {
                    if (t.equalsIgnoreCase(title)) {
                        return book;
                    }
                }
            }
        }
        // Day 9: throw custom exception
        throw new BookNotFoundException("Book with title '" + title + "' not found.");
    }

    // Day 10: Get books by author using streams
    @Override
    public List<Book> getBooksByAuthor(String author) {
        return bookList.stream()
                .filter(book -> book.getAuthor() != null &&
                                book.getAuthor().equalsIgnoreCase(author))
                .collect(Collectors.toList());
    }
}
