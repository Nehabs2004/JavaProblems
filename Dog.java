
    
class Animal {
    void eat()
    {
        System.out.println("Animal eat food");
    }
}
public class Dog extends Animal
{
    void bark()
    {
        System.out.println("The dog barks");
    }
    public static void main(String args[])
    {
         Dog d = new Dog();
         d.bark();
         d.eat();
    }
}