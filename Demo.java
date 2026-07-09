 import java.util.Scanner;
 public class Demo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int mark = sc.nextInt();
        if(mark>=40 && mark<=59){
             System.out.println("Pass");
            
        } else if(mark>=60 && mark<=79){
            System.out.println("Second class");
        } else if(mark>=80 && mark<=89){
             System.out.println("First class");
         
        } else if(mark>=90 && mark<=100){
             System.out.println("Distinction");
} else {
    System.out.println("Invalid mark");
}
    }
}