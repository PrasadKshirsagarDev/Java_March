package Methods;

public class Calculator {

	public static void main(String[] args) {
		
		Calc cal = new Calc();
		
		
		
		System.out.println(cal.add(2, 2));
		System.out.println(cal.sub(50, 10.5));
		System.out.println(cal.multi(10, 5));
		System.out.println(cal.div(15, 3));
		System.out.println(cal.mod(15, 3));

	}

}
class Calc
{
	
	public int add(int i, int j)
	{
		return(i+j);
	}
	
	public double sub(double i, double j)
	{
		return(i-j);
	}
	
	public double multi(int i, int j)
	{
		return(i*j);
	}
	
	public double div(int i, int j)
	{
		return(i/j);
	}
	
	public double mod(int i, int j)
	{
		return(i%j);
	}
}


