package Poly;

public class Runtime {

	public static void main(String[] args) {
		Mobile mob = new Mobile2();
		mob.Motorola();
		mob.Redmi();
		
		
	}

}
class Mobile
{

	public void Motorola()
	{
		System.out.println("Hello Moto");
	}
	public void Redmi()
	{
		System.out.println("Hi Redmi");
	}
}
class Mobile2 extends Mobile
{
	
	public void Iphone()
	{
		System.out.println("Hello Iphone");
	}
	
	public void Motorola()
	{
		System.out.println("Hello Moto 2");
	}
	}
