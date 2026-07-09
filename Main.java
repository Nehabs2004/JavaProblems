

import java.util.*;
public class Main
{
	public static void main(String[] args) {
	    boolean flag;
	    Scanner sc = new Scanner(System.in);
	    int n = sc.nextInt();
        for(int i=2;i<=n;i++)
        {
            flag = true;
            for(int j=2;j*j<=i;j++)
            {
                if(i%j==0)
                {
                    flag = false;
                    break;
                }
            }
            if(flag)
            {
                System.out.println(i);
            }
        }
}
}







import java.util.*;
public class Main
{
	public static void main(String[] args) {
	    boolean flag;
	    Scanner sc = new Scanner(System.in);
	    int n = sc.nextInt();
	     flag = true;
        for(int i=2;i*i<=n;i++)
        {
            if(n%i ==0)
            {
                flag = false;
                break;
            }
        }
        if(flag== false || n==0 || n==1)
        {
            System.out.println("not prime");
        }
        else{
            System.out.println(" prime");
        }
}
}