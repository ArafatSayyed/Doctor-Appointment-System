package Java_04_Patterns.Square;

import java.util.Scanner;

public class Square_A_A_A_A_A_____
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("A A A A A ");
        System.out.print("Enter value: ");
        int n = sc.nextInt();
        int i, j;
        for (i = 1; i <= n; i++)
        {
            for (j = 1; j <= n; j++)
            {
                System.out.print((char)(i+64)+" ");
            }
            System.out.println();
        }
    }
}
