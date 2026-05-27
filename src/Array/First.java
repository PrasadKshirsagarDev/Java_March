package Array;

import java.util.Scanner;

public class First {

	public static void main(String[] args) {
		
		int arr [] = new int[10];
		
		Scanner scan = new Scanner(System.in);
		
		for(int i=0; i<arr.length; i++)
		{
			arr[i]=scan.nextInt();
		}
		
				System.out.println(arr[5]);
	}

}
