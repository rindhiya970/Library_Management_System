import models.*;
import services.Library;

public class Main {
    public static void main(String[] args) {


        User adminUser = new Admin("rindhi", 11);
        adminUser.displayRole();

        User student = new Student("rins", 01);
        student.displayRole();

            ((Admin) adminUser).addBook();



            ((Student) student).borrowBook();


        Library library = new Library();
        Admin admin = new Admin("rindhi", 11);
        admin.displayRole();

        Book book1 = new Book("Harry Potter", "JK Rowling", 101);
        Book book2 = new Book("Atomic Habits", "James Clear", 102);
        Book book3 = new Book("Rich Dad Poor Dad", "Robert Kiyosaki", 103);

        library.addBook(book1);
        library.addBook(book2);
        library.addBook(book3);
        System.out.println();
        library.borrowBook(102);

        System.out.println();
        library.displayBook();
        library.returnBook(102);

        System.out.println();
        library.displayBook();


     }
    }

