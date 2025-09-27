package with;

public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		MyGenericClass myInt =new MyGenericClass(1);
		MyGenericClass myDouble =new MyGenericClass(2.1);
		MyGenericClass myChar =new MyGenericClass('A');
		MyGenericClass myString =new MyGenericClass("Bro");
		
		System.out.println(myInt.getvalue());
		System.out.println(myDouble.getvalue());
		System.out.println(myChar.getvalue());
		System.out.println(myString.getvalue());
		
	}

}
