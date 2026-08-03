package Access_Modifier;

public class Demo {

	public static void main(String[] args) {
		
	Truck run = new Truck();
	

	}

}
class Truck
{

	private void Run()
	{
		System.out.println("Truck is starting...");
	}
}
class Bharatbenz extends Truck
{

	void Run()
	{
		System.out.println("BharatBenz is Started...");
	}
}