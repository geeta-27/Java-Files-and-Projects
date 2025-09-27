package stars;
import java.util.*;
public class Main {
	public static void main(String[] args) {
		
		Scanner sc= new Scanner(System.in);
		System.out.println("Enter the row value :");
		int row=sc.nextInt();
		System.out.println("Enter the col value :");
		int col=sc.nextInt();
		int i,j,num=1;
		System.out.println("Enter the symbol :");
		String symbol = "";
		symbol=sc.next();
		
//		<!--------------------------------->
//		 *  *  *  *  *  *  *  * 
//		 *  *  *  *  *  *  *  * 
//		 *  *  *  *  *  *  *  * 
//		 *  *  *  *  *  *  *  * 
//		 *  *  *  *  *  *  *  * 
//		 *  *  *  *  *  *  *  * 
//		 *  *  *  *  *  *  *  * 
//		 *  *  *  *  *  *  *  * 
		
//		for(i=0;i<row;i++)
//		{
//			for(j=0;j<col;j++)
//			{
//				System.out.print(" "+"*"+" ");
//			}
//			System.out.println("");
//		}
		
		
//		<!----------------------------------------->
//		 * 
//		 *  * 
//		 *  *  * 
//		 *  *  *  * 
//		 *  *  *  *  * 
//		 *  *  *  *  *  * 
//		 *  *  *  *  *  *  * 
		 
//		for(i=0;i<row;i++)
//		{
//			for(j=0;j<i;j++)
//			{
//				System.out.print(" "+"*"+" ");
//			}
//			System.out.println("");
//		}
		
		
//		<!--------------------------------------------------------->
//		 *  *  *  *  *  *  *  * 
//		 *  *  *  *  *  *  * 
//		 *  *  *  *  *  * 
//		 *  *  *  *  * 
//		 *  *  *  * 
//		 *  *  * 
//		 *  * 
//		 * 

//		for(i=0;i<row;i++)
//		{
//			for(j=col;j>i;j--)
//			{
//				System.out.print(" "+"*"+" ");
//			}
//			System.out.println("");
//		}
		
		
//		<!----------------------------------------------------->
//		 0 
//		 0  1 
//		 0  1  2 
//		 0  1  2  3 
//		 0  1  2  3  4 
//		 0  1  2  3  4  5 
//		 0  1  2  3  4  5  6 
//		 0  1  2  3  4  5  6  7 
		
//		for(i=0;i<row;i++)
//		{
//			for(j=0;j<i;j++)
//			{
//				System.out.print(" "+j+" ");
//			}
//			System.out.println("");
//		}
		
		
//		<!------------------------------------------------->
//		 1 
//		 2  2 
//		 3  3  3 
//		 4  4  4  4 
//		 5  5  5  5  5 
//		 6  6  6  6  6  6 
//		 7  7  7  7  7  7  7 
//		 8  8  8  8  8  8  8  8 
		
//		for(i=0;i<row;i++)
//		{
//			for(j=0;j<i;j++)
//			{
//				System.out.print(" "+i+" ");
//			}
//			System.out.println("");
//		}
		
		
//		<!------------------------------------------------->
//		1
//		23
//		456
//		78910
//		1112131415
//		161718192021
//		22232425262728
		
//		for(i=1;i<row;i++)
//		{
//			for(j=1;j<i;j++)
//			{
//				System.out.print(num);
//				num++;
//			}
//			System.out.println();
//		}
		
		
		
//		<!-------------------------------------------->
//		  ^
//	     ^^
//	    ^^^
//	   ^^^^
//	  ^^^^^
//	 ^^^^^^
//		for(i=1;i<row;i++)
//		{
//			for(j=1;j<row;j++)
//			{
//				if((i+j)<=row)
//					System.out.print(" ");
//				else
//					System.out.print(symbol);
//			}
//			System.out.println();
//		}
		
		
		
		
//		<!---------------------------------------------------------->
//		    @ 
//		   @ @ 
//		  @ @ @ 
//		 @ @ @ @ 
//		@ @ @ @ @
		
//		for(i=1;i<=row;i++)
//		{
//			for(int space=1;space<=(row-i);space++)
//			{
//				System.out.printf(" ");
//			}
//			for(j=1;j<=i;j++)
//			{
//				System.out.printf(symbol+" ");
//			}
//			System.out.printf("\n");
//		}
		
		
		
		
//		<!---------------------------------------------------------->
//		    $
//		   $$$
//		  $$$$$
//		 $$$$$$$
//		$$$$$$$$$
		
//		for(i=0;i<=row;i++)
//		{
//			for(int space=0;space<(row-i);space++)
//			{
//				System.out.print(" ");
//			}
//			for(j=0;j<(2*i-1);j++)
//			{
//				System.out.print(symbol);
//			}
//			System.out.println();
//		}
		
		
		
//		<!------------------------------------------------------------->
//		@ @ @ @ @ @ @ @ @
//		  @ @ @ @ @ @ @
//		   @ @ @ @ @
//		    @ @ @
//		     @
//		for(i=row;i>=1;i--)
//		{
//			for(int space=0;space<(row-i);space++)
//			{
//				System.out.print(" ");
//			}
//			for(j=1;j<=(2*i-1);j++)
//			{
//				System.out.print(" "+symbol);
//			}
//			System.out.println();
//		}
		
		
//		<!--------------------------------------------------------------------->
//		       #
//		      ###
//		     #####
//		    #######
//		   #########
//		  ###########
//		 #############
//		###############
//		 #############
//		  ###########
//		   #########
//		    #######
//		     #####
//		      ###
//		       #
		
//		for(i=0;i<row;i++)
//		{
//			for(int space=0;space<(row-i);space++)
//			{
//				System.out.print(" ");
//			}
//			for(j=0;j<(2*i-1);j++)
//			{
//				System.out.print(symbol);
//			}
//			System.out.println();
//		}
//		for(i=row;i>=1;i--)
//		{
//			for(int space=0;space<(row-i);space++)
//			{
//				System.out.print(" ");
//			}
//			for(j=0;j<(2*i-1);j++)
//			{
//				System.out.print(symbol);
//		    }
//			System.out.println();
//		}
		
		
		
//		<!-------------------------------------------------------------->
//		$
//		$$
//		$$$
//		$$$$
//		$$$$$
//		$$$$$$
//		$$$$$$$
//		$$$$$$$$
//		$$$$$$$
//		$$$$$$
//		$$$$$
//		$$$$
//		$$$
//		$$
//		$
		
//		for(i=0;i<row;i++)
//		{
//			for(j=0;j<i;j++)
//			{
//				System.out.print(symbol);
//			}
//			System.out.println();
//		}
//		for(i=row;i>=1;i--)
//		{
//			for(j=0;j<i;j++)
//			{
//				System.out.print(symbol);
//			}
//			System.out.println();
//		}
		
		
//		<!----------------------------------------------------->
//		       @
//		      @@
//		     @@@
//		    @@@@
//		   @@@@@
//		  @@@@@@
//		 @@@@@@@
//		@@@@@@@@
//		 @@@@@@@
//		  @@@@@@
//		   @@@@@
//		    @@@@
//		     @@@
//		      @@
//		       @

//		for(i=1;i<row;i++)
//			{
//				for(j=1;j<row;j++)
//				{
//					if((i+j)<=row)
//						System.out.print(" ");
//					else
//						System.out.print(symbol);
//				}
//				System.out.println();
//			}
//		for(i=row;i>1;i--)
//		{
//			for(j=1;j<row;j++)
//			{
//				if((i+j)<=row)
//					System.out.print(" ");
//				else
//				System.out.print(symbol);
//			}
//			System.out.println();
//		}
		
//		<!------------------------------------------------------------>
//		A
//		AB
//		ABC
//		ABCD
//		ABCDE
//		ABCDEF
//		ABCDEFG
//		ABCDEFGH
//		ABCDEFG
//		ABCDEF
//		ABCDE
//		ABCD
//		ABC
//		AB
//		A
		
//		for(i=1;i<row;i++)
//		{
//			for(j=1;j<i;j++)
//			{
//				//System.out.printf("%c",64+j);
//				System.out.print((char) (64+j));
//			}
//			System.out.println();
//		}
//		for(i=row;i>1;i--)
//		{
//			for(j=1;j<i;j++)
//			{
//				System.out.print((char)(64+j));
//			}
//			System.out.println();
//		}
		
		
//		<!------------------------------------------------------------------->
//		EEEEE
//		 DDDD
//		  CCC
//		   BB
//		    A
//		    E
//		   DE
//		  CDE
//		 BCDE
//		ABCDE

		
//		for(i=row;i>=1;i--)
//		{
//			for(j=1;j<=row;j++)
//			{
//				if((i+j)<=row)
//					System.out.print(" ");
//				else
//					System.out.print((char)(64+i));
//			}
//			System.out.println();
//		}
//		for(i=1;i<=row;i++)
//		{
//			for(j=1;j<=row;j++)
//			{
//				if((i+j)<=row)
//					System.out.print(" ");
//				else
//					System.out.print((char)(64+j));
//			}
//			System.out.println();
//		}
	}

}