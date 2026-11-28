package lab5.tests;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import lab5.BorrowingService;
import lab5.BorrowingServiceAPI;
import lab5.Member;
import lab5.Book;
import lab5.PaperBook;
import lab5.EBook;
import lab5.AudioBook;

class BorrowingServiceTests {

    private BorrowingServiceAPI service;
    private Member alice;
    private Member bob;
    private Book paper;
    private Book ebook;
    private Book audio;

    @BeforeEach
    void setUp() {
        service = new BorrowingService();
        alice = new Member("Alice");
        bob = new Member("Bob");
        paper = new PaperBook("Dune");
        ebook = new EBook("1984");
        audio = new AudioBook("Moby Dick");
    }

    //problem-free flow

    @Test
    void borrowSucceedsWhenAvailable() {
        assertTrue(service.borrowBook(alice, paper));
        assertFalse(paper.getIsAvailable(), "Book should be unavailable after borrow");
        assertTrue(alice.getBorrowedBooks().contains(paper),
                "Book should appear in member's list");
    }

    @Test
    void returnSucceedsWhenBorrowed() {
        service.borrowBook(alice, paper);

        assertTrue(service.returnBook(alice, paper));
        assertTrue(paper.getIsAvailable(), "Book should be available after return");
        assertFalse(alice.getBorrowedBooks().contains(paper),
                "Book should be removed from member's list");
    }

    @Test
    void worksForAllBookTypes() {
        assertTrue(service.borrowBook(alice, paper));
        assertTrue(service.borrowBook(alice, ebook));
        assertTrue(service.borrowBook(alice, audio));
        assertEquals(3, alice.borrowedBooksCount());

        assertTrue(service.returnBook(alice, ebook));
        assertTrue(ebook.getIsAvailable());
        assertEquals(2, alice.borrowedBooksCount());
    }

    //checks

    @Test
    void cannotBorrowBookAlreadyBorrowedBySameMember() {
        assertTrue(service.borrowBook(alice, paper));
        // Second borrow of the same book by the same member must fail
        assertFalse(service.borrowBook(alice, paper),
                "Member must not borrow the same book twice");

        assertEquals(1, alice.borrowedBooksCount(),
                "Book must appear only once in the member's list");
        assertFalse(paper.getIsAvailable());
    }

    @Test
    void cannotBorrowBookBorrowedByAnotherMember() {
        assertTrue(service.borrowBook(alice, paper));

        assertFalse(service.borrowBook(bob, paper),
                "Book already on loan must not be borrowable by another member");
        assertTrue(alice.getBorrowedBooks().contains(paper));
        assertFalse(bob.getBorrowedBooks().contains(paper));
    }

    @Test
    void cannotReturnBookNeverBorrowed() {
        assertFalse(service.returnBook(alice, paper),
                "Member must not return a book not in their list");
        assertTrue(paper.getIsAvailable(),
                "Availability must not change on rejected return");
        assertEquals(0, alice.borrowedBooksCount());
    }

    @Test
    void cannotReturnBookBorrowedByAnotherMember() {
        service.borrowBook(alice, paper);

        // Bob tries to return Alice's book
        assertFalse(service.returnBook(bob, paper),
                "Bob cannot return a book Alice borrowed");
        assertFalse(paper.getIsAvailable(),
                "Book must stay unavailable because Alice still holds it");
        assertTrue(alice.getBorrowedBooks().contains(paper));
    }

    @Test
    void cannotReturnBookTwice() {
        service.borrowBook(alice, paper);
        assertTrue(service.returnBook(alice, paper));

        assertFalse(service.returnBook(alice, paper),
                "Second return must be rejected");
        assertTrue(paper.getIsAvailable());
        assertEquals(0, alice.borrowedBooksCount());
    }

    // null safety

    @Test
    void nullArgumentsAreRejected() {
        assertFalse(service.borrowBook(null, paper));
        assertFalse(service.borrowBook(alice, null));
        assertFalse(service.borrowBook(null, null));

        assertFalse(service.returnBook(null, paper));
        assertFalse(service.returnBook(alice, null));
        assertFalse(service.returnBook(null, null));
    }
}