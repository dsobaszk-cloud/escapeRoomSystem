package model;

import java.util.ArrayList;
import java.util.List;

public class AccountModel {
    private static AccountModel instance;

    private AccountModel() {}

    public static AccountModel getInstance() {
        if (instance == null) {
            instance = new AccountModel();
        }
        return instance;
    }

    private List<User> users = new ArrayList<>();

    public void addUser(User user) {
        users.add(user);
    }

    public User findUser(String email, String Password) {
        for (User u : users) {
            if (u.getEmail().equals(email) && u.checkPassword(Password)) {
                return u;
            }
        }

        return null;
    }
}
