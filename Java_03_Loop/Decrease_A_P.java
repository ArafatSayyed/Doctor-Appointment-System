package Java_03_Loop;

import java.util.Scanner;
//not correct
public class Decrease_A_P
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Decreasing A P");
        System.out.print("Enter first term: ");
        int a = sc.nextInt();
        System.out.print("Enter common difference: ");
        int d = sc.nextInt();
//        System.out.print("Enter nth term: ");
//        int n = sc.nextInt();
        int i;
        for (i = a; i >= 0; i--)
        {
            System.out.print(a+" ");
            a -= d;
        }
    }
}
