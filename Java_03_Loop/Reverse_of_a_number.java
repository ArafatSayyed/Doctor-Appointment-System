package Java_03_Loop;

import java.util.Scanner;

public class Reverse_of_a_number
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Reverse of a number");
        System.out.print("Enter number: ");
        int n = sc.nextInt();
        int r = 0;
        while (n != 0)
        {
            r *= 10;
            r += n%10;
            n /= 10;
        }
        System.out.println(r);
    }
}
