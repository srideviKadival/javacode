package Arrays;

import java.util.Arrays;

public class Anagram
{
	public static void main(String[] args) 
	{
		String input1="Colour";
		String input2="Orange";
		if(input1.length()!=input2.length())
		{
			System.out.println("Strings are not Anagram");
		}
		else
		{
			//converting to array
			char[] array1=input1.toCharArray();
			char[] array2=input2.toCharArray();
			System.out.println("After Converting");
			System.out.println(Arrays.toString(array1));
			System.out.println(Arrays.toString(array2));
			
			//Sorting
			Arrays.sort(array1);
			Arrays.sort(array2);
			System.out.println("After Sorting");
			System.out.println(Arrays.toString(array1));
			System.out.println(Arrays.toString(array2));
		
		if(Arrays.equals(array1, array2))
		{
			System.out.println("Strings are Anagram");
		}
		else
		{
			System.out.println("Strings are not Anagram");
		}
		}
	}
}