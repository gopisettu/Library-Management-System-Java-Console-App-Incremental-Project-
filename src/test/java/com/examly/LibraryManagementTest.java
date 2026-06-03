package com.examly;

import com.examly.exception.BookNotFoundException;
import com.examly.model.Book;
import com.examly.service.LibraryService;
import com.examly.service.LibraryServiceImpl;
import org.junit.Before;
import org.junit.Test;

import java.util.List;

import static org.junit.Assert.*;

public class LibraryManagementTest {

    private LibraryService libraryService;

    @Before
    public void setUp() {
        libraryService = new LibraryServiceImpl();
    }

    @Test
    public void testAddAndGetAllBooks() {
        Book book = new Book("City Library", 15, "J.K. Rowling",
                new String[]{"Harry Potter", "Fantastic Beasts"});
        libraryService.addBook(book);

        List<Book> books = libraryService.getAllBooks();
        assertEquals(1, books.size());
        assertEquals("City Library", books.get(0).getLibraryName());
    }

    @Test
    public void testGetBookByTitle_Found() {
        Book book = new Book("Central Library", 20, "George Orwell",
                new String[]{"1984", "Animal Farm"});
        libraryService.addBook(book);

        Book result = libraryService.getBookByTitle("1984");
        assertNotNull(result);
        assertEquals("George Orwell", result.getAuthor());
    }

    @Test(expected = BookNotFoundException.class)
    public void testGetBookByTitle_NotFound() {
        libraryService.getBookByTitle("Unknown Title");
    }

    @Test
    public void testGetBooksByAuthor_Found() {
        Book book1 = new Book("Lib A", 5, "Mark Twain", new String[]{"Tom Sawyer"});
        Book book2 = new Book("Lib B", 8, "Mark Twain", new String[]{"Huckleberry Finn"});
        libraryService.addBook(book1);
        libraryService.addBook(book2);

        List<Book> result = libraryService.getBooksByAuthor("Mark Twain");
        assertEquals(2, result.size());
    }

    @Test
    public void testGetBooksByAuthor_NotFound() {
        List<Book> result = libraryService.getBooksByAuthor("Unknown Author");
        assertTrue(result.isEmpty());
    }

    @Test
    public void testCheckBookStock_LowStock() {
        Book book = new Book("Small Library", 5, "Author", new String[]{"Title"});
        // checkBookStock prints to console; just ensure it doesn't throw
        book.checkBookStock();
    }

    @Test
    public void testCheckBookStock_SufficientStock() {
        Book book = new Book("Big Library", 25, "Author", new String[]{"Title"});
        book.checkBookStock();
    }
}
