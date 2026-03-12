package assignments;

public class LFGIvariables 
{
     static int a=10;  //global
     double b=20;   //instance
     static final int c=30; //final
	public static void main(String[] args) 
	{
		a=40;  //updating static variable
		int d=50;  //local
       System.out.println(a);
       System.out.println(a+c+d);
       LFGIvariables v1=new LFGIvariables();
       System.out.println(v1.b);
	}

}
