
import java.util.*;
public class CharacterCountinString
{
	public static void main(String[] args) {
	   /* String str1 = "Fisat";
	    System.out.println(str1.length());
	    
	    System.out.println(str1.charAt(2));
	    System.out.println(str1.toUpperCase());
	    System.out.println(str1.replace('t','l'));*/
	     String str = "Welcome to Java Programming";
	     int i;
		 boolean visited[] = new boolean[str.length()];

	  
	     for( i=0;i<str.length();i++)
	     {
	         int   count=1;
	         if(visited[i]||str.charAt(i)==' ' )
	         {
	             continue;
	         }
	         for(int j=i+1;j<str.length();j++)
	         {
	             if(str.charAt(i)==str.charAt(j))
	             {
	                 count=count+1;
					 visited[j]=true;
	             }
	         }
	         System.out.println(str.charAt(i) + "=" + count);
	     }
	     
	}
	
}
