package assignments;

public class DefaultGlobal
{
    static int a;
    static double b;
    char c;
    static boolean d;
    static String e;
	public static void main(String[] args) 
	{
      System.out.println(a);
      System.out.println(b);
      DefaultGlobal dg= new DefaultGlobal();
      System.out.println(dg.c);
      System.out.println(d);
      System.out.println(e); 
	}

}	
