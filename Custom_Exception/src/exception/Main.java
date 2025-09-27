package exception;

import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("Enter your age:");
		Scanner sc=new Scanner(System.in);
		
		int age=sc.nextInt();
		try
		{
			checkAge(age);
		}
		catch(Exception e)
		{
			System.out.println("A problem is occured :"+e);
		}
	}
	static void checkAge( int age)throws AgeException
	{
		if(age<18)
		{
			throw new AgeException("\n"+"You must be 18+ to sign up!");
		}
		else
		{
			System.out.println("You are now signed up!");
		}
		
   }
}
