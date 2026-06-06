package gui;

import model.UserService;

import javax.swing.*;
import java.awt.*;

public class DashboardFrame extends JFrame {

    public DashboardFrame(String username) {
        setTitle("Dashboard — Welcome, " + username);
        setSize(500, 250);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        JLabel roleLabel = new JLabel(
                "Logged in as: " + username +
                        (UserService.isAdmin(username) ? "  [Admin]" : "  [User]"),
                SwingConstants.CENTER);
        roleLabel.setFont(new Font("Arial", Font.ITALIC, 12));
        roleLabel.setForeground(Color.GRAY);
        add(roleLabel, BorderLayout.NORTH);

        JPanel panel = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 60));

        if (UserService.isAdmin(username)) {
            // Admin: sirf View Pets + Add Pet
            JButton viewPetBtn = new JButton("View Pets");
            JButton addPetBtn = new JButton("Add Pet");

            panel.add(viewPetBtn);
            panel.add(addPetBtn);
            viewPetBtn.addActionListener(e -> new ViewPetsFrame());
            addPetBtn.addActionListener(e -> new AddPetFrame());

        } else {
            // User: sirf View Pets + Adopt Pet
            JButton viewPetBtn = new JButton("View Pets");
            JButton requestBtn = new JButton("Adopt Pet");

            panel.add(viewPetBtn);
            panel.add(requestBtn);
            viewPetBtn.addActionListener(e -> new ViewPetsFrame());
            requestBtn.addActionListener(e -> new RequestFrame(username));
        }

        add(panel, BorderLayout.CENTER);
        setVisible(true);
    }

}