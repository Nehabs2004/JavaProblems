public class eg2 {
    public static void main(String[] args) {
         /*for(int i=0;i<=5;i++)
        {
            System.out.println(i);
        }*/
       /*int i=0;
       while (i<=5) {
        System.out.println(i);
        i++; 
    }*/
    /*int i=0;
    do{
        System.out.println(i);
        i++;
       
    }while(i<=5); */

    String day = "ABC";
    switch (day) {
        case "Monday":
            System.out.println("Today is Monday");
            break;
        case "Tuesday":
            System.out.println("Today is Tuesday");
            break;
        case "Wednesday":
            System.out.println("Today is Wednesday");
            break;
        case "Thursday":
            System.out.println("Today is Thursday");
            break;
        case "Friday":
            System.out.println("Today is Friday");
            break;
        case "Saturday":
            System.out.println("Today is Saturday");
            break;
        case "Sunday":
            System.out.println("Today is Sunday");
            break;
        default:
            System.out.println("Invalid day");

    }
    }
}
