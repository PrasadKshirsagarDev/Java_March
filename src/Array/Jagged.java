package Array;

public class Jagged {

	public static void main(String[] args) {
		
		int arr [][]= new int[2][];
		
		arr[0]= new int[4];
		arr[1]= new int[3];
				
		arr[0][0]=20;
		arr[0][1]=30;
		arr[0][2]=40;
		arr[0][3]=50;
		
		arr[1][0]=11;
		arr[1][1]=33;
		arr[1][2]=44;
		
		for(int i=0; i<2; i++)
		{
			for(int j=0; j<arr[i].length; j++)
			{
				System.out.print(arr[i][j]+" ");
			}
			System.out.println();
		}
	}

}
