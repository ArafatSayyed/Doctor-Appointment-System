package Java_04_Patterns.Triangle;

import java.util.Scanner;

public class Capital_Alphabet_Triangle_Different_Line_Different_Letter
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Capital Alphabet Triangle Different Line Different Letter");
        System.out.print("Enter size: ");
        int n = sc.nextInt();
        int i, j;
        for (i = 1; i <= n; i++)
        {
            for (j = 1; j <= i; j++)
            {
                System.out.print((char) (i+64) +" ");
            }
            System.out.println();
        }
    }
}
