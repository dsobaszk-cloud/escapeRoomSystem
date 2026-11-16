package model;

public class User {
    private String email;
    private String name;
    private String password;

    public User(String email, String name, String password) {
        this.email = email;
        this.name = name;
        this.password = password;
    }

    public boolean checkPassword(String attempt) {
        return password.equals(attempt);
    }

    public String getEmail() { return email; }
    public String getName() { return name; }
}
