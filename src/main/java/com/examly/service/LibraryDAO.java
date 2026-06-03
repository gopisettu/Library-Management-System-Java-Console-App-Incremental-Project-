package com.examly.service;

import com.examly.model.Book;
import java.util.List;

// Day 13: DAO interface for DB operations
public interface LibraryDAO {

    // Day 14: Insert book into DB
    boolean addBook(Book book);

    // Day 15: Fetch all books from DB
    List<Book> displayBooks();
}
