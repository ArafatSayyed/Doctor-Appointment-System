package Java_03_Loop;

public class Odd_Number_Divisible_By_Three_From_One_To_Hundred
{
    public static void main(String[] args)
    {
        int i, a;
        for (i = 0; i <= 100; i++)
        {
            if (i/3 == 0)
            {
                System.out.print(i+" ");
            }
        }
    }
}
