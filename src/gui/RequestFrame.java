package gui;

import model.AdoptionRequest;

import javax.swing.*;
import java.awt.*;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.util.ArrayList;
import java.util.List;

public class RequestFrame extends JFrame {

    public RequestFrame(String loggedInUsername) {
        setTitle("Adopt a Pet");
        setSize(350, 200);
        setLocationRelativeTo(null);
        setLayout(new GridLayout(3, 2, 10, 10));

        JLabel usernameDisplay = new JLabel(loggedInUsername);
        usernameDisplay.setFont(new Font("Arial", Font.BOLD, 13));

        JComboBox<String> petDropdown = new JComboBox<>();
        List<String> availablePets = loadPetsFromFile();

        if (availablePets.isEmpty()) {
            petDropdown.addItem("-- No pets available --");
        } else {
            for (String pet : availablePets) {
                petDropdown.addItem(pet);
            }
        }

        JButton adoptButton = new JButton("Adopt");

        add(new JLabel("Username:")); add(usernameDisplay);
        add(new JLabel("Pet Name:")); add(petDropdown);
        add(new JLabel());            add(adoptButton);

        adoptButton.addActionListener(e -> {
            String selected = (String) petDropdown.getSelectedItem();
            if (selected == null || selected.startsWith("-- No")) {
                JOptionPane.showMessageDialog(this,
                        "Koi pet available nahi hai abhi.",
                        "Not Available", JOptionPane.WARNING_MESSAGE);
                return;
            }
            try {
                AdoptionRequest request = new AdoptionRequest(loggedInUsername, selected);
                request.saveRequest();
                JOptionPane.showMessageDialog(this, "Request Submitted Successfully!");
                dispose();
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage(),
                        "Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        setVisible(true);
    }

    private List<String> loadPetsFromFile() {
        List<String> pets = new ArrayList<>();
        String[] paths = {"data/pets.txt", "../data/pets.txt"};
        for (String path : paths) {
            File f = new File(path);
            if (!f.exists()) continue;
            try (BufferedReader br = new BufferedReader(new FileReader(f))) {
                String line;
                while ((line = br.readLine()) != null) {
                    line = line.trim();
                    if (!line.isEmpty()) {
                        String[] parts = line.split(",", 2);
                        if (parts.length == 2) {
                            pets.add(parts[0].trim() + " (" + parts[1].trim() + ")");
                        } else {
                            pets.add(parts[0].trim());
                        }
                    }
                }
                return pets;
            } catch (Exception e) {
                // agli path try karo
            }
        }
        return pets;
    }
}