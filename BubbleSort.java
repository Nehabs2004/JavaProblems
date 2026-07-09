/******************************************************************************

Welcome to GDB Online.
GDB online is an online compiler and debugger tool for C, C++, Python, Java, PHP, Ruby, Perl,
C#, OCaml, VB, Swift, Pascal, Fortran, Haskell, Objective-C, Assembly, HTML, CSS, JS, SQLite, Prolog.
Code, Compile, Run and Debug online from anywhere in world.

*******************************************************************************/
import java.util.*;
public class BubbleSort
{
	public static void main(String[] args) {
	Scanner sc = new Scanner(System.in);
	int arr[] = new int[5];
	for(int i=0;i<5;i++)
	{
	    arr[i]= sc.nextInt();
	}
	for(int i=0;i<5;i++){
	    for(int j=0;j<5-i-1;j++)
	    {
	        if(arr[j]>arr[j+1])
	        {
	           int  temp = arr[j];
	            arr[j]=arr[j+1];
	            arr[j+1]=temp;
	        }
	    }
	}
	System.out.println("sorted Array :  "  );
	for(int m:arr)
	{
	System.out.print(m + "  ");
	}
}
}
