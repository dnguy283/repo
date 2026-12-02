/* Class: CMSC203 CRN 23011
 Program: Assignment #6
 Instructor: Huseyin Aygun
 Summary of Description: (Create a program that simulates a circus running.) 
 Due Date: 12/7/2026
 Integrity Pledge: I pledge that I have completed the programming assignment independently.
 I have not copied the code from a student or any source.
 Student: <Daniel Nguyen>
*/
import java.util.Objects;

public class Dog implements Animal, Cloneable {
    // Instance variables
    private String name;
    private int age;
    protected String species;
    protected String color;

    // Constructor
    public Dog(String name, int age, String species, String color) {
        this.name = name;
        this.age = age;
        this.species = species;
        this.color = color;
    }

    @Override
	//move()
    public void move()
    {
    	System.out.println("Walks.");
    }
	
    @Override
	//makeSound()
    public void makeSound()
    {
    	System.out.println("Bark!");
    }

    @Override
	//getName()
    public String getName()
    {
    	return name;
    }
	
    @Override
	//getAge()
    public int getAge()
    {
    	return age;
    }
    
    @Override
	//clone()
    public Dog clone()
    {
    	return new Dog(name, age, species, color);
    }
    
    @Override
	//equals()
	// Check for reference equality
	// Check for null or different class
	// Compare fields for logical equality
    public boolean equals(Object object2)
    {
    	//check for reference equality
    	if(this == object2)
    	{
    		return true;
    	}
    	//check for null or different class
    	if(object2 == null || !(object2 instanceof Dog))
    	{
    		return false;
    	}
    	
    	//typecast to a dog object
    	Dog other = (Dog) object2;
    	
    	boolean status; 
    	if(name.equals(other.name) && age == other.age && species.equals(other.species) && color.equals(other.color))
    	{
    		status = true;
    	}
    	else
    	{
    		status = false;
    	}
    	return status;
    }

    @Override
	//toString() 
    public String toString() {
        return String.format("Name: %s\n"
        		+ "Age: %d\n"
        		+ "Species: %s\n"
        		+ "Color: %s\n", getName(), getAge(), species, color);    
    }   
}    
