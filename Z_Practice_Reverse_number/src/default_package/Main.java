package default_package;

import java.util.Scanner;

public class Main {
	public static void main(String[] args) {
		int n,r,rev=0;
		Scanner sc=new Scanner(System.in);
		n=sc.nextInt();
		while(n!=0)
		{
			r=n%10;
			rev=(rev*10)+r;
			n=n/10;
		}
		System.out.println("Reversed number is :"+rev);
		
	}

}
