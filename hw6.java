/*6. Reverse a number
   Write a program to reverse an integer.
   Sample Input: n = 12345
   Sample Output: Reversed number: 54321
 */

public class hw6 {
    public static void main(String[] args) {
        
        int n = 12345; // Example number
        int reverse = 0;
        while (n != 0) {
            int digit = n % 10; // Get the last digit
            reverse = reverse * 10 + digit; // Append the digit to the reversed number
            n /= 10; // Remove the last digit
        }

        System.out.println("Reversed number: " + reverse);

    }
    
}
