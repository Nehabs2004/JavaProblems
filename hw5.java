/*5. Swap two numbers without using a temporary variable
   Write a program to swap two integers without using a temporary variable.*
   Sample Input: a = 5, b = 10
   Sample Output: a = 10, b = 5
 */

import java.util.Scanner;
public class hw5 {  
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();
        a = a + b; // a now holds the sum of a and b
        b = a - b; // b now holds the original value of a
        a = a - b; // a now holds the original value of b
        System.out.println("a = " + a + ", b = " + b);
    }
}
