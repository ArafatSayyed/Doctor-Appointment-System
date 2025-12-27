package Java_01_Basic;

import java.util.Scanner;

public class Sum
{
    public static void main(String[] args)
    {
        int s;
        System.out.println("Sum of Three Numbers");
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter First Number: ");
        int a = sc.nextInt();
        System.out.print("Enter Second Number: ");
        int b = sc.nextInt();
        System.out.print("Enter Third Number: ");
        int c = sc.nextInt();
        s = a + b + c;
        System.out.print("Sum of number is: ");
        System.out.print(s);
    }
}
