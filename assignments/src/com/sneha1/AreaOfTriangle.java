package com.sneha1;
import java.util.Scanner;

public class AreaOfTriangle {
    public static void main(String[] args) {
        // Q : Area Of Triangle
        Scanner sc = new Scanner(System.in);
        double breadth = sc.nextDouble();
        double height = sc.nextDouble();


        double areaa = ( 0.5 * breadth * height ) ;
        System.out.println(areaa);

        // Q : Area Of Isosceles Triangle

        // a = length of equal sides , in isosceles : two sides are equal
        // b = base

        double a = sc.nextDouble();
        double b = sc.nextDouble();

        double area = ( ( b / 4.0 ) * ( Math.sqrt ( ( 4 * a * a ) - ( b * b ) ) ) ) ;
        System.out.println(area);

        // Q : Area Of Equilateral Triangle
        double area1 = ( (Math.sqrt(3))  * a * a) ;
        System.out.println(area1);



    }
}
