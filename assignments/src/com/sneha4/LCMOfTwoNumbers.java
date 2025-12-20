package com.sneha4;
import  java.util.Scanner;

public class LCMOfTwoNumbers {
    // LCM Of Two Numbers
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Enter the first number: ");
        int n1 = input.nextInt();
        System.out.println("Enter the second number: ");
        int n2 = input.nextInt();
//        int prod = ( n1* n2);

        int a = n1;
        int b = n2;

        // Euclied approach
        while( n2 != 0 ){
            int rem = n1 % n2;
            n1 = n2;
            n2 = rem;
        }
        System.out.println(n1);

//        int lcm = prod / n1;
        int lcm = ( a * b) / n1;
        System.out.println(lcm);


    }
}
