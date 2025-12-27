package Java_03_Loop;

import java.util.Scanner;

public class Decreasing
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Decreasing loop");
        System.out.print("Enter value: ");
        int n = sc.nextInt();
        int i;
        for (i=n; i>=1; i--)
        {
            System.out.print(i+" ");
        }
    }
}
