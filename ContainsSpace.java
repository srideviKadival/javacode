package Arrays;

public class ContainsSpace 
{
	static int space=0;
	public static void main(String[] args) 
	{
      String input="KendriyaVidyalaya01";
      char[] output=input.toCharArray();
      for(int i=0;i<input.length();i++)
      {
    	  boolean b=Character.isWhitespace(output[i]);
    	  if(b)
    	  {
    		space++;  
    	  }
      }
      if(space>0)
      {
    	 System.out.println("String contains Space") ;
      }
      else
      {
     	 System.out.println("String contains No Space") ;

      }
	}

}
