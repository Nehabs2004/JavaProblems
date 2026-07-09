import java.util.*;
public class Largestinarray
{
	public static void main(String[] args) {
	    
	    int arr[] = {2,4,16,1};
	    int i ;
	    int max = arr[1];
	    for(i=0;i<arr.length;i++)
	    {
	        if(arr[i]>max)
	        {
	            max= arr[i];
	        }
	    }
	    System.out.println("the largest  " + max);
	     
	}
	
}

    

