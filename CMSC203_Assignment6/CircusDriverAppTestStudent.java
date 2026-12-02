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
import java.io.ByteArrayInputStream;
import java.io.InputStream;

public class CircusDriverAppTestStudent
{
    @Test
    public void testExit()
    {
        String output = runProgram("11\n");
        assertTrue(output.contains("Goodbye!"));
    }

    @Test
    public void testInvalidInput()
    {
        String output = runProgram("abc\n11\n");
        assertTrue(output.contains("Invalid Input"));
        assertTrue(output.contains("Goodbye!"));
    }

    @Test
    public void testTicket()
    {
        String output = runProgram("4\n20\n6\n2\n2\n2\nn\n11\n");
        assertTrue(output.contains("Final Total Amount: $72.00"));
    }

    private String runProgram(String input)
    {
        InputStream originalIn = System.in;
        PrintStream originalOut = System.out;
        ByteArrayOutputStream output = new ByteArrayOutputStream();
        try
        {
            System.setIn(new ByteArrayInputStream(input.getBytes()));
            System.setOut(new PrintStream(output));
            CircusDriverApp.main(new String[0]);
            return output.toString();
        }
        finally
        {
            System.setIn(originalIn);
            System.setOut(originalOut);
        }
    }
}
