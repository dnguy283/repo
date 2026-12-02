/* Class: CMSC203 CRN 23011
 Program: Assignment #6
 Instructor: Huseyin Aygun
 Summary of Description: (Create a program that simulates a circus running.) 
 Due Date: 12/7/2026
 Integrity Pledge: I pledge that I have completed the programming assignment independently.
 I have not copied the code from a student or any source.
 Student: <Daniel Nguyen>
*/
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

public class HorseTestStudent
{
    @Test
    public void testConstructorAndGetters()
    {
        Horse animal = new Horse("Suzy", 3, "Horse", "Brown");
        assertEquals("Suzy", animal.getName());
        assertEquals(3, animal.getAge());
        assertTrue(animal.toString().contains("Brown"));
        assertTrue(animal.toString().contains("Species: Horse"));
    }

    @Test
    public void testEquals()
    {
        Horse animal1 = new Horse("Suzy", 3, "Horse", "Brown");
        Horse animal2 = new Horse("Suzy", 3, "Horse", "Brown");
        Horse animal3 = new Horse("Suzy", 4, "Horse", "Brown");
        assertTrue(animal1.equals(animal2));
        assertFalse(animal1.equals(animal3));
        assertFalse(animal1.equals(null));
    }

    @Test
    public void testSoundAndMove()
    {
        Horse animal = new Horse("Suzy", 3, "Horse", "Brown");
        PrintStream original = System.out;
        ByteArrayOutputStream output = new ByteArrayOutputStream();
        try
        {
            System.setOut(new PrintStream(output));
            animal.makeSound();
            animal.move();
            assertTrue(output.toString().contains("Neigh!"));
            assertTrue(output.toString().contains("Gallops."));
        }
        finally
        {
            System.setOut(original);
        }
    }
}
