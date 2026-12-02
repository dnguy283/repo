/* Class: CMSC203 CRN 23011
 Program: Assignment #6
 Instructor: Huseyin Aygun
 Summary of Description: (Create a program that simulates a circus running.) 
 Due Date: 12/7/2026
 Integrity Pledge: I pledge that I have completed the programming assignment independently.
 I have not copied the code from a student or any source.
 Student: <Daniel Nguyen>
*/
public class TicketingOffice implements Building {
	//instance variables
    private String color;
    private double length;
    private double width;
    private String buildingType;

    //constructor
    public TicketingOffice(String color, double length, double width) {
        this.color = color;
        this.length = length;
        this.width = width;
        this.buildingType = "Ticketing Office";
    }

    @Override
	//setSize()
    public void setSize(double l, double w)
    {
    	length = l;
    	width= w;
    }

    @Override
	//getLength()
    public double getLength()
    {
    	return length;
    }

    @Override
	//getWidth()
    public double getWidth()
    {
    	return width;
    } 

    @Override
	//setColor()
    public void setColor(String c)
    {
    	color = c;
    }

    @Override
	//getColor()
    public String getColor()
    {
    	return color;
    }

    @Override
	//setBuildingType()
    public void setBuildingType(String b)
    {
    	buildingType = b;
    }

    @Override
	//getBuildingType()
    public String getBuildingType()
    {
    	return buildingType;
    }

    @Override
	//toString()
    public String toString() {
        return String.format("Building Type: %s\n"
        		+ "Color: %s\n"
        		+ "Size: %.1f x %.1f\n", buildingType, color, length, width);
    }
}
