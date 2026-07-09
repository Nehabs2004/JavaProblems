interface Bird
{
  public void eat();
  public void fly();
}
class Peacock implements Bird{
    
    public void eat()
    {
        System.out.println("Eats Flowers");
        
    }
    public void fly()
    {
        System.out.println("Flies Fast");
    }
    
    public static void main(String args[])
    {  
        Peacock p = new Peacock();
        p.eat();
        p.fly();
        
    }
} 
    

