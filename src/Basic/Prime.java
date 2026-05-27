package Basic;

public class Prime {

	public static void main(String[] args) {
		
		
		
		for(int num=2; num<=10; num++)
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
				System.out.println(num);
			}
		}
		
		
	}

}
