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

public class ClerkTestStudent
{
    @Test
    public void testConstructorAndGetters()
    {
        Clerk person = new Clerk("Clark", 18, 0, "Accountant");
        assertEquals("Clark", person.getName());
        assertEquals(18, person.getAge());
        assertEquals(0, person.getYearsWorked());
        assertEquals("Accountant", person.getJob());
        assertTrue(person.toString().contains("Accountant"));
    }

    @Test
    public void testDifferentPerson()
    {
        Clerk person = new Clerk("Sam", 30, 1, "Assistant");
        assertEquals("Sam", person.getName());
        assertEquals(1, person.getYearsWorked());
        assertEquals("Assistant", person.getJob());
    }
}
