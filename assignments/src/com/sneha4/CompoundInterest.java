package com.sneha4;
import java.util.Scanner;

public class CompoundInterest {
    // Compound Interest Java Program
    // Formula:
    // A = P (1 + r/n)^(n*t)
    // CI = A - P
    // A = Final Amount
    // P = Principal amount
    // r = Annual interest rate (decimal)
    // n = Number of times interest is compounded per year
    // t = Time in years

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter principal amount: ");
        double principal = input.nextDouble();

        System.out.print("Enter annual interest rate (%): ");
        double rate = input.nextDouble();

        System.out.print("Enter number of times interest is compounded per year: ");
        double n = input.nextDouble();

        System.out.print("Enter time (in years): ");
        double t = input.nextDouble();

        double amount = principal * Math.pow(1 + (rate / 100) / n, n * t);
        double compoundInterest = amount - principal;

        System.out.println("Compound Interest = " + compoundInterest);

        input.close();
    }
}
