package handling;
import java.util.*;
import java.util.InputMismatchException;
public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		try {
		System.out.println("Enter the whole number x: ");
		int x=sc.nextInt();
		System.out.println("Enter the whole nuber y: ");
		int y=sc.nextInt();
		int z=x/y;
		System.out.println("Result : "+z);
		}
		catch(ArithmeticException e) {
			System.out.println("You can't divide by zero! IDIOT!");
		}
		catch(InputMismatchException e) {
			System.out.println("PLEASE ENTER A NUMBER OMFG!!!!");
		}
		catch(Exception e) {
			System.out.println("Something went wrong!");
		}
		finally
		{
			sc.close();
		}

	}

}
