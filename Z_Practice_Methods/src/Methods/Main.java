package Methods;

import java.util.ArrayList;

public class Main {

	//private static int[] i;

	public static void main(String[] args) 
	{
//		// TODO Auto-generated method stub
//		String Greeting="Hello";
//		System.out.println(Greeting);
//		hello();
//	}
//	public static void hello() 
//	{
//		System.out.println("Greeting");
//	}
	
	
//	<!----------------------------------------------------------------------------->
	
	
//	{
//		ArrayList<String> ply=new ArrayList<>();
//		ply.add("Green");
//		ply.add("Everest");
//		print(ply);
//		
//		int a=10,b=40;
//		add(a,b);
//		
//		int[] arr= {1,6,4,8,4,9,7};
//		search(arr);
//		
//		String name="Munna";
//		Integer in=4321;
//		hey(name, in);
//	}
//
//	private static void print(ArrayList<String> ply) {
//		// TODO Auto-generated method stub
//		System.out.println(ply);
//		
//	}
//
//	private static void add(int a, int b) {
//		// TODO Auto-generated method stub
//		System.out.println(a+b);
//	}
//
//	private static void search(int[] arr) {
//		// TODO Auto-generated method stub
//		for(int i:arr)
//		System.out.print(i+" ");
//		
//	}
//
//	private static void hey(String name, Integer in) 
//	{
//		// TODO Auto-generated method stub
//		System.out.println("\n"+name);
//		System.out.println(in);
//		
//	}
	
	
//	<!--------------------------------------------------------------->
	
	
//	{
//		int[] arr= {1,2,3,4,5,6,7,8,9};
//		int[] s=joke(arr);
//		System.out.println(s);
//		
//		int a=40,b=80,z;
//		z=add(a,b);
//		System.out.println("\n"+z);
//	
//	}
//
//	private static int[] joke(int[] arr) {
//		// TODO Auto-generated method stub
//		
//		for(int i:arr);
//		{
//		    i=arr;//address printing....................
//		}
//		return arr;
//		
//	}
//
//	private static int add(int a, int b) {
//		// TODO Auto-generated method stub
//		int z=a+b;
//		return z;
		
		
		
//		<!------------------------------------------------------->
		
		//Method overloading
		
		int y=add(4,8);
		System.out.println(y);
		int x=add1(1,2,3);
		System.out.println(x);
	}

	private static int add1(int i, int j) {
		// TODO Auto-generated method stub
		System.out.println("This is another method overloading");
		return i+j;
	}

	private static int add(int a, int b) {
		// TODO Auto-generated method stub
		System.out.println("This method overloading");
		return a+b;
	}
	
	private static int add1(int a, int b, int c) {
		// TODO Auto-generated method stub
		System.out.println("This is method overloading of me!");
		return a+b+c;
	}

}
