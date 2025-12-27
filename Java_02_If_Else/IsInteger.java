package Java_02_If_Else;

import java.util.Scanner;
//Take real number input and check if it is an integer or not
public class IsInteger
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Checking number is integer or not");
        System.out.print("Enter number: ");
        double n = sc.nextDouble();
        int x = (int)n;
        if (n - x == 0)
        {
            System.out.println("Integer");
        }
        else
        {
            System.out.println("Not integer");
        }
    }
}
