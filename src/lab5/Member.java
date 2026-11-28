package lab5;

import java.util.ArrayList;
import java.util.Iterator;

public class Member {

	private String name;
	private ArrayList<Book> borrowedBooks; // Book interface dependency
	private BorrowingService borrowingService;
	
	public Member(String name, BorrowingService service) {
		this.name = name;
		this.borrowedBooks = new ArrayList<>();
		this.borrowingService = service;     // store the injected instance
	}

	public String getName() {
		return name;
	}
	public ArrayList<Book> getBorrowedBooks() { 
		return borrowedBooks;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String toString() {
		return "Member: " + name;
	}
	public BorrowingService getBorrowingService() {
	    return borrowingService;
	}
	
	// SRP: delegate borrowing functionality to BorrowService
	public void borrowBook(Book book) {
	    BorrowingService borrowingService = BorrowingService.getInstance();
	    BorrowingBookResult result = borrowingService.borrowBook(this, book);
	    System.out.println("Success: " + result.IsSuccess() + ": " + result.getMessage());
	}

	// SRP: delegate returning functionality to BorrowService
	public void returnBook(Book book) {
	    BorrowingService borrowingService = BorrowingService.getInstance();
	    BorrowingBookResult result = borrowingService.returnBook(this, book);
	    System.out.println("Success: " + result.IsSuccess() + ": " + result.getMessage());
	}
	
	
	
	
	public void listBorrowedBooks() {
		for (Book book : borrowedBooks)
			System.out.println(book); // book.toString()
	}
	public int borrowedBooksCount() {
		return borrowedBooks.size();
	}
	public void returnAllBooks() {
		Iterator<Book> bookIterator = borrowedBooks.iterator();
	    while(bookIterator.hasNext()) {
		   	 Book book = bookIterator.next();
		   	 book.setIsAvailable(true);
	    }
	    borrowedBooks.clear(); // clear array of borrowed books
	}
}
