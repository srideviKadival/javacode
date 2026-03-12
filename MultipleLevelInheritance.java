package Inheritance;
interface I1
{
void m1();
}
interface I2
{
	void m2();
}
public class MultipleLevelInheritance implements I1,I2
{
public static void main(String[] args)
{
	MultipleLevelInheritance M=new MultipleLevelInheritance();
	M.m1();
	M.m2();
}


public void m1() 
{
	System.out.println("Parent1");
}

public void m2()
{
	System.out.println("Parent2");

}
}
