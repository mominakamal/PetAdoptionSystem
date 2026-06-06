package model;

import java.io.FileWriter;
import java.io.IOException;

public class Pet {

    private String petName;
    private String type;

    public Pet(String petName, String type) {

        if (petName == null || petName.trim().isEmpty()) {
            throw new IllegalArgumentException("Pet name cannot be empty");
        }

        if (type == null || type.trim().isEmpty()) {
            throw new IllegalArgumentException("Pet type cannot be empty");
        }

        this.petName = petName;
        this.type = type;
    }

    public String getPetName() {
        return petName;
    }

    public String getType() {
        return type;
    }

    // Save Pet
    public void savePet() throws IOException {

        FileWriter fw = new FileWriter("data/pets.txt", true);

        fw.write(petName + "," + type + "\n");

        fw.close();
    }
}