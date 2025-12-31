package com.sneha;
import java.util.Scanner;

public class Fibonacci {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();
        int fib0 = 0;
        int fib1 = 1;
        int count = 2;
        while ( count <= num ){
            int temp = fib1;
            fib1 = fib1 + fib0;
            fib0 = temp;
            count++;
        }
        System.out.println(fib1);
    }
}
