package Java_02_If_Else;

import java.util.Scanner;

public class Quadrant
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Checking Quadrant");
        System.out.print("Enter value of x: ");
        int x = sc.nextInt();
        System.out.print("Enter value of y: ");
        int  y = sc.nextInt();
        if (x>0 && y>0)
        {
            System.out.println("First Quadrant");
        }
        else if (x<0 && y>0)
        {
            System.out.println("Second Quadrant");
        }
        else if (x<0 && y<0)
        {
            System.out.println("Third Quadrant");
        }
        else if (x>0 && y<0)
        {
            System.out.println("Fourth Quadrant");
        }
        else if (x == 0 && y>0)
        {
            System.out.println("y - axis");

        }
        else if (x>0 && y == 0)
        {
            System.out.println("x - axis");
        }
        else
        {
            System.out.println("Origin");
        }
    }
}
