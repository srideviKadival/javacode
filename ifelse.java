package assignments;

import java.util.Scanner;

public class ifelse {

	public static void main(String[] args) 
	{
		Scanner s1=new Scanner(System.in);
		System.out.println("Please enter the marks");
         int marks=s1.nextInt();
         if(marks>=35)
         {
        	 System.out.println("Pass");
         }
         else {
        	 System.out.println("Fail");
         }
         s1.close();
	}

}
