package abstraction;

public class Car extends Vechicle{

	String name;
	String model;
	Integer year;
	Character symbol;
	
	Car(String name, String model, Integer year, Character symbol)
	{
		this.name=name;
		this.model=model;
		this.year=year;
		this.symbol=symbol;	
	}
	
	public String toString() {
		return name+"\n"+model+"\n"+year+"\n"+symbol;
	}
	
	@Override
	void go() {
		// TODO Auto-generated method stub
		System.out.println("This vechicle is driving some one!");
		
	}

}
