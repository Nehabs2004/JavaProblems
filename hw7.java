/*7. Count the number of digits in a number
   Write a program to count the number of digits in an integer.
   Sample Input: n = 12345678
   Sample Output: Number of digits: 8
 */

public class hw7 {
    public static void main(String[] args) {
    int n =12345678;
    int count=0;
   
while(n>0)
{
    
    n = n/10;
    count = count+1;
   
}    
System.out.println( + count);
}
    
}
