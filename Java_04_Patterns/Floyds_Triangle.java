package Java_04_Patterns;

import java.util.Scanner;

public class Floyds_Triangle
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Floyd Triangle");
        System.out.print("Enter size: ");
        int n = sc.nextInt();
        int i, j, a;
        a = 1;
        for (i = 1; i <= n; i++)
        {
            for (j = 1; j <= i; j++)
            {
                System.out.print(a+" ");
                a++;
            }
            System.out.println();
        }
    }
}
