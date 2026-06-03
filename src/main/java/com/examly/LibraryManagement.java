package com.examly;

import com.examly.exception.BookNotFoundException;
import com.examly.model.Book;
import com.examly.service.*;

import java.util.List;
import java.util.Scanner;

// Day 1: Main entry point for Library Management System
public class LibraryManagement {

    public static void main(String[] args) {

        // Day 1: Welcome message
        System.out.println("Welcome to Library Management System");

        LibraryService libraryService = new LibraryServiceImpl();
        LibraryDAO     libraryDAO     = new LibraryDAOImpl();
        Scanner        scanner        = new Scanner(System.in);

        boolean running = true;

        while (running) {
            // Day 7: Menu-driven interface
            System.out.println("\n========== MENU ==========");
            System.out.println("1. Add Book");
            System.out.println("2. View All Books");
            System.out.println("3. Search Book by Title");      // Day 8
            System.out.println("4. Search Books by Author");    // Day 10
            System.out.println("5. Insert Book Record in DB");  // Day 14
            System.out.println("6. Display Books from DB");     // Day 15
            System.out.println("0. Exit");
            System.out.print("Enter your choice: ");

            int choice = scanner.nextInt();
            scanner.nextLine(); // consume newline

            switch (choice) {

                // ── Day 4 / Day 7: Add Book ──────────────────────────────
                case 1: {
                    System.out.print("Enter Library Name : ");
                    String libraryName = scanner.nextLine();

                    System.out.print("Enter Author Name  : ");
                    String author = scanner.nextLine();

                    System.out.print("Enter Total Books  : ");
                    int totalBooks = scanner.nextInt();
                    scanner.nextLine();

                    System.out.print("How many titles to add? ");
                    int count = scanner.nextInt();
                    scanner.nextLine();

                    String[] titles = new String[count];
                    for (int i = 0; i < count; i++) {
                        System.out.print("  Title " + (i + 1) + ": ");
                        titles[i] = scanner.nextLine();
                    }

                    // Day 4: Create Book using parameterized constructor
                    Book book = new Book(libraryName, totalBooks, author, titles);

                    // Day 4: Call checkBookStock() and displayBooks()
                    book.checkBookStock();
                    book.displayBooks();

                    // Day 7: Add via service
                    libraryService.addBook(book);
                    break;
                }

                // ── Day 7: View All Books ────────────────────────────────
                case 2: {
                    List<Book> books = libraryService.getAllBooks();
                    if (books.isEmpty()) {
                        System.out.println("No books available.");
                    } else {
                        System.out.println("\n===== All Books =====");
                        for (Book b : books) {
                            b.displayBooks();
                        }
                    }
                    break;
                }

                // ── Day 8 & 9: Search Book by Title ─────────────────────
                case 3: {
                    System.out.print("Enter book title to search: ");
                    String title = scanner.nextLine();

                    // Day 9: Handle BookNotFoundException
                    try {
                        Book found = libraryService.getBookByTitle(title);
                        System.out.println("Book found:");
                        found.displayBooks();
                    } catch (BookNotFoundException e) {
                        System.out.println("Error: " + e.getMessage());
                    }
                    break;
                }

                // ── Day 10: Search Books by Author ───────────────────────
                case 4: {
                    System.out.print("Enter author name to search: ");
                    String author = scanner.nextLine();

                    List<Book> byAuthor = libraryService.getBooksByAuthor(author);
                    if (byAuthor.isEmpty()) {
                        System.out.println("No books found for author: " + author);
                    } else {
                        System.out.println("Books by " + author + ":");
                        for (Book b : byAuthor) {
                            b.displayBooks();
                        }
                    }
                    break;
                }

                // ── Day 14: Insert Book Record into DB ───────────────────
                case 5: {
                    System.out.print("Enter Library Name : ");
                    String libraryName = scanner.nextLine();

                    System.out.print("Enter Author Name  : ");
                    String author = scanner.nextLine();

                    System.out.print("Enter Total Books  : ");
                    int totalBooks = scanner.nextInt();
                    scanner.nextLine();

                    System.out.print("How many titles? ");
                    int count = scanner.nextInt();
                    scanner.nextLine();

                    String[] titles = new String[count];
                    for (int i = 0; i < count; i++) {
                        System.out.print("  Title " + (i + 1) + ": ");
                        titles[i] = scanner.nextLine();
                    }

                    Book book = new Book(libraryName, totalBooks, author, titles);
                    boolean inserted = libraryDAO.addBook(book);

                    if (inserted) {
                        System.out.println("Book record inserted into DB successfully.");
                    } else {
                        System.out.println("Failed to insert book record.");
                    }
                    break;
                }

                // ── Day 15: Display Books from DB ────────────────────────
                case 6: {
                    List<Book> dbBooks = libraryDAO.displayBooks();
                    if (dbBooks.isEmpty()) {
                        System.out.println("No records found in the database.");
                    } else {
                        System.out.println("\n===== Books from Database =====");
                        for (Book b : dbBooks) {
                            b.displayBooks();
                        }
                    }
                    break;
                }

                case 0:
                    System.out.println("Exiting Library Management System. Goodbye!");
                    running = false;
                    break;

                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }

        scanner.close();
    }
}
