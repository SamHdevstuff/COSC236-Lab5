package lab5.tests;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import lab5.*;

public class AudioBookRentalTests {

    private LibrarianController librarian;
    private Library library;

    @BeforeEach
    public void setUp() {
        librarian = new LibrarianController();
        library = librarian.getLibrary();
    }

    @Test
    public void testAudioBookRentAndReturn() {
        librarian.addAudioBook("Dune");
        librarian.addMember("Bob");

        Book audio = library.findBookByTitle("Dune");
        assertNotNull(audio, "AudioBook should be added to library");
        assertTrue(audio.getIsAvailable(), "New audioBook should be available");

        Member bob = library.findMemberByName("Bob");
        bob.borrowBook(audio);

        assertFalse(audio.getIsAvailable(), "audioBook should be unavailable after borrowing");
        assertTrue(bob.getBorrowedBooks().contains(audio),
                "Bob should have the audioBook in his borrowed list");

        bob.returnBook(audio);

        assertTrue(audio.getIsAvailable(), "audioBook should be available after return");
        assertFalse(bob.getBorrowedBooks().contains(audio),
                "audioBook should be removed from Bob's borrowed list");
    }

    @Test
    public void testCannotBorrowAlreadyBorrowedAudioBook() {
        librarian.addAudioBook("Moby Dick");
        librarian.addMember("Alice");
        librarian.addMember("Bob");

        Book audio = library.findBookByTitle("Moby Dick");
        Member alice = library.findMemberByName("Alice");
        Member bob = library.findMemberByName("Bob");

        alice.borrowBook(audio);
        bob.borrowBook(audio);     // rejected

        assertFalse(audio.getIsAvailable());
        assertFalse(bob.getBorrowedBooks().contains(audio),
                "Bob must not get an already-borrowed audioBook");
        assertTrue(alice.getBorrowedBooks().contains(audio));
    }

    @Test
    public void testControllerBorrowAndReturnAudioBook() {
        librarian.addAudioBook("The Hobbit");
        librarian.addMember("Bob");

        librarian.borrowBookByMember("The Hobbit", "Bob");
        Book audio = library.findBookByTitle("The Hobbit");
        assertFalse(audio.getIsAvailable(), "audioBook should be borrowed via controller");

        librarian.returnBookByMember("The Hobbit", "Bob");
        assertTrue(audio.getIsAvailable(), "audioBook should be returned via controller");
    }
}