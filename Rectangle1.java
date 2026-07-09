interface Shape{
    abstract void draw();
}
class Circle implements Shape
{
    public void draw()
    {
        System.out.println("Circle");
    }
}
class  Rectangle1 implements Shape
{
    public void draw()
    {
        System.out.println("Rectangle");
    }
    public static void main(String args[])
    {
        Rectangle1 r = new Rectangle1();
        r.draw();
        Circle c = new Circle();
        c.draw();
    }
}