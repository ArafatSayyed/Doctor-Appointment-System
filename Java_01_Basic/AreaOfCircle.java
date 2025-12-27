package Java_01_Basic;

import java.util.Scanner;

public class AreaOfCircle
{
    public static void main(String[] args)
    {
        double a;
        Scanner sc = new Scanner(System.in);
        System.out.println("Area of Circle");
        System.out.print("Enter r: ");
        double r = sc.nextInt();
        a = 3.141592 * r * r;
        System.out.println("Area is: "+a);
    }
}
