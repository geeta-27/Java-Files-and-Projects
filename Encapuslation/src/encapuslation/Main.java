package encapuslation;

public class Main {
	public static void main(String[] args)
	{
		Car car=new Car("Chevrolt","Camaro",2021);
		
		car.setYear(2022);
		car.setMake("BMW");
		car.setModel("Crust");
		
		System.out.println(car.getMake());
		System.out.println(car.getModel());
		System.out.println(car.getYear());
	}

}
