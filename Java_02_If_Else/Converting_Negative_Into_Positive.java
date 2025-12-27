package Java_02_If_Else;

import java.util.Scanner;

public class Converting_Negative_Into_Positive
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Negative number into positive number");
        System.out.print("Enter number: ");
        int n = sc.nextInt();

//        method 2
//        if (n < 0)
//        {
//            n = -n;
//            System.out.println(n);
//        }

        if (n >= 0)
        {
            System.out.println(n);
        }
        else
        {
            System.out.println(-n);
        }
    }
}
