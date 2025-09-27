package printf_method;

public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		boolean myBoolean=true;
		char myChar='@';
		String myString="Bro";
		int myInt=40;
		double myDouble=1000;
		
		System.out.printf("%b\n",myBoolean);
		System.out.printf("%c\n",myChar);
		System.out.printf("%s\n",myString);
		System.out.printf("%d\n",myInt);
		System.out.printf("%f\n",myDouble);
		
		//Width
		System.out.printf("\nHello %10s\n",myString);
		
		//Precision
		System.out.printf("\nYou have this much money %.2f\n",myDouble);
		
		//flags
		System.out.printf("\nYou have this much money %,f",myDouble);

	}

}
