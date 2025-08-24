package models;

public class Student extends User {
    public Student(String name, int userId) {
        super(name, userId);
    }

    @Override
    public void displayRole() {
        System.out.println("Role : Student");
    }

    public void borrowBook() {
        System.out.println(getName() + "has borrowing a book");
    }

}
