package Arrays;

import java.util.Arrays;

public class CopyArray 
{
	public static void main(String[] args) 
	{
      int [] input=new int[4];
      input[0]=5;
      input[1]=4;
      input[2]=3;
      input[3]=2;
      int [] output=new int[input.length];
      for (int i=0;i<input.length;i++)
      {
    	output[i]=input[i]; 
      }
      System.out.print("Input Array=> ");
      System.out.println(Arrays.toString(input));
      System.out.print("Output Array=> ");
      System.out.println(Arrays.toString(output));
	}

}
	