package Lessons.ScannerClass;

import java.util.*;

public class Scanner2
{
    public static void main(String[]args)
    {

        Scanner keysIn = new Scanner(System.in);
        double i1 = keysIn.nextDouble();
        double i2 = keysIn.nextDouble();
        System.out.println("i1= " + i1);
        System.out.println("i2= " + i2);
        System.out.println("i1 + i2= " + (i1 + i2));

    }
}
