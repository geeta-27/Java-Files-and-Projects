package scanner_class;

import java.util.Scanner;
import java.util.Arrays;
public class main {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the size of integers ");
		int size= sc.nextInt();
		int[] arr=new int[size];
		
		for( int i=0;i<arr.length;i++)
		{
			System.out.print("Elements"+(i+1)+" : ");
			arr[i]=sc.nextInt();
		}
		System.out.println("Entered elements are"+Arrays.toString(arr));
		
		sc.close();

	}

}
