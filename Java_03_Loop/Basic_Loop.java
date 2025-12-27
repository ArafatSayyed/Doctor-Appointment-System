package Java_03_Loop;

import java.util.Scanner;

public class Basic_Loop
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Basic Loop");
        System.out.print("Enter value: ");
        int n = sc.nextInt();
        int i;
        for (i = 1; i <= n; i++)
        {
            System.out.println(i);
        }
    }
}
