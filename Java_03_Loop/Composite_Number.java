package Java_03_Loop;

import java.util.Scanner;

public class Composite_Number
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Composite number");
        System.out.print("Enter number: ");
        int n = sc.nextInt();
        int i, x = 0;
        for (i = 2; i <= n -1; i++)
        {
            if (n%i == 0)
            {
                x = 1;
                break;
            }
        }
        if (n == 1)
        {
            System.out.println("no prime no composite");
        }
        else if (x == 1)
        {
            System.out.println("Composite number");
        }
        else
        {
            System.out.println("Prime number");
        }
    }
}
