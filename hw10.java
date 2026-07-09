/*convert integer to binary */
public class hw10 {
    public static void main(String argd[])
    {
        int n = 10; // Example integer
        String binary = "";

        while (n > 0) {
            int remainder = n % 2; // Get the remainder (0 or 1)
            binary = remainder + binary; // Prepend the remainder to the binary string
            n /= 2; // Divide n by 2
        }

        System.out.println("Binary representation: " + binary);
    }


    
}
