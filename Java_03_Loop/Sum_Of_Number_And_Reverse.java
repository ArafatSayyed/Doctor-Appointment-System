package Java_03_Loop;

import java.util.Scanner;
//wrong
public class Sum_Of_Number_And_Reverse
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Sum of number and reverse");
        System.out.print("Enter number: ");
        int n = sc.nextInt();
        int sum = 0, r = 0;
        while (n != 0)
        {
            r *= 10;
            r += n%10;
            n /= 10;
            if (n < 0)
                n = -1*n;
            sum += r%10;
            n /= 10;
        }
        System.out.println(r);
        System.out.println(sum);
    }
}
