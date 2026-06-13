package Models;

public class User {
    private int userId;
    private String userName;
    private String role;

    public User(int userId, String userName, String role) {
        this.userId = userId;
        this.userName = userName;
        this.role = role;
    }

    public void display() {
        System.out.println("User ID: " + userId);
        System.out.println("User Name: " + userName);
        System.out.println("Role: " + role);
    }

    public String getRole() {
        return role;
    }
}