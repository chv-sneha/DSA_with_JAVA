package com.functions;
import java.util.Scanner;

// Write a program to print the circumference and area of a circle
// of radius entered by user by defining your own method.

public class Circumference {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        double r =  input.nextDouble();
        System.out.println(circum(r));
        System.out.println(area(r));
    }

    public static double circum(double r) {
        return Math.PI * r * 2;
    }

    public static double area(double r){
        return Math.PI * r * r;
    }
}
