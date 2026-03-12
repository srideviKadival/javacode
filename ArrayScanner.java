package Arrays;
import java.util.Arrays;
import java.util.Scanner;

public class ArrayScanner 
{
	public static void main(String[] args)
	{
      Scanner s1=new Scanner(System.in);
      System.out.println("Please Enter the Value of Array");
      String[] name= new String[s1.nextInt()];
      for(int i=0;i<name.length;i++)
      {
    	  System.out.println("Please Enter the name at Indexing " +i);
    	  name[i]=s1.next();
      }
      System.out.println("The final Output is ");
      System.out.println(Arrays.toString(name));
      s1.close();
	}

}
