package hashmap;


public class Main {
	public static void main(String[] args) {
		
		MyGenericClass <Integer, Integer> myInt =new MyGenericClass(1,2);
		MyGenericClass <Double, Double> myDouble=new MyGenericClass(2.1,4.5);
//		MyGenericClass <Character, Character> myChar=new MyGenericClass('A','K');
//		MyGenericClass <String, String> myString=new MyGenericClass("Bro","Bye");
		
		System.out.println(myInt.getvalue());
		System.out.println(myDouble.getvalue());
//		System.out.println(myChar.getvalue());
//		System.out.println(myString.getvalue());
		
	}

}
