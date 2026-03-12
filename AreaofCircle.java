package assignments;
import java.util.Scanner;
public class AreaofCircle 
{
	public static void main(String[] args) 
	{
      Scanner s1=new Scanner(System.in);
      System.out.println("Please enter the radius");
      double radius=s1.nextDouble();
      double area=Math.PI*radius*radius;
      System.out.println("Area of the circle is:");
      System.out.println(area);
      s1.close();
	}

}
