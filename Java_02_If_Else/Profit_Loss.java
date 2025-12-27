package Java_02_If_Else;

import java.util.Scanner;

public class Profit_Loss
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Checking seller make profit,loss,null");
        System.out.print("Enter selling price: ");
        int s = sc.nextInt();
        System.out.print("Enter cost price: ");
        int c = sc.nextInt();
        int p;
        if (s>c)
        {
            System.out.println("Profit of "+(s-c) +" rupees");
        }
        else if (s<c)
        {
            System.out.println("loss of "+(c-s) +" rupees");
        }
        else
        {
            System.out.println("No profit,No loss");
        }
    }
}
