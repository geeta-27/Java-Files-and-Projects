package overloading;
import java.util.*;
public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//int x=add(1,2,3,4);
		int z;
		Scanner sc=new Scanner(System.in);
		int x=sc.nextInt();
		int y=sc.nextInt();
		int a =sc.nextInt();
		int b=sc.nextInt();
		z=add(a,b,x,y);
		//double x=add(1.0,2.0,3.0,4.0);
		System.out.println(z);

	}
	static int add(int a, int b) {
		System.out.println("This is method overloading #1");
		return a+b;
	}
	static int add(int a, int b, int c) {
		System.out.println("This is method overloading #2");
		return a+b+c;
	}
	static int add(int a, int b,int c, int d) {
		System.out.println("This is method overloading #3");
		return a+b+c+d;
	}
	static double add(double a, double b) {
		System.out.println("This is method overloading #4");
		return a+b;
	}
	static double add(double a, double b, double c) {
		System.out.println("This is method overloading #5");
		return a+b+c;
	}
	static double add(double a, double b,double c, double d) {
		System.out.println("This is method overloading #6");
		return a+b+c+d;
	}

}
