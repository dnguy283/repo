/* Class: CMSC203 CRN 23011
 Program: Assignment #6
 Instructor: Huseyin Aygun
 Summary of Description: (Create a program that simulates a circus running.) 
 Due Date: 12/7/2026
 Integrity Pledge: I pledge that I have completed the programming assignment independently.
 I have not copied the code from a student or any source.
 Student: <Daniel Nguyen>
*/
public class Clerk extends Person {
    private String job;

    public Clerk(String name, int age, int yearsWorked, String job) {
       super(name, age, yearsWorked);
       this.job = job;
    }

    public String getJob() {
       return job;
    }

    
    @Override
    public String toString() {
        return String.format("Name: %s\n"
        		+ "Age: %d\n"
        		+ "Years Worked: %d\n"
        		+ "Job: %s", getName(), getAge(), getYearsWorked(), getJob());      
    }   
     
}
