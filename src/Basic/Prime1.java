package Basic;

public class Prime1 {

	public static void main(String[] args) {
		int counter=0;
		int sum=0;
		for(int num=3; num<=100; num++)
		{
			boolean flag=false;
			for(int i=2; i<num; i++)
			{
				if(num%i==0)
				{
					flag=true;
				}
			}
			
			if(flag==false)
			{	
				counter++;
				sum=sum+num;
				System.out.println(num);
			}
			
		}
		System.out.println("Total Prime Numbers are: "+counter);
		System.out.println("Addition of total numbers is: "+sum);
		
		boolean flag1 = false;
		for(int i=2; i<sum; i++)
		{ 
			
			if(sum%i==0)
			{
				flag1=true;
			}
			
		}
		if(flag1==false)
		{
			System.out.println("Number is Prime");
		}
		else {
			System.out.println("Number is not Prime");
		}
		
		
		sum=sum*sum;
		System.out.println("Square of Sum: "+sum);
		
	}

}
