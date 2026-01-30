package testnggg;


import java.util.Scanner;

public class Arrayss {
	


	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int arr[]=new int[6];
		Scanner sc=new Scanner(System.in);
		System.out.println("enter your numbers");
		for (int i=0;i<=5;i++)
		{
			arr[i]=sc.nextInt();
			
		}
		System.out.println("array elements are:");
		/*for(int i=0;i<=5;i++)
		{
			System.out.println( +arr[i]);
	}*/
		for(int s:arr)
		{
			System.out.println(s);
		}


	}
}


