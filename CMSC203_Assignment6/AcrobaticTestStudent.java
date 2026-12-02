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

public class AcrobaticTestStudent
{
    @Test
    public void testConstructorAndGetters()
    {
        Acrobatic person = new Acrobatic("Alex", 25, 5, "Performer");
        assertEquals("Alex", person.getName());
        assertEquals(25, person.getAge());
        assertEquals(5, person.getYearsWorked());
        assertEquals("Performer", person.getJob());
        assertTrue(person.toString().contains("Performer"));
    }

    @Test
    public void testDifferentPerson()
    {
        Acrobatic person = new Acrobatic("Sam", 30, 1, "Assistant");
        assertEquals("Sam", person.getName());
        assertEquals(1, person.getYearsWorked());
        assertEquals("Assistant", person.getJob());
    }
}
