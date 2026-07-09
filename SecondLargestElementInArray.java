

import java.util.*;
public class SecondLargestElementInArray
{
	public static void main(String[] args) {
		int max,smax;
		Scanner sc = new Scanner(System.in);
		int arr[] = new int[5];
		
		
		
		for(int i=0;i<5;i++)
		{
		    arr[i]=sc.nextInt();
		}
		for(int i=0;i<5;i++)
		{
		    System.out.print(arr[i]);
		}
		System.out.println("  ");
        
		max=arr[0];
		
		
		for(int i=0;i<arr.length;i++)
		{
		    if(arr[i]>max)
		    {
		        max= arr[i];
		    }
		}
		smax= arr[0];
		for(int i=0;i<arr.length;i++)
		{
		    if(arr[i]!= max && arr[i]>smax)
		   
		    {
		        smax= arr[i];
		    }
		}
		
		
		System.out.println(max);
		System.out.println(smax);
	}
}
		
		        