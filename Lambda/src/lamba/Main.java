package lamba;

public class Main {
	public static void main(String[] args) {
		String name="Bro";
		char symbol='!';
		
		myInterface my=(x,y) -> { System.out.println("Hello world!");
		System.out.println("Hello "+x+y);	
		};
		myInterface my1=(x,y)->{System.out.println("Do you have "+x+y);};
		
		my.message(name, symbol);
		my1.message(name, symbol);
		
		MyFrame myFrame=new MyFrame();
	}

}
