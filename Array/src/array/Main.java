package array;

public class Main {
	public static void main(String[] args) {
//		String[] cars={"Munna","Geetha","Geetu"};
//		cars[3]="Mustang";
//		System.out.println(cars[1]);
		
//		String[] cars= new String[3];
//		cars[0]="BMW";
//		cars[1]="Audi";
//		cars[2]="Supra";
//		
//		//System.out.println(cars[0]);
//		for(int i=0;i<cars.length;i++)
//		{
//			System.out.println(cars[i]);
//		}
		
//		int a[]= {1,2,3,4};
//		for(int i=0;i<4;i++)
//		{
//		    System.out.println(a[i]);
//		}
		int a[][]=new int[3][3];
		for(int i=0;i<=3;i++)
		{
			for(int j=0;i<=3;j++)
			{
				System.out.println(a[i][j]+" ");
			}
			System.out.println(a);
		}
	}
	

}
