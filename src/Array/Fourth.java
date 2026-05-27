package Array;

import java.util.Scanner;

public class Fourth {

	public static void main(String[] args) {
		int arr[][]=new int[4][4];
		
		Scanner sc = new Scanner(System.in);
		
		for(int i=0; i<4; i++)
		{
			for(int j=0; j<4; j++)
			{
				arr[i][j]=sc.nextInt();			}
		}
		
		
		for(int i=0; i<4; i++)
		{
			for(int j=0; j<4; j++)
			{
				if(arr[i][j]>20)
					{
					System.out.print(arr[i][j]+" ");
					}
				else
				{
					System.out.print(" * ");
				}
			}
			System.out.println();
		}

	}

}
