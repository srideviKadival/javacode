package Arrays;

public class CountofAlpha 
{
    static int alphabet=0;
    static int numeric=0;
    static int special=0;
    static int space=0;
    
	public static void main(String[] args) 
	{
		String input="Chachi 420 :)";
		char[] output=input.toCharArray();
		for (int i=0;i<input.length();i++)
		{
			boolean b1=Character.isAlphabetic(output[i]);
			if(b1)
			{
				alphabet++;
			}
			boolean b2=Character.isDigit(output[i]);
			if(b2)
			{
				numeric++;
			}
			boolean b3=Character.isWhitespace(output[i]);
			if(b3)
			{
				space++;
			}
		    special=output.length-(alphabet+numeric+space);
		}
	    System.out.println("No of Alphabets --> "+alphabet);
	    System.out.println("No of Numbers --> "+numeric);
	    System.out.println("No of Space --> "+space);
	    System.out.println("No of Special Characters --> "+special);
	}
}
