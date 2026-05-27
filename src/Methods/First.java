package Methods;

public class First {

	public static void main(String[] args) {
		
		Car car = new Car();
		car.company="Tata";
		car.Model="BE6";
		car.price=250000;
		car.color="Black";
		
		System.out.println(car.company);
		System.out.println(car.Model);
		System.out.println(car.price);
		System.out.println(car.color);
		
		car.Run();

	}

}
class Car
{
	String company;
	String Model;
	int price;
	String color;
	
	public void Run()
	{
		System.out.println("Car is running...");
	}
}