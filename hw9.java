/*Product of digits */
public class hw9 {
    public static void main(String[] args) {
        int n = 123;
        int prod = 1;

        while(n>0)
        {
           int  digit = n%10;
            prod = prod*digit;
           n= n/10;
        }
        System.out.println("Product of digits: " + prod);
    }
    
}
