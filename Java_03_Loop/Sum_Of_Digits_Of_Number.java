package Java_03_Loop;

import java.util.Scanner;

public class Sum_Of_Digits_Of_Number
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Sum of digits of number");
        System.out.print("Enter number: ");
        int n = sc.nextInt();
        //System.out.println(sum); ki place pr likh skta hai
        //System.out.println((sum>0) ? sum : -sum);
//        if (n < 0)
//            n = -1*n;
        int sum = 0, i = 1;
        while (n != 0)
        {
            sum += n%10;
            n /= 10;
        }
        System.out.println(sum);
    }
}
