package com.sneha1;
import java.util.Scanner;

public class Perimeters {
    public static void main(String[] args) {
        // Q : Perimeter Of Circle
        // Perimeter (Circumference) = 2πr

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter radius: ");
        double r = sc.nextDouble();

        double perimeter = 2 * Math.PI * r;
        System.out.println("Perimeter of Circle = " + perimeter);



        // Q : Perimeter Of Equilateral Triangle
        //  Perimeter = 3 × a

        Scanner sc1 = new Scanner(System.in);
        double a = sc1.nextDouble();

        double perimeter1 = 3 * a;
        System.out.println("Perimeter of Circle = " + perimeter1);



        // Q : Perimeter Of Parallelogram
        // Perimeter = 2 ( a + b )

        Scanner sc2 = new Scanner(System.in);
        double a1 = sc2.nextDouble();
        double b1 = sc.nextDouble();

        double perimeter2 = 2 * ( a1 + b1 );
        System.out.println("Perimeter of Circle = " + perimeter2);


        // Q : Perimeter Of Rectangle
        // Perimeter = 2 ( l + w )

        Scanner sc3 = new Scanner(System.in);
        double l = sc3.nextDouble();
        double w = sc3.nextDouble();

        double p = 2 * ( l + w );
        System.out.println("Perimeter of Circle = " + p);


        // Q : Perimeter Of Square
        //  Perimeter = 4 × a

        Scanner sc4 = new Scanner(System.in);
        double a2 = sc4.nextDouble();

        double per = 4 * a ;
        System.out.println("Perimeter of Circle = " + per);

        // Q : \Perimeter Of Rhombus
        // Perimeter = 4 × a

        Scanner sci = new Scanner(System.in);
        double a3 = sci.nextDouble();

        double peri = 4 * a3 ;
        System.out.println("Perimeter of Circle = " + peri);

    }
}
