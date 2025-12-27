package Java_03_Loop;

import java.util.Scanner;

public class AP
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("A_P");
        System.out.print("Enter first term: ");
        int a = sc.nextInt();
        System.out.print("Enter common difference: ");
        int d = sc.nextInt();
        System.out.print("Enter nth term: ");
        int n = sc.nextInt();
        int i;
        for (i = 1; i <= n; i++)
        {
            System.out.print(a+" ");
            a += d;
        }
    }
}
