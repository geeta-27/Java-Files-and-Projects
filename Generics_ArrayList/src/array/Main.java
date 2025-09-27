package array;


public class Main {
	public static void main(String[] args) {
		
		MyGenericClass <Integer> myInt =new MyGenericClass(1);
		MyGenericClass <Double> myDouble=new MyGenericClass(2.1);
		MyGenericClass <Character> myChar=new MyGenericClass('A');
		MyGenericClass <String> myString=new MyGenericClass("Bro");
		
		System.out.println(myInt.getvalue());
		System.out.println(myDouble.getvalue());
		System.out.println(myChar.getvalue());
		System.out.println(myString.getvalue());
		
	}

}
