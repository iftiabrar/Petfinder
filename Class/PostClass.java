package Class;
import java.lang.*;
import java.util.*;
import java.io.*;
import Frame.*;

public class PostClass
{
	private String Category;
	FileWriter fwrite;
	private String Breed, Age, Des;
	File file;
	Scanner sc;
	
	
	
	public PostClass (String Category, String Breed, String Age, String Des)
	{
		this.Category = Category;
		this.Breed = Breed;
		this.Age = Age;
		this.Des = Des;
	}
	
	
	public String getCategory  () {return Category;}
	public String getBreed () {return Breed;}
	public String getAge () {return Age;}
	public String getDes() {return Des;}
	
	public void addPet() 
	{
        String fileName = "";

        switch (Category) 
		{
            case "Dog.":
                fileName = "./Dog.txt";
                break;
            case "Cat.":
                fileName = "./Cat.txt";
                break;
            case "Rabbit.":
                fileName = "./Rabbit.txt";
                break;
            case "Goldfish.":
                fileName = "./Goldfish.txt";
                break;
            case "Bird.":
                fileName = "./Bird.txt";
                break;
            default:
                System.out.println("Unknown category: " + Category);
                return;
        }

        try 
		{
            File file = new File(fileName);
            file.createNewFile(); 

            try (FileWriter fwrite = new FileWriter(file)) 
			{
                fwrite.write(getCategory() + "\t");
                fwrite.write(getBreed() + "\t");
                fwrite.write(getAge() + "\t");
                fwrite.write(getDes() + "\n");
            }
        }

		catch (IOException ioe) 
		{
            ioe.printStackTrace();
        }
    }
	
}