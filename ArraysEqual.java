package Arrays;

import java.util.Arrays;

public class ArraysEqual 
{
	public static void main(String[] args)
	{
     int [] input1 = new int[3];
     input1[0]=12;
     input1[1]=23;
     input1[2]=34;
     
     int [] input2 = new int[3];
     input2[0]=12;
     input2[1]=23;
     input2[2]=34;
     
     boolean b1=Arrays.equals(input1,input2);
     System.out.println(b1);
     if (b1==true)
     {
      System.out.println("Both Arrays are Same");
     }
     else
     {
      System.out.println("Both Arrays are Same");
     }
	}
}
