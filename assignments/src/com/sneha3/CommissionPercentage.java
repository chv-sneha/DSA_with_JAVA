package com.sneha3;
import java.util.Scanner;

public class CommissionPercentage {
    public static void main(String[] args) {
        // Q : Calculate Commission Percentage
        Scanner sc = new Scanner(System.in);

        float sales =  sc.nextFloat();
        float commissionAmount = sc.nextFloat();
        float commissionPercentage = (commissionAmount / sales) * 100;
        System.out.println("The commission percentage is " + commissionPercentage);
    }
}
