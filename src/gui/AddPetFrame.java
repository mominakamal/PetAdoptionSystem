package gui;

import model.Pet;

import javax.swing.*;
import java.awt.*;

public class AddPetFrame extends JFrame {

    public AddPetFrame() {

        setTitle("Add Pet");
        setSize(350,200);
        setLocationRelativeTo(null);
        setLayout(new GridLayout(3,2,10,10));

        JTextField petNameField = new JTextField();
        JTextField petTypeField = new JTextField();

        JButton addButton = new JButton("Add Pet");

        add(new JLabel("Pet Name"));
        add(petNameField);

        add(new JLabel("Pet Type"));
        add(petTypeField);

        add(new JLabel());
        add(addButton);

        addButton.addActionListener(e -> {

            try {

                Pet pet = new Pet(
                        petNameField.getText(),
                        petTypeField.getText()
                );

                pet.savePet();

                JOptionPane.showMessageDialog(this,
                        "Pet Added Successfully");

                petNameField.setText("");
                petTypeField.setText("");

            } catch (Exception ex) {

                JOptionPane.showMessageDialog(this,
                        ex.getMessage());
            }
        });

        setVisible(true);
    }
}