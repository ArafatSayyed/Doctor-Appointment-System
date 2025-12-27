package Java_01_Basic;

import java.util.Scanner;

public class SI
{
    public static void main(String[] args)
    {
        double si;
        Scanner sc = new Scanner(System.in);

        System.out.println("Simple Interst");
        System.out.print("Enter principal: ");
        double p = sc.nextInt();
        System.out.print("Enter rate of interst: ");
        double r = sc.nextInt();
        System.out.print("Enter time period in year: ");
        double t = sc.nextInt();
        si = (p * r * t) / 100;
        System.out.print("Simple interst is: ");
        System.out.print(si);
    }
}
