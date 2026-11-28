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
    	service = BorrowingService.getInstance();
        alice = new Member("Alice", (BorrowingService) service);
        bob = new Member("Bob", (BorrowingService) service);
        paper = new PaperBook("Dune");
        ebook = new EBook("1984");
        audio = new AudioBook("Moby Dick");
    }

    //problem-free flow

    @Test
    void borrowSucceedsWhenAvailable() {
        assertTrue(service.borrowBook(alice, paper).IsSuccess());
        assertFalse(paper.getIsAvailable(), "Book should be unavailable after borrow");
        assertTrue(alice.getBorrowedBooks().contains(paper),
                "Book should appear in member's list");
    }

    @Test
    void returnSucceedsWhenBorrowed() {
        service.borrowBook(alice, paper);

        assertTrue(service.returnBook(alice, paper).IsSuccess());
        assertTrue(paper.getIsAvailable(), "Book should be available after return");
        assertFalse(alice.getBorrowedBooks().contains(paper),
                "Book should be removed from member's list");
    }

    @Test
    void worksForAllBookTypes() {
        assertTrue(service.borrowBook(alice, paper).IsSuccess());
        assertTrue(service.borrowBook(alice, ebook).IsSuccess());
        assertTrue(service.borrowBook(alice, audio).IsSuccess());
        assertEquals(3, alice.borrowedBooksCount());

        assertTrue(service.returnBook(alice, ebook).IsSuccess());
        assertTrue(ebook.getIsAvailable());
        assertEquals(2, alice.borrowedBooksCount());
    }

    //checks

    @Test
    void cannotBorrowBookAlreadyBorrowedBySameMember() {
        assertTrue(service.borrowBook(alice, paper).IsSuccess());
        // Second borrow of the same book by the same member must fail
        assertFalse(service.borrowBook(alice, paper).IsSuccess(),
                "Member must not borrow the same book twice");

        assertEquals(1, alice.borrowedBooksCount(),
                "Book must appear only once in the member's list");
        assertFalse(paper.getIsAvailable());
    }

    @Test
    void cannotBorrowBookBorrowedByAnotherMember() {
        assertTrue(service.borrowBook(alice, paper).IsSuccess());

        assertFalse(service.borrowBook(bob, paper).IsSuccess(),
                "Book already on loan must not be borrowable by another member");
        assertTrue(alice.getBorrowedBooks().contains(paper));
        assertFalse(bob.getBorrowedBooks().contains(paper));
    }

    @Test
    void cannotReturnBookNeverBorrowed() {
        assertFalse(service.returnBook(alice, paper).IsSuccess(),
                "Member must not return a book not in their list");
        assertTrue(paper.getIsAvailable(),
                "Availability must not change on rejected return");
        assertEquals(0, alice.borrowedBooksCount());
    }

    @Test
    void cannotReturnBookBorrowedByAnotherMember() {
        service.borrowBook(alice, paper);

        // Bob tries to return Alice's book
        assertFalse(service.returnBook(bob, paper).IsSuccess(),
                "Bob cannot return a book Alice borrowed");
        assertFalse(paper.getIsAvailable(),
                "Book must stay unavailable because Alice still holds it");
        assertTrue(alice.getBorrowedBooks().contains(paper));
    }

    @Test
    void cannotReturnBookTwice() {
        service.borrowBook(alice, paper);
        assertTrue(service.returnBook(alice, paper).IsSuccess());

        assertFalse(service.returnBook(alice, paper).IsSuccess(),
                "Second return must be rejected");
        assertTrue(paper.getIsAvailable());
        assertEquals(0, alice.borrowedBooksCount());
    }

    // null safety

    @Test
    void nullArgumentsAreRejected() {
        assertFalse(service.borrowBook(null, paper).IsSuccess());
        assertFalse(service.borrowBook(alice, null).IsSuccess());
        assertFalse(service.borrowBook(null, null).IsSuccess());

        assertFalse(service.returnBook(null, paper).IsSuccess());
        assertFalse(service.returnBook(alice, null).IsSuccess());
        assertFalse(service.returnBook(null, null).IsSuccess());
    }
}