package inner;

public class Main {
	public static void main(String[] args)
	{
		Greeting greet= new Greeting() {
			@Override
			public void Welcome()
			{
				System.out.println("Yo Bro!");
			}
		};
		Greeting greet1=new Greeting();
		greet.Welcome();
		greet1.Welcome();
		
	}

}
