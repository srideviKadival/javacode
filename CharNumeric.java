 package Arrays;

public class CharNumeric 
{
	public static void main(String[] args) 
	{
     String input="Java12345";
     int charcount=0;
     int digitcount=0;
     for (int i=0;i<input.length();i++)
     {
    	 char ch=input.charAt(i);
    	 if(Character.isLetter(ch))
    	 {
    		 charcount++;	 
    	 }
    	 else if(Character.isDigit(ch))
    	 {
    		 digitcount++;
    	 }
     }
     System.out.println("Number of Characters --> "+charcount);
     System.out.println("NumberofDigits --> "+digitcount);
     
	}

}
