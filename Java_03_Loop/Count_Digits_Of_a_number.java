package Java_03_Loop;

import java.util.Scanner;

public class Count_Digits_Of_a_number
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Counting number of digits");
        System.out.print("Enter number: ");
        int n = sc.nextInt();
        if (n == 0)
            n = 9;
        int count = 0, i = 1;
        while (n != 0)
        {
            n = n / 10;
            count++;
        }
        System.out.println(count);
    }
}
