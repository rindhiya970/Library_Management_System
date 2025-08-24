package services;
import models.Book;
import java.util.ArrayList;

public class Library {
    private ArrayList<Book> books = new ArrayList<>();

    public void addBook(Book book) {
        books.add(book);
        System.out.println("book added" + book.getTitle());
    }

    public void displayBook() {
        if(books.isEmpty()) {
            System.out.println("no books in the library");
            return;
        }
        System.out.println("books are there in library:");
        for(Book b : books) {
            System.out.println(b);
        }
    }

    public Book searchBook(int id) {
        for(Book b : books) {
            if (b.getBookId() == id) {
                return b;
            }
        }
        return null;
    }

    public void borrowBook(int id) {
        Book b = searchBook(id);
        if (b != null && b.isAvailable()) {
            b.setAvailable(false);
            System.out.println("you borrowed: " + b.getTitle());
        } else if (b != null) {
            System.out.println("book is not available");
        } else {
            System.out.println("books not found");
        }
    }

    public  void returnBook(int id) {
        Book b = searchBook(id);
        if(b != null && !b.isAvailable()) {
            b.setAvailable(true);
            System.out.println("you returned" + b.getTitle());
        } else if (b != null) {
            System.out.println("book was not borrowed");
        } else {
            System.out.println("book not found");
        }

    }


    public ArrayList<Book> getBooks() {
        return books;
    }
}

