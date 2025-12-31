package com.functions;
import java.util.Scanner;

// Write a program to print the sum of two numbers entered by user by defining your own method.

public class SumOfTwo {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int num1 = input.nextInt();
        int num2 = input.nextInt();
        System.out.println(Sum(num1,num2));
    }

    public static int Sum(int a, int b){
        return a + b;
    }
}
