package Arrays;

import java.util.Arrays;

public class ReverseCopy 
{
	public static void main(String[] args) 
	{
		int [] input=new int[4];
	      input[0]=5;
	      input[1]=4;
	      input[2]=3;
	      input[3]=2;
	      int [] output=new int[input.length];
	      for(int i=0,j=output.length-1;i<output.length;i++,j--)
	      {
	    	  output[j]=input[i];
	      }
	      System.out.print("Input Array=> ");
	      System.out.println(Arrays.toString(input));
	      System.out.print("Output Array=> ");
	      System.out.println(Arrays.toString(output));
	}

}
