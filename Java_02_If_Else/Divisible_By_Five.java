package Java_02_If_Else;

import java.util.Scanner;

public class Divisible_By_Five
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Checking number is divisible by five or not");
        System.out.print("Enter number: ");
        int n = sc.nextInt();
        if (n % 5 == 0)
        {
            System.out.println("Divisible");
        }
        else
        {
            System.out.println("Not Divisible");
        }
    }
}
