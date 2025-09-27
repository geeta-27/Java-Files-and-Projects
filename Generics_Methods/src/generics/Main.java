package generics;

public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Integer[]   intarray= {1,2,3,4,5};
		Double[]    doulearray= {1.1,2.2,3.3,4.4,5.5};
		Character[] chararray= {'H','E','L','L','O'};
		String[]    stringarray= {"BRO","BYE"};
		
//		displayArray(intarray);
//		displayArray(doulearray);
//		displayArray(chararray);
//		displayArray(stringarray);

		//First index of array[]
		System.out.println(getFirst(intarray));
		System.out.println(getFirst(doulearray));
		System.out.println(getFirst(chararray));
		System.out.println(getFirst(stringarray));
	}
//	public static void displayArray(Integer[] array) 
//	{
//		for(Integer x:array)
//		{
//			System.out.print(x+" ");
//		}
//		System.out.println();
//	}
//	public static void displayArray(Double[] array) 
//	{
//		for(Double x:array)
//		{
//			System.out.print(x+" ");
//		}
//		System.out.println();
//	}
//	public static void displayArray(Character[] array) 
//	{
//		for(Character x:array)
//		{
//			System.out.print(x+" ");
//		}
//		System.out.println();
//	}
//	public static void displayArray(String[] array) 
//	{
//		for(String x:array)
//		{
//			System.out.print(x+" ");
//		}
//		System.out.println();
//	}

	
	//Generic class
	
	public static <Thing> void displayArray(Thing[] array)
	{
		for(Thing x:array)
		{
			System.out.print(x+" ");
		}
		System.out.println();
	}
	
	//First index of array[]
	public static <Thing> Thing getFirst(Thing[] array)
	{
		return array[0];
	}
}
