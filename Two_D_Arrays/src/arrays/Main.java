package arrays;

public class Main {
	public static void main(String[] args) {
//		String[][] cars = new String[2][2];
//		cars[0][0]="BMW\t";
//		cars[1][1]="\tAudi";
//		for(int i=0;i<cars.length;i++)
//		{
//			System.out.println("\n");
//			for(int j=0;j<cars[i].length;j++)
//			{
//				System.out.print(cars[i][j]);
//			}
//		}
		int i, j;
		int a[][]=new int[2][2];
		a[0][0]=1;
		a[1][1]=4;
		for(i=0;i<3;i++)
		{
			for(j=0; j<3;j++)
			{
				System.out.println();
			}
			System.out.println(a[i][j]+" ");
		}
		
	}

}
