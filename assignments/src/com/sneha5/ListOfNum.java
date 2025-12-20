package com.sneha5;
import java.util.Scanner;

public class ListOfNum {
    // Program to find sum of negative numbers,
    // sum of positive even numbers,
    // sum of positive odd numbers
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int negSum = 0;
        int posEvenSum = 0;
        int posOddSum = 0;

        while (true) {
            System.out.print("Enter a number (0 to stop): ");
            int num = sc.nextInt();

            if (num == 0) {
                break;
            }

            if (num < 0) {
                negSum += num;
            } else if (num % 2 == 0) {
                posEvenSum += num;
            } else {
                posOddSum += num;
            }
        }

        System.out.println("Sum of negative numbers: " + negSum);
        System.out.println("Sum of positive even numbers: " + posEvenSum);
        System.out.println("Sum of positive odd numbers: " + posOddSum);

        sc.close();
    }
}
