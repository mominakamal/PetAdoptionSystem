package model;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;

public class UserService {

    // Admin credentials hardcoded — file se nahi aata
    private static final String ADMIN_USERNAME = "admin";
    private static final String ADMIN_PASSWORD = "admin1234";

    public static String login(String username, String password) {
        if (username == null || username.trim().isEmpty()) return null;
        if (password == null || password.isEmpty()) return null;

        // FIX: Admin pehle check hoga — file ki zaroorat nahi
        if (username.trim().equals(ADMIN_USERNAME) && password.equals(ADMIN_PASSWORD)) {
            return ADMIN_USERNAME;
        }

        // Regular users: users.txt se check
        String[] paths = {"data/users.txt", "../data/users.txt"};
        for (String path : paths) {
            File f = new File(path);
            if (!f.exists()) continue;
            try (BufferedReader br = new BufferedReader(new FileReader(f))) {
                String line;
                while ((line = br.readLine()) != null) {
                    line = line.trim();
                    if (line.isEmpty()) continue;
                    String[] parts = line.split(",", 2);
                    if (parts.length == 2) {
                        String savedUser = parts[0].trim();
                        String savedPass = parts[1].trim();
                        if (savedUser.equals(username.trim()) && savedPass.equals(password)) {
                            return savedUser;
                        }
                    }
                }
                return null; // file mili, match nahi
            } catch (IOException e) {
                // agli path try karo
            }
        }

        return null;
    }

    public static boolean isAdmin(String username) {
        return ADMIN_USERNAME.equalsIgnoreCase(username);
    }
}