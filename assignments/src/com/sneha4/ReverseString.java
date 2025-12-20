package com.sneha4;
import java.util.Scanner;

public class ReverseString {
    // Reverse a String in Java
    public static void main(String[] args) {
//
//        Scanner sc = new Scanner(System.in);
//        System.out.print("Enter a string: ");
//        String str = sc.nextLine();
        String str = "sneha";

        String original = str;
        String reverse = "";

        for (int i = str.length() - 1; i >= 0; i--) {
            reverse = reverse + str.charAt(i);
        }

        System.out.println("Original String: " + original);
        System.out.println("Reversed String: " + reverse);
    }
}
