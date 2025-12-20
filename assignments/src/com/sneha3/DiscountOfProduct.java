package com.sneha3;
import java.util.Scanner;

public class DiscountOfProduct {
    public static void main(String[] args) {
        // Q : Calculate Discount Of Product
        Scanner sc = new Scanner(System.in);
        double originalPrice = sc.nextDouble();
        double discount = sc.nextDouble();

        double discountAmount = (discount/100) * originalPrice;
        System.out.println("The discount of this product is " + discountAmount);

        double finalPrice = originalPrice- discountAmount;
        System.out.println("The price of this product is " + finalPrice);

    }
}
