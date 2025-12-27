package Java_02_If_Else;

import java.util.Scanner;

public class Divisible_By_Five_And_Three
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Checking number is divisible by five and 3");
        System.out.print("Enter number: ");
        int n = sc.nextInt();
        // 3
        if (n % 3 == 0 && n % 5 == 0)
        {
            System.out.println("This number is  divisible with both number 3 and 5");
        }
        else if (n % 3 != 0 && n % 5 != 0)
        {
            System.out.println("This number is not divisible with both number 3 and 5");
        }
        else if (n % 3 == 0)
        {
            System.out.println("Divisible by 3");
        }
        else if (n % 5 == 0)
        {
            System.out.println("Divisible by 5");
        }
    }
}
