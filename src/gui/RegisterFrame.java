package gui;

import model.User;

import javax.swing.*;
import java.awt.*;

public class RegisterFrame extends JFrame {

    public RegisterFrame() {

        setTitle("Register");
        setSize(350,200);
        setLocationRelativeTo(null);
        setLayout(new GridLayout(3,2,10,10));

        JTextField usernameField = new JTextField();
        JPasswordField passwordField = new JPasswordField();

        JButton registerButton = new JButton("Register");

        add(new JLabel("Username"));
        add(usernameField);

        add(new JLabel("Password"));
        add(passwordField);

        add(new JLabel());
        add(registerButton);

        registerButton.addActionListener(e -> {

            try {

                User user = new User(
                        usernameField.getText(),
                        new String(passwordField.getPassword())
                );

                user.saveUser();

                JOptionPane.showMessageDialog(this,
                        "User Registered Successfully");

                dispose();

            } catch (Exception ex) {

                JOptionPane.showMessageDialog(this,
                        ex.getMessage());
            }
        });

        setVisible(true);
    }
}