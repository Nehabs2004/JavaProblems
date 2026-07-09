
/*4. Swap two numbers using a temporary variable
   Write a program to swap two integers using a temporary variable.*
   Sample Input: a = 5, b = 10
   Sample Output: a = 10, b = 5
 */
public class hw4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();
        int temp = a;
        a = b;
        b = temp;
        System.out.println("a = " + a + ", b = " + b);
    }
}
