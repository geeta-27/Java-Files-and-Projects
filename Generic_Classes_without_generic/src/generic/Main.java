package generic;

public class Main {
	public static void main(String[] args)
	{
		MyInteger myInt =new MyInteger(1);
		MyDouble myDouble =new MyDouble(2.1);
		MyCharacter myChar =new MyCharacter('A');
		MyString myString =new MyString("Bro");
		
		System.out.println(myInt.getvalue());
		System.out.println(myDouble.getvalue());
		System.out.println(myChar.getvalue());
		System.out.println(myString.getvalue());
		
	}

}
