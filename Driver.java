
abstract class Car{
    final void brandname()
    {
        System.out.println("BMW");
        
    }
    void color()
    {
        System.out.println("Blue color");
 
 
    }
    abstract void start();
    abstract void stop();
}
public class Driver extends Car{
   
    void start()
    {
        System.out.println("used to start with key");
    }
    void stop()
    {
        System.out.println("used to stop with key");
    }
    public static void main (String args[])
    {
        Driver d = new Driver();
        d.brandname();
        d.color();
        d.start();
        d.stop();
    }
}

