package com.sneha3;
import java.util.Scanner;

public class ElectricityBill {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        // Q : Calculate Electricity Bill

        System.out.print("Enter units consumed: ");
        int units = sc.nextInt();

        double bill = 0;

        if (units <= 100) {
            bill = units * 5;
        }
        else if (units <= 200) {
            bill = (100 * 5) + (units - 100) * 7;     // 500 + ( 99 - 100 ) * 7 : ( 99 : 199 - 100) remaining units
        }
        else {
            bill = (100 * 5) + (100 * 7) + (units - 200) * 10;
        }

        System.out.println("Total Electricity Bill = ₹" + bill);

    }
}
