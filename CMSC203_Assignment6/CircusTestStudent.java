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

public class CircusTestStudent
{
    @Test
    public void testAddAnimal()
    {
        Circus circus = new Circus();
        Dog dog = new Dog("Dobby", 6, "Dog", "Brown");
        assertEquals(0, circus.getAnimals().size());
        circus.addAnimal(dog);
        assertEquals(1, circus.getAnimals().size());
        assertEquals(dog, circus.getAnimals().get(0));
    }

    @Test
    public void testSortAnimalsByAge()
    {
        Circus circus = new Circus();
        circus.addAnimal(new Dog("Dobby", 6, "Dog", "Brown"));
        circus.addAnimal(new Bird("Tweety", 2, "Bird", "White"));
        circus.sortAnimalsByAge();
        assertEquals(2, circus.getAnimals().get(0).getAge());
        assertEquals(6, circus.getAnimals().get(1).getAge());
    }

    @Test
    public void testSortAnimalsByName()
    {
        Circus circus = new Circus();
        circus.addAnimal(new Bird("Tweety", 2, "Bird", "White"));
        circus.addAnimal(new Dog("Dobby", 6, "Dog", "Brown"));
        circus.sortAnimalsByName();
        assertEquals("Dobby", circus.getAnimals().get(0).getName());
        assertEquals("Tweety", circus.getAnimals().get(1).getName());
    }

    @Test
    public void testAddAndDisplay()
    {
        Circus circus = new Circus();
        circus.addAnimal(new Dog("Dobby", 6, "Dog", "Brown"));
        circus.addPerson(new Clerk("Clark", 18, 2, "Accountant"));
        circus.addBuilding(new Arena("Yellow", 20, 10));
        PrintStream original = System.out;
        ByteArrayOutputStream output = new ByteArrayOutputStream();
        try
        {
            System.setOut(new PrintStream(output));
            circus.displayAllAnimals();
            circus.displayAllPersons();
            circus.displayAllBuildings();
            assertTrue(output.toString().contains("Dobby"));
            assertTrue(output.toString().contains("Clark"));
            assertTrue(output.toString().contains("Yellow"));
        }
        finally
        {
            System.setOut(original);
        }
    }

    @Test
    public void testSearchAnimalByName()
    {
        Circus circus = new Circus();
        circus.addAnimal(new Dog("Dobby", 6, "Dog", "Brown"));
        PrintStream original = System.out;
        ByteArrayOutputStream output = new ByteArrayOutputStream();
        try
        {
            System.setOut(new PrintStream(output));
            circus.searchAnimalByName("Dobby");
            assertTrue(output.toString().contains("Animal found:"));
            output.reset();
            circus.searchAnimalByName("Missing");
            assertFalse(output.toString().contains("Animal found:"));
        }
        finally
        {
            System.setOut(original);
        }
    }
}
