package assignments;
import java.util.Scanner;
public class Switchblock {

	public static void main(String[] args) {

	
Scanner S1=new Scanner(System.in);
System.out.println("Please select type of food");
System.out.println("Select 1 for North Indian");
System.out.println("Select 2 for South Indian");
System.out.println("Select 3 for Chinese");

 switch(S1.nextInt())
{
 case 1: System.out.println("North Indian");
 break;
 case 2: System.out.println("South Indian");
 break;
 case 3: System.out.println("Chinese");
 break;
 default: System.out.println("Sorry, wrong option");
}
S1.close();
}
}
