package com.sneha4;
import java.util.Scanner;

public class NcrNpr {
    // Find nCr & nPr

    // Method to compute factorial
    static long factorial(int n) {
        long fact = 1;
        for (int i = 1; i <= n; i++) {
            fact *= i;
        }
        return fact;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter value of n: ");
        int n = input.nextInt();

        System.out.print("Enter value of r: ");
        int r = input.nextInt();

        if (r > n) {
            System.out.println("r cannot be greater than n");
        } else {
            long npr = factorial(n) / factorial(n - r);
            long ncr = npr / factorial(r);

            System.out.println("nPr = " + npr);
            System.out.println("nCr = " + ncr);
        }

        input.close();
    }
}
