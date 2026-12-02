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

public class BirdTestStudent
{
    @Test
    public void testConstructorAndGetters()
    {
        Bird animal = new Bird("Tweety", 2, "Bird", "White");
        assertEquals("Tweety", animal.getName());
        assertEquals(2, animal.getAge());
        assertTrue(animal.toString().contains("White"));
        assertTrue(animal.toString().contains("Species: Bird"));
    }

    @Test
    public void testEquals()
    {
        Bird animal1 = new Bird("Tweety", 2, "Bird", "White");
        Bird animal2 = new Bird("Tweety", 2, "Bird", "White");
        Bird animal3 = new Bird("Tweety", 3, "Bird", "White");
        assertTrue(animal1.equals(animal2));
        assertFalse(animal1.equals(animal3));
        assertFalse(animal1.equals(null));
    }

    @Test
    public void testSoundAndMove()
    {
        Bird animal = new Bird("Tweety", 2, "Bird", "White");
        PrintStream original = System.out;
        ByteArrayOutputStream output = new ByteArrayOutputStream();
        try
        {
            System.setOut(new PrintStream(output));
            animal.makeSound();
            animal.move();
            assertTrue(output.toString().contains("Tweet!"));
            assertTrue(output.toString().contains("Flies."));
        }
        finally
        {
            System.setOut(original);
        }
    }
}
