	package Basic;
	
	public class First {
	
		public static void main(String[] args) {
			int sum=0;
			for(int i =1; i<=1399; i++)
			{
				if(i%8==0) {
				System.out.println(i);
				sum=i+sum;
				}
				
			}
			System.out.println(sum);
		}
	
	}
