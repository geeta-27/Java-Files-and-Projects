package Nested;

import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String symbol="";
		int r, c;
		Scanner sc=new Scanner(System.in);
		r=sc.nextInt();
		c=sc.nextInt();
		System.out.println("Enter the sysmbol");
		symbol=sc.next();
		for(int i=0;i<r;i++)
		{
			for(int j=0;j<c;j++)
			{
				System.out.print(symbol);
			}
			System.out.println("");
		}

	}

}
