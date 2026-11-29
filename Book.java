public class Book {
    private int bookId;
    private String bookName;
    private String author;
    private int availableCopies;

    public Book(int bookId, String bookName, String author, int availableCopies) {
        this.bookId = bookId; this.bookName = bookName; this.author = author; this.availableCopies = availableCopies;
    }
    public int getBookId() { return bookId; }
    public String getBookName() { return bookName; }
    public String getAuthor() { return author; }
    public int getAvailableCopies() { return availableCopies; }
}
