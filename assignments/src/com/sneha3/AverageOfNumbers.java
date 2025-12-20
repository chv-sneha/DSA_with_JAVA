package com.sneha3;
import java.util.Scanner;

public class AverageOfNumbers {
    public static void main(String[] args) {
        // Q : Calculate Average Of N Numbers

        Scanner sc = new Scanner(System.in);
        int sum = 0;
        int avg = 0;
        System.out.println("Enter N : ");
        int n = sc.nextInt();
        for(int i = 1; i <= n; i++){
            int num = sc.nextInt();
            sum = sum + num;
            avg = sum / n ;
        }
        System.out.println(avg);
    }
}
