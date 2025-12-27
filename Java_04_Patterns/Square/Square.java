package Java_04_Patterns.Square;

import java.util.Scanner;

public class Square
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Printing Square");
        System.out.print("Enter size of square: ");
        int n = sc.nextInt();
        int i, j;
        for (i = 1; i <= n; i++)
        {
            for (j =1; j <= n; j++)
            {
                System.out.print(" * ");
            }
            System.out.println();
        }
    }
}
