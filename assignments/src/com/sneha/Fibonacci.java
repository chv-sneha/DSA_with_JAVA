package com.sneha;
import java.util.Scanner;


public class Fibonacci {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        // Q : To calculate Fibonacci Series up to n numbers.
        int n = sc.nextInt();
        int fib0 = 0;
        int fib1 = 1;
        int count = 2;
        System.out.print( fib0 + " ");
        if(n > 1){
            System.out.print( fib1 + " ");
        }
        while( count < n ){
            int temp = fib0 + fib1;
            System.out.print(temp + " ");
            fib0 = fib1;
            fib1 = temp;
            count++;
        }
    }
}
