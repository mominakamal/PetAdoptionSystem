package test;

import model.UserService;
import org.junit.Test;
import static org.junit.Assert.*;

public class UserServiceTest {

    // ── Admin Tests ───────────────────────────────────────────────────────────

    @Test
    public void testAdminLoginSuccess() {
        // Admin sahi username aur password se login kare
        String result = UserService.login("admin", "admin1234");
        assertEquals("admin", result);
    }

    @Test
    public void testAdminWrongPassword() {
        // Admin galat password se login kare — fail hona chahiye
        String result = UserService.login("admin", "wrongpass");
        assertNull(result);
    }

    @Test
    public void testAdminWrongUsername() {
        // Galat username se login — fail hona chahiye
        String result = UserService.login("administrator", "admin1234");
        assertNull(result);
    }

    // ── isAdmin Tests ─────────────────────────────────────────────────────────

    @Test
    public void testIsAdminTrue() {
        // "admin" ko admin hona chahiye
        assertTrue(UserService.isAdmin("admin"));
    }

    @Test
    public void testIsAdminFalse() {
        // Regular user admin nahi hota
        assertFalse(UserService.isAdmin("ali"));
    }

    @Test
    public void testIsAdminCaseInsensitive() {
        // "ADMIN" ya "Admin" bhi admin hi hai
        assertTrue(UserService.isAdmin("ADMIN"));
        assertTrue(UserService.isAdmin("Admin"));
    }

    // ── Empty Input Tests ─────────────────────────────────────────────────────

    @Test
    public void testLoginEmptyUsername() {
        // Empty username — null return hona chahiye
        String result = UserService.login("", "admin1234");
        assertNull(result);
    }

    @Test
    public void testLoginEmptyPassword() {
        // Empty password — null return hona chahiye
        String result = UserService.login("admin", "");
        assertNull(result);
    }

    @Test
    public void testLoginNullUsername() {
        // Null username — null return hona chahiye
        String result = UserService.login(null, "admin1234");
        assertNull(result);
    }

    @Test
    public void testLoginNullPassword() {
        // Null password — null return hona chahiye
        String result = UserService.login("admin", null);
        assertNull(result);
    }

    // ── Unregistered User Test ────────────────────────────────────────────────

    @Test
    public void testUnregisteredUserLoginFails() {
        // Koi random user jo registered nahi — login fail hona chahiye
        String result = UserService.login("mozz", "12345678");
        assertNull(result);
    }
}