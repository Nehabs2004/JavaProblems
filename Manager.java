 class Employee
{
    
}
public class Manager extends Employee
{
     int salary = 50000;
     int bonus = 1000;
      int  calculate()
      {
          return salary+bonus;
      }
    
    
    public static void main(String args[])
    {
        Manager m = new Manager();
        System.out.println(m.calculate());
        
    }
}