package Inheritance;
class c1
{
	void NSM1()
	{
		System.out.println("ParentClass NSM");
	}
}
public class NSMInheritance extends c1
{
	void NSM2()
	{
		System.out.println("ChildClass NSM");
	}
	public static void main(String[] args) 
	{
		NSMInheritance N1=new NSMInheritance();
		N1.NSM1();
		N1.NSM2();
	}

}
