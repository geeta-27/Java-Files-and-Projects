package chaining;

public class Main {
	public static void main(String[] args)
	{
		//String name="";
		String name="bro     ";
//		name=name.concat("          Hello    ");
//		name=name.toUpperCase();
//		name=name.trim();
		
		name=name.concat("hello").toUpperCase().trim();
		System.out.println(name);
	}

}
