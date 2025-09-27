package methods;
//import java.util.*;
//public class Main {
//
//	public static void main(String[] args) {
//		// TODO Auto-generated method stub
//		
//		//W/O arguments and W/O return type;
//		hello();
//		hello();
//		hello();
//		hello();
//
//	}
//	static void hello() {
//		System.out.println("Hello");
//	}
//
//}



//With arguments and W/O return type;

//public class Main {
//
//	public static void main(String[] args) {
//		
//		String name="Bro";
//		hello(name);
//		
//	}
//	static void hello(String name) {
//		System.out.println("Hello "+name);
//	}
//}


//With arguments and with return type;

public class Main {

	public static void main(String[] args) {
		int x=3,y=4;
		int z=add(x,y);
		System.out.println("Sum is:"+z);
		
	}
	static int add(int x, int y) {
	int	z=x+y;
		return z;
	}
}