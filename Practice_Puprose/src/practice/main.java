package practice;
import java.util.Scanner;
import java.util.Arrays;
public class main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
//		int[] arr= {1,2,5,6,8,3,2,9,10,67};
//		int index=LinerSearch(arr, 10);
//		
//		if(index!=-1)
//		{
//			System.out.println("Element found at index at "+index);
//		}
//		else
//		{
//			System.out.println("Elmenet not found");
//		}
//
//	}
//
//	private static int LinerSearch(int[] arr, int value) {
//		// TODO Auto-generated method stub
//		for(int i=0;i<arr.length;i++)
//		{
//			if(arr[i]==value)
//			{
//				return i;
//			}
//		}
//		return -1;
		
		
//		int[] arr= new int[1000];
//		int target=700;
//		
//		for(int i=0;i<arr.length;i++)
//		{
//			arr[i]=i;
//		}
//		int index=binarysearch(arr, target);
//		if(index==-1)
//		{
//			System.out.println(target+ "not found");
//		}
//		else
//		{
//			System.out.println("Element found at index "+index+" "+target);
//		}
//		
//		
//	}
//
//	private static int binarysearch(int[] arr, int target) {
//		// TODO Auto-generated method stub
//		int l=0;
//		int h=arr.length-1;
//		while(l<=h)
//		{
//			int mid=(l+h)/2;
//			int value=arr[mid];
//			System.out.println("mid"+value);
//			if(value<target)
//				l=mid+1;
//			else if(value>target)
//				h=mid-1;
//			else
//				return mid;
//		}
//		return -1;
		
	
//		Scanner sc=new Scanner(System.in);
//		System.out.println("Enter the size of integers ");
//		int size= sc.nextInt();
//		int[] arr=new int[size];
//		
//		for( int i=0;i<arr.length;i++)
//		{
//			System.out.print("Elements"+(i+1)+" : ");
//			arr[i]=sc.nextInt();
//		}
//		System.out.println("Entered elements are"+Arrays.toString(arr));
//		
//		sc.close();
		
		
//		Scanner sc=new Scanner(System.in);
//		System.out.printf("Enter the size of array :");
//		int size=sc.nextInt();
//		int[] arr= new int[size];
//		for(int i=0;i<size;i++)
//		{
//			System.out.print("Elements"+ (i+1) +": ");
//			arr[i]=sc.nextInt();
//		}
//		bubbleSort(arr);
//		for(int i:arr)
//		{
//			System.out.println(i);
//		}
//	}
//
//	private static void bubbleSort(int[] arr) {
//		// TODO Auto-generated method stub
//		for(int i=0;i<arr.length;i++)
//		{
//			for(int j=0;j<arr.length-i-1;j++)
//			{
//				if(arr[j]>arr[j+1])
//				{
//					int temp=arr[j];
//					arr[j]=arr[j+1];
//					arr[j+1]=temp;
//				}
//			}
//		}
		
//		Scanner sc=new Scanner(System.in);
//		System.out.println("Enter the array size :");
//		int size=sc.nextInt();
//		int[] arr= new int[size];
//		for(int i=0;i<arr.length;i++)
//		{
//			System.out.print("Elements "+(i+1)+" : ");
//			arr[i]=sc.nextInt();
//		}
//		selectionSort(arr);
//		for(int i:arr)
//		{
////			System.out.println(i);
//		}
//		
//	}
//
//	private static void selectionSort(int[] arr) {
//		// TODO Auto-generated method stub
//		for(int i=0;i<arr.length-1;i++)
//		{
//			int min=i;
//			for(int j=i+1;j<arr.length;j++)
//			{
//				if(arr[min]>arr[j])
//				{
//					min=j;
//				}
//			}
//			int temp=arr[i];
//			arr[i]=arr[min];
//			arr[min]=temp;
//		}
//		System.out.println("Elements:"+Arrays.toString(arr));
		
//		Scanner sc = new Scanner(System.in);
//		System.out.println("Enter the Size of array :");
//		int size=sc.nextInt();
//		int[] arr=new int[size];
//		for(int i=0;i<arr.length;i++)
//		{
//			System.out.println("Element "+(i+1)+" : ");
//			arr[i]=sc.nextInt();
//		}
//		insertionSort(arr);
//		for(int i: arr)
//		{
////			System.out.println(Arrays.toString(arr));
//		}
//	}
//	private static void insertionSort(int[] arr) {
//		// TODO Auto-generated method stub
//		for(int i=1;i<arr.length;i++)
//		{
//			int temp=arr[i], j;
//			for(j=i-1;j>=0 && arr[j]>temp;j--)
//			{
//				arr[j+1]=arr[j];
//			}
//			arr[j+1]=temp;
//					
//		}
//	
//	System.out.println(Arrays.toString(arr));
		
//		
//	    Scanner sc=new Scanner(System.in);
//	    System.out.println("Enter Size of the array : ");
//	    int Size=sc.nextInt();
//	    int[] arr=new int[Size];
//	    for(int i=0;i<arr.length;i++)
//	    {
//	    	System.out.println("Elements "+(i+1)+" : ");
//	    	arr[i]=sc.nextInt();
//	    }
//	    mergerSort(arr);
//	    for(int i:arr)
//	    {
//	    	System.out.println(i);
//	    }
//	    
//	
//	}
//
//	private static void mergerSort(int[] arr) {
//		// TODO Auto-generated method stub
//		int length=arr.length;
//		if(length<=0)
//			return;
//		int middle=length/2;
//		int[] leftarr= new int[middle];
//		int[] rightarr=new int[length-middle];
//		int i=0,j=0;
//		for( ; i<length;i++)
//		{
//			if(i<middle)
//			{
//				leftarr[i]=arr[i];
//			}
//			else
//			{
//				rightarr[j]=arr[i];
//				j++;
//			}
//		}
//		mergerSort(leftarr);
//  	mergerSort(rightarr);
//		mergeSort(leftarr, rightarr, arr);
//		
//	}
//
//	private static void mergeSort(int[] leftarr, int[] rightarr, int[] arr) {
//		// TODO Auto-generated method stub
//		int leftsize=arr.length/2;
//		int rightsize=arr.length-leftsize;
//		int i=0,l=0,r=0;
//		
//		while(l<leftsize && r<rightsize)
//		{
//			if(leftarr[l]<rightarr[r])
//			{
//				arr[i]=leftarr[l];
//				i++;
//				l++;
//			}
//			else
//			{
//				arr[i]=rightarr[r];
//				i++;
//				r++;
//			}
//		}
//		while(l<leftsize)
//		{
//			arr[i]=leftarr[l];
//			i++;
//			l++;
//		}
//		while(r<rightsize)
//		{
//			arr[i]=rightarr[r];
//			i++;
//			r++;
//		}
		
		Scanner sc=new Scanner(System.in);
		int Size=sc.nextInt();
		int[] arr=new int[Size];
		for(int i=0;i<arr.length;i++)
		{
			System.out.println("Elements "+(i+1)+" : ");
			arr[i]=sc.nextInt();
		}
		quickSort(arr,0,arr.length-1);
		for(int i:arr)
		{
			System.out.print(i+" ");
		}
		
	}

	private static void quickSort(int[] arr, int start, int end) {
		// TODO Auto-generated method stub
		if(end<=start)
			return;
		int pivot = partition(arr, start, end);
		quickSort(arr, start, pivot-1);
		quickSort(arr, pivot+1, end);
		
	}

	private static int partition(int[] arr, int start, int end) {
		// TODO Auto-generated method stub
		int pivot=arr[end];
		int i=start-1;
		for(int j=start ; j<=end ;j++)
		{
			if(arr[j]<pivot)
			{
				i++;
				int temp=arr[i];
				arr[i]=arr[j];
				arr[j]=temp;
			}
		}
		
		i++;
		int temp= arr[i];
		arr[i]=arr[end];
		arr[end]=temp;
		return i;
		
	}

}
