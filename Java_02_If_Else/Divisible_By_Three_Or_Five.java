package Java_02_If_Else;

import java.util.Scanner;

public class Divisible_By_Three_Or_Five
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Checking number is divisible by three or five");
        System.out.print("Enter number: ");
        int n = sc.nextInt();
        if (n%3 == 0 || n%5 == 0)
        {
            System.out.println("Divisible by 3 or 5");
        }
        else
        {
            System.out.println("Not Divisible by 3 or 5");
        }
    }
}
