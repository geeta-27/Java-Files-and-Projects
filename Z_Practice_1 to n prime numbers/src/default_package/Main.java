package default_package;

import java.util.Scanner;

public class Main {
	public static void main(String[] args) {
		int i, j, n, count;
		Scanner sc = new Scanner(System.in);
		n = sc.nextInt();

		for (i = 2; i <= n; i++) 
		{ 
			count=0;
			for (j = 1; j <= i; j++) 
			{  
				if (i % j == 0) 
				{
					count++;
				}
			}
			if (count == 2) 
			{ 
				System.out.println(i + " is a Prime number");
			}
		}
	}
}
