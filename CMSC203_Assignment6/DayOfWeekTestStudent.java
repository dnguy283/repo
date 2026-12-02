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

public class DayOfWeekTestStudent
{
    @Test
    public void testWeekdayDiscounts()
    {
        assertEquals(0.10, DayOfWeek.MONDAY.getDiscount(), 0.001);
        assertEquals(0.10, DayOfWeek.TUESDAY.getDiscount(), 0.001);
        assertEquals(0.10, DayOfWeek.WEDNESDAY.getDiscount(), 0.001);
        assertEquals(0.10, DayOfWeek.THURSDAY.getDiscount(), 0.001);
        assertEquals(0.10, DayOfWeek.FRIDAY.getDiscount(), 0.001);
    }

    @Test
    public void testWeekendDiscounts()
    {
        assertEquals(0.0, DayOfWeek.SATURDAY.getDiscount(), 0.001);
        assertEquals(0.0, DayOfWeek.SUNDAY.getDiscount(), 0.001);
    }
}
