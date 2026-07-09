public class Even {
    public static void main(String[] args) {
        int cnteven=0;
        int cntodd=0;
        for(int i=1;i<=10;i++)
        {
            if(i%2==0)
            {
               
                cnteven++;

            }
            else
            {
               
                cntodd++;
            }
        }
        System.out.println("Count of even numbers: " + cnteven);
        System.out.println("Count of odd numbers: " + cntodd);
    }
}
