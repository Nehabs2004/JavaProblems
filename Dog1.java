interface Animal 
{
  abstract void sound();
}
public class Dog1 implements Animal 
{
    public void sound()
    {
        System.out.println("Animal Makes sound");
    }
    public static void main(String args[])
    {
        Dog1 d = new Dog1();
        d.sound();
    }
}