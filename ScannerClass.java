package assignments;
import java.util.Scanner;
public class ScannerClass 
{
	public static void main(String[] args) 
	{
		Scanner s1=new Scanner(System.in);
		
		System.out.println("Enter the Radius");
		double r=s1.nextDouble();
		double areaC=Math.PI*r*r;
		double circumferenceC=2*Math.PI*r;
		System.out.println("Area of Circle is");
		System.out.println(areaC);
		System.out.println("Circumference of the Circle is");
		System.out.println(circumferenceC);
		
		System.out.println("Enter the Base");
	    double b=s1.nextDouble();
		System.out.println("Enter the Height");
	    double h=s1.nextDouble();
	    double areaT=0.5*b*h;
		System.out.println("Enter the Side1");
		double t1=s1.nextDouble();
		System.out.println("Enter the Side2");
		double t2=s1.nextDouble();
		System.out.println("Enter the Side3");
		double t3=s1.nextDouble();
		double circumferenceT=t1+t2+t3;
		System.out.println("Area of Triangle is");
		System.out.println(areaT);
		System.out.println("Circumference of the Circle is");
		System.out.println(circumferenceT);
		
		System.out.println("Enter the Length");
		double length=s1.nextDouble();
		System.out.println("Enter the Base");
        double breadth=s1.nextDouble();
        double areaR=length*breadth;
		System.out.println("Area of Rectangle is");
		System.out.println(areaR);
        double circumferenceR=2*(length+breadth);
		System.out.println("Circumference of Rectangle is");
		System.out.println(circumferenceR);
		
		System.out.println("Enter the Side of Square");
        double side=s1.nextDouble();
        double areaS=side*side;
        double circumferenceS=4*side;
		System.out.println("Area of the Square is");
		System.out.println(areaS);
		System.out.println("Circumference of the Square is");
		System.out.println(circumferenceR);
      
		s1.close();
	}

}
