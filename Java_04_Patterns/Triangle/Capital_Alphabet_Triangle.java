package Java_04_Patterns.Triangle;

import java.util.Scanner;

public class Capital_Alphabet_Triangle
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Capital alphabet triangle");
        System.out.print("Enter number: ");
        int n = sc.nextInt();
        int i, j;
        for (i = 1; i <= n; i++)
        {
            for (j = 1; j <= i; j++)
            {
                System.out.print((char) (j+64)+" ");
            }
            System.out.println();
        }
    }
}
