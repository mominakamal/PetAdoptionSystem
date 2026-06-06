package gui;

import model.UserService;

import javax.swing.*;
import java.awt.*;
import java.io.File;

public class LoginFrame extends JFrame {

    public LoginFrame() {
        setTitle("Pet Adoption System - Login");
        setSize(350, 200);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new GridLayout(3, 2, 10, 10));

        JTextField     usernameField = new JTextField();
        JPasswordField passwordField = new JPasswordField();
        JButton loginButton    = new JButton("Login");
        JButton registerButton = new JButton("Register");

        add(new JLabel("Username")); add(usernameField);
        add(new JLabel("Password")); add(passwordField);
        add(loginButton);            add(registerButton);

        loginButton.addActionListener(e -> {
            String username = usernameField.getText().trim();
            String password = new String(passwordField.getPassword());

            if (username.isEmpty() || password.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Fill all fields",
                        "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            String loggedInUser = UserService.login(username, password);

            if (loggedInUser != null) {
                new DashboardFrame(loggedInUser);
                dispose();
            } else {
                // FIX: clear error — register first
                JOptionPane.showMessageDialog(this,
                        "you are not rejistered only rejistered users can login\n\n"
                                ,
                        "Login Failed",
                        JOptionPane.ERROR_MESSAGE);
                passwordField.setText("");
            }
        });

        registerButton.addActionListener(e -> new RegisterFrame());

        // DEBUG: console mein print hoga kahan se run ho raha hai
        System.out.println("Working directory: " + new File(".").getAbsolutePath());
        System.out.println("users.txt exists at 'data/users.txt': " + new File("data/users.txt").exists());

        setVisible(true);
    }
}
