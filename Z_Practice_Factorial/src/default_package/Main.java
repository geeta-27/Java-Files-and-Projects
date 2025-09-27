package default_package;

import java.util.Scanner;

public class Main {
	public static void main(String[] args)
	{
		int n,i;
		long fv=1;
		Scanner sc = new Scanner(System.in);
		n=sc.nextInt();
		System.out.println("Enter the n value :"+n);
		for(i=1;i<n;++i)
		{
			fv=fv*i;
		}
		System.out.println(fv);
	}

}
