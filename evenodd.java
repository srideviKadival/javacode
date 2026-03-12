package Arrays;

public class evenodd 
{
	public static void main(String[] args) 
	{
      int [] value=new int[5];
      value[0]=24;
      value[1]=35;
      value[2]=55;
      value[3]=64;
      value[4]=33;
      for(int i=0;i<value.length;i++)
      {
    	System.out.print("At Index --> "+i);
    	if(value[i]%2==0)
    	{
    		System.out.println(" Even Number");
    	}
    	else
    	{
    		System.out.println(" Odd Number");
    	}
      }
	}

}
