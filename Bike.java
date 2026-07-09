class Vehicle {
  
    void start()
    {
        
        System.out.println("3");
    }
}
class Car extends Vehicle
{
    void start()
    {
       
        System.out.println("2");
    }
    
}
public class Bike extends Vehicle
{
    void start()
    {  
        super.start();
        System.out.println("1");
    }
    public static void main (String args[])
    {
        Bike b = new Bike();
        b.start();
        Car c = new Car();
        c.start();
    }
}