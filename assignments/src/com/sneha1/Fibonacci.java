package com.sneha1;
import java.util.Scanner;

public class Fibonacci {
    public static void main(String[] args) {
        // Q : Fibonacci Series In Java Programs

        Scanner sc = new Scanner(System.in);
        int fib0 = 0;
        int fib1 = 1;
        int count = 2 ;

        System.out.print("Enter num: ");
        int num = sc.nextInt();

        System.out.print(fib0);
        System.out.print(fib1);

        while( count < num ){
            int next = fib0 + fib1;
            System.out.print(next);
            fib0 = fib1;
            fib1 = next;
            count++;
        }


    }
}
