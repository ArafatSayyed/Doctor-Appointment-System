package Java_03_Loop;

import java.util.Scanner;

public class G_P
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("G P Series");
        System.out.print("Enter first value: ");
        int a = sc.nextInt();
        System.out.print("Enter ratio: ");
        int r = sc.nextInt();
        System.out.print("Enter nth term: ");
        int n = sc.nextInt();
        int i;
        for (i = 1; i <= n; i++)
        {
            System.out.print(a+" ");
            a *= r;
        }
    }
}
