 package Arrays;

public class ArrayAverage 
{
	public static void main(String[] args) 
	{
      double[] num=new double[5];
      num[0]=12;
      num[1]=24;
      num[2]=36;
      num[3]=48;
      num[4]=60;
      double sum=0;
      for(int i=0;i<num.length;i++)
      {
    	  sum=sum+num[i];
      }
      double average=sum/num.length;
    System.out.println("Sum of Values= " +sum);
    System.out.println("Average of Values= " +average);
	}
}
