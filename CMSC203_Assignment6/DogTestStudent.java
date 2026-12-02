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

public class DogTestStudent
{
    @Test
    public void testConstructorAndGetters()
    {
        Dog animal = new Dog("Dobby", 6, "Dog", "Brown");
        assertEquals("Dobby", animal.getName());
        assertEquals(6, animal.getAge());
        assertTrue(animal.toString().contains("Brown"));
        assertTrue(animal.toString().contains("Species: Dog"));
    }

    @Test
    public void testEquals()
    {
        Dog animal1 = new Dog("Dobby", 6, "Dog", "Brown");
        Dog animal2 = new Dog("Dobby", 6, "Dog", "Brown");
        Dog animal3 = new Dog("Dobby", 7, "Dog", "Brown");
        assertTrue(animal1.equals(animal2));
        assertFalse(animal1.equals(animal3));
        assertFalse(animal1.equals(null));
    }

    @Test
    public void testSoundAndMove()
    {
        Dog animal = new Dog("Dobby", 6, "Dog", "Brown");
        PrintStream original = System.out;
        ByteArrayOutputStream output = new ByteArrayOutputStream();
        try
        {
            System.setOut(new PrintStream(output));
            animal.makeSound();
            animal.move();
            assertTrue(output.toString().contains("Bark!"));
            assertTrue(output.toString().contains("Walks."));
        }
        finally
        {
            System.setOut(original);
        }
    }

    @Test
    public void testClone() throws Exception
    {
        Dog dog = new Dog("Dobby", 6, "Dog", "Brown");
        Dog copy = dog.clone();
        assertEquals(dog, copy);
        assertNotSame(dog, copy);
    }
}
