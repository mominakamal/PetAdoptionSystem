package gui;

import javax.swing.*;
import java.awt.*;
import java.io.BufferedReader;
import java.io.FileReader;

public class ViewPetsFrame extends JFrame {

    public ViewPetsFrame() {

        setTitle("View Pets");
        setSize(400,300);
        setLocationRelativeTo(null);

        JTextArea area = new JTextArea();
        area.setEditable(false);

        try {

            BufferedReader br =
                    new BufferedReader(
                            new FileReader("data/pets.txt"));

            String line;

            while((line = br.readLine()) != null){

                area.append(line + "\n");
            }

            br.close();

        } catch (Exception e) {

            area.setText("No Pets Found");
        }

        add(new JScrollPane(area));

        setVisible(true);
    }
}