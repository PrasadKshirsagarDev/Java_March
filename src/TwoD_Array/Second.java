package TwoD_Array;

import java.util.Scanner;

public class Second {

	public static void main(String[] args) {
		
		int sum=0;
		int arr [][] = new int[3][3];
		Scanner sc = new Scanner(System.in);
		for(int i=0; i<3; i++)
		{
			for(int j=0; j<3; j++)
			{
				
				arr[i][j]=sc.nextInt();
				sum=sum+arr[i][j];
				
			}
			
		}
		System.out.println("Sum= "+sum);
		
	
	}

}
