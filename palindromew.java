

import java.util.*;
public class palindromew
{
	public static void main(String[] args) {
	    Scanner sc = new Scanner(System.in);
// 	String  str  = sc.nextLine();
		
// 		String rev = "";
// 		for(int i=str.length()-1;i>=0;i--)
// 		{
// 		    rev = rev +str.charAt(i);
// 		}
	
// 		if(rev.equals(str))
// 		{
// 		    System.out.println("Palindrome");
// 		}
// 		else
// 		{
// 		    System.out.println("no");
// 		}
		
// String words[] = str.split(" ");
// for(int i = words.length -1;i>=0;i--){
//   System.out.print(words[i] +  " "); 
// }
int n = sc.nextInt();
int rev =0;
 int org = n;
while(n>0)
{
 int rem = n%10;
 rev = rev * 10 + rem;
 n=n/10;
}
 
 
 System.out.print(rev);
 if(rev == org)
 {
     System.out.println("pal");
     
 }
 else
 {
      System.out.println("iuld");
 }

		
}
}
		