package Java_02_If_Else;

import java.util.Scanner;

public class Perimeter_Area
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Area of rectangle is greater than its perimeter");
        System.out.print("Enter length: ");
        int l = sc.nextInt();
        System.out.print("Enter width: ");
        int w = sc.nextInt();
        int a, p;
        a = l * w;
        p = 2*(l + w);
        if (a>p)
        {
            System.out.println("Area is greater than perimeter");
        }
        else
        {
            System.out.println("Perimeter is greater than area");
        }
    }
}
