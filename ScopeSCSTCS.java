package Inheritance;
class Sup{
	Sup(int a)
	{
		System.out.println("Constructor1");
	}
}
class Sup1 extends Sup{
	Sup1()
	{
		super(10);  //Explicit SCS
		System.out.println("Constructor2");
	}
}
class Sup2 extends Sup1{
	Sup2()
	{
		System.out.println("Constructor3");  //Implicit SCS
	}
}
public class ScopeSCSTCS extends Sup2{
	ScopeSCSTCS()
	{
		this("Indira");
		System.out.println("Constructor4");
	}
	ScopeSCSTCS(int a)
	{
		
		System.out.println("Constructor5");
	}
	ScopeSCSTCS(String s)
	{
		this(10);
		System.out.println("Constructor6");
	}
	
	public static void main(String[] args) 
	{
		ScopeSCSTCS S=new ScopeSCSTCS();
	}

}
