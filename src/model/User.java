package model;

import java.io.FileWriter;
import java.io.IOException;

public class User {
    private String username;
    private String password;

    public User(String username, String password) {
        if (username == null || username.trim().isEmpty()) {
            throw new IllegalArgumentException("Username cannot be empty");
        }
        if (password == null || password.isEmpty()) {
            throw new IllegalArgumentException("Password cannot be empty");
        }
        // FIX: minimum 8 characters
        if (password.length() < 8) {
            throw new IllegalArgumentException("Password must be at least 8 characters");
        }
        this.username = username.trim();
        this.password = password;
    }

    public String getUsername() { return username; }
    public String getPassword() { return password; }

    public void saveUser() throws IOException {
        FileWriter fw = new FileWriter("data/users.txt", true);
        fw.write(username + "," + password + "\n");
        fw.close();
    }
}
