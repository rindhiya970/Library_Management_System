package models;

public class Admin extends User {
    public Admin(String name, int userId) {
        super(name, userId);
    }

    @Override
    public  void displayRole() {
        System.out.println("Role : Admin");
    }

    public  void addBook() {
        System.out.println(getName() + "is adding a book");
    }
}
