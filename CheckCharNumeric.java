package Arrays;

public class CheckCharNumeric 
{
	public static void main(String[] args) 
	{
       String a="K V No 2";
       for (int i=0;i<a.length();i++)
       {
    	   char ch=a.charAt(i);
    	   if(Character.isAlphabetic(ch))
    	   {
    		   System.out.println("Value at index "+i+" is Alphabet");
    	   }
    	   else if(Character.isDigit(ch))
    	   {
    		   System.out.println("Value at index "+i+" is Number");
    	   }
    	   else if(Character.isWhitespace(ch))
    	   {
    		   System.out.println("Value at index "+i+" is Space");
    	   }
        }
	}

}
