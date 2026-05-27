package Basic;

public class Second {

	public static void main(String[] args) {
		int sum=0;
		for(int i=1789; i<=3456; i++)
		{
			if(i%7==0) {
				System.out.println(i);
				sum+=i;
			}
		}
		System.out.println(sum);
	}

}
