import java.util.*;
import java.io.*;
class Pattern2
{
    public static void main(String args[])
    {
        int i,j;
      for(i=1;i<=3;i++)
      {
        for(j=i;j<3;j++)
        {
            System.out.print(" ");
        }
        for(j=1;j<=(2*i-1);j++)
        {
            if(j==1||j==(2*i-1))
            {
                System.out.print("*");
            }
            else
            {
                System.out.print(" ");
            }

        }
        System.out.println();
      }
      for(i=2;i>=1;i--)
      {
        for(j=3;j>i;j--)
        {
            System.out.print(" ");
        }
        for(j=1;j<=(2*i-1);j++)
        {
            if(j==1 || j==(2*i-1))
            {
                System.out.print("*");
            }
            else
            {
                 System.out.print(" ");
            }
        }
        System.out.println();
      }
      
        
      
    }
}