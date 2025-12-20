package com.sneha3;
import java.util.Scanner;

public class DistanceBetweenTwoPoints {
    public static void main(String[] args) {
        // Q : Calculate Distance Between Two Points

        Scanner sc = new Scanner(System.in);
        double x1 = sc.nextDouble();
        double y1 = sc.nextDouble();

        double x2 = sc.nextDouble();
        double y2 = sc.nextDouble();

        double dis = (Math.sqrt ( (x1-x2)*(x1-x2) + (y1-y2)*(y1-y2) ) );
        System.out.println("The discount of this product is " + dis);
    }
}
