/*2. Check if a given integer is positive or negative
   Write a program to check whether the given integer is positive, negative, or zero.*
   Sample Input: -12
   Sample Output: Negative
 */
import java.util.Scanner;
public class hw2 {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        if(n==0)
        {
            System.out.println("Zero");
        }
        else if(n>0)
        {
            System.out.println("Positive");
        }
        else
        {
            System.out.println("Negative");
        }
    }
    
}
