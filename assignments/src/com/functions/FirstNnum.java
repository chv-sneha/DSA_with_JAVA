package com.functions;
import java.util.Scanner;
// Write a function that returns the sum of first n natural numbers.

public class FirstNnum {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int n = input.nextInt();
        System.out.println(sumOfNum(n));
    }
    public static int sumOfNum(int n ){
        int sum = 0;
        for(int i = 1; i <= n; i++){
            sum = sum + i;
        }
        return sum;
    }
}
