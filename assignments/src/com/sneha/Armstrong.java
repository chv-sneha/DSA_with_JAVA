package com.sneha;
import java.util.Scanner;


public class Armstrong {
    public static void main(String[] args) {
        // Q : To find Armstrong Number between two given number.
        // A number is Armstrong if the sum of each digit raised to the
        // power of the number of digits equals the number itself.

//        Scanner sc = new Scanner(System.in);
//        int num = sc.nextInt();
        int num = 153;
        int original = num;
        int sum = 0;

        // Find number of digits
        int digits = String.valueOf(num).length();

        // Calculate Armstrong sum
        while (num > 0) {
            int digit = num % 10;
            sum += (int) Math.pow(digit, digits);
            num /= 10;
        }

        // Check
        if (sum == original) {
            System.out.println("Armstrong Number");
        } else {
            System.out.println("Not Armstrong");
        }
    }
}
