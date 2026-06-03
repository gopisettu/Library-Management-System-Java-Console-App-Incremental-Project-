package com.examly.service;

import com.examly.model.Book;
import java.util.List;

// Day 5: LibraryService interface
public interface LibraryService {

    // Day 5
    void addBook(Book book);

    List<Book> getAllBooks();

    // Day 8: Search by title
    Book getBookByTitle(String title);

    // Day 10: Search by author using streams
    List<Book> getBooksByAuthor(String author);
}
