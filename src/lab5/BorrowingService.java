package lab5;

public class BorrowingService implements BorrowingServiceAPI {

    @Override
    public boolean borrowBook(Member member, Book book) {
        //nulls
        if (member == null || book == null) {
            return false;
        }
        //check: book must be available
        if (!book.getIsAvailable()) {
            return false;                       // already borrowed
        }
        //check: member may not already hold this book
        if (member.getBorrowedBooks().contains(book)) {
            return false;
        }

        book.setIsAvailable(false);             // mutate book state
        member.getBorrowedBooks().add(book);    // record relationship
        return true;
    }

    @Override
    public boolean returnBook(Member member, Book book) {
    	//nulls
        if (member == null || book == null) {
            return false;
        }
        //check: member must actually hold this book
        if (!member.getBorrowedBooks().contains(book)) {
            return false;
        }

        member.getBorrowedBooks().remove(book); // drop relationship
        book.setIsAvailable(true);              // mutate book state
        return true;
    }
}