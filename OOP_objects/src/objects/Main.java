package objects;

public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		car mycar1=new car();
		car mycar2=new car();
		
		System.out.println(mycar1.model);
		System.out.println(mycar1.make);
		System.out.println(mycar1.year);
		System.out.println(mycar1.color);
		System.out.println();
		System.out.println(mycar2.model);
		System.out.println(mycar2.make);
		System.out.println();
		
		mycar1.drive();
		mycar1.brake();

	}

}
