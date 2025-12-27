package Java_02_If_Else;

import java.util.Scanner;

public class Three_Greatest_Number_Using_Ternary_Operator
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Checking three greatest number using ternary operator");
        System.out.print("Enter 1st Value: ");
        int a = sc.nextInt();
        System.out.print("Enter 2nd Value: ");
        int b = sc.nextInt();
        System.out.print("Enter 3rd Value: ");
        int c = sc.nextInt();
        System.out.println((a>b) ? ((a>c) ? a : b ) : ((b>c) ? b : c));


    }
}
