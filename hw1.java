/*1. Find maximum of 2, 3, and 4 numbers using ternary operator
   Write a program to determine the maximum among 2, 3, and 4 integers using ternary operator.*
   Sample Input: 5 8 3 10
   Sample Output: Maximum: 10
 */

import java.util.Scanner;
public class hw1{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int m = sc.nextInt();
        int p = sc.nextInt();
        int q = sc.nextInt();
        System.out.println((n>m && n>p && n>q) ? n : (m>n && m>p && m>q) ? m : (p>n && p>m && p>q) ? p : q);
        
    }
}