package lab5.tests;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import lab5.*;

public class EBookRentalTests {

    private LibrarianController librarian;
    private Library library;

    @BeforeEach
    public void setUp() {
        librarian = new LibrarianController();
        library = librarian.getLibrary();
    }

    @Test
    public void testEBookRentAndReturn() {
        librarian.addEBook("Clean Code");
        librarian.addMember("Alice");

        Book ebook = library.findBookByTitle("Clean Code");
        assertNotNull(ebook, "EBook should be added to library");
        assertTrue(ebook.getIsAvailable(), "New eBook should be available");

        Member alice = library.findMemberByName("Alice");
        alice.borrowBook(ebook);

        assertFalse(ebook.getIsAvailable(), "eBook should be unavailable after borrowing");
        assertTrue(alice.getBorrowedBooks().contains(ebook),
                "Alice should have the eBook in her borrowed list");

        alice.returnBook(ebook);

        assertTrue(ebook.getIsAvailable(), "eBook should be available after return");
        assertFalse(alice.getBorrowedBooks().contains(ebook),
                "eBook should be removed from Alice's borrowed list");
    }

    @Test
    public void testCannotBorrowAlreadyBorrowedEBook() {
        librarian.addEBook("1984");
        librarian.addMember("Alice");
        librarian.addMember("Bob");

        Book ebook = library.findBookByTitle("1984");
        Member alice = library.findMemberByName("Alice");
        Member bob = library.findMemberByName("Bob");

        alice.borrowBook(ebook);   // Alice takes it
        bob.borrowBook(ebook);     // rejected

        assertFalse(ebook.getIsAvailable());
        assertFalse(bob.getBorrowedBooks().contains(ebook),
                "Bob must not get an already-borrowed eBook");
        assertTrue(alice.getBorrowedBooks().contains(ebook));
    }

    @Test
    public void testControllerBorrowAndReturnEBook() {
        librarian.addEBook("Effective Java");
        librarian.addMember("Alice");

        librarian.borrowBookByMember("Effective Java", "Alice");
        Book ebook = library.findBookByTitle("Effective Java");
        assertFalse(ebook.getIsAvailable(), "eBook should be borrowed via controller");

        librarian.returnBookByMember("Effective Java", "Alice");
        assertTrue(ebook.getIsAvailable(), "eBook should be returned via controller");
    }
}
