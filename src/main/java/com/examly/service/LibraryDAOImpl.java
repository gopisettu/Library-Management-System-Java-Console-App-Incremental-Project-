package com.examly.service;

import com.examly.model.Book;
import com.examly.util.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

// Day 13-15: DAO implementation for DB operations
public class LibraryDAOImpl implements LibraryDAO {

    // Day 14: Insert a book record into the database
    @Override
    public boolean addBook(Book book) {
        String sql = "INSERT INTO book (library_name, author, total_books, titles) VALUES (?, ?, ?, ?)";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, book.getLibraryName());
            pstmt.setString(2, book.getAuthor());
            pstmt.setInt(3, book.getTotalBooks());

            // Convert titles array to comma-separated string for storage
            String titlesStr = "";
            if (book.getBookTitles() != null) {
                titlesStr = String.join(",", book.getBookTitles());
            }
            pstmt.setString(4, titlesStr);

            int rowsAffected = pstmt.executeUpdate();
            return rowsAffected > 0;

        } catch (SQLException e) {
            System.out.println("Error inserting book: " + e.getMessage());
            return false;
        }
    }

    // Day 15: Retrieve all books from the database
    @Override
    public List<Book> displayBooks() {
        List<Book> books = new ArrayList<>();
        String sql = "SELECT * FROM book";

        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                Book book = new Book();
                book.setLibraryName(rs.getString("library_name"));
                book.setAuthor(rs.getString("author"));
                book.setTotalBooks(rs.getInt("total_books"));

                // Split comma-separated titles back into array
                String titlesStr = rs.getString("titles");
                if (titlesStr != null && !titlesStr.isEmpty()) {
                    book.setBookTitles(titlesStr.split(","));
                }

                books.add(book);
            }

        } catch (SQLException e) {
            System.out.println("Error fetching books: " + e.getMessage());
        }

        return books;
    }
}
