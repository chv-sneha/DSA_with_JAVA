package com.sneha1;
import java.util.Scanner;

public class AreaOfRectangle {
    public static void main(String[] args) {
        // Q : Area Of Rectangle Program
        Scanner sc = new Scanner(System.in);
        double length = sc.nextDouble();
        double breadth = sc.nextDouble();
        double area = ( length * breadth  ) ;
        System.out.println(area);
    }
}
