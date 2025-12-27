package Java_04_Patterns.Flipped_Triangle;

import java.util.Scanner;

public class Flipped_Alphabet_Triangle
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Alphabet Flipped Triangle");
        System.out.print("Enter size: ");
        int n = sc.nextInt();
        int i, j;
        for (i = 1; i <= n; i++) {
            for (j = 1; j <= n + 1 - i; j++)
            {
                System.out.print((char) (64 + i) + " ");
            }
            System.out.println();
        }
    }
}
