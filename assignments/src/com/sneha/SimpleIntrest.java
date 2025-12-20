package com.sneha;
import java.util.Scanner;

public class SimpleIntrest {
    public static void main(String[] args) {
        // Q : Write a program to input principal, time, and rate (P, T, R) from the user and find Simple Interest.
        Scanner sc = new Scanner(System.in);
        double principal = sc.nextDouble();
        double rate = sc.nextDouble();
        int time = sc.nextInt();

        float simpleInterest = (float) (( principal * time * rate ) / (100));  // casting is important
        System.out.println(simpleInterest);


    }
}
