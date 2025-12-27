package Java_04_Patterns.Rectangle;
import java.util.Scanner;
public class Rectangle
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Printing rectangle");
        System.out.print("Enter no of rows: ");
        int r = sc.nextInt();
        System.out.print("Enter no of columns: ");
        int c = sc.nextInt();
        int i, j;
        for (i = 1; i <= r; i++)// kitni line hogi
        {
            for (j = 1; j <= c; j++)// har line ma kitna star hoga
            {
                System.out.print(" * ");
            }
            System.out.println();
        }
    }
}
