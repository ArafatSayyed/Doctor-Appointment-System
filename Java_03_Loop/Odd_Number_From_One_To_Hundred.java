package Java_03_Loop;

public class Odd_Number_From_One_To_Hundred
{
    public static void main(String[] args)
    {
        int i;
        for (i = 0; i <= 100; i++)
        {
            if (i % 2 != 0)
            {
                System.out.print(i+" ");
            }
        }
    }
}
