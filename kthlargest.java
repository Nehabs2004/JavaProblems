
import java.util.*;
public class Main
{
	public static void main(String[] args) {
	    Scanner sc = new Scanner(System.in);
	    int arr[] = new int[5];
	    for (int i=0;i<5;i++)
	    {
	        arr[i] = sc.nextInt();
	    }
	    
	   
	    int k=sc.nextInt();
	     Arrays.sort(arr);
	     System .out.println( k + "largest element is " + arr[5-k]);
	}
}