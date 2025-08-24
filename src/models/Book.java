package models;

public class Book {
    private String title;
    private String author;
    private final int bookId;
    private boolean isAvailable;

    public Book(String title, String author, int bookId) {
        this.title = title;
        this.author = author;
        this.bookId = bookId;
        this.isAvailable = true;
    }

    public String getTitle() {
        return author;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public int getBookId() {
        return bookId;
    }

    public boolean isAvailable() {
        return isAvailable;
    }

    public void setAvailable(boolean isAvailable) {
        this.isAvailable = isAvailable;
    }

    @Override
    public  String toString() {
        return  bookId + " | " + title + "by" + author + " | " + (isAvailable ? "Available" : "Not Available");

    }

}
