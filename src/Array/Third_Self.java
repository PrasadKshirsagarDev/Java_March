package Array;
import java.util.Scanner;
public class Third_Self {

	public static void main (String args[]) {
		
		int [] nums = new int [4];
		int sum=0;
		Scanner sc = new Scanner(System.in);
		
		for(int i=0; i<nums.length; i++)
		{
			nums[i]=sc.nextInt();
		}
		
		for(int i=0; i<nums.length; i++)
		{
			if(nums[i]%2==0)
			{
				
				System.out.println("Even Numbers are:" +nums[i]);
				
				
			}
		}
		
		
		boolean flag = false;
		for(int i=0; i<nums.length; i++)
		{
			for(int j=2; j<nums[i]; j++)
			{
				if(i%j==0)
				{
					flag=true;
				}
			}
			if(flag==false)
			{
				System.out.println("Primes Numbers are:"+nums[i]);
			}
		}
		
	}
}
