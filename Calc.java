public class Calc
{
    public void div(int x,int y)
    {
         System.out.println("Division is " +(x/y));
         
    }
    public static void main(String args[])
    {
        
        int arr[] = new int[10];
         Calc c = new Calc ();
         try{
             
         
         //c.div(20,0);
         arr[15]=66;
         }
         catch(ArithmeticException e)
         {
             System.out.println("Enter non zero value");
         }
         catch(ArrayIndexOutOfBoundsException ae)
         {
             System.out.println("Check arra size");
         }
    }
} 
