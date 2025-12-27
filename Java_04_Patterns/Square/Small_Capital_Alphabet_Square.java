package Java_04_Patterns.Square;

import java.util.Scanner;

public class Small_Capital_Alphabet_Square
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Small Capital Alphabet Square");
        System.out.print("Enter size: ");
        int n = sc.nextInt();
        int i,j;
        for (i = 1; i <= n; i++)
        {
            for (j = 1; j <= n; j++)
            {
                if (i % 2 == 0)
                {
                    System.out.print((char) (96+i));
                }
                else
                {
                    System.out.print((char) (64+i));
                }
            }
            System.out.println();
        }
    }
}
