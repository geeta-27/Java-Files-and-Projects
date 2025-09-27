package method;

public class Animal {
	
	String name;
	String classes;
	int year;
	Animal(String name, String classes, int year)
	{
		this.name=name;
		this.classes=classes;
		this.year=year;
	}
	
	public String toString() 
	{
		return name+"\n"+classes+"\n"+year;
	}
	void speak() 
	{
		System.out.println("This animal is Speaking!");
	}

}
