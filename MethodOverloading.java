package assignments;

public class MethodOverloading 
{
static void add()
{
	int c=6;
	System.out.println(c);
}
static void add(int a)
{
	int c=6+a;
	System.out.println(c);
}
static void add(int a,int b)
{
	int c=a*b;
	System.out.println(c);
}
static void add(int a,double b)
{
	double c=a*b;
	System.out.println(c);
}
	public static void main(String[] args) 
	{
    add();
    add(10);
    add(10,30);
    add(3,5.5);
	}

}
