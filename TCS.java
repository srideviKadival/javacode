package Inheritance;

public class TCS
{
   TCS(String b,char c)
   {
	System.out.println("TCS1") ; 
   }
   TCS(int a)
   {
	   this("Sri",'a');
	   System.out.println("TCS2") ;  

   }
   TCS()
   {
	   this(100);
		System.out.println("TCS3");   
   }
	public static void main(String[] args) 
	{
      new TCS();
	}

}
