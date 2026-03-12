package assignments;
import java.util.Scanner;
public class EligibleforVote 
{
	public static void main(String[] args)
	{
Scanner s1=new Scanner(System.in);
System.out.println("please enter the age");
int age=s1.nextInt();
if(age>=18)
{
	System.out.println("You can vote");
}
else
{
	System.out.println("You can't vote");
}
s1.close();
	}
}
