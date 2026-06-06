package test;
import model.AdoptionRequest;
import org.junit.Test;
import static org.junit.Assert.*;

public class AdoptionRequestTest {

    @Test
    public void testRequestCreation() {
        AdoptionRequest r = new AdoptionRequest("ali", "Buddy");

        assertEquals("ali", r.getUsername());
        assertEquals("Buddy", r.getPetName());
    }

    @Test(expected = IllegalArgumentException.class)
    public void testEmptyUsername() {
        new AdoptionRequest("", "Buddy");
    }

    @Test(expected = IllegalArgumentException.class)
    public void testEmptyPetName() {
        new AdoptionRequest("ali", "");
    }
}