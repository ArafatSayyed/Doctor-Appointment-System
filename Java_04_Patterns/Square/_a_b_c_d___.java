package Java_04_Patterns.Square;

import java.util.Scanner;

public class _a_b_c_d___
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("a b c d");
        System.out.print("Enter value: ");
        int n = sc.nextInt();
        int i, j;
        for (i = 1; i <= n; i++)
        {
            for (j = 1; j <= n; j++)
            {
                System.out.print((char)(96+j)+" ");
            }
            System.out.println();
        }
    }
}
