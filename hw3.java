/*3. Check if a character is an alphabet or not
   Write a program to check whether the given character is an alphabet.*
   Sample Input: A
   Sample Output: Alphabet
 */
import java.util.Scanner;
public class hw3 {
    public static void main(String[] args) {
      Scanner sc = new Scanner(System.in);
        char ch = sc.next().charAt(0);
        if((ch>='a' && ch<='z') || (ch>='A' && ch<='Z'))
        {
            System.out.println("Alphabet");
        }
        else
        {
            System.out.println("Not an Alphabet");
        }
    }
}
