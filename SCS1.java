package Inheritance;
class SCS2
{
	SCS2(int a)
	{
		 System.out.println("SuperParent Constructor");
	}
}
class SCS extends SCS2
{
	 SCS()
	{
	 super(120);  //Explicit SCS
	 System.out.println("Parent Constructor");
	}
}
public class SCS1 extends SCS
{
    SCS1()
    {
    	
		 System.out.println("Child Constructor");  //SuperCallingStatement Imlicitly present
    }
	public static void main(String[] args)
	{
      SCS1 p=new SCS1();
	}

}
