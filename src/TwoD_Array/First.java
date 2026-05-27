package TwoD_Array;

public class First {

	public static void main(String[] args) {
		int sum=0;
		int arr[][] = new int[3][3];
		
		arr[0][0]=10;
		arr[0][1]=20;
		arr[0][2]=30;
		
		arr[1][0]=40;
		arr[1][1]=50;
		arr[1][2]=60;
		
		arr[2][0]=70;
		arr[2][1]=80;
		arr[2][2]=90;
		
		
		for(int i=0; i<3; i++)
		{
			boolean flag= false;
			for(int j=0; j<3; j++)
			{	
				
				System.out.print(arr[i][j]+ " ");
				
				if(i==j)
				{
					sum=sum+arr[i][j];
				}
				
				
			}
			System.out.println();
		}
		System.out.println("Sum of Diagonal Elements are: "+sum);
		
		boolean flag=false;
		for(int p=2; p<sum; p++)
		{
			if(sum%p==0)
			{
				flag=true;
			}
		}
		if(flag==false)
		{
			System.out.println("Number is Prime");
		}
		else {
			System.out.println("Number is not Prime");
		}
	}

}
