package Java_01_Basic;

public class T_S_A_OF_Cuboid
{
    public static void main(String[] args)
    {
        double l, b, h, tsa;
        l = 3;
        b = 5;
        h = 8;
        tsa = 2 * (l * b + b * h + l * h);
        System.out.println(tsa);
    }
}
