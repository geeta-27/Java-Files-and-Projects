package default_package;

import java.util.Scanner;

public class Main {
	public static void main(String[] args) {
		
		int i,n,count=0;
		Scanner sc=new Scanner(System.in);
		n=sc.nextInt();
		System.out.println("Enter n value :"+n);
		for(i=1;i<=n;i++)
		{
			if(n%i==0)
				count++;
		}
		if(count==2)
		{
			System.out.println("Prime number");
		}
		else
		{
			System.out.println("Not a Prime number");
		}
	}

}
