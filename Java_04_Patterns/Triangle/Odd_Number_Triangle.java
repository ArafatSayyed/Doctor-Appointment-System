package Java_04_Patterns.Triangle;

import java.util.Scanner;

public class Odd_Number_Triangle
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Odd number triangle");
        System.out.print("Enter size: ");
        int n = sc.nextInt();
        int i, j, a;
        a = 1;
        for (i = 1; i <= n; i++)
        {
            for (j = 1; j <= i; j++)
            {
                System.out.print(2 * j - 1 +" ");
                //if (j % 2 != 0)
                //{
                    //System.out.print(j+" ");
                //}
            }
            System.out.println();
        }
    }
}

