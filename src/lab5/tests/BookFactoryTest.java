package lab5.tests;

import org.junit.jupit.Assert.*;
import lab5.BookFactory;
import lab5.EBookFactory;
import lab5.PaperBookFactory;
import org.junit.Before;
import org.junit.Test;

import java.beans.Transient;

import org.junit.jupiter.api.Assertions;

public class BookFactoryTest {
    private Library library;
    private LibrarianController controller;

    @Before
    public void setUp() {
        library = new Library();
        controller = new LibrarianController(library);
    }

    @Test
    public void testPaperBookFactoryCreatesPaperBook() {
        BookFactory paperBookFactory = new PaperBookFactory();
        Book book = paperBookFactory.createBook("Dune");

        assertNotNull(book);
        assertTrue("Expected instance of PaperBook", book instanceof PaperBook);
        assertEquals("Dune", book.getTitle());
    }

    @Test
    public void testEBookFactoryCreatesEBook() {
        BookFactory factory = new EBookFactory();
        Book book = factory.createBook("Clean Architecture");

        assertNotNull(book);
        assertTrue("Expected instance of EBook", book instanceof EBook);
        assertEquals("Clean Architecture", book.getTitle());
    }

    @Test
    public void testAudioBookFactoryCreatesAudioBook() {
        BookFactory factory = new AudioBookFactory();
        Book book = factory.createBook("Project Hail Mary");

        assertNotNull(book);
        assertTrue("Expected instance of AudioBook", book instanceof AudioBook);
        assertEquals("Project Hail Mary", book.getTitle());
    }
    @Test
    public void testControllerAddBookWithFactory(){
        controller.addBook(new EBookFactory(), "Design Patterns");
        Book addedBook = library.findBook("Design Patterns");
        assertNotNull(addedBook);
        assertTrue(addedBook instranceof EBook);
    }

    @Test(expected = IllegalArgumentException.class)
    public void testUnsupportedBookTypeNullFactory() {
        controller.addBook(null, "Unknown Format Book");
    }

    @Test(expected = IllegalArgumentException.class)
    public void testInvalidEmptyTitle() {
        BookFactory factory = new PaperBookFactory();
        factory.createBook("");
    }
}
