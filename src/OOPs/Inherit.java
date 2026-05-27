package OOPs;

public class Inherit {

	public static void main(String[] args) {
		
		Pages page =new Pages();
		page.lines();
}
}
class Notebook
{
	String notebookname="Youva";
	
	public Notebook()
	{
		System.out.println("Notebook name is "+notebookname);
	}
	public Notebook( int i)
	{
		System.out.println("Note pages = "+i);
	}
	
	public void Size()
	{
		System.out.println("The size of notebbok is A4");
	}
}

class Pages extends Notebook
{
	
	public Pages()
	{
		super(
				
				);
		System.out.println("This is child class");
	}
	
	public void lines()
	{
		super.Size();
	}
}