package OOPs;

public class Inherit_2 {

	public static void main(String[] args) {
		 
		
	Third third = new Third();
			

}
}
class First
{
	public First()
	{
		System.out.println("This is First Contructor");
	}
	public void one()
	{
		System.out.println("This is one ");
	}
}

class Second extends First
{
	public Second()
	{
		System.out.println("This is Second Constructor");
	}
	public void two()
	{
		System.out.println("This is two");
	}
}

class Third extends Second
{
	public Third()
	{
		super.one();
		System.out.println("This is Third Contructor");
	}
	
}
