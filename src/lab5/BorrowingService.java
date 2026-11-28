package lab5;

public class BorrowingService implements BorrowingServiceAPI {
	
	private int borrowingLimit;
    private static BorrowingService instance; // private member (per spec)

    private BorrowingService() {              // private constructor
        borrowingLimit = 3;
    }

    // Thread-safe lazy Singleton via holder class
    private static class Holder {
        private static final BorrowingService INSTANCE = new BorrowingService();
    }

    public static BorrowingService getInstance() {
        return Holder.INSTANCE;
    }

    public int getBorrowingLimit() {
        return borrowingLimit;
    }
	
	public BorrowingBookResult borrowBook(Member member, Book book) {
        // null guard
        if (member == null && book == null) {
            return new BorrowingBookResult(false, "Cannot borrow: member and book are both null.");
        }
        if (member == null) {
            return new BorrowingBookResult(false, "Borrowing failed: member is null.");
        }
        if (book == null) {
            return new BorrowingBookResult(false, "Borrowing failed: book is null.");
        }

        // check: book already borrowed by the same member
        if (member.getBorrowedBooks().contains(book)) {
            return new BorrowingBookResult(false,
                    "Member " + member.getName() + " has already borrowed \"" + book.getTitle() + "\".");
        }

        // check: book currently borrowed by another member (unavailable)
        if (!book.getIsAvailable()) {
            return new BorrowingBookResult(false,"Book \"" + book.getTitle() + "\" is currently borrowed by another member.");
        }

        
        // success
        book.setIsAvailable(false);
        member.getBorrowedBooks().add(book);
        return new BorrowingBookResult(true,"Book \"" + book.getTitle() + "\" borrowed by " + member.getName() + ".");
    }

	@Override
    public BorrowingBookResult returnBook(Member member, Book book) {
        // null guards
        if (member == null && book == null) {
            return new BorrowingBookResult(false,
                    "Cannot return: member and book are both null.");
        }
        if (member == null) {
            return new BorrowingBookResult(false, "Return failed: member is null.");
        }
        if (book == null) {
            return new BorrowingBookResult(false, "Return failed: book is null.");
        }

     // check : member never borrowed it
        if (!member.getBorrowedBooks().contains(book)) {
            if (book.getIsAvailable()) {
                // Not in member's list and available, never borrowed / already returned
                return new BorrowingBookResult(false, "Return failed: member \"" + member.getName() + "\" has not borrowed \"" + book.getTitle() + "\" (it may have already been returned).");
            } else {
                // not in member's list but unavailable,  held by someone else
                return new BorrowingBookResult(false, "Return failed: book \"" + book.getTitle() + "\" is not borrowed by member \"" + member.getName() + "\" (it is currently on loan to another member).");
            }
        }

        // success
        member.getBorrowedBooks().remove(book);
        book.setIsAvailable(true);
        return new BorrowingBookResult(true, "Return succeeded: book \"" + book.getTitle() + "\" was returned by member \"" + member.getName() + "\".");
    }
}