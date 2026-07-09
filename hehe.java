import java.util.Scanner;
public class hehe {
    public static void main(String[] args) {
    System.out.println("Enter a number: ");
    Scanner sc = new Scanner(System.in);
    int num = sc.nextInt();
    System.out.println("You entered: " + num);
    if(num<=1)
    {
        System.out.println(num + " is not a prime number.");
    }
    else
    {
        boolean isPrime = true;
        for(int i=2;i<=num/2;i++)
        {
            if(num%i==0)
            {
                isPrime=false;
                break;
            }
        }
        if(isPrime)
        {
            System.out.println(num + " is a prime number.");
        }
        else
        {
            System.out.println(num + " is not a prime number.");
        }
    }
    
}
}

