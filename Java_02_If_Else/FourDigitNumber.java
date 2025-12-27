package Java_02_If_Else;

import java.util.Scanner;

public class FourDigitNumber
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Checking number is 4 digit or not");
        System.out.print("Enter number: ");
        int n = sc.nextInt();
        if (n>999)
        {
            System.out.println("Four digit");
        }
        else
        {
            System.out.println("Not 4 digit");
        }
    }
}
