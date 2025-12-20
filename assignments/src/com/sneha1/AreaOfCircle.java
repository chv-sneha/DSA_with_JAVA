package com.sneha1;
import java.util.Scanner;

public class AreaOfCircle {
    public static void main(String[] args) {
        // Q : Area Of Circle Java Program
        // Area of circle : (pi * r * r )
        Scanner sc = new Scanner(System.in);
        double radius = sc.nextDouble();

//        double area = (float) (3.14 * radius * radius );
        double area = ( Math.PI * radius * radius );
        System.out.println(area);
    }
}
