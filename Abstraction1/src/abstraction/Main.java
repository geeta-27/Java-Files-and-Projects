 package abstraction;

public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		//Vechicle v=new Vechicle();
		Car car=new Car("Sunny", "Mustang", 18, '@');
		System.out.println(car.toString());
		
		car.go();
	}

}