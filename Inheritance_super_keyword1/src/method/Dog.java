package method;

public class Dog extends Animal {
	
	String name1;
	String breed;
	
	Dog(String name, String classes, int year, String name1, String breed)
	{
		super(name, classes, year);
		this.name1=name1;
		this.breed=breed;	
	}
	public String toString() 
	{
		return super.toString()+"\n"+name1+"\n"+breed;
	}
	
	void speak() {
		System.out.println("This dog is barking from since two days");
	}

}
