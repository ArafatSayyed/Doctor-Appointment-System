package Java_04_Patterns.Square;

import java.util.Scanner;

public class _1_2_3_4_____
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Printing 1 2 3 4 .....");
        System.out.print("Enter number: ");
        int n = sc.nextInt();
        int i, j;
        for (i = 1; i <= n; i++)
        {
            for (j = 1; j <= n; j++)
            {
                System.out.print(j+" ");
            }
            System.out.println();
        }
    }
}
