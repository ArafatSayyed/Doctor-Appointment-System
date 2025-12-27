package Java_02_If_Else;

import java.util.Scanner;

public class Even_Odd
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Checking number is either number is even or odd");
        System.out.print("Enter the number: ");
        int n = sc.nextInt();
        if (n % 2 == 0)
        {
            System.out.println("Even");
        }
        else
        {
            System.out.println("Odd");
        }
    }
}
