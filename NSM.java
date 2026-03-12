package assignments;
import module1programs.AdditionOfTwoNumbers;
public class NSM {
void greet()
{
	System.out.println("hello");

}
void bid()
{
	System.out.println("good day");

}
	public static void main(String[] args) {
   /*   NSM a1= new NSM();
      a1.greet();     //nonstatic method of Same Class
      a1.bid();       //nonstatic method of Same Class
      
      nonSM a2=new nonSM();
      a2.login();      //nonstatic method of Different Class
      a2.logout();     //nonstatic method of Different Class  */
     
      AdditionOfTwoNumbers b1=new AdditionOfTwoNumbers();  //nonstatic method of Different Class
      b1.hello();
	}
	}