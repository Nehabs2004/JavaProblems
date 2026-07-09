class Person {
  
    String name = "Neha";
    int age = 21;
}
public class Student extends Person
{
    int rollno = 44;
    
    void display()
    {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);  
        System.out.println("Roll No: " + rollno); 
    }
    public static void main(String args[])
    {
         Student s = new Student();
         s.display();
        
    }
} 
    

