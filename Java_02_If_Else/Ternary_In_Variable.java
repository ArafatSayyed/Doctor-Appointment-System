package Java_02_If_Else;

import java.util.Scanner;

public class Ternary_In_Variable
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Putting value into new variable");
        System.out.print("Enter value: ");
        int n = sc.nextInt();
        // condition ? sach : jhoot
        System.out.println((n>0) ? 100 : 0);
    }
}
