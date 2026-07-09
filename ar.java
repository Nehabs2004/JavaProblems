
import java.util.*;
public class ar
{
	public static void main(String[] args)
	{
	   Scanner sc=new Scanner(System.in);
	   System.out.println("Enter the total no of sub:");
	   int t=sc.nextInt();
	   int sum=0;
	   int marks[]=new int[t];
	   for(int i=0;i<marks.length;i++)
	   {
	       System.out.println("Enter a mark");
	      
	       marks[i]=sc.nextInt();
	       
	   }
	   System.out.println("Entered marks are ");
	   for(int m:marks)
	   {
	       System.out.println(m);
	   }
	   int c=0;
	   for(int i=0;i<marks.length;i++)
	   {
	       if(marks[i]<40)
	       {
	           c++;
	          
	       }
	   }
	    System.out.println("Failed subjects"+c);
	    for(int i=0;i<marks.length;i++)
	    {
	        sum+=marks[i];
	    }
	    int avg=sum/marks.length;
	    System.out.println("Average "+avg);
	}
}