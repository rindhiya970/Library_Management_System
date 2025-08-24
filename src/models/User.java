package models;

public abstract class User {
    private String name;
    private  int userId;

    public User(String name, int userId) {
        this.name = name;
        this.userId = userId;
    }

    public String getName() {
        return  name;
    }

    public int getuserId() {
        return  userId;
    }

    public void setName(String name) {
        this.name = name;
    }

    public abstract void displayRole();

}
