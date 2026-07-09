

import java.util.*;
public class eg1 {
public static void main(String[] args) {
Scanner sc=new Scanner(System.in);
System.out.println("Enter a mark");
int mark=sc.nextInt();
if(mark>=40 && mark<=59)
{
	System.out.println("Pass");
}
else if(mark>=60 && mark<=69)
{
	System.out.println("Second Class");
}
else if(mark>=70 && mark<=79)
{
	System.out.println("First Class");
}
else if(mark>=80 && mark<=100)
{
	System.out.println("Distinction");
}
else
{
	System.out.println("Fail");
}
}
}
