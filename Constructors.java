 package assignments;

public class Constructors
{
	Constructors()
	{
		System.out.println("This is a Constructor 1");
	}
	Constructors(int a)
	{
		System.out.println("This is a Constructor 2");
	}
	public static void main(String[] args) 
	{
		Constructors M1=new Constructors();
		Constructors M2=new Constructors(10);
	}

}
