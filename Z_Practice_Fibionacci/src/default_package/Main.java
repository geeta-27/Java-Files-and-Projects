package default_package;

import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int i,n, f1=0,f2=1,f3=1;
		Scanner sc = new Scanner(System.in);
		n=sc.nextInt();
		System.out.println("Enter the n value :");
		for(i=0;i<n;i++)
		{
			f3=f1+f2;
			f1=f2;
			f2=f3;
			System.out.println(f1);
//			System.out.println(f2);
//			System.out.println(f3);
		}

	}

}
