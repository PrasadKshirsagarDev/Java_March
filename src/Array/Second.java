package Array;

import java.util.Scanner;

public class Second {

	public static void main(String[] args) {
		int num []=new int[3];
		
		Scanner scan = new Scanner(System.in);
		
		for(int i=0; i<num.length; i++)
		{
			num[i]= scan.nextInt();
		}
		
		System.out.println("****************");
		
		for(int i=0; i<num.length; i++)
		{
			
			if(num[i]%2==0)
			{
				System.out.println(num[i]);
			}
		}
		

	}

}
