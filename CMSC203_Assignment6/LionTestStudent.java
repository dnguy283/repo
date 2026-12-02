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

public class LionTestStudent
{
    @Test
    public void testConstructorAndGetters()
    {
        Lion animal = new Lion("Lilly", 4, "Lion", "White");
        assertEquals("Lilly", animal.getName());
        assertEquals(4, animal.getAge());
        assertTrue(animal.toString().contains("White"));
        assertTrue(animal.toString().contains("Species: Lion"));
    }

    @Test
    public void testEquals()
    {
        Lion animal1 = new Lion("Lilly", 4, "Lion", "White");
        Lion animal2 = new Lion("Lilly", 4, "Lion", "White");
        Lion animal3 = new Lion("Lilly", 5, "Lion", "White");
        assertTrue(animal1.equals(animal2));
        assertFalse(animal1.equals(animal3));
        assertFalse(animal1.equals(null));
    }

    @Test
    public void testSoundAndMove()
    {
        Lion animal = new Lion("Lilly", 4, "Lion", "White");
        PrintStream original = System.out;
        ByteArrayOutputStream output = new ByteArrayOutputStream();
        try
        {
            System.setOut(new PrintStream(output));
            animal.makeSound();
            animal.move();
            assertTrue(output.toString().contains("Roar!"));
            assertTrue(output.toString().contains("Jumps."));
        }
        finally
        {
            System.setOut(original);
        }
    }
}
