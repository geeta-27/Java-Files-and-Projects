package default_package;

import java.util.Scanner;

public class Main {
	public static void main(String[] args)
	{
		int n,r,temp=0,rev=0;
		Scanner sc=new Scanner(System.in);
		n=sc.nextInt();
		temp=n;
		while(n!=0)
		{
			r=n%10;
			rev=(rev*10)+r;
			n=n/10;
		}
		if(temp==rev)
		{
			System.out.println("Palindrome number is :"+rev);
		}
		else
		{
			System.out.println("Not a Palindrome number is :"+rev);
		}
	}

}
