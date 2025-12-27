package Java_03_Loop;

public class Continue
{
    public static void main(String[] args)
    {
        int i;
        for (i = 1; i <= 20; i++)
        {
            System.out.print(i+" ");
            System.out.println();
            if (i == 13) continue;
            System.out.println("Good morning");
        }
    }
}
