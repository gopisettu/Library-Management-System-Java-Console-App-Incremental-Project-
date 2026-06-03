package com.examly.model;

// Day 1-4: Book entity class
public class Book {

    // Day 2: Instance variables
    private String libraryName;
    private int totalBooks;
    private String author;

    // Day 3: Array of book titles
    private String[] bookTitles;

    // Day 4: Parameterized constructor
    public Book(String libraryName, int totalBooks, String author, String[] bookTitles) {
        this.libraryName = libraryName;
        this.totalBooks = totalBooks;
        this.author = author;
        this.bookTitles = bookTitles;
    }

    // Default constructor
    public Book() {}

    // Day 4: Getters and Setters
    public String getLibraryName() {
        return libraryName;
    }

    public void setLibraryName(String libraryName) {
        this.libraryName = libraryName;
    }

    public int getTotalBooks() {
        return totalBooks;
    }

    public void setTotalBooks(int totalBooks) {
        this.totalBooks = totalBooks;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public String[] getBookTitles() {
        return bookTitles;
    }

    public void setBookTitles(String[] bookTitles) {
        this.bookTitles = bookTitles;
    }

    // Day 2: checkBookStock() method
    public void checkBookStock() {
        if (totalBooks >= 10) {
            System.out.println("Sufficient books available in the library.");
        } else {
            System.out.println("The stock is low.");
        }
    }

    // Day 3: displayBooks() method using for-each loop
    public void displayBooks() {
        System.out.println("------ Book Details ------");
        System.out.println("Library Name : " + libraryName);
        System.out.println("Author       : " + author);
        System.out.println("Total Books  : " + totalBooks);
        System.out.println("Book Titles  :");
        if (bookTitles != null) {
            for (String title : bookTitles) {
                System.out.println("  - " + title);
            }
        }
        System.out.println("--------------------------");
    }

    @Override
    public String toString() {
        return "Book{libraryName='" + libraryName + "', totalBooks=" + totalBooks +
               ", author='" + author + "'}";
    }
}
