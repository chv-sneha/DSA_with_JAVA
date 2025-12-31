package com.functions;
import java.util.*;

// Define a method that returns the product of two numbers entered by user.

public class ProductOfTwo {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int a = input.nextInt();
        int b = input.nextInt();
        System.out.println(prod(a,b));
    }

    public static int prod(int a, int b) {
        return a * b;
    }
}
