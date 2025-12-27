package Java_02_If_Else;

import java.util.Scanner;

public class Profit_Loss_In_Percentage
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Checking profit and loss in percentage");
        System.out.print("Enter Cost price: ");
        int c = sc.nextInt();
        System.out.print("Enter selling price: ");
        int s = sc.nextInt();
        int p, l, a, b;
        p = s - c;
        a = (p*100)/c;
        l = c - s;
        b = (l*100)/c;
        if (s>c)
        {
            System.out.println("Profit: " +p +" percentage is: " +a);
        }
        else if (c>s)
        {
            System.out.println("loss: " +l +" percentage is: " +b);
        }
        else
        {
            System.out.println("No profit, no loss");
        }
    }
}
