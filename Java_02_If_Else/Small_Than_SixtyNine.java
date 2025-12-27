package Java_02_If_Else;

import java.util.Scanner;

public class Small_Than_SixtyNine
{
    public static void main(String[] args)
    {
        Scanner sc = new  Scanner(System.in);
        System.out.println("Checking magnitude of a number is greater than sixty nine or not");
        System.out.print("Enter number: ");
        int n = sc.nextInt();
        if (n<0)
        {
            n = n * -1;
            if (n < 69)
            {
                System.out.println("Less than 69");
            }
            else
            {
                System.out.println("Greater than 69");
            }
        }
        else if (n < 69)
        {
            System.out.println("Less than 69");
        }
        else if (n > 69)
        {
            System.out.println("Greater than 69");

        }
        else
        {
            System.out.println("Equal to 69");
        }
    }
}
