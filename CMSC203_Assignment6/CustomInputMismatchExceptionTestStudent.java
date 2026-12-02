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

public class CustomInputMismatchExceptionTestStudent
{
    @Test
    public void testExceptionMessage()
    {
        CustomInputMismatchException exception =
                new CustomInputMismatchException("Invalid Input");
        assertEquals("Invalid Input", exception.getMessage());
    }

    @Test
    public void testEmptyMessage()
    {
        CustomInputMismatchException exception =
                new CustomInputMismatchException("");
        assertEquals("", exception.getMessage());
    }
}
