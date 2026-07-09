/******************************************************************************

Welcome to GDB Online.
GDB online is an online compiler and debugger tool for C, C++, Python, Java, PHP, Ruby, Perl,
C#, OCaml, VB, Swift, Pascal, Fortran, Haskell, Objective-C, Assembly, HTML, CSS, JS, SQLite, Prolog.
Code, Compile, Run and Debug online from anywhere in world.

*******************************************************************************/
import java.util.*;
 class Animal
{
    int legs=4;
    void eat()
    {
        System.out.println("Eats V and Nv");
    }
}


class Tiger extends Animal
{
    int legs= 2;
		    
	 void eat()
    {  
        System.out.println("Tiger has "+super.legs+" legs");
        super.eat();
        System.out.println("Eats only non veg");
    }
	    
	    void run()
    {
        System.out.println("Tiger runs very fast");
        
    }
}

public class Monkey extends Tiger
    {
            void eat()
            {
                super.eat();
                System.out.println("Eats bananas");
            }
    
    public static void main(String[] args) {

    
    
	   Monkey k = new Monkey();
       k.eat();
       
    } 
	     
	}
	

