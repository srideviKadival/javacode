package Arrays;

public class OnlyDigits 
{
	public static void main(String[] args)
	{
     int digit=0;
     String input="123 ++ ";
     for(int i=0;i<input.length();i++)
     {
    	boolean b=Character.isDigit(input.charAt(i));
    	if(b)
    	{
    		digit++;
    	}
     }
     if(input.length()==digit)
     {
    	System.out.println("String contains only digits") ;
     }
     else
     {
     	System.out.println("String doesn't contain only digits") ; 
     }
	}

}
