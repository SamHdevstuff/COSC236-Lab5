package lab5;

public class PaperBookFactory extends BookFactory {
    @Override
    public Book createBook(String title) {
        if (title == null || title.isEmpty()) {
            throw new IllegalArgumentException("Book title cannot be null or empty");
        }
        return new PaperBook(title);
    }
}
