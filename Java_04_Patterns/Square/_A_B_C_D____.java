package Java_04_Patterns.Square;

import java.util.Scanner;

public class _A_B_C_D____
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Printing 1 2 3 4 .....");
        System.out.print("Enter number: ");
        int n = sc.nextInt();
        int i, j, ch, a;
        for (i = 1; i <= n; i++)
        {
            for (j = 1; j <= n; j++)
            {
                System.out.print((char)(j+64) +" ");
            }
            System.out.println();
        }
    }
}
