package Java_04_Patterns.Square;

import java.util.Scanner;

public class Square_1_1_1_1______
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("1 1 1 1 .....");
        System.out.print("Enter number: ");
        int n = sc.nextInt();
        int i, j;
        for (i = 1; i <= n; i++)
        {
            for (j = 1; j <= n; j++)
            {
                System.out.print(i);
            }
            System.out.println();
        }
    }
}
