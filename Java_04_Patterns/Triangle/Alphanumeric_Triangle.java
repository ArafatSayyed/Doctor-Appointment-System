package Java_04_Patterns.Triangle;

import java.util.Scanner;
// galat h
public class Alphanumeric_Triangle
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Alphanumeric Triangle");
        System.out.print("Enter size: ");
        int n = sc.nextInt();
        int i, j;
        for (i = 1; i <= n; i++)
        {
            for (j = 1; j <= n + 1 - i; j--)
            {
                System.out.print(" * ");
            }
            System.out.println();
        }
    }
}
