package Arrays;

import java.util.Arrays;

public class ArrayUpdate
{

	public static void main(String[] args) 
	{
       int [] num=new int[4];
       num[0]=21;
       num[1]=22;
       num[2]=23;
       num[3]=25;
       num[3]=24;  //updating index position 3
       System.out.println(Arrays.toString(num));
	}

}
