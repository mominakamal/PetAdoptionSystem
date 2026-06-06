package test;
import model.User;
import org.junit.Test;

import static org.junit.Assert.*;

public class UserTest {

    @Test
    public void testUserCreation() {
        User u = new User("ali", "1234");

        assertEquals("ali", u.getUsername());
        assertEquals("1234", u.getPassword());
    }

    @Test(expected = IllegalArgumentException.class)
    public void testEmptyUsername() {
        new User("", "1234");
    }

    @Test(expected = IllegalArgumentException.class)
    public void testEmptyPassword() {
        new User("ali", "");
    }
}