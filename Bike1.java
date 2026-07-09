interface Vehicle{
    abstract void start();
    
    
}
class Car implements Vehicle
{
    public void start()
    {
        System.out.println("The Car Starts");
    }
}
public class Bike1 implements Vehicle
{
    public void start()
    {
        System.out.println("The Bike Starts");
    }
    public static void main(String args[])
    {
        Bike1 b = new Bike1();
        b.start();
        Car c = new Car();
        c.start();
    }
}