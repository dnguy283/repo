/* Class: CMSC203 CRN 23011
 Program: Assignment #6
 Instructor: Huseyin Aygun
 Summary of Description: (Create a program that simulates a circus running.) 
 Due Date: 12/7/2026
 Integrity Pledge: I pledge that I have completed the programming assignment independently.
 I have not copied the code from a student or any source.
 Student: <Daniel Nguyen>
*/
import java.util.InputMismatchException;

// Custom exception class for input mismatches
public class CustomInputMismatchException extends Exception
{
	public CustomInputMismatchException(String s)
	{
		super(s);
	}
}