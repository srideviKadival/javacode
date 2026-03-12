package assignments;

public class NestedIfElse 
{
	public static void main(String[] args) 
	{
     int a=100,b=90,c=60;
     if(a>b)
     {
    	 if(a>c)
    	 {
    		 System.out.println(a);
    	 }
    	 else if(b>c)
    	 {
    		 System.out.println(b);
    	 }
    	 else
    	 {
    		 System.out.println(c);
    	 }
     }
     else
     {
		 System.out.println("a is lesser than b");
           }
	}

}
