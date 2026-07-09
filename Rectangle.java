class Shape
{
    void print()
    {
        System.out.println("The shapes are Circle and Rectangle");
    }
}
class Circle extends Shape
{
    int r= 2;
   double area()
   {
       return 3.14*r*r;
   }
}
public class Rectangle extends Shape
{ 
    int l=10;
    int b=5;
    int area()
    {
        super.print();
        return l*b;
    }
    public static void main(String args[])
    {
        Rectangle r = new Rectangle();
        System.out.println("Area of Rectangle: " + r.area());
         Circle c = new Circle();
         System.out.println("Area of Circle: " + c.area());
        
        
    }
}