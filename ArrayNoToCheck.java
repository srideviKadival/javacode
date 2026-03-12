package Arrays;

public class ArrayNoToCheck 
{
	public static void main(String[] args) 
	{
       int[] rno= new int[6];
       rno[0]=98;
       rno[1]=87;
       rno[2]=76;
       rno[3]=65;
       rno[4]=54;
       rno[5]=43;
       
       int check=54;
       for(int i=0;i<rno.length;i++)
    	   {
    	   if(check==rno[i])
    	   {
    		   System.out.println("The number is present in the array");
    		   System.out.println("And its indexing is " +i);
    		   
    	   }
    	   }
    	   }
}
