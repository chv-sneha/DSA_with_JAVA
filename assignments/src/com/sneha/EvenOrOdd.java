package com.sneha;
import java.util.Scanner;

public class EvenOrOdd {
    public static void main(String[] args) {
        // Q : Write a program to print whether a number is even or odd, also take input from the user.
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();
        if (num % 2 == 0) {
            System.out.println("Even number");
        } else {
            System.out.println("Odd Number");
        }
    }
}
