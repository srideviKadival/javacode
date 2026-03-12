package Inheritance;
class parent
{
	static void launchbrowser()
	{
		System.out.println("launch");
	}
}
public class SingleLevelInheritance extends parent
{
	static void AddtoCart()
	{
		System.out.println("AddtoCart");
	}
	public static void main(String[] args)
	{
	launchbrowser();
	AddtoCart();
	}
}

