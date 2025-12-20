package com.sneha1;
import java.util.Scanner;

public class AreaOfRhombus {
    public static void main(String[] args) {
        // Q : Area Of Rhombus
        Scanner sc = new Scanner(System.in);
        double d1 = sc.nextDouble();
        double d2  = sc.nextDouble();

        /*
             d1 = diagonal 1
             d2 = diagonal 2
         */

        double area = ( 0.5 * d1 * d2 ) ;
        System.out.println(area);
    }
}
