package model;

import java.io.FileWriter;
import java.io.IOException;

public class AdoptionRequest {
    private String username;
    private String petName;

    public AdoptionRequest(String username, String petName) {
        if (username == null || username.trim().isEmpty()) {
            throw new IllegalArgumentException("Username cannot be empty");
        }
        if (petName == null || petName.trim().isEmpty()) {
            throw new IllegalArgumentException("Pet name cannot be empty");
        }
        this.username = username.trim();
        this.petName  = petName.trim();
    }

    public String getUsername() { return username; }
    public String getPetName()  { return petName; }

    public void saveRequest() throws IOException {
        String[] paths = {"data/requests.txt", "../data/requests.txt"};
        for (String path : paths) {
            try {
                // FIX: petName mein pehle se "tommy (Dog)" format hai
                FileWriter fw = new FileWriter(path, true);
                fw.write(username + " adopted " + petName + "\n");
                fw.close();
                return;
            } catch (IOException e) {
                // agli path try karo
            }
        }
    }
}