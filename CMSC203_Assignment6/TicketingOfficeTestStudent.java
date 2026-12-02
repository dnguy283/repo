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

public class TicketingOfficeTestStudent
{
    @Test
    public void testConstructorAndGetters()
    {
        TicketingOffice building = new TicketingOffice("Yellow", 20.5, 10.0);
        assertEquals("Yellow", building.getColor());
        assertEquals(20.5, building.getLength(), 0.001);
        assertEquals(10.0, building.getWidth(), 0.001);
        assertEquals("Ticketing Office", building.getBuildingType());
        assertTrue(building.toString().contains("Yellow"));
    }

    @Test
    public void testSetters()
    {
        TicketingOffice building = new TicketingOffice("Yellow", 20, 10);
        building.setColor("Blue");
        building.setSize(30.5, 15.5);
        building.setBuildingType("New Ticketing Office");
        assertEquals("Blue", building.getColor());
        assertEquals(30.5, building.getLength(), 0.001);
        assertEquals(15.5, building.getWidth(), 0.001);
        assertEquals("New Ticketing Office", building.getBuildingType());
    }
}
