package Java_01_Basic;

import java.util.Scanner;

public class SquareOfNumber
{
    public static void main(String[] args)
    {
        int s;
        System.out.println("Square");
        System.out.print("Enter the value: ");
        Scanner sc = new Scanner(System.in);
        int x = sc.nextInt();
        s = x * x;
        System.out.print("Square of given number is: ");
        System.out.println(s);
    }
}
