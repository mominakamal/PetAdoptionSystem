package test;
import model.Pet;
import org.junit.Test;
import static org.junit.Assert.*;

public class PetTest {

    @Test
    public void testPetCreation() {
        Pet p = new Pet("Buddy", "Dog");

        assertEquals("Buddy", p.getPetName());
        assertEquals("Dog", p.getType());
    }

    @Test(expected = IllegalArgumentException.class)
    public void testEmptyPetName() {
        new Pet("", "Dog");
    }

    @Test(expected = IllegalArgumentException.class)
    public void testEmptyPetType() {
        new Pet("Buddy", "");
    }
}