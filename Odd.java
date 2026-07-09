public class Odd {
    public static void main(String[] args) {
        int ecnt =0;
        int ocnt =0;
        for(int i=2;i<=10;i=i+2)
        {
            ecnt++;
        }
        System.out.println("Count of even numbers: " + ecnt);
        for(int i=1;i<=10;i=i+2)
        {
            ocnt++;
        }
        System.out.println("Count of odd numbers: " + ocnt);
    }
    
}
