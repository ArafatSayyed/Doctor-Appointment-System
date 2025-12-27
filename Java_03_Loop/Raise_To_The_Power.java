package Java_03_Loop;

import java.util.Scanner;

public class Raise_To_The_Power
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("a raise to the power b");
        System.out.print("Enter number: ");
        int a = sc.nextInt();
        System.out.print("Enter power: ");
        int b = sc.nextInt();
        int pow = 1, i;
        for (i = 1; i <= b; i++)
        {
            pow *= a;
        }
        System.out.println(pow);
    }
}
