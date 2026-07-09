interface Animal{
    public abstract void eat();
    public void run();
}
public class Tiger implements Animal{
    public void eat()
    {
        System.out.println("Eats only Non Veg");
        
    }
    public void run()
    {
        System.out.println("runs Fast");
        
    }
    public static void main (String args[])
    {
        Tiger t = new Tiger();
        t.eat();
        t.run();
    }
}